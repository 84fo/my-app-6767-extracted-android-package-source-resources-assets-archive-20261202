package p456ta;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.j */
/* JADX INFO: loaded from: classes.dex */
public final class C11246j implements Parcelable.Creator<C11244i> {
    /* JADX INFO: renamed from: c */
    public static void m44179c(C11244i c11244i, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, c11244i.getPendingIntent(), i10, false);
        C9977c.m39931t(parcel, 2, c11244i.getCreateCredentialResponse(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11244i createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        PendingIntent pendingIntent = null;
        C11252m c11252m = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                pendingIntent = (PendingIntent) C9976b.m39888g(parcel, iM39902u, PendingIntent.CREATOR);
            } else if (iM39895n != 2) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c11252m = (C11252m) C9976b.m39888g(parcel, iM39902u, C11252m.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11244i(pendingIntent, c11252m);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11244i[] newArray(int i10) {
        return new C11244i[i10];
    }
}
