package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2777e0 {

    /* JADX INFO: renamed from: a */
    public AbstractC2785h f10914a;

    /* JADX INFO: renamed from: b */
    public C2809p f10915b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC2819s0 f10916c;

    /* JADX INFO: renamed from: d */
    public volatile AbstractC2785h f10917d;

    /* JADX INFO: renamed from: a */
    public void m13827a(InterfaceC2819s0 interfaceC2819s0) {
        if (this.f10916c != null) {
            return;
        }
        synchronized (this) {
            if (this.f10916c != null) {
                return;
            }
            try {
                if (this.f10914a != null) {
                    this.f10916c = interfaceC2819s0.mo14534i().mo13749b(this.f10914a, this.f10915b);
                    this.f10917d = this.f10914a;
                } else {
                    this.f10916c = interfaceC2819s0;
                    this.f10917d = AbstractC2785h.f10925b;
                }
            } catch (C2768b0 unused) {
                this.f10916c = interfaceC2819s0;
                this.f10917d = AbstractC2785h.f10925b;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m13828b() {
        if (this.f10917d != null) {
            return this.f10917d.size();
        }
        AbstractC2785h abstractC2785h = this.f10914a;
        if (abstractC2785h != null) {
            return abstractC2785h.size();
        }
        if (this.f10916c != null) {
            return this.f10916c.mo14533c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC2819s0 m13829c(InterfaceC2819s0 interfaceC2819s0) {
        m13827a(interfaceC2819s0);
        return this.f10916c;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC2819s0 m13830d(InterfaceC2819s0 interfaceC2819s0) {
        InterfaceC2819s0 interfaceC2819s1 = this.f10916c;
        this.f10914a = null;
        this.f10917d = null;
        this.f10916c = interfaceC2819s0;
        return interfaceC2819s1;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC2785h m13831e() {
        if (this.f10917d != null) {
            return this.f10917d;
        }
        AbstractC2785h abstractC2785h = this.f10914a;
        if (abstractC2785h != null) {
            return abstractC2785h;
        }
        synchronized (this) {
            try {
                if (this.f10917d != null) {
                    return this.f10917d;
                }
                if (this.f10916c == null) {
                    this.f10917d = AbstractC2785h.f10925b;
                } else {
                    this.f10917d = this.f10916c.mo13726b();
                }
                return this.f10917d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
