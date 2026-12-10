package com.mycompany.week_15_f_activity_2_oop;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 * WEEK 15 - F-ACTIVITY 2 - OOP  (user-input version)
 * All 10 programs in one file. Pick a program from the menu, then type your own values.
 *
 * Compile:  javac -encoding UTF-8 Week15Activity2.java
 * Run:      java Week15Activity2
 *
 * Each program has its own driver class with its own main():
 * AnimalDemo, ShapeDemo, EmployeeDemo, DeliveryDemo, StudentDemo,
 * RentalDemo, BankDemo, LibraryDemo, CheckoutDemo, UtilityBillingDemo.
 */
public class WEEK_15_F_ACTIVITY_2_OOP {

    public static void main(String[] args) {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException e) {
            // keep default output
        }
        while (true) {
            System.out.println();
            System.out.println("===== WEEK 15 - F-ACTIVITY 2 - OOP =====");
            System.out.println("Part A - Easy");
            System.out.println("  1  Animal Sound Simulator");
            System.out.println("  2  Area Calculator");
            System.out.println("  3  Employee Pay Calculator");
            System.out.println("  4  Delivery Fee Calculator");
            System.out.println("  5  Student Grade Calculator");
            System.out.println("Part B - Moderate");
            System.out.println("  6  Vehicle Rental Billing System");
            System.out.println("  7  Bank Account Withdrawal Simulator");
            System.out.println("  8  Library Late Fee System");
            System.out.println("  9  Online Store Checkout System");
            System.out.println(" 10  Campus Utility Billing System");
            System.out.println("  0  Exit");
            int choice = In.integer("Select program (0-10): ", 0, 10);
            System.out.println();
            String[] none = new String[0];
            try {
                switch (choice) {
                    case 1:  System.out.println("--- Program 1: Animal Sound Simulator ---");            AnimalDemo.main(none); break;
                    case 2:  System.out.println("--- Program 2: Area Calculator ---");                   ShapeDemo.main(none); break;
                    case 3:  System.out.println("--- Program 3: Employee Pay Calculator ---");           EmployeeDemo.main(none); break;
                    case 4:  System.out.println("--- Program 4: Delivery Fee Calculator ---");           DeliveryDemo.main(none); break;
                    case 5:  System.out.println("--- Program 5: Student Grade Calculator ---");          StudentDemo.main(none); break;
                    case 6:  System.out.println("--- Program 6: Vehicle Rental Billing System ---");     RentalDemo.main(none); break;
                    case 7:  System.out.println("--- Program 7: Bank Account Withdrawal Simulator ---"); BankDemo.main(none); break;
                    case 8:  System.out.println("--- Program 8: Library Late Fee System ---");           LibraryDemo.main(none); break;
                    case 9:  System.out.println("--- Program 9: Online Store Checkout System ---");      CheckoutDemo.main(none); break;
                    case 10: System.out.println("--- Program 10: Campus Utility Billing System ---");    UtilityBillingDemo.main(none); break;
                    default:
                        System.out.println("Goodbye!");
                        return;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

/** Input and formatting helpers shared by all programs. One Scanner for the whole file. */
final class In {
    private static final Scanner SC = new Scanner(System.in);

    private In() { }

    /** Non-empty text (may contain spaces). */
    static String text(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = SC.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Input must not be empty.");
        }
    }

    /** Any whole number (the class itself decides if it is acceptable). */
    static int integer(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = SC.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a whole number.");
            }
        }
    }

    /** Whole number within min..max. */
    static int integer(String prompt, int min, int max) {
        while (true) {
            int v = integer(prompt);
            if (v >= min && v <= max) return v;
            System.out.println("Invalid input. Enter a value from " + min + " to " + max + ".");
        }
    }

    /** Any number (the class itself decides if it is acceptable). */
    static double decimal(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = SC.nextLine().trim().replace(",", "");
            try {
                double v = Double.parseDouble(s);
                if (!Double.isNaN(v) && !Double.isInfinite(v)) return v;
            } catch (NumberFormatException e) {
                // fall through
            }
            System.out.println("Invalid input. Enter a number.");
        }
    }

    /** Number within min..max. */
    static double decimal(String prompt, double min, double max) {
        while (true) {
            double v = decimal(prompt);
            if (v >= min && v <= max) return v;
            System.out.println("Invalid input. Enter a value from " + num(min) + " to " + num(max) + ".");
        }
    }

