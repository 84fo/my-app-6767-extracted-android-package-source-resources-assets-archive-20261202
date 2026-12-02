package p527wa;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: wa.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC12524b0 extends BinderC12564w implements InterfaceC12526c0 {
    public AbstractBinderC12524b0() {
        super("com.google.android.gms.appdatasearch.internal.ILightweightAppDataSearchCallbacks");
    }

    @Override // p527wa.BinderC12564w
    /* JADX INFO: renamed from: r2 */
    public final boolean mo48091r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C12565x.m48116a(parcel, Status.CREATOR);
        C12565x.m48117b(parcel);
        mo48093f(status);
        return true;
    }
}
