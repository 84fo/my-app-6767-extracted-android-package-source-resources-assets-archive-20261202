package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.fb */
/* JADX INFO: loaded from: classes.dex */
public final class C1931fb implements InterfaceC2136qc {

    /* JADX INFO: renamed from: a */
    public static final C1931fb f8448a = new C1931fb();

    /* JADX INFO: renamed from: c */
    public static C1931fb m10542c() {
        return f8448a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2136qc
    /* JADX INFO: renamed from: a */
    public final boolean mo10543a(Class cls) {
        return AbstractC2025kb.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2136qc
    /* JADX INFO: renamed from: b */
    public final InterfaceC2118pc mo10544b(Class cls) {
        if (!AbstractC2025kb.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC2118pc) AbstractC2025kb.m10768s(cls.asSubclass(AbstractC2025kb.class)).mo9963E(3, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}
