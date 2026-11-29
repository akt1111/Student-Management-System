import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Main {
    static class Student {
        int id; String name; double marks;
        Student(int id, String name, double marks) { this.id=id; this.name=name; this.marks=marks; }
        String grade() { return marks>=90?"A+":marks>=80?"A":marks>=70?"B":marks>=60?"C":marks>=40?"D":"F"; }
        public String toString() { return id+" | "+name+" | "+marks+" | "+grade(); }
    }
    static final Scanner input = new Scanner(System.in);
    static final ArrayList<Student> students = new ArrayList<>();
    static final Path FILE = Paths.get("students.tsv");
    static String ask(String prompt) { System.out.print(prompt); return input.nextLine().trim(); }
    static Student find(int id) { for(Student s:students) if(s.id==id) return s; return null; }
    static Student readStudent(int id) {
        String name=ask("Name: ");
        double marks=Double.parseDouble(ask("Marks (0-100): "));
        if(name.isEmpty() || name.contains("\t") || !Double.isFinite(marks) || marks<0 || marks>100) throw new IllegalArgumentException("Invalid name or marks.");
        return new Student(id,name,marks);
    }
    static void save() throws IOException {
        List<String> rows=new ArrayList<>();
        for(Student s:students) rows.add(s.id+"\t"+s.name+"\t"+s.marks);
        Files.write(FILE,rows);
    }
    static void load() throws IOException {
        if(!Files.exists(FILE)) return;
        for(String row:Files.readAllLines(FILE)) {
            String[] p=row.split("\t");
            if(p.length!=3) throw new IOException("Invalid record file.");
            students.add(new Student(Integer.parseInt(p[0]),p[1],Double.parseDouble(p[2])));
        }
    }
    public static void main(String[] args) {
        try { load(); } catch(IOException | IllegalArgumentException e) { System.out.println("Cannot load records: "+e.getMessage()); return; }
        while(true) {
            System.out.println("\n1. Add  2. List  3. Search  4. Update  5. Delete  6. Exit");
            try {
                String choice=ask("Choice: ");
                if(choice.equals("6")) return;
                if(choice.equals("2")) { if(students.isEmpty()) System.out.println("No records."); else students.forEach(System.out::println); continue; }
                if(!Arrays.asList("1","3","4","5").contains(choice)) { System.out.println("Invalid choice."); continue; }
                int id=Integer.parseInt(ask("Student ID: "));
                if(id<=0) throw new IllegalArgumentException("ID must be positive.");
                Student s=find(id);
                if(choice.equals("1")) { if(s!=null) { System.out.println("ID already exists."); continue; } students.add(readStudent(id)); }
                else if(s==null) { System.out.println("Student not found."); continue; }
                else if(choice.equals("3")) { System.out.println(s); continue; }
                else if(choice.equals("4")) { students.set(students.indexOf(s),readStudent(id)); }
                else students.remove(s);
                save(); System.out.println("Records saved.");
            } catch(IllegalArgumentException | IOException e) { System.out.println("Error: "+e.getMessage()); }
        }
    }
}
