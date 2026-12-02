package p456ta;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.t */
/* JADX INFO: loaded from: classes.dex */
public final class C11265t implements Parcelable.Creator<C11264s> {
    /* JADX INFO: renamed from: c */
    public static void m44229c(C11264s c11264s, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39917f(parcel, 1, c11264s.getResponseBundle(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11264s createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Bundle bundleM39883b = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 1) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11264s(bundleM39883b);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11264s[] newArray(int i10) {
        return new C11264s[i10];
    }
}
