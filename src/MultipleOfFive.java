//3. Print the multiplication table of 5

public class MultipleOfFive {
    public static void main(String[] args) {
        int j = 1;
        for(int i = 1;i<=100;i++){
            if(i%5==0){
                System.out.println("5" + "*" + j + "=" + (5*i));
                i++;
                if(5*j >100)
                    break;
            }


        }
    }
}
//not done
