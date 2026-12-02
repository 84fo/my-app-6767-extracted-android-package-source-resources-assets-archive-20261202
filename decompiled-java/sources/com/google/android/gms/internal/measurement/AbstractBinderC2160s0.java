package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2160s0 extends BinderC2106p0 implements InterfaceC2178t0 {
    /* JADX INFO: renamed from: s2 */
    public static InterfaceC2178t0 m11157s2(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC2178t0 ? (InterfaceC2178t0) iInterfaceQueryLocalInterface : new C2142r0(iBinder);
    }
}
