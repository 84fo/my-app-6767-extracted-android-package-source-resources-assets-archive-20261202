package la;

import android.content.Intent;
import com.google.android.gms.common.api.Status;
import p329o9.C9126b;
import p457tb.C11292k;

/* JADX INFO: renamed from: la.m */
/* JADX INFO: loaded from: classes.dex */
public class BinderC7518m extends AbstractBinderC7527v {

    /* JADX INFO: renamed from: a */
    public final C11292k f28736a;

    public BinderC7518m(C11292k c11292k) {
        this.f28736a = c11292k;
    }

    /* JADX INFO: renamed from: E */
    public void mo31246E(C7511f c7511f) {
        mo31248P0(new Status(10));
    }

    @Override // la.InterfaceC7528w
    /* JADX INFO: renamed from: P0 */
    public final void mo31248P0(Status status) {
        this.f28736a.m44265d(C9126b.m37398a(status));
    }

    /* JADX INFO: renamed from: g */
    public void mo31247g(Intent intent) {
        mo31248P0(new Status(10));
    }
}
