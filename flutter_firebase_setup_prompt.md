# SD Mens Wear — Flutter + Firebase Setup Prompt

**Purpose:** This is a comprehensive, step-by-step technical prompt designed to initialize and bootstrap a production-ready Flutter project for the **SD Mens Wear ERP App**, backed by **Firebase Firestore**. Follow each phase sequentially.

---

## App Context (Read Before Starting)

You are building **SD Mens Wear**, a Store ERP (Enterprise Resource Planning) application for a local clothing retail business in India. The app must run on **both iOS and Android**.

The app has two existing modules (currently in Android/Room):
1. **Supply Chain & Finance (B2B):** Managing suppliers, purchase invoices, outgoing payments, debit notes (returns), and GST tracking.
2. **Human Resources & Payroll:** Managing shops, employees, daily attendance, salary advances, and automated payroll with a counter-based weekly bonus system.

And two new planned modules:
3. **Inventory & POS (Point of Sale):** Managing product categories, stock levels per shop, and counter-level daily sales.
4. **Financial Dashboard:** A real-time Profit & Loss (P&L) view: `Profit = Sales - (Supplier Payments + Salary Payments)`.

---

## PHASE 1: Flutter Project Setup

### Step 1.1 — Prerequisites Check
Ensure the following are installed:
- Flutter SDK (latest stable): https://docs.flutter.dev/get-started/install
- Xcode (for iOS builds)
- Android Studio (for Android builds)
- Firebase CLI: `npm install -g firebase-tools`
- FlutterFire CLI: `dart pub global activate flutterfire_cli`

### Step 1.2 — Create the Flutter Project
```bash
flutter create sd_mens_wear --org com.sdmenswear --platforms android,ios
cd sd_mens_wear
```

### Step 1.3 — Set Project Architecture
This project uses the **Repository Pattern with Riverpod** for state management. Use this exact folder structure:

```
lib/
├── main.dart
├── app.dart                    # MaterialApp root, theme, routing
├── core/
│   ├── constants/              # App-wide constants (strings, keys)
│   ├── theme/                  # AppTheme, colors, text styles
│   └── utils/                  # Date helpers, currency formatters
├── features/
│   ├── suppliers/
│   │   ├── data/               # Firestore queries (repository)
│   │   ├── domain/             # Models (Supplier, Invoice, Payment)
│   │   └── presentation/       # Screens, Widgets, Providers
│   ├── hr/
│   │   ├── data/
│   │   ├── domain/             # Models (Shop, Employee, Attendance, Advance, SalaryPayment)
│   │   └── presentation/
│   ├── inventory/
│   │   ├── data/
│   │   ├── domain/             # Models (Category, Product, Stock, SalesInvoice)
│   │   └── presentation/
│   └── dashboard/
│       ├── data/
│       └── presentation/       # P&L Dashboard screen
└── shared/
    ├── widgets/                # Reusable UI components (cards, buttons, dialogs)
    └── providers/              # Shared Riverpod providers
```

### Step 1.4 — Add Core Dependencies to `pubspec.yaml`

```yaml
dependencies:
  flutter:
    sdk: flutter

  # Firebase
  firebase_core: ^3.0.0
  cloud_firestore: ^5.0.0
  firebase_auth: ^5.0.0
  firebase_storage: ^12.0.0

  # State Management
  flutter_riverpod: ^2.5.1
  riverpod_annotation: ^2.3.4

  # Navigation
  go_router: ^14.0.0

  # UI & Utilities
  intl: ^0.19.0               # Date & currency formatting
  image_picker: ^1.1.0        # For receipt photo attachments
  pdf: ^3.11.0                # For generating PDF exports
  printing: ^5.13.0           # For sharing PDFs via WhatsApp/email
  fl_chart: ^0.68.0           # For Financial Dashboard charts
  table_calendar: ^3.1.0      # For attendance calendar UI

dev_dependencies:
  flutter_test:
    sdk: flutter
  build_runner: ^2.4.9
  riverpod_generator: ^2.4.0
  flutter_lints: ^4.0.0
```

Run: `flutter pub get`

---

## PHASE 2: Firebase Project Setup

