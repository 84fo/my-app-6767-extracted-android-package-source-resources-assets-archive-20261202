package p100ea;

import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;
import p361p9.C9977c;

/* JADX INFO: renamed from: ea.q */
/* JADX INFO: loaded from: classes.dex */
public final class C4148q implements Parcelable.Creator {
    /* JADX INFO: renamed from: a */
    public static void m20531a(C4147p c4147p, Parcel parcel, int i10) {
        int iM39912a = C9977c.m39912a(parcel);
        C9977c.m39925n(parcel, 1, c4147p.mo20506C1());
        C9977c.m39913b(parcel, iM39912a);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 0;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            if (C9976b.m39895n(iM39902u) != 1) {
                C9976b.m39878C(parcel, iM39902u);
            } else {
                iM39904w = C9976b.m39904w(parcel, iM39902u);
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C4147p(iM39904w);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C4147p[i10];
    }
}
