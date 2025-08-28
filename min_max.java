// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static void main(String[] args) {
        int a[] = {1,2,60,45,34,6,12,90,43,66,4};
        
        int min = a[0];
        int max = a[0];
        for(int i = 1 ; i< a.length ; i++){
            if(a[i] < min){
                min = a[i];
            }
            if(a[i] > max){
                max = a[i];
            }
        }
        
        System.out.println(min);
        System.out.println(max);

        
    }
}