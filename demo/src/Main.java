import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main{

    public static void main(String[] args){

        List<Integer> li = Arrays.asList(1,2,3,4,5,6);

        List<Integer> newLi = li.stream().filter(x -> x%2 == 0).collect(Collectors.toList());
    }

}

