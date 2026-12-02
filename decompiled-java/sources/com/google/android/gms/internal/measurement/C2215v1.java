package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2215v1 extends C2088o0 implements InterfaceC2251x1 {
    public C2215v1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2251x1
    /* JADX INFO: renamed from: l */
    public final void mo11129l(Bundle bundle) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, bundle);
        m11022t2(1, parcelM11021s2);
    }
}
