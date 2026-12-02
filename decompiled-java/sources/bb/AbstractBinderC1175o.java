package bb;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: bb.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1175o extends BinderC1164d implements InterfaceC1176p {
    public AbstractBinderC1175o() {
        super("com.google.android.gms.auth.blockstore.internal.IStoreBytesCallback");
    }

    @Override // bb.BinderC1164d
    /* JADX INFO: renamed from: r2 */
    public final boolean mo6455r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C1165e.m6458a(parcel, Status.CREATOR);
        int i12 = parcel.readInt();
        m6456s2(parcel);
        mo6470x(status, i12);
        return true;
    }
}
