package p331ob;

/* JADX INFO: renamed from: ob.ge */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9320ge extends C9633zd {

    /* JADX INFO: renamed from: c */
    public boolean f35377c;

    public AbstractC9320ge(C9570ve c9570ve) {
        super(c9570ve);
        this.f36236b.m38351e0();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m37846i() {
        return this.f35377c;
    }

    /* JADX INFO: renamed from: j */
    public final void m37847j() {
        if (!m37846i()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m37848k() {
        if (this.f35377c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        mo37565l();
        this.f36236b.m38353f0();
        this.f35377c = true;
    }

    /* JADX INFO: renamed from: l */
    public abstract boolean mo37565l();
}
