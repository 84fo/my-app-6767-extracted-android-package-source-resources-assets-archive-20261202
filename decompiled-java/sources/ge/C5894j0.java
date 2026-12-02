package ge;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: ge.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5894j0 extends C5874a implements InterfaceC5898l0 {
    public C5894j0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ge.InterfaceC5898l0
    /* JADX INFO: renamed from: c0 */
    public final void mo26116c0(Bundle bundle, InterfaceC5902n0 interfaceC5902n0) {
        Parcel parcelM26071r2 = m26071r2();
        C5886f0.m26105c(parcelM26071r2, bundle);
        parcelM26071r2.writeStrongBinder(interfaceC5902n0);
        m26072s2(2, parcelM26071r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ge.InterfaceC5898l0
    /* JADX INFO: renamed from: p0 */
    public final void mo26117p0(Bundle bundle, InterfaceC5902n0 interfaceC5902n0) {
        Parcel parcelM26071r2 = m26071r2();
        C5886f0.m26105c(parcelM26071r2, bundle);
        parcelM26071r2.writeStrongBinder(interfaceC5902n0);
        m26072s2(3, parcelM26071r2);
    }
}
