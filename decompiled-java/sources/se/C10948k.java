package se;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: se.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C10948k extends AbstractC10924c {

    /* JADX INFO: renamed from: a */
    public final int f40493a;

    /* JADX INFO: renamed from: b */
    public final int f40494b;

    /* JADX INFO: renamed from: c */
    public final int f40495c;

    /* JADX INFO: renamed from: d */
    public final int f40496d;

    /* JADX INFO: renamed from: e */
    public final d f40497e;

    /* JADX INFO: renamed from: f */
    public final c f40498f;

    /* JADX INFO: renamed from: se.k$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Integer f40499a;

        /* JADX INFO: renamed from: b */
        public Integer f40500b;

        /* JADX INFO: renamed from: c */
        public Integer f40501c;

        /* JADX INFO: renamed from: d */
        public Integer f40502d;

        /* JADX INFO: renamed from: e */
        public c f40503e;

        /* JADX INFO: renamed from: f */
        public d f40504f;

        /* JADX INFO: renamed from: h */
        public static void m43144h(int i10, c cVar) throws GeneralSecurityException {
            if (cVar == c.f40505b) {
                if (i10 > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f40506c) {
                if (i10 > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f40507d) {
                if (i10 > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i10)));
                }
            } else if (cVar == c.f40508e) {
                if (i10 > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i10)));
                }
            } else {
                if (cVar != c.f40509f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                }
                if (i10 > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i10)));
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public C10948k m43145a() throws GeneralSecurityException {
            if (this.f40499a == null) {
                throw new GeneralSecurityException("AES key size is not set");
            }
            if (this.f40500b == null) {
                throw new GeneralSecurityException("HMAC key size is not set");
            }
            if (this.f40501c == null) {
                throw new GeneralSecurityException("iv size is not set");
            }
            Integer num = this.f40502d;
            if (num == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f40503e == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f40504f == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            m43144h(num.intValue(), this.f40503e);
            return new C10948k(this.f40499a.intValue(), this.f40500b.intValue(), this.f40501c.intValue(), this.f40502d.intValue(), this.f40504f, this.f40503e);
        }

        /* JADX INFO: renamed from: b */
        public b m43146b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f40499a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m43147c(c cVar) {
            this.f40503e = cVar;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m43148d(int i10) throws InvalidAlgorithmParameterException {
            if (i10 < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i10)));
            }
            this.f40500b = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m43149e(int i10) throws GeneralSecurityException {
            if (i10 < 12 || i10 > 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i10)));
            }
            this.f40501c = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m43150f(int i10) throws GeneralSecurityException {
            if (i10 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i10)));
            }
            this.f40502d = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m43151g(d dVar) {
            this.f40504f = dVar;
            return this;
        }

        public b() {
            this.f40499a = null;
            this.f40500b = null;
            this.f40501c = null;
            this.f40502d = null;
            this.f40503e = null;
            this.f40504f = d.f40513d;
        }
    }

    /* JADX INFO: renamed from: se.k$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f40505b = new c("SHA1");

        /* JADX INFO: renamed from: c */
        public static final c f40506c = new c("SHA224");

        /* JADX INFO: renamed from: d */
        public static final c f40507d = new c("SHA256");

        /* JADX INFO: renamed from: e */
        public static final c f40508e = new c("SHA384");

        /* JADX INFO: renamed from: f */
        public static final c f40509f = new c("SHA512");

        /* JADX INFO: renamed from: a */
        public final String f40510a;

        public c(String str) {
            this.f40510a = str;
        }

        public String toString() {
            return this.f40510a;
        }
    }

    /* JADX INFO: renamed from: se.k$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f40511b = new d("TINK");

        /* JADX INFO: renamed from: c */
        public static final d f40512c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final d f40513d = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f40514a;

        public d(String str) {
            this.f40514a = str;
        }

        public String toString() {
            return this.f40514a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m43137b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f40497e != d.f40513d;
    }

    /* JADX INFO: renamed from: c */
    public int m43138c() {
        return this.f40493a;
    }

    /* JADX INFO: renamed from: d */
    public c m43139d() {
        return this.f40498f;
    }

    /* JADX INFO: renamed from: e */
    public int m43140e() {
        return this.f40494b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C10948k)) {
            return false;
        }
        C10948k c10948k = (C10948k) obj;
        return c10948k.m43138c() == m43138c() && c10948k.m43140e() == m43140e() && c10948k.m43141f() == m43141f() && c10948k.m43142g() == m43142g() && c10948k.m43143h() == m43143h() && c10948k.m43139d() == m43139d();
    }

    /* JADX INFO: renamed from: f */
    public int m43141f() {
        return this.f40495c;
    }

    /* JADX INFO: renamed from: g */
    public int m43142g() {
        return this.f40496d;
    }

    /* JADX INFO: renamed from: h */
    public d m43143h() {
        return this.f40497e;
    }

    public int hashCode() {
        return Objects.hash(C10948k.class, Integer.valueOf(this.f40493a), Integer.valueOf(this.f40494b), Integer.valueOf(this.f40495c), Integer.valueOf(this.f40496d), this.f40497e, this.f40498f);
    }

    public String toString() {
        return "AesCtrHmacAead Parameters (variant: " + this.f40497e + ", hashType: " + this.f40498f + ", " + this.f40495c + "-byte IV, and " + this.f40496d + "-byte tags, and " + this.f40493a + "-byte AES key, and " + this.f40494b + "-byte HMAC key)";
    }

    public C10948k(int i10, int i11, int i12, int i13, d dVar, c cVar) {
        this.f40493a = i10;
        this.f40494b = i11;
        this.f40495c = i12;
        this.f40496d = i13;
        this.f40497e = dVar;
        this.f40498f = cVar;
    }
}
