package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2345d5 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2565x5 f9118a;

    /* JADX INFO: renamed from: b */
    public volatile AbstractC2508s3 f9119b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC2565x5 f9120c;

    /* JADX INFO: renamed from: d */
    public volatile boolean f9121d;

    public C2345d5(InterfaceC2565x5 interfaceC2565x5) {
        if (interfaceC2565x5 == null) {
            throw new IllegalArgumentException("message cannot be null");
        }
        this.f9120c = interfaceC2565x5;
        this.f9118a = interfaceC2565x5.mo12129f();
        C2366f4 c2366f4 = C2366f4.f9138b;
        int i10 = C2354e3.f9126a;
        this.f9119b = null;
        this.f9121d = false;
    }

    /* JADX INFO: renamed from: a */
    public final int m11739a(int i10) {
        int iM11552v = AbstractC2311a4.m11552v(8);
        return iM11552v + iM11552v + AbstractC2311a4.m11552v(16) + AbstractC2311a4.m11552v(i10) + m11740b(3);
    }

    /* JADX INFO: renamed from: b */
    public final int m11740b(int i10) {
        return AbstractC2311a4.m11552v(24) + m11741c();
    }

    /* JADX INFO: renamed from: c */
    public final int m11741c() {
        int iM11742d = m11742d();
        return AbstractC2311a4.m11552v(iM11742d) + iM11742d;
    }

    /* JADX INFO: renamed from: d */
    public final int m11742d() {
        return this.f9119b != null ? this.f9119b.mo11966d() : this.f9120c.zzn();
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC2508s3 m11743e() {
        if (this.f9119b != null) {
            return this.f9119b;
        }
        synchronized (this) {
            try {
                if (this.f9119b != null) {
                    return this.f9119b;
                }
                this.f9119b = this.f9120c.mo11712e();
                return this.f9119b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean equals(Object obj) {
        return m11744f().equals(obj);
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC2565x5 m11744f() {
        try {
            return this.f9120c;
        } catch (C2367f5 unused) {
            C2366f4.m11780b();
            return this.f9118a;
        }
    }

    public final int hashCode() {
        return m11744f().hashCode();
    }

    public final String toString() {
        return m11744f().toString();
    }
}
