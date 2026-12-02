package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2455n5 implements InterfaceC2543v5 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2543v5[] f9339a;

    public C2455n5(InterfaceC2543v5... interfaceC2543v5Arr) {
        this.f9339a = interfaceC2543v5Arr;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2543v5
    /* JADX INFO: renamed from: a */
    public final InterfaceC2532u5 mo11971a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            InterfaceC2543v5 interfaceC2543v5 = this.f9339a[i10];
            if (interfaceC2543v5.mo11972b(cls)) {
                return interfaceC2543v5.mo11971a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2543v5
    /* JADX INFO: renamed from: b */
    public final boolean mo11972b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f9339a[i10].mo11972b(cls)) {
                return true;
            }
        }
        return false;
    }
}
