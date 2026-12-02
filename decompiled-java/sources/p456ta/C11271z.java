package p456ta;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.z */
/* JADX INFO: loaded from: classes.dex */
public final class C11271z implements Parcelable.Creator<C11270y> {
    /* JADX INFO: renamed from: c */
    public static void m44241c(C11270y c11270y, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39931t(parcel, 1, c11270y.getCredential(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11270y createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C11256o c11256o = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 1) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                c11256o = (C11256o) C9976b.m39888g(parcel, iM39902u, C11256o.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11270y(c11256o);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11270y[] newArray(int i10) {
        return new C11270y[i10];
    }
}
