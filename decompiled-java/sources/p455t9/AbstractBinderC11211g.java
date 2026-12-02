package p455t9;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p046cb.BinderC1522b;
import p046cb.C1523c;
import p441s9.C10894b;
import p441s9.C10897e;
import p441s9.C10899g;

/* JADX INFO: renamed from: t9.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC11211g extends BinderC1522b implements InterfaceC11212h {
    public AbstractBinderC11211g() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks");
    }

    @Override // p046cb.BinderC1522b
    /* JADX INFO: renamed from: r2 */
    public final boolean mo8242r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 == 1) {
            Status status = (Status) C1523c.m8243a(parcel, Status.CREATOR);
            C10894b c10894b = (C10894b) C1523c.m8243a(parcel, C10894b.CREATOR);
            C1523c.m8244b(parcel);
            mo44137A1(status, c10894b);
        } else if (i10 == 2) {
            Status status2 = (Status) C1523c.m8243a(parcel, Status.CREATOR);
            C10899g c10899g = (C10899g) C1523c.m8243a(parcel, C10899g.CREATOR);
            C1523c.m8244b(parcel);
            mo44138O0(status2, c10899g);
        } else if (i10 == 3) {
            Status status3 = (Status) C1523c.m8243a(parcel, Status.CREATOR);
            C10897e c10897e = (C10897e) C1523c.m8243a(parcel, C10897e.CREATOR);
            C1523c.m8244b(parcel);
            mo44140w0(status3, c10897e);
        } else {
            if (i10 != 4) {
                return false;
            }
            Status status4 = (Status) C1523c.m8243a(parcel, Status.CREATOR);
            C1523c.m8244b(parcel);
            mo44139Y1(status4);
        }
        return true;
    }
}
