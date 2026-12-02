package p075df;

import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Objects;
import ye.C13211g;

/* JADX INFO: renamed from: df.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3782a extends AbstractC3784a1 {

    /* JADX INFO: renamed from: a */
    public final e f15890a;

    /* JADX INFO: renamed from: b */
    public final c f15891b;

    /* JADX INFO: renamed from: c */
    public final d f15892c;

    /* JADX INFO: renamed from: d */
    public final f f15893d;

    /* JADX INFO: renamed from: df.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public e f15894a;

        /* JADX INFO: renamed from: b */
        public c f15895b;

        /* JADX INFO: renamed from: c */
        public d f15896c;

        /* JADX INFO: renamed from: d */
        public f f15897d;

        /* JADX INFO: renamed from: a */
        public C3782a m19394a() throws GeneralSecurityException {
            e eVar = this.f15894a;
            if (eVar == null) {
                throw new GeneralSecurityException("signature encoding is not set");
            }
            c cVar = this.f15895b;
            if (cVar == null) {
                throw new GeneralSecurityException("EC curve type is not set");
            }
            d dVar = this.f15896c;
            if (dVar == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            f fVar = this.f15897d;
            if (fVar == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (cVar == c.f15898c && dVar != d.f15903b) {
                throw new GeneralSecurityException("NIST_P256 requires SHA256");
            }
            if (cVar == c.f15899d && dVar != d.f15904c && dVar != d.f15905d) {
                throw new GeneralSecurityException("NIST_P384 requires SHA384 or SHA512");
            }
            if (cVar != c.f15900e || dVar == d.f15905d) {
                return new C3782a(eVar, cVar, dVar, fVar);
            }
            throw new GeneralSecurityException("NIST_P521 requires SHA512");
        }

        /* JADX INFO: renamed from: b */
        public b m19395b(c cVar) {
            this.f15895b = cVar;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m19396c(d dVar) {
            this.f15896c = dVar;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m19397d(e eVar) {
            this.f15894a = eVar;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m19398e(f fVar) {
            this.f15897d = fVar;
            return this;
        }

        public b() {
            this.f15894a = null;
            this.f15895b = null;
            this.f15896c = null;
            this.f15897d = f.f15913e;
        }
    }

    /* JADX INFO: renamed from: df.a$c */
    public static final class c {

        /* JADX INFO: renamed from: c */
        public static final c f15898c = new c("NIST_P256", C13211g.f48400a);

        /* JADX INFO: renamed from: d */
        public static final c f15899d = new c("NIST_P384", C13211g.f48401b);

        /* JADX INFO: renamed from: e */
        public static final c f15900e = new c("NIST_P521", C13211g.f48402c);

        /* JADX INFO: renamed from: a */
        public final String f15901a;

        /* JADX INFO: renamed from: b */
        public final ECParameterSpec f15902b;

        public c(String str, ECParameterSpec eCParameterSpec) {
            this.f15901a = str;
            this.f15902b = eCParameterSpec;
        }

        /* JADX INFO: renamed from: a */
        public ECParameterSpec m19399a() {
            return this.f15902b;
        }

        public String toString() {
            return this.f15901a;
        }
    }

    /* JADX INFO: renamed from: df.a$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f15903b = new d("SHA256");

        /* JADX INFO: renamed from: c */
        public static final d f15904c = new d("SHA384");

        /* JADX INFO: renamed from: d */
        public static final d f15905d = new d("SHA512");

        /* JADX INFO: renamed from: a */
        public final String f15906a;

        public d(String str) {
            this.f15906a = str;
        }

        public String toString() {
            return this.f15906a;
        }
    }

    /* JADX INFO: renamed from: df.a$e */
    public static final class e {

        /* JADX INFO: renamed from: b */
        public static final e f15907b = new e("IEEE_P1363");

        /* JADX INFO: renamed from: c */
        public static final e f15908c = new e("DER");

        /* JADX INFO: renamed from: a */
        public final String f15909a;

        public e(String str) {
            this.f15909a = str;
        }

        public String toString() {
            return this.f15909a;
        }
    }

    /* JADX INFO: renamed from: df.a$f */
    public static final class f {

        /* JADX INFO: renamed from: b */
        public static final f f15910b = new f("TINK");

        /* JADX INFO: renamed from: c */
        public static final f f15911c = new f("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final f f15912d = new f("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final f f15913e = new f("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f15914a;

        public f(String str) {
            this.f15914a = str;
        }

        public String toString() {
            return this.f15914a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m19388b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f15893d != f.f15913e;
    }

    /* JADX INFO: renamed from: c */
    public c m19390c() {
        return this.f15891b;
    }

    /* JADX INFO: renamed from: d */
    public d m19391d() {
        return this.f15892c;
    }

    /* JADX INFO: renamed from: e */
    public e m19392e() {
        return this.f15890a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3782a)) {
            return false;
        }
        C3782a c3782a = (C3782a) obj;
        return c3782a.m19392e() == m19392e() && c3782a.m19390c() == m19390c() && c3782a.m19391d() == m19391d() && c3782a.m19393f() == m19393f();
    }

    /* JADX INFO: renamed from: f */
    public f m19393f() {
        return this.f15893d;
    }

    public int hashCode() {
        return Objects.hash(C3782a.class, this.f15890a, this.f15891b, this.f15892c, this.f15893d);
    }

    public String toString() {
        return "ECDSA Parameters (variant: " + this.f15893d + ", hashType: " + this.f15892c + ", encoding: " + this.f15890a + ", curve: " + this.f15891b + ")";
    }

    public C3782a(e eVar, c cVar, d dVar, f fVar) {
        this.f15890a = eVar;
        this.f15891b = cVar;
        this.f15892c = dVar;
        this.f15893d = fVar;
    }
}
