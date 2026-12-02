package se;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: se.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C10963p extends AbstractC10924c {

    /* JADX INFO: renamed from: a */
    public final int f40547a;

    /* JADX INFO: renamed from: b */
    public final int f40548b;

    /* JADX INFO: renamed from: c */
    public final int f40549c;

    /* JADX INFO: renamed from: d */
    public final c f40550d;

    /* JADX INFO: renamed from: se.p$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Integer f40551a;

        /* JADX INFO: renamed from: b */
        public Integer f40552b;

        /* JADX INFO: renamed from: c */
        public Integer f40553c;

        /* JADX INFO: renamed from: d */
        public c f40554d;

        /* JADX INFO: renamed from: a */
        public C10963p m43196a() throws GeneralSecurityException {
            Integer num = this.f40551a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f40552b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f40554d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f40553c != null) {
                return new C10963p(num.intValue(), this.f40552b.intValue(), this.f40553c.intValue(), this.f40554d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        /* JADX INFO: renamed from: b */
        public b m43197b(int i10) throws GeneralSecurityException {
            if (i10 != 12 && i10 != 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i10)));
            }
            this.f40552b = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m43198c(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f40551a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m43199d(int i10) throws GeneralSecurityException {
            if (i10 < 0 || i10 > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", Integer.valueOf(i10)));
            }
            this.f40553c = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m43200e(c cVar) {
            this.f40554d = cVar;
            return this;
        }

        public b() {
            this.f40551a = null;
            this.f40552b = null;
            this.f40553c = null;
            this.f40554d = c.f40557d;
        }
    }

    /* JADX INFO: renamed from: se.p$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f40555b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f40556c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f40557d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f40558a;

        public c(String str) {
            this.f40558a = str;
        }

        public String toString() {
            return this.f40558a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m43191b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f40550d != c.f40557d;
    }

    /* JADX INFO: renamed from: c */
    public int m43192c() {
        return this.f40548b;
    }

    /* JADX INFO: renamed from: d */
    public int m43193d() {
        return this.f40547a;
    }

    /* JADX INFO: renamed from: e */
    public int m43194e() {
        return this.f40549c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C10963p)) {
            return false;
        }
        C10963p c10963p = (C10963p) obj;
        return c10963p.m43193d() == m43193d() && c10963p.m43192c() == m43192c() && c10963p.m43194e() == m43194e() && c10963p.m43195f() == m43195f();
    }

    /* JADX INFO: renamed from: f */
    public c m43195f() {
        return this.f40550d;
    }

    public int hashCode() {
        return Objects.hash(C10963p.class, Integer.valueOf(this.f40547a), Integer.valueOf(this.f40548b), Integer.valueOf(this.f40549c), this.f40550d);
    }

    public String toString() {
        return "AesEax Parameters (variant: " + this.f40550d + ", " + this.f40548b + "-byte IV, " + this.f40549c + "-byte tag, and " + this.f40547a + "-byte key)";
    }

    public C10963p(int i10, int i11, int i12, c cVar) {
        this.f40547a = i10;
        this.f40548b = i11;
        this.f40549c = i12;
        this.f40550d = cVar;
    }
}
