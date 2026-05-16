import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.*;

class Subject {
    String name; int hours; double grade;

    Subject(String n, int h, double g) {
        name = n; hours = h; grade = g;
    }

    String letter() {
        if (grade >= 3.7) return "A";
        if (grade >= 3.0) return "B";
        if (grade >= 2.0) return "C";
        if (grade >= 1.0) return "D";
        return "F";
    }
}

class Student {
    int id; String name, major;
    ArrayList<Subject> subjects = new ArrayList<>();

    Student(int i, String n, String m) {
        id = i; name = n; major = m;
    }

    double gpa() {
        double t = 0; int h = 0;
        for (Subject s : subjects) {
            t += s.grade * s.hours;
            h += s.hours;
        }
        return h == 0 ? 0 : t / h;
    }
}

public class GUI_Design {

    static ArrayList<Student> list = new ArrayList<>();

    static Color DARK = new Color(20, 40, 80);
    static Color GREEN = new Color(46, 204, 113);
    static Color RED = new Color(231, 76, 60);
    static Color BLUE = new Color(52, 152, 219);

    public static void main(String[] args) {

        JFrame f = new JFrame("Student System");
        f.setSize(1200, 750);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new BorderLayout());

        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setPreferredSize(new Dimension(300, 0));
        side.setBackground(DARK);
        side.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("SYSTEM");
        title.setForeground(Color.WHITE);
        side.add(title);
        side.add(Box.createRigidArea(new Dimension(0, 15)));

        JTextField idF = add(side,"ID");
        JTextField nF  = add(side,"Name");
        JTextField mF  = add(side,"Major");
        JTextField sF  = add(side,"Subject");
        JTextField hF  = add(side,"Hours");
        JTextField gF  = add(side,"Grade");

        String[] names = {"Add","Delete","View","Top GPA"};
        Color[] cols = {GREEN, RED, BLUE, Color.ORANGE};

        JButton[] btn = new JButton[4];

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID","Name","Major","Subject","Hours","Grade","Letter"}, 0);

        JTable table = new JTable(model);

        for (int i = 0; i < 4; i++) {
            btn[i] = new JButton(names[i]);
            btn[i].setBackground(cols[i]);
            btn[i].setForeground(Color.WHITE);
            btn[i].setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
            btn[i].setAlignmentX(Component.CENTER_ALIGNMENT);

            side.add(btn[i]);
            side.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        /* ================= ADD ================= */
        btn[0].addActionListener(e -> {
            try {
                int id = Integer.parseInt(idF.getText());
                int hrs = Integer.parseInt(hF.getText());
                double gr = Double.parseDouble(gF.getText());

                Student st = null;

                for (Student s : list)
                    if (s.id == id) st = s;

                if (st == null) {
                    st = new Student(id, nF.getText(), mF.getText());
                    list.add(st);
                }

                Subject sub = new Subject(sF.getText(), hrs, gr);
                st.subjects.add(sub);

                model.addRow(new Object[]{
                        id, st.name, st.major,
                        sub.name, sub.hours, sub.grade, sub.letter()
                });

                JOptionPane.showMessageDialog(f,
                        "GPA: " + String.format("%.2f", st.gpa()));

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, "Invalid Input");
            }
        });

        /* ================= DELETE ================= */
        btn[1].addActionListener(e -> {
            int r = table.getSelectedRow();
            if (r != -1) model.removeRow(r);
        });

        /* ================= VIEW (FIXED) ================= */
        btn[2].addActionListener(e -> {
            int r = table.getSelectedRow();

            if (r == -1) {
                JOptionPane.showMessageDialog(f, "اختاري صف من الجدول");
                return;
            }

            String info =
                    "ID: " + model.getValueAt(r, 0) +
                    "\nName: " + model.getValueAt(r, 1) +
                    "\nMajor: " + model.getValueAt(r, 2) +
                    "\nSubject: " + model.getValueAt(r, 3) +
                    "\nHours: " + model.getValueAt(r, 4) +
                    "\nGrade: " + model.getValueAt(r, 5) +
                    "\nLetter: " + model.getValueAt(r, 6);

            JOptionPane.showMessageDialog(f, info);
        });

        /* ================= TOP GPA ================= */
        btn[3].addActionListener(e -> {
            if (list.isEmpty()) return;

            Student top = list.get(0);
            for (Student s : list)
                if (s.gpa() > top.gpa()) top = s;

            JOptionPane.showMessageDialog(f,
                    "Top: " + top.name +
                    "\nGPA: " + String.format("%.2f", top.gpa()));
        });

        f.add(side, BorderLayout.WEST);
        f.add(new JScrollPane(table), BorderLayout.CENTER);

        f.setVisible(true);
    }

    static JTextField add(JPanel p, String t) {
        JLabel l = new JLabel(t);
        l.setForeground(Color.WHITE);

        JTextField f = new JTextField();
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));

        p.add(l);
        p.add(Box.createRigidArea(new Dimension(0, 5)));
        p.add(f);
        p.add(Box.createRigidArea(new Dimension(0, 10)));

        return f;
    }
}