    /** Number greater than zero. */
    static double positive(String prompt) {
        while (true) {
            double v = decimal(prompt);
            if (v > 0) return v;
            System.out.println("Invalid input. Value must be greater than 0.");
        }
    }

    /** 15000 -> "15,000.00" */
    static String money(double value) {
        return String.format(Locale.US, "%,.2f", value);
    }

    /** 5.0 -> "5", 2.5 -> "2.5" */
    static String num(double value) {
        if (value == Math.rint(value)) return String.valueOf((long) value);
        return String.valueOf(value);
    }
}

// =====================================================================
// PROGRAM 1: Animal Sound Simulator
// =====================================================================
abstract class Animal {
    private String name;

    public Animal(String name) {
        setName(name);
    }

    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name must not be empty.");
        this.name = name;
    }

    public abstract String makeSound();
}

class Dog extends Animal {
    public Dog(String name) { super(name); }

    @Override
    public String makeSound() { return "Bark"; }
}

class Cat extends Animal {
    public Cat(String name) { super(name); }

    @Override
    public String makeSound() { return "Meow"; }
}

class AnimalDemo {
    public static void main(String[] args) {
        String dogName = In.text("Enter the dog's name: ");
        String catName = In.text("Enter the cat's name: ");
        Animal[] animals = { new Dog(dogName), new Cat(catName) };
        System.out.println();
        for (Animal a : animals) {
            System.out.println(a.getName() + ": " + a.makeSound());
        }
    }
}

// =====================================================================
// PROGRAM 2: Area Calculator
// =====================================================================
abstract class Shape {
    private String name;

    public Shape(String name) { this.name = name; }

    public String getName() { return name; }

    /** Text such as "Rectangle (5 × 4)"; children override to add their dimensions. */
    public String describe() { return name; }

    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        setLength(length);
        setWidth(width);
    }

    public double getLength() { return length; }
    public double getWidth() { return width; }

    public void setLength(double length) {
        if (length <= 0) throw new IllegalArgumentException("Length must be positive.");
        this.length = length;
    }

    public void setWidth(double width) {
        if (width <= 0) throw new IllegalArgumentException("Width must be positive.");
        this.width = width;
    }

    @Override
    public String describe() {
        return getName() + " (" + In.num(length) + " × " + In.num(width) + ")";
    }

    @Override
    public double calculateArea() { return length * width; }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        setRadius(radius);
    }

    public double getRadius() { return radius; }

    public void setRadius(double radius) {
        if (radius <= 0) throw new IllegalArgumentException("Radius must be positive.");
        this.radius = radius;
    }

    @Override
    public String describe() {
        return getName() + " (radius " + In.num(radius) + ")";
    }

    @Override
    public double calculateArea() { return Math.PI * radius * radius; }
}

class ShapeDemo {
    public static void main(String[] args) {
        System.out.println("Rectangle");
        double length = In.positive("  Length: ");
        double width = In.positive("  Width: ");
        System.out.println("Circle");
        double radius = In.positive("  Radius: ");

        Shape[] shapes = { new Rectangle(length, width), new Circle(radius) };
        System.out.println();
        for (Shape s : shapes) {
            System.out.println(s.describe() + ": " + String.format(Locale.US, "%.2f", s.calculateArea()));
        }
    }
}

// =====================================================================
// PROGRAM 3: Employee Pay Calculator
// =====================================================================
abstract class Employee {
    private String employeeId;
    private String name;

    public Employee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }

    /** Extra text shown after the pay; empty by default. */
    public String getPayDetails() { return ""; }

    public abstract double calculatePay();
}

class SalariedEmployee extends Employee {
    private double fixedPay;

    public SalariedEmployee(String employeeId, String name, double fixedPay) {
        super(employeeId, name);
        setFixedPay(fixedPay);
    }

    public double getFixedPay() { return fixedPay; }

    public void setFixedPay(double fixedPay) {
        if (fixedPay < 0) throw new IllegalArgumentException("Fixed pay must not be negative.");
        this.fixedPay = fixedPay;
    }

    @Override
    public double calculatePay() { return fixedPay; }
}

class HourlyEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public HourlyEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        setHoursWorked(hoursWorked);
        setHourlyRate(hourlyRate);
    }

    public double getHoursWorked() { return hoursWorked; }
    public double getHourlyRate() { return hourlyRate; }

    public void setHoursWorked(double hoursWorked) {
        if (hoursWorked < 0) throw new IllegalArgumentException("Hours worked must not be negative.");
        this.hoursWorked = hoursWorked;
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate < 0) throw new IllegalArgumentException("Hourly rate must not be negative.");
        this.hourlyRate = hourlyRate;
    }

    @Override
    public String getPayDetails() {
        return " (" + In.num(hoursWorked) + " hours at PHP " + In.num(hourlyRate) + " per hour)";
    }

    @Override
    public double calculatePay() { return hoursWorked * hourlyRate; }
}

class EmployeeDemo {
    public static void main(String[] args) {
        System.out.println("Salaried employee");
        String id1 = In.text("  Employee ID: ");
        String name1 = In.text("  Name: ");
        double fixedPay = In.decimal("  Fixed pay (PHP): ", 0, 1e12);

        System.out.println("Hourly employee");
        String id2 = In.text("  Employee ID: ");
        String name2 = In.text("  Name: ");
        double hours = In.decimal("  Hours worked: ", 0, 1e6);
        double rate = In.decimal("  Hourly rate (PHP): ", 0, 1e9);

        Employee[] employees = {
            new SalariedEmployee(id1, name1, fixedPay),
            new HourlyEmployee(id2, name2, hours, rate)
        };
        System.out.println();
        for (Employee e : employees) {
            System.out.println(e.getEmployeeId() + " | " + e.getName() + " | PHP "
                    + In.money(e.calculatePay()) + e.getPayDetails());
        }
    }
}

// =====================================================================
// PROGRAM 4: Delivery Fee Calculator
// =====================================================================
abstract class Delivery {
    private String trackingNumber;

    public Delivery(String trackingNumber) { this.trackingNumber = trackingNumber; }

    public String getTrackingNumber() { return trackingNumber; }

    public String getType() { return "Delivery"; }

    /** Extra text shown after the fee; empty by default. */
    public String getFeeDetails() { return ""; }

    public abstract double calculateFee();
}

class StandardDelivery extends Delivery {
    private double baseFee;

    public StandardDelivery(String trackingNumber, double baseFee) {
        super(trackingNumber);
        setBaseFee(baseFee);
    }

    public double getBaseFee() { return baseFee; }

    public void setBaseFee(double baseFee) {
        if (baseFee < 0) throw new IllegalArgumentException("Base fee must not be negative.");
        this.baseFee = baseFee;
    }

    @Override
    public String getType() { return "Standard"; }

    @Override
    public double calculateFee() { return baseFee; }
}

class ExpressDelivery extends Delivery {
    private double baseFee;
    private double expressSurcharge;

    public ExpressDelivery(String trackingNumber, double baseFee, double expressSurcharge) {
        super(trackingNumber);
        setBaseFee(baseFee);
        setExpressSurcharge(expressSurcharge);
    }

    public double getBaseFee() { return baseFee; }
    public double getExpressSurcharge() { return expressSurcharge; }

    public void setBaseFee(double baseFee) {
        if (baseFee < 0) throw new IllegalArgumentException("Base fee must not be negative.");
        this.baseFee = baseFee;
    }

    public void setExpressSurcharge(double expressSurcharge) {
        if (expressSurcharge < 0) throw new IllegalArgumentException("Surcharge must not be negative.");
        this.expressSurcharge = expressSurcharge;
    }

    @Override
    public String getType() { return "Express"; }

    @Override
    public String getFeeDetails() {
        return " (PHP " + In.num(baseFee) + " base fee plus PHP " + In.num(expressSurcharge) + " surcharge)";
    }

    @Override
    public double calculateFee() { return baseFee + expressSurcharge; }
}

