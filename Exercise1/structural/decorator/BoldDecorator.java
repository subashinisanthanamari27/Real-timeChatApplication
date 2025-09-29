package structural.decorator;

public class BoldDecorator extends TextDecorator {
    public BoldDecorator(Text decoratedText) {
        super(decoratedText);
    }

    @Override
    public String format() {
        return "**" + super.format() + "**"; // simple markdown-style bold
    }
}