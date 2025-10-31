import java.util.Scanner;

public class QuizPlay {
    // here we want to use multiple data values so we are going for array declaration
    QuestionData questions[]=new QuestionData[5];
    // to take the user input
    Scanner sc=new Scanner(System.in);
    // to store the user entered values and to validate those wtih correct answers
    String UserOpted[]=new String[5]; 
    public QuizPlay(){
        questions[0] = new QuestionData(1, "size of int", "2", "6", "4", "8", "4");
        questions[1] = new QuestionData(2, "size of double", "2", "6", "4", "8", "8");
        questions[2] = new QuestionData(3, "size of char", "2", "6", "4", "8", "2");
        questions[3] = new QuestionData(4, "size of long", "2", "6", "4", "8", "8");
        questions[4] = new QuestionData(5, "size of boolean", "1", "2", "4", "8", "1");
    }
    public void displayQuestion(){
        int i=0;
        for(QuestionData que:questions){
            System.out.println(que.getId());
            System.out.println(que.getQuestion());
            System.out.println(que.getOption1());
            System.out.println(que.getOption2());
            System.out.println(que.getOption3());
            System.out.println(que.getOption4());
            UserOpted[i]=sc.nextLine();
            i++;
        }
    }
    public void ValidateScore(){
        int score=0;
        for(int i=0;i<questions.length;i++){
            if(UserOpted[i].equals(questions[i].getAnswer())){
                score++;
            }
        }
        System.out.println("User Score is: "+score);
    }
    

}
