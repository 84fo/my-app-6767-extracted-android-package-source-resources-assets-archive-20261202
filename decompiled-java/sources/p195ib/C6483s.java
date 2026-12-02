package p195ib;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p361p9.C9976b;

/* JADX INFO: renamed from: ib.s */
/* JADX INFO: loaded from: classes.dex */
public final class C6483s implements Parcelable.Creator<C6482r> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C6482r createFromParcel(Parcel parcel) {
        int iM39879D = C9976b.m39879D(parcel);
        int iM39904w = 1;
        C6480p c6480p = null;
        IBinder iBinderM39903v = null;
        PendingIntent pendingIntent = null;
        IBinder iBinderM39903v2 = null;
        IBinder iBinderM39903v3 = null;
        while (parcel.dataPosition() < iM39879D) {
            int iM39902u = C9976b.m39902u(parcel);
            switch (C9976b.m39895n(iM39902u)) {
                case 1:
                    iM39904w = C9976b.m39904w(parcel, iM39902u);
                    break;
                case 2:
                    c6480p = (C6480p) C9976b.m39888g(parcel, iM39902u, C6480p.CREATOR);
                    break;
                case 3:
                    iBinderM39903v = C9976b.m39903v(parcel, iM39902u);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) C9976b.m39888g(parcel, iM39902u, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinderM39903v2 = C9976b.m39903v(parcel, iM39902u);
                    break;
                case 6:
                    iBinderM39903v3 = C9976b.m39903v(parcel, iM39902u);
                    break;
                default:
                    C9976b.m39878C(parcel, iM39902u);
                    break;
            }
        }
        C9976b.m39894m(parcel, iM39879D);
        return new C6482r(iM39904w, c6480p, iBinderM39903v, pendingIntent, iBinderM39903v2, iBinderM39903v3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ C6482r[] newArray(int i10) {
        return new C6482r[i10];
    }
}
