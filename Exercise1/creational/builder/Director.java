package creational.builder;

public class Director {
    private ReportBuilder builder;

    public Director(ReportBuilder builder) {
        this.builder = builder;
    }

    public void constructFullReport() {
        builder.buildHeader();
        builder.buildBody();
        builder.buildChart();
        builder.buildFooter();
    }

    public void constructPartialReport() {
        builder.buildHeader();
        builder.buildBody();
    }
}