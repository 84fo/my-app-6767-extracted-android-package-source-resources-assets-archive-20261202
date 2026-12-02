package p331ob;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.C2088o0;
import com.google.android.gms.internal.measurement.C2124q0;

/* JADX INFO: renamed from: ob.m5 */
/* JADX INFO: loaded from: classes.dex */
public final class C9412m5 extends C2088o0 implements InterfaceC9446o5 {
    public C9412m5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // p331ob.InterfaceC9446o5
    /* JADX INFO: renamed from: H1 */
    public final void mo38060H1(C9286ee c9286ee) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c9286ee);
        m11023u2(2, parcelM11021s2);
    }
}
