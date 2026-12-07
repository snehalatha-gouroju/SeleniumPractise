package AlertsHandlings.JavaCodingTCS_NQT;

public class FirstNonRepeatedChar{

    public static void main(String[] args){

        String name="swiss";
        Character result =name.chars().mapToObj(c -> (char) c ).filter(c->name.indexOf(c)==name.lastIndexOf(c)).findFirst().orElse(null);
        System.out.println(result);
    }


}
