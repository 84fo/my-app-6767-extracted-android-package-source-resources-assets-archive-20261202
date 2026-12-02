package p173hf;

/* JADX INFO: renamed from: hf.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6183a extends AbstractC6194l {

    /* JADX INFO: renamed from: a */
    public final long f23566a;

    /* JADX INFO: renamed from: b */
    public final long f23567b;

    /* JADX INFO: renamed from: c */
    public final long f23568c;

    public C6183a(long j10, long j11, long j12) {
        this.f23566a = j10;
        this.f23567b = j11;
        this.f23568c = j12;
    }

    @Override // p173hf.AbstractC6194l
    /* JADX INFO: renamed from: b */
    public long mo26804b() {
        return this.f23567b;
    }

    @Override // p173hf.AbstractC6194l
    /* JADX INFO: renamed from: c */
    public long mo26805c() {
        return this.f23566a;
    }

    @Override // p173hf.AbstractC6194l
    /* JADX INFO: renamed from: d */
    public long mo26806d() {
        return this.f23568c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6194l) {
            AbstractC6194l abstractC6194l = (AbstractC6194l) obj;
            if (this.f23566a == abstractC6194l.mo26805c() && this.f23567b == abstractC6194l.mo26804b() && this.f23568c == abstractC6194l.mo26806d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f23566a;
        long j11 = this.f23567b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f23568c;
        return i10 ^ ((int) ((j12 >>> 32) ^ j12));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f23566a + ", elapsedRealtime=" + this.f23567b + ", uptimeMillis=" + this.f23568c + "}";
    }
}
