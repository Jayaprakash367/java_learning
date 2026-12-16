public class Backtracking_AandB {
     public static void  generate(int n,String temp){
        if(temp.length()==n){
            System.out.println(temp);
            return;
        }
        generate(n, temp+"A");
        generate(n, temp+"B");
    }
    public static void main(String[] args) {
        int n=2;
        generate(n,"");
    }
}
