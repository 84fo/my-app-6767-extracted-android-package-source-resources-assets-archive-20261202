package p169ha;

import android.os.Parcel;
import gb.BinderC5845r;
import gb.C5797e;
import gb.C5826l0;

/* JADX INFO: renamed from: ha.f */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC6154f extends BinderC5845r implements InterfaceC6155g {
    public AbstractBinderC6154f() {
        super("com.google.android.gms.games.internal.IGamesClient");
    }

    @Override // gb.BinderC5845r
    /* JADX INFO: renamed from: r2 */
    public final boolean mo26015r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1001) {
            return false;
        }
        C5797e c5797eZzb = zzb();
        parcel2.writeNoException();
        int i12 = C5826l0.f22892a;
        parcel2.writeInt(1);
        c5797eZzb.writeToParcel(parcel2, 1);
        return true;
    }
}
