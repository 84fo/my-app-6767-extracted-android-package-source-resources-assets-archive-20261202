package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import p331ob.InterfaceC9213a9;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p3 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC2109p3 extends AbstractBinderC1865c2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9213a9 f8802a;

    public BinderC2109p3(InterfaceC9213a9 interfaceC9213a9) {
        this.f8802a = interfaceC9213a9;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1903e2
    /* JADX INFO: renamed from: p */
    public final void mo10048p(String str, String str2, Bundle bundle, long j10) {
        this.f8802a.mo37563a(str, str2, bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1903e2
    public final int zzf() {
        return System.identityHashCode(this.f8802a);
    }
}
