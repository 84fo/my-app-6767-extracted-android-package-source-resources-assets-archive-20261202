package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2142r0 extends C2088o0 implements InterfaceC2178t0 {
    public C2142r0(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2178t0
    /* JADX INFO: renamed from: j */
    public final Bundle mo11127j(Bundle bundle) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, bundle);
        Parcel parcelM11020r2 = m11020r2(1, parcelM11021s2);
        Bundle bundle2 = (Bundle) C2124q0.m11083b(parcelM11020r2, Bundle.CREATOR);
        parcelM11020r2.recycle();
        return bundle2;
    }
}
