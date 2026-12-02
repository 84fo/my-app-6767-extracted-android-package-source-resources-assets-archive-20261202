package se;

import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: se.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C10966q extends AbstractC10921b {

    /* JADX INFO: renamed from: a */
    public final C10978u f40563a;

    /* JADX INFO: renamed from: b */
    public final C5929c f40564b;

    /* JADX INFO: renamed from: c */
    public final C5927a f40565c;

    /* JADX INFO: renamed from: d */
    public final Integer f40566d;

    /* JADX INFO: renamed from: se.q$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C10978u f40567a;

        /* JADX INFO: renamed from: b */
        public C5929c f40568b;

        /* JADX INFO: renamed from: c */
        public Integer f40569c;

        /* JADX INFO: renamed from: a */
        public C10966q m43210a() throws GeneralSecurityException {
            C10978u c10978u = this.f40567a;
            if (c10978u == null || this.f40568b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (c10978u.m43246d() != this.f40568b.m26160c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f40567a.mo19389a() && this.f40569c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f40567a.mo19389a() && this.f40569c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new C10966q(this.f40567a, this.f40568b, m43211b(), this.f40569c);
        }

        /* JADX INFO: renamed from: b */
        public final C5927a m43211b() {
            if (this.f40567a.m43248f() == C10978u.c.f40603d) {
                return C13208e0.f48385a;
            }
            if (this.f40567a.m43248f() == C10978u.c.f40602c) {
                return C13208e0.m50461a(this.f40569c.intValue());
            }
            if (this.f40567a.m43248f() == C10978u.c.f40601b) {
                return C13208e0.m50462b(this.f40569c.intValue());
            }
            throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + this.f40567a.m43248f());
        }

        /* JADX INFO: renamed from: c */
        public b m43212c(Integer num) {
            this.f40569c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m43213d(C5929c c5929c) {
            this.f40568b = c5929c;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m43214e(C10978u c10978u) {
            this.f40567a = c10978u;
            return this;
        }

        public b() {
            this.f40567a = null;
            this.f40568b = null;
            this.f40569c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m43206b() {
        return new b();
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f40566d;
    }

    /* JADX INFO: renamed from: c */
    public C5929c m43207c() {
        return this.f40564b;
    }

    /* JADX INFO: renamed from: d */
    public C5927a m43208d() {
        return this.f40565c;
    }

    /* JADX INFO: renamed from: e */
    public C10978u m43209e() {
        return this.f40563a;
    }

    public C10966q(C10978u c10978u, C5929c c5929c, C5927a c5927a, Integer num) {
        this.f40563a = c10978u;
        this.f40564b = c5929c;
        this.f40565c = c5927a;
        this.f40566d = num;
    }
}
