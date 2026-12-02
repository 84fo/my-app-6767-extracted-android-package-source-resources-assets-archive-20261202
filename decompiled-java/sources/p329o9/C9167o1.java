package p329o9;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import p242k9.C7042d;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: o9.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9167o1 implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static void m37474a(C9144h c9144h, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, c9144h.f34863f);
        C9977c.m39925n(parcel, 2, c9144h.f34864g);
        C9977c.m39925n(parcel, 3, c9144h.f34865h);
        C9977c.m39933v(parcel, 4, c9144h.f34866i, false);
        C9977c.m39924m(parcel, 5, c9144h.f34867j, false);
        C9977c.m39936y(parcel, 6, c9144h.f34868k, i10, false);
        C9977c.m39917f(parcel, 7, c9144h.f34869l, false);
        C9977c.m39931t(parcel, 8, c9144h.f34870m, i10, false);
        C9977c.m39936y(parcel, 10, c9144h.f34871n, i10, false);
        C9977c.m39936y(parcel, 11, c9144h.f34872o, i10, false);
        C9977c.m39914c(parcel, 12, c9144h.f34873p);
        C9977c.m39925n(parcel, 13, c9144h.f34874q);
        C9977c.m39914c(parcel, 14, c9144h.f34875r);
        C9977c.m39933v(parcel, 15, c9144h.m37444A3(), false);
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        Scope[] scopeArr = C9144h.f34861t;
        Bundle bundle = new Bundle();
        C7042d[] c7042dArr = C9144h.f34862u;
        C7042d[] c7042dArr2 = c7042dArr;
        String strM39889h = null;
        IBinder iBinderM39903v = null;
        Account account = null;
        String strM39889h2 = null;
        int iM39904w = 0;
        int iM39904w2 = 0;
        int iM39904w3 = 0;
        boolean zM39896o = false;
        int iM39904w4 = 0;
        boolean zM39896o2 = false;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    iM39904w2 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 3:
                    iM39904w3 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 4:
                    strM39889h = C9976b.m39889h(parcel, iM39902u);
                    break;
                case 5:
                    iBinderM39903v = C9976b.m39903v(parcel, iM39902u);
                    break;
                case 6:
                    scopeArr = (Scope[]) C9976b.m39892k(parcel, iM39902u, Scope.CREATOR);
                    break;
                case 7:
                    bundle = C9976b.m39883b(parcel, iM39902u);
                    break;
                case 8:
                    account = (Account) C9976b.m39888g(parcel, iM39902u, Account.CREATOR);
                    break;
                case 9:
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
                case 10:
                    c7042dArr = (C7042d[]) C9976b.m39892k(parcel, iM39902u, C7042d.CREATOR);
                    break;
                case 11:
                    c7042dArr2 = (C7042d[]) C9976b.m39892k(parcel, iM39902u, C7042d.CREATOR);
                    break;
                case 12:
                    zM39896o = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 13:
                    iM39904w4 = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 14:
                    zM39896o2 = C9976b.m39896o(parcel, iM39902u);
                    break;
                case 15:
                    strM39889h2 = C9976b.m39889h(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C9144h(iM39904w, iM39904w2, iM39904w3, strM39889h, iBinderM39903v, scopeArr, bundle, account, c7042dArr, c7042dArr2, zM39896o, iM39904w4, zM39896o2, strM39889h2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C9144h[i10];
    }
}
