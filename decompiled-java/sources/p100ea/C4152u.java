package p100ea;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.games.GameEntity;
import com.google.mlkit.common.MlKitException;
import p361p9.C9976b;

/* JADX INFO: renamed from: ea.u */
/* JADX INFO: loaded from: classes.dex */
public class C4152u implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public GameEntity mo20532a(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        int iM39904w = 0;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        boolean zM39896o3 = false;
        boolean zM39896o4 = false;
        boolean zM39896o5 = false;
        boolean zM39896o6 = false;
        boolean zM39896o7 = false;
        boolean zM39896o8 = false;
        boolean zM39896o9 = false;
        String strM39889h = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        String strM39889h4 = null;
        String strM39889h5 = null;
        String strM39889h6 = null;
        Uri uri = null;
        Uri uri2 = null;
        Uri uri3 = null;
        String strM39889h7 = null;
        String strM39889h8 = null;
        String strM39889h9 = null;
        String strM39889h10 = null;
        String strM39889h11 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n != 28) {
                switch (iM39895n) {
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
                        strM39889h5 = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 6:
                        strM39889h6 = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 7:
                        uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                        break;
                    case 8:
                        uri2 = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                        break;
                    case 9:
                        uri3 = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                        break;
                    case 10:
                        zM39896o = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 11:
                        zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 12:
                        strM39889h7 = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 13:
                        iM39904w = C9976b.m39904w(parcel, iM39902u);
                        break;
                    case 14:
                        iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                        break;
                    case 15:
                        iM39904w3 = C9976b.m39904w(parcel, iM39902u);
                        break;
                    case 16:
                        zM39896o3 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 17:
                        zM39896o4 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case MlKitException.UNSUPPORTED /* 18 */:
                        strM39889h8 = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 19:
                        strM39889h9 = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 20:
                        strM39889h10 = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 21:
                        zM39896o5 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 22:
                        zM39896o6 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 23:
                        zM39896o7 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    case 24:
                        strM39889h11 = C9976b.m39889h(parcel, iM39902u);
                        break;
                    case 25:
                        zM39896o8 = C9976b.m39896o(parcel, iM39902u);
                        break;
                    default:
                        C9976b.m39878C(parcel, iM39902u);
                        break;
                }
            } else {
                zM39896o9 = C9976b.m39896o(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new GameEntity(strM39889h, strM39889h2, strM39889h3, strM39889h4, strM39889h5, strM39889h6, uri, uri2, uri3, zM39896o, zM39896o2, strM39889h7, iM39904w, iM39904w2, iM39904w3, zM39896o3, zM39896o4, strM39889h8, strM39889h9, strM39889h10, zM39896o5, zM39896o6, zM39896o7, strM39889h11, zM39896o8, zM39896o9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new GameEntity[i10];
    }
}
