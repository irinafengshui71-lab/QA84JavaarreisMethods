public class JavaArraysMethods {

    public static int evensCount(int[]ar){
        int count = 0;
        for (int num: ar)
        {
            if (num % 2 == 0)
                count ++;
        }
       return count;
    }
    public static char minValue(char[]ar)
    {
        char min = 0;
        char my_sym = 'a';//97 Symbol constanta
        for (char sym: ar)
        {
            if(sym > min)
            min = sym;
        }
            return min;
    }

    public static int minValue(int[] ar){
        int min = ar[0];
        for (int num:ar){
            if (num<min)
                min = num;
        }
        return min;
    }
    public static int maxValue(int[] ar){
        int max = ar[0];// HW 1
        for (int num: ar) {
            if (num > max)
                max = num;
        }
        return max;
    }
    public static char maxValue(char[] ar){
        char max = ar[0];// HW 2
        char my_sym = 'a';
        for (char sym: ar)
        {
            if(sym < max)
                max = sym;
        }
        return max;
    }

    public static int evensSum(int[] ar){
    int sum = 0;
        for (int num: ar)
        {
            if (num % 2 == 0)
            sum = sum + num;
        }
        return sum;
    }
}
/*
     i++
      0  1  2  3  4  5
ar-> [9][2][5][1][7][3]
num
min = 9;

 //
ar->['t']['n']['b']['c']['a']['g']['d']




HW
1.
public static int maxValue(int[] ar)
0  1  2  3  4  5
ar-> [11][2][5][1][7][3]
find max value in array
return 11

2.
public static char maxValue(char[] ar)
ar->['t']['n']['b']['c']['a']['g']['d']
        return 'a' the highest character in array

 3.
public static int evensSum(int[] ar)
ar-> [11][2][5][4][7][8]
calculate sum of events in array
 2+4+8=14 return 14


 4.Advanced
public static int minPositiveValue(int[] ar)
ar-> [-9][2][5][-44][7][8]
find and return min positive value in array

 */


