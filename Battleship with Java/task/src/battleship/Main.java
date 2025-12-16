package battleship;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        char [][] board = buildBoard();
        getPositions(board);
    }


    public static char[][] buildBoard(){
        //1-10 col
        //A-J rows
        char[][] board = new  char[10][10];
//        System.out.print("  ");
        for(int col = 1; col <= 10; col++){
            if(col == 1 ) System.out.println(" \t");
            System.out.printf("%2d ", col);
//            System.out.print(col + " ");
        }
        System.out.println();

        for (char row = 'A'; row <= 'J'; row++) {
            System.out.print(row + "");
            for (int c = 0; c < board.length; c++) {
                System.out.print(" ~");
            }
            System.out.println();
        }

        return board;
    }

    public static void getPositions(char[][] board){

        String position="", start = "", end = "";
        Scanner scanner = new Scanner(System.in);
        int ships = 0;


        while (ships < 5 ) {


            System.out.println("Enter the coordinates of the ship");
            position = scanner.nextLine();
            String[] parts = position.split(" ");
            for (int i = 0; i < parts.length; i++) {
                parts[i] = parts[i].toUpperCase();
            }
            boolean checkPos = checkPosition(parts);
            if(!checkPos){
                System.out.println("error");
            }
            else {
                int[] conversion = convertLetterToNum(parts);
                ships++;
            }

        }
    }

    public static int[] convertLetterToNum(String [] parts){

        int [] pos = new int[2];
        String [] copy = new String[2];
        copy[0] = parts[0];
        copy[1] = parts[1];


        String startNum = switch (parts[0].charAt(0)){
            case 'A' -> "0";
            case 'B' -> "1";
            case 'C' -> "2";
            case 'D' -> "3";
            case 'E' -> "4";
            case 'F' -> "5";
            case 'G' -> "6";
            case 'H' -> "7";
            case 'I' -> "8";
            case 'J' -> "9";
            default -> "Error!";
        };

        String endNum = switch (parts[1].charAt(0)){
            case 'A' -> "0" ;
            case 'B' -> "1";
            case 'C' -> "2";
            case 'D' -> "3";
            case 'E' -> "4";
            case 'F' -> "5";
            case 'G' -> "6";
            case 'H' -> "7";
            case 'I' -> "8";
            case 'J' -> "9";
            default -> "Error!";
        };

        String cov = parts[0];
        cov = startNum + cov.substring(1);
        startNum = cov;

        cov = parts[1];
        cov = endNum + cov.substring(1);
        endNum = cov;

        parts[0] = startNum;
        parts[1] = endNum;

        //horizontal
        boolean sameRow = parts[0].charAt(0) == parts[1].charAt(0);
        //vertical
        boolean sameCol = parts[0].charAt(1) == parts[1].charAt(1);

        try {
            int start  = Integer.parseInt(startNum.substring(1));
            int end = Integer.parseInt(endNum.substring(1));

            char startChar = copy[0].charAt(0);
            char endChar = copy[1].charAt(0);

            int totalLength = 0;
            if(sameRow){
                totalLength = Math.abs(end - start) + 1;
                System.out.println("Length: " + totalLength);

            } else if (sameCol) {
                totalLength = Math.abs(endChar - startChar) + 1;
                System.out.println("Length: " + totalLength);
            }
            else {
                System.out.println("Error");
            }


            //count horizontal
            if(sameRow){
                System.out.print("Parts: ");
                if(start < end) {
                    for (int i = start; i <= end; i++) {
                        System.out.print(copy[0].charAt(0) + "" + i + " ");
                    }
                    System.out.println();
                }
                else{
                    for (int i = start; i >= end; i--) {
                        System.out.print(copy[0].charAt(0) + "" + i + " ");
                    }
                    System.out.println();
                }
            }
            else if (sameCol) {
                System.out.print("Parts: ");
                if(startChar < endChar){
                    for(char c = startChar; c <= endChar; c++){
                        System.out.print(c + "" + copy[0].charAt(1) + " ");
                    }
                    System.out.println();
                } else if (startChar > endChar) {
                    for(char c = startChar; c >= endChar; c--){
                        System.out.println(c + "" + copy[0].charAt(1) + " ");
                    }
                }
            }
            else{
                System.out.println("ERROR");
            }
        }
        catch (NumberFormatException e) {

            System.out.println("ERROR!");
        }


        return pos;
    }

    public static boolean checkPosition(String [] parts){
        boolean x = false;

        char p00 = parts[0].charAt(0);//A
        int p01 = Integer.parseInt(parts[0].substring(1));//10
        char p10 = parts[1].charAt(0);//F
        int p11 = Integer.parseInt(parts[1].substring(1));//10

        if(p00 > 'J' || p10 > 'J' || p00 < 'A' || p10 < 'A'){
            return x;
        } else if (p01 < 1 || p11 < 1 || p01 > 9 || p11 > 9) {
            return x;
        }
        else{
            x = true;
            return x;
        }




    }
}
