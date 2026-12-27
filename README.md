# dcit201-assignment-java-22486614
Name: Naa Densua Otoo Nartey
Student Id : 22486614
public repository : https://github.com/naadensua-01/dcit201-assignment-java-22486614

Question 1
HOW TO RUN
cd q1-encapsulation
javac *.java
java WalletTest

OUTPUT
--- Deposits ---
Deposit 8000: true
Deposit -50: false
Deposit 0: false
--- Withdrawals ---
Withdraw 100, wrong PIN: false
Withdraw 0: false
Withdraw 500: true
--- Transfers ---
Transfer 300 to Kofi: true
Transfer to null: false
Transfer to same wallet: false
--- Limits ---
Kofi withdraws 1000 (more than balance): false
Ama withdraws 4500 (breaks daily limit): false
--- Change PIN ---
Wrong old PIN: false
New PIN too short: false
Correct change: true
Withdraw 100 with old PIN: false
Withdraw 100 with new PIN: true
--- Invalid wallets ---
Caught: Phone number must be 10 digits starting with 0
Caught: PIN must be exactly 4 digits
--- Final details ---
Ama Mensah (024****567): GHS 7100.00
Kofi Boateng (020****543): GHS 300.00
Ama's name: Ama Mensah
Ama's phone: 0244123567
Ama's balance: 7100.0
Ama's transactions: 4
Kofi's transactions: 1

SUB-QUESTIONS
a.Why theres no setBalance() and no getPin()....
Answer:The balance should only change through deposit(), withdraw() and transfer(), because these methods check the rules. A setBalance() method would let any code skip those checks whiles the PIN is a secret and other code never needs to read it. The class checks a PIN itself inside withdraw() and changePin().

b.What could go wrong if the balance were public....
Answer:Any code could write wallet.balance = 1000000; to create money, or wallet.balance = -500; to make an impossible balance. It would also avoid the PIN check, the daily limit and the transaction count.



QUESTION 2
HOW TO RUN
cd q2-encapsulation
javac *.java
java VehicleTest

OUTPUT
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00

Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00

Reg: AS-2468-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00

Reg: GW-1357-25 | Capacity: 30 | Company: VIP Transport | Wi-Fi: Yes
Fare for 20 km: GHS 75.00

Reg: GE-1111-21 | Capacity: 4 | A/C: No
Fare for 20 km: GHS 40.00

Company: STC
Registration: AS-2468-22
Capacity: 45

SUB-QUESTIONS
a.Class Hierachy
Vehicle
|-- Trotro
|-- Taxi
|--IntercityBus
        |----VipBus

b. Overriding getRegistrationNumber() in Taxi
  Complier Error
  Taxi.java:28: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error

Explanation: getRegistrationNumber() is declared final in Vehicle. A final method cannot be overridden by a subclass, so the compiler rejects it. This makes sure every vehicle reports its real registration number.

Question 3
HOW TO RUN
cd q3-polymorphism
javac *.java
java PayrollTest

OUTPUT
--- Staff ---
S001 | Akua Owusu | Salaried | GHS 4000.00
H002 | Kwame Asare | Hourly | GHS 3500.00
C003 | Efua Sackey | Commission | GHS 2000.00
I004 | Yaw Darko | Intern | GHS 1200.00

Total payroll: GHS 10700.00

--- Bonus for Akua Owusu (S001) ---
Default 10%: GHS 400.00
15%: GHS 600.00

--- Descriptions ---
Akua Owusu is on a fixed amount.
Kwame Asare worked 170.0 hours.
Efua Sackey sold goods worth GHS 10000.0.
Yaw Darko is on a fixed amount.

--- No overtime ---
H005 | Abena Ofori | Hourly | GHS 2000.00

SUB-QUESTION
a.Complie-time polymorphism(method overloading):Payroll has two methods named calculateBonus, one with (Employee e) and one with (Employee e, double percent). The compiler chooses between them by looking at the arguments.
b.Run-time polymorphism (method overriding):HourlyEmployee, CommissionEmployee and Intern override getRole(). HourlyEmployee and CommissionEmployee also override calculatePay(). The calls inside toString() and totalPayroll() run the version that belongs to the actual object.
c. Why does each employee print the correct role? The array type Employee[] only decides which methods we are allowed to call. When the program runs, Java looks at the real object in each position (for example an Intern) and calls that class's getRole(). This is called dynamic method dispatch.


Question 4
HOW TO RUN
cd q4-abstraction
javac *.java
java NotificationTest

OUTPUT
--- Sending ---
SMS to 0244123567: Exams start on Monday. (Cost: GHS 0.05)
SMS to 0209876543: Please read this. Please read ... (Cost: GHS 0.10)
FAILED: invalid recipient for SMS: 12345
Email to ama@gmail.com: Your course registration has b... (Cost: GHS 0.00)
FAILED: invalid recipient for Email: kofi.gmail.com
Push to tok_abc12345: Lecture moved to Room 4. (Cost: GHS 0.00)
FAILED: invalid recipient for Push: tok_1

Total cost: GHS 0.15

--- Scheduling ---
SMS to 0244123567 scheduled for 2027-01-11 08:00
SMS to 0209876543 scheduled for 2027-01-11 08:00
Email to ama@gmail.com scheduled for 2027-01-11 08:00

SUB-QUESTION
a. Complier error
  NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0244123567", "Hi");
                         ^
1 error
Explanation: Notification is abstract. It has methods with no body (getChannel(), isValidRecipient() and getCost()), so Java cannot create an object from it. We can only create objects of its subclasses. I removed the line afterwards.

b. Why is Notification an abstract class? All notifications share data (recipient and message) and shared code (the getters and send()). An abstract class can hold these, while leaving the channel-specific methods for each subclass to write.

c.Why is Schedulable an interface? Scheduling is an extra ability that only some notifications have. SMS and email can be scheduled, but push notifications cannot. A class can extend only one class, but it can also implement interfaces, so an interface suits an optional ability.


DECLARATION
I used AI to help understand some difficult aspects and also suggest some methods for testing and also some techniques in Java i havent learnt.