package assignment;
import java.util.*;
public class exce {
	public static void main(String [] args) {
//		ArrayList<Integer> li=new ArrayList<>();
//		li.add(1);
//		li.add(2);
//		li.add(2);
//		li.add(3);
//		
//		Set<Integer> li2=new HashSet<>(li);
//		System.out.println("Orginal list: "+li);
//		System.out.println("No duplicates: "+li2);
//		
		
//        List<Integer> list = Arrays.asList(1, 2, 2, 3, 1, 4, 2);
//
//       
//        HashMap<Integer, Integer> map = new HashMap<>();
//
//      
//        for (int num : list) {
//            if (map.containsKey(num)) {
//                map.put(num, map.get(num) + 1);
//            }
//            else {
//                map.put(num, 1);
//            }
//        }
//        
//        System.out.println(map);
		
		ArrayList<String> list = new ArrayList<>();
        list.add("John,85");
        list.add(" asha , 92 ");
        list.add("john,90");
        list.add("Ravi,70");
        list.add("Asha,88");

        HashMap<String, Integer> map = new HashMap<>();

      
        for (String entry : list) {

            String[] parts = entry.split(",");

            String name = parts[0].trim().toLowerCase();
            int score = Integer.parseInt(parts[1].trim());

            name = name.substring(0,1).toUpperCase() + name.substring(1);

         
            if (map.containsKey(name)) {
                if (score > map.get(name)) {
                    map.put(name, score);
                }
            } else {
                map.put(name, score);
            }
        }
        ArrayList<String> students = new ArrayList<>(map.keySet());
        Collections.sort(students);

        System.out.println("Students sorted alphabetically:");
        for (String s : students) {
            System.out.println(s + " = " + map.get(s));
        }
		
	}
}
