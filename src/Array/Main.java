package Array;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        Arrayss arr = new Arrayss();//انشاء كائن من الكلاس الاول
        int[] num = {3, 5, 4, 3, 6};
        Arrays.sort(num);//********بحث
        arr.traversal(num);

        int result = arr.linearSearch(num, 6);//search with linear

        if (result == -1)
            System.out.println("index not found");

        else {
            System.out.println("value found at index :" + result);
        }




        // System.out.println(result);

        /*int []nums=new int [5];
        arr.traversal(num);
        arr.reverse_traversal(num);
        arr.input(nums);
        arr.traversal(nums);
        arr.update(num,3,77);
        arr.traversal(num);
        arr.delet(num,1);
        arr.traversal(num);

        arr.Shift_lift_delet(num,7);
        arr.traversal(num);


        System.out.println(Arrays.toString(num));

        for(int e:num)
            System.out.println(e);*/


    }

    }

