package p329o9;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: o9.t */
/* JADX INFO: loaded from: classes.dex */
public final class C9180t {

    /* JADX INFO: renamed from: b */
    public static C9180t f34947b;

    /* JADX INFO: renamed from: c */
    public static final C9183u f34948c = new C9183u(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a */
    public C9183u f34949a;

    @NonNull
    /* JADX INFO: renamed from: b */
    public static synchronized C9180t m37519b() {
        try {
            if (f34947b == null) {
                f34947b = new C9180t();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f34947b;
    }

    /* JADX INFO: renamed from: a */
    public C9183u m37520a() {
        return this.f34949a;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m37521c(C9183u c9183u) {
        try {
            if (c9183u == null) {
                this.f34949a = f34948c;
                return;
            }
            C9183u c9183u2 = this.f34949a;
            if (c9183u2 == null || c9183u2.m37528E3() < c9183u.m37528E3()) {
                this.f34949a = c9183u;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
