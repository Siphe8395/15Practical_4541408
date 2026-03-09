import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Anagram1 {
    public static void main(String[] args)throws Exception {
        HashMap<String , ArrayList<String>> map = new HashMap<>();
        BufferedReader reader = new BufferedReader(new FileReader("ulysess.text"));
        String line ;
        while((line = reader.readLine())!=null){
            String[] words = line.split("\\w+");

            for(String word : words ){
                if(word.length()==0){
                    continue;
                }

                String clean = word.toLowerCase();
                char[] chars = clean.toCharArray();
                Arrays.sort(chars);
                String key = new String(chars);

                if(!map.containsKey(key)){
                    map.put(key,new ArrayList<>());

                }
                map.get(key).add(line);

            }
        }
        reader.close();
        for(ArrayList<String> group : map.values() ){
            System.out.println(group);
        }
    }
}