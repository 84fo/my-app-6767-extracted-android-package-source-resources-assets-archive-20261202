package p456ta;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.l */
/* JADX INFO: loaded from: classes.dex */
public final class C11250l implements Parcelable.Creator<C11248k> {
    /* JADX INFO: renamed from: c */
    public static void m44191c(C11248k c11248k, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39933v(parcel, 1, c11248k.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), false);
        C9977c.m39917f(parcel, 2, c11248k.getCredentialData(), false);
        C9977c.m39917f(parcel, 3, c11248k.getCandidateQueryData(), false);
        C9977c.m39933v(parcel, 4, c11248k.getOrigin(), false);
        C9977c.m39933v(parcel, 5, c11248k.getRequestJson(), false);
        C9977c.m39931t(parcel, 6, c11248k.getResultReceiver(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C11248k createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        Bundle bundleM39883b = null;
        Bundle bundleM39883b2 = null;
        String strM39889h2 = null;
        String strM39889h3 = null;
        ResultReceiver resultReceiver = null;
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
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    strM39889h3 = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 6:
                    resultReceiver = (ResultReceiver) C9976b.m39888g(parcel, iM39902u, ResultReceiver.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C11248k(strM39889h, bundleM39883b, bundleM39883b2, strM39889h2, strM39889h3, resultReceiver);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C11248k[] newArray(int i10) {
        return new C11248k[i10];
    }
}
