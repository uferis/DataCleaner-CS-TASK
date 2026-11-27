package org.example;

public class DataCleaner {

    // ---------- Task 1: duplicates ----------
    public boolean rowsEqual(String[] a, String[] b) {
        int equalCol = 0;

        if((a != null && b != null) && (a.length == b.length)){
            for (int i = 0; i < a.length; i++){

                if (a[i].equals(b[i])){
                    equalCol++;
                }
                if (equalCol == a.length) return true;
            }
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
        try{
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
        } catch (NumberFormatException e){
            return -1;
        }
        return -1;
    }

    public double parseSteps(String steps) {
        String str = "";
        try{
            if (steps.contains(",")){
                steps = steps.trim();
                String[] arr = steps.split(",");

                for (String s : arr){
                    System.out.println("s --- " + s);
                    str += s;
                }
                System.out.println("str --- " + Double.parseDouble(str));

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
        } catch (NumberFormatException e){
            System.out.println("Not a valid number");
            return -1;
        }
    }

    // ---------- Task 3: incorrect data ----------
    public String fixLabel(String label) {
        label = label.trim(); // My mistake
        // need to trim in case of spaces before or after the word, for example, " NO "

        if(label.equalsIgnoreCase("yes") || label.equalsIgnoreCase("y") || label.equalsIgnoreCase("1") || label.equalsIgnoreCase("true") || label.equalsIgnoreCase("yse")){
           return "yes";
        } else if (label.equalsIgnoreCase("no") || label.equalsIgnoreCase("n") || label.equalsIgnoreCase("0") || label.equalsIgnoreCase("false")){
            return "no";
        }
        return "";
    }

    public double parseAge(String age) {
        try{
            double a = Double.parseDouble(age);
            if(a >= 10 && a <= 25){
                return a;
            }
            return -1;
        } catch (NumberFormatException e) {
            System.out.println("Not a valid number");
            return -1;
        }
    }

    public double parseSleep(String sleep) {

        try{
            double s = Double.parseDouble(sleep);
            if(s >= 0 && s <= 24){
                return s;
            }
            return -1;
        } catch (NumberFormatException e){
            System.out.println("Not a valid number");
            return -1;
        }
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

        // NOTE: both 'start' and 'end' are INCLUSIVE
        int indexSum = start + end;

        if(indexSum % 2 == 1){
            // EVEN LENGTH
            // Reminder: Java 'int' type truncates. So 'int a = 5/2' --> a = 2 (not 2.5 or 3)

            // Two indexes for two medians
            int medIndex1 = indexSum/2;
            int medIndex2 = medIndex1+1;

            double median1 = sorted[medIndex1];
            double median2 = sorted[medIndex2];

            return (median1 + median2) / 2;

        }else {
            // ODD LENGTH

            int medIndex = indexSum/2;

            return sorted[medIndex];
        }

    }

    // ---------- Task 4: outliers ----------
    public void capOutliers(double[] x) {
        // Validation
        if (x == null || x.length < 2){
            throw new IllegalArgumentException("Need at least two values present in the array!");
        }

        int n = x.length;
        double Q1, Q3;
        double IQR;

        // Creating a copy of the x array
        double[] copyArr = new double[n];
        for (int i = 0; i < n; i++) {
            copyArr[i] = x[i];
        }

        sort(copyArr);

        // --
        // med1 formula is the same for both branches
        int med1 = (n / 2) - 1;  // Get the max index for Q1
        int med2;

        if (n%2 == 1){
            med2 = (n / 2) + 1; // Get the min index for Q3
        } else {
            med2 = med1 + 1;
        }
        // --

        // Finding quartiles
        Q1 = medianOfRange(copyArr, 0, med1);
        Q3 = medianOfRange(copyArr, med2, n-1); // n-1 because the 'end' of medianOfRange is inclusive

        // Inter-quartile range
        IQR = Q3 - Q1;

        // Finding fences
        double lowFence, highFence;

        lowFence = Q1 - 1.5*IQR;
        highFence = Q3 + 1.5*IQR;

        System.out.println("Q1: " + Q1 + ", Q3: " + Q3 + ", Lower Fence: " + lowFence + ", Higher Fence: " + highFence);

        // Apply fences
        for (int i = 0; i < n; i++) {
            if (x[i] < lowFence){
                x[i] = lowFence;
            }else if(x[i] > highFence){
                x[i] = highFence;
            }
        }
    }

    // ---------- Task 5: missing data ----------
    public void imputeMedian(double[] x) {
        double[] newArr;
        int numberOfInvalid = 0;

        // Count the number of invalid values
        for (int i = 0; i < x.length; i++) {
            if(x[i] == -1) numberOfInvalid++;
        }
        int newLength = x.length - numberOfInvalid;

        // Copy valid numbers onto the new array
        newArr = new double[newLength];
        int j = 0;
        for (int i = 0; i < x.length; i++) {
            if(x[i] != -1){
                newArr[j] = x[i];
                j++;
            }
        }

        // Sort and find the median
        sort(newArr);
        double median = medianOfRange(newArr, 0, newArr.length-1);
        System.out.println("MEDIANNNNN: " + median);

        // Replace every invalid number with the median
        for (int i = 0; i < x.length; i++) {
            if (x[i] == -1){
                x[i] = median;
            }
        }
    }

    // ---------- Task 6: scaling ----------
    public double[] normalize(double[] x) {
        double[] copy = new double[x.length];

        for (int i = 0; i < x.length; i++) {
            copy[i] = x[i];
        }

        // Finding min and max values
        double min = copy[0], max = copy[0];
        for (int i = 0; i < x.length; i++) {
            if(copy[i] < min){
                min = copy[i];
            } else if (copy[i] > max) {
                max = copy[i];
            }
        }
        // Note: I could sort it, then my index 0 and length-1 would be the min and max
        // but my instincts say that doing this 1-time iteration is faster

        // Normalization
        for (int i = 0; i < x.length; i++) {
            copy[i] =  (x[i] - min) / (max - min);
        }

        return copy;
    }
}
