package com.mycompany.week_14_f_activity_1_java_array;

import java.util.Scanner;

/**
 * WEEK 14 - F_ACTIVITY 1 - Java Array
 * All 10 programs in one file with a selection menu.
 * Uses only arrays, loops, conditionals, methods and Scanner
 * (no ArrayList, collections, streams or built-in sorting).
 */
public class WEEK_14_F_ACTIVITY_1_Java_Array {

    static Scanner sc = new Scanner(System.in);

    // ------------------------------------------------------------------
    // Input helper: validates range and reprompts after invalid input
    // ------------------------------------------------------------------
    static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Invalid input. Enter a whole number from " + min + " to " + max + ".");
                continue;
            }
            int v = sc.nextInt();
            if (v < min || v > max) {
                System.out.println("Invalid input. Enter a value from " + min + " to " + max + ".");
                continue;
            }
            return v;
        }
    }

    // ------------------------------------------------------------------
    // MAIN MENU
    // ------------------------------------------------------------------
    public static void main(String[] args) {
        while (true) {
            System.out.println();
            System.out.println("===== JAVA ARRAY PROGRAM ACTIVITIES =====");
            System.out.println(" 1  Exam Score Statistics");
            System.out.println(" 2  Store Stock Reorder Report");
            System.out.println(" 3  Branch Sales Matrix");
            System.out.println(" 4  Classroom Seat Booking");
            System.out.println(" 5  Temperature Monitoring");
            System.out.println(" 6  Shopping Cart and Checkout");
            System.out.println(" 7  Warehouse Stock Transfers");
            System.out.println(" 8  Student Performance Analyzer");
            System.out.println(" 9  Consecutive Theater Reservations");
            System.out.println("10  Weekly Inventory and Lost Sales");
            System.out.println(" 0  Exit");
            int choice = readInt("Select program: ", 0, 10);
            System.out.println();
            switch (choice) {
                case 1: program1(); break;
                case 2: program2(); break;
                case 3: program3(); break;
                case 4: program4(); break;
                case 5: program5(); break;
                case 6: program6(); break;
                case 7: program7(); break;
                case 8: program8(); break;
                case 9: program9(); break;
                case 10: program10(); break;
                default:
                    System.out.println("Goodbye!");
                    return;
            }
        }
    }

    // ------------------------------------------------------------------
    // PROGRAM 1: Exam Score Statistics
    // ------------------------------------------------------------------
    static void program1() {
        System.out.println("------------Program 1------------");
        int n = readInt("Students: ", 1, 50);
        int[] scores = new int[n];
        for (int i = 0; i < n; i++) {
            scores[i] = readInt("Score " + (i + 1) + ": ", 0, 100);
        }
        int sum = 0, highest = scores[0], lowest = scores[0], passed = 0, failed = 0;
        for (int i = 0; i < n; i++) {
            sum += scores[i];
            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
            if (scores[i] >= 75) passed++; else failed++;
        }
        System.out.printf("Average: %.2f%n", (double) sum / n);
        System.out.println("Highest: " + highest + " Lowest: " + lowest);
        System.out.println("Passed: " + passed + " Failed: " + failed);
        System.out.print("Top student numbers:");
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) System.out.print(" " + (i + 1));
        }
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PROGRAM 2: Store Stock Reorder Report
    // ------------------------------------------------------------------
    static void program2() {
        System.out.println("------------Program 2------------");
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4];
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        for (int i = 0; i < 4; i++) {
            stock[i] = readInt(names[i] + " stock: ", 0, 10000);
        }
        int totalStock = 0, totalOrder = 0;
        for (int i = 0; i < 4; i++) {
            totalStock += stock[i];
            if (stock[i] <= reorder[i]) {
                int order = target[i] - stock[i];
                totalOrder += order;
                System.out.println(names[i] + " stock = " + stock[i] + " order = " + order);
            } else {
                System.out.println(names[i] + " stock = " + stock[i] + " no reorder needed");
            }
        }
        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalOrder);
    }

    // ------------------------------------------------------------------
    // PROGRAM 3: Branch Sales Matrix
    // ------------------------------------------------------------------
    static void program3() {
        System.out.println("------------Program 3------------");
        int[][] sales = new int[3][5];
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 5; c++) {
                sales[r][c] = readInt("Branch " + (r + 1) + " day " + (c + 1) + ": ", 0, 1000000);
            }
        }
        long[] branchTotal = new long[3];
        long[] dayTotal = new long[5];
        long grand = 0;
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 5; c++) {
                branchTotal[r] += sales[r][c];
                dayTotal[c] += sales[r][c];
                grand += sales[r][c];
            }
        }
        for (int r = 0; r < 3; r++) System.out.println("Branch " + (r + 1) + " PHP " + branchTotal[r]);
        for (int c = 0; c < 5; c++) System.out.println("Day " + (c + 1) + " PHP " + dayTotal[c]);
        System.out.println("Grand total PHP " + grand);
        long max = branchTotal[0];
        for (int r = 1; r < 3; r++) if (branchTotal[r] > max) max = branchTotal[r];
        System.out.print("Top branch:");
        for (int r = 0; r < 3; r++) if (branchTotal[r] == max) System.out.print(" " + (r + 1));
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PROGRAM 4: Classroom Seat Booking
    // ------------------------------------------------------------------
    static void printSeats(int[][] seats) {
        int available = 0;
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 5; c++) {
                System.out.print(seats[r][c] + " ");
                if (seats[r][c] == 0) available++;
            }
            System.out.println();
        }
        System.out.println("Available: " + available);
    }

    static void program4() {
        System.out.println("------------Program 4------------");
        int[][] seats = new int[4][5];
        while (true) {
            System.out.println("1 Book 2 Cancel 3 Display 0 Exit");
            int choice = readInt("Choice: ", 0, 3);
            if (choice == 0) return;
            if (choice == 1 || choice == 2) {
                int row = readInt("Row: ", 1, 4) - 1;
                int col = readInt("Column: ", 1, 5) - 1;
                if (choice == 1) {
                    if (seats[row][col] == 1) System.out.println("Seat is already booked. No change made.");
                    else seats[row][col] = 1;
                } else {
                    if (seats[row][col] == 0) System.out.println("Seat is already empty. No change made.");
                    else seats[row][col] = 0;
                }
            }
            printSeats(seats);
        }
    }

    // ------------------------------------------------------------------
    // PROGRAM 5: Temperature Monitoring
    // ------------------------------------------------------------------
    static void program5() {
        System.out.println("------------Program 5------------");
        int[][] t = new int[3][4];
        for (int s = 0; s < 3; s++) {
            int sum = 0;
            for (int p = 0; p < 4; p++) {
                t[s][p] = readInt("Sensor " + (s + 1) + " period " + (p + 1) + ": ", -20, 60);
                sum += t[s][p];
            }
            System.out.printf("Sensor %d average: %.2f%n", s + 1, sum / 4.0);
        }
        int max = t[0][0];
        for (int s = 0; s < 3; s++)
            for (int p = 0; p < 4; p++)
                if (t[s][p] > max) max = t[s][p];
        System.out.println("Maximum temperature: " + max);
        boolean anyAlert = false;
        for (int s = 0; s < 3; s++) {
            for (int p = 0; p < 4; p++) {
                if (t[s][p] > 35) {
                    System.out.println("ALERT sensor " + (s + 1) + " period " + (p + 1) + " temperature " + t[s][p]);
                    anyAlert = true;
                }
            }
        }
        if (!anyAlert) System.out.println("No readings above 35.");
        for (int s = 0; s < 3; s++)
            for (int p = 0; p < 4; p++)
                if (t[s][p] == max) System.out.println("Maximum at sensor " + (s + 1) + " period " + (p + 1));
    }

    // ------------------------------------------------------------------
    // PROGRAM 6: Shopping Cart and Checkout
    // ------------------------------------------------------------------
    static String pesos(long centavos) {
        long c = centavos % 100;
        return (centavos / 100) + "." + (c < 10 ? "0" : "") + c;
    }

    static void program6() {
        System.out.println("------------Program 6------------");
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[4];
        while (true) {
            for (int i = 0; i < 4; i++) {
                System.out.println((i + 1) + " " + names[i] + " PHP " + prices[i]
                        + " stock = " + stock[i] + " cart = " + cart[i]);
            }
            System.out.println("1 Add 2 Remove 3 View 4 Pay 0 Cancel");
            int choice = readInt("Choice: ", 0, 4);
            if (choice == 0) {
                System.out.println("Sale cancelled. Stock unchanged.");
                return;
            }
            if (choice == 1) {
                int p = readInt("Product number: ", 1, 4) - 1;
                int q = readInt("Quantity: ", 1, 10000);
                if (cart[p] + q > stock[p]) {
                    System.out.println("Rejected: quantity exceeds available stock.");
                } else {
                    cart[p] += q;
                }
            } else if (choice == 2) {
                int p = readInt("Product number: ", 1, 4) - 1;
                int q = readInt("Quantity: ", 1, 10000);
                if (q > cart[p]) {
                    System.out.println("Rejected: removal exceeds quantity in cart.");
                } else {
                    cart[p] -= q;
                }
            } else {
                long subtotal = 0;
                for (int i = 0; i < 4; i++) subtotal += (long) cart[i] * prices[i];
                if (choice == 3) {
                    boolean empty = true;
                    for (int i = 0; i < 4; i++) {
                        if (cart[i] > 0) {
                            empty = false;
                            System.out.println(names[i] + " x " + cart[i] + " = PHP " + (cart[i] * prices[i]));
                        }
                    }
                    if (empty) System.out.println("Cart is empty.");
                    else System.out.println("Subtotal PHP " + subtotal);
                } else { // pay
                    if (subtotal == 0) {
                        System.out.println("Rejected: cart is empty.");
                        continue;
                    }
                    long subC = subtotal * 100;
                    long discount = 0;
                    if (subtotal >= 1000) discount = (subC * 10 + 50) / 100; // 10%, half up
                    long total = subC - discount;
                    System.out.println("Subtotal PHP " + pesos(subC) + " Discount PHP " + pesos(discount)
                            + " Total PHP " + pesos(total));
                    int cash = readInt("Cash payment in whole pesos: ", 0, 100000000);
                    long cashC = (long) cash * 100;
                    if (cashC < total) {
                        System.out.println("Rejected: insufficient payment. Cart and stock unchanged.");
                        continue;
                    }
                    for (int i = 0; i < 4; i++) stock[i] -= cart[i];
                    System.out.println("RECEIPT");
                    for (int i = 0; i < 4; i++) {
                        if (cart[i] > 0) {
                            System.out.println(names[i] + " x " + cart[i] + " remaining stock=" + stock[i]);
                        }
                    }
                    System.out.println("Paid PHP " + pesos(cashC) + " Change PHP " + pesos(cashC - total));
                    return;
                }
            }
        }
    }

    // ------------------------------------------------------------------
    // PROGRAM 7: Warehouse Stock Transfers
    // ------------------------------------------------------------------
    static int totalStock7(int[][] stock) {
        int total = 0;
        for (int w = 0; w < 3; w++)
            for (int p = 0; p < 4; p++)
                total += stock[w][p];
        return total;
    }

    static void conserved7(int[][] stock, int initialTotal) {
        int total = totalStock7(stock);
        System.out.println("Stock conserved: " + (total == initialTotal) + " total=" + total);
    }

    static void program7() {
        System.out.println("------------Program 7------------");
        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[50][4];
        int count = 0;
        int initialTotal = totalStock7(stock);
        while (true) {
            System.out.println("1 Transfer 2 Stock 3 History 0 Exit");
            int choice = readInt("Choice: ", 0, 3);
            if (choice == 0) return;
            if (choice == 1) {
                int src = readInt("Source warehouse: ", 1, 3) - 1;
                int dst = readInt("Destination warehouse: ", 1, 3) - 1;
                int prod = readInt("Product: ", 1, 4) - 1;
                int qty = readInt("Quantity: ", 1, 1000);
                if (src == dst) {
                    System.out.println("Rejected: source and destination must be different.");
                } else if (stock[src][prod] < qty) {
                    System.out.println("Rejected: insufficient stock in source warehouse.");
                } else if (stock[dst][prod] + qty > 1000) {
                    System.out.println("Rejected: destination capacity of 1000 exceeded.");
                } else if (count >= 50) {
                    System.out.println("Rejected: transfer history is full.");
                } else {
                    stock[src][prod] -= qty;
                    stock[dst][prod] += qty;
                    history[count][0] = src + 1;
                    history[count][1] = dst + 1;
                    history[count][2] = prod + 1;
                    history[count][3] = qty;
                    count++;
                    System.out.println("Transfer recorded.");
                }
            } else if (choice == 2) {
                for (int w = 0; w < 3; w++) {
                    System.out.print("Warehouse " + (w + 1) + ": ");
                    for (int p = 0; p < 4; p++) System.out.print(stock[w][p] + " ");
                    System.out.println();
                }
                for (int p = 0; p < 4; p++) {
                    int sum = 0;
                    for (int w = 0; w < 3; w++) sum += stock[w][p];
                    System.out.println("Product " + (p + 1) + " total = " + sum);
                }
            } else {
                if (count == 0) System.out.println("No transfers recorded.");
                for (int i = 0; i < count; i++) {
                    System.out.println((i + 1) + " from = " + history[i][0] + " to = " + history[i][1]
                            + " product = " + history[i][2] + " quantity = " + history[i][3]);
                }
            }
            conserved7(stock, initialTotal);
        }
    }

    // ------------------------------------------------------------------
    // PROGRAM 8: Student Performance Analyzer
    // ------------------------------------------------------------------
    static void program8() {
        System.out.println("------------Program 8------------");
        int n = readInt("Students: ", 2, 10);
        int[][] marks = new int[n][4];
        for (int s = 0; s < n; s++)
            for (int j = 0; j < 4; j++)
                marks[s][j] = readInt("Student " + (s + 1) + " subject " + (j + 1) + ": ", 0, 100);

        double[] average = new double[n];
        boolean[] qualified = new boolean[n];
        for (int s = 0; s < n; s++) {
            int sum = 0;
            boolean allPass = true;
            for (int j = 0; j < 4; j++) {
                sum += marks[s][j];
                if (marks[s][j] < 60) allPass = false;
            }
            average[s] = sum / 4.0;
            qualified[s] = average[s] >= 75 && allPass;
        }

        // manual insertion sort of index array by descending average (stable)
        int[] order = new int[n];
        for (int i = 0; i < n; i++) order[i] = i;
        for (int i = 1; i < n; i++) {
            int key = order[i];
            int j = i - 1;
            while (j >= 0 && average[order[j]] < average[key]) {
                order[j + 1] = order[j];
                j--;
            }
            order[j + 1] = key;
        }

        // competition ranking (1, 1, 3)
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) {
            if (i > 0 && average[order[i]] == average[order[i - 1]]) rank[i] = rank[i - 1];
            else rank[i] = i + 1;
        }
        for (int i = 0; i < n; i++) {
            int s = order[i];
            System.out.printf("Rank %d Student %d Average %.2f %s%n", rank[i], s + 1, average[s],
                    qualified[s] ? "Qualified" : "Not Qualified");
        }

        double[] subjAvg = new double[4];
        for (int j = 0; j < 4; j++) {
            int sum = 0;
            for (int s = 0; s < n; s++) sum += marks[s][j];
            subjAvg[j] = (double) sum / n;
            System.out.printf("Subject %d average %.2f%n", j + 1, subjAvg[j]);
        }
        double min = subjAvg[0];
        for (int j = 1; j < 4; j++) if (subjAvg[j] < min) min = subjAvg[j];
        System.out.print("Lowest average subject:");
        for (int j = 0; j < 4; j++) if (subjAvg[j] == min) System.out.print(" " + (j + 1));
        System.out.println();
    }

    // ------------------------------------------------------------------
    // PROGRAM 9: Consecutive Theater Reservations
    // ------------------------------------------------------------------
    static void printTheater(int[][] seats) {
        int available = 0;
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {
                System.out.printf("%2d", seats[r][c]);
                if (seats[r][c] == 0) available++;
            }
            System.out.println();
        }
        System.out.println("Available seats: " + available);
    }

    static void program9() {
        System.out.println("------------Program 9------------");
        int[][] seats = new int[5][8];
        int nextId = 1;
        while (true) {
            System.out.println("1 Book group 2 Cancel ID 3 Display 0 Exit");
            int choice = readInt("Choice: ", 0, 3);
            if (choice == 0) return;
            if (choice == 1) {
                int size = readInt("Group size: ", 1, 8);
                int foundRow = -1, foundCol = -1;
                for (int r = 0; r < 5 && foundRow < 0; r++) {
                    int run = 0;
                    for (int c = 0; c < 8; c++) {
                        if (seats[r][c] == 0) {
                            run++;
                            if (run == size) {
                                foundRow = r;
                                foundCol = c - size + 1;
                                break;
                            }
                        } else {
                            run = 0;
                        }
                    }
                }
                if (foundRow < 0) {
                    System.out.println("No block of " + size + " consecutive seats in one row. Nothing changed.");
                } else {
                    for (int c = foundCol; c < foundCol + size; c++) seats[foundRow][c] = nextId;
                    System.out.println("Booking " + nextId + " row " + (foundRow + 1) + " seats "
                            + (foundCol + 1) + " to " + (foundCol + size));
                    nextId++;
                }
            } else if (choice == 2) {
                int id = readInt("Booking ID: ", 1, 1000000);
                int cancelled = 0;
                for (int r = 0; r < 5; r++)
                    for (int c = 0; c < 8; c++)
                        if (seats[r][c] == id) {
                            seats[r][c] = 0;
                            cancelled++;
                        }
                if (cancelled == 0) System.out.println("Rejected: unknown or already cancelled booking ID.");
                else System.out.println("Cancelled seats: " + cancelled);
            }
            printTheater(seats);
        }
    }

    // ------------------------------------------------------------------
    // PROGRAM 10: Weekly Inventory and Lost Sales
    // ------------------------------------------------------------------
    static void program10() {
        System.out.println("------------Program 10------------");
        int[] opening = {10, 15, 20};
        int[] stock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};
        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];
        int[][] lost = new int[3][7];

        for (int d = 0; d < 7; d++) {
            for (int p = 0; p < 3; p++) {
                System.out.println("Day " + (d + 1) + " product " + (p + 1));
                received[p][d] = readInt("Delivery: ", 0, 1000);
                demand[p][d] = readInt("Demand: ", 0, 1000);
                int available = stock[p] + received[p][d];
                sold[p][d] = demand[p][d] < available ? demand[p][d] : available;
                lost[p][d] = demand[p][d] - sold[p][d];
                closing[p][d] = available - sold[p][d];
                stock[p] = closing[p][d];
                System.out.println("Sold = " + sold[p][d] + " Lost = " + lost[p][d] + " Closing = " + closing[p][d]);
            }
        }

        for (int p = 0; p < 3; p++) {
            int units = 0, lostUnits = 0, delivered = 0;
            for (int d = 0; d < 7; d++) {
                units += sold[p][d];
                lostUnits += lost[p][d];
                delivered += received[p][d];
            }
            boolean balanced = (opening[p] + delivered - units) == closing[p][6];
            System.out.println("Product " + (p + 1) + " sold=" + units + " lost=" + lostUnits
                    + " revenue PHP " + ((long) units * price[p]) + " final=" + stock[p]
                    + " balanced=" + balanced);
            if (stock[p] <= reorder[p]) System.out.println("LOW STOCK product " + (p + 1));
        }

        long[] dayRevenue = new long[7];
        for (int d = 0; d < 7; d++)
            for (int p = 0; p < 3; p++)
                dayRevenue[d] += (long) sold[p][d] * price[p];
        long max = dayRevenue[0];
        for (int d = 0; d < 7; d++) {
            System.out.println("Day " + (d + 1) + " revenue PHP " + dayRevenue[d]);
            if (dayRevenue[d] > max) max = dayRevenue[d];
        }
        System.out.print("Highest revenue day:");
        for (int d = 0; d < 7; d++) if (dayRevenue[d] == max) System.out.print(" " + (d + 1));
        System.out.println();
    }
}