package p239k6;

import android.content.Context;
import backtraceio.library.anr.AnrType;
import backtraceio.library.anr.BacktraceANRHandler;
import backtraceio.library.anr.BacktraceANRSettings;
import backtraceio.library.anr.BacktraceAppExitInfoSenderHandler;
import backtraceio.library.base.BacktraceBase;
import backtraceio.library.events.OnServerResponseEventListener;
import backtraceio.library.interfaces.Database;
import backtraceio.library.models.json.BacktraceReport;
import backtraceio.library.watchdog.BacktraceANRHandlerWatchdog;
import backtraceio.library.watchdog.OnApplicationNotRespondingEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: k6.a */
/* JADX INFO: loaded from: classes.dex */
public class C6983a extends BacktraceBase {

    /* JADX INFO: renamed from: a */
    public BacktraceANRHandler f27607a;

    public C6983a(Context context, C6984b c6984b) {
        this(context, c6984b, (Database) null);
    }

    /* JADX INFO: renamed from: a */
    public BacktraceANRHandler m29394a(AnrType anrType, BacktraceANRSettings backtraceANRSettings) {
        if (anrType == AnrType.ApplicationExit) {
            return new BacktraceAppExitInfoSenderHandler(this, this.context);
        }
        if (anrType == AnrType.Threshold) {
            return new BacktraceANRHandlerWatchdog(this, backtraceANRSettings.getTimeout(), backtraceANRSettings.isDebug());
        }
        throw new IllegalArgumentException("Unsupported type of ANR: " + anrType.name());
    }

    /* JADX INFO: renamed from: b */
    public void m29395b(int i10, OnApplicationNotRespondingEvent onApplicationNotRespondingEvent) {
        m29396c(i10, onApplicationNotRespondingEvent, false);
    }

    /* JADX INFO: renamed from: c */
    public void m29396c(int i10, OnApplicationNotRespondingEvent onApplicationNotRespondingEvent, boolean z10) {
        m29398e(new BacktraceANRSettings(i10, onApplicationNotRespondingEvent, z10));
    }

    /* JADX INFO: renamed from: d */
    public void m29397d(AnrType anrType, BacktraceANRSettings backtraceANRSettings) {
        this.f27607a = m29399f(anrType, backtraceANRSettings);
    }

    /* JADX INFO: renamed from: e */
    public void m29398e(BacktraceANRSettings backtraceANRSettings) {
        m29397d(AnrType.Threshold, backtraceANRSettings);
    }

    /* JADX INFO: renamed from: f */
    public BacktraceANRHandler m29399f(AnrType anrType, BacktraceANRSettings backtraceANRSettings) {
        BacktraceANRHandler backtraceANRHandlerM29394a = m29394a(anrType, backtraceANRSettings);
        if (backtraceANRSettings.getOnApplicationNotRespondingEvent() != null) {
            backtraceANRHandlerM29394a.setOnApplicationNotRespondingEvent(backtraceANRSettings.getOnApplicationNotRespondingEvent());
        }
        return backtraceANRHandlerM29394a;
    }

    /* JADX INFO: renamed from: g */
    public void m29400g(Throwable th2) {
        m29401h(th2, null);
    }

    /* JADX INFO: renamed from: h */
    public void m29401h(Throwable th2, OnServerResponseEventListener onServerResponseEventListener) {
        m29402i(th2, null, onServerResponseEventListener);
    }

    /* JADX INFO: renamed from: i */
    public void m29402i(Throwable th2, Map<String, Object> map, OnServerResponseEventListener onServerResponseEventListener) {
        super.send(new BacktraceReport(th2, map), onServerResponseEventListener);
    }

    @Override // backtraceio.library.base.BacktraceBase, backtraceio.library.interfaces.Client
    public void send(BacktraceReport backtraceReport) {
        send(backtraceReport, null);
    }

    public C6983a(Context context, C6984b c6984b, List<String> list) {
        this(context, c6984b, (Database) null, list);
    }

    @Override // backtraceio.library.base.BacktraceBase
    public void send(BacktraceReport backtraceReport, OnServerResponseEventListener onServerResponseEventListener) {
        super.send(backtraceReport, onServerResponseEventListener);
    }

    public C6983a(Context context, C6984b c6984b, Database database) {
        this(context, c6984b, database, new HashMap());
    }

    public C6983a(Context context, C6984b c6984b, Database database, List<String> list) {
        this(context, c6984b, database, null, list);
    }

    public C6983a(Context context, C6984b c6984b, Database database, Map<String, Object> map) {
        this(context, c6984b, database, map, null);
    }

    public C6983a(Context context, C6984b c6984b, Database database, Map<String, Object> map, List<String> list) {
        super(context, c6984b, database, map, list);
    }
}
