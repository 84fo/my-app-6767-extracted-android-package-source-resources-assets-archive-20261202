package za;

import android.app.PendingIntent;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: za.b0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC13768b0 extends BinderC13791s implements InterfaceC13770c0 {
    public AbstractBinderC13768b0() {
        super("com.google.android.gms.auth.api.identity.internal.IGetPhoneNumberHintIntentCallback");
    }

    @Override // za.BinderC13791s
    /* JADX INFO: renamed from: r2 */
    public final boolean mo20492r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        Status status = (Status) C13792t.m52311a(parcel, Status.CREATOR);
        PendingIntent pendingIntent = (PendingIntent) C13792t.m52311a(parcel, PendingIntent.CREATOR);
        C13792t.m52312b(parcel);
        mo52300k(status, pendingIntent);
        return true;
    }
}
