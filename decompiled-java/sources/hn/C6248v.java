package hn;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: hn.v */
/* JADX INFO: loaded from: classes2.dex */
public final class C6248v<K, V> extends AbstractC6234h<Map<K, V>> {

    /* JADX INFO: renamed from: c */
    public static final AbstractC6234h.e f23855c = new a();

    /* JADX INFO: renamed from: a */
    public final AbstractC6234h<K> f23856a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6234h<V> f23857b;

    /* JADX INFO: renamed from: hn.v$a */
    public class a implements AbstractC6234h.e {
        @Override // hn.AbstractC6234h.e
        public AbstractC6234h<?> create(Type type, Set<? extends Annotation> set, C6249w c6249w) {
            Class<?> clsM26928g;
            if (!set.isEmpty() || (clsM26928g = C6227a0.m26928g(type)) != Map.class) {
                return null;
            }
            Type[] typeArrM26930i = C6227a0.m26930i(type, clsM26928g);
            return new C6248v(c6249w, typeArrM26930i[0], typeArrM26930i[1]).nullSafe();
        }
    }

    public C6248v(C6249w c6249w, Type type, Type type2) {
        this.f23856a = c6249w.m27072d(type);
        this.f23857b = c6249w.m27072d(type2);
    }

    @Override // hn.AbstractC6234h
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map<K, V> fromJson(AbstractC6239m abstractC6239m) {
        C6247u c6247u = new C6247u();
        abstractC6239m.mo26959b();
        while (abstractC6239m.mo26963f()) {
            abstractC6239m.mo26976z();
            K kFromJson = this.f23856a.fromJson(abstractC6239m);
            V vFromJson = this.f23857b.fromJson(abstractC6239m);
            V vPut = c6247u.put(kFromJson, vFromJson);
            if (vPut != null) {
                throw new C6236j("Map key '" + kFromJson + "' has multiple values at path " + abstractC6239m.m26974x() + ": " + vPut + " and " + vFromJson);
            }
        }
        abstractC6239m.mo26961d();
        return c6247u;
    }

    @Override // hn.AbstractC6234h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(AbstractC6246t abstractC6246t, Map<K, V> map) {
        abstractC6246t.mo27005c();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (entry.getKey() == null) {
                throw new C6236j("Map key is null at " + abstractC6246t.m27041x());
            }
            abstractC6246t.m27039u();
            this.f23856a.toJson(abstractC6246t, entry.getKey());
            this.f23857b.toJson(abstractC6246t, entry.getValue());
        }
        abstractC6246t.mo27011g();
    }

    public String toString() {
        return "JsonAdapter(" + this.f23856a + "=" + this.f23857b + ")";
    }
}
