import java.util.*;

public class Library {

    public static void main(String[] args) {

        ArrayList<String> books = new ArrayList<>();
        books.add("Fiction:Harry Potter");
        books.add("Science:A Brief History of Time");
        books.add("Fiction:Harry Potter");
        books.add("Math:Algebra");
        books.add("Science:Harry Potter");
        books.add("InvalidEntry");

       
        HashMap<String, ArrayList<String>> map = new HashMap<>();

        
        ArrayList<String> addedBooks = new ArrayList<>();

        int total = 0;
        int discard = 0;

        for (String entry : books) {

          
            if (!entry.contains(":")) {
                continue;
            }

            String[] parts = entry.split(":");
            String category = parts[0].trim();
            String book = parts[1].trim();

            total++;

            
            if (addedBooks.contains(book)) {
                discard++;
                continue;
            }

         
            if (!map.containsKey(category)) {
                map.put(category, new ArrayList<>());
            }

  
            map.get(category).add(book);
            addedBooks.add(book);
        }

        
        ArrayList<String> categories = new ArrayList<>(map.keySet());
        Collections.sort(categories);

       
        for (String c : categories) {
            Collections.sort(map.get(c));
        }

      
        System.out.println("Library:");
        for (String c : categories) {
            System.out.println(c + " = " + map.get(c));
        }

        System.out.println("Total books processed: " + total);
        System.out.println("Discarded duplicates: " + discard);
    }
}
