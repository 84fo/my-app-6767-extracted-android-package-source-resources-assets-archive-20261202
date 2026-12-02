package bb;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p126f9.C4986c;
import p126f9.C4987d;
import p126f9.C4989f;

/* JADX INFO: renamed from: bb.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1168h extends C1161a implements IInterface {
    public C1168h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
    }

    /* JADX INFO: renamed from: t2 */
    public final void m6463t2(InterfaceC1170j interfaceC1170j, C4986c c4986c) {
        Parcel parcelM6449r2 = m6449r2();
        C1165e.m6460c(parcelM6449r2, interfaceC1170j);
        C1165e.m6459b(parcelM6449r2, c4986c);
        m6450s2(13, parcelM6449r2);
    }

    /* JADX INFO: renamed from: u2 */
    public final void m6464u2(InterfaceC1172l interfaceC1172l) {
        Parcel parcelM6449r2 = m6449r2();
        C1165e.m6460c(parcelM6449r2, interfaceC1172l);
        m6450s2(11, parcelM6449r2);
    }

    /* JADX INFO: renamed from: v2 */
    public final void m6465v2(InterfaceC1174n interfaceC1174n, C4987d c4987d) {
        Parcel parcelM6449r2 = m6449r2();
        C1165e.m6460c(parcelM6449r2, interfaceC1174n);
        C1165e.m6459b(parcelM6449r2, c4987d);
        m6450s2(12, parcelM6449r2);
    }

    /* JADX INFO: renamed from: w2 */
    public final void m6466w2(InterfaceC1176p interfaceC1176p, C4989f c4989f) {
        Parcel parcelM6449r2 = m6449r2();
        C1165e.m6460c(parcelM6449r2, interfaceC1176p);
        C1165e.m6459b(parcelM6449r2, c4989f);
        m6450s2(10, parcelM6449r2);
    }
}
