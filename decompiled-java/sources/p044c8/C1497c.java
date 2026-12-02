package p044c8;

import com.github.luben.zstd.BuildConfig;
import p615z7.AbstractC13746d;
import p615z7.C13745c;
import p615z7.InterfaceC13749g;

/* JADX INFO: renamed from: c8.c */
/* JADX INFO: loaded from: classes.dex */
public final class C1497c extends AbstractC1508n {

    /* JADX INFO: renamed from: a */
    public final AbstractC1509o f6352a;

    /* JADX INFO: renamed from: b */
    public final String f6353b;

    /* JADX INFO: renamed from: c */
    public final AbstractC13746d<?> f6354c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC13749g<?, byte[]> f6355d;

    /* JADX INFO: renamed from: e */
    public final C13745c f6356e;

    /* JADX INFO: renamed from: c8.c$b */
    public static final class b extends AbstractC1508n.a {

        /* JADX INFO: renamed from: a */
        public AbstractC1509o f6357a;

        /* JADX INFO: renamed from: b */
        public String f6358b;

        /* JADX INFO: renamed from: c */
        public AbstractC13746d<?> f6359c;

        /* JADX INFO: renamed from: d */
        public InterfaceC13749g<?, byte[]> f6360d;

        /* JADX INFO: renamed from: e */
        public C13745c f6361e;

        @Override // p044c8.AbstractC1508n.a
        /* JADX INFO: renamed from: a */
        public AbstractC1508n mo8180a() {
            AbstractC1509o abstractC1509o = this.f6357a;
            String str = BuildConfig.FLAVOR;
            if (abstractC1509o == null) {
                str = BuildConfig.FLAVOR + " transportContext";
            }
            if (this.f6358b == null) {
                str = str + " transportName";
            }
            if (this.f6359c == null) {
                str = str + " event";
            }
            if (this.f6360d == null) {
                str = str + " transformer";
            }
            if (this.f6361e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new C1497c(this.f6357a, this.f6358b, this.f6359c, this.f6360d, this.f6361e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p044c8.AbstractC1508n.a
        /* JADX INFO: renamed from: b */
        public AbstractC1508n.a mo8181b(C13745c c13745c) {
            if (c13745c == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f6361e = c13745c;
            return this;
        }

        @Override // p044c8.AbstractC1508n.a
        /* JADX INFO: renamed from: c */
        public AbstractC1508n.a mo8182c(AbstractC13746d<?> abstractC13746d) {
            if (abstractC13746d == null) {
                throw new NullPointerException("Null event");
            }
            this.f6359c = abstractC13746d;
            return this;
        }

        @Override // p044c8.AbstractC1508n.a
        /* JADX INFO: renamed from: d */
        public AbstractC1508n.a mo8183d(InterfaceC13749g<?, byte[]> interfaceC13749g) {
            if (interfaceC13749g == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f6360d = interfaceC13749g;
            return this;
        }

        @Override // p044c8.AbstractC1508n.a
        /* JADX INFO: renamed from: e */
        public AbstractC1508n.a mo8184e(AbstractC1509o abstractC1509o) {
            if (abstractC1509o == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f6357a = abstractC1509o;
            return this;
        }

        @Override // p044c8.AbstractC1508n.a
        /* JADX INFO: renamed from: f */
        public AbstractC1508n.a mo8185f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f6358b = str;
            return this;
        }
    }

    @Override // p044c8.AbstractC1508n
    /* JADX INFO: renamed from: b */
    public C13745c mo8175b() {
        return this.f6356e;
    }

    @Override // p044c8.AbstractC1508n
    /* JADX INFO: renamed from: c */
    public AbstractC13746d<?> mo8176c() {
        return this.f6354c;
    }

    @Override // p044c8.AbstractC1508n
    /* JADX INFO: renamed from: e */
    public InterfaceC13749g<?, byte[]> mo8177e() {
        return this.f6355d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1508n) {
            AbstractC1508n abstractC1508n = (AbstractC1508n) obj;
            if (this.f6352a.equals(abstractC1508n.mo8178f()) && this.f6353b.equals(abstractC1508n.mo8179g()) && this.f6354c.equals(abstractC1508n.mo8176c()) && this.f6355d.equals(abstractC1508n.mo8177e()) && this.f6356e.equals(abstractC1508n.mo8175b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p044c8.AbstractC1508n
    /* JADX INFO: renamed from: f */
    public AbstractC1509o mo8178f() {
        return this.f6352a;
    }

    @Override // p044c8.AbstractC1508n
    /* JADX INFO: renamed from: g */
    public String mo8179g() {
        return this.f6353b;
    }

    public int hashCode() {
        return ((((((((this.f6352a.hashCode() ^ 1000003) * 1000003) ^ this.f6353b.hashCode()) * 1000003) ^ this.f6354c.hashCode()) * 1000003) ^ this.f6355d.hashCode()) * 1000003) ^ this.f6356e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f6352a + ", transportName=" + this.f6353b + ", event=" + this.f6354c + ", transformer=" + this.f6355d + ", encoding=" + this.f6356e + "}";
    }

    public C1497c(AbstractC1509o abstractC1509o, String str, AbstractC13746d<?> abstractC13746d, InterfaceC13749g<?, byte[]> interfaceC13749g, C13745c c13745c) {
        this.f6352a = abstractC1509o;
        this.f6353b = str;
        this.f6354c = abstractC13746d;
        this.f6355d = interfaceC13749g;
        this.f6356e = c13745c;
    }
}
