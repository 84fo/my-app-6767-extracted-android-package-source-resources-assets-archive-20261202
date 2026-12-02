package bb;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: bb.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC1171k extends BinderC1164d implements InterfaceC1172l {
    public AbstractBinderC1171k() {
        super("com.google.android.gms.auth.blockstore.internal.IIsEndToEndEncryptionAvailableCallback");
    }

    @Override // bb.BinderC1164d
    /* JADX INFO: renamed from: r2 */
    public final boolean mo6455r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C1165e.m6458a(parcel, Status.CREATOR);
        boolean zM6461d = C1165e.m6461d(parcel);
        m6456s2(parcel);
        mo6468h(status, zM6461d);
        return true;
    }
}
