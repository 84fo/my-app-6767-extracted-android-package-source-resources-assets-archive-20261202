package p010a9;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: renamed from: a9.r */
/* JADX INFO: loaded from: classes.dex */
public final class C0130r implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        boolean zM39896o2 = false;
        boolean zM39896o3 = false;
        String strM39889h = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        ArrayList<String> arrayListM39891j = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 2:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 3:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 4:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 5:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 6:
                    arrayListM39891j = C9976b.m39891j(parcel, iM39902u);
                    break;
                case 7:
                    zM39896o3 = C9976b.m39896o(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C0113a.b(zM39896o, strM39889h, strM39889h2, zM39896o2, strM39889h3, arrayListM39891j, zM39896o3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C0113a.b[i10];
    }
}
