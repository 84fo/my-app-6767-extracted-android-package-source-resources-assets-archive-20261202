package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2233w1 extends BinderC2106p0 implements InterfaceC2251x1 {
    public AbstractBinderC2233w1() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC2106p0
    /* JADX INFO: renamed from: r2 */
    public final boolean mo10092r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
        C2124q0.m11087f(parcel);
        mo11129l(bundle);
        parcel2.writeNoException();
        return true;
    }
}
