import java.util.Scanner;
public class weight_converter {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String weighttype,target;
        int weight;
        System.out.print("Enter the weight:");
        weight=input.nextInt();
         input.nextLine(); 
        System.out.println("enter the type of input like kg|g|oz|lb");
        weighttype=input.nextLine().toLowerCase();
       
        System.out.println("----");
        System.out.println("enter the target type of input like kg|g|oz|lb");
        target=input.nextLine().toLowerCase();
        if(weighttype.equals("kg")){
        if( target .equals("g")){
            System.out.println("Target weight : "+weight*1000+target);            
        }else if(target.equals ("lb")){
            System.out.println("Target weight : "+weight*2.20462+target);
        }else if(target.equals("oz")){
            System.out.println("Target weight : "+weight*35.274+target);
       }
       else if( target.equals("kg")){
         System.out.println("Target weight : "+weight);
        }
         else{
            System.out.println("Invalid Target input try again");
       }
    }else if(weighttype.equals("g")){
         if(target.equals("kg")){
            System.out.println("Target weight : "+weight*0.001+target);            
        }else if(target.equals("lb")){
            System.out.println("Target weight : "+weight*0.00220462+target);
        }else if( target.equals("oz")){
            System.out.println("Target weight : "+weight*0.0352739619+target);
       }
       else if(target.equals ("g")){
         System.out.println("Target weight : "+weight);
       }else{
            System.out.println("Invalid Target input try again");
       }
    }else if(weighttype.equals("lb")){
         if(target.equals("kg")){
            System.out.println("Target weight : "+weight*0.45359237+target);            
        }else if(target.equals("g")){
            System.out.println("Target weight : "+weight*453.59237+target);
        }else if(target.equals("oz")){
            System.out.println("Target weight : "+weight*16+target);
       }
       else if(target.equals("lb")){
         System.out.println("Target weight : "+weight);
       }else{
            System.out.println("Invalid Target input try again");
       }
    }else if(weighttype.equals("oz")){
         if(target.equals("kg")){
            System.out.println("Target weight : "+weight*0.0283495+target);            
        }else if(target.equals("g")){
            System.out.println("Target weight : "+weight* 28.3495+target);
        }else if( target.equals("lb")){
            System.out.println("Target weight : "+weight*0.0625+target);
       }else if( target.equals("oz")){
         System.out.println("Target weight : "+weight);
       }
       else{
            System.out.println("Invalid Target input try again");
       }
    }else{
        System.out.println("Invalid weight type or target please check it...");
    }

    }
}
