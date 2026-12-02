package se;

import java.util.Objects;

/* JADX INFO: renamed from: se.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10958n0 extends AbstractC10924c {

    /* JADX INFO: renamed from: a */
    public final String f40532a;

    /* JADX INFO: renamed from: b */
    public final a f40533b;

    /* JADX INFO: renamed from: se.n0$a */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f40534b = new a("TINK");

        /* JADX INFO: renamed from: c */
        public static final a f40535c = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f40536a;

        public a(String str) {
            this.f40536a = str;
        }

        public String toString() {
            return this.f40536a;
        }
    }

    public C10958n0(String str, a aVar) {
        this.f40532a = str;
        this.f40533b = aVar;
    }

    /* JADX INFO: renamed from: b */
    public static C10958n0 m43175b(String str, a aVar) {
        return new C10958n0(str, aVar);
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f40533b != a.f40535c;
    }

    /* JADX INFO: renamed from: c */
    public String m43176c() {
        return this.f40532a;
    }

    /* JADX INFO: renamed from: d */
    public a m43177d() {
        return this.f40533b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C10958n0)) {
            return false;
        }
        C10958n0 c10958n0 = (C10958n0) obj;
        return c10958n0.f40532a.equals(this.f40532a) && c10958n0.f40533b.equals(this.f40533b);
    }

    public int hashCode() {
        return Objects.hash(C10958n0.class, this.f40532a, this.f40533b);
    }

    public String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.f40532a + ", variant: " + this.f40533b + ")";
    }
}
