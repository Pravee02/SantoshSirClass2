public class IsPrime {
    
    static boolean isPrime(int n)
    {
        int count = 0;
        for(int i = 2; i <= n/2; i++)
        {
            if(n % i == 0)
            {
                count++;
            }
            if(count > 0)
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        
        System.out.println(isPrime(14));
    }
}
