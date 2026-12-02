package ge;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: renamed from: ge.m0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractBinderC5900m0 extends BinderC5878b0 implements InterfaceC5902n0 {
    public AbstractBinderC5900m0() {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
    }

    @Override // ge.BinderC5878b0
    /* JADX INFO: renamed from: r2 */
    public final boolean mo26077r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 2) {
            Bundle bundle = (Bundle) C5886f0.m26103a(parcel, Bundle.CREATOR);
            C5886f0.m26104b(parcel);
            mo26125E1(bundle);
            return true;
        }
        if (i10 == 3) {
            Bundle bundle2 = (Bundle) C5886f0.m26103a(parcel, Bundle.CREATOR);
            C5886f0.m26104b(parcel);
            mo26127b(bundle2);
            return true;
        }
        if (i10 == 4) {
            Bundle bundle3 = (Bundle) C5886f0.m26103a(parcel, Bundle.CREATOR);
            C5886f0.m26104b(parcel);
            mo26126O1(bundle3);
            return true;
        }
        if (i10 != 5) {
            return false;
        }
        Bundle bundle4 = (Bundle) C5886f0.m26103a(parcel, Bundle.CREATOR);
        C5886f0.m26104b(parcel);
        mo26128d(bundle4);
        return true;
    }
}
