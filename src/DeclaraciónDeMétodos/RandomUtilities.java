package DeclaraciónDeMétodos;

import java.util.Random;

public class RandomUtilities {
    static int generarRandomint(int min, int max, Random random)
    {
        return random.nextInt(max-min+1)+min;
    }
    static double generarRandomDouble(int min, int max, Random random){
        return (max-min)*random.nextDouble()+min;

    }

}
