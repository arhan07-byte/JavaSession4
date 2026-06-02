import java.util.Arrays;

class Store{
    String[] feedbacks={};
    public void viewAllFeedBacks(){System.out.println(feedbacks);
    }
    class JavaBatch extends Store{
        String expertName="";
        public JavaBatch(int size){feedbacks=new String[size];}
        public void addFeedBack(String comments){
            for(int index=0;index<feedbacks.length;index++)
                if(feedbacks[index]==null||feedbacks[index].equals("")){
                    feedbacks[index]=comments;
                    System.out.println("Feedback noted");return;
                }
                System.out.println("Buffer is full can't add your feedback");
        }
    }
}

class SoftskillBatch extends Store{
     public SoftskillBatch(){
        feedbacks=new String[]{"Training is good","Body language learned","Need to slow the pace"};
     }
     public void read(int index){
        if(index<0||index>=feedbacks.length)
            System.out.println("Invalid feedback");
        else
            System.out.println(feedbacks[index]);
     }
}

public class hieInheritance{
    public static void main(String[] args){
        JavaBatch j=new JavaBatch(2);
        j.expertName="Arhan";
        j.addFeedBack("Expected foundation not advance");
        j.addFeedBack("Need more time to write");
        j.addFeedBack("Array quite difficult");
        j.viewAllFeedBacks();
        SoftskillBatch soft=new SoftskillBatch();
        soft.read(9);
        soft.viewAllFeedBacks();
    }
}