package p283m1;

import android.util.Size;
import com.github.luben.zstd.BuildConfig;
import p297n0.EnumC8444a4;

/* JADX INFO: renamed from: m1.d */
/* JADX INFO: loaded from: classes.dex */
public final class C7801d extends AbstractC7839p1 {

    /* JADX INFO: renamed from: a */
    public final String f29577a;

    /* JADX INFO: renamed from: b */
    public final int f29578b;

    /* JADX INFO: renamed from: c */
    public final EnumC8444a4 f29579c;

    /* JADX INFO: renamed from: d */
    public final Size f29580d;

    /* JADX INFO: renamed from: e */
    public final int f29581e;

    /* JADX INFO: renamed from: f */
    public final AbstractC7842q1 f29582f;

    /* JADX INFO: renamed from: g */
    public final int f29583g;

    /* JADX INFO: renamed from: h */
    public final int f29584h;

    /* JADX INFO: renamed from: i */
    public final int f29585i;

    /* JADX INFO: renamed from: j */
    public final int f29586j;

    /* JADX INFO: renamed from: m1.d$b */
    public static final class b extends AbstractC7839p1.a {

        /* JADX INFO: renamed from: a */
        public String f29587a;

        /* JADX INFO: renamed from: b */
        public Integer f29588b;

        /* JADX INFO: renamed from: c */
        public EnumC8444a4 f29589c;

        /* JADX INFO: renamed from: d */
        public Size f29590d;

        /* JADX INFO: renamed from: e */
        public Integer f29591e;

        /* JADX INFO: renamed from: f */
        public AbstractC7842q1 f29592f;

        /* JADX INFO: renamed from: g */
        public Integer f29593g;

        /* JADX INFO: renamed from: h */
        public Integer f29594h;

        /* JADX INFO: renamed from: i */
        public Integer f29595i;

