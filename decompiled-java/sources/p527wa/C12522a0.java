package p527wa;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: wa.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12522a0 extends C12521a implements IInterface {
    public C12522a0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearch");
    }

    /* JADX INFO: renamed from: u2 */
    public final void m48088u2(InterfaceC12526c0 interfaceC12526c0, C12532f0[] c12532f0Arr) {
        Parcel parcelM48085r2 = m48085r2();
        C12565x.m48119d(parcelM48085r2, interfaceC12526c0);
        parcelM48085r2.writeTypedArray(c12532f0Arr, 0);
        m48087t2(7, parcelM48085r2);
    }
}
