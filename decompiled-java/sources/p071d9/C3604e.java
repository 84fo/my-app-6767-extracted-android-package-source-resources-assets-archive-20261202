package p071d9;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: renamed from: d9.e */
/* JADX INFO: loaded from: classes.dex */
public final class C3604e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        String strM39889h4 = null;
        Uri uri = null;
        String strM39889h5 = null;
        String strM39889h6 = null;
        ArrayList arrayListM39893l = null;
        String strM39889h7 = null;
        String strM39889h8 = null;
        long jM39906y = 0;
        int iM39904w = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 6:
                    uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 7:
                    strM39889h5 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 9:
                    strM39889h6 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 10:
                    arrayListM39893l = C9976b.m39893l(parcel, iM39902u, Scope.CREATOR);
                    break;
                case 11:
                    strM39889h7 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 12:
                    strM39889h8 = C9976b.m39889h(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new GoogleSignInAccount(iM39904w, strM39889h, strM39889h2, strM39889h3, strM39889h4, uri, strM39889h5, jM39906y, strM39889h6, arrayListM39893l, strM39889h7, strM39889h8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GoogleSignInAccount[i10];
    }
}
