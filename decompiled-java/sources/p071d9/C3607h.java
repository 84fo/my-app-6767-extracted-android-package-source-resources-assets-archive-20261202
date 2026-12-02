package p071d9;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import p099e9.C4100a;
import p361p9.C9976b;

/* JADX INFO: renamed from: d9.h */
/* JADX INFO: loaded from: classes.dex */
public final class C3607h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        ArrayList arrayListM39893l = null;
        Account account = null;
        String strM39889h = null;
        String strM39889h2 = null;
        ArrayList arrayListM39893l2 = null;
        String strM39889h3 = null;
        int iM39904w = 0;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        boolean zM39896o3 = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    arrayListM39893l = C9976b.m39893l(parcel, iM39902u, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) C9976b.m39888g(parcel, iM39902u, Account.CREATOR);
                    break;
                case 4:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 5:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 6:
                    zM39896o3 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 7:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    arrayListM39893l2 = C9976b.m39893l(parcel, iM39902u, C4100a.CREATOR);
                    break;
                case 10:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new GoogleSignInOptions(iM39904w, arrayListM39893l, account, zM39896o, zM39896o2, zM39896o3, strM39889h, strM39889h2, arrayListM39893l2, strM39889h3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInOptions[i10];
    }
}
