package p456ta;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11243h0 implements Parcelable.Creator<C11241g0> {
    /* JADX INFO: renamed from: c */
    public static void m44174c(C11241g0 c11241g0, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, c11241g0.getPendingIntent(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11241g0 createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        PendingIntent pendingIntent = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 1) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                pendingIntent = (PendingIntent) C9976b.m39888g(parcel, iM39902u, PendingIntent.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11241g0(pendingIntent);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11241g0[] newArray(int i10) {
        return new C11241g0[i10];
    }
}
