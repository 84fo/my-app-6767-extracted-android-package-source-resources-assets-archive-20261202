package com.google.android.gms.internal.play_billing;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2416k extends BinderC2383h implements InterfaceC2438m {
    /* JADX INFO: renamed from: u2 */
    public static InterfaceC2438m m11895u2(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC2438m ? (InterfaceC2438m) iInterfaceQueryLocalInterface : new C2405j(iBinder);
    }
}
