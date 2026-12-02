package com.google.android.gms.internal.play_billing;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2317b extends BinderC2383h implements InterfaceC2328c {
    public AbstractBinderC2317b() {
        super("com.android.vending.billing.IInAppBillingInitializeCallback");
    }

    @Override // com.google.android.gms.internal.play_billing.BinderC2383h
    /* JADX INFO: renamed from: r2 */
    public final boolean mo11649r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) C2394i.m11845a(parcel, Bundle.CREATOR);
        m11820s2(parcel);
        mo11702W1(bundle);
        return true;
    }
}
