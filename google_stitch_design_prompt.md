# Google Stitch Prompt: SDMensWear App UI Layout & Flow

**System / Role Setup:**
Act as an expert UI/UX Designer. Your task is to generate the UI layout and wireframes for the "SDMensWear" app. The app is a business management tool for tracking suppliers, invoices, payments, and returns. The design should focus purely on the structural layout, component placement, and navigation flow between the screens as described below.

---

## 1. App Navigation & Screen Flow
The app uses horizontal slide transitions for navigating between screens. The routing structure is as follows:

1.  **Home Screen** (Start Destination)
2.  **Bank Details** (`MyBankAccountsScreen`)
3.  **Suppliers** (`SuppliersScreen`)
4.  **Supplier Details** (Add/Edit Supplier Screen)
5.  **Invoices** (`AddInvoiceScreen`, `ShowEditInvoice`, `PendingInvoicesScreen`)
6.  **Payments** (`AddPaymentScreen`)
7.  **Search** (`SearchScreen`)

---

## 2. Detailed Screen Layouts & Component Placement

### A. Home Screen
*   **Top Bar Area:** 
    *   Top left: Current formatted date.
    *   Bottom left: Large greeting text (e.g., "Good Morning, User").
    *   Top right: A circular profile button containing a bank icon. **Action:** Tapping this navigates to the **Bank Details** screen.
*   **Payment Remainders Card:** 
    *   Placement: Directly below the greeting area.
    *   Layout: A prominent card displaying a large number for pending items next to the text "DEADLINES", and a subtitle "Due Within 10 Days".
    *   **Action:** Tapping this card navigates to the **Pending Invoices** screen.
*   **Navigation Grid:** 
    *   Placement: Below the Remainders Card.
    *   Layout: A 2x2 grid consisting of four square-ish cards.
    *   Card 1 (Top Left): **Suppliers** with a person icon. **Action:** Navigates to the **Suppliers Screen**.
    *   Card 2 (Top Right): **Invoices** with a document icon. **Action:** Navigates to the **Add Invoice Screen**.
    *   Card 3 (Bottom Left): **Payments** with a bill icon. **Action:** Navigates to the **Add Payment Screen**.
    *   Card 4 (Bottom Right): **Returns** with a return icon.
*   **Recent Activity Section:**
    *   Placement: A vertically scrolling list taking up the remaining bottom space of the screen.
    *   Layout: Starts with a "RECENT ACTIVITY" header.
    *   List Items: A dynamic list displaying individual Invoice, Payment, or Return cards. Each list item card shows the entity name, date, amount, and a status icon.
    *   **Action:** Tapping an Invoice list item navigates to the **Show/Edit Invoice Screen**.

### B. Suppliers Flow
*   **Suppliers Screen:** 
    *   Layout: A vertical list of cards representing existing suppliers.
    *   Action Button: Includes a primary action button (e.g., a Floating Action Button) to add a new supplier.
    *   **Action:** Tapping a supplier or the add button navigates to the **Supplier Details Screen**.
*   **Supplier Details Screen (Add/Edit):** 
    *   Layout: A form layout with standardized text input fields stacked vertically for entering supplier information (Name, Contact, Address, etc.).

### C. Invoices Flow
*   **Add Invoice Screen:** 
    *   Layout: A vertical data-entry form.
    *   Components: Dropdowns/selectors to pick a supplier, text fields for entering amounts, dates, and item details.
    *   **Action:** Includes a search button/icon that navigates to the **Search Screen**.
*   **Show/Edit Invoice Screen:** 
    *   Layout: A detailed view of a single invoice showing all line items and totals. Contains editable fields.
*   **Pending Invoices Screen:** 
    *   Layout: A filtered list view displaying only the invoices that are due within 10 days. Similar structure to the Recent Activity list but dedicated entirely to pending payments.

### D. Payments Flow
*   **Add Payment Screen:** 
    *   Layout: A data-entry form.
    *   Components: Dropdowns to select the target Supplier, the Payment Mode (e.g., Cash, Online), and the specific Bank Account used. Text fields for the payment amount and reference IDs.
    *   **Action:** Includes a search button/icon that navigates to the **Search Screen**.

### E. Bank Accounts
*   **My Bank Accounts Screen:** 
    *   Layout: A list view displaying configured bank accounts used for business payments. Includes an action to add new bank accounts via a form.

### F. Search Screen
*   **Search Screen:** 
    *   Layout: A prominent search bar at the very top.
    *   Below the search bar: A list area that displays real-time filtered results as the user types (can include suppliers, invoices, or payments).

---

**Execution Instructions for Google Stitch:**
Please generate structural wireframes and UI layouts following the precise component placements, groupings, and navigational actions described above. Ensure the hierarchy between sections (greeting -> primary actions -> recent activity feed) is visually clear.
