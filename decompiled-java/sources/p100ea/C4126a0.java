package p100ea;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import backtraceio.library.services.BacktraceMetrics;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.internal.player.MostRecentGameInfoEntity;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import p361p9.C9976b;

/* JADX INFO: renamed from: ea.a0 */
/* JADX INFO: loaded from: classes.dex */
public class C4126a0 implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public PlayerEntity mo20503a(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        Uri uri = null;
        Uri uri2 = null;
        String strM39889h3 = null;
        String strM39889h4 = null;
        String strM39889h5 = null;
        MostRecentGameInfoEntity mostRecentGameInfoEntity = null;
        C4144m c4144m = null;
        String strM39889h6 = null;
        String strM39889h7 = null;
        Uri uri3 = null;
        String strM39889h8 = null;
        Uri uri4 = null;
        String strM39889h9 = null;
        C4132d0 c4132d0 = null;
        C4147p c4147p = null;
        String strM39889h10 = null;
        int iM39904w = 0;
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        boolean zM39896o3 = false;
        long jM39906y = -1;
        long jM39906y2 = 0;
        long jM39906y3 = 0;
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
                    uri = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 4:
                    uri2 = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 5:
                    jM39906y2 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 6:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 7:
                    jM39906y3 = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 8:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 9:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 10:
                case 11:
                case 12:
                case 13:
                case 17:
                case 26:
                case 27:
                case 28:
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                case 31:
                case Barcode.FORMAT_EAN_13 /* 32 */:
                case 34:
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
                case 14:
                    strM39889h5 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 15:
                    mostRecentGameInfoEntity = (MostRecentGameInfoEntity) C9976b.m39888g(parcel, iM39902u, MostRecentGameInfoEntity.CREATOR);
                    break;
                case 16:
                    c4144m = (C4144m) C9976b.m39888g(parcel, iM39902u, C4144m.CREATOR);
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 19:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 20:
                    strM39889h6 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 21:
                    strM39889h7 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 22:
                    uri3 = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 23:
                    strM39889h8 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 24:
                    uri4 = (Uri) C9976b.m39888g(parcel, iM39902u, Uri.CREATOR);
                    break;
                case 25:
                    strM39889h9 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 29:
                    jM39906y = C9976b.m39906y(parcel, iM39902u);
                    break;
                case 33:
                    c4132d0 = (C4132d0) C9976b.m39888g(parcel, iM39902u, C4132d0.CREATOR);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    c4147p = (C4147p) C9976b.m39888g(parcel, iM39902u, C4147p.CREATOR);
                    break;
                case 36:
                    zM39896o3 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 37:
                    strM39889h10 = C9976b.m39889h(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new PlayerEntity(strM39889h, strM39889h2, uri, uri2, jM39906y2, iM39904w, jM39906y3, strM39889h3, strM39889h4, strM39889h5, mostRecentGameInfoEntity, c4144m, zM39896o, zM39896o2, strM39889h6, strM39889h7, uri3, strM39889h8, uri4, strM39889h9, jM39906y, c4132d0, c4147p, zM39896o3, strM39889h10);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new PlayerEntity[i10];
    }
}
