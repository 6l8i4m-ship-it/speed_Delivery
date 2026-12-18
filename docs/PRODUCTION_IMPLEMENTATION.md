# SPEED DELIVERY — Production implementation plan

## Approved launch settings
- Service area: Jisr Diyala and nearby areas.
- Payment at launch: cash on delivery only.
- Products/services: restaurants, groceries, pharmacies, and general requests.
- Three clients: customer Android app, driver Android app, and company admin dashboard.

## Current repository state
- `app/`: Android driver app.
- `customer/`: Android customer app.
- GitHub Actions workflow: `.github/workflows/android.yml`, builds both debug APKs and publishes them as artifacts.

## Customer app milestone 1.1
- Replaced the placeholder category strips with selectable service categories.
- Added customer name, phone, delivery address, and order details fields.
- Added cash-on-delivery selection and required-field validation.
- The submit action currently saves a clearly-labelled local draft on the device only.

## Important production boundary
The current submit action does NOT send an order to the company, driver, or a cloud database. Live operation requires a secured backend and persistent database. Do not represent local drafts as submitted orders.

## Required production backend
Recommended implementation: Firebase Authentication (phone OTP), Cloud Firestore (customers, drivers, orders, service zones), Cloud Functions (trusted order assignment and status transitions), and Firebase Cloud Messaging (push notifications). Driver location updates must be permission-based and sent only while the driver is on duty. Admin dashboard access must be role-restricted.

## Core order lifecycle
`draft -> submitted -> accepted_by_admin -> assigned_to_driver -> driver_accepted -> picked_up -> on_the_way -> delivered`
Additional terminal states: `cancelled`, `rejected`.

## Minimum data model
- customers: uid, fullName, phone, createdAt
- drivers: uid, displayName, phone, active, approved, lastLocation, updatedAt
- orders: orderId, customerUid, category, details, addressText, location, paymentMethod, status, assignedDriverUid, createdAt, updatedAt
- serviceZones: zoneId, name, enabled, deliveryFee (to be configured by company)

## Security requirements before launch
- Phone authentication and verified identity.
- Firestore security rules: customers read/write only their own profile and orders; drivers read only assigned orders and update only permitted status/location fields; admins have custom role claims.
- Server-side validation for service zone, order transitions, and assignment.
- No Firebase admin secrets or service-account keys in Android apps or Git.
- Privacy notice and location permission disclosure.

## Next implementation milestones
1. Configure Firebase project and Android app IDs; user/company must provide access through Firebase console or a secure authorized integration.
2. Implement phone OTP sign-in and cloud order submission.
3. Implement driver assignment, driver status updates, and customer live order tracking.
4. Build the role-protected company dashboard with live driver map and order dispatch.
5. Run end-to-end tests before production release.
