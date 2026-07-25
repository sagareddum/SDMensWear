# SD Mens Wear - Database Schema Design (New Features)

This document outlines the proposed Room Database schema updates and new entities required to implement the features defined in the PRD (Supplier Enhancements, HR/Payroll Enhancements, and the new Inventory & Sales Module).

---

## 1. Supplier Management Enhancements

These updates involve adding fields to existing tables to support taxation and document attachments.

### Updated Entities

**`Supplier`**
*   `SupplierID` (Int, PK)
*   `Name` (String)
*   `Address` (String)
... (existing fields)
*   `GSTIN` (String?) - **[NEW]**

**`Invoice`**
*   `InvoiceID` (Int, PK)
*   `SupplierID` (Int, FK)
... (existing fields)
*   `TaxableAmount` (Double) - **[NEW]**
*   `CGST` (Double) - **[NEW]**
*   `SGST` (Double) - **[NEW]**
*   `IGST` (Double) - **[NEW]**
*   `TotalTax` (Double) - **[NEW]**
*   `AttachmentUri` (String?) - **[NEW]**

**`Payment`**
*   `PaymentID` (Int, PK)
... (existing fields)
*   `AttachmentUri` (String?) - **[NEW]**
*   `ReferenceNumber` (String?) - **[NEW]** e.g., UTR, Cheque number

---

## 2. HR & Payroll Enhancements

These updates introduce Roles, Counter tracking, and Weekly Bonus structures.

### Updated Entities

**`Employee`**
*   `employee_id` (Int, PK)
... (existing fields)
*   `role` (String) - **[NEW]** e.g., "Manager", "Salesperson"
*   `permissions_level` (Int) - **[NEW]** e.g., 0 for standard, 1 for admin
*   `aadhar_number` (String?) - **[NEW]** For KYC during onboarding

**`Advance`**
*   `advance_id` (Int, PK)
... (existing fields)
*   `status` (String) - **[NEW]** e.g., "Pending", "Settled"
*   `remaining_balance` (Double) - **[NEW]** For tracking amortized deductions

**`SalaryPayment`**
*   `payment_id` (Int, PK)
... (existing fields)
*   `total_bonus_added` (Double) - **[NEW]** Sum of weekly bonuses for the month
*   `fine_deducted` (Double) - **[NEW]** 

### New Entities

**`Counter`**
```kotlin
@Entity(tableName = "counters", foreignKeys = [ForeignKey(entity = Shop::class, parentColumns = ["shop_id"], childColumns = ["shop_id"])])
data class Counter(
    @PrimaryKey(autoGenerate = true) val counter_id: Int = 0,
    val shop_id: Int,
    val name: String, // e.g., "Counter 1", "Shirts Section"
    val bonus_percentage: Double = 0.001 // Default 0.1%
)
```

**`CounterAssignment`**
```kotlin
@Entity(tableName = "counter_assignments", foreignKeys = [
    ForeignKey(entity = Employee::class, parentColumns = ["employee_id"], childColumns = ["employee_id"]),
    ForeignKey(entity = Counter::class, parentColumns = ["counter_id"], childColumns = ["counter_id"])
])
data class CounterAssignment(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val employee_id: Int,
    val counter_id: Int
)
```

**`DailyCounterSale`**
```kotlin
@Entity(tableName = "daily_counter_sales", foreignKeys = [ForeignKey(entity = Counter::class, parentColumns = ["counter_id"], childColumns = ["counter_id"])])
data class DailyCounterSale(
    @PrimaryKey(autoGenerate = true) val sale_id: Int = 0,
    val counter_id: Int,
    val date: String, // YYYY-MM-DD
    val total_amount: Double
)
```

---

## 3. Inventory & Sales Module (POS)

These entities form the backbone of the Point of Sale and Inventory system, which is required for the Financial Dashboard.

### New Entities

**`Category`**
```kotlin
@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true) val category_id: Int = 0,
    val name: String // e.g., "Shirts", "Trousers"
)
```

**`Product`**
```kotlin
@Entity(tableName = "products", foreignKeys = [ForeignKey(entity = Category::class, parentColumns = ["category_id"], childColumns = ["category_id"])])
data class Product(
    @PrimaryKey(autoGenerate = true) val product_id: Int = 0,
    val category_id: Int,
    val name: String,
    val sku: String, // Barcode/Stock Keeping Unit
    val price: Double
)
```

**`Stock`**
```kotlin
@Entity(tableName = "stock", foreignKeys = [
    ForeignKey(entity = Product::class, parentColumns = ["product_id"], childColumns = ["product_id"]),
    ForeignKey(entity = Shop::class, parentColumns = ["shop_id"], childColumns = ["shop_id"])
])
data class Stock(
    @PrimaryKey(autoGenerate = true) val stock_id: Int = 0,
    val product_id: Int,
    val shop_id: Int,
    val quantity: Int // Current units in store
)
```

**`Customer`**
```kotlin
@Entity(tableName = "customers")
data class Customer(
    @PrimaryKey(autoGenerate = true) val customer_id: Int = 0,
    val name: String,
    val phone: String,
    val aadhar_number: String? = null,
    val relation_phone: String? = null // e.g., Parents or alternate contact
)
```

**`SalesInvoice`**
```kotlin
@Entity(tableName = "sales_invoices", foreignKeys = [
    ForeignKey(entity = Customer::class, parentColumns = ["customer_id"], childColumns = ["customer_id"]),
    ForeignKey(entity = Shop::class, parentColumns = ["shop_id"], childColumns = ["shop_id"]),
    ForeignKey(entity = Counter::class, parentColumns = ["counter_id"], childColumns = ["counter_id"])
])
data class SalesInvoice(
    @PrimaryKey(autoGenerate = true) val sales_invoice_id: Int = 0,
    val customer_id: Int?, // Can be null for walk-ins
    val shop_id: Int,
    val counter_id: Int,
    val date: String, // Timestamp of sale
    val total_amount: Double,
    val payment_method: String // Cash, UPI, Card
)
```

**`SalesItem`**
```kotlin
@Entity(tableName = "sales_items", foreignKeys = [
    ForeignKey(entity = SalesInvoice::class, parentColumns = ["sales_invoice_id"], childColumns = ["sales_invoice_id"]),
    ForeignKey(entity = Product::class, parentColumns = ["product_id"], childColumns = ["product_id"])
])
data class SalesItem(
    @PrimaryKey(autoGenerate = true) val sales_item_id: Int = 0,
    val sales_invoice_id: Int,
    val product_id: Int,
    val quantity: Int,
    val unit_price: Double,
    val total_price: Double // quantity * unit_price
)
```
