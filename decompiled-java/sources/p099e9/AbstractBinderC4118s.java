package p099e9;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.mlkit.common.MlKitException;
import za.BinderC13791s;
import za.C13792t;

/* JADX INFO: renamed from: e9.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC4118s extends BinderC13791s implements InterfaceC4119t {
    public AbstractBinderC4118s() {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks");
    }

    @Override // za.BinderC13791s
    /* JADX INFO: renamed from: r2 */
    public final boolean mo20492r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        switch (i10) {
            case MlKitException.NOT_ENOUGH_SPACE /* 101 */:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) C13792t.m52311a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) C13792t.m52311a(parcel, Status.CREATOR);
                C13792t.m52312b(parcel);
                mo20479T(googleSignInAccount, status);
                break;
            case MlKitException.MODEL_HASH_MISMATCH /* 102 */:
                Status status2 = (Status) C13792t.m52311a(parcel, Status.CREATOR);
                C13792t.m52312b(parcel);
                mo20478C1(status2);
                break;
            case 103:
                Status status3 = (Status) C13792t.m52311a(parcel, Status.CREATOR);
                C13792t.m52312b(parcel);
                mo20480v1(status3);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
