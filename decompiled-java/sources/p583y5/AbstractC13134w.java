package p583y5;

import android.util.Log;

/* JADX INFO: renamed from: y5.w */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13134w {

    /* JADX INFO: renamed from: a */
    public static final Object f48161a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile AbstractC13134w f48162b = null;

    /* JADX INFO: renamed from: c */
    public static final int f48163c = 20;

    /* JADX INFO: renamed from: y5.w$a */
    public static class a extends AbstractC13134w {

        /* JADX INFO: renamed from: d */
        public final int f48164d;

        public a(int i10) {
            super(i10);
            this.f48164d = i10;
        }

        @Override // p583y5.AbstractC13134w
        /* JADX INFO: renamed from: a */
        public void mo50186a(String str, String str2) {
            if (this.f48164d <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // p583y5.AbstractC13134w
        /* JADX INFO: renamed from: b */
        public void mo50187b(String str, String str2, Throwable th2) {
            if (this.f48164d <= 3) {
                Log.d(str, str2, th2);
            }
        }

        @Override // p583y5.AbstractC13134w
        /* JADX INFO: renamed from: c */
        public void mo50188c(String str, String str2) {
            if (this.f48164d <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // p583y5.AbstractC13134w
        /* JADX INFO: renamed from: d */
        public void mo50189d(String str, String str2, Throwable th2) {
            if (this.f48164d <= 6) {
                Log.e(str, str2, th2);
            }
        }

        @Override // p583y5.AbstractC13134w
        /* JADX INFO: renamed from: f */
        public void mo50190f(String str, String str2) {
            if (this.f48164d <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // p583y5.AbstractC13134w
        /* JADX INFO: renamed from: g */
        public void mo50191g(String str, String str2, Throwable th2) {
            if (this.f48164d <= 4) {
                Log.i(str, str2, th2);
            }
        }

        @Override // p583y5.AbstractC13134w
        /* JADX INFO: renamed from: j */
        public void mo50192j(String str, String str2) {
            if (this.f48164d <= 2) {
                Log.v(str, str2);
            }
        }

        @Override // p583y5.AbstractC13134w
        /* JADX INFO: renamed from: k */
        public void mo50193k(String str, String str2) {
            if (this.f48164d <= 5) {
                Log.w(str, str2);
            }
        }

        @Override // p583y5.AbstractC13134w
        /* JADX INFO: renamed from: l */
        public void mo50194l(String str, String str2, Throwable th2) {
            if (this.f48164d <= 5) {
                Log.w(str, str2, th2);
            }
        }
    }

    public AbstractC13134w(int i10) {
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC13134w m50183e() {
        AbstractC13134w abstractC13134w;
        synchronized (f48161a) {
            try {
                if (f48162b == null) {
                    f48162b = new a(3);
                }
                abstractC13134w = f48162b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC13134w;
    }

    /* JADX INFO: renamed from: h */
    public static void m50184h(AbstractC13134w abstractC13134w) {
        synchronized (f48161a) {
            try {
                if (f48162b == null) {
                    f48162b = abstractC13134w;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m50185i(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(23);
        sb2.append("WM-");
        int i10 = f48163c;
        if (length >= i10) {
            sb2.append(str.substring(0, i10));
        } else {
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo50186a(String str, String str2);

    /* JADX INFO: renamed from: b */
    public abstract void mo50187b(String str, String str2, Throwable th2);

    /* JADX INFO: renamed from: c */
    public abstract void mo50188c(String str, String str2);

    /* JADX INFO: renamed from: d */
    public abstract void mo50189d(String str, String str2, Throwable th2);

    /* JADX INFO: renamed from: f */
    public abstract void mo50190f(String str, String str2);

    /* JADX INFO: renamed from: g */
    public abstract void mo50191g(String str, String str2, Throwable th2);

    /* JADX INFO: renamed from: j */
    public abstract void mo50192j(String str, String str2);

    /* JADX INFO: renamed from: k */
    public abstract void mo50193k(String str, String str2);

    /* JADX INFO: renamed from: l */
    public abstract void mo50194l(String str, String str2, Throwable th2);
}
