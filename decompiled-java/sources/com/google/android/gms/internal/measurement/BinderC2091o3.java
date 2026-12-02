package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import p331ob.InterfaceC9628z8;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o3 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC2091o3 extends AbstractBinderC1865c2 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9628z8 f8770a;

    public BinderC2091o3(InterfaceC9628z8 interfaceC9628z8) {
        this.f8770a = interfaceC9628z8;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1903e2
    /* JADX INFO: renamed from: p */
    public final void mo10048p(String str, String str2, Bundle bundle, long j10) {
        this.f8770a.mo38113a(str, str2, bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1903e2
    public final int zzf() {
        return System.identityHashCode(this.f8770a);
    }
}
