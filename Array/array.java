class multidarray{

    int multi[][] = {{1,2,3},{4,5,6},{7,8,9}};

    for(int i=0 ; i<multi.length; i++)
{
    for (int j=0; j<multi[i].length; j++){
        System.out.print(multi);
    }
}
}


public class array {

    public static void main(String[] args) {
        int a[] = {1,2,3,4,5,6,7,5};
        for(int n=0;n<a.length;n++){
            System.out.println(a[n]);
        }


        int b[] = new int[9];
        b[1] = 10;
        b[2] = 20;  
        b[0] = 30;
        for(int n=0;n<b.length;n++){
            System.out.println(b[n]);
        }

        multidarray m = new multidarray();
        System.out.print(multidarray);
    }

}
