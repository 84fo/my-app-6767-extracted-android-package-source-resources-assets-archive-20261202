package se;

import java.util.Objects;

/* JADX INFO: renamed from: se.t1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10977t1 extends AbstractC10924c {

    /* JADX INFO: renamed from: a */
    public final a f40588a;

    /* JADX INFO: renamed from: se.t1$a */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f40589b = new a("TINK");

        /* JADX INFO: renamed from: c */
        public static final a f40590c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final a f40591d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f40592a;

        public a(String str) {
            this.f40592a = str;
        }

        public String toString() {
            return this.f40592a;
        }
    }

    public C10977t1(a aVar) {
        this.f40588a = aVar;
    }

    /* JADX INFO: renamed from: b */
    public static C10977t1 m43242b(a aVar) {
        return new C10977t1(aVar);
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f40588a != a.f40591d;
    }

    /* JADX INFO: renamed from: c */
    public a m43243c() {
        return this.f40588a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C10977t1) && ((C10977t1) obj).m43243c() == m43243c();
    }

    public int hashCode() {
        return Objects.hash(C10977t1.class, this.f40588a);
    }

    public String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.f40588a + ")";
    }
}
