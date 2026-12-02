package p331ob;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.BinderC2106p0;
import com.google.android.gms.internal.measurement.C2124q0;
import java.util.ArrayList;

/* JADX INFO: renamed from: ob.k5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC9378k5 extends BinderC2106p0 implements InterfaceC9395l5 {
    public AbstractBinderC9378k5() {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.internal.measurement.BinderC2106p0
    /* JADX INFO: renamed from: r2 */
    public final boolean mo10092r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(C9569vd.CREATOR);
        C2124q0.m11087f(parcel);
        mo37971D0(arrayListCreateTypedArrayList);
        return true;
    }
}
