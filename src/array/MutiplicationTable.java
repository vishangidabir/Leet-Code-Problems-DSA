package array;

public class MutiplicationTable {

    static void mutiplicationTable(int a){
        for(int i=1;i<=10;i++){
            System.out.print(a * i + " ");
        }
    }

    public static void main(String[] args) {
        System.out.println("Table of 6 :");
        mutiplicationTable(6);
    }
}
