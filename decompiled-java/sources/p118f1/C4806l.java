package p118f1;

/* JADX INFO: renamed from: f1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C4806l extends AbstractC4790f1 {

    /* JADX INFO: renamed from: a */
    public final long f19223a;

    /* JADX INFO: renamed from: b */
    public final long f19224b;

    /* JADX INFO: renamed from: c */
    public final AbstractC4774b f19225c;

    public C4806l(long j10, long j11, AbstractC4774b abstractC4774b) {
        this.f19223a = j10;
        this.f19224b = j11;
        if (abstractC4774b == null) {
            throw new NullPointerException("Null audioStats");
        }
        this.f19225c = abstractC4774b;
    }

    @Override // p118f1.AbstractC4790f1
    /* JADX INFO: renamed from: a */
    public AbstractC4774b mo22700a() {
        return this.f19225c;
    }

    @Override // p118f1.AbstractC4790f1
    /* JADX INFO: renamed from: b */
    public long mo22701b() {
        return this.f19224b;
    }

    @Override // p118f1.AbstractC4790f1
    /* JADX INFO: renamed from: c */
    public long mo22702c() {
        return this.f19223a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4790f1) {
            AbstractC4790f1 abstractC4790f1 = (AbstractC4790f1) obj;
            if (this.f19223a == abstractC4790f1.mo22702c() && this.f19224b == abstractC4790f1.mo22701b() && this.f19225c.equals(abstractC4790f1.mo22700a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f19223a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f19224b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f19225c.hashCode();
    }

    public String toString() {
        return "RecordingStats{recordedDurationNanos=" + this.f19223a + ", numBytesRecorded=" + this.f19224b + ", audioStats=" + this.f19225c + "}";
    }
}
