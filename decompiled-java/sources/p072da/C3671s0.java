package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3671s0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C3676u c3676u = null;
        C3682w c3682w = null;
        byte[] bArrM39884c = null;
        ArrayList arrayListM39893l = null;
        Double dM39899r = null;
        ArrayList arrayListM39893l2 = null;
        C3646k c3646k = null;
        Integer numM39905x = null;
        C3612a0 c3612a0 = null;
        String strM39889h = null;
        C3623d c3623d = null;
        String strM39889h2 = null;
        ResultReceiver resultReceiver = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 2:
                    c3676u = (C3676u) C9976b.m39888g(parcel, iM39902u, C3676u.CREATOR);
                    break;
                case 3:
                    c3682w = (C3682w) C9976b.m39888g(parcel, iM39902u, C3682w.CREATOR);
                    break;
                case 4:
                    bArrM39884c = C9976b.m39884c(parcel, iM39902u);
                    break;
                case 5:
                    arrayListM39893l = C9976b.m39893l(parcel, iM39902u, C3673t.CREATOR);
                    break;
                case 6:
                    dM39899r = C9976b.m39899r(parcel, iM39902u);
                    break;
                case 7:
                    arrayListM39893l2 = C9976b.m39893l(parcel, iM39902u, C3670s.CREATOR);
                    break;
                case 8:
                    c3646k = (C3646k) C9976b.m39888g(parcel, iM39902u, C3646k.CREATOR);
                    break;
                case 9:
                    numM39905x = C9976b.m39905x(parcel, iM39902u);
                    break;
                case 10:
                    c3612a0 = (C3612a0) C9976b.m39888g(parcel, iM39902u, C3612a0.CREATOR);
                    break;
                case 11:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 12:
                    c3623d = (C3623d) C9976b.m39888g(parcel, iM39902u, C3623d.CREATOR);
                    break;
                case 13:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 14:
                    resultReceiver = (ResultReceiver) C9976b.m39888g(parcel, iM39902u, ResultReceiver.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3667r(c3676u, c3682w, bArrM39884c, arrayListM39893l, dM39899r, arrayListM39893l2, c3646k, numM39905x, c3612a0, strM39889h, c3623d, strM39889h2, resultReceiver);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3667r[i10];
    }
}
