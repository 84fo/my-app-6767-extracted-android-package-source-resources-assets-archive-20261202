package p012ab;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: ab.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC0154g extends BinderC0151d implements InterfaceC0155h {
    public AbstractBinderC0154g() {
        super("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverResultCallback");
    }

    @Override // p012ab.BinderC0151d
    /* JADX INFO: renamed from: r2 */
    public final boolean mo444r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C0152e.m445a(parcel, Status.CREATOR);
        C0152e.m446b(parcel);
        mo449f(status);
        return true;
    }
}
