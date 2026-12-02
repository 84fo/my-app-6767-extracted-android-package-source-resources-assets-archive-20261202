package za;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p010a9.C0119g;

/* JADX INFO: renamed from: za.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13766a0 extends C13765a implements IInterface {
    public C13766a0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
    }

    /* JADX INFO: renamed from: t2 */
    public final void m52299t2(InterfaceC13778g0 interfaceC13778g0, C0119g c0119g) {
        Parcel parcelM52297r2 = m52297r2();
        C13792t.m52314d(parcelM52297r2, interfaceC13778g0);
        C13792t.m52313c(parcelM52297r2, c0119g);
        m52298s2(2, parcelM52297r2);
    }
}
