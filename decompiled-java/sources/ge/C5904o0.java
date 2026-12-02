package ge;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: renamed from: ge.o0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5904o0 extends C5874a implements InterfaceC5908q0 {
    public C5904o0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ge.InterfaceC5908q0
    /* JADX INFO: renamed from: e1 */
    public final void mo26130e1(Bundle bundle, InterfaceC5912s0 interfaceC5912s0) {
        Parcel parcelM26071r2 = m26071r2();
        C5886f0.m26105c(parcelM26071r2, bundle);
        parcelM26071r2.writeStrongBinder(interfaceC5912s0);
        m26072s2(2, parcelM26071r2);
    }
}
