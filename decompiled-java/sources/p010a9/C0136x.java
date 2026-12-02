package p010a9;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import p072da.C3664q;
import p361p9.C9976b;

/* JADX INFO: renamed from: a9.x */
/* JADX INFO: loaded from: classes.dex */
public final class C0136x implements Parcelable.Creator {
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
        String strM39889h7 = null;
        C3664q c3664q = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 2:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 6:
                    strM39889h5 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 7:
                    strM39889h6 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    strM39889h7 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    c3664q = (C3664q) C9976b.m39888g(parcel, iM39902u, C3664q.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C0122j(strM39889h, strM39889h2, strM39889h3, strM39889h4, uri, strM39889h5, strM39889h6, strM39889h7, c3664q);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0122j[i10];
    }
}
