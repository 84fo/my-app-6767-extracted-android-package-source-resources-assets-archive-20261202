package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.ic */
/* JADX INFO: loaded from: classes.dex */
public final class C1989ic implements InterfaceC2136qc {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2136qc[] f8503a;

    public C1989ic(InterfaceC2136qc... interfaceC2136qcArr) {
        this.f8503a = interfaceC2136qcArr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2136qc
    /* JADX INFO: renamed from: a */
    public final boolean mo10543a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f8503a[i10].mo10543a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2136qc
    /* JADX INFO: renamed from: b */
    public final InterfaceC2118pc mo10544b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            InterfaceC2136qc interfaceC2136qc = this.f8503a[i10];
            if (interfaceC2136qc.mo10543a(cls)) {
                return interfaceC2136qc.mo10544b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
