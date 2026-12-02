package nf;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.appindexing.internal.Thing;
import p361p9.C9976b;
import p527wa.C12532f0;

/* JADX INFO: renamed from: nf.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C8676h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        Thing[] thingArr = null;
        String[] strArrM39890i = null;
        String[] strArrM39890i2 = null;
        C12532f0 c12532f0 = null;
        String strM39889h = null;
        String strM39889h2 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    thingArr = (Thing[]) C9976b.m39892k(parcel, iM39902u, Thing.CREATOR);
                    break;
                case 3:
                    strArrM39890i = C9976b.m39890i(parcel, iM39902u);
                    break;
                case 4:
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
                case 5:
                    strArrM39890i2 = C9976b.m39890i(parcel, iM39902u);
                    break;
                case 6:
                    c12532f0 = (C12532f0) C9976b.m39888g(parcel, iM39902u, C12532f0.CREATOR);
                    break;
                case 7:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 8:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C8675g(iM39904w, thingArr, strArrM39890i, strArrM39890i2, c12532f0, strM39889h, strM39889h2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C8675g[i10];
    }
}
