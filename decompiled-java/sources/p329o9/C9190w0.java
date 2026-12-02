package p329o9;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: o9.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9190w0 implements InterfaceC9162n {

    /* JADX INFO: renamed from: a */
    public final IBinder f34970a;

    public C9190w0(IBinder iBinder) {
        this.f34970a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f34970a;
    }

    @Override // p329o9.InterfaceC9162n
    /* JADX INFO: renamed from: h1 */
    public final void mo37471h1(InterfaceC9159m interfaceC9159m, C9144h c9144h) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(interfaceC9159m != null ? interfaceC9159m.asBinder() : null);
            if (c9144h != null) {
                parcelObtain.writeInt(1);
                C9167o1.m37474a(c9144h, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f34970a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