class DeliveryDemo {
    public static void main(String[] args) {
        System.out.println("Standard delivery");
        String t1 = In.text("  Tracking number: ");
        double base1 = In.decimal("  Base fee (PHP): ", 0, 1e9);

        System.out.println("Express delivery");
        String t2 = In.text("  Tracking number: ");
        double base2 = In.decimal("  Base fee (PHP): ", 0, 1e9);
        double surcharge = In.decimal("  Express surcharge (PHP): ", 0, 1e9);

        Delivery[] deliveries = {
            new StandardDelivery(t1, base1),
            new ExpressDelivery(t2, base2, surcharge)
        };
        System.out.println();
        for (Delivery d : deliveries) {
            System.out.println(d.getTrackingNumber() + " | " + d.getType() + " | PHP "
                    + In.money(d.calculateFee()) + d.getFeeDetails());
        }
    }
}

// =====================================================================
// PROGRAM 5: Student Grade Calculator
// =====================================================================
abstract class Student {
    private String studentId;
    private String name;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }

    /** Text describing the scores used; empty by default. */
    public String getScoreDetails() { return ""; }

    protected static double checkScore(double score) {
        if (score < 0 || score > 100)
            throw new IllegalArgumentException("Score must be from 0 to 100.");
        return score;
    }

    public abstract double calculateGrade();
}

class LectureStudent extends Student {
    private double quizScore;
    private double examScore;

    public LectureStudent(String studentId, String name, double quizScore, double examScore) {
        super(studentId, name);
        setQuizScore(quizScore);
        setExamScore(examScore);
    }

    public double getQuizScore() { return quizScore; }
    public double getExamScore() { return examScore; }

    public void setQuizScore(double quizScore) { this.quizScore = checkScore(quizScore); }
    public void setExamScore(double examScore) { this.examScore = checkScore(examScore); }

    @Override
    public String getScoreDetails() {
        return " (quiz " + In.num(quizScore) + ", exam " + In.num(examScore) + ")";
    }

    @Override
    public double calculateGrade() { return quizScore * 0.40 + examScore * 0.60; }
}

class LabStudent extends Student {
    private double activityScore;
    private double practicalScore;

    public LabStudent(String studentId, String name, double activityScore, double practicalScore) {
        super(studentId, name);
        setActivityScore(activityScore);
        setPracticalScore(practicalScore);
    }

    public double getActivityScore() { return activityScore; }
    public double getPracticalScore() { return practicalScore; }

    public void setActivityScore(double activityScore) { this.activityScore = checkScore(activityScore); }
    public void setPracticalScore(double practicalScore) { this.practicalScore = checkScore(practicalScore); }

    @Override
    public String getScoreDetails() {
        return " (activity " + In.num(activityScore) + ", practical " + In.num(practicalScore) + ")";
    }

    @Override
    public double calculateGrade() { return activityScore * 0.50 + practicalScore * 0.50; }
}

class StudentDemo {
    public static void main(String[] args) {
        System.out.println("Lecture student (quiz 40%, exam 60%)");
        String id1 = In.text("  Student ID: ");
        String name1 = In.text("  Name: ");
        double quiz = In.decimal("  Quiz score (0-100): ", 0, 100);
        double exam = In.decimal("  Exam score (0-100): ", 0, 100);

        System.out.println("Lab student (activity 50%, practical 50%)");
        String id2 = In.text("  Student ID: ");
        String name2 = In.text("  Name: ");
        double activity = In.decimal("  Activity score (0-100): ", 0, 100);
        double practical = In.decimal("  Practical score (0-100): ", 0, 100);

        Student[] students = {
            new LectureStudent(id1, name1, quiz, exam),
            new LabStudent(id2, name2, activity, practical)
        };
        System.out.println();
        for (Student s : students) {
            System.out.println(s.getStudentId() + " | " + s.getName() + " | "
                    + String.format(Locale.US, "%.2f", s.calculateGrade()) + s.getScoreDetails());
        }
    }
}

// =====================================================================
// PROGRAM 6: Vehicle Rental Billing System
// =====================================================================
abstract class RentalVehicle {
    private String plateNumber;
    private int rentalDays;

    public RentalVehicle(String plateNumber, int rentalDays) {
        this.plateNumber = plateNumber;
        setRentalDays(rentalDays);
    }

    public String getPlateNumber() { return plateNumber; }
    public int getRentalDays() { return rentalDays; }

    public void setRentalDays(int rentalDays) {
        if (rentalDays < 1)
            throw new IllegalArgumentException("Rental period must be at least one day.");
        this.rentalDays = rentalDays;
    }

