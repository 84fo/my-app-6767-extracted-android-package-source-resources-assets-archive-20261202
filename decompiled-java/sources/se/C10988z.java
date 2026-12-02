package se;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: se.z */
/* JADX INFO: loaded from: classes2.dex */
public final class C10988z extends AbstractC10924c {

    /* JADX INFO: renamed from: a */
    public final int f40634a;

    /* JADX INFO: renamed from: b */
    public final c f40635b;

    /* JADX INFO: renamed from: se.z$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public Integer f40636a;

        /* JADX INFO: renamed from: b */
        public c f40637b;

        /* JADX INFO: renamed from: a */
        public C10988z m43281a() throws GeneralSecurityException {
            Integer num = this.f40636a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f40637b != null) {
                return new C10988z(num.intValue(), this.f40637b);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        /* JADX INFO: renamed from: b */
        public b m43282b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f40636a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m43283c(c cVar) {
            this.f40637b = cVar;
            return this;
        }

        public b() {
            this.f40636a = null;
            this.f40637b = c.f40640d;
        }
    }

    /* JADX INFO: renamed from: se.z$c */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f40638b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f40639c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f40640d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f40641a;

        public c(String str) {
            this.f40641a = str;
        }

        public String toString() {
            return this.f40641a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static b m43278b() {
        return new b();
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f40635b != c.f40640d;
    }

    /* JADX INFO: renamed from: c */
    public int m43279c() {
        return this.f40634a;
    }

    /* JADX INFO: renamed from: d */
    public c m43280d() {
        return this.f40635b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C10988z)) {
            return false;
        }
        C10988z c10988z = (C10988z) obj;
        return c10988z.m43279c() == m43279c() && c10988z.m43280d() == m43280d();
    }

    public int hashCode() {
        return Objects.hash(C10988z.class, Integer.valueOf(this.f40634a), this.f40635b);
    }

    public String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f40635b + ", " + this.f40634a + "-byte key)";
    }

    public C10988z(int i10, c cVar) {
        this.f40634a = i10;
        this.f40635b = cVar;
    }
}
