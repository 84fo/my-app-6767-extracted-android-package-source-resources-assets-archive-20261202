package de;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: renamed from: de.g1 */
/* JADX INFO: loaded from: classes2.dex */
public class C3728g1 implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f15844a;

    /* JADX INFO: renamed from: b */
    public final String f15845b = "com.google.android.play.core.splitinstall.protocol.ISplitInstallService";

    public C3728g1(IBinder iBinder, String str) {
        this.f15844a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f15844a;
    }

    /* JADX INFO: renamed from: r2 */
    public final Parcel m19324r2() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f15845b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m19325s2(int i10, Parcel parcel) {
        try {
            this.f15844a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
