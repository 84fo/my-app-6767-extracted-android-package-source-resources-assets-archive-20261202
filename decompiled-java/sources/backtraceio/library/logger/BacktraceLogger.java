package backtraceio.library.logger;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class BacktraceLogger {
    private static Logger logger = new BacktraceInternalLogger();

    /* JADX INFO: renamed from: d */
    public static int m6443d(String str, String str2) {
        return logger.mo6439d(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static int m6444e(String str, String str2) {
        return logger.mo6440e(str, str2);
    }

    public static Logger getLogger() {
        return logger;
    }

    @Deprecated
    public static void setLevel(@NotNull LogLevel logLevel) {
        Logger logger2 = logger;
        if (logger2 instanceof BacktraceInternalLogger) {
            ((BacktraceInternalLogger) logger2).setLevel(logLevel);
        }
    }

    public static void setLogger(@NotNull Logger logger2) {
        if (logger2 == null) {
            throw new IllegalArgumentException("Passed custom logger implementation can`t be null");
        }
        logger = logger2;
    }

    /* JADX INFO: renamed from: w */
    public static int m6446w(String str, String str2) {
        return logger.mo6442w(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static int m6445e(String str, String str2, Throwable th2) {
        return logger.mo6441e(str, str2, th2);
    }
}
