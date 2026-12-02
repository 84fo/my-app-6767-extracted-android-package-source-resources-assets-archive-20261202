package p070d8;

/* JADX INFO: renamed from: d8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3588b extends AbstractC3593g {

    /* JADX INFO: renamed from: a */
    public final AbstractC3593g.a f15568a;

    /* JADX INFO: renamed from: b */
    public final long f15569b;

    public C3588b(AbstractC3593g.a aVar, long j10) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f15568a = aVar;
        this.f15569b = j10;
    }

    @Override // p070d8.AbstractC3593g
    /* JADX INFO: renamed from: b */
    public long mo19078b() {
        return this.f15569b;
    }

    @Override // p070d8.AbstractC3593g
    /* JADX INFO: renamed from: c */
    public AbstractC3593g.a mo19079c() {
        return this.f15568a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3593g) {
            AbstractC3593g abstractC3593g = (AbstractC3593g) obj;
            if (this.f15568a.equals(abstractC3593g.mo19079c()) && this.f15569b == abstractC3593g.mo19078b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f15568a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f15569b;
        return iHashCode ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f15568a + ", nextRequestWaitMillis=" + this.f15569b + "}";
    }
}
