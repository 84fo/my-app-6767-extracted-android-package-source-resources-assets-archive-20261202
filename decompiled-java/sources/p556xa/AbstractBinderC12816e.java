package p556xa;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import p586y8.C13174f;

/* JADX INFO: renamed from: xa.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC12816e extends BinderC12813b implements InterfaceC12817f {
    public AbstractBinderC12816e() {
        super("com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    @Override // p556xa.BinderC12813b
    /* JADX INFO: renamed from: r2 */
    public final boolean mo49095r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return false;
        }
        mo49099U1((Status) C12814c.m49096a(parcel, Status.CREATOR), (C13174f) C12814c.m49096a(parcel, C13174f.CREATOR));
        return true;
    }
}
