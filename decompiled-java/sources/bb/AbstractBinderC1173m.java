package bb;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p126f9.C4988e;

/* JADX INFO: renamed from: bb.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1173m extends BinderC1164d implements InterfaceC1174n {
    public AbstractBinderC1173m() {
        super("com.google.android.gms.auth.blockstore.internal.IRetrieveBytesCallback");
    }

    @Override // bb.BinderC1164d
    /* JADX INFO: renamed from: r2 */
    public final boolean mo6455r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            Status status = (Status) C1165e.m6458a(parcel, Status.CREATOR);
            byte[] bArrCreateByteArray = parcel.createByteArray();
            m6456s2(parcel);
            mo6462u0(status, bArrCreateByteArray);
        } else {
            if (i10 != 2) {
                return false;
            }
            Status status2 = (Status) C1165e.m6458a(parcel, Status.CREATOR);
            C4988e c4988e = (C4988e) C1165e.m6458a(parcel, C4988e.CREATOR);
            m6456s2(parcel);
            mo6469z(status2, c4988e);
        }
        return true;
    }
}
