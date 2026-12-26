# DCIT 201 – Assignment 1: Object-Oriented Programming Principles in Java

**University:** University of Ghana  
**Department:** Computer Science  
**Course:** DCIT 201 – Programming I  
**Academic Year:** First Semester, 2026/2027  
**Student:** Augustina Wokpeh  
**Student ID:** 22459212  
**Repository:** `https://github.com/wokpehaugustina/dcit201-assignment1-java-22459212`

## Project structure

```text
dcit201-assignment1-java-22459212/
├── .gitignore
├── README.md
├── q1-encapsulation/
│   ├── MoMoWallet.java
│   └── WalletTest.java
├── q2-inheritance/
│   ├── Vehicle.java
│   ├── Trotro.java
│   ├── Taxi.java
│   ├── IntercityBus.java
│   ├── VipBus.java
│   └── VehicleTest.java
├── q3-polymorphism/
│   ├── Employee.java
│   ├── HourlyEmployee.java
│   ├── CommissionEmployee.java
│   ├── Intern.java
│   ├── Payroll.java
│   └── PayrollTest.java
└── q4-abstraction/
    ├── Notification.java
    ├── Schedulable.java
    ├── SmsNotification.java
    ├── EmailNotification.java
    ├── PushNotification.java
    ├── NotificationService.java
    └── NotificationTest.java
```

## Requirements

- Java 16 or later is required because Question 3 and Question 4 use pattern matching with `instanceof`.
- No package statements are used.
- Each question compiles and runs independently.
- `.gitignore` contains `*.class`.

## How to compile and run

Open a terminal in the relevant question folder. Compile all Java files, then run the test class.

### Question 1 – Encapsulation

```bash
cd q1-encapsulation
javac *.java
java WalletTest
```

### Question 2 – Inheritance

```bash
cd q2-inheritance
javac *.java
java VehicleTest
```

### Question 3 – Polymorphism

```bash
cd q3-polymorphism
javac *.java
java PayrollTest
```

### Question 4 – Abstraction

```bash
cd q4-abstraction
javac *.java
java NotificationTest
```

## Question 1: Encapsulation – Mobile Money Wallet

### Design notes

`MoMoWallet` keeps its balance and PIN private so that outside code cannot change or inspect them directly. All balance changes happen through `deposit()`, `withdraw()` and `transfer()`, where the rules are checked. The phone number is `final`, so it cannot be changed after construction.

### Why is there no `setBalance()` and no `getPin()`?

There is no `setBalance()` because it would allow another class to set an arbitrary balance without making a valid deposit or transfer. That could create money that was never deposited or bypass transaction rules. There is no `getPin()` because returning the PIN would expose confidential authentication information. Code should verify a PIN through an operation such as `withdraw()` or `changePin()` without revealing the stored PIN.

If `balance` were public, any other class could change it directly, including setting it to a negative amount or an unrealistic amount. This would bypass validation, make transaction records unreliable and weaken the security of the wallet.

### Test output

```text
Valid deposit: true
Invalid deposit (zero): false
Withdrawal with wrong PIN: false
Successful withdrawal: true
Transfer to Kwame: true
Withdrawal larger than balance: false
Withdrawal breaking daily limit: false
Change PIN: true
Withdrawal using new PIN: true
Invalid phone number caught: Phone number must be 10 digits and start with 0.

Final wallets:
Ama Mensah (024****567): GHS 2000.00
Kwame Boateng (055****543): GHS 1000.00
Ama transactions: 4
Kwame transactions: 1
```

## Question 2: Inheritance – Transport Fares

### Class hierarchy

```text
                 Vehicle
                /   |    \
           Trotro  Taxi  IntercityBus
                              |
                            VipBus
```

`Vehicle` contains the shared registration number, capacity, base fare and normal fare calculation. Each subclass inherits those shared features and adds only what it needs.

### Why does overriding `getRegistrationNumber()` in Taxi fail?

`getRegistrationNumber()` is declared `final` in `Vehicle`. A final method cannot be overridden by a subclass. If this method is added to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "Taxi: " + super.getRegistrationNumber();
}
```

the Java compiler reports an error similar to:

```text
error: getRegistrationNumber() in Taxi cannot override
getRegistrationNumber() in Vehicle
  overridden method is final
```

The `final` keyword protects the method's implementation so subclasses cannot change how the registration number is accessed.

### Test output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Legon
Fare for 20 km: GHS 21.00

Reg: GR-5678-24 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-2468-25 | Capacity: 50 | Company: STC
Fare for 20 km: GHS 55.00

Reg: GT-1357-25 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes
Fare for 20 km: GHS 90.00
```

## Question 3: Polymorphism – Staff Payroll

