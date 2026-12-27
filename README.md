
# DCIT 201 Assignment 1 - Java OOP

Name: Ibrahim Nadia Olabimpe
Student ID:22490463 
GitHub Repository: https://github.com/Nadia-NIO/dcit201-assignment1-java-22490463 

## Question 1 - Encapsulation
Implemented a Mobile Money Wallet using private fields, constructors,
getters and controlled methods.

Why is there no setBalance() or getPin()?
There is no setBalance() because the balance should only change through a withdrawal, deposit, and transfers. 
There is no getPin() because exposing the PIN would allow anyone to access the Pin which weakens security.

Risk of a public balance field:
Anyone can change the balance directly without following the transaction rules.

## Question 2 - Inheritance
Vehicle is the parent class. Trotro, Taxi and IntercityBus extend Vehicle whiles VipBus extends from IntercityBus.

Vehicle
-Trotro 
-Taxi
-IntercityBus
-VipBus

Why can't getRegistrationNumber() be overridden?
It is declared as a constant using final in Vehicle, so subclasses cannot override it.

## Question 3 - Polymorphism
Method overloading is compile-time polymorphism, calculateBonus() methods show it.

Method overriding is runtime polymorphism, different employee classes provide their own calculatePay() and getRole() implementations.

An Employee array can store different employee objects because they inherit from Employee.

## Question 4 - Abstraction
Notification is an abstract class because it provides similar fields and behaviour for all notification types.

Schedulable is an interface because it defines a behaviour that SMS and email notifications implement.

Why can't Notification be instantiated?
An abstract class cannot be instantiated directly because it must be extended by a concrete subclass.

## How to Run

Open a question's folder in the terminal.

Compile:
javac *.java

Run:
java WalletTest
java VehicleTest
java PayrollTest
java NotificationTest

Run each test program from its own question folder.

## AI Tool Declaration
I used ChatGPT to help explain some items in java, breakdown what the assignments meant, I gave it my code to go throught and debug it and explain why my code was wrong.  I also used it to complete some of my code...
