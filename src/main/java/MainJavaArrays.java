public class MainJavaArrays {

    public static void main(String[] args){
        int[] ar = {9,2,5,8,1,4,7};
        int[] ar2 = {11,2,5,1,7,3};
        int[] arr = {11,2,5,4,7,8};
        char[] ar1 = {'t','z','b','u','w','c'};
        char[] ar3 ={'t','n','b','c','a','g','d'};
        int res = JavaArraysMethods.minValue(ar);
        System.out.println(JavaArraysMethods.minValue(ar1));
       System.out.println(JavaArraysMethods.maxValue(ar3));
        System.out.println(" min = " + res);


       JavaArraysMethods.evensCount(ar);
      System.out.println("Count of evens = " + res);

       System.out.println(JavaArraysMethods.evensSum(arr));
    }
}
