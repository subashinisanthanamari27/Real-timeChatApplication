package creational.builder;

public class Report {
    private String header;
    private String body;
    private String chart;
    private String footer;

    public void setHeader(String header) {
        this.header = header;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void setChart(String chart) {
        this.chart = chart;
    }

    public void setFooter(String footer) {
        this.footer = footer;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (header != null) sb.append("Header: ").append(header).append("\n");
        if (body != null) sb.append("Body: ").append(body).append("\n");
        if (chart != null) sb.append("Chart: ").append(chart).append("\n");
        if (footer != null) sb.append("Footer: ").append(footer).append("\n");
        return sb.toString();
    }
}