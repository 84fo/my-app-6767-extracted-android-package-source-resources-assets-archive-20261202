package se;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: se.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C10978u extends AbstractC10924c {

    /* JADX INFO: renamed from: a */
    public final int f40593a;

    /* JADX INFO: renamed from: b */
    public final int f40594b;

    /* JADX INFO: renamed from: c */
    public final int f40595c;

    /* JADX INFO: renamed from: d */
    public final c f40596d;

    /* JADX INFO: renamed from: se.u$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Integer f40597a;

        /* JADX INFO: renamed from: b */
        public Integer f40598b;

        /* JADX INFO: renamed from: c */
        public Integer f40599c;

        /* JADX INFO: renamed from: d */
        public c f40600d;

        /* JADX INFO: renamed from: a */
        public C10978u m43249a() throws GeneralSecurityException {
            Integer num = this.f40597a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f40600d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f40598b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f40599c != null) {
                return new C10978u(num.intValue(), this.f40598b.intValue(), this.f40599c.intValue(), this.f40600d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        /* JADX INFO: renamed from: b */
        public b m43250b(int i10) throws GeneralSecurityException {
            if (i10 <= 0) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be positive", Integer.valueOf(i10)));
            }
            this.f40598b = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m43251c(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f40597a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m43252d(int i10) throws GeneralSecurityException {
            if (i10 < 12 || i10 > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be between 12 and 16 bytes", Integer.valueOf(i10)));
            }
            this.f40599c = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m43253e(c cVar) {
            this.f40600d = cVar;
            return this;
        }

        public b() {
            this.f40597a = null;
            this.f40598b = null;
            this.f40599c = null;
            this.f40600d = c.f40603d;
        }
    }

    /* JADX INFO: renamed from: se.u$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f40601b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f40602c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f40603d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f40604a;

        public c(String str) {
            this.f40604a = str;
        }

        public String toString() {
            return this.f40604a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m43244b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f40596d != c.f40603d;
    }

    /* JADX INFO: renamed from: c */
    public int m43245c() {
        return this.f40594b;
    }

    /* JADX INFO: renamed from: d */
    public int m43246d() {
        return this.f40593a;
    }

    /* JADX INFO: renamed from: e */
    public int m43247e() {
        return this.f40595c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C10978u)) {
            return false;
        }
        C10978u c10978u = (C10978u) obj;
        return c10978u.m43246d() == m43246d() && c10978u.m43245c() == m43245c() && c10978u.m43247e() == m43247e() && c10978u.m43248f() == m43248f();
    }

    /* JADX INFO: renamed from: f */
    public c m43248f() {
        return this.f40596d;
    }

    public int hashCode() {
        return Objects.hash(C10978u.class, Integer.valueOf(this.f40593a), Integer.valueOf(this.f40594b), Integer.valueOf(this.f40595c), this.f40596d);
    }

    public String toString() {
        return "AesGcm Parameters (variant: " + this.f40596d + ", " + this.f40594b + "-byte IV, " + this.f40595c + "-byte tag, and " + this.f40593a + "-byte key)";
    }

    public C10978u(int i10, int i11, int i12, c cVar) {
        this.f40593a = i10;
        this.f40594b = i11;
        this.f40595c = i12;
        this.f40596d = cVar;
    }
}
