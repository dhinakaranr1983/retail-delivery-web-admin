# Database Schema Documentation

## Customer Table

### Table Structure
The `customer` table stores customer information with a consistent naming convention.

### Naming Convention
- **Names**: Prefixed with `nm_` (e.g., `nm_firstname`, `nm_lastname`)
- **IDs**: Prefixed with `id_` (e.g., `id_customer`)
- **Dates**: Prefixed with `dt_` (e.g., `dt_created`, `dt_updated`)
- **Flags**: Prefixed with `fl_` (e.g., `fl_active`)

### Columns

| Column Name | Data Type | Constraints | Description |
|-------------|-----------|-------------|-------------|
| `id_customer` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier for customer |
| `nm_firstname` | VARCHAR(50) | NOT NULL | Customer first name |
| `nm_lastname` | VARCHAR(50) | NOT NULL | Customer last name |
| `nm_emailid` | VARCHAR(100) | NOT NULL, UNIQUE | Customer email address |
| `nb_phone` | VARCHAR(15) | NOT NULL | Customer phone number |
| `tx_password` | VARCHAR(255) | NOT NULL | Customer password (encrypted) |
| `nb_recent_otp` | VARCHAR(6) | NULL | Customer recent OTP for authentication |
| `dt_created` | TIMESTAMP | NOT NULL, DEFAULT CURRENT_TIMESTAMP | Record creation timestamp |
| `dt_updated` | TIMESTAMP | NOT NULL, DEFAULT CURRENT_TIMESTAMP, ON UPDATE CURRENT_TIMESTAMP | Record last update timestamp |
| `fl_active` | BOOLEAN | NOT NULL, DEFAULT TRUE | Flag to indicate if customer is active |

### Indexes
- `idx_customer_email` on `id_email` - For fast email lookups
- `idx_customer_phone` on `nb_phone` - For fast phone number lookups
- `idx_customer_name` on `(nm_last, nm_first)` - For fast name-based searches

### Usage Examples

#### Create Customer
```sql
INSERT INTO customer (nm_first, nm_last, id_email, nb_phone, tx_password, nb_recent_otp) 
VALUES ('John', 'Doe', 'john.doe@example.com', '1234567890', 'encrypted_password_123', '123456');
```

#### Find Customer by Email
```sql
SELECT * FROM customer WHERE id_email = 'john.doe@example.com';
```

#### Find Customer by Phone
```sql
SELECT * FROM customer WHERE nb_phone = '1234567890';
```

#### Find Customers by Name
```sql
SELECT * FROM customer WHERE nm_last LIKE 'Doe%' AND nm_first LIKE 'John%';
```

#### Update Customer
```sql
UPDATE customer 
SET tx_password = 'new_encrypted_password', 
    dt_updated = CURRENT_TIMESTAMP 
WHERE id_customer = 1;
```

#### Update Recent OTP
```sql
UPDATE customer 
SET nb_recent_otp = '654321', 
    dt_updated = CURRENT_TIMESTAMP 
WHERE id_customer = 1;
```

#### Deactivate Customer
```sql
UPDATE customer 
SET fl_active = FALSE, 
    dt_updated = CURRENT_TIMESTAMP 
WHERE id_customer = 1;
```

### Java Entity Class
The corresponding Java entity class `Customer.java` is located at:
```
src/main/java/com/example/websecurity/entity/Customer.java
```

### Features
- **Automatic Timestamps**: Creation and update timestamps are automatically managed
- **Soft Delete**: Uses `fl_active` flag instead of physical deletion
- **Data Validation**: Includes JPA validation annotations
- **Audit Trail**: Tracks when records are created and modified
- **Performance**: Optimized with appropriate indexes

### Security Considerations
- Email addresses are unique to prevent duplicate registrations
- Phone numbers are validated with regex pattern
- All string fields have appropriate length constraints
- Timestamps are automatically managed to prevent tampering
