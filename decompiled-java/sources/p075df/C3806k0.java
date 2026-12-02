package p075df;

import gf.C5928b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import re.C10695j;

/* JADX INFO: renamed from: df.k0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3806k0 extends AbstractC3787b1 {

    /* JADX INFO: renamed from: a */
    public final C3808l0 f15982a;

    /* JADX INFO: renamed from: b */
    public final C5928b f15983b;

    /* JADX INFO: renamed from: c */
    public final C5928b f15984c;

    /* JADX INFO: renamed from: d */
    public final C5928b f15985d;

    /* JADX INFO: renamed from: e */
    public final C5928b f15986e;

    /* JADX INFO: renamed from: f */
    public final C5928b f15987f;

    /* JADX INFO: renamed from: g */
    public final C5928b f15988g;

    /* JADX INFO: renamed from: df.k0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C3808l0 f15989a;

        /* JADX INFO: renamed from: b */
        public C5928b f15990b;

        /* JADX INFO: renamed from: c */
        public C5928b f15991c;

        /* JADX INFO: renamed from: d */
        public C5928b f15992d;

        /* JADX INFO: renamed from: e */
        public C5928b f15993e;

        /* JADX INFO: renamed from: f */
        public C5928b f15994f;

        /* JADX INFO: renamed from: g */
        public C5928b f15995g;

        /* JADX INFO: renamed from: a */
        public C3806k0 m19477a() throws GeneralSecurityException {
            C3808l0 c3808l0 = this.f15989a;
            if (c3808l0 == null) {
                throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
            }
            if (this.f15991c == null || this.f15992d == null) {
                throw new GeneralSecurityException("Cannot build without prime factors");
            }
            if (this.f15990b == null) {
                throw new GeneralSecurityException("Cannot build without private exponent");
            }
            if (this.f15993e == null || this.f15994f == null) {
                throw new GeneralSecurityException("Cannot build without prime exponents");
            }
            if (this.f15995g == null) {
                throw new GeneralSecurityException("Cannot build without CRT coefficient");
            }
            BigInteger bigIntegerM19460e = c3808l0.m19485e().m19460e();
            BigInteger bigIntegerM19484d = this.f15989a.m19484d();
            BigInteger bigIntegerM26157b = this.f15991c.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b2 = this.f15992d.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b3 = this.f15990b.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b4 = this.f15993e.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b5 = this.f15994f.m26157b(C10695j.m42114a());
            BigInteger bigIntegerM26157b6 = this.f15995g.m26157b(C10695j.m42114a());
            if (!bigIntegerM26157b.isProbablePrime(10)) {
                throw new GeneralSecurityException("p is not a prime");
            }
            if (!bigIntegerM26157b2.isProbablePrime(10)) {
                throw new GeneralSecurityException("q is not a prime");
            }
            if (!bigIntegerM26157b.multiply(bigIntegerM26157b2).equals(bigIntegerM19484d)) {
                throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
            }
            BigInteger bigInteger = BigInteger.ONE;
            BigInteger bigIntegerSubtract = bigIntegerM26157b.subtract(bigInteger);
            BigInteger bigIntegerSubtract2 = bigIntegerM26157b2.subtract(bigInteger);
            if (!bigIntegerM19460e.multiply(bigIntegerM26157b3).mod(bigIntegerSubtract.divide(bigIntegerSubtract.gcd(bigIntegerSubtract2)).multiply(bigIntegerSubtract2)).equals(bigInteger)) {
                throw new GeneralSecurityException("D is invalid.");
            }
            if (!bigIntegerM19460e.multiply(bigIntegerM26157b4).mod(bigIntegerSubtract).equals(bigInteger)) {
                throw new GeneralSecurityException("dP is invalid.");
            }
            if (!bigIntegerM19460e.multiply(bigIntegerM26157b5).mod(bigIntegerSubtract2).equals(bigInteger)) {
                throw new GeneralSecurityException("dQ is invalid.");
            }
            if (bigIntegerM26157b2.multiply(bigIntegerM26157b6).mod(bigIntegerM26157b).equals(bigInteger)) {
                return new C3806k0(this.f15989a, this.f15991c, this.f15992d, this.f15990b, this.f15993e, this.f15994f, this.f15995g);
            }
            throw new GeneralSecurityException("qInv is invalid.");
        }

        /* JADX INFO: renamed from: b */
        public b m19478b(C5928b c5928b) {
            this.f15995g = c5928b;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m19479c(C5928b c5928b, C5928b c5928b2) {
            this.f15993e = c5928b;
            this.f15994f = c5928b2;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m19480d(C5928b c5928b, C5928b c5928b2) {
            this.f15991c = c5928b;
            this.f15992d = c5928b2;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m19481e(C5928b c5928b) {
            this.f15990b = c5928b;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m19482f(C3808l0 c3808l0) {
            this.f15989a = c3808l0;
            return this;
        }

        public b() {
            this.f15989a = null;
            this.f15990b = null;
            this.f15991c = null;
            this.f15992d = null;
            this.f15993e = null;
            this.f15994f = null;
            this.f15995g = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static b m19468d() {
        return new b();
    }

    /* JADX INFO: renamed from: e */
    public C5928b m19469e() {
        return this.f15988g;
    }

    /* JADX INFO: renamed from: f */
    public C3804j0 m19470f() {
        return this.f15982a.m19485e();
    }

    /* JADX INFO: renamed from: g */
    public C5928b m19471g() {
        return this.f15986e;
    }

    /* JADX INFO: renamed from: h */
    public C5928b m19472h() {
        return this.f15987f;
    }

    /* JADX INFO: renamed from: i */
    public C5928b m19473i() {
        return this.f15984c;
    }

    /* JADX INFO: renamed from: j */
    public C5928b m19474j() {
        return this.f15985d;
    }

    /* JADX INFO: renamed from: k */
    public C5928b m19475k() {
        return this.f15983b;
    }

    @Override // p075df.AbstractC3787b1
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C3808l0 mo19401c() {
        return this.f15982a;
    }

    public C3806k0(C3808l0 c3808l0, C5928b c5928b, C5928b c5928b2, C5928b c5928b3, C5928b c5928b4, C5928b c5928b5, C5928b c5928b6) {
        this.f15982a = c3808l0;
        this.f15984c = c5928b;
        this.f15985d = c5928b2;
        this.f15983b = c5928b3;
        this.f15986e = c5928b4;
        this.f15987f = c5928b5;
        this.f15988g = c5928b6;
    }
}
