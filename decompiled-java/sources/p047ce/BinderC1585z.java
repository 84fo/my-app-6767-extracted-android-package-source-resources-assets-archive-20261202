package p047ce;

import android.os.Bundle;
import de.AbstractBinderC3742l0;
import java.util.List;
import p457tb.C11292k;

/* JADX INFO: renamed from: ce.z */
/* JADX INFO: loaded from: classes2.dex */
public class BinderC1585z extends AbstractBinderC3742l0 {

    /* JADX INFO: renamed from: a */
    public final C11292k f6508a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1534a0 f6509b;

    public BinderC1585z(C1534a0 c1534a0, C11292k c11292k) {
        this.f6509b = c1534a0;
        this.f6508a = c11292k;
    }

    @Override // de.InterfaceC3745m0
    /* JADX INFO: renamed from: A0 */
    public void mo8336A0(int i10, Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onGetSession(%d)", Integer.valueOf(i10));
    }

    @Override // de.InterfaceC3745m0
    /* JADX INFO: renamed from: V */
    public final void mo8337V(int i10, Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onCompleteInstall(%d)", Integer.valueOf(i10));
    }

    @Override // de.InterfaceC3745m0
    /* JADX INFO: renamed from: X */
    public final void mo8338X(Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onGetSplitsForAppUpdate", new Object[0]);
    }

    /* JADX INFO: renamed from: Z0 */
    public void mo8333Z0(Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onDeferredUninstall", new Object[0]);
    }

    @Override // de.InterfaceC3745m0
    /* JADX INFO: renamed from: g0 */
    public final void mo8339g0(Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        int i10 = bundle.getInt("error_code");
        C1534a0.f6420c.m19367b("onError(%d)", Integer.valueOf(i10));
        this.f6508a.m44265d(new C1533a(i10));
    }

    @Override // de.InterfaceC3745m0
    /* JADX INFO: renamed from: i */
    public void mo8340i(int i10, Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onCancelInstall(%d)", Integer.valueOf(i10));
    }

    @Override // de.InterfaceC3745m0
    /* JADX INFO: renamed from: j */
    public void mo8341j(Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onDeferredLanguageUninstall", new Object[0]);
    }

    /* JADX INFO: renamed from: j0 */
    public void mo8335j0(int i10, Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onStartInstall(%d)", Integer.valueOf(i10));
    }

    @Override // de.InterfaceC3745m0
    /* JADX INFO: renamed from: m1 */
    public void mo8342m1(Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onDeferredLanguageInstall", new Object[0]);
    }

    @Override // de.InterfaceC3745m0
    /* JADX INFO: renamed from: r0 */
    public final void mo8343r0(Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onCompleteInstallForAppUpdate", new Object[0]);
    }

    @Override // de.InterfaceC3745m0
    /* JADX INFO: renamed from: s */
    public void mo8344s(List list) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onGetSessionStates", new Object[0]);
    }

    /* JADX INFO: renamed from: z1 */
    public void mo8324z1(Bundle bundle) {
        this.f6509b.f6423b.m19313u(this.f6508a);
        C1534a0.f6420c.m19369d("onDeferredInstall", new Object[0]);
    }
}
