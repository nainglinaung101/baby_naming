package com.example.babynames;

import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class calculation {


    public static String[] calculate(int year, String dayaa) {
        int modu = year % 7;
        int mo=0;
        int day = 0;
        int mr = 0;
        int good = 0;
        boolean istrue=false;
        List<String> totalResults = new ArrayList<>();


        int[] arr1 = {1, 4, 0, 3, 6, 2, 5};
        int[] arr2 = new int[7];
        int r = 0;
        String[] days = {
                "Saturday", "Sunday", "Monday",
                "Tuesday", "Wednesday", "Thursday", "Friday" };

        for (int i = 0; i < 7; i++) {
            if (days[i].equals(dayaa))
                day = i;
        }
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] == modu)
                mo=i;


        }
        for (int i = mo; i < arr1.length; i++) {
            arr2[r] = arr1[i];
            r++;

        }
        for (int i = 0; i < mo; i++) {

            arr2[r] = arr1[i];
            r++;

        }

        if (modu == 0)
            mr = 6;
        else
            mr = modu - 1;

        int[] namakaya = new int[7];
        for (int i = 0; i < 7; i++) {
            namakaya[i] = mr;
            if (mr == day)
                good = i;
            System.out.println(mr+"  "+day);
            mr--;
            if (mr < 0)
                mr = 6;
        }
        if (good > 0 && good % 2 == 1) {
            good++;
        }
        //for မရဏ


        // Generate numbers of length 2–5
        for (int a = 2; a <= 5; a++) {
            String[] temp = new String[(int) Math.pow(7, a)];
            int index = 0;

            for (int c = 0; c < temp.length; c++) {
                int num = c;
                StringBuilder sb = new StringBuilder();
                boolean skip = false;

                for (int b = 0; b < a; b++) {
                    int digit = num % 7;
                    num /= 7;


                    // === first digit filter ===
                    if (b == a - 1) {
                        if( arr2[1]==day) {
                            istrue=true;
                            boolean [] skip1= {true,true,true,true,true,true,true,true,true,true,true,true,true,true,true,true};
                            if(day==1 && digit==5)
                                skip1[0]=false;
                            if(day==1 && digit==4)
                                skip1[1]=false;
                            if(day==3 && digit==6)
                                skip1[2]=false;
                            if(day==0 && digit==4)
                                skip1[3]=false;
                            if(day==1 && digit==6)
                                skip1[4]=false;
                            if(day==3 && digit==5)
                                skip1[5]=false;
                            if(day==0 && digit==4)
                                skip1[6]=false;
                            if(day==2 && digit==4)
                                skip1[7]=false;
                            if(day==5 && digit==1)
                                skip1[8]=false;
                            if(day==4 && digit==1)
                                skip1[9]=false;
                            if(day==6 && digit==3)
                                skip1[10]=false;
                            if(day==4 && digit==0)
                                skip1[11]=false;
                            if(day==6 && digit==1)
                                skip1[12]=false;
                            if(day==5 && digit==3)
                                skip1[13]=false;
                            if(day==4 && digit==0)
                                skip1[14]=false;
                            if(day==4 && digit==2)
                                skip1[15]=false;

                            skip = true; // assume all true first
                            for (int i = 0; i <= 15; i++) {
                                skip = skip && skip1[i];
                            }
                            if(!skip) {
                                if(arr2[0]==digit |arr2[5]==digit | arr2[1]==digit|arr2[6]==digit)
                                    skip = true;
                            }


                        }else
                        if (digit != day) { // ❌ reject if first digit is same as day
                            skip = true;
                        }
                    }else if(arr2[0]==digit |arr2[5]==digit | arr2[1]==digit)
                        skip=true;
                    // === apply your filter conditions ===
                    if (b == 0) { // last digit
                        if (arr2[0] == day && digit == day) skip = true;
                        if (arr2[1] == day && arr2[6] == digit) skip = true;
                        if (arr2[2] == day && arr2[5] == digit) skip = true;
                        if (arr2[3] == day && arr2[4] == digit) skip = true;
                        if (arr2[4] == day && arr2[3] == digit) skip = true;
                        if (arr2[5] == day && arr2[2] == digit) skip = true;
                        if (arr2[6] == day && arr2[1] == digit) skip = true;

                        // နမခရ filter

                        boolean con = false;
                        for (int i = 0; i <= good; i++) {
                            if (digit == namakaya[i]) {
                                con = true;
                                break;
                            }
                        }
                        if (!con) skip = true;






                    }

                    sb.insert(0, digit);
                    if (skip) break;
                }



                if (!skip && sb.length() == a) {
                    if(istrue){
                        if (arr2[0] == sb.charAt(0)-'0' && sb.charAt(a-1)-'0' == sb.charAt(0)-'0') skip = true;
                        if (arr2[1] == sb.charAt(0)-'0' && arr2[6] == sb.charAt(a-1)-'0') skip = true;
                        if (arr2[2] == sb.charAt(0)-'0' && arr2[5] == sb.charAt(a-1)-'0') skip = true;
                        if (arr2[3] == sb.charAt(0)-'0' && arr2[4] == sb.charAt(a-1)-'0') skip = true;
                        if (arr2[4] == sb.charAt(0)-'0' && arr2[3] == sb.charAt(a-1)-'0') skip = true;
                        if (arr2[5] == sb.charAt(0)-'0' && arr2[2] == sb.charAt(a-1)-'0') skip = true;
                        if (arr2[6] == sb.charAt(0)-'0' && arr2[1] == sb.charAt(a-1)-'0') skip = true;
                        for (int i = 0; i < 7; i++){
                            if(namakaya[i]==sb.charAt(0)-'0')
                                good=i;
                        }
                        if (good > 0 && good % 2 == 1) {
                            good++;
                        }

                        boolean con = false;
                        for (int i = 0; i <= good; i++) {
                            if (sb.charAt(a-1)-'0' == namakaya[i]) {
                                con = true;
                                break;
                            }
                        }
                        if (!con) skip = true;
                        if(!skip)
                            totalResults.add(sb.toString());

                    }else if(!skip)
                    totalResults.add(sb.toString());
                }
            }


        }
        String[] allResults = totalResults.toArray(new String[0]);
        return allResults;

    }
    public static String[] calculate2( String dayaa) {

        int[] arr={1,6,4,2,0,5,3};
        int day = 0;


        List<String> totalResults = new ArrayList<>();


        int five=0,six=0,two=0,zero=0;
        int r = 0;
        String[] days = {
                "Saturday", "Sunday", "Monday",
                "Tuesday", "Wednesday", "Thursday", "Friday" };

        for (int i = 0; i < 7; i++) {
            if (days[i].equals(dayaa))
                day = i;
        }
        for(int i=0;i<7;i++){
            if(arr[i]==day){
                six=arr[(i+1 )%7];
                five=arr[(i+5 )%7];
                zero=arr[(i+4 )%7];
                two=arr[(i+3 )%7];


                System.out.print("zero"+zero);
            }
        }
        int[] numbers = {five, six, zero, two,day};


        // Generate all 2-digit pairs
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers.length; j++) {
                if(numbers[i]==zero) {
                    if(numbers[j]==two)
                        totalResults.add(numbers[i] + "" + numbers[j]);

                }else if(numbers[j]!=zero)
                    totalResults.add(numbers[i] + "" + numbers[j]);
            }
        }

        totalResults.add(""+five+six+two);
        totalResults.add(""+five+six+two+two);
        totalResults.add(""+five+six+six+two);
        totalResults.add(""+five+five+six+two);
        totalResults.add(""+five+six+six+two+two);
        totalResults.add(""+five+six+six+six+two);
        totalResults.add(""+five+six+two+two+two);
        totalResults.add(""+five+five+six+six+two);
        totalResults.add(""+five+five+six+two+two);
        totalResults.add(""+five+five+five+six+two);




        String[] allResults = totalResults.toArray(new String[0]);

        return allResults;

    }
    public boolean checkM1(String str,int year,String day){
        String [] arr=calculate(year,day);
        boolean b=false;
        for(int i=0;i<arr.length;i++)
            if (arr[i].equals(str)) {
                b = true;
                break;
            }

        return b;

    }
    public boolean checkM2(String str,String day){
        String [] arr=calculate2(day);
        boolean b=false;
        for(int i=0;i<arr.length;i++)
            if (arr[i].equals(str)) {
                b = true;
                break;
            }

        return b;

    }

    }

