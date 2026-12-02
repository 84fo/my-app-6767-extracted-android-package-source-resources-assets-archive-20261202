package se;

import gf.C5927a;
import gf.C5929c;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: se.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C10980v extends AbstractC10921b {

    /* JADX INFO: renamed from: a */
    public final C10988z f40623a;

    /* JADX INFO: renamed from: b */
    public final C5929c f40624b;

    /* JADX INFO: renamed from: c */
    public final C5927a f40625c;

    /* JADX INFO: renamed from: d */
    public final Integer f40626d;

    /* JADX INFO: renamed from: se.v$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C10988z f40627a;

        /* JADX INFO: renamed from: b */
        public C5929c f40628b;

        /* JADX INFO: renamed from: c */
        public Integer f40629c;

        /* JADX INFO: renamed from: a */
        public C10980v m43268a() throws GeneralSecurityException {
            C10988z c10988z = this.f40627a;
            if (c10988z == null || this.f40628b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (c10988z.m43279c() != this.f40628b.m26160c()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f40627a.mo19389a() && this.f40629c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f40627a.mo19389a() && this.f40629c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new C10980v(this.f40627a, this.f40628b, m43269b(), this.f40629c);
        }

        /* JADX INFO: renamed from: b */
        public final C5927a m43269b() {
            if (this.f40627a.m43280d() == C10988z.c.f40640d) {
                return C13208e0.f48385a;
            }
            if (this.f40627a.m43280d() == C10988z.c.f40639c) {
                return C13208e0.m50461a(this.f40629c.intValue());
            }
            if (this.f40627a.m43280d() == C10988z.c.f40638b) {
                return C13208e0.m50462b(this.f40629c.intValue());
            }
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.f40627a.m43280d());
        }

        /* JADX INFO: renamed from: c */
        public b m43270c(Integer num) {
            this.f40629c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m43271d(C5929c c5929c) {
            this.f40628b = c5929c;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m43272e(C10988z c10988z) {
            this.f40627a = c10988z;
            return this;
        }

        public b() {
            this.f40627a = null;
            this.f40628b = null;
            this.f40629c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m43264b() {
        return new b();
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f40626d;
    }

    /* JADX INFO: renamed from: c */
    public C5929c m43265c() {
        return this.f40624b;
    }

    /* JADX INFO: renamed from: d */
    public C5927a m43266d() {
        return this.f40625c;
    }

    /* JADX INFO: renamed from: e */
    public C10988z m43267e() {
        return this.f40623a;
    }

    public C10980v(C10988z c10988z, C5929c c5929c, C5927a c5927a, Integer num) {
        this.f40623a = c10988z;
        this.f40624b = c5929c;
        this.f40625c = c5927a;
        this.f40626d = num;
    }
}
