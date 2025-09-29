package creational.builder;

public class CustomReportBuilder implements ReportBuilder {
    private Report report;

    public CustomReportBuilder() {
        this.report = new Report();
    }

    @Override
    public void buildHeader() {
        report.setHeader("Custom Report Header");
    }

    @Override
    public void buildBody() {
        report.setBody("This is the body of the report with details.");
    }

    @Override
    public void buildChart() {
        report.setChart("Bar Chart: Sales vs Revenue");
    }

    @Override
    public void buildFooter() {
        report.setFooter("Report Footer: Confidential");
    }

    @Override
    public Report getReport() {
        return report;
    }
}