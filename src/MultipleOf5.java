public class MultipleOf5 {
    public static void main(String[] args) {

        int i = 1;               // This will represent numbers from 1 to 100
        while (i <= 100) {
            System.out.println("5" + "*" + i + "=" + (5*i));
            i++;
            if(5*i > 100)
                break;

        }

    }
}

