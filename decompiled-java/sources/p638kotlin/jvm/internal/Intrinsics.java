package p638kotlin.jvm.internal;

import java.util.Arrays;
import p634zt.C13934d0;
import p634zt.C13935e;

/* JADX INFO: loaded from: classes2.dex */
public class Intrinsics {

    /* JADX INFO: renamed from: kotlin.jvm.internal.Intrinsics$a */
    public static class C7244a {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m30299a(Double d10, double d11) {
        return d10 != null && d10.doubleValue() == d11;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m30300b(Float f10, float f11) {
        return f10 != null && f10.floatValue() == f11;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m30301c(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static void checkNotNull(Object obj) {
        if (obj == null) {
            m30311m();
        }
    }

    public static void checkNotNullExpressionValue(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m30308j(new NullPointerException(str + " must not be null")));
    }

    public static void checkNotNullParameter(Object obj, String str) {
        if (obj == null) {
            m30315q(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m30302d(Object obj, String str) {
        if (obj == null) {
            m30312n(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m30303e(Object obj, String str) {
        if (obj == null) {
            m30314p(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m30304f(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i10 == i11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: g */
    public static int m30305g(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: h */
    public static String m30306h(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Intrinsics.class.getName();
        int i10 = 0;
        while (!stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        while (stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        StackTraceElement stackTraceElement = stackTrace[i10];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* JADX INFO: renamed from: i */
    public static void m30307i(int i10, String str) {
        m30316r();
    }

    /* JADX INFO: renamed from: j */
    public static <T extends Throwable> T m30308j(T t8) {
        return (T) m30309k(t8, Intrinsics.class.getName());
    }

    /* JADX INFO: renamed from: k */
    public static <T extends Throwable> T m30309k(T t8, String str) {
        StackTraceElement[] stackTrace = t8.getStackTrace();
        int length = stackTrace.length;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(stackTrace[i11].getClassName())) {
                i10 = i11;
            }
        }
        t8.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i10 + 1, length));
        return t8;
    }

    /* JADX INFO: renamed from: l */
    public static String m30310l(String str, Object obj) {
        return str + obj;
    }

    /* JADX INFO: renamed from: m */
    public static void m30311m() {
        throw ((NullPointerException) m30308j(new NullPointerException()));
    }

    /* JADX INFO: renamed from: n */
    public static void m30312n(String str) {
        throw ((NullPointerException) m30308j(new NullPointerException(str)));
    }

    /* JADX INFO: renamed from: o */
    public static void m30313o() {
        throw ((C13935e) m30308j(new C13935e()));
    }

    /* JADX INFO: renamed from: p */
    public static void m30314p(String str) {
        throw ((IllegalArgumentException) m30308j(new IllegalArgumentException(m30306h(str))));
    }

    /* JADX INFO: renamed from: q */
    public static void m30315q(String str) {
        throw ((NullPointerException) m30308j(new NullPointerException(m30306h(str))));
    }

    /* JADX INFO: renamed from: r */
    public static void m30316r() {
        m30317s("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX INFO: renamed from: s */
    public static void m30317s(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* JADX INFO: renamed from: t */
    public static void m30318t(String str) {
        throw ((C13934d0) m30308j(new C13934d0(str)));
    }

    /* JADX INFO: renamed from: u */
    public static void m30319u(String str) {
        m30318t("lateinit property " + str + " has not been initialized");
    }
}
