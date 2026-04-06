import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class CustomStringBuilder {
    //можно использовать массив char как было в старых версиях StringBuilder, но я чуть облегчил себе жизнь
    List<Character> line;
    Stack<List<Character>> memory = new Stack<>();

    public CustomStringBuilder(String input) {
        this.line = new ArrayList<>();
        for (char letter : input.toCharArray()) {
            line.add(letter);
        }
        memory.push(new ArrayList<>(line));
    }

    public void append(String input) {
        for (char letter : input.toCharArray()) {
            line.add(letter);
        }
        memory.push(new ArrayList<>(line));
    }

    public void deleteCharAt(int index) {
        this.line.remove(index);
        memory.push(this.line);
    }

    public void reverse() {
        Collections.reverse(this.line);
        memory.push(new ArrayList<>(line));
    }

    public void undo() {
        if (memory.size() > 1) {
            memory.pop();
            this.line = new ArrayList<>(memory.peek());
        }
    }

    public String toLine() {
        char[] result = new char[this.line.size()];
        for (int i = 0; i < this.line.size(); i++) {
            result[i] = this.line.get(i);
        }
        return new String(result);
    }
}
