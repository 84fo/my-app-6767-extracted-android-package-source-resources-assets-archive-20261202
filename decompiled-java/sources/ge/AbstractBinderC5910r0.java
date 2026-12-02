package ge;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: ge.r0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC5910r0 extends BinderC5878b0 implements InterfaceC5912s0 {
    public AbstractBinderC5910r0() {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
    }

    @Override // ge.BinderC5878b0
    /* JADX INFO: renamed from: r2 */
    public final boolean mo26077r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            return false;
        }
        Bundle bundle = (Bundle) C5886f0.m26103a(parcel, Bundle.CREATOR);
        C5886f0.m26104b(parcel);
        mo26138d(bundle);
        return true;
    }
}
