import java.util.*;

public class studentmarks {
    Scanner sc = new Scanner(System.in);
    HashMap<String, Integer> store = new HashMap<>();
    double t, av;
    int n, h = 0, l = Integer.MAX_VALUE;
    String hn, ln;

    public void calc() {
        System.out.println("Enter the number of students in the class");
        n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            String name = "";
            int marks = 0;
            i++;
            System.out.println("Enter student " + i + " name.");
            name = sc.nextLine();
            name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
            System.out.println("Enter " + name + "'s marks.");
            marks = sc.nextInt();
            sc.nextLine();
            store.put(name, marks);
            i--;
        }
    }

    public void result() {
        for (Map.Entry<String, Integer> entry : store.entrySet()) {
            if (entry.getValue() > h)
                h = entry.getValue();
            hn = entry.getKey();
        }
        for (Map.Entry<String, Integer> entry : store.entrySet()) {
            if (entry.getValue() < l)
                l = entry.getValue();
            ln = entry.getKey();
        }
        for (Map.Entry<String, Integer> entry : store.entrySet()) {
            t = entry.getValue() + t;
        }
        av = t / n;

        System.out.println(hn + " has scored highest mark : " + h);
        System.out.println(ln + " has scored Lowest mark: " + l);
        System.out.println("Class Average: " + av);
    }

    public static void main(String args[]) {
        studentmarks obj = new studentmarks();
        obj.calc();
        System.out.println();
        for (Map.Entry<String, Integer> entry : obj.store.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        obj.result();
    }

}
