package p075df;

import gf.C5927a;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: df.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3808l0 extends AbstractC3790c1 {

    /* JADX INFO: renamed from: a */
    public final C3804j0 f15996a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f15997b;

    /* JADX INFO: renamed from: c */
    public final C5927a f15998c;

    /* JADX INFO: renamed from: d */
    public final Integer f15999d;

    /* JADX INFO: renamed from: df.l0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C3804j0 f16000a;

        /* JADX INFO: renamed from: b */
        public BigInteger f16001b;

        /* JADX INFO: renamed from: c */
        public Integer f16002c;

        /* JADX INFO: renamed from: a */
        public C3808l0 m19486a() throws GeneralSecurityException {
            if (this.f16000a == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            BigInteger bigInteger = this.f16001b;
            if (bigInteger == null) {
                throw new GeneralSecurityException("Cannot build without modulus");
            }
            int iBitLength = bigInteger.bitLength();
            int iM19459d = this.f16000a.m19459d();
            if (iBitLength != iM19459d) {
                throw new GeneralSecurityException("Got modulus size " + iBitLength + ", but parameters requires modulus size " + iM19459d);
            }
            if (this.f16000a.mo19389a() && this.f16002c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f16000a.mo19389a() && this.f16002c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new C3808l0(this.f16000a, this.f16001b, m19487b(), this.f16002c);
        }

        /* JADX INFO: renamed from: b */
        public final C5927a m19487b() {
            if (this.f16000a.m19461f() == C3804j0.d.f15980e) {
                return C13208e0.f48385a;
            }
            if (this.f16000a.m19461f() == C3804j0.d.f15979d || this.f16000a.m19461f() == C3804j0.d.f15978c) {
                return C13208e0.m50461a(this.f16002c.intValue());
            }
            if (this.f16000a.m19461f() == C3804j0.d.f15977b) {
                return C13208e0.m50462b(this.f16002c.intValue());
            }
            throw new IllegalStateException("Unknown RsaSsaPkcs1Parameters.Variant: " + this.f16000a.m19461f());
        }

        /* JADX INFO: renamed from: c */
        public b m19488c(Integer num) {
            this.f16002c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m19489d(BigInteger bigInteger) {
            this.f16001b = bigInteger;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m19490e(C3804j0 c3804j0) {
            this.f16000a = c3804j0;
            return this;
        }

        public b() {
            this.f16000a = null;
            this.f16001b = null;
            this.f16002c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m19483c() {
        return new b();
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f15999d;
    }

    @Override // p075df.AbstractC3790c1
    /* JADX INFO: renamed from: b */
    public C5927a mo19412b() {
        return this.f15998c;
    }

    /* JADX INFO: renamed from: d */
    public BigInteger m19484d() {
        return this.f15997b;
    }

    /* JADX INFO: renamed from: e */
    public C3804j0 m19485e() {
        return this.f15996a;
    }

    public C3808l0(C3804j0 c3804j0, BigInteger bigInteger, C5927a c5927a, Integer num) {
        this.f15996a = c3804j0;
        this.f15997b = bigInteger;
        this.f15998c = c5927a;
        this.f15999d = num;
    }
}
