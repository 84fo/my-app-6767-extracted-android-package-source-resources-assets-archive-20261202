package p291m9;

import android.app.Activity;
import p242k9.C7038b;
import p242k9.C7044e;
import p329o9.C9177s;
import p519w1.C12397b;

/* JADX INFO: renamed from: m9.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7906a0 extends AbstractDialogInterfaceOnCancelListenerC7965t1 {

    /* JADX INFO: renamed from: f */
    public final C12397b f29886f;

    /* JADX INFO: renamed from: g */
    public final C7921f f29887g;

    public C7906a0(InterfaceC7933j interfaceC7933j, C7921f c7921f, C7044e c7044e) {
        super(interfaceC7933j, c7044e);
        this.f29886f = new C12397b();
        this.f29887g = c7921f;
        this.f29940a.mo32425f("ConnectionlessLifecycleHelper", this);
    }

    /* JADX INFO: renamed from: u */
    public static void m32415u(Activity activity, C7921f c7921f, C7909b c7909b) {
        InterfaceC7933j interfaceC7933jM32487c = C7930i.m32487c(activity);
        C7906a0 c7906a0 = (C7906a0) interfaceC7933jM32487c.mo32424d("ConnectionlessLifecycleHelper", C7906a0.class);
        if (c7906a0 == null) {
            c7906a0 = new C7906a0(interfaceC7933jM32487c, c7921f, C7044e.m29535o());
        }
        C9177s.m37508m(c7909b, "ApiKey cannot be null");
        c7906a0.f29886f.add(c7909b);
        c7921f.m32463b(c7906a0);
    }

    @Override // p291m9.C7930i
    /* JADX INFO: renamed from: h */
    public final void mo32416h() {
        super.mo32416h();
        m32422v();
    }

    @Override // p291m9.AbstractDialogInterfaceOnCancelListenerC7965t1, p291m9.C7930i
    /* JADX INFO: renamed from: j */
    public final void mo32417j() {
        super.mo32417j();
        m32422v();
    }

    @Override // p291m9.AbstractDialogInterfaceOnCancelListenerC7965t1, p291m9.C7930i
    /* JADX INFO: renamed from: k */
    public final void mo32418k() {
        super.mo32418k();
        this.f29887g.m32464c(this);
    }

    @Override // p291m9.AbstractDialogInterfaceOnCancelListenerC7965t1
    /* JADX INFO: renamed from: m */
    public final void mo32419m(C7038b c7038b, int i10) {
        this.f29887g.m32460H(c7038b, i10);
    }

    @Override // p291m9.AbstractDialogInterfaceOnCancelListenerC7965t1
    /* JADX INFO: renamed from: n */
    public final void mo32420n() {
        this.f29887g.m32461I();
    }

    /* JADX INFO: renamed from: t */
    public final C12397b m32421t() {
        return this.f29886f;
    }

    /* JADX INFO: renamed from: v */
    public final void m32422v() {
        if (this.f29886f.isEmpty()) {
            return;
        }
        this.f29887g.m32463b(this);
    }
}