    public String getType() { return "Vehicle"; }

    public abstract double calculateRentalCost();
}

class Car extends RentalVehicle {
    private static final double DAILY_RATE = 1500;

    public Car(String plateNumber, int rentalDays) { super(plateNumber, rentalDays); }

    @Override
    public String getType() { return "Car"; }

    @Override
    public double calculateRentalCost() { return DAILY_RATE * getRentalDays(); }
}

class Motorcycle extends RentalVehicle {
    private static final double DAILY_RATE = 600;
    private static final double DISCOUNT = 0.10;
    private static final int DISCOUNT_MIN_DAYS = 3;

    public Motorcycle(String plateNumber, int rentalDays) { super(plateNumber, rentalDays); }

    @Override
    public String getType() { return "Motorcycle"; }

    @Override
    public double calculateRentalCost() {
        double charge = DAILY_RATE * getRentalDays();
        if (getRentalDays() >= DISCOUNT_MIN_DAYS) charge -= charge * DISCOUNT;
        return charge;
    }
}

class Van extends RentalVehicle {
    private static final double DAILY_RATE = 2000;
    private static final double CLEANING_FEE = 500;

    public Van(String plateNumber, int rentalDays) { super(plateNumber, rentalDays); }

    @Override
    public String getType() { return "Van"; }

    @Override
    public double calculateRentalCost() { return DAILY_RATE * getRentalDays() + CLEANING_FEE; }
}

class RentalDemo {
    private static RentalVehicle readVehicle(int kind, String label) {
        while (true) {
            System.out.println(label);
            String plate = In.text("  Plate number: ");
            int days = In.integer("  Rental days: ");
            try {
                if (kind == 0) return new Car(plate, days);
                if (kind == 1) return new Motorcycle(plate, days);
                return new Van(plate, days);
            } catch (IllegalArgumentException e) {
                System.out.println("  Rejected: " + e.getMessage() + " Please enter it again.");
            }
        }
    }

    public static void main(String[] args) {
        RentalVehicle[] vehicles = new RentalVehicle[3];
        vehicles[0] = readVehicle(0, "Car");
        vehicles[1] = readVehicle(1, "Motorcycle");
        vehicles[2] = readVehicle(2, "Van");

        double total = 0;
        System.out.println();
        for (int i = 0; i < vehicles.length; i++) {
            double cost = vehicles[i].calculateRentalCost();
            total += cost;
            System.out.println(vehicles[i].getType() + " " + vehicles[i].getPlateNumber() + " ("
                    + vehicles[i].getRentalDays() + (vehicles[i].getRentalDays() == 1 ? " day" : " days")
                    + "): PHP " + In.money(cost));
        }
        System.out.println("Combined total: PHP " + In.money(total));
    }
}

// =====================================================================
// PROGRAM 7: Bank Account Withdrawal Simulator
// =====================================================================
abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double openingBalance) {
        if (openingBalance < 0)
            throw new IllegalArgumentException("Opening balance must not be negative.");
        this.accountNumber = accountNumber;
        this.balance = openingBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    public String getType() { return "Account"; }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Deposit must be positive.");
        balance += amount;
    }

    /** Deducts a valid amount (positive and not above the balance). */
    protected void debit(double amount) {
        if (amount <= 0 || amount > balance)
            throw new IllegalArgumentException("Invalid debit amount.");
        balance -= amount;
    }

    public abstract boolean withdraw(double amount);
}

class SavingsAccount extends BankAccount {
    private static final double MINIMUM_BALANCE = 500;

    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public String getType() { return "Savings"; }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() - amount < MINIMUM_BALANCE) return false;
        debit(amount);
        return true;
    }
}

class CheckingAccount extends BankAccount {
    private static final double FEE = 20;

    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    public String getType() { return "Checking"; }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || getBalance() < amount + FEE) return false;
        debit(amount + FEE);
        return true;
    }
}

class BankDemo {
    private static void showBalances(BankAccount[] accounts) {
        for (int i = 0; i < accounts.length; i++) {
            System.out.println((i + 1) + " " + accounts[i].getType() + " " + accounts[i].getAccountNumber()
                    + ": PHP " + In.money(accounts[i].getBalance()));
        }
    }

