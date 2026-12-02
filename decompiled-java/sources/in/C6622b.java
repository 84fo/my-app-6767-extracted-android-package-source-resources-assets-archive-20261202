package in;

import hn.AbstractC6234h;
import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.C6227a0;
import hn.C6236j;
import hn.C6249w;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: in.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6622b<T> implements AbstractC6234h.e {

    /* JADX INFO: renamed from: a */
    public final Class<T> f25447a;

    /* JADX INFO: renamed from: b */
    public final String f25448b;

    /* JADX INFO: renamed from: c */
    public final List<String> f25449c;

    /* JADX INFO: renamed from: d */
    public final List<Type> f25450d;

    /* JADX INFO: renamed from: e */
    public final AbstractC6234h<Object> f25451e;

    /* JADX INFO: renamed from: in.b$a */
    public class a extends AbstractC6234h<Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f25452a;

        public a(Object obj) {
            this.f25452a = obj;
        }

        @Override // hn.AbstractC6234h
        public Object fromJson(AbstractC6239m abstractC6239m) {
            abstractC6239m.mo26955Q();
            return this.f25452a;
        }

        @Override // hn.AbstractC6234h
        public void toJson(AbstractC6246t abstractC6246t, Object obj) {
            throw new IllegalArgumentException("Expected one of " + C6622b.this.f25450d + " but found " + obj + ", a " + obj.getClass() + ". Register this subtype.");
        }
    }

    /* JADX INFO: renamed from: in.b$b */
    public static final class b extends AbstractC6234h<Object> {

        /* JADX INFO: renamed from: a */
        public final String f25454a;

        /* JADX INFO: renamed from: b */
        public final List<String> f25455b;

        /* JADX INFO: renamed from: c */
        public final List<Type> f25456c;

        /* JADX INFO: renamed from: d */
        public final List<AbstractC6234h<Object>> f25457d;

        /* JADX INFO: renamed from: e */
        public final AbstractC6234h<Object> f25458e;

        /* JADX INFO: renamed from: f */
        public final AbstractC6239m.b f25459f;

        /* JADX INFO: renamed from: g */
        public final AbstractC6239m.b f25460g;

        public b(String str, List<String> list, List<Type> list2, List<AbstractC6234h<Object>> list3, AbstractC6234h<Object> abstractC6234h) {
            this.f25454a = str;
            this.f25455b = list;
            this.f25456c = list2;
            this.f25457d = list3;
            this.f25458e = abstractC6234h;
            this.f25459f = AbstractC6239m.b.m26977a(str);
            this.f25460g = AbstractC6239m.b.m26977a((String[]) list.toArray(new String[0]));
        }

        /* JADX INFO: renamed from: a */
        public final int m28036a(AbstractC6239m abstractC6239m) {
            abstractC6239m.mo26959b();
            while (abstractC6239m.mo26963f()) {
                if (abstractC6239m.mo26950I(this.f25459f) != -1) {
                    int iMo26951K = abstractC6239m.mo26951K(this.f25460g);
                    if (iMo26951K != -1 || this.f25458e != null) {
                        return iMo26951K;
                    }
                    throw new C6236j("Expected one of " + this.f25455b + " for key '" + this.f25454a + "' but found '" + abstractC6239m.mo26972s() + "'. Register a subtype for this label.");
                }
                abstractC6239m.mo26954O();
                abstractC6239m.mo26955Q();
            }
            throw new C6236j("Missing label for " + this.f25454a);
        }

        @Override // hn.AbstractC6234h
        public Object fromJson(AbstractC6239m abstractC6239m) throws IOException {
            AbstractC6239m abstractC6239mMo26975y = abstractC6239m.mo26975y();
            abstractC6239mMo26975y.m26952L(false);
            try {
                int iM28036a = m28036a(abstractC6239mMo26975y);
                abstractC6239mMo26975y.close();
                return iM28036a == -1 ? this.f25458e.fromJson(abstractC6239m) : this.f25457d.get(iM28036a).fromJson(abstractC6239m);
            } catch (Throwable th2) {
                abstractC6239mMo26975y.close();
                throw th2;
            }
        }

        @Override // hn.AbstractC6234h
        public void toJson(AbstractC6246t abstractC6246t, Object obj) {
            AbstractC6234h<Object> abstractC6234h;
            int iIndexOf = this.f25456c.indexOf(obj.getClass());
            if (iIndexOf == -1) {
                abstractC6234h = this.f25458e;
                if (abstractC6234h == null) {
                    throw new IllegalArgumentException("Expected one of " + this.f25456c + " but found " + obj + ", a " + obj.getClass() + ". Register this subtype.");
                }
            } else {
                abstractC6234h = this.f25457d.get(iIndexOf);
            }
            abstractC6246t.mo27005c();
            if (abstractC6234h != this.f25458e) {
                abstractC6246t.mo27014o(this.f25454a).mo27001Q(this.f25455b.get(iIndexOf));
            }
            int iM27031b = abstractC6246t.m27031b();
            abstractC6234h.toJson(abstractC6246t, obj);
            abstractC6246t.m27033f(iM27031b);
            abstractC6246t.mo27011g();
        }

        public String toString() {
            return "PolymorphicJsonAdapter(" + this.f25454a + ")";
        }
    }

    public C6622b(Class<T> cls, String str, List<String> list, List<Type> list2, AbstractC6234h<Object> abstractC6234h) {
        this.f25447a = cls;
        this.f25448b = str;
        this.f25449c = list;
        this.f25450d = list2;
        this.f25451e = abstractC6234h;
    }

    /* JADX INFO: renamed from: b */
    public static <T> C6622b<T> m28031b(Class<T> cls, String str) {
        if (cls == null) {
            throw new NullPointerException("baseType == null");
        }
        if (str == null) {
            throw new NullPointerException("labelKey == null");
        }
        List list = Collections.EMPTY_LIST;
        return new C6622b<>(cls, str, list, list, null);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC6234h<Object> m28032a(T t8) {
        return new a(t8);
    }

    /* JADX INFO: renamed from: c */
    public C6622b<T> m28033c(T t8) {
        return m28034d(m28032a(t8));
    }

    @Override // hn.AbstractC6234h.e
    public AbstractC6234h<?> create(Type type, Set<? extends Annotation> set, C6249w c6249w) {
        if (C6227a0.m26928g(type) != this.f25447a || !set.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.f25450d.size());
        int size = this.f25450d.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(c6249w.m27072d(this.f25450d.get(i10)));
        }
        return new b(this.f25448b, this.f25449c, this.f25450d, arrayList, this.f25451e).nullSafe();
    }

    /* JADX INFO: renamed from: d */
    public C6622b<T> m28034d(AbstractC6234h<Object> abstractC6234h) {
        return new C6622b<>(this.f25447a, this.f25448b, this.f25449c, this.f25450d, abstractC6234h);
    }

    /* JADX INFO: renamed from: e */
    public C6622b<T> m28035e(Class<? extends T> cls, String str) {
        if (cls == null) {
            throw new NullPointerException("subtype == null");
        }
        if (str == null) {
            throw new NullPointerException("label == null");
        }
        if (this.f25449c.contains(str)) {
            throw new IllegalArgumentException("Labels must be unique.");
        }
        ArrayList arrayList = new ArrayList(this.f25449c);
        arrayList.add(str);
        ArrayList arrayList2 = new ArrayList(this.f25450d);
        arrayList2.add(cls);
        return new C6622b<>(this.f25447a, this.f25448b, arrayList, arrayList2, this.f25451e);
    }
}
