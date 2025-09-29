package structural.decorator;

public class UnderlineDecorator extends TextDecorator {
    public UnderlineDecorator(Text decoratedText) {
        super(decoratedText);
    }

    @Override
    public String format() {
        return "~" + super.format() + "~"; // using ~ to indicate underline
    }
}