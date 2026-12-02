package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.j */
/* JADX INFO: loaded from: classes.dex */
public final class C2405j extends C2372g implements InterfaceC2438m {
    public C2405j(IBinder iBinder) {
        super(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2438m
    /* JADX INFO: renamed from: o1 */
    public final void mo11885o1(String str, String str2, InterfaceC2460o interfaceC2460o) {
        Parcel parcelM11794r2 = m11794r2();
        parcelM11794r2.writeString(str);
        parcelM11794r2.writeString(str2);
        C2394i.m11847c(parcelM11794r2, interfaceC2460o);
        m11796t2(1, parcelM11794r2);
    }
}
