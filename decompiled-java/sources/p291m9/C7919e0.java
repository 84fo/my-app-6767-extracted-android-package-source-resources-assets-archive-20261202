package p291m9;

/* JADX INFO: renamed from: m9.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7919e0 implements ComponentCallbacks2C7912c.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7921f f29906a;

    public C7919e0(C7921f c7921f) {
        this.f29906a = c7921f;
    }

    @Override // p291m9.ComponentCallbacks2C7912c.a
    /* JADX INFO: renamed from: a */
    public final void mo26833a(boolean z10) {
        C7921f c7921f = this.f29906a;
        c7921f.f29924s.sendMessage(c7921f.f29924s.obtainMessage(1, Boolean.valueOf(z10)));
    }
}
