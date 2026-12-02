package se;

import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: se.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C10951l extends AbstractC10921b {

    /* JADX INFO: renamed from: a */
    public final C10963p f40519a;

    /* JADX INFO: renamed from: b */
    public final C5929c f40520b;

    /* JADX INFO: renamed from: c */
    public final C5927a f40521c;

    /* JADX INFO: renamed from: d */
    public final Integer f40522d;

    /* JADX INFO: renamed from: se.l$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C10963p f40523a;

        /* JADX INFO: renamed from: b */
        public C5929c f40524b;

        /* JADX INFO: renamed from: c */
        public Integer f40525c;

        /* JADX INFO: renamed from: a */
        public C10951l m43161a() throws GeneralSecurityException {
            C10963p c10963p = this.f40523a;
            if (c10963p == null || this.f40524b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (c10963p.m43193d() != this.f40524b.m26160c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f40523a.mo19389a() && this.f40525c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f40523a.mo19389a() && this.f40525c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new C10951l(this.f40523a, this.f40524b, m43162b(), this.f40525c);
        }

        /* JADX INFO: renamed from: b */
        public final C5927a m43162b() {
            if (this.f40523a.m43195f() == C10963p.c.f40557d) {
                return C13208e0.f48385a;
            }
            if (this.f40523a.m43195f() == C10963p.c.f40556c) {
                return C13208e0.m50461a(this.f40525c.intValue());
            }
            if (this.f40523a.m43195f() == C10963p.c.f40555b) {
                return C13208e0.m50462b(this.f40525c.intValue());
            }
            throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.f40523a.m43195f());
        }

        /* JADX INFO: renamed from: c */
        public b m43163c(Integer num) {
            this.f40525c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m43164d(C5929c c5929c) {
            this.f40524b = c5929c;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m43165e(C10963p c10963p) {
            this.f40523a = c10963p;
            return this;
        }

        public b() {
            this.f40523a = null;
            this.f40524b = null;
            this.f40525c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m43157b() {
        return new b();
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f40522d;
    }

    /* JADX INFO: renamed from: c */
    public C5929c m43158c() {
        return this.f40520b;
    }

    /* JADX INFO: renamed from: d */
    public C5927a m43159d() {
        return this.f40521c;
    }

    /* JADX INFO: renamed from: e */
    public C10963p m43160e() {
        return this.f40519a;
    }

    public C10951l(C10963p c10963p, C5929c c5929c, C5927a c5927a, Integer num) {
        this.f40519a = c10963p;
        this.f40520b = c5929c;
        this.f40521c = c5927a;
        this.f40522d = num;
    }
}
