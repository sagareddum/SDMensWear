# SD Mens Wear - Database Architecture & Feature PRD

## 1. Overview
The **SD Mens Wear** app uses a local SQLite database (Room) named `cloth_store_db4`. The database schema indicates that this application functions as a comprehensive Store Management System / ERP (Enterprise Resource Planning) tool. 

The architecture is divided into two primary domains:
1. **Supply Chain & Finance (B2B)**: Managing vendors, bills, and outgoing payments.
2. **Human Resources & Payroll**: Managing stores, staff, daily attendance, advances, and monthly salary disbursement.

---

## 2. Supply Chain & Finance Module (Supplier Management)
**Purpose:** Handles accounts payable, tracking what the store owes to suppliers, logging invoices, and managing returns/debit notes.

### Built Features & Logic (Implemented)
Based on the current ViewModel and UI implementations (`MainViewModel`, `SupplierDetails`, `SuppliersScreen`), the following features are actively built and functioning:

1. **Supplier Directory & Ledger (`Supplier`)**:
    * **List View:** Shows all suppliers with their City, `OpeningBalance`, and `RemainingAmount`.
    * **Details View:** A comprehensive dashboard for a single supplier.
    * **Cascading Invoice Status Logic:** The app does not force you to link a specific payment to a specific invoice. Instead, the `MainViewModel` fetches all invoices sorted by date, calculates the total amount paid (Total Invoices - Remaining Amount), and automatically cascades this paid amount down the timeline to mark older invoices as "Complete", the current one as "Partially Paid", and newer ones as "Pending".

2. **Unified Recent Activity Timeline**:
    * The `SupplierDetails` screen aggregates `Invoices`, `Payments`, and `Returns` (Debit Notes) into a single chronological "Recent Activity" feed.

3. **Invoicing & Dues Reminder (`Invoice`)**:
    * **State Filtering:** Invoices can be filtered by their auto-calculated state (Pending, Partially Paid, Complete).
    * **Upcoming Dues Logic:** The `MainViewModel` actively scans for "Pending" invoices where `(InvoiceDate + PaymentReminderDays)` falls within the next 10 days, feeding a reminder system (likely for the Home Screen).

4. **Payments & Returns (Debit Notes)**:
    * Users can log outgoing payments and stock returns.
    * **Dynamic Ledger Adjustment:** Deleting a payment or return (via swipe-to-delete) automatically recalculates and updates the supplier's `RemainingAmount` in real-time.

5. **Banking Setup (`BankAccount`)**:
    * Stores internal bank accounts or supplier bank accounts (`BankName`, `AccountNumber`, `AccountHolderName`, `ExpiryDate`). Used for routing payments.

### Recommended Enhancements for Supplier Management
While the current foundation is very strong, adding the following features would make it a complete, production-ready ERP module:

1. **Taxation & GST Tracking (Critical)**:
    * **Database Update**: Add a `GSTIN` (String) field to the `Supplier` entity. Add `TaxableAmount`, `CGST`, `SGST`, `IGST`, and `TotalTax` to the `Invoice` entity.
    * **Why**: Mandatory for accurate accounting and tax filing in Indian business contexts.
2. **Document & Receipt Attachments**:
    * **Database Update**: Add `AttachmentUri: String?` to both `Invoice` and `Payment` entities.
    * **Feature**: Allow the user to take a photo of a physical bill or upload a screenshot of a bank transfer receipt. This makes the app a single source of truth during audits.
3. **Payment Reference Numbers**:
    * **Database Update**: Add `ReferenceNumber: String?` to the `Payment` entity.
    * **Feature**: When `PaymentMode` is Bank Transfer or Cheque, the user can log the UTR or Cheque Number for easier bank reconciliation later.
4. **Ledger Statement Export (PDF/CSV)**:
    * **Feature**: Add an "Export Ledger" button on the `SupplierDetails` screen. It should generate a PDF or CSV of the "Recent Activity" timeline for a specific date range so the shop owner can share it directly via WhatsApp with the supplier to reconcile accounts.
5. **Handling Advance Payments to Suppliers**:
    * **Logic Enhancement**: If a payment is made that exceeds the total amount of all pending invoices (putting `RemainingAmount` in the negative), explicitly label this state in the UI as "Advance Paid: ₹X" rather than a negative remaining amount, which can be confusing.
