package p456ta;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import androidx.annotation.NonNull;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import java.util.ArrayList;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ta.x */
/* JADX INFO: loaded from: classes.dex */
public final class C11269x implements Parcelable.Creator<GetCredentialRequest> {
    /* JADX INFO: renamed from: c */
    public static void m44237c(GetCredentialRequest getCredentialRequest, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39937z(parcel, 1, getCredentialRequest.m9946A3(), false);
        C9977c.m39917f(parcel, 2, getCredentialRequest.getData(), false);
        C9977c.m39933v(parcel, 3, getCredentialRequest.getOrigin(), false);
        C9977c.m39931t(parcel, 4, getCredentialRequest.getResultReceiver(), i10, false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public GetCredentialRequest createFromParcel(@NonNull Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        ArrayList arrayListM39893l = null;
        Bundle bundleM39883b = null;
        String strM39889h = null;
        ResultReceiver resultReceiver = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 1) {
                arrayListM39893l = C9976b.m39893l(parcel, iM39902u, C11260q.CREATOR);
            } else if (iM39895n == 2) {
                bundleM39883b = C9976b.m39883b(parcel, iM39902u);
            } else if (iM39895n == 3) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                resultReceiver = (ResultReceiver) C9976b.m39888g(parcel, iM39902u, ResultReceiver.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new GetCredentialRequest(arrayListM39893l, bundleM39883b, strM39889h, resultReceiver);
    }

    @Override // android.os.Parcelable.Creator
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public GetCredentialRequest[] newArray(int i10) {
        return new GetCredentialRequest[i10];
    }
}
