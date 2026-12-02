package p456ta;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C11259p0 implements Parcelable.Creator<C11257o0> {
    /* JADX INFO: renamed from: c */
    public static void m44213c(C11257o0 c11257o0, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, c11257o0.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), false);
        C9977c.m39933v(parcel, 2, c11257o0.getOrigin(), false);
        C9977c.m39917f(parcel, 3, c11257o0.getRequestData(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11257o0 createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        String strM39889h2 = null;
        Bundle bundleM39883b = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 2) {
                strM39889h2 = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 3) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11257o0(strM39889h, strM39889h2, bundleM39883b);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11257o0[] newArray(int i10) {
        return new C11257o0[i10];
    }
}
