package p213j8;

import com.github.luben.zstd.BuildConfig;
import java.util.Set;

/* JADX INFO: renamed from: j8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C6754c extends AbstractC6757f.b {

    /* JADX INFO: renamed from: a */
    public final long f26107a;

    /* JADX INFO: renamed from: b */
    public final long f26108b;

    /* JADX INFO: renamed from: c */
    public final Set<AbstractC6757f.c> f26109c;

    /* JADX INFO: renamed from: j8.c$b */
    public static final class b extends AbstractC6757f.b.a {

        /* JADX INFO: renamed from: a */
        public Long f26110a;

        /* JADX INFO: renamed from: b */
        public Long f26111b;

        /* JADX INFO: renamed from: c */
        public Set<AbstractC6757f.c> f26112c;

        @Override // p213j8.AbstractC6757f.b.a
        /* JADX INFO: renamed from: a */
        public AbstractC6757f.b mo28674a() {
            Long l10 = this.f26110a;
            String str = BuildConfig.FLAVOR;
            if (l10 == null) {
                str = BuildConfig.FLAVOR + " delta";
            }
            if (this.f26111b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f26112c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new C6754c(this.f26110a.longValue(), this.f26111b.longValue(), this.f26112c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p213j8.AbstractC6757f.b.a
        /* JADX INFO: renamed from: b */
        public AbstractC6757f.b.a mo28675b(long j10) {
            this.f26110a = Long.valueOf(j10);
            return this;
        }

        @Override // p213j8.AbstractC6757f.b.a
        /* JADX INFO: renamed from: c */
        public AbstractC6757f.b.a mo28676c(Set<AbstractC6757f.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f26112c = set;
            return this;
        }

        @Override // p213j8.AbstractC6757f.b.a
        /* JADX INFO: renamed from: d */
        public AbstractC6757f.b.a mo28677d(long j10) {
            this.f26111b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p213j8.AbstractC6757f.b
    /* JADX INFO: renamed from: b */
    public long mo28671b() {
        return this.f26107a;
    }

    @Override // p213j8.AbstractC6757f.b
    /* JADX INFO: renamed from: c */
    public Set<AbstractC6757f.c> mo28672c() {
        return this.f26109c;
    }

    @Override // p213j8.AbstractC6757f.b
    /* JADX INFO: renamed from: d */
    public long mo28673d() {
        return this.f26108b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6757f.b) {
            AbstractC6757f.b bVar = (AbstractC6757f.b) obj;
            if (this.f26107a == bVar.mo28671b() && this.f26108b == bVar.mo28673d() && this.f26109c.equals(bVar.mo28672c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j10 = this.f26107a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f26108b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f26109c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f26107a + ", maxAllowedDelay=" + this.f26108b + ", flags=" + this.f26109c + "}";
    }

    public C6754c(long j10, long j11, Set<AbstractC6757f.c> set) {
        this.f26107a = j10;
        this.f26108b = j11;
        this.f26109c = set;
    }
}
