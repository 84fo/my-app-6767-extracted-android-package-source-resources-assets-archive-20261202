package p325o5;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: o5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9090a {

    /* JADX INFO: renamed from: a */
    public static long f34612a;

    /* JADX INFO: renamed from: b */
    public static Method f34613b;

    /* JADX INFO: renamed from: c */
    public static Method f34614c;

    /* JADX INFO: renamed from: d */
    public static Method f34615d;

    /* JADX INFO: renamed from: e */
    public static Method f34616e;

    /* JADX INFO: renamed from: a */
    public static void m37187a(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            C9092c.m37201a(m37198l(str), i10);
        } else {
            m37188b(m37198l(str), i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m37188b(@NonNull String str, int i10) {
        try {
            if (f34614c == null) {
                f34614c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f34614c.invoke(null, Long.valueOf(f34612a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            m37193g("asyncTraceBegin", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m37189c(@NonNull String str) {
        C9091b.m37199a(m37198l(str));
    }

    /* JADX INFO: renamed from: d */
    public static void m37190d(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            C9092c.m37202b(m37198l(str), i10);
        } else {
            m37191e(m37198l(str), i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m37191e(@NonNull String str, int i10) {
        try {
            if (f34615d == null) {
                f34615d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f34615d.invoke(null, Long.valueOf(f34612a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            m37193g("asyncTraceEnd", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m37192f() {
        C9091b.m37200b();
    }

    /* JADX INFO: renamed from: g */
    public static void m37193g(@NonNull String str, @NonNull Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m37194h() {
        return Build.VERSION.SDK_INT >= 29 ? C9092c.m37203c() : m37195i();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m37195i() {
        try {
            if (f34613b == null) {
                f34612a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f34613b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f34613b.invoke(null, Long.valueOf(f34612a))).booleanValue();
        } catch (Exception e10) {
            m37193g("isTagEnabled", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m37196j(@NonNull String str, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            C9092c.m37204d(m37198l(str), i10);
        } else {
            m37197k(m37198l(str), i10);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m37197k(@NonNull String str, int i10) {
        try {
            if (f34616e == null) {
                f34616e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f34616e.invoke(null, Long.valueOf(f34612a), str, Integer.valueOf(i10));
        } catch (Exception e10) {
            m37193g("traceCounter", e10);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public static String m37198l(@NonNull String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
