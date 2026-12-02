package p467u2;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: u2.o */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C11592o {

    /* JADX INFO: renamed from: a */
    public static long f42406a;

    /* JADX INFO: renamed from: b */
    public static Method f42407b;

    /* JADX INFO: renamed from: c */
    public static Method f42408c;

    /* JADX INFO: renamed from: d */
    public static Method f42409d;

    /* JADX INFO: renamed from: e */
    public static Method f42410e;

    /* JADX INFO: renamed from: u2.o$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static boolean m45005a() {
            return Trace.isEnabled();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 29) {
            try {
                f42406a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                Class cls = Long.TYPE;
                f42407b = Trace.class.getMethod("isTagEnabled", cls);
                Class cls2 = Integer.TYPE;
                f42408c = Trace.class.getMethod("asyncTraceBegin", cls, String.class, cls2);
                f42409d = Trace.class.getMethod("asyncTraceEnd", cls, String.class, cls2);
                f42410e = Trace.class.getMethod("traceCounter", cls, String.class, cls2);
            } catch (Exception e10) {
                Log.i("TraceCompat", "Unable to initialize via reflection.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45002a(String str) {
        Trace.beginSection(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m45003b() {
        Trace.endSection();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m45004c() {
        if (Build.VERSION.SDK_INT >= 29) {
            return a.m45005a();
        }
        try {
            return ((Boolean) f42407b.invoke(null, Long.valueOf(f42406a))).booleanValue();
        } catch (Exception unused) {
            Log.v("TraceCompat", "Unable to invoke isTagEnabled() via reflection.");
            return false;
        }
    }
}