        /* JADX INFO: renamed from: j */
        public Integer f29596j;

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: a */
        public AbstractC7839p1 mo32151a() {
            String str = this.f29587a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " mimeType";
            }
            if (this.f29588b == null) {
                str2 = str2 + " profile";
            }
            if (this.f29589c == null) {
                str2 = str2 + " inputTimebase";
            }
            if (this.f29590d == null) {
                str2 = str2 + " resolution";
            }
            if (this.f29591e == null) {
                str2 = str2 + " colorFormat";
            }
            if (this.f29592f == null) {
                str2 = str2 + " dataSpace";
            }
            if (this.f29593g == null) {
                str2 = str2 + " captureFrameRate";
            }
            if (this.f29594h == null) {
                str2 = str2 + " encodeFrameRate";
            }
            if (this.f29595i == null) {
                str2 = str2 + " IFrameInterval";
            }
            if (this.f29596j == null) {
                str2 = str2 + " bitrate";
            }
            if (str2.isEmpty()) {
                return new C7801d(this.f29587a, this.f29588b.intValue(), this.f29589c, this.f29590d, this.f29591e.intValue(), this.f29592f, this.f29593g.intValue(), this.f29594h.intValue(), this.f29595i.intValue(), this.f29596j.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: b */
        public AbstractC7839p1.a mo32152b(int i10) {
            this.f29596j = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: c */
        public AbstractC7839p1.a mo32153c(int i10) {
            this.f29593g = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: d */
        public AbstractC7839p1.a mo32154d(int i10) {
            this.f29591e = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: e */
        public AbstractC7839p1.a mo32155e(AbstractC7842q1 abstractC7842q1) {
            if (abstractC7842q1 == null) {
                throw new NullPointerException("Null dataSpace");
            }
            this.f29592f = abstractC7842q1;
            return this;
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: f */
        public AbstractC7839p1.a mo32156f(int i10) {
            this.f29594h = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: g */
        public AbstractC7839p1.a mo32157g(int i10) {
            this.f29595i = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: h */
        public AbstractC7839p1.a mo32158h(EnumC8444a4 enumC8444a4) {
            if (enumC8444a4 == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.f29589c = enumC8444a4;
            return this;
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: i */
        public AbstractC7839p1.a mo32159i(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f29587a = str;
            return this;
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: j */
        public AbstractC7839p1.a mo32160j(int i10) {
            this.f29588b = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7839p1.a
        /* JADX INFO: renamed from: k */
        public AbstractC7839p1.a mo32161k(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f29590d = size;
            return this;
        }

        public b() {
        }

        public b(AbstractC7839p1 abstractC7839p1) {
            this.f29587a = abstractC7839p1.mo32126b();
            this.f29588b = Integer.valueOf(abstractC7839p1.mo32148k());
            this.f29589c = abstractC7839p1.mo32127c();
            this.f29590d = abstractC7839p1.mo32149l();
            this.f29591e = Integer.valueOf(abstractC7839p1.mo32144g());
            this.f29592f = abstractC7839p1.mo32145h();
            this.f29593g = Integer.valueOf(abstractC7839p1.mo32143f());
            this.f29594h = Integer.valueOf(abstractC7839p1.mo32146i());
            this.f29595i = Integer.valueOf(abstractC7839p1.mo32147j());
            this.f29596j = Integer.valueOf(abstractC7839p1.mo32142e());
        }
    }

    @Override // p283m1.AbstractC7839p1, p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: b */
    public String mo32126b() {
        return this.f29577a;
    }

    @Override // p283m1.AbstractC7839p1, p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: c */
    public EnumC8444a4 mo32127c() {
        return this.f29579c;
    }

    @Override // p283m1.AbstractC7839p1
    /* JADX INFO: renamed from: e */
    public int mo32142e() {
        return this.f29586j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7839p1) {
            AbstractC7839p1 abstractC7839p1 = (AbstractC7839p1) obj;
            if (this.f29577a.equals(abstractC7839p1.mo32126b()) && this.f29578b == abstractC7839p1.mo32148k() && this.f29579c.equals(abstractC7839p1.mo32127c()) && this.f29580d.equals(abstractC7839p1.mo32149l()) && this.f29581e == abstractC7839p1.mo32144g() && this.f29582f.equals(abstractC7839p1.mo32145h()) && this.f29583g == abstractC7839p1.mo32143f() && this.f29584h == abstractC7839p1.mo32146i() && this.f29585i == abstractC7839p1.mo32147j() && this.f29586j == abstractC7839p1.mo32142e()) {
                return true;
            }
        }
        return false;
    }

    @Override // p283m1.AbstractC7839p1
    /* JADX INFO: renamed from: f */
    public int mo32143f() {
        return this.f29583g;
    }

    @Override // p283m1.AbstractC7839p1
    /* JADX INFO: renamed from: g */
    public int mo32144g() {
        return this.f29581e;
    }

    @Override // p283m1.AbstractC7839p1
    /* JADX INFO: renamed from: h */
    public AbstractC7842q1 mo32145h() {
        return this.f29582f;
    }

    public int hashCode() {
        return ((((((((((((((((((this.f29577a.hashCode() ^ 1000003) * 1000003) ^ this.f29578b) * 1000003) ^ this.f29579c.hashCode()) * 1000003) ^ this.f29580d.hashCode()) * 1000003) ^ this.f29581e) * 1000003) ^ this.f29582f.hashCode()) * 1000003) ^ this.f29583g) * 1000003) ^ this.f29584h) * 1000003) ^ this.f29585i) * 1000003) ^ this.f29586j;
    }

    @Override // p283m1.AbstractC7839p1
    /* JADX INFO: renamed from: i */
    public int mo32146i() {
        return this.f29584h;
    }

    @Override // p283m1.AbstractC7839p1
    /* JADX INFO: renamed from: j */
    public int mo32147j() {
        return this.f29585i;
    }

    @Override // p283m1.AbstractC7839p1
    /* JADX INFO: renamed from: k */
    public int mo32148k() {
        return this.f29578b;
    }

    @Override // p283m1.AbstractC7839p1
    /* JADX INFO: renamed from: l */
    public Size mo32149l() {
        return this.f29580d;
    }

    @Override // p283m1.AbstractC7839p1
    /* JADX INFO: renamed from: m */
    public AbstractC7839p1.a mo32150m() {
        return new b(this);
    }

    public String toString() {
        return "VideoEncoderConfig{mimeType=" + this.f29577a + ", profile=" + this.f29578b + ", inputTimebase=" + this.f29579c + ", resolution=" + this.f29580d + ", colorFormat=" + this.f29581e + ", dataSpace=" + this.f29582f + ", captureFrameRate=" + this.f29583g + ", encodeFrameRate=" + this.f29584h + ", IFrameInterval=" + this.f29585i + ", bitrate=" + this.f29586j + "}";
    }

    public C7801d(String str, int i10, EnumC8444a4 enumC8444a4, Size size, int i11, AbstractC7842q1 abstractC7842q1, int i12, int i13, int i14, int i15) {
        this.f29577a = str;
        this.f29578b = i10;
        this.f29579c = enumC8444a4;
        this.f29580d = size;
        this.f29581e = i11;
        this.f29582f = abstractC7842q1;
        this.f29583g = i12;
        this.f29584h = i13;
        this.f29585i = i14;
        this.f29586j = i15;
    }
}
