package p456ta;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11247j0 implements Parcelable.Creator<C11245i0> {
    /* JADX INFO: renamed from: c */
    public static void m44182c(C11245i0 c11245i0, Parcel parcel, int i10) {
        C9977c.m39913b(parcel, C9977c.m39912a(parcel));
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11245i0 createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            C9976b.m39895n(iM39902u);
            C9976b.m39878C(parcel, iM39902u);
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11245i0();
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11245i0[] newArray(int i10) {
        return new C11245i0[i10];
    }
}