    public static void main(String[] args) {
        double savingsOpening = In.decimal("Savings opening balance (PHP, 0 or more): ", 0, 1e12);
        double checkingOpening = In.decimal("Checking opening balance (PHP, 0 or more): ", 0, 1e12);
        BankAccount[] accounts = {
            new SavingsAccount("SA-001", savingsOpening),
            new CheckingAccount("CA-001", checkingOpening)
        };
        System.out.println("Savings keeps at least PHP 500 after a withdrawal; Checking charges a PHP 20 fee.");

        while (true) {
            System.out.println();
            showBalances(accounts);
            System.out.println("1 Withdraw 2 Deposit 3 Show balances 0 Back");
            int choice = In.integer("Choice: ", 0, 3);
            if (choice == 0) return;
            if (choice == 3) continue;

            int idx = In.integer("Account (1 Savings, 2 Checking): ", 1, 2) - 1;
            BankAccount acc = accounts[idx];
            double amount = In.decimal("Amount (PHP): ");
            if (choice == 1) {
                boolean ok = acc.withdraw(amount);
                System.out.println(acc.getType() + ": PHP " + In.money(acc.getBalance())
                        + (ok ? " after the withdrawal" : " (withdrawal rejected, balance unchanged)"));
            } else {
                try {
                    acc.deposit(amount);
                    System.out.println(acc.getType() + ": PHP " + In.money(acc.getBalance()) + " after the deposit");
                } catch (IllegalArgumentException e) {
                    System.out.println("Deposit rejected: " + e.getMessage());
                }
            }
        }
    }
}

// =====================================================================
// PROGRAM 8: Library Late Fee System
// =====================================================================
abstract class LibraryItem {
    private String itemId;
    private String title;
    private int daysOverdue;

    public LibraryItem(String itemId, String title, int daysOverdue) {
        this.itemId = itemId;
        this.title = title;
        setDaysOverdue(daysOverdue);
    }

    public String getItemId() { return itemId; }
    public String getTitle() { return title; }
    public int getDaysOverdue() { return daysOverdue; }

    public void setDaysOverdue(int daysOverdue) {
        if (daysOverdue < 0)
            throw new IllegalArgumentException("Days overdue must not be negative.");
        this.daysOverdue = daysOverdue;
    }

    public String getType() { return "Item"; }

    public abstract double calculateLateFee();
}

class Book extends LibraryItem {
    private static final double RATE_PER_DAY = 5;

    public Book(String itemId, String title, int daysOverdue) { super(itemId, title, daysOverdue); }

    @Override
    public String getType() { return "Book"; }

    @Override
    public double calculateLateFee() { return RATE_PER_DAY * getDaysOverdue(); }
}

class Magazine extends LibraryItem {
    private static final double RATE_PER_DAY = 3;
    private static final double MAX_FEE = 30;

    public Magazine(String itemId, String title, int daysOverdue) { super(itemId, title, daysOverdue); }

    @Override
    public String getType() { return "Magazine"; }

    @Override
    public double calculateLateFee() {
        return Math.min(RATE_PER_DAY * getDaysOverdue(), MAX_FEE);
    }
}

class DVD extends LibraryItem {
    private static final double RATE_PER_DAY = 10;

    public DVD(String itemId, String title, int daysOverdue) { super(itemId, title, daysOverdue); }

    @Override
    public String getType() { return "DVD"; }

    @Override
    public double calculateLateFee() { return RATE_PER_DAY * getDaysOverdue(); }
}

class LibraryDemo {
    public static void main(String[] args) {
        int count = In.integer("How many items? (1-50): ", 1, 50);
        ArrayList<LibraryItem> items = new ArrayList<LibraryItem>();

        for (int n = 1; n <= count; n++) {
            while (true) {
                System.out.println("Item " + n);
                int type = In.integer("  Type (1 Book, 2 Magazine, 3 DVD): ", 1, 3);
                String id = In.text("  Item ID: ");
                String title = In.text("  Title: ");
                int days = In.integer("  Days overdue: ");
                try {
                    if (type == 1) items.add(new Book(id, title, days));
                    else if (type == 2) items.add(new Magazine(id, title, days));
                    else items.add(new DVD(id, title, days));
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("  Rejected: " + e.getMessage() + " Please enter this item again.");
                }
            }
        }

        double total = 0;
        int withFee = 0;
        System.out.println();
        for (int i = 0; i < items.size(); i++) {
            LibraryItem item = items.get(i);
            double fee = item.calculateLateFee();
            total += fee;
            if (fee > 0) withFee++;
            int days = item.getDaysOverdue();
            System.out.println(item.getType() + " \"" + item.getTitle() + "\" (" + days
                    + (days == 1 ? " day" : " days") + "): PHP " + In.money(fee));
        }
        System.out.println("Total: PHP " + In.money(total) + " across " + withFee
                + (withFee == 1 ? " item" : " items"));
    }
}

