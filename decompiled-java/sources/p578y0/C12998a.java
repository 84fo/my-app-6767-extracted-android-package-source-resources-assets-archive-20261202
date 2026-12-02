package p578y0;

import p608z0.AbstractC13637f;

/* JADX INFO: renamed from: y0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C12998a extends AbstractC13001d {

    /* JADX INFO: renamed from: a */
    public final AbstractC13637f f47632a;

    /* JADX INFO: renamed from: b */
    public final AbstractC13637f f47633b;

    public C12998a(AbstractC13637f abstractC13637f, AbstractC13637f abstractC13637f2) {
        if (abstractC13637f == null) {
            throw new NullPointerException("Null primaryOutConfig");
        }
        this.f47632a = abstractC13637f;
        if (abstractC13637f2 == null) {
            throw new NullPointerException("Null secondaryOutConfig");
        }
        this.f47633b = abstractC13637f2;
    }

    @Override // p578y0.AbstractC13001d
    /* JADX INFO: renamed from: a */
    public AbstractC13637f mo49618a() {
        return this.f47632a;
    }

    @Override // p578y0.AbstractC13001d
    /* JADX INFO: renamed from: b */
    public AbstractC13637f mo49619b() {
        return this.f47633b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC13001d) {
            AbstractC13001d abstractC13001d = (AbstractC13001d) obj;
            if (this.f47632a.equals(abstractC13001d.mo49618a()) && this.f47633b.equals(abstractC13001d.mo49619b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f47632a.hashCode() ^ 1000003) * 1000003) ^ this.f47633b.hashCode();
    }

    public String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f47632a + ", secondaryOutConfig=" + this.f47633b + "}";
    }
}
