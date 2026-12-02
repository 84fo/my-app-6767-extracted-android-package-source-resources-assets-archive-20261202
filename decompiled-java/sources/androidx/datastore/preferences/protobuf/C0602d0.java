package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C0602d0 {

    /* JADX INFO: renamed from: a */
    public AbstractC0610g f2530a;

    /* JADX INFO: renamed from: b */
    public C0634o f2531b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC0644r0 f2532c;

    /* JADX INFO: renamed from: d */
    public volatile AbstractC0610g f2533d;

    /* JADX INFO: renamed from: a */
    public void m2610a(InterfaceC0644r0 interfaceC0644r0) {
        if (this.f2532c != null) {
            return;
        }
        synchronized (this) {
            if (this.f2532c != null) {
                return;
            }
            try {
                if (this.f2530a != null) {
                    this.f2532c = interfaceC0644r0.mo3267i().mo2591a(this.f2530a, this.f2531b);
                    this.f2533d = this.f2530a;
                } else {
                    this.f2532c = interfaceC0644r0;
                    this.f2533d = AbstractC0610g.f2541b;
                }
            } catch (C0593a0 unused) {
                this.f2532c = interfaceC0644r0;
                this.f2533d = AbstractC0610g.f2541b;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public int m2611b() {
        if (this.f2533d != null) {
            return this.f2533d.size();
        }
        AbstractC0610g abstractC0610g = this.f2530a;
        if (abstractC0610g != null) {
            return abstractC0610g.size();
        }
        if (this.f2532c != null) {
            return this.f2532c.mo3265c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC0644r0 m2612c(InterfaceC0644r0 interfaceC0644r0) {
        m2610a(interfaceC0644r0);
        return this.f2532c;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC0644r0 m2613d(InterfaceC0644r0 interfaceC0644r0) {
        InterfaceC0644r0 interfaceC0644r1 = this.f2532c;
        this.f2530a = null;
        this.f2533d = null;
        this.f2532c = interfaceC0644r0;
        return interfaceC0644r1;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC0610g m2614e() {
        if (this.f2533d != null) {
            return this.f2533d;
        }
        AbstractC0610g abstractC0610g = this.f2530a;
        if (abstractC0610g != null) {
            return abstractC0610g;
        }
        synchronized (this) {
            try {
                if (this.f2533d != null) {
                    return this.f2533d;
                }
                if (this.f2532c == null) {
                    this.f2533d = AbstractC0610g.f2541b;
                } else {
                    this.f2533d = this.f2532c.mo2565b();
                }
                return this.f2533d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
