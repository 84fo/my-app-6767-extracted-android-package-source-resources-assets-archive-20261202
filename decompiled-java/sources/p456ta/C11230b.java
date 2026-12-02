package p456ta;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.b */
/* JADX INFO: loaded from: classes.dex */
public final class C11230b implements Parcelable.Creator<C11228a> {
    /* JADX INFO: renamed from: c */
    public static void m44150c(C11228a c11228a, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39914c(parcel, 1, c11228a.getIsDeleted());
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11228a createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        boolean zM39896o = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 1) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                zM39896o = C9976b.m39896o(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11228a(zM39896o);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11228a[] newArray(int i10) {
        return new C11228a[i10];
    }
}
