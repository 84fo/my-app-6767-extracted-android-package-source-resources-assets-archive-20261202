package p128fb;

import android.app.PendingIntent;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: fb.u4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC5124u4 extends BinderC5000a0 implements InterfaceC5130v4 {
    public AbstractBinderC5124u4() {
        super("com.google.android.gms.fido.fido2.internal.regular.IFido2AppCallbacks");
    }

    @Override // p128fb.BinderC5000a0
    /* JADX INFO: renamed from: r2 */
    public final boolean mo23866r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C5007b1.m23871a(parcel, Status.CREATOR);
        PendingIntent pendingIntent = (PendingIntent) C5007b1.m23871a(parcel, PendingIntent.CREATOR);
        C5007b1.m23872b(parcel);
        mo8238E0(status, pendingIntent);
        return true;
    }
}
