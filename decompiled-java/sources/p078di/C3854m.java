package p078di;

import java.util.HashMap;
import java.util.function.LongSupplier;
import p340ok.C9721q;

/* JADX INFO: renamed from: di.m */
/* JADX INFO: loaded from: classes2.dex */
public class C3854m {

    /* JADX INFO: renamed from: d */
    public static C3854m f16175d;

    /* JADX INFO: renamed from: c */
    public LongSupplier f16178c = new LongSupplier() { // from class: di.l
        @Override // java.util.function.LongSupplier
        public final long getAsLong() {
            return System.currentTimeMillis();
        }
    };

    /* JADX INFO: renamed from: b */
    public HashMap<String, Long> f16177b = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public long f16176a = 180000;

    /* JADX INFO: renamed from: b */
    public static C3854m m19633b() {
        C3854m c3854m = f16175d;
        if (c3854m != null) {
            return c3854m;
        }
        synchronized (C3854m.class) {
            try {
                if (f16175d == null) {
                    f16175d = new C3854m();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f16175d;
    }

    /* JADX INFO: renamed from: a */
    public boolean m19634a(String str) {
        C9721q.m38948h("WebFragmentRefreshHelper", "Checking is refresh is needed. url=" + str);
        boolean z10 = false;
        if (this.f16177b.containsKey(str)) {
            long jLongValue = this.f16177b.get(str).longValue();
            this.f16177b.put(str, Long.valueOf(this.f16178c.getAsLong()));
            z10 = this.f16178c.getAsLong() - jLongValue >= this.f16176a;
            C9721q.m38948h("WebFragmentRefreshHelper", "Needs refresh=" + z10);
        }
        return z10;
    }

    /* JADX INFO: renamed from: c */
    public void m19635c(String str) {
        this.f16177b.put(str, Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: d */
    public void m19636d(long j10) {
        this.f16176a = j10;
    }
}
