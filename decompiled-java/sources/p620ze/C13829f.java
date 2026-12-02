package p620ze;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: ze.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C13829f extends AbstractC13841r {

    /* JADX INFO: renamed from: a */
    public final int f50258a;

    /* JADX INFO: renamed from: b */
    public final int f50259b;

    /* JADX INFO: renamed from: c */
    public final c f50260c;

    /* JADX INFO: renamed from: ze.f$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Integer f50261a;

        /* JADX INFO: renamed from: b */
        public Integer f50262b;

        /* JADX INFO: renamed from: c */
        public c f50263c;

        /* JADX INFO: renamed from: a */
        public C13829f m52381a() throws GeneralSecurityException {
            Integer num = this.f50261a;
            if (num == null) {
                throw new GeneralSecurityException("key size not set");
            }
            if (this.f50262b == null) {
                throw new GeneralSecurityException("tag size not set");
            }
            if (this.f50263c != null) {
                return new C13829f(num.intValue(), this.f50262b.intValue(), this.f50263c);
            }
            throw new GeneralSecurityException("variant not set");
        }

        /* JADX INFO: renamed from: b */
        public b m52382b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i10 * 8)));
            }
            this.f50261a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m52383c(int i10) throws GeneralSecurityException {
            if (i10 >= 10 && 16 >= i10) {
                this.f50262b = Integer.valueOf(i10);
                return this;
            }
            throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + i10);
        }

        /* JADX INFO: renamed from: d */
        public b m52384d(c cVar) {
            this.f50263c = cVar;
            return this;
        }

        public b() {
            this.f50261a = null;
            this.f50262b = null;
            this.f50263c = c.f50267e;
        }
    }

    /* JADX INFO: renamed from: ze.f$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f50264b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f50265c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f50266d = new c("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final c f50267e = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f50268a;

        public c(String str) {
            this.f50268a = str;
        }

        public String toString() {
            return this.f50268a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m52376b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f50260c != c.f50267e;
    }

    /* JADX INFO: renamed from: c */
    public int m52377c() {
        return this.f50259b;
    }

    /* JADX INFO: renamed from: d */
    public int m52378d() {
        return this.f50258a;
    }

    /* JADX INFO: renamed from: e */
    public int m52379e() {
        c cVar = this.f50260c;
        if (cVar == c.f50267e) {
            return m52377c();
        }
        if (cVar != c.f50264b && cVar != c.f50265c && cVar != c.f50266d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iM52377c = m52377c();
        return iM52377c + 5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C13829f)) {
            return false;
        }
        C13829f c13829f = (C13829f) obj;
        return c13829f.m52378d() == m52378d() && c13829f.m52379e() == m52379e() && c13829f.m52380f() == m52380f();
    }

    /* JADX INFO: renamed from: f */
    public c m52380f() {
        return this.f50260c;
    }

    public int hashCode() {
        return Objects.hash(C13829f.class, Integer.valueOf(this.f50258a), Integer.valueOf(this.f50259b), this.f50260c);
    }

    public String toString() {
        return "AES-CMAC Parameters (variant: " + this.f50260c + ", " + this.f50259b + "-byte tags, and " + this.f50258a + "-byte key)";
    }

    public C13829f(int i10, int i11, c cVar) {
        this.f50258a = i10;
        this.f50259b = i11;
        this.f50260c = cVar;
    }
}
