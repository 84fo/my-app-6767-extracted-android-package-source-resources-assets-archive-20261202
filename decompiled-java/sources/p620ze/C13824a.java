package p620ze;

import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: ze.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C13824a extends AbstractC13840q {

    /* JADX INFO: renamed from: a */
    public final C13829f f50247a;

    /* JADX INFO: renamed from: b */
    public final C5929c f50248b;

    /* JADX INFO: renamed from: c */
    public final C5927a f50249c;

    /* JADX INFO: renamed from: d */
    public final Integer f50250d;

    /* JADX INFO: renamed from: ze.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C13829f f50251a;

        /* JADX INFO: renamed from: b */
        public C5929c f50252b;

        /* JADX INFO: renamed from: c */
        public Integer f50253c;

        /* JADX INFO: renamed from: a */
        public C13824a m52362a() throws GeneralSecurityException {
            C13829f c13829f = this.f50251a;
            if (c13829f == null || this.f50252b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (c13829f.m52378d() != this.f50252b.m26160c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f50251a.mo19389a() && this.f50253c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f50251a.mo19389a() && this.f50253c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new C13824a(this.f50251a, this.f50252b, m52363b(), this.f50253c);
        }

        /* JADX INFO: renamed from: b */
        public final C5927a m52363b() {
            if (this.f50251a.m52380f() == C13829f.c.f50267e) {
                return C13208e0.f48385a;
            }
            if (this.f50251a.m52380f() == C13829f.c.f50266d || this.f50251a.m52380f() == C13829f.c.f50265c) {
                return C13208e0.m50461a(this.f50253c.intValue());
            }
            if (this.f50251a.m52380f() == C13829f.c.f50264b) {
                return C13208e0.m50462b(this.f50253c.intValue());
            }
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.f50251a.m52380f());
        }

        /* JADX INFO: renamed from: c */
        public b m52364c(C5929c c5929c) {
            this.f50252b = c5929c;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m52365d(Integer num) {
            this.f50253c = num;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m52366e(C13829f c13829f) {
            this.f50251a = c13829f;
            return this;
        }

        public b() {
            this.f50251a = null;
            this.f50252b = null;
            this.f50253c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m52358b() {
        return new b();
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f50250d;
    }

    /* JADX INFO: renamed from: c */
    public C5929c m52359c() {
        return this.f50248b;
    }

    /* JADX INFO: renamed from: d */
    public C5927a m52360d() {
        return this.f50249c;
    }

    /* JADX INFO: renamed from: e */
    public C13829f m52361e() {
        return this.f50247a;
    }

    public C13824a(C13829f c13829f, C5929c c5929c, C5927a c5927a, Integer num) {
        this.f50247a = c13829f;
        this.f50248b = c5929c;
        this.f50249c = c5927a;
        this.f50250d = num;
    }
}
