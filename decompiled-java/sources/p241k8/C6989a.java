package p241k8;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: k8.a */
/* JADX INFO: loaded from: classes.dex */
public final class C6989a extends AbstractC6997e {

    /* JADX INFO: renamed from: b */
    public final long f27617b;

    /* JADX INFO: renamed from: c */
    public final int f27618c;

    /* JADX INFO: renamed from: d */
    public final int f27619d;

    /* JADX INFO: renamed from: e */
    public final long f27620e;

    /* JADX INFO: renamed from: f */
    public final int f27621f;

    /* JADX INFO: renamed from: k8.a$b */
    public static final class b extends AbstractC6997e.a {

        /* JADX INFO: renamed from: a */
        public Long f27622a;

        /* JADX INFO: renamed from: b */
        public Integer f27623b;

        /* JADX INFO: renamed from: c */
        public Integer f27624c;

        /* JADX INFO: renamed from: d */
        public Long f27625d;

        /* JADX INFO: renamed from: e */
        public Integer f27626e;

        @Override // p241k8.AbstractC6997e.a
        /* JADX INFO: renamed from: a */
        public AbstractC6997e mo29417a() {
            Long l10 = this.f27622a;
            String str = BuildConfig.FLAVOR;
            if (l10 == null) {
                str = BuildConfig.FLAVOR + " maxStorageSizeInBytes";
            }
            if (this.f27623b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f27624c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f27625d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f27626e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C6989a(this.f27622a.longValue(), this.f27623b.intValue(), this.f27624c.intValue(), this.f27625d.longValue(), this.f27626e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p241k8.AbstractC6997e.a
        /* JADX INFO: renamed from: b */
        public AbstractC6997e.a mo29418b(int i10) {
            this.f27624c = Integer.valueOf(i10);
            return this;
        }

        @Override // p241k8.AbstractC6997e.a
        /* JADX INFO: renamed from: c */
        public AbstractC6997e.a mo29419c(long j10) {
            this.f27625d = Long.valueOf(j10);
            return this;
        }

        @Override // p241k8.AbstractC6997e.a
        /* JADX INFO: renamed from: d */
        public AbstractC6997e.a mo29420d(int i10) {
            this.f27623b = Integer.valueOf(i10);
            return this;
        }

        @Override // p241k8.AbstractC6997e.a
        /* JADX INFO: renamed from: e */
        public AbstractC6997e.a mo29421e(int i10) {
            this.f27626e = Integer.valueOf(i10);
            return this;
        }

        @Override // p241k8.AbstractC6997e.a
        /* JADX INFO: renamed from: f */
        public AbstractC6997e.a mo29422f(long j10) {
            this.f27622a = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p241k8.AbstractC6997e
    /* JADX INFO: renamed from: b */
    public int mo29412b() {
        return this.f27619d;
    }

    @Override // p241k8.AbstractC6997e
    /* JADX INFO: renamed from: c */
    public long mo29413c() {
        return this.f27620e;
    }

    @Override // p241k8.AbstractC6997e
    /* JADX INFO: renamed from: d */
    public int mo29414d() {
        return this.f27618c;
    }

    @Override // p241k8.AbstractC6997e
    /* JADX INFO: renamed from: e */
    public int mo29415e() {
        return this.f27621f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6997e) {
            AbstractC6997e abstractC6997e = (AbstractC6997e) obj;
            if (this.f27617b == abstractC6997e.mo29416f() && this.f27618c == abstractC6997e.mo29414d() && this.f27619d == abstractC6997e.mo29412b() && this.f27620e == abstractC6997e.mo29413c() && this.f27621f == abstractC6997e.mo29415e()) {
                return true;
            }
        }
        return false;
    }

    @Override // p241k8.AbstractC6997e
    /* JADX INFO: renamed from: f */
    public long mo29416f() {
        return this.f27617b;
    }

    public int hashCode() {
        long j10 = this.f27617b;
        int i10 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f27618c) * 1000003) ^ this.f27619d) * 1000003;
        long j11 = this.f27620e;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f27621f;
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f27617b + ", loadBatchSize=" + this.f27618c + ", criticalSectionEnterTimeoutMs=" + this.f27619d + ", eventCleanUpAge=" + this.f27620e + ", maxBlobByteSizePerRow=" + this.f27621f + "}";
    }

    public C6989a(long j10, int i10, int i11, long j11, int i12) {
        this.f27617b = j10;
        this.f27618c = i10;
        this.f27619d = i11;
        this.f27620e = j11;
        this.f27621f = i12;
    }
}