// =====================================================================
// PROGRAM 9: Online Store Checkout System
// =====================================================================
abstract class Product {
    private String name;
    private double unitPrice;
    private int quantity;

    public Product(String name, double unitPrice, int quantity) {
        if (unitPrice < 0) throw new IllegalArgumentException("Unit price must not be negative.");
        if (quantity < 1) throw new IllegalArgumentException("Quantity must be at least 1.");
        this.name = name;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public String getName() { return name; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }

    public double getBaseSubtotal() { return unitPrice * quantity; }

    /** Extra text inside the brackets after the quantity and price; empty by default. */
    public String getPricingNote() { return ""; }

    public abstract double calculateSubtotal();
}

class RegularProduct extends Product {
    public RegularProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public double calculateSubtotal() { return getBaseSubtotal(); }
}

class DiscountedProduct extends Product {
    private double discountPercent;

    public DiscountedProduct(String name, double unitPrice, int quantity, double discountPercent) {
        super(name, unitPrice, quantity);
        setDiscountPercent(discountPercent);
    }

    public double getDiscountPercent() { return discountPercent; }

    public void setDiscountPercent(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100)
            throw new IllegalArgumentException("Discount must be from 0 to 100 percent.");
        this.discountPercent = discountPercent;
    }

    @Override
    public String getPricingNote() { return ", " + In.num(discountPercent) + "% off"; }

    @Override
    public double calculateSubtotal() {
        return getBaseSubtotal() * (1 - discountPercent / 100.0);
    }
}

class BundleProduct extends Product {
    private static final int GROUP_SIZE = 3;
    private static final int CHARGED_PER_GROUP = 2;

    public BundleProduct(String name, double unitPrice, int quantity) {
        super(name, unitPrice, quantity);
    }

    @Override
    public String getPricingNote() { return ", buy 2 get 1 free per 3"; }

    @Override
    public double calculateSubtotal() {
        int groups = getQuantity() / GROUP_SIZE;
        int remaining = getQuantity() % GROUP_SIZE;
        int chargedUnits = groups * CHARGED_PER_GROUP + remaining;
        return chargedUnits * getUnitPrice();
    }
}

class CheckoutDemo {
    public static void main(String[] args) {
        int count = In.integer("How many products? (1-50): ", 1, 50);
        ArrayList<Product> cart = new ArrayList<Product>();

        for (int n = 1; n <= count; n++) {
            while (true) {
                System.out.println("Product " + n);
                int type = In.integer("  Type (1 Regular, 2 Discounted, 3 Bundle): ", 1, 3);
                String name = In.text("  Name: ");
                double price = In.decimal("  Unit price (PHP): ");
                int qty = In.integer("  Quantity: ");
                double discount = 0;
                if (type == 2) discount = In.decimal("  Discount percent (0-100): ");
                try {
                    if (type == 1) cart.add(new RegularProduct(name, price, qty));
                    else if (type == 2) cart.add(new DiscountedProduct(name, price, qty, discount));
                    else cart.add(new BundleProduct(name, price, qty));
                    break;
                } catch (IllegalArgumentException e) {
                    System.out.println("  Rejected: " + e.getMessage() + " Please enter this product again.");
                }
            }
        }

        double grandTotal = 0;
        System.out.println();
        for (int i = 0; i < cart.size(); i++) {
            Product p = cart.get(i);
            double subtotal = p.calculateSubtotal();
            grandTotal += subtotal;
            System.out.println(p.getName() + " (" + p.getQuantity() + " × PHP " + In.num(p.getUnitPrice())
                    + p.getPricingNote() + "): PHP " + In.money(subtotal));
        }
        System.out.println("Grand total: PHP " + In.money(grandTotal));
    }
}

