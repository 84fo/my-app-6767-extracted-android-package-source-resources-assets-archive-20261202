package p075df;

import java.util.Objects;

/* JADX INFO: renamed from: df.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C3801i extends AbstractC3784a1 {

    /* JADX INFO: renamed from: a */
    public final a f15950a;

    /* JADX INFO: renamed from: df.i$a */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f15951b = new a("TINK");

        /* JADX INFO: renamed from: c */
        public static final a f15952c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final a f15953d = new a("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final a f15954e = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f15955a;

        public a(String str) {
            this.f15955a = str;
        }

        public String toString() {
            return this.f15955a;
        }
    }

    public C3801i(a aVar) {
        this.f15950a = aVar;
    }

    /* JADX INFO: renamed from: b */
    public static C3801i m19448b(a aVar) {
        return new C3801i(aVar);
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f15950a != a.f15954e;
    }

    /* JADX INFO: renamed from: c */
    public a m19449c() {
        return this.f15950a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C3801i) && ((C3801i) obj).m19449c() == m19449c();
    }

    public int hashCode() {
        return Objects.hash(C3801i.class, this.f15950a);
    }

    public String toString() {
        return "Ed25519 Parameters (variant: " + this.f15950a + ")";
    }
}
