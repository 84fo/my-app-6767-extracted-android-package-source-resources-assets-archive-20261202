package la;

import android.content.Intent;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import gb.BinderC5845r;
import gb.C5826l0;

/* JADX INFO: renamed from: la.v */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC7527v extends BinderC5845r implements InterfaceC7528w {
    public AbstractBinderC7527v() {
        super("com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsServiceCallback");
    }

    @Override // gb.BinderC5845r
    /* JADX INFO: renamed from: r2 */
    public final boolean mo26015r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            Status status = (Status) C5826l0.m26037b(parcel, Status.CREATOR);
            C5826l0.m26040e(parcel);
            mo31248P0(status);
        } else if (i10 == 2) {
            C7511f c7511f = (C7511f) C5826l0.m26037b(parcel, C7511f.CREATOR);
            C5826l0.m26040e(parcel);
            mo31246E(c7511f);
        } else {
            if (i10 != 3) {
                return false;
            }
            Intent intent = (Intent) C5826l0.m26037b(parcel, Intent.CREATOR);
            C5826l0.m26040e(parcel);
            mo31247g(intent);
        }
        return true;
    }
}
