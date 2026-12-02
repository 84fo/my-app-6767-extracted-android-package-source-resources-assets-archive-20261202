package p144g0;

/* JADX INFO: renamed from: g0.e */
/* JADX INFO: loaded from: classes.dex */
public final class C5501e extends AbstractC5573w {

    /* JADX INFO: renamed from: a */
    public final AbstractC5573w.b f21523a;

    /* JADX INFO: renamed from: b */
    public final AbstractC5573w.a f21524b;

    public C5501e(AbstractC5573w.b bVar, AbstractC5573w.a aVar) {
        if (bVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f21523a = bVar;
        this.f21524b = aVar;
    }

    @Override // p144g0.AbstractC5573w
    /* JADX INFO: renamed from: c */
    public AbstractC5573w.a mo25053c() {
        return this.f21524b;
    }

    @Override // p144g0.AbstractC5573w
    /* JADX INFO: renamed from: d */
    public AbstractC5573w.b mo25054d() {
        return this.f21523a;
    }

    public boolean equals(Object obj) {
        AbstractC5573w.a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC5573w) {
            AbstractC5573w abstractC5573w = (AbstractC5573w) obj;
            if (this.f21523a.equals(abstractC5573w.mo25054d()) && ((aVar = this.f21524b) != null ? aVar.equals(abstractC5573w.mo25053c()) : abstractC5573w.mo25053c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f21523a.hashCode() ^ 1000003) * 1000003;
        AbstractC5573w.a aVar = this.f21524b;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "CameraState{type=" + this.f21523a + ", error=" + this.f21524b + "}";
    }
}
