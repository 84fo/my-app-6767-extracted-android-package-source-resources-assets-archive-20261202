package p028b8;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* JADX INFO: renamed from: b8.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1132g extends AbstractC1138m {

    /* JADX INFO: renamed from: a */
    public final long f4732a;

    /* JADX INFO: renamed from: b */
    public final long f4733b;

    /* JADX INFO: renamed from: c */
    public final AbstractC1136k f4734c;

    /* JADX INFO: renamed from: d */
    public final Integer f4735d;

    /* JADX INFO: renamed from: e */
    public final String f4736e;

    /* JADX INFO: renamed from: f */
    public final List<AbstractC1137l> f4737f;

    /* JADX INFO: renamed from: g */
    public final EnumC1141p f4738g;

    /* JADX INFO: renamed from: b8.g$b */
    public static final class b extends AbstractC1138m.a {

        /* JADX INFO: renamed from: a */
        public Long f4739a;

        /* JADX INFO: renamed from: b */
        public Long f4740b;

        /* JADX INFO: renamed from: c */
        public AbstractC1136k f4741c;

        /* JADX INFO: renamed from: d */
        public Integer f4742d;

        /* JADX INFO: renamed from: e */
        public String f4743e;

        /* JADX INFO: renamed from: f */
        public List<AbstractC1137l> f4744f;

        /* JADX INFO: renamed from: g */
        public EnumC1141p f4745g;

        @Override // p028b8.AbstractC1138m.a
        /* JADX INFO: renamed from: a */
        public AbstractC1138m mo6390a() {
            Long l10 = this.f4739a;
            String str = BuildConfig.FLAVOR;
            if (l10 == null) {
                str = BuildConfig.FLAVOR + " requestTimeMs";
            }
            if (this.f4740b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new C1132g(this.f4739a.longValue(), this.f4740b.longValue(), this.f4741c, this.f4742d, this.f4743e, this.f4744f, this.f4745g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p028b8.AbstractC1138m.a
        /* JADX INFO: renamed from: b */
        public AbstractC1138m.a mo6391b(AbstractC1136k abstractC1136k) {
            this.f4741c = abstractC1136k;
            return this;
        }

        @Override // p028b8.AbstractC1138m.a
        /* JADX INFO: renamed from: c */
        public AbstractC1138m.a mo6392c(List<AbstractC1137l> list) {
            this.f4744f = list;
            return this;
        }

        @Override // p028b8.AbstractC1138m.a
        /* JADX INFO: renamed from: d */
        public AbstractC1138m.a mo6393d(Integer num) {
            this.f4742d = num;
            return this;
        }

        @Override // p028b8.AbstractC1138m.a
        /* JADX INFO: renamed from: e */
        public AbstractC1138m.a mo6394e(String str) {
            this.f4743e = str;
            return this;
        }

        @Override // p028b8.AbstractC1138m.a
        /* JADX INFO: renamed from: f */
        public AbstractC1138m.a mo6395f(EnumC1141p enumC1141p) {
            this.f4745g = enumC1141p;
            return this;
        }

        @Override // p028b8.AbstractC1138m.a
        /* JADX INFO: renamed from: g */
        public AbstractC1138m.a mo6396g(long j10) {
            this.f4739a = Long.valueOf(j10);
            return this;
        }

        @Override // p028b8.AbstractC1138m.a
        /* JADX INFO: renamed from: h */
        public AbstractC1138m.a mo6397h(long j10) {
            this.f4740b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // p028b8.AbstractC1138m
    /* JADX INFO: renamed from: b */
    public AbstractC1136k mo6383b() {
        return this.f4734c;
    }

    @Override // p028b8.AbstractC1138m
    /* JADX INFO: renamed from: c */
    public List<AbstractC1137l> mo6384c() {
        return this.f4737f;
    }

    @Override // p028b8.AbstractC1138m
    /* JADX INFO: renamed from: d */
    public Integer mo6385d() {
        return this.f4735d;
    }

    @Override // p028b8.AbstractC1138m
    /* JADX INFO: renamed from: e */
    public String mo6386e() {
        return this.f4736e;
    }

    public boolean equals(Object obj) {
        AbstractC1136k abstractC1136k;
        Integer num;
        String str;
        List<AbstractC1137l> list;
        EnumC1141p enumC1141p;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1138m) {
            AbstractC1138m abstractC1138m = (AbstractC1138m) obj;
            if (this.f4732a == abstractC1138m.mo6388g() && this.f4733b == abstractC1138m.mo6389h() && ((abstractC1136k = this.f4734c) != null ? abstractC1136k.equals(abstractC1138m.mo6383b()) : abstractC1138m.mo6383b() == null) && ((num = this.f4735d) != null ? num.equals(abstractC1138m.mo6385d()) : abstractC1138m.mo6385d() == null) && ((str = this.f4736e) != null ? str.equals(abstractC1138m.mo6386e()) : abstractC1138m.mo6386e() == null) && ((list = this.f4737f) != null ? list.equals(abstractC1138m.mo6384c()) : abstractC1138m.mo6384c() == null) && ((enumC1141p = this.f4738g) != null ? enumC1141p.equals(abstractC1138m.mo6387f()) : abstractC1138m.mo6387f() == null)) {
                return true;
            }
        }
        return false;
    }

    @Override // p028b8.AbstractC1138m
    /* JADX INFO: renamed from: f */
    public EnumC1141p mo6387f() {
        return this.f4738g;
    }

    @Override // p028b8.AbstractC1138m
    /* JADX INFO: renamed from: g */
    public long mo6388g() {
        return this.f4732a;
    }

    @Override // p028b8.AbstractC1138m
    /* JADX INFO: renamed from: h */
    public long mo6389h() {
        return this.f4733b;
    }

    public int hashCode() {
        long j10 = this.f4732a;
        long j11 = this.f4733b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        AbstractC1136k abstractC1136k = this.f4734c;
        int iHashCode = (i10 ^ (abstractC1136k == null ? 0 : abstractC1136k.hashCode())) * 1000003;
        Integer num = this.f4735d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f4736e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<AbstractC1137l> list = this.f4737f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        EnumC1141p enumC1141p = this.f4738g;
        return iHashCode4 ^ (enumC1141p != null ? enumC1141p.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f4732a + ", requestUptimeMs=" + this.f4733b + ", clientInfo=" + this.f4734c + ", logSource=" + this.f4735d + ", logSourceName=" + this.f4736e + ", logEvents=" + this.f4737f + ", qosTier=" + this.f4738g + "}";
    }

    public C1132g(long j10, long j11, AbstractC1136k abstractC1136k, Integer num, String str, List<AbstractC1137l> list, EnumC1141p enumC1141p) {
        this.f4732a = j10;
        this.f4733b = j11;
        this.f4734c = abstractC1136k;
        this.f4735d = num;
        this.f4736e = str;
        this.f4737f = list;
        this.f4738g = enumC1141p;
    }
}
