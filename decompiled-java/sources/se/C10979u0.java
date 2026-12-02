package se;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: renamed from: se.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10979u0 extends AbstractC10924c {

    /* JADX INFO: renamed from: a */
    public final d f40605a;

    /* JADX INFO: renamed from: b */
    public final String f40606b;

    /* JADX INFO: renamed from: c */
    public final c f40607c;

    /* JADX INFO: renamed from: d */
    public final AbstractC10924c f40608d;

    /* JADX INFO: renamed from: se.u0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public d f40609a;

        /* JADX INFO: renamed from: b */
        public String f40610b;

        /* JADX INFO: renamed from: c */
        public c f40611c;

        /* JADX INFO: renamed from: d */
        public AbstractC10924c f40612d;

        /* JADX INFO: renamed from: b */
        public static boolean m43258b(c cVar, AbstractC10924c abstractC10924c) {
            if (cVar.equals(c.f40613b) && (abstractC10924c instanceof C10978u)) {
                return true;
            }
            if (cVar.equals(c.f40615d) && (abstractC10924c instanceof C10931e0)) {
                return true;
            }
            if (cVar.equals(c.f40614c) && (abstractC10924c instanceof C10977t1)) {
                return true;
            }
            if (cVar.equals(c.f40616e) && (abstractC10924c instanceof C10948k)) {
                return true;
            }
            if (cVar.equals(c.f40617f) && (abstractC10924c instanceof C10963p)) {
                return true;
            }
            return cVar.equals(c.f40618g) && (abstractC10924c instanceof C10988z);
        }

        /* JADX INFO: renamed from: a */
        public C10979u0 m43259a() throws GeneralSecurityException {
            if (this.f40609a == null) {
                this.f40609a = d.f40621c;
            }
            if (this.f40610b == null) {
                throw new GeneralSecurityException("kekUri must be set");
            }
            if (this.f40611c == null) {
                throw new GeneralSecurityException("dekParsingStrategy must be set");
            }
            AbstractC10924c abstractC10924c = this.f40612d;
            if (abstractC10924c == null) {
                throw new GeneralSecurityException("dekParametersForNewKeys must be set");
            }
            if (abstractC10924c.mo19389a()) {
                throw new GeneralSecurityException("dekParametersForNewKeys must not have ID Requirements");
            }
            if (m43258b(this.f40611c, this.f40612d)) {
                return new C10979u0(this.f40609a, this.f40610b, this.f40611c, this.f40612d);
            }
            throw new GeneralSecurityException("Cannot use parsing strategy " + this.f40611c.toString() + " when new keys are picked according to " + this.f40612d + ".");
        }

        /* JADX INFO: renamed from: c */
        public b m43260c(AbstractC10924c abstractC10924c) {
            this.f40612d = abstractC10924c;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m43261d(c cVar) {
            this.f40611c = cVar;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m43262e(String str) {
            this.f40610b = str;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m43263f(d dVar) {
            this.f40609a = dVar;
            return this;
        }

        public b() {
        }
    }

    /* JADX INFO: renamed from: se.u0$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f40613b = new c("ASSUME_AES_GCM");

        /* JADX INFO: renamed from: c */
        public static final c f40614c = new c("ASSUME_XCHACHA20POLY1305");

        /* JADX INFO: renamed from: d */
        public static final c f40615d = new c("ASSUME_CHACHA20POLY1305");

        /* JADX INFO: renamed from: e */
        public static final c f40616e = new c("ASSUME_AES_CTR_HMAC");

        /* JADX INFO: renamed from: f */
        public static final c f40617f = new c("ASSUME_AES_EAX");

        /* JADX INFO: renamed from: g */
        public static final c f40618g = new c("ASSUME_AES_GCM_SIV");

        /* JADX INFO: renamed from: a */
        public final String f40619a;

        public c(String str) {
            this.f40619a = str;
        }

        public String toString() {
            return this.f40619a;
        }
    }

    /* JADX INFO: renamed from: se.u0$d */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f40620b = new d("TINK");

        /* JADX INFO: renamed from: c */
        public static final d f40621c = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f40622a;

        public d(String str) {
            this.f40622a = str;
        }

        public String toString() {
            return this.f40622a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m43254b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f40605a != d.f40621c;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC10924c m43255c() {
        return this.f40608d;
    }

    /* JADX INFO: renamed from: d */
    public String m43256d() {
        return this.f40606b;
    }

    /* JADX INFO: renamed from: e */
    public d m43257e() {
        return this.f40605a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C10979u0)) {
            return false;
        }
        C10979u0 c10979u0 = (C10979u0) obj;
        return c10979u0.f40607c.equals(this.f40607c) && c10979u0.f40608d.equals(this.f40608d) && c10979u0.f40606b.equals(this.f40606b) && c10979u0.f40605a.equals(this.f40605a);
    }

    public int hashCode() {
        return Objects.hash(C10979u0.class, this.f40606b, this.f40607c, this.f40608d, this.f40605a);
    }

    public String toString() {
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.f40606b + ", dekParsingStrategy: " + this.f40607c + ", dekParametersForNewKeys: " + this.f40608d + ", variant: " + this.f40605a + ")";
    }

    public C10979u0(d dVar, String str, c cVar, AbstractC10924c abstractC10924c) {
        this.f40605a = dVar;
        this.f40606b = str;
        this.f40607c = cVar;
        this.f40608d = abstractC10924c;
    }
}
