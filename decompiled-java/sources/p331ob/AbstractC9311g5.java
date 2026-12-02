package p331ob;

/* JADX INFO: renamed from: ob.g5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9311g5 extends C9293f4 {

    /* JADX INFO: renamed from: b */
    public boolean f35357b;

    public AbstractC9311g5(C9397l7 c9397l7) {
        super(c9397l7);
        this.f35744a.m38011k();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m37819i() {
        return this.f35357b;
    }

    /* JADX INFO: renamed from: j */
    public final void m37820j() {
        if (!m37819i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m37821k() {
        if (this.f35357b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (mo37679m()) {
            return;
        }
        this.f35744a.m38012l();
        this.f35357b = true;
    }

    /* JADX INFO: renamed from: l */
    public final void m37822l() {
        if (this.f35357b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo37680n();
        this.f35744a.m38012l();
        this.f35357b = true;
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo37679m();

    /* JADX INFO: renamed from: n */
    public void mo37680n() {
    }
}