### Step 2.1 — Create a Firebase Project
1. Go to https://console.firebase.google.com
2. Click **"Add Project"** -> Name it `sd-mens-wear`
3. Click **Create Project**

### Step 2.2 — Enable Required Firebase Services
In the Firebase Console, enable:
- **Firestore Database** -> Start in **Production Mode** -> Region: `asia-south1` (Mumbai)
- **Authentication** -> Enable **Phone** sign-in (owner login via OTP)
- **Storage** -> Default bucket (for receipt images)

### Step 2.3 — Connect Firebase to Flutter using FlutterFire CLI
```bash
flutterfire configure --project=sd-mens-wear
```
This automatically:
- Registers the Android and iOS apps in Firebase
- Places `google-services.json` and `GoogleService-Info.plist` in the correct folders
- Generates `lib/firebase_options.dart`

### Step 2.4 — Initialize Firebase in `main.dart`
```dart
import 'package:firebase_core/firebase_core.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'firebase_options.dart';

void main() async {
  WidgetsFlutterBinding.ensureInitialized();
  await Firebase.initializeApp(options: DefaultFirebaseOptions.currentPlatform);
  runApp(const ProviderScope(child: MyApp()));
}
```

---

## PHASE 3: Firestore Database Schema

> **Important:** Unlike SQLite/Room (which uses integer foreign keys), Firestore is a **document-based NoSQL database**. Relationships are handled using **Document ID references (String)**. There are no JOINs — you query documents by their stored ID reference.

### Full Firestore Collection Structure

```
firestore-root/
│
├── shops/
│   └── {shopId}/
│       ├── name: String
│       └── location: String
│
├── suppliers/
│   └── {supplierId}/
│       ├── name: String
│       ├── address: String
│       ├── city: String
│       ├── phone: String?
│       ├── gstin: String?           # GST tracking
│       ├── bank_name: String?
│       ├── account_number: String?
│       ├── account_holder: String?
│       ├── opening_balance: double
│       └── remaining_amount: double
│
├── invoices/
│   └── {invoiceId}/
│       ├── supplier_id: String      # -> suppliers/{id}
│       ├── invoice_number: String
│       ├── invoice_date: Timestamp
│       ├── total_amount: double
│       ├── taxable_amount: double   # GST breakdown
│       ├── cgst: double
│       ├── sgst: double
│       ├── igst: double
│       ├── total_tax: double
│       ├── payment_status: String   # "Pending" | "Partially Paid" | "Complete"
│       ├── payment_reminder_days: int  # Default: 45
│       └── attachment_uri: String?  # Firebase Storage URL
│
├── payments/
│   └── {paymentId}/
│       ├── supplier_id: String
│       ├── amount: double
│       ├── payment_date: Timestamp
│       ├── payment_mode: String     # "Cash" | "Bank Transfer" | "Cheque" | "UPI"
│       ├── reference_number: String?   # UTR / Cheque number
│       └── attachment_uri: String?
│
├── debit_notes/
│   └── {debitNoteId}/
│       ├── supplier_id: String
│       ├── amount: double
│       ├── date: Timestamp
│       ├── reason: String
│       ├── transport_name: String?
│       ├── transport_number: String?
│       └── transport_date: Timestamp?
│
├── employees/
│   └── {employeeId}/
│       ├── shop_id: String          # -> shops/{id}
│       ├── name: String
│       ├── phone: String?
│       ├── address: String?
│       ├── join_date: Timestamp?
│       ├── base_salary: double
│       ├── is_active: bool
│       ├── role: String             # "Manager" | "Salesperson" | "Cashier"
│       ├── permissions_level: int   # 0=standard, 1=admin
│       └── aadhar_number: String?   # KYC
│
├── attendance/
│   └── {attendanceId}/
│       ├── employee_id: String
│       ├── year: int
│       ├── month: int
│       └── attendance_string: String  # "PPAHPPP..." (P/A/H per day)
│
├── advances/
│   └── {advanceId}/
│       ├── employee_id: String
│       ├── amount: double
│       ├── given_date: Timestamp
│       ├── reason: String
│       ├── status: String           # "Pending" | "Settled"
│       └── remaining_balance: double
│
├── salary_payments/
│   └── {salaryPaymentId}/
│       ├── employee_id: String
│       ├── year: int
│       ├── month: int
│       ├── total_days: int
│       ├── present_days: int
│       ├── calculated_salary: double
│       ├── advance_deducted: double
│       ├── total_bonus_added: double  # Sum of weekly counter bonuses
│       ├── fine_deducted: double
│       ├── net_salary: double
│       ├── paid: bool
│       └── payment_date: Timestamp?
│
├── counters/
│   └── {counterId}/
│       ├── shop_id: String
│       ├── name: String             # "Counter 1" | "Shirts Section"
│       └── bonus_percentage: double # Default: 0.001 (0.1%)
│
├── counter_assignments/
│   └── {assignmentId}/
│       ├── employee_id: String
│       └── counter_id: String
│
├── daily_counter_sales/
│   └── {saleId}/
│       ├── counter_id: String
│       ├── date: String             # "YYYY-MM-DD"
│       └── total_amount: double
│
├── categories/
│   └── {categoryId}/
│       └── name: String
│
├── products/
│   └── {productId}/
│       ├── category_id: String
│       ├── name: String
│       ├── sku: String
│       └── price: double
│
├── stock/
│   └── {stockId}/
│       ├── product_id: String
│       ├── shop_id: String
│       └── quantity: int
│
├── sales_invoices/
│   └── {salesInvoiceId}/
│       ├── shop_id: String
│       ├── counter_id: String
│       ├── date: Timestamp
│       ├── total_amount: double
│       └── payment_method: String   # "Cash" | "UPI" | "Card"
│
└── sales_items/
    └── {salesItemId}/
        ├── sales_invoice_id: String
        ├── product_id: String
        ├── quantity: int
        ├── unit_price: double
        └── total_price: double      # quantity * unit_price
```

