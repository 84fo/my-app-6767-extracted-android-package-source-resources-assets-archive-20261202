package p071d9;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.SignInAccount;
import p361p9.C9976b;

/* JADX INFO: renamed from: d9.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3610k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = BuildConfig.FLAVOR;
        GoogleSignInAccount googleSignInAccount = null;
        String strM39889h2 = BuildConfig.FLAVOR;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 4) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 7) {
                googleSignInAccount = (GoogleSignInAccount) C9976b.m39888g(parcel, iM39902u, GoogleSignInAccount.CREATOR);
            } else if (iM39895n != 8) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new SignInAccount(strM39889h, googleSignInAccount, strM39889h2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new SignInAccount[i10];
    }
}
