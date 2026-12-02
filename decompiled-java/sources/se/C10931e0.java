package se;

import java.util.Objects;

/* JADX INFO: renamed from: se.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C10931e0 extends AbstractC10924c {

    /* JADX INFO: renamed from: a */
    public final a f40454a;

    /* JADX INFO: renamed from: se.e0$a */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f40455b = new a("TINK");

        /* JADX INFO: renamed from: c */
        public static final a f40456c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final a f40457d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f40458a;

        public a(String str) {
            this.f40458a = str;
        }

        public String toString() {
            return this.f40458a;
        }
    }

    public C10931e0(a aVar) {
        this.f40454a = aVar;
    }

    /* JADX INFO: renamed from: b */
    public static C10931e0 m43099b(a aVar) {
        return new C10931e0(aVar);
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f40454a != a.f40457d;
    }

    /* JADX INFO: renamed from: c */
    public a m43100c() {
        return this.f40454a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C10931e0) && ((C10931e0) obj).m43100c() == m43100c();
    }

    public int hashCode() {
        return Objects.hash(C10931e0.class, this.f40454a);
    }

    public String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.f40454a + ")";
    }
}
