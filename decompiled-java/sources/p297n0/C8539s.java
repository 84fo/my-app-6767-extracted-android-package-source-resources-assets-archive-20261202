package p297n0;

import android.util.Range;
import android.util.Size;
import com.github.luben.zstd.BuildConfig;
import p144g0.C5526k0;

/* JADX INFO: renamed from: n0.s */
/* JADX INFO: loaded from: classes.dex */
public final class C8539s extends AbstractC8548t3 {

    /* JADX INFO: renamed from: b */
    public final Size f32620b;

    /* JADX INFO: renamed from: c */
    public final Size f32621c;

    /* JADX INFO: renamed from: d */
    public final C5526k0 f32622d;

    /* JADX INFO: renamed from: e */
    public final int f32623e;

    /* JADX INFO: renamed from: f */
    public final Range<Integer> f32624f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC8516n1 f32625g;

    /* JADX INFO: renamed from: h */
    public final boolean f32626h;

    /* JADX INFO: renamed from: n0.s$b */
    public static final class b extends AbstractC8548t3.a {

        /* JADX INFO: renamed from: a */
        public Size f32627a;

        /* JADX INFO: renamed from: b */
        public Size f32628b;

        /* JADX INFO: renamed from: c */
        public C5526k0 f32629c;

        /* JADX INFO: renamed from: d */
        public Integer f32630d;

        /* JADX INFO: renamed from: e */
        public Range<Integer> f32631e;

        /* JADX INFO: renamed from: f */
        public InterfaceC8516n1 f32632f;

        /* JADX INFO: renamed from: g */
        public Boolean f32633g;

        @Override // p297n0.AbstractC8548t3.a
        /* JADX INFO: renamed from: a */
        public AbstractC8548t3 mo35113a() {
            Size size = this.f32627a;
            String str = BuildConfig.FLAVOR;
            if (size == null) {
                str = BuildConfig.FLAVOR + " resolution";
            }
            if (this.f32628b == null) {
                str = str + " originalConfiguredResolution";
            }
            if (this.f32629c == null) {
                str = str + " dynamicRange";
            }
            if (this.f32630d == null) {
                str = str + " sessionType";
            }
            if (this.f32631e == null) {
                str = str + " expectedFrameRateRange";
            }
            if (this.f32633g == null) {
                str = str + " zslDisabled";
            }
            if (str.isEmpty()) {
                return new C8539s(this.f32627a, this.f32628b, this.f32629c, this.f32630d.intValue(), this.f32631e, this.f32632f, this.f32633g.booleanValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p297n0.AbstractC8548t3.a
        /* JADX INFO: renamed from: b */
        public AbstractC8548t3.a mo35114b(C5526k0 c5526k0) {
            if (c5526k0 == null) {
                throw new NullPointerException("Null dynamicRange");
            }
            this.f32629c = c5526k0;
            return this;
        }

        @Override // p297n0.AbstractC8548t3.a
        /* JADX INFO: renamed from: c */
        public AbstractC8548t3.a mo35115c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null expectedFrameRateRange");
            }
            this.f32631e = range;
            return this;
        }

        @Override // p297n0.AbstractC8548t3.a
        /* JADX INFO: renamed from: d */
        public AbstractC8548t3.a mo35116d(InterfaceC8516n1 interfaceC8516n1) {
            this.f32632f = interfaceC8516n1;
            return this;
        }

        @Override // p297n0.AbstractC8548t3.a
        /* JADX INFO: renamed from: e */
        public AbstractC8548t3.a mo35117e(Size size) {
            if (size == null) {
                throw new NullPointerException("Null originalConfiguredResolution");
            }
            this.f32628b = size;
            return this;
        }

        @Override // p297n0.AbstractC8548t3.a
        /* JADX INFO: renamed from: f */
        public AbstractC8548t3.a mo35118f(Size size) {
            if (size == null) {
                throw new NullPointerException("Null resolution");
            }
            this.f32627a = size;
            return this;
        }

        @Override // p297n0.AbstractC8548t3.a
        /* JADX INFO: renamed from: g */
        public AbstractC8548t3.a mo35119g(int i10) {
            this.f32630d = Integer.valueOf(i10);
            return this;
        }

        @Override // p297n0.AbstractC8548t3.a
        /* JADX INFO: renamed from: h */
        public AbstractC8548t3.a mo35120h(boolean z10) {
            this.f32633g = Boolean.valueOf(z10);
            return this;
        }

        public b() {
        }

        public b(AbstractC8548t3 abstractC8548t3) {
            this.f32627a = abstractC8548t3.mo35109f();
            this.f32628b = abstractC8548t3.mo35108e();
            this.f32629c = abstractC8548t3.mo35105b();
            this.f32630d = Integer.valueOf(abstractC8548t3.mo35110g());
            this.f32631e = abstractC8548t3.mo35106c();
            this.f32632f = abstractC8548t3.mo35107d();
            this.f32633g = Boolean.valueOf(abstractC8548t3.mo35111h());
        }
    }

