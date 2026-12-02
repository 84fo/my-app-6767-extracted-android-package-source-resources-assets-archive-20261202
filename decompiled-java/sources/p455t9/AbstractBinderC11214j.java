package p455t9;

import android.os.Parcel;
import p046cb.BinderC1522b;
import p046cb.C1523c;
import p441s9.C10900h;

/* JADX INFO: renamed from: t9.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC11214j extends BinderC1522b implements InterfaceC11215k {
    public AbstractBinderC11214j() {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallStatusListener");
    }

    @Override // p046cb.BinderC1522b
    /* JADX INFO: renamed from: r2 */
    public final boolean mo8242r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        C10900h c10900h = (C10900h) C1523c.m8243a(parcel, C10900h.CREATOR);
        C1523c.m8244b(parcel);
        mo44141K1(c10900h);
        return true;
    }
}
