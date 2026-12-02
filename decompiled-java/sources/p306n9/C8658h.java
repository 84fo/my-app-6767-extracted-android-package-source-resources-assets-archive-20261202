package p306n9;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import p361p9.C9976b;

/* JADX INFO: renamed from: n9.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8658h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String[] strArrM39890i = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleM39883b = null;
        int iM39904w = 0;
        int iM39904w2 = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strArrM39890i = C9976b.m39890i(parcel, iM39902u);
            } else if (iM39895n == 2) {
                cursorWindowArr = (CursorWindow[]) C9976b.m39892k(parcel, iM39902u, CursorWindow.CREATOR);
            } else if (iM39895n == 3) {
                iM39904w2 = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 4) {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            } else if (iM39895n != 1000) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        DataHolder dataHolder = new DataHolder(iM39904w, strArrM39890i, cursorWindowArr, iM39904w2, bundleM39883b);
        dataHolder.m9779J3();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new DataHolder[i10];
    }
}
