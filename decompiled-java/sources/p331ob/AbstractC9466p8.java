package p331ob;

/* JADX INFO: renamed from: ob.p8 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9466p8 extends C9449o8 {

    /* JADX INFO: renamed from: b */
    public boolean f35819b;

    public AbstractC9466p8(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35744a.m38011k();
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo37564i();

    /* JADX INFO: renamed from: j */
    public void mo37787j() {
    }

    /* JADX INFO: renamed from: k */
    public final boolean m38142k() {
        return this.f35819b;
    }

    /* JADX INFO: renamed from: l */
    public final void m38143l() {
        if (!m38142k()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m38144m() {
        if (this.f35819b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo37564i()) {
            return;
        }
        this.f35744a.m38012l();
        this.f35819b = true;
    }

    /* JADX INFO: renamed from: n */
    public final void m38145n() {
        if (this.f35819b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo37787j();
        this.f35744a.m38012l();
        this.f35819b = true;
    }
}
