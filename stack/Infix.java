// public class Infix {
//     public static void main(String[] args) {
//         String str = "9+(4/3)*4/6";
//         Stack<Integer> val = new Stack<Integer>();
//         Stack<Character> op = new Stack<Character>();
        
//         for(int i = 0; i < str.length(); i++){
//             char ch = str.charAt(i);
           
//             if(Character.isDigit(ch)){
//                 val.push(Character.getNumericValue(ch));
//             }
//             else if(op.isEmpty()){
//                 op.push(ch);
//             }
//             else {
//                 if(ch == '+' || ch == '-'){
//                     while(!op.isEmpty() && (op.peek() == '+' || op.peek() == '-' 
//                             || op.peek() == '*' || op.peek() == '/')){
//                         performOperation(val, op);
//                     }
//                     op.push(ch);
//                 }
//                 else if(ch == '*' || ch == '/'){
//                     while(!op.isEmpty() && (op.peek() == '*' || op.peek() == '/')){
//                         performOperation(val, op);
//                     }
//                     op.push(ch);
//                 }
//             }
//         }
        
//         while(!op.isEmpty()){
//             performOperation(val, op);
//         }
        
//         System.out.println("Result: " + val.pop());
//     }
    
//     static void performOperation(Stack<Integer> val, Stack<Character> op){
//         int v2 = val.pop();
//         int v1 = val.pop();
//         char operator = op.pop();
        
//         int result = 0;
//         switch(operator){
//             case '+': result = v1 + v2; break;
//             case '-': result = v1 - v2; break;
//             case '*': result = v1 * v2; break;
//             case '/': result = v1 / v2; break;
//         }
//         val.push(result);
//     }
// }


// package stack;

// import java.util.Stack;

// public class Infix {
//     public static void main(String[] args) {
//         String str = "9-(4+3)*4/7";

//         Stack<Integer> val = new Stack<>();
//         Stack<Character> op = new Stack<>();

//         for(int i = 0; i < str.length(); i++){
//             char ch = str.charAt(i);

//             if(Character.isDigit(ch)){
//                 val.push(ch - '0');
//             }

//             else if(ch == '('){
//                 op.push(ch);
//             }

//             else if(ch == ')'){
//                 while(op.peek() != '('){
//                     performOperation(val, op);
//                 }
//                 op.pop();
//             }

//             else if(ch == '+' || ch == '-'){
//                 while(!op.isEmpty() && op.peek() != '('){
//                     performOperation(val, op);
//                 }
//                 op.push(ch);
//             }

//             else if(ch == '*' || ch == '/'){
//                 while(!op.isEmpty() && (op.peek() == '*' || op.peek() == '/')){
//                     performOperation(val, op);
//                 }
//                 op.push(ch);
//             }
//         }

//         while(!op.isEmpty()){
//             performOperation(val, op);
//         }

//         System.out.println("Result: " + val.pop());
//     }

//     static void performOperation(Stack<Integer> val, Stack<Character> op){
//         int v2 = val.pop();
//         int v1 = val.pop();
//         char operator = op.pop();

//         int result = 0;

//         switch(operator){
//             case '+': result = v1 + v2; break;
//             case '-': result = v1 - v2; break;
//             case '*': result = v1 * v2; break;
//             case '/': result = v1 / v2; break;
//         }

//         val.push(result);
//     }
// }

package stack;

import java.util.Stack;

public class Infix{
    public static void main(String[] args) {

        String str = "9-5+3*4/6";
        System.out.println(str);

        Stack<Integer> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for(int i = 0; i < str.length(); i++){

            char ch = str.charAt(i);
            int ascii = (int) ch;

            if(ascii >= 48 && ascii <= 57){
                val.push(ascii - 48);
            }

            else if(op.size() == 0){
                op.push(ch);
            }

            else{

                if(ch == '+' || ch == '-'){

                    while(op.size() > 0){
                        int v2 = val.pop();
                        int v1 = val.pop();

                        if(op.peek() == '-') val.push(v1 - v2);
                        if(op.peek() == '+') val.push(v1 + v2);
                        if(op.peek() == '*') val.push(v1 * v2);
                        if(op.peek() == '/') val.push(v1 / v2);

                        op.pop();
                    }

                    op.push(ch);
                }

                else if(ch == '*' || ch == '/'){

                    if(op.peek() == '*' || op.peek() == '/'){

                        int v2 = val.pop();
                        int v1 = val.pop();

                        if(op.peek() == '*') val.push(v1 * v2);
                        if(op.peek() == '/') val.push(v1 / v2);

                        op.pop();
                        op.push(ch);
                    }
                    else{
                        op.push(ch);
                    }
                }
            }
        }

        while(val.size() > 1){

            int v2 = val.pop();
            int v1 = val.pop();

            if(op.peek() == '-') val.push(v1 - v2);
            if(op.peek() == '+') val.push(v1 + v2);
            if(op.peek() == '*') val.push(v1 * v2);
            if(op.peek() == '/') val.push(v1 / v2);

            op.pop();
        }

        System.out.println(val.peek());
    }
}
