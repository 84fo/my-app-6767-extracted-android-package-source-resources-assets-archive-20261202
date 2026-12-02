package p118f1;

import android.util.Range;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: f1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4778c extends AbstractC4770a {

    /* JADX INFO: renamed from: d */
    public final Range<Integer> f19136d;

    /* JADX INFO: renamed from: e */
    public final int f19137e;

    /* JADX INFO: renamed from: f */
    public final int f19138f;

    /* JADX INFO: renamed from: g */
    public final Range<Integer> f19139g;

    /* JADX INFO: renamed from: h */
    public final int f19140h;

    /* JADX INFO: renamed from: f1.c$b */
    public static final class b extends AbstractC4770a.a {

        /* JADX INFO: renamed from: a */
        public Range<Integer> f19141a;

        /* JADX INFO: renamed from: b */
        public Integer f19142b;

        /* JADX INFO: renamed from: c */
        public Integer f19143c;

        /* JADX INFO: renamed from: d */
        public Range<Integer> f19144d;

        /* JADX INFO: renamed from: e */
        public Integer f19145e;

        @Override // p118f1.AbstractC4770a.a
        /* JADX INFO: renamed from: a */
        public AbstractC4770a mo22623a() {
            Range<Integer> range = this.f19141a;
            String str = BuildConfig.FLAVOR;
            if (range == null) {
                str = BuildConfig.FLAVOR + " bitrate";
            }
            if (this.f19142b == null) {
                str = str + " sourceFormat";
            }
            if (this.f19143c == null) {
                str = str + " source";
            }
            if (this.f19144d == null) {
                str = str + " sampleRate";
            }
            if (this.f19145e == null) {
                str = str + " channelCount";
            }
            if (str.isEmpty()) {
                return new C4778c(this.f19141a, this.f19142b.intValue(), this.f19143c.intValue(), this.f19144d, this.f19145e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p118f1.AbstractC4770a.a
        /* JADX INFO: renamed from: b */
        public AbstractC4770a.a mo22624b(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null bitrate");
            }
            this.f19141a = range;
            return this;
        }

        @Override // p118f1.AbstractC4770a.a
        /* JADX INFO: renamed from: c */
        public AbstractC4770a.a mo22625c(int i10) {
            this.f19145e = Integer.valueOf(i10);
            return this;
        }

        @Override // p118f1.AbstractC4770a.a
        /* JADX INFO: renamed from: d */
        public AbstractC4770a.a mo22626d(Range<Integer> range) {
            if (range == null) {
                throw new NullPointerException("Null sampleRate");
            }
            this.f19144d = range;
            return this;
        }

        @Override // p118f1.AbstractC4770a.a
        /* JADX INFO: renamed from: e */
        public AbstractC4770a.a mo22627e(int i10) {
            this.f19143c = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public AbstractC4770a.a m22660f(int i10) {
            this.f19142b = Integer.valueOf(i10);
            return this;
        }
    }

    @Override // p118f1.AbstractC4770a
    /* JADX INFO: renamed from: b */
    public Range<Integer> mo22618b() {
        return this.f19136d;
    }

    @Override // p118f1.AbstractC4770a
    /* JADX INFO: renamed from: c */
    public int mo22619c() {
        return this.f19140h;
    }

    @Override // p118f1.AbstractC4770a
    /* JADX INFO: renamed from: d */
    public Range<Integer> mo22620d() {
        return this.f19139g;
    }

    @Override // p118f1.AbstractC4770a
    /* JADX INFO: renamed from: e */
    public int mo22621e() {
        return this.f19138f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4770a) {
            AbstractC4770a abstractC4770a = (AbstractC4770a) obj;
            if (this.f19136d.equals(abstractC4770a.mo22618b()) && this.f19137e == abstractC4770a.mo22622f() && this.f19138f == abstractC4770a.mo22621e() && this.f19139g.equals(abstractC4770a.mo22620d()) && this.f19140h == abstractC4770a.mo22619c()) {
                return true;
            }
        }
        return false;
    }

    @Override // p118f1.AbstractC4770a
    /* JADX INFO: renamed from: f */
    public int mo22622f() {
        return this.f19137e;
    }

    public int hashCode() {
        return ((((((((this.f19136d.hashCode() ^ 1000003) * 1000003) ^ this.f19137e) * 1000003) ^ this.f19138f) * 1000003) ^ this.f19139g.hashCode()) * 1000003) ^ this.f19140h;
    }

    public String toString() {
        return "AudioSpec{bitrate=" + this.f19136d + ", sourceFormat=" + this.f19137e + ", source=" + this.f19138f + ", sampleRate=" + this.f19139g + ", channelCount=" + this.f19140h + "}";
    }

    public C4778c(Range<Integer> range, int i10, int i11, Range<Integer> range2, int i12) {
        this.f19136d = range;
        this.f19137e = i10;
        this.f19138f = i11;
        this.f19139g = range2;
        this.f19140h = i12;
    }
}
