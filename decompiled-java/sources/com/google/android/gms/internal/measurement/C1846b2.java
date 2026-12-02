package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b2 */
/* JADX INFO: loaded from: classes.dex */
public final class C1846b2 extends C2088o0 implements InterfaceC1903e2 {
    public C1846b2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1903e2
    /* JADX INFO: renamed from: p */
    public final void mo10048p(String str, String str2, Bundle bundle, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        C2124q0.m11084c(parcelM11021s2, bundle);
        parcelM11021s2.writeLong(j10);
        m11022t2(1, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1903e2
    public final int zzf() {
        Parcel parcelM11020r2 = m11020r2(2, m11021s2());
        int i10 = parcelM11020r2.readInt();
        parcelM11020r2.recycle();
        return i10;
    }
}
