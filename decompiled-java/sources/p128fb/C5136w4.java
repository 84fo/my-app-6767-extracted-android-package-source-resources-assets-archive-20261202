package p128fb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p072da.C3667r;

/* JADX INFO: renamed from: fb.w4 */
/* JADX INFO: loaded from: classes.dex */
public final class C5136w4 extends C4999a implements IInterface {
    public C5136w4(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t2 */
    public final void m24035t2(InterfaceC5130v4 interfaceC5130v4, C3667r c3667r) {
        Parcel parcelM23864r2 = m23864r2();
        ClassLoader classLoader = C5007b1.f20231a;
        parcelM23864r2.writeStrongBinder(interfaceC5130v4);
        C5007b1.m23873c(parcelM23864r2, c3667r);
        m23865s2(1, parcelM23864r2);
    }
}
