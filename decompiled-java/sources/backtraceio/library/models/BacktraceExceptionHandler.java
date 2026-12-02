package backtraceio.library.models;

import backtraceio.library.events.OnServerResponseEventListener;
import backtraceio.library.logger.BacktraceLogger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import p239k6.C6983a;

/* JADX INFO: loaded from: classes.dex */
public class BacktraceExceptionHandler implements Thread.UncaughtExceptionHandler {
    private static final String LOG_TAG = "BacktraceExceptionHandler";
    private static final Map<String, Object> customAttributes = new HashMap<String, Object>() { // from class: backtraceio.library.models.BacktraceExceptionHandler.1
        {
            put(BacktraceAttributeConsts.ErrorType, BacktraceAttributeConsts.UnhandledExceptionAttributeType);
        }
    };
    private final C6983a client;
    private final Thread.UncaughtExceptionHandler rootHandler;
    private final CountDownLatch signal = new CountDownLatch(1);

    private BacktraceExceptionHandler(C6983a c6983a) {
        BacktraceLogger.m6443d(LOG_TAG, "BacktraceExceptionHandler initialization");
        this.client = c6983a;
        this.rootHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6447a(BacktraceExceptionHandler backtraceExceptionHandler, Thread thread, Throwable th2, BacktraceResult backtraceResult) {
        backtraceExceptionHandler.getClass();
        BacktraceLogger.m6443d(LOG_TAG, "Root handler event callback");
        backtraceExceptionHandler.rootHandler.uncaughtException(thread, th2);
        backtraceExceptionHandler.signal.countDown();
    }

    public static void enable(C6983a c6983a) {
        new BacktraceExceptionHandler(c6983a);
    }

    private OnServerResponseEventListener getCallbackToDefaultHandler(final Thread thread, final Throwable th2) {
        return new OnServerResponseEventListener() { // from class: backtraceio.library.models.a
            @Override // backtraceio.library.events.OnServerResponseEventListener
            public final void onEvent(BacktraceResult backtraceResult) {
                BacktraceExceptionHandler.m6447a(this.f4865a, thread, th2, backtraceResult);
            }
        };
    }

    public static void setCustomAttributes(Map<String, Object> map) {
        customAttributes.putAll(map);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th2) {
        OnServerResponseEventListener callbackToDefaultHandler = getCallbackToDefaultHandler(thread, th2);
        String str = LOG_TAG;
        BacktraceLogger.m6445e(str, "Sending uncaught exception to Backtrace API", th2);
        this.client.m29402i(th2, customAttributes, callbackToDefaultHandler);
        BacktraceLogger.m6443d(str, "Uncaught exception sent to Backtrace API");
        try {
            BacktraceLogger.m6443d(str, "Default uncaught exception handler");
            this.signal.await();
        } catch (Exception e10) {
            BacktraceLogger.m6445e(LOG_TAG, "Exception during waiting for response", e10);
        }
    }
}