---

## PHASE 4: Firestore Security Rules

In Firebase Console -> Firestore -> Rules:

```javascript
rules_version = '2';
service cloud.firestore {
  match /databases/{database}/documents {
    function isAuthenticated() {
      return request.auth != null;
    }
    match /{document=**} {
      allow read, write: if isAuthenticated();
    }
  }
}
```

> Upgrade to role-based rules (Manager vs Salesperson) in a later phase.

---

## PHASE 5: Dart Model Pattern

Create one model per Firestore collection in `lib/features/{module}/domain/`.

### Example: `supplier_model.dart`
```dart
class Supplier {
  final String id;
  final String name;
  final String address;
  final String city;
  final String? phone;
  final String? gstin;
  final double openingBalance;
  final double remainingAmount;

  Supplier({
    required this.id,
    required this.name,
    required this.address,
    required this.city,
    this.phone,
    this.gstin,
    required this.openingBalance,
    required this.remainingAmount,
  });

  factory Supplier.fromFirestore(Map<String, dynamic> data, String docId) {
    return Supplier(
      id: docId,
      name: data['name'] ?? '',
      address: data['address'] ?? '',
      city: data['city'] ?? '',
      phone: data['phone'],
      gstin: data['gstin'],
      openingBalance: (data['opening_balance'] ?? 0).toDouble(),
      remainingAmount: (data['remaining_amount'] ?? 0).toDouble(),
    );
  }

  Map<String, dynamic> toFirestore() => {
    'name': name,
    'address': address,
    'city': city,
    'phone': phone,
    'gstin': gstin,
    'opening_balance': openingBalance,
    'remaining_amount': remainingAmount,
  };
}
```

> Create similar models for all 17 collections:
> `Invoice`, `Payment`, `DebitNote`, `Employee`, `Attendance`, `Advance`, `SalaryPayment`,
> `Counter`, `CounterAssignment`, `DailyCounterSale`, `Category`, `Product`,
> `Stock`, `SalesInvoice`, `SalesItem`

---

## PHASE 6: Repository Layer

Each feature gets a repository in `lib/features/{module}/data/`.

