package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2350e extends BinderC2383h implements InterfaceC2361f {
    /* JADX INFO: renamed from: u2 */
    public static InterfaceC2361f m11753u2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC2361f ? (InterfaceC2361f) iInterfaceQueryLocalInterface : new C2339d(iBinder);
    }
}
