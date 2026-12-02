package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0 */
/* JADX INFO: loaded from: classes.dex */
public class C0623k0<K, V> {

    /* JADX INFO: renamed from: a */
    public final a<K, V> f2626a;

    /* JADX INFO: renamed from: b */
    public final K f2627b;

    /* JADX INFO: renamed from: c */
    public final V f2628c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.k0$a */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a */
        public final C0648s1.b f2629a;

        /* JADX INFO: renamed from: b */
        public final K f2630b;

        /* JADX INFO: renamed from: c */
        public final C0648s1.b f2631c;

        /* JADX INFO: renamed from: d */
        public final V f2632d;

        public a(C0648s1.b bVar, K k10, C0648s1.b bVar2, V v8) {
            this.f2629a = bVar;
            this.f2630b = k10;
            this.f2631c = bVar2;
            this.f2632d = v8;
        }
    }

    public C0623k0(C0648s1.b bVar, K k10, C0648s1.b bVar2, V v8) {
        this.f2626a = new a<>(bVar, k10, bVar2, v8);
        this.f2627b = k10;
        this.f2628c = v8;
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> int m3092b(a<K, V> aVar, K k10, V v8) {
        return C0649t.m3305d(aVar.f2629a, 1, k10) + C0649t.m3305d(aVar.f2631c, 2, v8);
    }

    /* JADX INFO: renamed from: d */
    public static <K, V> C0623k0<K, V> m3093d(C0648s1.b bVar, K k10, C0648s1.b bVar2, V v8) {
        return new C0623k0<>(bVar, k10, bVar2, v8);
    }

    /* JADX INFO: renamed from: e */
    public static <K, V> void m3094e(AbstractC0619j abstractC0619j, a<K, V> aVar, K k10, V v8) {
        C0649t.m3302A(abstractC0619j, aVar.f2629a, 1, k10);
        C0649t.m3302A(abstractC0619j, aVar.f2631c, 2, v8);
    }

    /* JADX INFO: renamed from: a */
    public int m3095a(int i10, K k10, V v8) {
        return AbstractC0619j.m2885U(i10) + AbstractC0619j.m2867C(m3092b(this.f2626a, k10, v8));
    }

    /* JADX INFO: renamed from: c */
    public a<K, V> m3096c() {
        return this.f2626a;
    }
}
