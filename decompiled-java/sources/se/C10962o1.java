package se;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: renamed from: se.o1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10962o1 extends AbstractC10924c {

    /* JADX INFO: renamed from: a */
    public final a f40542a;

    /* JADX INFO: renamed from: b */
    public final int f40543b;

    /* JADX INFO: renamed from: se.o1$a */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f40544b = new a("TINK");

        /* JADX INFO: renamed from: c */
        public static final a f40545c = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f40546a;

        public a(String str) {
            this.f40546a = str;
        }

        public String toString() {
            return this.f40546a;
        }
    }

    public C10962o1(a aVar, int i10) {
        this.f40542a = aVar;
        this.f40543b = i10;
    }

    /* JADX INFO: renamed from: b */
    public static C10962o1 m43188b(a aVar, int i10) throws GeneralSecurityException {
        if (i10 < 8 || i10 > 12) {
            throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
        }
        return new C10962o1(aVar, i10);
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f40542a != a.f40545c;
    }

    /* JADX INFO: renamed from: c */
    public int m43189c() {
        return this.f40543b;
    }

    /* JADX INFO: renamed from: d */
    public a m43190d() {
        return this.f40542a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C10962o1)) {
            return false;
        }
        C10962o1 c10962o1 = (C10962o1) obj;
        return c10962o1.m43190d() == m43190d() && c10962o1.m43189c() == m43189c();
    }

    public int hashCode() {
        return Objects.hash(C10962o1.class, this.f40542a, Integer.valueOf(this.f40543b));
    }

    public String toString() {
        return "X-AES-GCM Parameters (variant: " + this.f40542a + "salt_size_bytes: " + this.f40543b + ")";
    }
}
