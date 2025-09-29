package creational.builder;

public interface ReportBuilder {
    void buildHeader();
    void buildBody();
    void buildChart();
    void buildFooter();
    Report getReport();
}