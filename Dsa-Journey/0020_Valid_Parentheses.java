/*
 * Problem: 0020 - Valid Parentheses
 * Difficulty: Easy
 * URL: https://leetcode.com/problems/valid-parentheses/
 * 
 * Description:
 * Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.
 * 
 * An input string is valid if:
 * 
 * 
 * 	Open brackets must be closed by the same type of brackets.
 * 	Open brackets must be closed in the correct order.
 * 	Every close bracket has a corresponding open bracket of the same type.
 * 
 * 
 *  
 * Example 1:
 * 
 * 
 * Input: s = "()"
 * 
 * Output: true
 * 
 * 
 * Example 2:
 * 
 * 
 * Input: s = "()[]{}"
 * 
 * Output: true
 * 
 * 
 * Example 3:
 * 
 * 
 * Input: s = "(]"
 * 
 * Output: false
 * 
 * 
 * Example 4:
 * 
 * 
 * Input: s = "([])"
 * 
 * Output: true
 * 
 * 
 * Example 5:
 * 
 * 
 * Input: s = "([)]"
 * 
 * Output: false
 * 
 * 
 *  
 * Constraints:
 * 
 * 
 * 	1 <= s.length <= 104
 * 	s consists of parentheses only '()[]{}'.
 * 
 * Sample Test Case:
 *   "()"
 */

class Solution {
    public boolean isValid(String s) {
        Stack<Character>st = new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch == '(' || ch == '{' || ch == '['){
                st.push(ch);
            }
            else{
                if(st.isEmpty()){
                    return false;
                }
                char top = st.pop();
                if(ch == ')' && top!='('){
                    return false;
                }
                else if(ch == ']' && top!='['){
                    return false;
                }
                else if(ch == '}' && top!='{'){
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}