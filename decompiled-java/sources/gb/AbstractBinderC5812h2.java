package gb;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: gb.h2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC5812h2 extends BinderC5845r implements InterfaceC5816i2 {
    public AbstractBinderC5812h2() {
        super("com.google.android.gms.games.internal.connect.IGamesConnectCallbacks");
    }

    @Override // gb.BinderC5845r
    /* JADX INFO: renamed from: r2 */
    public final boolean mo26015r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 2) {
            return false;
        }
        Status status = (Status) C5826l0.m26037b(parcel, Status.CREATOR);
        C5804f2 c5804f2 = (C5804f2) C5826l0.m26037b(parcel, C5804f2.CREATOR);
        C5826l0.m26040e(parcel);
        mo26022k1(status, c5804f2);
        return true;
    }
}
