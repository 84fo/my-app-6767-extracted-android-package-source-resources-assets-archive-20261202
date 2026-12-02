package p118f1;

/* JADX INFO: renamed from: f1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C4782d extends AbstractC4774b {

    /* JADX INFO: renamed from: b */
    public final int f19154b;

    /* JADX INFO: renamed from: c */
    public final double f19155c;

    /* JADX INFO: renamed from: d */
    public final long f19156d;

    /* JADX INFO: renamed from: e */
    public final Throwable f19157e;

    public C4782d(int i10, double d10, long j10, Throwable th2) {
        this.f19154b = i10;
        this.f19155c = d10;
        this.f19156d = j10;
        this.f19157e = th2;
    }

    @Override // p118f1.AbstractC4774b
    /* JADX INFO: renamed from: a */
    public double mo22645a() {
        return this.f19155c;
    }

    @Override // p118f1.AbstractC4774b
    /* JADX INFO: renamed from: b */
    public long mo22646b() {
        return this.f19156d;
    }

    @Override // p118f1.AbstractC4774b
    /* JADX INFO: renamed from: c */
    public int mo22647c() {
        return this.f19154b;
    }

    @Override // p118f1.AbstractC4774b
    /* JADX INFO: renamed from: d */
    public Throwable mo22648d() {
        return this.f19157e;
    }

    public boolean equals(Object obj) {
        Throwable th2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4774b) {
            AbstractC4774b abstractC4774b = (AbstractC4774b) obj;
            if (this.f19154b == abstractC4774b.mo22647c() && Double.doubleToLongBits(this.f19155c) == Double.doubleToLongBits(abstractC4774b.mo22645a()) && this.f19156d == abstractC4774b.mo22646b() && ((th2 = this.f19157e) != null ? th2.equals(abstractC4774b.mo22648d()) : abstractC4774b.mo22648d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iDoubleToLongBits = (((this.f19154b ^ 1000003) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.f19155c) >>> 32) ^ Double.doubleToLongBits(this.f19155c)))) * 1000003;
        long j10 = this.f19156d;
        int i10 = (iDoubleToLongBits ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        Throwable th2 = this.f19157e;
        return i10 ^ (th2 == null ? 0 : th2.hashCode());
    }

    public String toString() {
        return "AudioStats{audioState=" + this.f19154b + ", audioAmplitudeInternal=" + this.f19155c + ", audioBytesRecorded=" + this.f19156d + ", errorCause=" + this.f19157e + "}";
    }
}
