package p340ok;

import android.util.Log;

/* JADX INFO: renamed from: ok.q */
/* JADX INFO: loaded from: classes2.dex */
public class C9721q {

    /* JADX INFO: renamed from: a */
    public static a f36525a = new a("rbx");

    /* JADX INFO: renamed from: ok.q$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f36526a;

        /* JADX INFO: renamed from: b */
        public final int f36527b = 6;

        public a(String str) {
            this.f36526a = str;
        }

        /* JADX INFO: renamed from: a */
        public int m38952a(String str) {
            return 0;
        }

        /* JADX INFO: renamed from: b */
        public int m38953b(String str, String str2) {
            return 0;
        }

        /* JADX INFO: renamed from: c */
        public int m38954c(String str, String str2, Throwable th2) {
            return Log.d(str, m38959h(str2), th2);
        }

        /* JADX INFO: renamed from: d */
        public int m38955d(String str) {
            return Log.e(this.f36526a, m38959h(str));
        }

        /* JADX INFO: renamed from: e */
        public int m38956e(String str, String str2) {
            return Log.e(str, m38959h(str2));
        }

        /* JADX INFO: renamed from: f */
        public int m38957f(String str, String str2, Throwable th2) {
            return Log.e(str, m38959h(str2), th2);
        }

        /* JADX INFO: renamed from: g */
        public final String m38958g(StackTraceElement stackTraceElement) {
            String className = stackTraceElement.getClassName();
            int iLastIndexOf = className.lastIndexOf(46);
            return iLastIndexOf == -1 ? className : className.substring(iLastIndexOf + 1);
        }

        /* JADX INFO: renamed from: h */
        public final String m38959h(String str) {
            return m38960i(6) + str;
        }

        /* JADX INFO: renamed from: i */
        public final String m38960i(int i10) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            return (stackTrace == null || stackTrace.length <= i10) ? "[STACKTRACE MISMATCH]: " : String.format("[%s.%s()-%d]: ", m38958g(stackTrace[i10]), stackTrace[i10].getMethodName(), Integer.valueOf(stackTrace[i10].getLineNumber()));
        }

        /* JADX INFO: renamed from: j */
        public int m38961j(String str) {
            return Log.i(this.f36526a, m38959h(str));
        }

        /* JADX INFO: renamed from: k */
        public int m38962k(String str, String str2) {
            return Log.i(str, m38959h(str2));
        }

        /* JADX INFO: renamed from: l */
        public int m38963l(String str, String str2) {
            return Log.v(str, m38959h(str2));
        }

        /* JADX INFO: renamed from: m */
        public int m38964m(String str) {
            return Log.w(this.f36526a, m38959h(str));
        }

        /* JADX INFO: renamed from: n */
        public int m38965n(String str, String str2) {
            return Log.w(str, m38959h(str2));
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m38941a(String str) {
        return f36525a.m38952a(str);
    }

    /* JADX INFO: renamed from: b */
    public static int m38942b(String str, String str2) {
        return f36525a.m38953b(str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static int m38943c(String str, String str2, Throwable th2) {
        return f36525a.m38954c(str, str2, th2);
    }

    /* JADX INFO: renamed from: d */
    public static int m38944d(String str) {
        return f36525a.m38955d(str);
    }

    /* JADX INFO: renamed from: e */
    public static int m38945e(String str, String str2) {
        return f36525a.m38956e(str, str2);
    }

    /* JADX INFO: renamed from: f */
    public static int m38946f(String str, String str2, Throwable th2) {
        return f36525a.m38957f(str, str2, th2);
    }

    /* JADX INFO: renamed from: g */
    public static int m38947g(String str) {
        return f36525a.m38961j(str);
    }

    /* JADX INFO: renamed from: h */
    public static int m38948h(String str, String str2) {
        return f36525a.m38962k(str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static int m38949i(String str, String str2) {
        return f36525a.m38963l(str, str2);
    }

    /* JADX INFO: renamed from: j */
    public static int m38950j(String str) {
        return f36525a.m38964m(str);
    }

    /* JADX INFO: renamed from: k */
    public static int m38951k(String str, String str2) {
        return f36525a.m38965n(str, str2);
    }
}
