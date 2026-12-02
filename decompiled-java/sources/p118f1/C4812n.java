package p118f1;

import android.util.Range;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: f1.n */
/* JADX INFO: loaded from: classes.dex */
public final class C4812n extends AbstractC4781c2 {

    /* JADX INFO: renamed from: c */
    public final C4771a0 f19234c;

    /* JADX INFO: renamed from: d */
    public final int f19235d;

    /* JADX INFO: renamed from: e */
    public final Range<Integer> f19236e;

    /* JADX INFO: renamed from: f */
    public final int f19237f;

    /* JADX INFO: renamed from: f1.n$b */
    public static final class b extends AbstractC4781c2.a {

        /* JADX INFO: renamed from: a */
        public C4771a0 f19238a;

        /* JADX INFO: renamed from: b */
        public Integer f19239b;

        /* JADX INFO: renamed from: c */
        public Range<Integer> f19240c;

        /* JADX INFO: renamed from: d */
        public Integer f19241d;

        @Override // p118f1.AbstractC4781c2.a
        /* JADX INFO: renamed from: a */
        public AbstractC4781c2 mo22667a() {
            C4771a0 c4771a0 = this.f19238a;
            String str = BuildConfig.FLAVOR;
            if (c4771a0 == null) {
                str = BuildConfig.FLAVOR + " qualitySelector";
            }
            if (this.f19239b == null) {
                str = str + " encodeFrameRate";
            }
            if (this.f19240c == null) {
                str = str + " bitrate";
            }
            if (this.f19241d == null) {
                str = str + " aspectRatio";
            }
            if (str.isEmpty()) {
                return new C4812n(this.f19238a, this.f19239b.intValue(), this.f19240c, this.f19241d.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p118f1.AbstractC4781c2.a
        /* JADX INFO: renamed from: b */
        public AbstractC4781c2.a mo22668b(int i10) {
            this.f19241d = Integer.valueOf(i10);
            return this;
        }

        @Override // p118f1.AbstractC4781c2.a
        /* JADX INFO: renamed from: c */
        public AbstractC4781c2.a mo22669c(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f19240c = range;
            return this;
        }

        @Override // p118f1.AbstractC4781c2.a
        /* JADX INFO: renamed from: d */
        public AbstractC4781c2.a mo22670d(int i10) {
            this.f19239b = Integer.valueOf(i10);
            return this;
        }

        @Override // p118f1.AbstractC4781c2.a
        /* JADX INFO: renamed from: e */
        public AbstractC4781c2.a mo22671e(C4771a0 c4771a0) {
            if (c4771a0 == null) {
                throw new NullPointerException("Null qualitySelector");
            }
            this.f19238a = c4771a0;
            return this;
        }

        public b() {
        }

        public b(AbstractC4781c2 abstractC4781c2) {
            this.f19238a = abstractC4781c2.mo22665e();
            this.f19239b = Integer.valueOf(abstractC4781c2.mo22664d());
            this.f19240c = abstractC4781c2.mo22663c();
            this.f19241d = Integer.valueOf(abstractC4781c2.mo22662b());
        }
    }

    @Override // p118f1.AbstractC4781c2
    /* JADX INFO: renamed from: b */
    public int mo22662b() {
        return this.f19237f;
    }

    @Override // p118f1.AbstractC4781c2
    /* JADX INFO: renamed from: c */
    public Range<Integer> mo22663c() {
        return this.f19236e;
    }

    @Override // p118f1.AbstractC4781c2
    /* JADX INFO: renamed from: d */
    public int mo22664d() {
        return this.f19235d;
    }

    @Override // p118f1.AbstractC4781c2
    /* JADX INFO: renamed from: e */
    public C4771a0 mo22665e() {
        return this.f19234c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4781c2) {
            AbstractC4781c2 abstractC4781c2 = (AbstractC4781c2) obj;
            if (this.f19234c.equals(abstractC4781c2.mo22665e()) && this.f19235d == abstractC4781c2.mo22664d() && this.f19236e.equals(abstractC4781c2.mo22663c()) && this.f19237f == abstractC4781c2.mo22662b()) {
                return true;
            }
        }
        return false;
    }

    @Override // p118f1.AbstractC4781c2
    /* JADX INFO: renamed from: f */
    public AbstractC4781c2.a mo22666f() {
        return new b(this);
    }

    public int hashCode() {
        return ((((((this.f19234c.hashCode() ^ 1000003) * 1000003) ^ this.f19235d) * 1000003) ^ this.f19236e.hashCode()) * 1000003) ^ this.f19237f;
    }

    public String toString() {
        return "VideoSpec{qualitySelector=" + this.f19234c + ", encodeFrameRate=" + this.f19235d + ", bitrate=" + this.f19236e + ", aspectRatio=" + this.f19237f + "}";
    }

    public C4812n(C4771a0 c4771a0, int i10, Range<Integer> range, int i11) {
        this.f19234c = c4771a0;
        this.f19235d = i10;
        this.f19236e = range;
        this.f19237f = i11;
    }
}
