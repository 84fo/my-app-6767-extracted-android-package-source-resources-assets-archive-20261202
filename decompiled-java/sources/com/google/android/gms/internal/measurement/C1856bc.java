package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.bc */
/* JADX INFO: loaded from: classes.dex */
public class C1856bc {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC2172sc f8358a;

    /* JADX INFO: renamed from: b */
    public volatile AbstractC2043la f8359b;

    /* JADX INFO: renamed from: a */
    public final InterfaceC2172sc m10072a(InterfaceC2172sc interfaceC2172sc) {
        InterfaceC2172sc interfaceC2172sc2 = this.f8358a;
        this.f8359b = null;
        this.f8358a = interfaceC2172sc;
        return interfaceC2172sc2;
    }

    /* JADX INFO: renamed from: b */
    public final int m10073b() {
        if (this.f8359b != null) {
            return ((C2024ka) this.f8359b).f8536c.length;
        }
        if (this.f8358a != null) {
            return this.f8358a.mo10776a();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC2043la m10074c() {
        if (this.f8359b != null) {
            return this.f8359b;
        }
        synchronized (this) {
            try {
                if (this.f8359b != null) {
                    return this.f8359b;
                }
                if (this.f8358a == null) {
                    this.f8359b = AbstractC2043la.f8558b;
                } else {
                    this.f8359b = this.f8358a.mo11195b();
                }
                return this.f8359b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
