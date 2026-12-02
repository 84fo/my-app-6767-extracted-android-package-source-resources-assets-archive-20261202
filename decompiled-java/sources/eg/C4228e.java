package eg;

import bg.C1243p;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: eg.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4228e {

    /* JADX INFO: renamed from: d */
    public static final long f17365d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e */
    public static final long f17366e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a */
    public final C1243p f17367a = C1243p.m6709c();

    /* JADX INFO: renamed from: b */
    public long f17368b;

    /* JADX INFO: renamed from: c */
    public int f17369c;

    /* JADX INFO: renamed from: c */
    public static boolean m20795c(int i10) {
        if (i10 != 429) {
            return i10 >= 500 && i10 < 600;
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m20796d(int i10) {
        return (i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized long m20797a(int i10) {
        if (m20795c(i10)) {
            return (long) Math.min(Math.pow(2.0d, this.f17369c) + this.f17367a.m6715e(), f17366e);
        }
        return f17365d;
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m20798b() {
        return this.f17369c == 0 || this.f17367a.m6713a() > this.f17368b;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m20799e() {
        this.f17369c = 0;
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m20800f(int i10) {
        if (m20796d(i10)) {
            m20799e();
            return;
        }
        this.f17369c++;
        this.f17368b = this.f17367a.m6713a() + m20797a(i10);
    }
}