### Example: `supplier_repository.dart`
```dart
import 'package:cloud_firestore/cloud_firestore.dart';
import '../domain/supplier_model.dart';

class SupplierRepository {
  final _db = FirebaseFirestore.instance;

  Stream<List<Supplier>> watchAllSuppliers() {
    return _db.collection('suppliers').snapshots().map(
      (snap) => snap.docs.map((doc) => Supplier.fromFirestore(doc.data(), doc.id)).toList()
    );
  }

  Future<void> addSupplier(Supplier supplier) =>
      _db.collection('suppliers').add(supplier.toFirestore());

  Future<void> updateSupplier(Supplier supplier) =>
      _db.collection('suppliers').doc(supplier.id).update(supplier.toFirestore());

  Future<void> deleteSupplier(String id) =>
      _db.collection('suppliers').doc(id).delete();

  Future<void> updateRemainingAmount(String supplierId, double newAmount) =>
      _db.collection('suppliers').doc(supplierId).update({'remaining_amount': newAmount});
}
```

---

## PHASE 7: Key Business Logic

### 7.1 — Cascading Invoice Status
When any payment is added or deleted, call this to re-evaluate all invoice statuses for that supplier:

```dart
Future<void> recalculateInvoiceStatuses(String supplierId) async {
  final supplier = await getSupplier(supplierId);
  final invoices = await getInvoicesSortedByDate(supplierId); // oldest first

  double totalPaid = invoices.fold(0, (sum, inv) => sum + inv.totalAmount)
      - supplier.remainingAmount;
  double cashAvailable = totalPaid;

  for (final invoice in invoices) {
    if (cashAvailable >= invoice.totalAmount) {
      await updateInvoiceStatus(invoice.id, 'Complete');
      cashAvailable -= invoice.totalAmount;
    } else if (cashAvailable > 0) {
      await updateInvoiceStatus(invoice.id, 'Partially Paid');
      cashAvailable = 0;
    } else {
      await updateInvoiceStatus(invoice.id, 'Pending');
    }
  }
}
```

### 7.2 — Weekly Bonus Calculation
Run at end of week per counter:

```dart
double calculateWeeklyBonusPerEmployee({
  required double weeklyTotalSales,
  required double bonusPercentage,  // e.g., 0.001 for 0.1%
  required int numberOfAssignedEmployees,
}) {
  final counterBonus = weeklyTotalSales * bonusPercentage;
  return counterBonus / numberOfAssignedEmployees;
}
```

### 7.3 — P&L Financial Dashboard
```dart
Future<Map<String, double>> getProfitAndLoss({
  required int year,
  required int month,
}) async {
  final totalSales = await getTotalSalesForMonth(year, month);
  final totalSupplierPayments = await getTotalPaymentsForMonth(year, month);
  final totalSalaries = await getTotalSalaryPaymentsForMonth(year, month);

  return {
    'total_sales': totalSales,
    'supplier_payments': totalSupplierPayments,
    'salary_payments': totalSalaries,
    'net_profit': totalSales - (totalSupplierPayments + totalSalaries),
  };
}
```

---

## PHASE 8: Verification Checklist

Before writing any UI code, confirm all of the following work:

- [ ] `flutter run` launches on Android emulator without errors
- [ ] `flutter run` launches on iOS simulator without errors
- [ ] Firebase is connected: manually write a test document in Firestore and confirm it appears in Firebase Console
- [ ] All 17 Dart models have working `fromFirestore` and `toFirestore` methods
- [ ] All repository classes have `watch`, `add`, `update`, `delete` methods
- [ ] Cascading Invoice Status logic tested with sample data
- [ ] Weekly Bonus formula validated with manual calculation
- [ ] P&L query returns values from Sales, Payments, and Salaries correctly

---

## Build Order (After Verification)

Build the UI feature-by-feature in this order to unblock dependent modules:

1. **Shop Setup** (required by Employee and Counter)
2. **Supplier List & Details** (most used screen)
3. **Employee Onboarding** (required before HR data can be entered)
4. **Attendance Tracker** (calendar UI)
5. **Counter Setup & Assignment**
6. **Daily Counter Sales Entry**
7. **Weekly Bonus Auto-Calculation**
8. **POS / Sales Invoice Screen**
9. **Financial P&L Dashboard**
10. **Payroll & Salary Processing**
