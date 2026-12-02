package za;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p010a9.C0114b;

/* JADX INFO: renamed from: za.y */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC13797y extends BinderC13791s implements InterfaceC13798z {
    public AbstractBinderC13797y() {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback");
    }

    @Override // za.BinderC13791s
    /* JADX INFO: renamed from: r2 */
    public final boolean mo20492r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C13792t.m52311a(parcel, Status.CREATOR);
        C0114b c0114b = (C0114b) C13792t.m52311a(parcel, C0114b.CREATOR);
        C13792t.m52312b(parcel);
        mo52307J1(status, c0114b);
        return true;
    }
}
