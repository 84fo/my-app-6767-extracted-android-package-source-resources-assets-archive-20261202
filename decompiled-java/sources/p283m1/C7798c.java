package p283m1;

import com.github.luben.zstd.BuildConfig;
import p297n0.EnumC8444a4;

/* JADX INFO: renamed from: m1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7798c extends AbstractC7792a {

    /* JADX INFO: renamed from: a */
    public final String f29560a;

    /* JADX INFO: renamed from: b */
    public final int f29561b;

    /* JADX INFO: renamed from: c */
    public final EnumC8444a4 f29562c;

    /* JADX INFO: renamed from: d */
    public final int f29563d;

    /* JADX INFO: renamed from: e */
    public final int f29564e;

    /* JADX INFO: renamed from: f */
    public final int f29565f;

    /* JADX INFO: renamed from: g */
    public final int f29566g;

    /* JADX INFO: renamed from: m1.c$b */
    public static final class b extends AbstractC7792a.a {

        /* JADX INFO: renamed from: a */
        public String f29567a;

        /* JADX INFO: renamed from: b */
        public Integer f29568b;

        /* JADX INFO: renamed from: c */
        public EnumC8444a4 f29569c;

        /* JADX INFO: renamed from: d */
        public Integer f29570d;

        /* JADX INFO: renamed from: e */
        public Integer f29571e;

        /* JADX INFO: renamed from: f */
        public Integer f29572f;

        /* JADX INFO: renamed from: g */
        public Integer f29573g;

        @Override // p283m1.AbstractC7792a.a
        /* JADX INFO: renamed from: a */
        public AbstractC7792a mo32133a() {
            String str = this.f29567a;
            String str2 = BuildConfig.FLAVOR;
            if (str == null) {
                str2 = BuildConfig.FLAVOR + " mimeType";
            }
            if (this.f29568b == null) {
                str2 = str2 + " profile";
            }
            if (this.f29569c == null) {
                str2 = str2 + " inputTimebase";
            }
            if (this.f29570d == null) {
                str2 = str2 + " bitrate";
            }
            if (this.f29571e == null) {
                str2 = str2 + " captureSampleRate";
            }
            if (this.f29572f == null) {
                str2 = str2 + " encodeSampleRate";
            }
            if (this.f29573g == null) {
                str2 = str2 + " channelCount";
            }
            if (str2.isEmpty()) {
                return new C7798c(this.f29567a, this.f29568b.intValue(), this.f29569c, this.f29570d.intValue(), this.f29571e.intValue(), this.f29572f.intValue(), this.f29573g.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // p283m1.AbstractC7792a.a
        /* JADX INFO: renamed from: c */
        public AbstractC7792a.a mo32135c(int i10) {
            this.f29570d = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7792a.a
        /* JADX INFO: renamed from: d */
        public AbstractC7792a.a mo32136d(int i10) {
            this.f29571e = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7792a.a
        /* JADX INFO: renamed from: e */
        public AbstractC7792a.a mo32137e(int i10) {
            this.f29573g = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7792a.a
        /* JADX INFO: renamed from: f */
        public AbstractC7792a.a mo32138f(int i10) {
            this.f29572f = Integer.valueOf(i10);
            return this;
        }

        @Override // p283m1.AbstractC7792a.a
        /* JADX INFO: renamed from: g */
        public AbstractC7792a.a mo32139g(EnumC8444a4 enumC8444a4) {
            if (enumC8444a4 == null) {
                throw new NullPointerException("Null inputTimebase");
            }
            this.f29569c = enumC8444a4;
            return this;
        }

        @Override // p283m1.AbstractC7792a.a
        /* JADX INFO: renamed from: h */
        public AbstractC7792a.a mo32140h(String str) {
            if (str == null) {
                throw new NullPointerException("Null mimeType");
            }
            this.f29567a = str;
            return this;
        }

        @Override // p283m1.AbstractC7792a.a
        /* JADX INFO: renamed from: i */
        public AbstractC7792a.a mo32141i(int i10) {
            this.f29568b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // p283m1.AbstractC7792a, p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: b */
    public String mo32126b() {
        return this.f29560a;
    }

    @Override // p283m1.AbstractC7792a, p283m1.InterfaceC7831n
    /* JADX INFO: renamed from: c */
    public EnumC8444a4 mo32127c() {
        return this.f29562c;
    }

    @Override // p283m1.AbstractC7792a
    /* JADX INFO: renamed from: e */
    public int mo32128e() {
        return this.f29563d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC7792a) {
            AbstractC7792a abstractC7792a = (AbstractC7792a) obj;
            if (this.f29560a.equals(abstractC7792a.mo32126b()) && this.f29561b == abstractC7792a.mo32132i() && this.f29562c.equals(abstractC7792a.mo32127c()) && this.f29563d == abstractC7792a.mo32128e() && this.f29564e == abstractC7792a.mo32129f() && this.f29565f == abstractC7792a.mo32131h() && this.f29566g == abstractC7792a.mo32130g()) {
                return true;
            }
        }
        return false;
    }

    @Override // p283m1.AbstractC7792a
    /* JADX INFO: renamed from: f */
    public int mo32129f() {
        return this.f29564e;
    }

    @Override // p283m1.AbstractC7792a
    /* JADX INFO: renamed from: g */
    public int mo32130g() {
        return this.f29566g;
    }

    @Override // p283m1.AbstractC7792a
    /* JADX INFO: renamed from: h */
    public int mo32131h() {
        return this.f29565f;
    }

    public int hashCode() {
        return ((((((((((((this.f29560a.hashCode() ^ 1000003) * 1000003) ^ this.f29561b) * 1000003) ^ this.f29562c.hashCode()) * 1000003) ^ this.f29563d) * 1000003) ^ this.f29564e) * 1000003) ^ this.f29565f) * 1000003) ^ this.f29566g;
    }

    @Override // p283m1.AbstractC7792a
    /* JADX INFO: renamed from: i */
    public int mo32132i() {
        return this.f29561b;
    }

    public String toString() {
        return "AudioEncoderConfig{mimeType=" + this.f29560a + ", profile=" + this.f29561b + ", inputTimebase=" + this.f29562c + ", bitrate=" + this.f29563d + ", captureSampleRate=" + this.f29564e + ", encodeSampleRate=" + this.f29565f + ", channelCount=" + this.f29566g + "}";
    }

    public C7798c(String str, int i10, EnumC8444a4 enumC8444a4, int i11, int i12, int i13, int i14) {
        this.f29560a = str;
        this.f29561b = i10;
        this.f29562c = enumC8444a4;
        this.f29563d = i11;
        this.f29564e = i12;
        this.f29565f = i13;
        this.f29566g = i14;
    }
}
