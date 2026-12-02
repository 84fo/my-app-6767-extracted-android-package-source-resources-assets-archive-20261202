package p075df;

import gf.C5928b;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import re.C10695j;
import ye.C13211g;

/* JADX INFO: renamed from: df.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3785b extends AbstractC3787b1 {

    /* JADX INFO: renamed from: a */
    public final C3788c f15915a;

    /* JADX INFO: renamed from: b */
    public final C5928b f15916b;

    /* JADX INFO: renamed from: df.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C3788c f15917a;

        /* JADX INFO: renamed from: b */
        public C5928b f15918b;

        /* JADX INFO: renamed from: d */
        public static void m19405d(BigInteger bigInteger, ECPoint eCPoint, C3782a.c cVar) throws GeneralSecurityException {
            BigInteger order = cVar.m19399a().getOrder();
            if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
                throw new GeneralSecurityException("Invalid private value");
            }
            if (!C13211g.m50485k(bigInteger, cVar.m19399a()).equals(eCPoint)) {
                throw new GeneralSecurityException("Invalid private value");
            }
        }

        /* JADX INFO: renamed from: a */
        public C3785b m19406a() throws GeneralSecurityException {
            if (this.f15917a == null) {
                throw new GeneralSecurityException("Cannot build without a ecdsa public key");
            }
            C5928b c5928b = this.f15918b;
            if (c5928b == null) {
                throw new GeneralSecurityException("Cannot build without a private value");
            }
            m19405d(c5928b.m26157b(C10695j.m42114a()), this.f15917a.m19414e(), this.f15917a.m19413d().m19390c());
            return new C3785b(this.f15917a, this.f15918b);
        }

        /* JADX INFO: renamed from: b */
        public b m19407b(C5928b c5928b) {
            this.f15918b = c5928b;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m19408c(C3788c c3788c) {
            this.f15917a = c3788c;
            return this;
        }

        public b() {
            this.f15917a = null;
            this.f15918b = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static b m19400d() {
        return new b();
    }

    /* JADX INFO: renamed from: e */
    public C3782a m19402e() {
        return this.f15915a.m19413d();
    }

    /* JADX INFO: renamed from: f */
    public C5928b m19403f() {
        return this.f15916b;
    }

    @Override // p075df.AbstractC3787b1
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C3788c mo19401c() {
        return this.f15915a;
    }

    public C3785b(C3788c c3788c, C5928b c5928b) {
        this.f15915a = c3788c;
        this.f15916b = c5928b;
    }
}
