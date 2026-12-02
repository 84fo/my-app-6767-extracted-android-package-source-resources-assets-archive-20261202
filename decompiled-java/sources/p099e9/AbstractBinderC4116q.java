package p099e9;

import android.os.Parcel;
import za.BinderC13791s;

/* JADX INFO: renamed from: e9.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC4116q extends BinderC13791s implements InterfaceC4117r {
    public AbstractBinderC4116q() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // za.BinderC13791s
    /* JADX INFO: renamed from: r2 */
    public final boolean mo20492r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            mo20493F();
        } else {
            if (i10 != 2) {
                return false;
            }
            mo20494u();
        }
        return true;
    }
}
