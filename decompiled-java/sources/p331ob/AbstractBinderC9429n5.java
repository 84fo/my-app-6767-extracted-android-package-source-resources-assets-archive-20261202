package p331ob;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.BinderC2106p0;
import com.google.android.gms.internal.measurement.C2124q0;

/* JADX INFO: renamed from: ob.n5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC9429n5 extends BinderC2106p0 implements InterfaceC9446o5 {
    public AbstractBinderC9429n5() {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC2106p0
    /* JADX INFO: renamed from: r2 */
    public final boolean mo10092r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            return false;
        }
        C9286ee c9286ee = (C9286ee) C2124q0.m11083b(parcel, C9286ee.CREATOR);
        C2124q0.m11087f(parcel);
        mo38060H1(c9286ee);
        return true;
    }
}
