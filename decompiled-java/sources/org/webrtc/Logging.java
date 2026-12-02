package org.webrtc;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class Logging {

    /* JADX INFO: renamed from: a */
    public static final Logger f36874a = m39179a();

    /* JADX INFO: renamed from: b */
    public static volatile boolean f36875b;

    /* JADX INFO: renamed from: org.webrtc.Logging$a */
    public static /* synthetic */ class C9789a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36876a;

        static {
            int[] iArr = new int[EnumC9790b.values().length];
            f36876a = iArr;
            try {
                iArr[EnumC9790b.LS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36876a[EnumC9790b.LS_WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36876a[EnumC9790b.LS_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: org.webrtc.Logging$b */
    public enum EnumC9790b {
        LS_VERBOSE,
        LS_INFO,
        LS_WARNING,
        LS_ERROR,
        LS_NONE
    }

    /* JADX INFO: renamed from: a */
    public static Logger m39179a() {
        Logger logger = Logger.getLogger("org.webrtc.Logging");
        logger.setLevel(Level.ALL);
        return logger;
    }

    /* JADX INFO: renamed from: b */
    public static void m39180b(String str, String str2) {
        m39181c(EnumC9790b.LS_INFO, str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m39181c(EnumC9790b enumC9790b, String str, String str2) {
        Level level;
        if (str == null || str2 == null) {
            throw new IllegalArgumentException("Logging tag or message may not be null.");
        }
        if (f36875b) {
            nativeLog(enumC9790b.ordinal(), str, str2);
            return;
        }
        int i10 = C9789a.f36876a[enumC9790b.ordinal()];
        if (i10 == 1) {
            level = Level.SEVERE;
        } else if (i10 != 2) {
            level = i10 != 3 ? Level.FINE : Level.INFO;
        } else {
            level = Level.WARNING;
        }
        f36874a.log(level, str + ": " + str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m39182d(String str, String str2) {
        m39181c(EnumC9790b.LS_WARNING, str, str2);
    }

    private static native void nativeLog(int i10, String str, String str2);
}