    @Override // p297n0.AbstractC8548t3
    /* JADX INFO: renamed from: b */
    public C5526k0 mo35105b() {
        return this.f32622d;
    }

    @Override // p297n0.AbstractC8548t3
    /* JADX INFO: renamed from: c */
    public Range<Integer> mo35106c() {
        return this.f32624f;
    }

    @Override // p297n0.AbstractC8548t3
    /* JADX INFO: renamed from: d */
    public InterfaceC8516n1 mo35107d() {
        return this.f32625g;
    }

    @Override // p297n0.AbstractC8548t3
    /* JADX INFO: renamed from: e */
    public Size mo35108e() {
        return this.f32621c;
    }

    public boolean equals(Object obj) {
        InterfaceC8516n1 interfaceC8516n1;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC8548t3) {
            AbstractC8548t3 abstractC8548t3 = (AbstractC8548t3) obj;
            if (this.f32620b.equals(abstractC8548t3.mo35109f()) && this.f32621c.equals(abstractC8548t3.mo35108e()) && this.f32622d.equals(abstractC8548t3.mo35105b()) && this.f32623e == abstractC8548t3.mo35110g() && this.f32624f.equals(abstractC8548t3.mo35106c()) && ((interfaceC8516n1 = this.f32625g) != null ? interfaceC8516n1.equals(abstractC8548t3.mo35107d()) : abstractC8548t3.mo35107d() == null) && this.f32626h == abstractC8548t3.mo35111h()) {
                return true;
            }
        }
        return false;
    }

    @Override // p297n0.AbstractC8548t3
    /* JADX INFO: renamed from: f */
    public Size mo35109f() {
        return this.f32620b;
    }

    @Override // p297n0.AbstractC8548t3
    /* JADX INFO: renamed from: g */
    public int mo35110g() {
        return this.f32623e;
    }

    @Override // p297n0.AbstractC8548t3
    /* JADX INFO: renamed from: h */
    public boolean mo35111h() {
        return this.f32626h;
    }

    public int hashCode() {
        int iHashCode = (((((((((this.f32620b.hashCode() ^ 1000003) * 1000003) ^ this.f32621c.hashCode()) * 1000003) ^ this.f32622d.hashCode()) * 1000003) ^ this.f32623e) * 1000003) ^ this.f32624f.hashCode()) * 1000003;
        InterfaceC8516n1 interfaceC8516n1 = this.f32625g;
        return ((iHashCode ^ (interfaceC8516n1 == null ? 0 : interfaceC8516n1.hashCode())) * 1000003) ^ (this.f32626h ? 1231 : 1237);
    }

    @Override // p297n0.AbstractC8548t3
    /* JADX INFO: renamed from: i */
    public AbstractC8548t3.a mo35112i() {
        return new b(this);
    }

    public String toString() {
        return "StreamSpec{resolution=" + this.f32620b + ", originalConfiguredResolution=" + this.f32621c + ", dynamicRange=" + this.f32622d + ", sessionType=" + this.f32623e + ", expectedFrameRateRange=" + this.f32624f + ", implementationOptions=" + this.f32625g + ", zslDisabled=" + this.f32626h + "}";
    }

    public C8539s(Size size, Size size2, C5526k0 c5526k0, int i10, Range<Integer> range, InterfaceC8516n1 interfaceC8516n1, boolean z10) {
        this.f32620b = size;
        this.f32621c = size2;
        this.f32622d = c5526k0;
        this.f32623e = i10;
        this.f32624f = range;
        this.f32625g = interfaceC8516n1;
        this.f32626h = z10;
    }
}