6. **Overdue Alerts System**:
    * **Feature**: Since `Invoice` tracks `PaymentReminderDays` (45 days default), build a background worker or a dashboard widget that lists all `Invoices` where `(InvoiceDate + PaymentReminderDays) < CurrentDate` and `PaymentStatus != "Paid"`.

---

## 3. Human Resources (HR) & Payroll Module
**Purpose:** Manages the internal operations of the stores, tracking staff performance, attendance, and generating monthly payslips.

### Core Features & Entities (Current Implementation)
* **Multi-Store Management (`Shop`)**: The root entity for the HR module. Allows the business owner to manage multiple physical locations (`shop_name`, `location`).
* **Employee Directory (`Employee`)**: Tracks staff members assigned to specific shops (`shop_id`). Stores contact info, `join_date`, `base_salary`, and an `is_active` flag for historical data retention.
* **Monthly Attendance Tracking (`AttendanceMonthly`)**: Tracks attendance using an highly efficient `attendance_string` (a serialized string of characters like 'P', 'A', 'H' representing states for each day of the month).
* **Advances & Loans (`Advance`)**: Grants salary advances to employees tracking the `amount`, `reason`, and `given_date`.
* **Payroll Processing (`SalaryPayment`)**: Calculates the final payout based on `total_days`, `present_days`, `calculated_salary`, and automatically deducts `advance_deducted` to arrive at the `net_salary`.

### Recommended Enhancements for HR & Payroll
To elevate the HR module from a basic tracker to a comprehensive payroll system, the following architectural enhancements should be implemented:

1. **Role & Permission Management**:
    * **Database Update**: Add `Role: String` (e.g., Manager, Salesperson, Cashier) and `PermissionsLevel: Int` to the `Employee` entity. 
    * **Feature**: Allows for restricting certain app features (like adding Invoices) only to Managers.
2. **Counter Sales & Automated Weekly Bonus Tracking**:
    * **Database Update**: 
        * Create `Counter` entity (`CounterID`, `ShopID`, `Name`, `BonusPercentage` default 0.1%).
        * Create `CounterAssignment` cross-reference table to link `EmployeeID` to `CounterID`.
        * Create `DailyCounterSale` entity (`SaleID`, `CounterID`, `Date`, `TotalAmount`).
        * Add `TotalBonusAdded` and `FineDeducted` to `SalaryPayment`.
    * **Feature**: Track daily sales at a per-counter level. Total store sales are calculated by summing all counter sales.
    * **Automated Bonus Logic**: At the end of every week, the system automatically calculates performance bonuses for each employee. The formula used is: `Weekly Bonus = (Sum of Counter's Weekly Sales * Counter's Bonus Percentage) / Number of Employees assigned to the Counter`. This fully automates the incentive structure!
3. **Advance Amortization & Ledger**:
    * **Database Update**: Add `Status` (Pending / Settled) and `RemainingBalance` to the `Advance` entity.
    * **Feature**: If an employee takes a large ₹10,000 advance, they might pay it off over 4 months (₹2,500/mo). The system must track the remaining balance of a specific advance, rather than just deducting blind lump sums.
4. **Payroll Automation & Ledger History**:
    * **Feature**: Currently, `SalaryPayments` logs the advance deducted. Build a feature to automatically query all unpaid `Advance` records for an employee at the end of the month, deduct them from the `SalaryPayment`, and mark those specific advances as "Settled".
5. **Employee Onboarding Workflow**:
    * **Feature**: While the database supports the `Employee` entity, there is currently no UI to actually onboard one. Build an "Add Employee" screen where the owner can input their Name, Phone, `Base Salary`, assign them a `Role`, link them to a specific `Shop`, and assign them to a `Counter` for sales tracking.

---

## 4. Missing Core Modules & Analytics
Based on the current database schema, here are the critical missing pieces to complete the ERP:

### A. Inventory & Sales Module (Critical Missing Piece)
Currently, the app tracks *buying* from suppliers and *paying* employees, but it doesn't track *selling* to customers. 
* **Proposed Entities:** `Product`, `Category`, `Stock` (linked to `Shop`), `Customer`, `SalesInvoice`, `SalesItem`.
* **Feature:** Point of Sale (POS) system, barcode scanning, and low-stock alerts.

### B. Financial Dashboard & Analytics
* **Feature:** With `Invoices`, `Payments`, and `SalaryPayments` in place, you can build a Profit & Loss (P&L) dashboard. 
* **Data to add:** You just need the *Sales* data (mentioned in A) to complete the equation: `Profit = Sales - (Supplier Payments + Salary Payments)`.
