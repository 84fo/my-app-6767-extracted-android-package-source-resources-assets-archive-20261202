package p185i1;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: i1.u */
/* JADX INFO: loaded from: classes.dex */
public final class C6403u extends AbstractC6378a {

    /* JADX INFO: renamed from: b */
    public final int f24800b;

    /* JADX INFO: renamed from: c */
    public final int f24801c;

    /* JADX INFO: renamed from: d */
    public final int f24802d;

    /* JADX INFO: renamed from: e */
    public final int f24803e;

    /* JADX INFO: renamed from: f */
    public final int f24804f;

    /* JADX INFO: renamed from: i1.u$b */
    public static final class b extends AbstractC6378a.a {

        /* JADX INFO: renamed from: a */
        public Integer f24805a;

        /* JADX INFO: renamed from: b */
        public Integer f24806b;

        /* JADX INFO: renamed from: c */
        public Integer f24807c;

        /* JADX INFO: renamed from: d */
        public Integer f24808d;

        /* JADX INFO: renamed from: e */
        public Integer f24809e;

        @Override // p185i1.AbstractC6378a.a
        /* JADX INFO: renamed from: a */
        public AbstractC6378a mo27401a() {
            Integer num = this.f24805a;
            String str = BuildConfig.FLAVOR;
            if (num == null) {
                str = BuildConfig.FLAVOR + " audioSource";
            }
            if (this.f24806b == null) {
                str = str + " captureSampleRate";
            }
            if (this.f24807c == null) {
                str = str + " encodeSampleRate";
            }
            if (this.f24808d == null) {
                str = str + " channelCount";
            }
            if (this.f24809e == null) {
                str = str + " audioFormat";
            }
            if (str.isEmpty()) {
                return new C6403u(this.f24805a.intValue(), this.f24806b.intValue(), this.f24807c.intValue(), this.f24808d.intValue(), this.f24809e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p185i1.AbstractC6378a.a
        /* JADX INFO: renamed from: c */
        public AbstractC6378a.a mo27403c(int i10) {
            this.f24809e = Integer.valueOf(i10);
            return this;
        }

        @Override // p185i1.AbstractC6378a.a
        /* JADX INFO: renamed from: d */
        public AbstractC6378a.a mo27404d(int i10) {
            this.f24805a = Integer.valueOf(i10);
            return this;
        }

        @Override // p185i1.AbstractC6378a.a
        /* JADX INFO: renamed from: e */
        public AbstractC6378a.a mo27405e(int i10) {
            this.f24806b = Integer.valueOf(i10);
            return this;
        }

        @Override // p185i1.AbstractC6378a.a
        /* JADX INFO: renamed from: f */
        public AbstractC6378a.a mo27406f(int i10) {
            this.f24808d = Integer.valueOf(i10);
            return this;
        }

        @Override // p185i1.AbstractC6378a.a
        /* JADX INFO: renamed from: g */
        public AbstractC6378a.a mo27407g(int i10) {
            this.f24807c = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // p185i1.AbstractC6378a
    /* JADX INFO: renamed from: b */
    public int mo27395b() {
        return this.f24804f;
    }

    @Override // p185i1.AbstractC6378a
    /* JADX INFO: renamed from: c */
    public int mo27396c() {
        return this.f24800b;
    }

    @Override // p185i1.AbstractC6378a
    /* JADX INFO: renamed from: e */
    public int mo27398e() {
        return this.f24801c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC6378a) {
            AbstractC6378a abstractC6378a = (AbstractC6378a) obj;
            if (this.f24800b == abstractC6378a.mo27396c() && this.f24801c == abstractC6378a.mo27398e() && this.f24802d == abstractC6378a.mo27400g() && this.f24803e == abstractC6378a.mo27399f() && this.f24804f == abstractC6378a.mo27395b()) {
                return true;
            }
        }
        return false;
    }

    @Override // p185i1.AbstractC6378a
    /* JADX INFO: renamed from: f */
    public int mo27399f() {
        return this.f24803e;
    }

    @Override // p185i1.AbstractC6378a
    /* JADX INFO: renamed from: g */
    public int mo27400g() {
        return this.f24802d;
    }

    public int hashCode() {
        return ((((((((this.f24800b ^ 1000003) * 1000003) ^ this.f24801c) * 1000003) ^ this.f24802d) * 1000003) ^ this.f24803e) * 1000003) ^ this.f24804f;
    }

    public String toString() {
        return "AudioSettings{audioSource=" + this.f24800b + ", captureSampleRate=" + this.f24801c + ", encodeSampleRate=" + this.f24802d + ", channelCount=" + this.f24803e + ", audioFormat=" + this.f24804f + "}";
    }

    public C6403u(int i10, int i11, int i12, int i13, int i14) {
        this.f24800b = i10;
        this.f24801c = i11;
        this.f24802d = i12;
        this.f24803e = i13;
        this.f24804f = i14;
    }
}
