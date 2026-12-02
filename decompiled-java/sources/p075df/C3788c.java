package p075df;

import gf.C5927a;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import ye.C13208e0;
import ye.C13211g;

/* JADX INFO: renamed from: df.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3788c extends AbstractC3790c1 {

    /* JADX INFO: renamed from: a */
    public final C3782a f15919a;

    /* JADX INFO: renamed from: b */
    public final ECPoint f15920b;

    /* JADX INFO: renamed from: c */
    public final C5927a f15921c;

    /* JADX INFO: renamed from: d */
    public final Integer f15922d;

    /* JADX INFO: renamed from: df.c$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C3782a f15923a;

        /* JADX INFO: renamed from: b */
        public ECPoint f15924b;

        /* JADX INFO: renamed from: c */
        public Integer f15925c;

        /* JADX INFO: renamed from: a */
        public C3788c m19415a() throws GeneralSecurityException {
            C3782a c3782a = this.f15923a;
            if (c3782a == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            ECPoint eCPoint = this.f15924b;
            if (eCPoint == null) {
                throw new GeneralSecurityException("Cannot build without public point");
            }
            C13211g.m50476b(eCPoint, c3782a.m19390c().m19399a().getCurve());
            if (this.f15923a.mo19389a() && this.f15925c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f15923a.mo19389a() && this.f15925c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new C3788c(this.f15923a, this.f15924b, m19416b(), this.f15925c);
        }

        /* JADX INFO: renamed from: b */
        public final C5927a m19416b() {
            if (this.f15923a.m19393f() == C3782a.f.f15913e) {
                return C13208e0.f48385a;
            }
            if (this.f15923a.m19393f() == C3782a.f.f15912d || this.f15923a.m19393f() == C3782a.f.f15911c) {
                return C13208e0.m50461a(this.f15925c.intValue());
            }
            if (this.f15923a.m19393f() == C3782a.f.f15910b) {
                return C13208e0.m50462b(this.f15925c.intValue());
            }
            throw new IllegalStateException("Unknown EcdsaParameters.Variant: " + this.f15923a.m19393f());
        }

        /* JADX INFO: renamed from: c */
        public b m19417c(Integer num) {
            this.f15925c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m19418d(C3782a c3782a) {
            this.f15923a = c3782a;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m19419e(ECPoint eCPoint) {
            this.f15924b = eCPoint;
            return this;
        }

        public b() {
            this.f15923a = null;
            this.f15924b = null;
            this.f15925c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m19411c() {
        return new b();
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f15922d;
    }

    @Override // p075df.AbstractC3790c1
    /* JADX INFO: renamed from: b */
    public C5927a mo19412b() {
        return this.f15921c;
    }

    /* JADX INFO: renamed from: d */
    public C3782a m19413d() {
        return this.f15919a;
    }

    /* JADX INFO: renamed from: e */
    public ECPoint m19414e() {
        return this.f15920b;
    }

    public C3788c(C3782a c3782a, ECPoint eCPoint, C5927a c5927a, Integer num) {
        this.f15919a = c3782a;
        this.f15920b = eCPoint;
        this.f15921c = c5927a;
        this.f15922d = num;
    }
}
