package p353p0;

/* JADX INFO: renamed from: p0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C9832n {

    /* JADX INFO: renamed from: a */
    public final long f37029a;

    /* JADX INFO: renamed from: b */
    public final long f37030b;

    public C9832n(long j10, long j11) {
        this.f37029a = j10;
        this.f37030b = j11;
    }

    /* JADX INFO: renamed from: a */
    public long m39353a() {
        return this.f37030b;
    }

    /* JADX INFO: renamed from: b */
    public long m39354b() {
        return this.f37029a;
    }

    public String toString() {
        return this.f37029a + "/" + this.f37030b;
    }

    public C9832n(double d10) {
        this((long) (d10 * 10000.0d), 10000L);
    }
}
