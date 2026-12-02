package p329o9;

import android.os.IBinder;
import android.os.Parcel;
import p101eb.C4158a;
import p101eb.C4172o;
import p242k9.C7047f0;
import p242k9.C7051h0;
import p242k9.C7055j0;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: o9.x0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9193x0 extends C4158a implements InterfaceC9199z0 {
    public C9193x0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // p329o9.InterfaceC9199z0
    /* JADX INFO: renamed from: N1 */
    public final C7051h0 mo37538N1(C7047f0 c7047f0) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20565c(parcelM20543s2, c7047f0);
        Parcel parcelM20542r2 = m20542r2(8, parcelM20543s2);
        C7051h0 c7051h0 = (C7051h0) C4172o.m20564b(parcelM20542r2, C7051h0.CREATOR);
        parcelM20542r2.recycle();
        return c7051h0;
    }

    @Override // p329o9.InterfaceC9199z0
    /* JADX INFO: renamed from: Q1 */
    public final boolean mo37539Q1(C7055j0 c7055j0, InterfaceC13762a interfaceC13762a) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20565c(parcelM20543s2, c7055j0);
        C4172o.m20566d(parcelM20543s2, interfaceC13762a);
        Parcel parcelM20542r2 = m20542r2(5, parcelM20543s2);
        boolean zM20563a = C4172o.m20563a(parcelM20542r2);
        parcelM20542r2.recycle();
        return zM20563a;
    }

    @Override // p329o9.InterfaceC9199z0
    /* JADX INFO: renamed from: c */
    public final boolean mo37540c() {
        Parcel parcelM20542r2 = m20542r2(7, m20543s2());
        boolean zM20563a = C4172o.m20563a(parcelM20542r2);
        parcelM20542r2.recycle();
        return zM20563a;
    }

    @Override // p329o9.InterfaceC9199z0
    /* JADX INFO: renamed from: l2 */
    public final C7051h0 mo37541l2(C7047f0 c7047f0) {
        Parcel parcelM20543s2 = m20543s2();
        C4172o.m20565c(parcelM20543s2, c7047f0);
        Parcel parcelM20542r2 = m20542r2(6, parcelM20543s2);
        C7051h0 c7051h0 = (C7051h0) C4172o.m20564b(parcelM20542r2, C7051h0.CREATOR);
        parcelM20542r2.recycle();
        return c7051h0;
    }
}
