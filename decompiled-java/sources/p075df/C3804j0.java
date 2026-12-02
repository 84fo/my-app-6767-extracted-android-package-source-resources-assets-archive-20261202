package p075df;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: df.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3804j0 extends AbstractC3784a1 {

    /* JADX INFO: renamed from: e */
    public static final BigInteger f15962e = BigInteger.valueOf(65537);

    /* JADX INFO: renamed from: a */
    public final int f15963a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f15964b;

    /* JADX INFO: renamed from: c */
    public final d f15965c;

    /* JADX INFO: renamed from: d */
    public final c f15966d;

    /* JADX INFO: renamed from: df.j0$b */
    public static final class b {

        /* JADX INFO: renamed from: e */
        public static final BigInteger f15967e;

        /* JADX INFO: renamed from: f */
        public static final BigInteger f15968f;

        /* JADX INFO: renamed from: a */
        public Integer f15969a;

        /* JADX INFO: renamed from: b */
        public BigInteger f15970b;

        /* JADX INFO: renamed from: c */
        public c f15971c;

        /* JADX INFO: renamed from: d */
        public d f15972d;

        static {
            BigInteger bigIntegerValueOf = BigInteger.valueOf(2L);
            f15967e = bigIntegerValueOf;
            f15968f = bigIntegerValueOf.pow(Barcode.FORMAT_QR_CODE);
        }

        /* JADX INFO: renamed from: a */
        public C3804j0 m19462a() throws GeneralSecurityException {
            Integer num = this.f15969a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f15970b == null) {
                throw new GeneralSecurityException("publicExponent is not set");
            }
            if (this.f15971c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f15972d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 2048) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", this.f15969a));
            }
            m19467f(this.f15970b);
            return new C3804j0(this.f15969a.intValue(), this.f15970b, this.f15972d, this.f15971c);
        }

        /* JADX INFO: renamed from: b */
        public b m19463b(c cVar) {
            this.f15971c = cVar;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m19464c(int i10) {
            this.f15969a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m19465d(BigInteger bigInteger) {
            this.f15970b = bigInteger;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m19466e(d dVar) {
            this.f15972d = dVar;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public final void m19467f(BigInteger bigInteger) throws InvalidAlgorithmParameterException {
            int iCompareTo = bigInteger.compareTo(C3804j0.f15962e);
            if (iCompareTo == 0) {
                return;
            }
            if (iCompareTo < 0) {
                throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
            }
            if (bigInteger.mod(f15967e).equals(BigInteger.ZERO)) {
                throw new InvalidAlgorithmParameterException("Invalid public exponent");
            }
            if (bigInteger.compareTo(f15968f) > 0) {
                throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
            }
        }

        public b() {
            this.f15969a = null;
            this.f15970b = C3804j0.f15962e;
            this.f15971c = null;
            this.f15972d = d.f15980e;
        }
    }

    /* JADX INFO: renamed from: df.j0$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f15973b = new c("SHA256");

        /* JADX INFO: renamed from: c */
        public static final c f15974c = new c("SHA384");

        /* JADX INFO: renamed from: d */
        public static final c f15975d = new c("SHA512");

        /* JADX INFO: renamed from: a */
        public final String f15976a;

        public c(String str) {
            this.f15976a = str;
        }

        public String toString() {
            return this.f15976a;
        }
    }

    /* JADX INFO: renamed from: df.j0$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f15977b = new d("TINK");

        /* JADX INFO: renamed from: c */
        public static final d f15978c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final d f15979d = new d("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final d f15980e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f15981a;

        public d(String str) {
            this.f15981a = str;
        }

        public String toString() {
            return this.f15981a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m19457b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f15965c != d.f15980e;
    }

    /* JADX INFO: renamed from: c */
    public c m19458c() {
        return this.f15966d;
    }

    /* JADX INFO: renamed from: d */
    public int m19459d() {
        return this.f15963a;
    }

    /* JADX INFO: renamed from: e */
    public BigInteger m19460e() {
        return this.f15964b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3804j0)) {
            return false;
        }
        C3804j0 c3804j0 = (C3804j0) obj;
        return c3804j0.m19459d() == m19459d() && Objects.equals(c3804j0.m19460e(), m19460e()) && c3804j0.m19461f() == m19461f() && c3804j0.m19458c() == m19458c();
    }

    /* JADX INFO: renamed from: f */
    public d m19461f() {
        return this.f15965c;
    }

    public int hashCode() {
        return Objects.hash(C3804j0.class, Integer.valueOf(this.f15963a), this.f15964b, this.f15965c, this.f15966d);
    }

    public String toString() {
        return "RSA SSA PKCS1 Parameters (variant: " + this.f15965c + ", hashType: " + this.f15966d + ", publicExponent: " + this.f15964b + ", and " + this.f15963a + "-bit modulus)";
    }

    public C3804j0(int i10, BigInteger bigInteger, d dVar, c cVar) {
        this.f15963a = i10;
        this.f15964b = bigInteger;
        this.f15965c = dVar;
        this.f15966d = cVar;
    }
}
