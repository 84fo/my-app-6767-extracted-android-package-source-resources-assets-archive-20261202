package p118f1;

import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: f1.g */
/* JADX INFO: loaded from: classes.dex */
public final class C4791g extends AbstractC4827s {

    /* JADX INFO: renamed from: a */
    public final AbstractC4781c2 f19185a;

    /* JADX INFO: renamed from: b */
    public final AbstractC4770a f19186b;

    /* JADX INFO: renamed from: c */
    public final int f19187c;

    /* JADX INFO: renamed from: f1.g$b */
    public static final class b extends AbstractC4827s.a {

        /* JADX INFO: renamed from: a */
        public AbstractC4781c2 f19188a;

        /* JADX INFO: renamed from: b */
        public AbstractC4770a f19189b;

        /* JADX INFO: renamed from: c */
        public Integer f19190c;

        @Override // p118f1.AbstractC4827s.a
        /* JADX INFO: renamed from: a */
        public AbstractC4827s mo22707a() {
            AbstractC4781c2 abstractC4781c2 = this.f19188a;
            String str = BuildConfig.FLAVOR;
            if (abstractC4781c2 == null) {
                str = BuildConfig.FLAVOR + " videoSpec";
            }
            if (this.f19189b == null) {
                str = str + " audioSpec";
            }
            if (this.f19190c == null) {
                str = str + " outputFormat";
            }
            if (str.isEmpty()) {
                return new C4791g(this.f19188a, this.f19189b, this.f19190c.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p118f1.AbstractC4827s.a
        /* JADX INFO: renamed from: c */
        public AbstractC4781c2 mo22708c() {
            AbstractC4781c2 abstractC4781c2 = this.f19188a;
            if (abstractC4781c2 != null) {
                return abstractC4781c2;
            }
            throw new IllegalStateException("Property \"videoSpec\" has not been set");
        }

        @Override // p118f1.AbstractC4827s.a
        /* JADX INFO: renamed from: d */
        public AbstractC4827s.a mo22709d(AbstractC4770a abstractC4770a) {
            if (abstractC4770a == null) {
                throw new NullPointerException("Null audioSpec");
            }
            this.f19189b = abstractC4770a;
            return this;
        }

        @Override // p118f1.AbstractC4827s.a
        /* JADX INFO: renamed from: e */
        public AbstractC4827s.a mo22710e(int i10) {
            this.f19190c = Integer.valueOf(i10);
            return this;
        }

        @Override // p118f1.AbstractC4827s.a
        /* JADX INFO: renamed from: f */
        public AbstractC4827s.a mo22711f(AbstractC4781c2 abstractC4781c2) {
            if (abstractC4781c2 == null) {
                throw new NullPointerException("Null videoSpec");
            }
            this.f19188a = abstractC4781c2;
            return this;
        }

        public b() {
        }

        public b(AbstractC4827s abstractC4827s) {
            this.f19188a = abstractC4827s.mo22705d();
            this.f19189b = abstractC4827s.mo22703b();
            this.f19190c = Integer.valueOf(abstractC4827s.mo22704c());
        }
    }

    @Override // p118f1.AbstractC4827s
    /* JADX INFO: renamed from: b */
    public AbstractC4770a mo22703b() {
        return this.f19186b;
    }

    @Override // p118f1.AbstractC4827s
    /* JADX INFO: renamed from: c */
    public int mo22704c() {
        return this.f19187c;
    }

    @Override // p118f1.AbstractC4827s
    /* JADX INFO: renamed from: d */
    public AbstractC4781c2 mo22705d() {
        return this.f19185a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4827s) {
            AbstractC4827s abstractC4827s = (AbstractC4827s) obj;
            if (this.f19185a.equals(abstractC4827s.mo22705d()) && this.f19186b.equals(abstractC4827s.mo22703b()) && this.f19187c == abstractC4827s.mo22704c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f19185a.hashCode() ^ 1000003) * 1000003) ^ this.f19186b.hashCode()) * 1000003) ^ this.f19187c;
    }

    @Override // p118f1.AbstractC4827s
    /* JADX INFO: renamed from: i */
    public AbstractC4827s.a mo22706i() {
        return new b(this);
    }

    public String toString() {
        return "MediaSpec{videoSpec=" + this.f19185a + ", audioSpec=" + this.f19186b + ", outputFormat=" + this.f19187c + "}";
    }

    public C4791g(AbstractC4781c2 abstractC4781c2, AbstractC4770a abstractC4770a, int i10) {
        this.f19185a = abstractC4781c2;
        this.f19186b = abstractC4770a;
        this.f19187c = i10;
    }
}
