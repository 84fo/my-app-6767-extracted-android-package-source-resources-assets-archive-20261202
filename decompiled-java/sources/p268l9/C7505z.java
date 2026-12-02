package p268l9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p242k9.C7038b;
import p361p9.C9976b;

/* JADX INFO: renamed from: l9.z */
/* JADX INFO: loaded from: classes.dex */
public final class C7505z implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        C7038b c7038b = null;
        int iM39904w = 0;
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            } else if (iM39895n == 2) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 3) {
                pendingIntent = (PendingIntent) C9976b.m39888g(parcel, iM39902u, PendingIntent.CREATOR);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c7038b = (C7038b) C9976b.m39888g(parcel, iM39902u, C7038b.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new Status(iM39904w, strM39889h, pendingIntent, c7038b);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new Status[i10];
    }
}
