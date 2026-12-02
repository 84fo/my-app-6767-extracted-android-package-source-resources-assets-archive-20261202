package p329o9;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p361p9.C9976b;

/* JADX INFO: renamed from: o9.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9178s0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Account account = null;
        int iM39904w = 0;
        int iM39904w2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                account = (Account) C9976b.m39888g(parcel, iM39902u, Account.CREATOR);
            } else if (iM39895n == 3) {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                googleSignInAccount = (GoogleSignInAccount) C9976b.m39888g(parcel, iM39902u, GoogleSignInAccount.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9175r0(iM39904w, account, iM39904w2, googleSignInAccount);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9175r0[i10];
    }
}
