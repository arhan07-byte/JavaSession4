import java.util.Arrays;
public class prefixPostfix{
    public static void pre(int[] og,int[] prefix,int index){
            if(index==0){
                prefix[0]=og[0];
                return;
            }
            pre(og,prefix,index-1);
            prefix[index]=prefix[index-1]+og[index];
    }
    public static void post(int[] og,int[] postFix,int index){
        if(index==og.length-1){
            postFix[og.length-1]=og[og.length-1];
            return;
        }
        post(og,postFix,index+1);
        postFix[index]=postFix[index+1]+og[index];
    }
    public static void main(String[] args){
            int[] arr={23,12,98,45,18,45,12,98};
            int[] sumPre=new int[arr.length];
            pre(arr,sumPre,arr.length-1);
            System.out.println("Prefix sum");
            System.out.println(Arrays.toString(sumPre));
            int[] sumPost=new int[arr.length];
            post(arr,sumPost,0);
            System.out.println("Postfix sum");
            System.out.println(Arrays.toString(sumPost));
        }

}
