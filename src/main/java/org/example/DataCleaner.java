package org.example;

import java.util.Arrays;

public class DataCleaner {

    // ---------- Task 1: duplicates ----------
    public boolean rowsEqual(String[] a, String[] b) {
        int equalCol = 0;


        for (int i = 0; i < a.length; i++){

            if (a[i].equals(b[i])){
                equalCol++;
            }
            if (equalCol == a.length) return true;

        }
        return false;
    }

    public String[][] removeDuplicates(String[][] rows) {
        boolean[] keep = new boolean[rows.length];
        String[][] original = rows;
        int size = 0;
        for (int i = 0; i < rows.length; i++) {
            boolean isDuplicate = false;

            // For loop compares rows BEFORE row i
            // Otherwise a new row would overwrite keep element to true (my earlier mistake)
            for (int j = 0; j < i; j++) { // Never reaches row i itself
                if(rowsEqual(rows[i], rows[j])){
                    isDuplicate = true;
                    break;
                }
            }


            if(!isDuplicate){
                keep[i] = true;
                size++;
            }
        }


        String[][] newArray = new String[size][rows[0].length];

        int c = 0;
        for (int i = 0; i < rows.length; i++) {
            if(keep[i]){
                newArray[c] = rows[i];
                c++;
            }
        }
        
        return newArray;
    }

    // ---------- Task 2: formatting ----------
    public String fixDate(String date) {
        String regex = "[/-]";
        String[] dateArr = date.split(regex);
        boolean keep = false;

        for (String d : dateArr) {
            System.out.println(d);
        }

        if(dateArr[0].length() == 4 && dateArr[1].length() == 2 && dateArr[2].length() == 2){
            if(!date.contains("/")){

                return date;
            }
        } else {
            String[] tempArr = dateArr.clone();
            for (int i = 0; i < tempArr.length; i++) {
                dateArr[i] = tempArr[tempArr.length-1 - i];
                System.out.println(dateArr[i] + " == " + tempArr[tempArr.length-1 - i]);
            }
        }


        String formattedDate = "";
        int dashCount = 0;

        for (String d : dateArr) {
            if (dashCount == 0) {
                formattedDate += d;
            } else {
                formattedDate += "-" + d;
            }

            dashCount++;
        }

        return formattedDate;


    }

    public double parseHeightCm(String height) {
        if(height.contains("cm")){
            height = height.replace("cm", " ");
            height = height.trim();
            System.out.println("Height: " + height);

            double h = Double.parseDouble(height);
            return Math.round(h * 10) / 10.0;

        } else if (height.contains("m")) {
            height = height.replace("m", " ");
            height = height.trim();
            System.out.println("Height: " + height);

            double h = Double.parseDouble(height)*100;
            return Math.round(h * 10) / 10.0;

        } else if (height.contains("ft")) {
            height = height.replace("ft", " ");
            height = height.trim();
            System.out.println("Height: " + height);

            double h = Double.parseDouble(height)*30.48;
            return Math.round(h * 10) / 10.0;
        }
        return -1;
    }

    public double parseSteps(String steps) {
        String str = "";
        if (steps.contains(",")){
            steps = steps.trim();
            String[] arr = steps.split(",");

            for (String s : arr){
                str += s;
            }

            return Double.parseDouble(str);
        } else if (steps.contains(" ")){
            steps = steps.trim();
            String[] arr = steps.split(" ");

            for (String s : arr){
                str += s;
            }

            return Double.parseDouble(str);
        } else {
            steps = steps.trim();
            return Double.parseDouble(steps);
        }
    }

    // ---------- Task 3: incorrect data ----------
    public String fixLabel(String label) {
        if(label.equalsIgnoreCase("yes") || label.equalsIgnoreCase("y") || label.equalsIgnoreCase("1") || label.equalsIgnoreCase("true") || label.equalsIgnoreCase("yse")){
           label = "yes";
           return label;
        } else if (label.equalsIgnoreCase("no") || label.equalsIgnoreCase("n") || label.equalsIgnoreCase("0") || label.equalsIgnoreCase("false")){
            label = "no";
            return label;
        }
        return "";
    }

    public double parseAge(String age) {
        double a = Double.parseDouble(age);
        if(a >= 10 || a <= 25){
            return a;
        }
        return -1;
    }

    public double parseSleep(String sleep) {
        double s = Double.parseDouble(sleep);
        if(s >= 0 || s <= 24){
            return s;
        }

        return -1;
    }

    // ---------- Helpers ----------
    public void sort(double[] x) {
        double temporary;
        boolean swapped;
        for (int i = 0; i < x.length - 1 ; i++) {
            swapped = false; // Resets the flag
            for (int j = 0; j < x.length - 1 - i; j++) {
                if (x[j] > x[j+1]) {

                    // swapping the elements
                    temporary = x[j];
                    x[j] = x[j+1];
                    x[j+1] = temporary;
                    swapped = true;
                }
            }
            // if no two elements were ever swapped,
            // it means that the list is in order and
            // there's no need to go through it again
            if (!swapped){
                break;
            }
        }
    }

    public double medianOfRange(double[] sorted, int start, int end) {
        // Median of a slice from the sorted array. Will be used for outliers
        int avg = (start + end)/2;

        return sorted[avg];
    }

    // ---------- Task 4: outliers ----------
    public void capOutliers(double[] x) {

    }

    // ---------- Task 5: missing data ----------
    public void imputeMedian(double[] x) {
        // TODO
    }

    // ---------- Task 6: scaling ----------
    public double[] normalize(double[] x) {
        // TODO
        return x;
    }
}
