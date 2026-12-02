package bg;

import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: bg.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1228a extends AbstractC1240m {

    /* JADX INFO: renamed from: a */
    public final String f5059a;

    /* JADX INFO: renamed from: b */
    public final long f5060b;

    /* JADX INFO: renamed from: c */
    public final long f5061c;

    /* JADX INFO: renamed from: bg.a$b */
    public static final class b extends AbstractC1240m.a {

        /* JADX INFO: renamed from: a */
        public String f5062a;

        /* JADX INFO: renamed from: b */
        public Long f5063b;

        /* JADX INFO: renamed from: c */
        public Long f5064c;

        @Override // bg.AbstractC1240m.a
        /* JADX INFO: renamed from: a */
        public AbstractC1240m mo6668a() {
            String str = this.f5062a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " token";
            }
            if (this.f5063b == null) {
                str2 = str2 + " tokenExpirationTimestamp";
            }
            if (this.f5064c == null) {
                str2 = str2 + " tokenCreationTimestamp";
            }
            if (str2.isEmpty()) {
                return new C1228a(this.f5062a, this.f5063b.longValue(), this.f5064c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // bg.AbstractC1240m.a
        /* JADX INFO: renamed from: b */
        public AbstractC1240m.a mo6669b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f5062a = str;
            return this;
        }

        @Override // bg.AbstractC1240m.a
        /* JADX INFO: renamed from: c */
        public AbstractC1240m.a mo6670c(long j10) {
            this.f5064c = Long.valueOf(j10);
            return this;
        }

        @Override // bg.AbstractC1240m.a
        /* JADX INFO: renamed from: d */
        public AbstractC1240m.a mo6671d(long j10) {
            this.f5063b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // bg.AbstractC1240m
    @NonNull
    /* JADX INFO: renamed from: b */
    public String mo6665b() {
        return this.f5059a;
    }

    @Override // bg.AbstractC1240m
    @NonNull
    /* JADX INFO: renamed from: c */
    public long mo6666c() {
        return this.f5061c;
    }

    @Override // bg.AbstractC1240m
    @NonNull
    /* JADX INFO: renamed from: d */
    public long mo6667d() {
        return this.f5060b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1240m) {
            AbstractC1240m abstractC1240m = (AbstractC1240m) obj;
            if (this.f5059a.equals(abstractC1240m.mo6665b()) && this.f5060b == abstractC1240m.mo6667d() && this.f5061c == abstractC1240m.mo6666c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f5059a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f5060b;
        long j11 = this.f5061c;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f5059a + ", tokenExpirationTimestamp=" + this.f5060b + ", tokenCreationTimestamp=" + this.f5061c + "}";
    }

    public C1228a(String str, long j10, long j11) {
        this.f5059a = str;
        this.f5060b = j10;
        this.f5061c = j11;
    }
}
