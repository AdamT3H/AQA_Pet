## UI Tests

### Like Product Test:
- Open OneTwoSmile home page
- Open product page
- Click **Like** button
- Verify that the product is liked

### Find Product Test:
- Open product page
- Enter product name in the search field
- Click the **Search** button
- Verify that the product is found

### Increase Product Quantity Test:
- Open product page
- Click the **Increase Quantity** button
- Verify that the quantity is increased

---

## API Tests

### Get Oblast Test:
- Send GET request to `/api/get_oblast`
- Receive a list of oblasts
- Validate the response data

### Get City Test:
- Send GET request to `/api/get_city`
- Receive a list of cities
- Validate the response data

### Get Warehouse Test:
- Send GET request to `/api/get_wareHouse`
- Receive a list of warehouses
- Validate the response data

---

## How to Run Tests

### Prerequisites:
- Ensure **Java** and **Maven** are installed
- Start the local API on `http://127.0.0.1:3000`

### Run all tests:
```bash
mvn clean test
