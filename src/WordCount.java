import java.util.HashMap;
import java.util.Map;

public class WordCount {
    public static Map<String, Integer> countWords(String[] words){
        Map<String, Integer> result = new HashMap<>();
        for (int i = 0; i < words.length; i++){
            String word = words[i];
            result.put(word, result.getOrDefault(word, 0) + 1);
        }
        return result;
    }
    public static void main(String[] args){

        String[] first = {"a", "b", "c", "a"};
        String[] second = {"a", "c", "c", "a"};

        System.out.println(countWords(first)); //{a=2, b=1, c=1}
        System.out.println(countWords(second)); //{a=2, c=2}
    }
}
