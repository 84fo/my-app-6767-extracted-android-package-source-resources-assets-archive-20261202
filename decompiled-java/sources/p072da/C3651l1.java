package p072da;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: da.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3651l1 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        C3658o c3658o = null;
        C3690y1 c3690y1 = null;
        C3616b0 c3616b0 = null;
        C3630e2 c3630e2 = null;
        C3638h0 c3638h0 = null;
        C3644j0 c3644j0 = null;
        C3614a2 c3614a2 = null;
        C3653m0 c3653m0 = null;
        C3661p c3661p = null;
        C3665q0 c3665q0 = null;
        C3613a1 c3613a1 = null;
        C3659o0 c3659o0 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 2:
                    c3658o = (C3658o) C9976b.m39888g(parcel, iM39902u, C3658o.CREATOR);
                    break;
                case 3:
                    c3690y1 = (C3690y1) C9976b.m39888g(parcel, iM39902u, C3690y1.CREATOR);
                    break;
                case 4:
                    c3616b0 = (C3616b0) C9976b.m39888g(parcel, iM39902u, C3616b0.CREATOR);
                    break;
                case 5:
                    c3630e2 = (C3630e2) C9976b.m39888g(parcel, iM39902u, C3630e2.CREATOR);
                    break;
                case 6:
                    c3638h0 = (C3638h0) C9976b.m39888g(parcel, iM39902u, C3638h0.CREATOR);
                    break;
                case 7:
                    c3644j0 = (C3644j0) C9976b.m39888g(parcel, iM39902u, C3644j0.CREATOR);
                    break;
                case 8:
                    c3614a2 = (C3614a2) C9976b.m39888g(parcel, iM39902u, C3614a2.CREATOR);
                    break;
                case 9:
                    c3653m0 = (C3653m0) C9976b.m39888g(parcel, iM39902u, C3653m0.CREATOR);
                    break;
                case 10:
                    c3661p = (C3661p) C9976b.m39888g(parcel, iM39902u, C3661p.CREATOR);
                    break;
                case 11:
                    c3665q0 = (C3665q0) C9976b.m39888g(parcel, iM39902u, C3665q0.CREATOR);
                    break;
                case 12:
                    c3613a1 = (C3613a1) C9976b.m39888g(parcel, iM39902u, C3613a1.CREATOR);
                    break;
                case 13:
                    c3659o0 = (C3659o0) C9976b.m39888g(parcel, iM39902u, C3659o0.CREATOR);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C3623d(c3658o, c3690y1, c3616b0, c3630e2, c3638h0, c3644j0, c3614a2, c3653m0, c3661p, c3665q0, c3613a1, c3659o0);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C3623d[i10];
    }
}
