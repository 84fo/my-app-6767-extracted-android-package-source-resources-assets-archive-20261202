package p242k9;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: k9.g0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7049g0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        boolean zM39896o3 = false;
        boolean zM39896o4 = false;
        boolean zM39896o5 = false;
        String strM39889h = null;
        IBinder iBinderM39903v = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 2:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 3:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 4:
                    iBinderM39903v = C9976b.m39903v(parcel, iM39902u);
                    break;
                case 5:
                    zM39896o3 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 6:
                    zM39896o4 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 7:
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
                case 8:
                    zM39896o5 = C9976b.m39896o(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C7047f0(strM39889h, zM39896o, zM39896o2, iBinderM39903v, zM39896o3, zM39896o4, zM39896o5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7047f0[i10];
    }
}
