package com.lab.smartcalc;


public class HistoryItem {
    private final String expression;
    private final String result;
    private final long timestamp;

    public HistoryItem(String expression, String result, long timestamp) {
        this.expression = expression;
        this.result = result;
        this.timestamp = timestamp;
    }

    public String getExpression() {
        return this.expression;
    }

    public String getResult() {
        return this.result;
    }

    public long getTimestamp() {
        return this.timestamp;
    }
}
