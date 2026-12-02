package p456ta;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.r */
/* JADX INFO: loaded from: classes.dex */
public final class C11262r implements Parcelable.Creator<C11260q> {
    /* JADX INFO: renamed from: c */
    public static void m44222c(C11260q c11260q, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, c11260q.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), false);
        C9977c.m39917f(parcel, 2, c11260q.getCredentialRetrievalData(), false);
        C9977c.m39917f(parcel, 3, c11260q.getCandidateQueryData(), false);
        C9977c.m39933v(parcel, 4, c11260q.getRequestMatcher(), false);
        C9977c.m39933v(parcel, 5, c11260q.getRequestType(), false);
        C9977c.m39933v(parcel, 6, c11260q.getProtocolType(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11260q createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = BuildConfig.FLAVOR;
        String strM39889h2 = strM39889h;
        String strM39889h3 = strM39889h2;
        Bundle bundleM39883b = null;
        Bundle bundleM39883b2 = null;
        String strM39889h4 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 2:
                    bundleM39883b = C9976b.m39883b(parcel, iM39902u);
                    break;
                case 3:
                    bundleM39883b2 = C9976b.m39883b(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h4 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 6:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11260q(strM39889h, bundleM39883b, bundleM39883b2, strM39889h4, strM39889h2, strM39889h3);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11260q[] newArray(int i10) {
        return new C11260q[i10];
    }
}
