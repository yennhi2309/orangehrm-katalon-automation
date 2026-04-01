## Test Scenario: Employee Lifecycle

Automated end-to-end test covering the full lifecycle of an employee in OrangeHRM:

- Admin creates a new employee and system account
- Employee logs in and updates personal & contact information
- Admin verifies employee data integrity
- Admin deletes employee
- System prevents deleted user from logging in (negative test)

## Validations
- UI validation for all fields after save
- Success message verification
- Search and filter correctness
- File upload (avatar) validation
- Negative login scenario
