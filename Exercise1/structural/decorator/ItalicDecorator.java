package structural.decorator;

public class ItalicDecorator extends TextDecorator {
    public ItalicDecorator(Text decoratedText) {
        super(decoratedText);
    }

    @Override
    public String format() {
        return "_" + super.format() + "_"; // simple markdown-style italic
    }
}