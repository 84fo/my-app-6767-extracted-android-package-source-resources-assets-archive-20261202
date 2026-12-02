package p075df;

import gf.C5927a;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: df.t0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3824t0 extends AbstractC3790c1 {

    /* JADX INFO: renamed from: a */
    public final C3820r0 f16057a;

    /* JADX INFO: renamed from: b */
    public final BigInteger f16058b;

    /* JADX INFO: renamed from: c */
    public final C5927a f16059c;

    /* JADX INFO: renamed from: d */
    public final Integer f16060d;

    /* JADX INFO: renamed from: df.t0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C3820r0 f16061a;

        /* JADX INFO: renamed from: b */
        public BigInteger f16062b;

        /* JADX INFO: renamed from: c */
        public Integer f16063c;

        /* JADX INFO: renamed from: a */
        public C3824t0 m19539a() throws GeneralSecurityException {
            if (this.f16061a == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            BigInteger bigInteger = this.f16062b;
            if (bigInteger == null) {
                throw new GeneralSecurityException("Cannot build without modulus");
            }
            int iBitLength = bigInteger.bitLength();
            int iM19508d = this.f16061a.m19508d();
            if (iBitLength != iM19508d) {
                throw new GeneralSecurityException("Got modulus size " + iBitLength + ", but parameters requires modulus size " + iM19508d);
            }
            if (this.f16061a.mo19389a() && this.f16063c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f16061a.mo19389a() && this.f16063c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new C3824t0(this.f16061a, this.f16062b, m19540b(), this.f16063c);
        }

        /* JADX INFO: renamed from: b */
        public final C5927a m19540b() {
            if (this.f16061a.m19512h() == C3820r0.d.f16041e) {
                return C13208e0.f48385a;
            }
            if (this.f16061a.m19512h() == C3820r0.d.f16040d || this.f16061a.m19512h() == C3820r0.d.f16039c) {
                return C13208e0.m50461a(this.f16063c.intValue());
            }
            if (this.f16061a.m19512h() == C3820r0.d.f16038b) {
                return C13208e0.m50462b(this.f16063c.intValue());
            }
            throw new IllegalStateException("Unknown RsaSsaPssParameters.Variant: " + this.f16061a.m19512h());
        }

        /* JADX INFO: renamed from: c */
        public b m19541c(Integer num) {
            this.f16063c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m19542d(BigInteger bigInteger) {
            this.f16062b = bigInteger;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m19543e(C3820r0 c3820r0) {
            this.f16061a = c3820r0;
            return this;
        }

        public b() {
            this.f16061a = null;
            this.f16062b = null;
            this.f16063c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m19536c() {
        return new b();
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f16060d;
    }

    @Override // p075df.AbstractC3790c1
    /* JADX INFO: renamed from: b */
    public C5927a mo19412b() {
        return this.f16059c;
    }

    /* JADX INFO: renamed from: d */
    public BigInteger m19537d() {
        return this.f16058b;
    }

    /* JADX INFO: renamed from: e */
    public C3820r0 m19538e() {
        return this.f16057a;
    }

    public C3824t0(C3820r0 c3820r0, BigInteger bigInteger, C5927a c5927a, Integer num) {
        this.f16057a = c3820r0;
        this.f16058b = bigInteger;
        this.f16059c = c5927a;
        this.f16060d = num;
    }
}
