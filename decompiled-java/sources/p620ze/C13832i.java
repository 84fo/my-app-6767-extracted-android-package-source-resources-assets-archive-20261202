package p620ze;

import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: ze.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C13832i extends AbstractC13840q {

    /* JADX INFO: renamed from: a */
    public final C13838o f50271a;

    /* JADX INFO: renamed from: b */
    public final C5929c f50272b;

    /* JADX INFO: renamed from: c */
    public final C5927a f50273c;

    /* JADX INFO: renamed from: d */
    public final Integer f50274d;

    /* JADX INFO: renamed from: ze.i$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C13838o f50275a;

        /* JADX INFO: renamed from: b */
        public C5929c f50276b;

        /* JADX INFO: renamed from: c */
        public Integer f50277c;

        /* JADX INFO: renamed from: a */
        public C13832i m52391a() throws GeneralSecurityException {
            C13838o c13838o = this.f50275a;
            if (c13838o == null || this.f50276b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (c13838o.m52404e() != this.f50276b.m26160c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f50275a.mo19389a() && this.f50277c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f50275a.mo19389a() && this.f50277c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new C13832i(this.f50275a, this.f50276b, m52392b(), this.f50277c);
        }

        /* JADX INFO: renamed from: b */
        public final C5927a m52392b() {
            if (this.f50275a.m52406g() == C13838o.d.f50301e) {
                return C13208e0.f48385a;
            }
            if (this.f50275a.m52406g() == C13838o.d.f50300d || this.f50275a.m52406g() == C13838o.d.f50299c) {
                return C13208e0.m50461a(this.f50277c.intValue());
            }
            if (this.f50275a.m52406g() == C13838o.d.f50298b) {
                return C13208e0.m50462b(this.f50277c.intValue());
            }
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.f50275a.m52406g());
        }

        /* JADX INFO: renamed from: c */
        public b m52393c(Integer num) {
            this.f50277c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m52394d(C5929c c5929c) {
            this.f50276b = c5929c;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m52395e(C13838o c13838o) {
            this.f50275a = c13838o;
            return this;
        }

        public b() {
            this.f50275a = null;
            this.f50276b = null;
            this.f50277c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m52387b() {
        return new b();
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f50274d;
    }

    /* JADX INFO: renamed from: c */
    public C5929c m52388c() {
        return this.f50272b;
    }

    /* JADX INFO: renamed from: d */
    public C5927a m52389d() {
        return this.f50273c;
    }

    /* JADX INFO: renamed from: e */
    public C13838o m52390e() {
        return this.f50271a;
    }

    public C13832i(C13838o c13838o, C5929c c5929c, C5927a c5927a, Integer num) {
        this.f50271a = c13838o;
        this.f50272b = c5929c;
        this.f50273c = c5927a;
        this.f50274d = num;
    }
}
