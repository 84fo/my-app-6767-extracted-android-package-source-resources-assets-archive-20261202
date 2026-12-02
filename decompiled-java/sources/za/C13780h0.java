package za;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p010a9.C0113a;
import p010a9.C0116d;
import p010a9.C0117e;
import p291m9.InterfaceC7924g;

/* JADX INFO: renamed from: za.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13780h0 extends C13765a implements IInterface {
    public C13780h0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService");
    }

    /* JADX INFO: renamed from: t2 */
    public final void m52303t2(InterfaceC13798z interfaceC13798z, C0113a c0113a) {
        Parcel parcelM52297r2 = m52297r2();
        C13792t.m52314d(parcelM52297r2, interfaceC13798z);
        C13792t.m52313c(parcelM52297r2, c0113a);
        m52298s2(1, parcelM52297r2);
    }

    /* JADX INFO: renamed from: u2 */
    public final void m52304u2(InterfaceC13770c0 interfaceC13770c0, C0116d c0116d, String str) {
        Parcel parcelM52297r2 = m52297r2();
        C13792t.m52314d(parcelM52297r2, interfaceC13770c0);
        C13792t.m52313c(parcelM52297r2, c0116d);
        parcelM52297r2.writeString(str);
        m52298s2(4, parcelM52297r2);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m52305v2(InterfaceC13774e0 interfaceC13774e0, C0117e c0117e) {
        Parcel parcelM52297r2 = m52297r2();
        C13792t.m52314d(parcelM52297r2, interfaceC13774e0);
        C13792t.m52313c(parcelM52297r2, c0117e);
        m52298s2(3, parcelM52297r2);
    }

    /* JADX INFO: renamed from: w2 */
    public final void m52306w2(InterfaceC7924g interfaceC7924g, String str) {
        Parcel parcelM52297r2 = m52297r2();
        C13792t.m52314d(parcelM52297r2, interfaceC7924g);
        parcelM52297r2.writeString(str);
        m52298s2(2, parcelM52297r2);
    }
}
