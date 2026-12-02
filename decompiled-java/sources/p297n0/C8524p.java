package p297n0;

/* JADX INFO: renamed from: n0.p */
/* JADX INFO: loaded from: classes.dex */
public final class C8524p extends AbstractC8467e3 {

    /* JADX INFO: renamed from: a */
    public final AbstractC8461d3 f32579a;

    /* JADX INFO: renamed from: b */
    public final AbstractC8461d3 f32580b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8461d3 f32581c;

    /* JADX INFO: renamed from: d */
    public final AbstractC8461d3 f32582d;

    public C8524p(AbstractC8461d3 abstractC8461d3, AbstractC8461d3 abstractC8461d4, AbstractC8461d3 abstractC8461d5, AbstractC8461d3 abstractC8461d6) {
        if (abstractC8461d3 == null) {
            throw new NullPointerException("Null previewOutputSurface");
        }
        this.f32579a = abstractC8461d3;
        if (abstractC8461d4 == null) {
            throw new NullPointerException("Null imageCaptureOutputSurface");
        }
        this.f32580b = abstractC8461d4;
        this.f32581c = abstractC8461d5;
        this.f32582d = abstractC8461d6;
    }

    @Override // p297n0.AbstractC8467e3
    /* JADX INFO: renamed from: b */
    public AbstractC8461d3 mo34792b() {
        return this.f32581c;
    }

    @Override // p297n0.AbstractC8467e3
    /* JADX INFO: renamed from: c */
    public AbstractC8461d3 mo34793c() {
        return this.f32580b;
    }

    @Override // p297n0.AbstractC8467e3
    /* JADX INFO: renamed from: d */
    public AbstractC8461d3 mo34794d() {
        return this.f32582d;
    }

    @Override // p297n0.AbstractC8467e3
    /* JADX INFO: renamed from: e */
    public AbstractC8461d3 mo34795e() {
        return this.f32579a;
    }

    public boolean equals(Object obj) {
        AbstractC8461d3 abstractC8461d3;
        AbstractC8461d3 abstractC8461d4;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8467e3) {
            AbstractC8467e3 abstractC8467e3 = (AbstractC8467e3) obj;
            if (this.f32579a.equals(abstractC8467e3.mo34795e()) && this.f32580b.equals(abstractC8467e3.mo34793c()) && ((abstractC8461d3 = this.f32581c) != null ? abstractC8461d3.equals(abstractC8467e3.mo34792b()) : abstractC8467e3.mo34792b() == null) && ((abstractC8461d4 = this.f32582d) != null ? abstractC8461d4.equals(abstractC8467e3.mo34794d()) : abstractC8467e3.mo34794d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f32579a.hashCode() ^ 1000003) * 1000003) ^ this.f32580b.hashCode()) * 1000003;
        AbstractC8461d3 abstractC8461d3 = this.f32581c;
        int iHashCode2 = (iHashCode ^ (abstractC8461d3 == null ? 0 : abstractC8461d3.hashCode())) * 1000003;
        AbstractC8461d3 abstractC8461d4 = this.f32582d;
        return iHashCode2 ^ (abstractC8461d4 != null ? abstractC8461d4.hashCode() : 0);
    }

    public String toString() {
        return "OutputSurfaceConfiguration{previewOutputSurface=" + this.f32579a + ", imageCaptureOutputSurface=" + this.f32580b + ", imageAnalysisOutputSurface=" + this.f32581c + ", postviewOutputSurface=" + this.f32582d + "}";
    }
}
