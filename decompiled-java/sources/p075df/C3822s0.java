package p075df;

import gf.C5928b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import re.C10695j;

/* JADX INFO: renamed from: df.s0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3822s0 extends AbstractC3787b1 {

    /* JADX INFO: renamed from: a */
    public final C3824t0 f16043a;

    /* JADX INFO: renamed from: b */
    public final C5928b f16044b;

    /* JADX INFO: renamed from: c */
    public final C5928b f16045c;

    /* JADX INFO: renamed from: d */
    public final C5928b f16046d;

    /* JADX INFO: renamed from: e */
    public final C5928b f16047e;

    /* JADX INFO: renamed from: f */
    public final C5928b f16048f;

    /* JADX INFO: renamed from: g */
    public final C5928b f16049g;

    /* JADX INFO: renamed from: df.s0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C3824t0 f16050a;

        /* JADX INFO: renamed from: b */
        public C5928b f16051b;

        /* JADX INFO: renamed from: c */
        public C5928b f16052c;

        /* JADX INFO: renamed from: d */
        public C5928b f16053d;

        /* JADX INFO: renamed from: e */
        public C5928b f16054e;

        /* JADX INFO: renamed from: f */
        public C5928b f16055f;

        /* JADX INFO: renamed from: g */
        public C5928b f16056g;

        /* JADX INFO: renamed from: a */
        public C3822s0 m19530a() throws GeneralSecurityException {
            C3824t0 c3824t0 = this.f16050a;
            if (c3824t0 == null) {
                throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
            }
            if (this.f16052c == null || this.f16053d == null) {
                throw new GeneralSecurityException("Cannot build without prime factors");
            }
            if (this.f16051b == null) {
                throw new GeneralSecurityException("Cannot build without private exponent");
            }
            if (this.f16054e == null || this.f16055f == null) {
                throw new GeneralSecurityException("Cannot build without prime exponents");
            }
            if (this.f16056g == null) {
                throw new GeneralSecurityException("Cannot build without CRT coefficient");
            }
            BigInteger bigIntegerM19509e = c3824t0.m19538e().m19509e();
            BigInteger bigIntegerM19537d = this.f16050a.m19537d();
            BigInteger bigIntegerM26157b = this.f16052c.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b2 = this.f16053d.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b3 = this.f16051b.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b4 = this.f16054e.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b5 = this.f16055f.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b6 = this.f16056g.m26157b(C10695j.m42114a());
            if (!bigIntegerM26157b.isProbablePrime(10)) {
                throw new GeneralSecurityException("p is not a prime");
            }
            if (!bigIntegerM26157b2.isProbablePrime(10)) {
                throw new GeneralSecurityException("q is not a prime");
            }
            if (!bigIntegerM26157b.multiply(bigIntegerM26157b2).equals(bigIntegerM19537d)) {
                throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
            }
            BigInteger bigInteger = BigInteger.ONE;
            BigInteger bigIntegerSubtract = bigIntegerM26157b.subtract(bigInteger);
            BigInteger bigIntegerSubtract2 = bigIntegerM26157b2.subtract(bigInteger);
            if (!bigIntegerM19509e.multiply(bigIntegerM26157b3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger)) {
                throw new GeneralSecurityException("D is invalid.");
            }
            if (!bigIntegerM19509e.multiply(bigIntegerM26157b4).mod(bigIntegerSubtract).equals(bigInteger)) {
                throw new GeneralSecurityException("dP is invalid.");
            }
            if (!bigIntegerM19509e.multiply(bigIntegerM26157b5).mod(bigIntegerSubtract2).equals(bigInteger)) {
                throw new GeneralSecurityException("dQ is invalid.");
            }
            if (bigIntegerM26157b2.multiply(bigIntegerM26157b6).mod(bigIntegerM26157b).equals(bigInteger)) {
                return new C3822s0(this.f16050a, this.f16052c, this.f16053d, this.f16051b, this.f16054e, this.f16055f, this.f16056g);
            }
            throw new GeneralSecurityException("qInv is invalid.");
        }

        /* JADX INFO: renamed from: b */
        public b m19531b(C5928b c5928b) {
            this.f16056g = c5928b;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m19532c(C5928b c5928b, C5928b c5928b2) {
            this.f16054e = c5928b;
            this.f16055f = c5928b2;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m19533d(C5928b c5928b, C5928b c5928b2) {
            this.f16052c = c5928b;
            this.f16053d = c5928b2;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m19534e(C5928b c5928b) {
            this.f16051b = c5928b;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m19535f(C3824t0 c3824t0) {
            this.f16050a = c3824t0;
            return this;
        }

        public b() {
            this.f16050a = null;
            this.f16051b = null;
            this.f16052c = null;
            this.f16053d = null;
            this.f16054e = null;
            this.f16055f = null;
            this.f16056g = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static b m19521d() {
        return new b();
    }

    /* JADX INFO: renamed from: e */
    public C5928b m19522e() {
        return this.f16049g;
    }

    /* JADX INFO: renamed from: f */
    public C3820r0 m19523f() {
        return this.f16043a.m19538e();
    }

    /* JADX INFO: renamed from: g */
    public C5928b m19524g() {
        return this.f16047e;
    }

    /* JADX INFO: renamed from: h */
    public C5928b m19525h() {
        return this.f16048f;
    }

    /* JADX INFO: renamed from: i */
    public C5928b m19526i() {
        return this.f16045c;
    }

    /* JADX INFO: renamed from: j */
    public C5928b m19527j() {
        return this.f16046d;
    }

    /* JADX INFO: renamed from: k */
    public C5928b m19528k() {
        return this.f16044b;
    }

    @Override // p075df.AbstractC3787b1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C3824t0 mo19401c() {
        return this.f16043a;
    }

    public C3822s0(C3824t0 c3824t0, C5928b c5928b, C5928b c5928b2, C5928b c5928b3, C5928b c5928b4, C5928b c5928b5, C5928b c5928b6) {
        this.f16043a = c3824t0;
        this.f16045c = c5928b;
        this.f16046d = c5928b2;
        this.f16044b = c5928b3;
        this.f16047e = c5928b4;
        this.f16048f = c5928b5;
        this.f16049g = c5928b6;
    }
}
