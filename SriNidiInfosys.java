import java.util.Arrays;

public class SriNidiInfosys 
{

    static int profit(int n , int m , int r, int[] price, int[] other)
    {
        int profit = 0;
        Arrays.sort(price);
        Arrays.sort(other);
        int maxSize = 0;
        if(n > m)
        {
            maxSize = n;
        }
        else{
            maxSize = m;
        }
        int left = 0;
        int rightP = n-1;
        int rightO = m-1;
            while(rightO >= 0 && r > 0)
            {
                while (price[rightP] > other[rightO] && r > 0 && rightP > 0 )
                {
                    rightP--;
                }
                profit+=price[rightP];
                rightP--;
                r--;
                rightO--;

            }
        }
    }

