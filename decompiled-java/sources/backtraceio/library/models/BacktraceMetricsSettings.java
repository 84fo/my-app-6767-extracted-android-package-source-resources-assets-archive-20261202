package backtraceio.library.models;

import backtraceio.library.services.BacktraceMetrics;
import p239k6.C6984b;

/* JADX INFO: loaded from: classes.dex */
public class BacktraceMetricsSettings {
    private final String baseUrl;
    private final int timeBetweenRetriesMillis;
    private final long timeIntervalMillis;
    private final String token;
    private final String universe;

    public BacktraceMetricsSettings(C6984b c6984b) {
        this(c6984b, BacktraceMetrics.defaultBaseUrl, BacktraceMetrics.defaultTimeIntervalMs, BacktraceMetrics.defaultTimeBetweenRetriesMs);
    }

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public String getSubmissionUrl(String str) {
        return getBaseUrl() + "/" + str + "/submit?token=" + getToken() + "&universe=" + getUniverseName();
    }

    public int getTimeBetweenRetriesMillis() {
        return this.timeBetweenRetriesMillis;
    }

    public long getTimeIntervalMillis() {
        return this.timeIntervalMillis;
    }

    public String getToken() {
        return this.token;
    }

    public String getUniverseName() {
        return this.universe;
    }

    public boolean isBacktraceServer() {
        return getUniverseName() != null;
    }

    public BacktraceMetricsSettings(C6984b c6984b, String str) {
        this(c6984b, str, BacktraceMetrics.defaultTimeIntervalMs, BacktraceMetrics.defaultTimeBetweenRetriesMs);
    }

    public BacktraceMetricsSettings(C6984b c6984b, long j10) {
        this(c6984b, BacktraceMetrics.defaultBaseUrl, j10, BacktraceMetrics.defaultTimeBetweenRetriesMs);
    }

    public BacktraceMetricsSettings(C6984b c6984b, String str, long j10) {
        this(c6984b, str, j10, BacktraceMetrics.defaultTimeBetweenRetriesMs);
    }

    public BacktraceMetricsSettings(C6984b c6984b, String str, long j10, int i10) {
        this.universe = c6984b.m29409g();
        this.token = c6984b.m29407e();
        this.baseUrl = str;
        this.timeIntervalMillis = j10;
        this.timeBetweenRetriesMillis = i10;
    }
}
