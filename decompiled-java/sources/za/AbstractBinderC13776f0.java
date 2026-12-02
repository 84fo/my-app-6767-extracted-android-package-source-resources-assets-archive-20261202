package za;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p010a9.C0120h;

/* JADX INFO: renamed from: za.f0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC13776f0 extends BinderC13791s implements InterfaceC13778g0 {
    public AbstractBinderC13776f0() {
        super("com.google.android.gms.auth.api.identity.internal.ISavePasswordCallback");
    }

    @Override // za.BinderC13791s
    /* JADX INFO: renamed from: r2 */
    public final boolean mo20492r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C13792t.m52311a(parcel, Status.CREATOR);
        C0120h c0120h = (C0120h) C13792t.m52311a(parcel, C0120h.CREATOR);
        C13792t.m52312b(parcel);
        mo52301k0(status, c0120h);
        return true;
    }
}
