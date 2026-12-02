package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.u0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3677u0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        String strM39889h = null;
        byte[] bArrM39884c = null;
        ArrayList arrayListM39893l = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            int iM39895n = C9976b.m39895n(iM39902u);
            if (iM39895n == 2) {
                strM39889h = C9976b.m39889h(parcel, iM39902u);
            } else if (iM39895n == 3) {
                bArrM39884c = C9976b.m39884c(parcel, iM39902u);
            } else if (iM39895n != 4) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                arrayListM39893l = C9976b.m39893l(parcel, iM39902u, Transport.CREATOR);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3670s(strM39889h, bArrM39884c, arrayListM39893l);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3670s[i10];
    }
}
