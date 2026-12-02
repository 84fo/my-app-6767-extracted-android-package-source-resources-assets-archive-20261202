package p195ib;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: ib.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6469e extends C6462a implements InterfaceC6470f {
    public C6469e(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // p195ib.InterfaceC6470f
    /* JADX INFO: renamed from: D1 */
    public final void mo27611D1(C6463a0 c6463a0) {
        Parcel parcelM27609r2 = m27609r2();
        C6486v.m27627c(parcelM27609r2, c6463a0);
        m27610s2(75, parcelM27609r2);
    }

    @Override // p195ib.InterfaceC6470f
    /* JADX INFO: renamed from: k2 */
    public final void mo27612k2(C6482r c6482r) {
        Parcel parcelM27609r2 = m27609r2();
        C6486v.m27627c(parcelM27609r2, c6482r);
        m27610s2(59, parcelM27609r2);
    }

    @Override // p195ib.InterfaceC6470f
    /* JADX INFO: renamed from: q2 */
    public final void mo27613q2(boolean z10) {
        Parcel parcelM27609r2 = m27609r2();
        C6486v.m27625a(parcelM27609r2, z10);
        m27610s2(12, parcelM27609r2);
    }
}
