package p620ze;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: ze.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C13838o extends AbstractC13841r {

    /* JADX INFO: renamed from: a */
    public final int f50284a;

    /* JADX INFO: renamed from: b */
    public final int f50285b;

    /* JADX INFO: renamed from: c */
    public final d f50286c;

    /* JADX INFO: renamed from: d */
    public final c f50287d;

    /* JADX INFO: renamed from: ze.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Integer f50288a;

        /* JADX INFO: renamed from: b */
        public Integer f50289b;

        /* JADX INFO: renamed from: c */
        public c f50290c;

        /* JADX INFO: renamed from: d */
        public d f50291d;

        /* JADX INFO: renamed from: f */
        public static void m52407f(int i10, c cVar) throws GeneralSecurityException {
            if (i10 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i10)));
            }
            if (cVar == c.f50292b) {
                if (i10 > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f50293c) {
                if (i10 > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f50294d) {
                if (i10 > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i10)));
                }
            } else if (cVar == c.f50295e) {
                if (i10 > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i10)));
                }
            } else {
                if (cVar != c.f50296f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (i10 > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i10)));
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public C13838o m52408a() throws GeneralSecurityException {
            Integer num = this.f50288a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f50289b == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f50290c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f50291d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f50288a));
            }
            m52407f(this.f50289b.intValue(), this.f50290c);
            return new C13838o(this.f50288a.intValue(), this.f50289b.intValue(), this.f50291d, this.f50290c);
        }

        /* JADX INFO: renamed from: b */
        public b m52409b(c cVar) {
            this.f50290c = cVar;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m52410c(int i10) {
            this.f50288a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m52411d(int i10) {
            this.f50289b = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m52412e(d dVar) {
            this.f50291d = dVar;
            return this;
        }

        public b() {
            this.f50288a = null;
            this.f50289b = null;
            this.f50290c = null;
            this.f50291d = d.f50301e;
        }
    }

    /* JADX INFO: renamed from: ze.o$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f50292b = new c("SHA1");

        /* JADX INFO: renamed from: c */
        public static final c f50293c = new c("SHA224");

        /* JADX INFO: renamed from: d */
        public static final c f50294d = new c("SHA256");

        /* JADX INFO: renamed from: e */
        public static final c f50295e = new c("SHA384");

        /* JADX INFO: renamed from: f */
        public static final c f50296f = new c("SHA512");

        /* JADX INFO: renamed from: a */
        public final String f50297a;

        public c(String str) {
            this.f50297a = str;
        }

        public String toString() {
            return this.f50297a;
        }
    }

    /* JADX INFO: renamed from: ze.o$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f50298b = new d("TINK");

        /* JADX INFO: renamed from: c */
        public static final d f50299c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final d f50300d = new d("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final d f50301e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f50302a;

        public d(String str) {
            this.f50302a = str;
        }

        public String toString() {
            return this.f50302a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m52401b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f50286c != d.f50301e;
    }

    /* JADX INFO: renamed from: c */
    public int m52402c() {
        return this.f50285b;
    }

    /* JADX INFO: renamed from: d */
    public c m52403d() {
        return this.f50287d;
    }

    /* JADX INFO: renamed from: e */
    public int m52404e() {
        return this.f50284a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C13838o)) {
            return false;
        }
        C13838o c13838o = (C13838o) obj;
        return c13838o.m52404e() == m52404e() && c13838o.m52405f() == m52405f() && c13838o.m52406g() == m52406g() && c13838o.m52403d() == m52403d();
    }

    /* JADX INFO: renamed from: f */
    public int m52405f() {
        d dVar = this.f50286c;
        if (dVar == d.f50301e) {
            return m52402c();
        }
        if (dVar != d.f50298b && dVar != d.f50299c && dVar != d.f50300d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iM52402c = m52402c();
        return iM52402c + 5;
    }

    /* JADX INFO: renamed from: g */
    public d m52406g() {
        return this.f50286c;
    }

    public int hashCode() {
        return Objects.hash(C13838o.class, Integer.valueOf(this.f50284a), Integer.valueOf(this.f50285b), this.f50286c, this.f50287d);
    }

    public String toString() {
        return "HMAC Parameters (variant: " + this.f50286c + ", hashType: " + this.f50287d + ", " + this.f50285b + "-byte tags, and " + this.f50284a + "-byte key)";
    }

    public C13838o(int i10, int i11, d dVar, c cVar) {
        this.f50284a = i10;
        this.f50285b = i11;
        this.f50286c = dVar;
        this.f50287d = cVar;
    }
}
