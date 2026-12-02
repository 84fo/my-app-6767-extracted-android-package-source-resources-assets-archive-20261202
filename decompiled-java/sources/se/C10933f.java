package se;

import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: se.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C10933f extends AbstractC10921b {

    /* JADX INFO: renamed from: a */
    public final C10948k f40459a;

    /* JADX INFO: renamed from: b */
    public final C5929c f40460b;

    /* JADX INFO: renamed from: c */
    public final C5929c f40461c;

    /* JADX INFO: renamed from: d */
    public final C5927a f40462d;

    /* JADX INFO: renamed from: e */
    public final Integer f40463e;

    /* JADX INFO: renamed from: se.f$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C10948k f40464a;

        /* JADX INFO: renamed from: b */
        public C5929c f40465b;

        /* JADX INFO: renamed from: c */
        public C5929c f40466c;

        /* JADX INFO: renamed from: d */
        public Integer f40467d;

        /* JADX INFO: renamed from: a */
        public C10933f m43106a() throws GeneralSecurityException {
            C10948k c10948k = this.f40464a;
            if (c10948k == null) {
                throw new GeneralSecurityException("Cannot build without parameters");
            }
            if (this.f40465b == null || this.f40466c == null) {
                throw new GeneralSecurityException("Cannot build without key material");
            }
            if (c10948k.m43138c() != this.f40465b.m26160c()) {
                throw new GeneralSecurityException("AES key size mismatch");
            }
            if (this.f40464a.m43140e() != this.f40466c.m26160c()) {
                throw new GeneralSecurityException("HMAC key size mismatch");
            }
            if (this.f40464a.mo19389a() && this.f40467d == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f40464a.mo19389a() && this.f40467d != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new C10933f(this.f40464a, this.f40465b, this.f40466c, m43107b(), this.f40467d);
        }

        /* JADX INFO: renamed from: b */
        public final C5927a m43107b() {
            if (this.f40464a.m43143h() == C10948k.d.f40513d) {
                return C13208e0.f48385a;
            }
            if (this.f40464a.m43143h() == C10948k.d.f40512c) {
                return C13208e0.m50461a(this.f40467d.intValue());
            }
            if (this.f40464a.m43143h() == C10948k.d.f40511b) {
                return C13208e0.m50462b(this.f40467d.intValue());
            }
            throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + this.f40464a.m43143h());
        }

        /* JADX INFO: renamed from: c */
        public b m43108c(C5929c c5929c) {
            this.f40465b = c5929c;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m43109d(C5929c c5929c) {
            this.f40466c = c5929c;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m43110e(Integer num) {
            this.f40467d = num;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m43111f(C10948k c10948k) {
            this.f40464a = c10948k;
            return this;
        }

        public b() {
            this.f40464a = null;
            this.f40465b = null;
            this.f40466c = null;
            this.f40467d = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m43101b() {
        return new b();
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f40463e;
    }

    /* JADX INFO: renamed from: c */
    public C5929c m43102c() {
        return this.f40460b;
    }

    /* JADX INFO: renamed from: d */
    public C5929c m43103d() {
        return this.f40461c;
    }

    /* JADX INFO: renamed from: e */
    public C5927a m43104e() {
        return this.f40462d;
    }

    /* JADX INFO: renamed from: f */
    public C10948k m43105f() {
        return this.f40459a;
    }

    public C10933f(C10948k c10948k, C5929c c5929c, C5929c c5929c2, C5927a c5927a, Integer num) {
        this.f40459a = c10948k;
        this.f40460b = c5929c;
        this.f40461c = c5929c2;
        this.f40462d = c5927a;
        this.f40463e = num;
    }
}
