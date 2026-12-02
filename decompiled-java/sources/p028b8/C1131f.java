package p028b8;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: b8.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1131f extends AbstractC1137l {

    /* JADX INFO: renamed from: a */
    public final long f4718a;

    /* JADX INFO: renamed from: b */
    public final Integer f4719b;

    /* JADX INFO: renamed from: c */
    public final long f4720c;

    /* JADX INFO: renamed from: d */
    public final byte[] f4721d;

    /* JADX INFO: renamed from: e */
    public final String f4722e;

    /* JADX INFO: renamed from: f */
    public final long f4723f;

    /* JADX INFO: renamed from: g */
    public final AbstractC1140o f4724g;

    /* JADX INFO: renamed from: b8.f$b */
    public static final class b extends AbstractC1137l.a {

        /* JADX INFO: renamed from: a */
        public Long f4725a;

        /* JADX INFO: renamed from: b */
        public Integer f4726b;

        /* JADX INFO: renamed from: c */
        public Long f4727c;

        /* JADX INFO: renamed from: d */
        public byte[] f4728d;

        /* JADX INFO: renamed from: e */
        public String f4729e;

        /* JADX INFO: renamed from: f */
        public Long f4730f;

        /* JADX INFO: renamed from: g */
        public AbstractC1140o f4731g;

        @Override // p028b8.AbstractC1137l.a
        /* JADX INFO: renamed from: a */
        public AbstractC1137l mo6375a() {
            Long l10 = this.f4725a;
            String str = BuildConfig.FLAVOR;
            if (l10 == null) {
                str = BuildConfig.FLAVOR + " eventTimeMs";
            }
            if (this.f4727c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f4730f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new C1131f(this.f4725a.longValue(), this.f4726b, this.f4727c.longValue(), this.f4728d, this.f4729e, this.f4730f.longValue(), this.f4731g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p028b8.AbstractC1137l.a
        /* JADX INFO: renamed from: b */
        public AbstractC1137l.a mo6376b(Integer num) {
            this.f4726b = num;
            return this;
        }

        @Override // p028b8.AbstractC1137l.a
        /* JADX INFO: renamed from: c */
        public AbstractC1137l.a mo6377c(long j10) {
            this.f4725a = Long.valueOf(j10);
            return this;
        }

        @Override // p028b8.AbstractC1137l.a
        /* JADX INFO: renamed from: d */
        public AbstractC1137l.a mo6378d(long j10) {
            this.f4727c = Long.valueOf(j10);
            return this;
        }

        @Override // p028b8.AbstractC1137l.a
        /* JADX INFO: renamed from: e */
        public AbstractC1137l.a mo6379e(AbstractC1140o abstractC1140o) {
            this.f4731g = abstractC1140o;
            return this;
        }

        @Override // p028b8.AbstractC1137l.a
        /* JADX INFO: renamed from: f */
        public AbstractC1137l.a mo6380f(byte[] bArr) {
            this.f4728d = bArr;
            return this;
        }

        @Override // p028b8.AbstractC1137l.a
        /* JADX INFO: renamed from: g */
        public AbstractC1137l.a mo6381g(String str) {
            this.f4729e = str;
            return this;
        }

        @Override // p028b8.AbstractC1137l.a
        /* JADX INFO: renamed from: h */
        public AbstractC1137l.a mo6382h(long j10) {
            this.f4730f = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p028b8.AbstractC1137l
    /* JADX INFO: renamed from: b */
    public Integer mo6368b() {
        return this.f4719b;
    }

    @Override // p028b8.AbstractC1137l
    /* JADX INFO: renamed from: c */
    public long mo6369c() {
        return this.f4718a;
    }

    @Override // p028b8.AbstractC1137l
    /* JADX INFO: renamed from: d */
    public long mo6370d() {
        return this.f4720c;
    }

    @Override // p028b8.AbstractC1137l
    /* JADX INFO: renamed from: e */
    public AbstractC1140o mo6371e() {
        return this.f4724g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        AbstractC1140o abstractC1140o;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1137l) {
            AbstractC1137l abstractC1137l = (AbstractC1137l) obj;
            if (this.f4718a == abstractC1137l.mo6369c() && ((num = this.f4719b) != null ? num.equals(abstractC1137l.mo6368b()) : abstractC1137l.mo6368b() == null) && this.f4720c == abstractC1137l.mo6370d()) {
                if (Arrays.equals(this.f4721d, abstractC1137l instanceof C1131f ? ((C1131f) abstractC1137l).f4721d : abstractC1137l.mo6372f()) && ((str = this.f4722e) != null ? str.equals(abstractC1137l.mo6373g()) : abstractC1137l.mo6373g() == null) && this.f4723f == abstractC1137l.mo6374h() && ((abstractC1140o = this.f4724g) != null ? abstractC1140o.equals(abstractC1137l.mo6371e()) : abstractC1137l.mo6371e() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p028b8.AbstractC1137l
    /* JADX INFO: renamed from: f */
    public byte[] mo6372f() {
        return this.f4721d;
    }

    @Override // p028b8.AbstractC1137l
    /* JADX INFO: renamed from: g */
    public String mo6373g() {
        return this.f4722e;
    }

    @Override // p028b8.AbstractC1137l
    /* JADX INFO: renamed from: h */
    public long mo6374h() {
        return this.f4723f;
    }

    public int hashCode() {
        long j10 = this.f4718a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f4719b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j11 = this.f4720c;
        int iHashCode2 = (((((i10 ^ iHashCode) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f4721d)) * 1000003;
        String str = this.f4722e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j12 = this.f4723f;
        int i11 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003;
        AbstractC1140o abstractC1140o = this.f4724g;
        return i11 ^ (abstractC1140o != null ? abstractC1140o.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f4718a + ", eventCode=" + this.f4719b + ", eventUptimeMs=" + this.f4720c + ", sourceExtension=" + Arrays.toString(this.f4721d) + ", sourceExtensionJsonProto3=" + this.f4722e + ", timezoneOffsetSeconds=" + this.f4723f + ", networkConnectionInfo=" + this.f4724g + "}";
    }

    public C1131f(long j10, Integer num, long j11, byte[] bArr, String str, long j12, AbstractC1140o abstractC1140o) {
        this.f4718a = j10;
        this.f4719b = num;
        this.f4720c = j11;
        this.f4721d = bArr;
        this.f4722e = str;
        this.f4723f = j12;
        this.f4724g = abstractC1140o;
    }
}
