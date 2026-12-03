import javax.swing.*;
import java.util.*;
public class Main {
 static class Student { String name; double score; Student(String n,double s){name=n;score=s;} }
 public static void main(String[] args){ SwingUtilities.invokeLater(()->{
 ArrayList<Student> students=new ArrayList<>(); JFrame f=new JFrame("Student Grade Tracker"); JTextField name=new JTextField(12),score=new JTextField(6); JTextArea report=new JTextArea(16,40); report.setEditable(false); JPanel p=new JPanel(); JButton add=new JButton("Add"),remove=new JButton("Remove by name"); p.add(new JLabel("Name"));p.add(name);p.add(new JLabel("Score"));p.add(score);p.add(add);p.add(remove);
 Runnable refresh=()->{StringBuilder b=new StringBuilder();double sum=0,min=100,max=0;for(Student s:students){b.append(s.name+": "+s.score+"\n");sum+=s.score;min=Math.min(min,s.score);max=Math.max(max,s.score);}if(!students.isEmpty())b.append(String.format("\nAverage: %.2f\nHighest: %.2f\nLowest: %.2f",sum/students.size(),max,min));report.setText(b.toString());};
 add.addActionListener(e->{try{double v=Double.parseDouble(score.getText());String n=name.getText().trim();if(n.isEmpty()||!Double.isFinite(v)||v<0||v>100)throw new IllegalArgumentException();students.add(new Student(n,v));refresh.run();name.setText("");score.setText("");}catch(Exception ex){JOptionPane.showMessageDialog(f,"Enter a name and score from 0 to 100.");}});remove.addActionListener(e->{students.removeIf(s->s.name.equalsIgnoreCase(name.getText().trim()));refresh.run();});f.add(p,"North");f.add(new JScrollPane(report));f.pack();f.setDefaultCloseOperation(3);f.setLocationRelativeTo(null);f.setVisible(true);
 });}
}