### Compile-time polymorphism

The overloaded `calculateBonus()` methods demonstrate compile-time polymorphism:

- `calculateBonus(Employee e)` calculates a 10% bonus.
- `calculateBonus(Employee e, double percent)` calculates a bonus using the percentage supplied.

The compiler selects the correct method based on the arguments in the method call.

### Run-time polymorphism

The overridden `calculatePay()` and `getRole()` methods demonstrate run-time polymorphism. An `Employee` reference can refer to an `HourlyEmployee`, `CommissionEmployee` or `Intern`. When an overridden method is called, Java executes the version belonging to the actual object.

### Why does each employee print the correct role in an `Employee[]` array?

The array stores references using the parent type `Employee`, but each reference points to an actual object of a particular subclass. The `toString()` method calls `getRole()` and `calculatePay()` instead of directly reading the parent's fields. Java uses dynamic method dispatch to call the overridden methods of the actual object. Therefore, each employee prints the correct role and pay.

### Test output

```text
STAFF PAYROLL
ID: ST001 | Name: Akosua Mensah | Role: Salaried | Pay: GHS 4500.00
ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 4375.00
ID: ST003 | Name: Esi Owusu | Role: Commission | Pay: GHS 2600.00
ID: ST004 | Name: Yaw Boateng | Role: Intern | Pay: GHS 1200.00

Total payroll: GHS 12675.00
10% bonus for Esi Owusu: GHS 260.00
15% bonus for Esi Owusu: GHS 390.00

Employee descriptions:
Akosua Mensah is on a fixed amount.
Kojo Asare worked 170.0 hours.
Esi Owusu made sales of GHS 12000.00.
Yaw Boateng is on a fixed amount.
```

## Question 4: Abstraction – Student Notification Service

### Why is `Notification` an abstract class?

`Notification` is an abstract class because it represents the general idea of a notification and provides shared recipient and message fields, getters and the `send()` method. It also declares abstract methods that each specific notification channel must implement. A general notification is not intended to be created directly; an SMS, email or push notification is created instead.

### Why is `Schedulable` an interface?

`Schedulable` is an interface because it describes a capability: an object can be scheduled. SMS and email notifications have this capability, while push notifications in this assignment do not. An interface allows classes to implement this capability without forcing every notification type to support scheduling.

### What happens if `new Notification(...)` is used in main?

For example:

```java
Notification notification = new Notification("0241234567", "Hello");
```

The compiler reports an error similar to:

```text
error: Notification is abstract; cannot be instantiated
```

An abstract class cannot be instantiated directly. A concrete subclass such as `SmsNotification` must be created instead.

### Test output

```text
SENDING NOTIFICATIONS
Channel: SMS | Recipient: 0241234567 | Message: Your registration is complete... | Cost: GHS 0.05
Channel: Email | Recipient: student@ug.edu.gh | Message: Your course registration c... | Cost: GHS 0.00
Channel: App push | Recipient: tok_1234567890ABC | Message: You have a new notice from t... | Cost: GHS 0.00
FAILED: Invalid recipient for SMS notification (12345).
Channel: SMS | Recipient: 0559876543 | Message: This is a longer SMS message... | Cost: GHS 0.10

Total cost of valid notifications: GHS 0.15

SCHEDULING VALID SCHEDULABLE NOTIFICATIONS
SMS to 0241234567 scheduled for 2027-01-05 09:00.
Email to student@ug.edu.gh scheduled for 2027-01-05 09:00.
SMS to 0559876543 scheduled for 2027-01-05 09:00.
```

## AI-use disclosure

I used ChatGPT as an AI tool to help interpret the assignment instructions, plan the program structure and prepare explanations and test cases. I reviewed the code, run the programs, and make sure it all worked.

## GitHub submission checklist

1. Create a **public** repository named `dcit201-assignment1-java-22459212`.
2. Replace the placeholder repository URL near the top of this README with the actual public repository URL.
3. Add the files and commit the work in stages. The assignment requires at least five commits. Suggested commit messages:
   - `Initial setup: add README and gitignore`
   - `Q1: implement encapsulated MoMo wallet and tests`
   - `Q2: implement vehicle inheritance and fare tests`
   - `Q3: implement employee payroll polymorphism`
   - `Q4: implement notification abstraction and tests`
4. Push all commits to GitHub.
5. Open the repository in a private/incognito browser window to confirm that it is public.
6. On GitHub, select **Code → Download ZIP**.
7. Open the ZIP and confirm that it contains `README.md` and all four question folders.
8. Upload the ZIP file to Sakai before the deadline.

**Reminder:** Review the code and outputs yourself and be ready to explain every line during the lab demonstration.