// =====================================================================
// PROGRAM 10: Campus Utility Billing System
// =====================================================================
abstract class UtilityAccount {
    private String accountNumber;
    private String accountHolder;

    public UtilityAccount(String accountNumber, String accountHolder) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }

    public String getType() { return "Utility"; }

    /** Text such as "120 kWh"; children override. */
    public String getUsageLabel() { return ""; }

    protected static double checkUsage(double usage) {
        if (usage < 0) throw new IllegalArgumentException("Usage must not be negative.");
        return usage;
    }

    public abstract double calculateBill();
}

class ElectricityAccount extends UtilityAccount {
    private double kwhUsed;

    public ElectricityAccount(String accountNumber, String accountHolder, double kwhUsed) {
        super(accountNumber, accountHolder);
        setKwhUsed(kwhUsed);
    }

    public double getKwhUsed() { return kwhUsed; }

    public void setKwhUsed(double kwhUsed) { this.kwhUsed = checkUsage(kwhUsed); }

    @Override
    public String getType() { return "Electricity"; }

    @Override
    public String getUsageLabel() { return In.num(kwhUsed) + " kWh"; }

    @Override
    public double calculateBill() {
        double first = Math.min(kwhUsed, 100);
        double extra = Math.max(kwhUsed - 100, 0);
        return first * 10 + extra * 15;
    }
}

class WaterAccount extends UtilityAccount {
    private double cubicMeters;

    public WaterAccount(String accountNumber, String accountHolder, double cubicMeters) {
        super(accountNumber, accountHolder);
        setCubicMeters(cubicMeters);
    }

    public double getCubicMeters() { return cubicMeters; }

    public void setCubicMeters(double cubicMeters) { this.cubicMeters = checkUsage(cubicMeters); }

    @Override
    public String getType() { return "Water"; }

    @Override
    public String getUsageLabel() { return In.num(cubicMeters) + " m³"; }

    @Override
    public double calculateBill() {
        double first = Math.min(cubicMeters, 10);
        double extra = Math.max(cubicMeters - 10, 0);
        return first * 20 + extra * 35;
    }
}

class InternetAccount extends UtilityAccount {
    private double gbUsed;

    public InternetAccount(String accountNumber, String accountHolder, double gbUsed) {
        super(accountNumber, accountHolder);
        setGbUsed(gbUsed);
    }

    public double getGbUsed() { return gbUsed; }

    public void setGbUsed(double gbUsed) { this.gbUsed = checkUsage(gbUsed); }

    @Override
    public String getType() { return "Internet"; }

    @Override
    public String getUsageLabel() { return In.num(gbUsed) + " GB"; }

    @Override
    public double calculateBill() {
        double extra = Math.max(gbUsed - 100, 0);
        return 999 + extra * 10;
    }
}

class UtilityBillingDemo {
    private static UtilityAccount readAccount(int kind, String label, String unit) {
        while (true) {
            System.out.println(label);
            String number = In.text("  Account number: ");
            String holder = In.text("  Account holder: ");
            double usage = In.decimal("  Usage (" + unit + "): ");
            try {
                if (kind == 0) return new ElectricityAccount(number, holder, usage);
                if (kind == 1) return new WaterAccount(number, holder, usage);
                return new InternetAccount(number, holder, usage);
            } catch (IllegalArgumentException e) {
                System.out.println("  Rejected: " + e.getMessage() + " Please enter it again.");
            }
        }
    }

    public static void main(String[] args) {
        UtilityAccount[] accounts = new UtilityAccount[3];
        accounts[0] = readAccount(0, "Electricity account", "kWh");
        accounts[1] = readAccount(1, "Water account", "m³");
        accounts[2] = readAccount(2, "Internet account", "GB");

        UtilityAccount highest = accounts[0];
        System.out.println();
        for (int i = 0; i < accounts.length; i++) {
            UtilityAccount a = accounts[i];
            if (a.calculateBill() > highest.calculateBill()) highest = a;
            System.out.println(a.getType() + " (" + a.getUsageLabel() + ") - " + a.getAccountHolder()
                    + ": PHP " + In.money(a.calculateBill()));
        }
        System.out.println("Highest bill: " + highest.getType() + ", PHP " + In.money(highest.calculateBill()));
    }
}