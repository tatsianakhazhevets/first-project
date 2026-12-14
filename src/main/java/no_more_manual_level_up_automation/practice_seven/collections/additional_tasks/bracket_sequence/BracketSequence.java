package no_more_manual_level_up_automation.practice_seven.collections.additional_tasks.bracket_sequence;

import java.util.ArrayDeque;
import java.util.Deque;

public class BracketSequence {

    public boolean isCorrectSequence(String bracketSequence) {

        if(bracketSequence == null) return false;

        Deque<Character> bracketStorage = new ArrayDeque<>();

        for (char bracket : bracketSequence.toCharArray()) {
            if(bracket == '(' || bracket == '{' ||  bracket == '[') {
                bracketStorage.push(bracket);

            } else if (bracket == ')' || bracket == '}' ||  bracket == ']') {

                if(bracketStorage.isEmpty()) {
                    return false;
                }

                if (bracket == ')' && bracketStorage.peek() == '(' ||
                        bracket == '}' && bracketStorage.peek() == '{' ||
                        bracket == ']' && bracketStorage.peek() == '[') {
                    bracketStorage.pop();
                } else {
                    return false;
                }

            } else {
                return false;
            }
        }
        return bracketStorage.isEmpty();
    }
}

class BracketSequenceDemo {
    public static void main(String[] args) {
        BracketSequence bracketSequence = new BracketSequence();
        String bs1 = "(){}[]";
        System.out.println(bracketSequence.isCorrectSequence(bs1));

        System.out.println();
        String bs2 = "{[()]}";
        System.out.println(bracketSequence.isCorrectSequence(bs2));

        System.out.println();
        String bs3 = ")({}[]";
        System.out.println(bracketSequence.isCorrectSequence(bs3));

        System.out.println();
        String bs4 = "{}][";
        System.out.println(bracketSequence.isCorrectSequence(bs4));

        System.out.println();
        String bs5 = "([)]";
        System.out.println(bracketSequence.isCorrectSequence(bs5));

        System.out.println();
        String bs6 = "wer";
        System.out.println(bracketSequence.isCorrectSequence(bs6));

        System.out.println();
        String bs7 = "(";
        System.out.println(bracketSequence.isCorrectSequence(bs7));

        System.out.println();
        String bs8 = null;
        System.out.println(bracketSequence.isCorrectSequence(bs8));
    }
}