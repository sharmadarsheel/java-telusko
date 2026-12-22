class calci{

public int add(int a , int b){
return a+b;
}

public int sub(int d , int e){
    return d-e;
}

public int mul(int a , int b){
    return a*b;
}

public int divide(int a, int b){
    return a/b;
}
}

public class file {
    public static void main(){
      
        calci c = new calci(); // created an object of calci class
        int addition = c.add(3,4); // calling add method of calci class
        int subtraction = c.sub(4,5);
        int multiplication = c.mul(5,2);
        int divide = c.divide(10,2);
        System.out.println(addition);
        System.out.println(subtraction);
        System.out.println(multiplication);
        System.out.println(divide);

    
    }

}
