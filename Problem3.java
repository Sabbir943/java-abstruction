abstract class Exam{
   abstract void startExam();
   abstract void evaluate();
   abstract void showResult();
}

  class ProgrammingExam extends Exam{
    int marks;
    void startExam(){
        System.out.println("Programming Exam Started");
    }
    void evaluate(){
        marks=85;
        System.out.println("Evaluationb based on code correctness and test case");
    }
    void showResult(){
        System.out.println("Programming Exam Marks: "+ marks);
    }
  }


class TheoryExam extends Exam{
    int marks;
    void startExam(){
        System.out.println("Theory Exam Started");
    }
    void evaluate(){
        marks=78;
        System.out.println("Evaluation based on written answer properly");
    }
    void showResult(){
        System.out.println("Theory Exam Marks: "+ marks);
    }
}
class VivaExam extends Exam{
    int marks;
    void startExam(){
        System.out.println("Viva Exam Started");
    }
    void evaluate(){
        marks=90;
        System.out.println("Evaluating oral performance");
    }
    void showResult(){
        System.out.println("Viva Exam Marks: "+ marks);
    }
}
public class Problem3 {
    public static void main(String[] args) {
       Exam p =new ProgrammingExam();
       Exam t=new TheoryExam();
       Exam v=new VivaExam();

       p.startExam();
       t.startExam();
       v.startExam();

        System.out.println("\n------Evaluation------");
        p.evaluate();
        t.evaluate();
        v.evaluate();

        System.out.println("\n-----Result----");

        p.showResult();
        t.showResult();
        v.showResult();
    }
}
