package p044c8;

import com.github.luben.zstd.BuildConfig;
import java.util.Map;

/* JADX INFO: renamed from: c8.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1496b extends AbstractC1503i {

    /* JADX INFO: renamed from: a */
    public final String f6340a;

    /* JADX INFO: renamed from: b */
    public final Integer f6341b;

    /* JADX INFO: renamed from: c */
    public final C1502h f6342c;

    /* JADX INFO: renamed from: d */
    public final long f6343d;

    /* JADX INFO: renamed from: e */
    public final long f6344e;

    /* JADX INFO: renamed from: f */
    public final Map<String, String> f6345f;

    /* JADX INFO: renamed from: c8.b$b */
    public static final class b extends AbstractC1503i.a {

        /* JADX INFO: renamed from: a */
        public String f6346a;

        /* JADX INFO: renamed from: b */
        public Integer f6347b;

        /* JADX INFO: renamed from: c */
        public C1502h f6348c;

        /* JADX INFO: renamed from: d */
        public Long f6349d;

        /* JADX INFO: renamed from: e */
        public Long f6350e;

        /* JADX INFO: renamed from: f */
        public Map<String, String> f6351f;

        @Override // p044c8.AbstractC1503i.a
        /* JADX INFO: renamed from: d */
        public AbstractC1503i mo8167d() {
            String str = this.f6346a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " transportName";
            }
            if (this.f6348c == null) {
                str2 = str2 + " encodedPayload";
            }
            if (this.f6349d == null) {
                str2 = str2 + " eventMillis";
            }
            if (this.f6350e == null) {
                str2 = str2 + " uptimeMillis";
            }
            if (this.f6351f == null) {
                str2 = str2 + " autoMetadata";
            }
            if (str2.isEmpty()) {
                return new C1496b(this.f6346a, this.f6347b, this.f6348c, this.f6349d.longValue(), this.f6350e.longValue(), this.f6351f);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // p044c8.AbstractC1503i.a
        /* JADX INFO: renamed from: e */
        public Map<String, String> mo8168e() {
            Map<String, String> map = this.f6351f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // p044c8.AbstractC1503i.a
        /* JADX INFO: renamed from: f */
        public AbstractC1503i.a mo8169f(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f6351f = map;
            return this;
        }

        @Override // p044c8.AbstractC1503i.a
        /* JADX INFO: renamed from: g */
        public AbstractC1503i.a mo8170g(Integer num) {
            this.f6347b = num;
            return this;
        }

        @Override // p044c8.AbstractC1503i.a
        /* JADX INFO: renamed from: h */
        public AbstractC1503i.a mo8171h(C1502h c1502h) {
            if (c1502h == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f6348c = c1502h;
            return this;
        }

        @Override // p044c8.AbstractC1503i.a
        /* JADX INFO: renamed from: i */
        public AbstractC1503i.a mo8172i(long j10) {
            this.f6349d = Long.valueOf(j10);
            return this;
        }

        @Override // p044c8.AbstractC1503i.a
        /* JADX INFO: renamed from: j */
        public AbstractC1503i.a mo8173j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f6346a = str;
            return this;
        }

        @Override // p044c8.AbstractC1503i.a
        /* JADX INFO: renamed from: k */
        public AbstractC1503i.a mo8174k(long j10) {
            this.f6350e = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p044c8.AbstractC1503i
    /* JADX INFO: renamed from: c */
    public Map<String, String> mo8161c() {
        return this.f6345f;
    }

    @Override // p044c8.AbstractC1503i
    /* JADX INFO: renamed from: d */
    public Integer mo8162d() {
        return this.f6341b;
    }

    @Override // p044c8.AbstractC1503i
    /* JADX INFO: renamed from: e */
    public C1502h mo8163e() {
        return this.f6342c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1503i) {
            AbstractC1503i abstractC1503i = (AbstractC1503i) obj;
            if (this.f6340a.equals(abstractC1503i.mo8165j()) && ((num = this.f6341b) != null ? num.equals(abstractC1503i.mo8162d()) : abstractC1503i.mo8162d() == null) && this.f6342c.equals(abstractC1503i.mo8163e()) && this.f6343d == abstractC1503i.mo8164f() && this.f6344e == abstractC1503i.mo8166k() && this.f6345f.equals(abstractC1503i.mo8161c())) {
                return true;
            }
        }
        return false;
    }

    @Override // p044c8.AbstractC1503i
    /* JADX INFO: renamed from: f */
    public long mo8164f() {
        return this.f6343d;
    }

    public int hashCode() {
        int iHashCode = (this.f6340a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f6341b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f6342c.hashCode()) * 1000003;
        long j10 = this.f6343d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f6344e;
        return ((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f6345f.hashCode();
    }

    @Override // p044c8.AbstractC1503i
    /* JADX INFO: renamed from: j */
    public String mo8165j() {
        return this.f6340a;
    }

    @Override // p044c8.AbstractC1503i
    /* JADX INFO: renamed from: k */
    public long mo8166k() {
        return this.f6344e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f6340a + ", code=" + this.f6341b + ", encodedPayload=" + this.f6342c + ", eventMillis=" + this.f6343d + ", uptimeMillis=" + this.f6344e + ", autoMetadata=" + this.f6345f + "}";
    }

    public C1496b(String str, Integer num, C1502h c1502h, long j10, long j11, Map<String, String> map) {
        this.f6340a = str;
        this.f6341b = num;
        this.f6342c = c1502h;
        this.f6343d = j10;
        this.f6344e = j11;
        this.f6345f = map;
    }
}
