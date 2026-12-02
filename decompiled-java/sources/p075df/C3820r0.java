package p075df;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: df.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3820r0 extends AbstractC3784a1 {

    /* JADX INFO: renamed from: g */
    public static final BigInteger f16019g = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a */
    public final int f16020a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f16021b;

    /* JADX INFO: renamed from: c */
    public final d f16022c;

    /* JADX INFO: renamed from: d */
    public final c f16023d;

    /* JADX INFO: renamed from: e */
    public final c f16024e;

    /* JADX INFO: renamed from: f */
    public final int f16025f;

    /* JADX INFO: renamed from: df.r0$b */
    public static final class b {

        /* JADX INFO: renamed from: g */
        public static final BigInteger f16026g;

        /* JADX INFO: renamed from: h */
        public static final BigInteger f16027h;

        /* JADX INFO: renamed from: a */
        public Integer f16028a;

        /* JADX INFO: renamed from: b */
        public BigInteger f16029b;

        /* JADX INFO: renamed from: c */
        public c f16030c;

        /* JADX INFO: renamed from: d */
        public c f16031d;

        /* JADX INFO: renamed from: e */
        public Integer f16032e;

        /* JADX INFO: renamed from: f */
        public d f16033f;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            f16026g = bigIntegerValueOf;
            f16027h = bigIntegerValueOf.pow(Barcode.FORMAT_QR_CODE);
        }

        /* JADX INFO: renamed from: a */
        public C3820r0 m19513a() throws GeneralSecurityException {
            Integer num = this.f16028a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f16029b == null) {
                throw new GeneralSecurityException("publicExponent is not set");
            }
            if (this.f16030c == null) {
                throw new GeneralSecurityException("signature hash type is not set");
            }
            if (this.f16031d == null) {
                throw new GeneralSecurityException("mgf1 hash type is not set");
            }
            if (this.f16033f == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (this.f16032e == null) {
                throw new GeneralSecurityException("salt length is not set");
            }
            if (num.intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", this.f16028a, Integer.valueOf(Barcode.FORMAT_PDF417)));
            }
            if (this.f16030c != this.f16031d) {
                throw new GeneralSecurityException("MGF1 hash is different from signature hash");
            }
            m19520h(this.f16029b);
            return new C3820r0(this.f16028a.intValue(), this.f16029b, this.f16033f, this.f16030c, this.f16031d, this.f16032e.intValue());
        }

        /* JADX INFO: renamed from: b */
        public b m19514b(c cVar) {
            this.f16031d = cVar;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m19515c(int i10) {
            this.f16028a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m19516d(BigInteger bigInteger) {
            this.f16029b = bigInteger;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m19517e(int i10) throws GeneralSecurityException {
            if (i10 < 0) {
                throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", Integer.valueOf(i10)));
            }
            this.f16032e = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m19518f(c cVar) {
            this.f16030c = cVar;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m19519g(d dVar) {
            this.f16033f = dVar;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public final void m19520h(BigInteger bigInteger) throws InvalidAlgorithmParameterException {
            int iCompareTo = bigInteger.compareTo(C3820r0.f16019g);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(f16026g).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f16027h) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }

        public b() {
            this.f16028a = null;
            this.f16029b = C3820r0.f16019g;
            this.f16030c = null;
            this.f16031d = null;
            this.f16032e = null;
            this.f16033f = d.f16041e;
        }
    }

    /* JADX INFO: renamed from: df.r0$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f16034b = new c("SHA256");

        /* JADX INFO: renamed from: c */
        public static final c f16035c = new c("SHA384");

        /* JADX INFO: renamed from: d */
        public static final c f16036d = new c("SHA512");

        /* JADX INFO: renamed from: a */
        public final String f16037a;

        public c(String str) {
            this.f16037a = str;
        }

        public String toString() {
            return this.f16037a;
        }
    }

    /* JADX INFO: renamed from: df.r0$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f16038b = new d("TINK");

        /* JADX INFO: renamed from: c */
        public static final d f16039c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final d f16040d = new d("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final d f16041e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f16042a;

        public d(String str) {
            this.f16042a = str;
        }

        public String toString() {
            return this.f16042a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m19506b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f16022c != d.f16041e;
    }

    /* JADX INFO: renamed from: c */
    public c m19507c() {
        return this.f16024e;
    }

    /* JADX INFO: renamed from: d */
    public int m19508d() {
        return this.f16020a;
    }

    /* JADX INFO: renamed from: e */
    public BigInteger m19509e() {
        return this.f16021b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3820r0)) {
            return false;
        }
        C3820r0 c3820r0 = (C3820r0) obj;
        return c3820r0.m19508d() == m19508d() && Objects.equals(c3820r0.m19509e(), m19509e()) && Objects.equals(c3820r0.m19512h(), m19512h()) && Objects.equals(c3820r0.m19511g(), m19511g()) && Objects.equals(c3820r0.m19507c(), m19507c()) && c3820r0.m19510f() == m19510f();
    }

    /* JADX INFO: renamed from: f */
    public int m19510f() {
        return this.f16025f;
    }

    /* JADX INFO: renamed from: g */
    public c m19511g() {
        return this.f16023d;
    }

    /* JADX INFO: renamed from: h */
    public d m19512h() {
        return this.f16022c;
    }

    public int hashCode() {
        return Objects.hash(C3820r0.class, Integer.valueOf(this.f16020a), this.f16021b, this.f16022c, this.f16023d, this.f16024e, Integer.valueOf(this.f16025f));
    }

    public String toString() {
        return "RSA SSA PSS Parameters (variant: " + this.f16022c + ", signature hashType: " + this.f16023d + ", mgf1 hashType: " + this.f16024e + ", saltLengthBytes: " + this.f16025f + ", publicExponent: " + this.f16021b + ", and " + this.f16020a + "-bit modulus)";
    }

    public C3820r0(int i10, BigInteger bigInteger, d dVar, c cVar, c cVar2, int i11) {
        this.f16020a = i10;
        this.f16021b = bigInteger;
        this.f16022c = dVar;
        this.f16023d = cVar;
        this.f16024e = cVar2;
        this.f16025f = i11;
    }
}
