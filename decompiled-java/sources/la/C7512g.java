package la;

import android.content.pm.ShortcutInfo;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: renamed from: la.g */
/* JADX INFO: loaded from: classes.dex */
public final class C7512g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        ArrayList<String> arrayListM39891j = null;
        ArrayList arrayListM39893l = null;
        ArrayList<String> arrayListM39891j2 = null;
        ArrayList<String> arrayListM39891j3 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                arrayListM39891j = C9976b.m39891j(parcel, iM39902u);
            } else if (iM39895n == 2) {
                arrayListM39893l = C9976b.m39893l(parcel, iM39902u, ShortcutInfo.CREATOR);
            } else if (iM39895n == 3) {
                arrayListM39891j2 = C9976b.m39891j(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                arrayListM39891j3 = C9976b.m39891j(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C7511f(arrayListM39891j, arrayListM39893l, arrayListM39891j2, arrayListM39891j3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C7511f[i10];
    }
}
