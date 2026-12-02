package p336og;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;
import ng.AbstractC8715z;
import ng.C8695h0;
import ng.C8711v;
import ng.C8713x;
import ng.InterfaceC8687d0;
import p272lg.AbstractC7542a0;
import p272lg.AbstractC7554l;
import p272lg.C7548f;
import p272lg.C7560r;
import p272lg.C7563u;
import p272lg.InterfaceC7544b0;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C9679i implements InterfaceC7544b0 {

    /* JADX INFO: renamed from: a */
    public final C8711v f36370a;

    /* JADX INFO: renamed from: b */
    public final boolean f36371b;

    /* JADX INFO: renamed from: og.i$a */
    public final class a<K, V> extends AbstractC7542a0<Map<K, V>> {

        /* JADX INFO: renamed from: a */
        public final AbstractC7542a0<K> f36372a;

        /* JADX INFO: renamed from: b */
        public final AbstractC7542a0<V> f36373b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC8687d0<? extends Map<K, V>> f36374c;

        public a(AbstractC7542a0<K> abstractC7542a0, AbstractC7542a0<V> abstractC7542a1, InterfaceC8687d0<? extends Map<K, V>> interfaceC8687d0) {
            this.f36372a = abstractC7542a0;
            this.f36373b = abstractC7542a1;
            this.f36374c = interfaceC8687d0;
        }

        /* JADX INFO: renamed from: a */
        public final String m38777a(AbstractC7554l abstractC7554l) {
            if (!abstractC7554l.m31353t()) {
                if (abstractC7554l.m31351n()) {
                    return "null";
                }
                throw new AssertionError();
            }
            C7560r c7560rM31349h = abstractC7554l.m31349h();
            if (c7560rM31349h.m31373C()) {
                return String.valueOf(c7560rM31349h.mo31341j());
            }
            if (c7560rM31349h.m31372A()) {
                return Boolean.toString(c7560rM31349h.mo31336b());
            }
            if (c7560rM31349h.m31374D()) {
                return c7560rM31349h.mo31342l();
            }
            throw new AssertionError();
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map<K, V> read(C11375a c11375a) throws IOException {
            EnumC11376b enumC11376bMo38746Q = c11375a.mo38746Q();
            if (enumC11376bMo38746Q == EnumC11376b.NULL) {
                c11375a.mo38744K();
                return null;
            }
            Map<K, V> mapMo35613a = this.f36374c.mo35613a();
            if (enumC11376bMo38746Q != EnumC11376b.BEGIN_ARRAY) {
                c11375a.mo38748c();
                while (c11375a.mo38754p()) {
                    AbstractC8715z.f33202a.mo35715a(c11375a);
                    K k10 = this.f36372a.read(c11375a);
                    if (mapMo35613a.put(k10, this.f36373b.read(c11375a)) != null) {
                        throw new C7563u("duplicate key: " + k10);
                    }
                }
                c11375a.mo38750h();
                return mapMo35613a;
            }
            c11375a.mo38747b();
            while (c11375a.mo38754p()) {
                c11375a.mo38747b();
                K k11 = this.f36372a.read(c11375a);
                if (mapMo35613a.put(k11, this.f36373b.read(c11375a)) != null) {
                    throw new C7563u("duplicate key: " + k11);
                }
                c11375a.mo38749g();
            }
            c11375a.mo38749g();
            return mapMo35613a;
        }

        @Override // p272lg.AbstractC7542a0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void write(C11377c c11377c, Map<K, V> map) throws IOException {
            if (map == null) {
                c11377c.mo38775s();
                return;
            }
            if (!C9679i.this.f36371b) {
                c11377c.mo38769e();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    c11377c.mo38774p(String.valueOf(entry.getKey()));
                    this.f36373b.write(c11377c, entry.getValue());
                }
                c11377c.mo38773h();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i10 = 0;
            boolean z10 = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                AbstractC7554l jsonTree = this.f36372a.toJsonTree(entry2.getKey());
                arrayList.add(jsonTree);
                arrayList2.add(entry2.getValue());
                z10 |= jsonTree.m31350m() || jsonTree.m31352q();
            }
            if (!z10) {
                c11377c.mo38769e();
                int size = arrayList.size();
                while (i10 < size) {
                    c11377c.mo38774p(m38777a((AbstractC7554l) arrayList.get(i10)));
                    this.f36373b.write(c11377c, (V) arrayList2.get(i10));
                    i10++;
                }
                c11377c.mo38773h();
                return;
            }
            c11377c.mo38767d();
            int size2 = arrayList.size();
            while (i10 < size2) {
                c11377c.mo38767d();
                C8695h0.m35642b((AbstractC7554l) arrayList.get(i10), c11377c);
                this.f36373b.write(c11377c, (V) arrayList2.get(i10));
                c11377c.mo38772g();
                i10++;
            }
            c11377c.mo38772g();
        }
    }

    public C9679i(C8711v c8711v, boolean z10) {
        this.f36370a = c8711v;
        this.f36371b = z10;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC7542a0<?> m38776a(C7548f c7548f, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? C9686p.f36456f : c7548f.m31298m(C10991a.m43299b(type));
    }

    @Override // p272lg.InterfaceC7544b0
    public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
        Type typeM43303d = c10991a.m43303d();
        Class<? super T> clsM43302c = c10991a.m43302c();
        if (!Map.class.isAssignableFrom(clsM43302c)) {
            return null;
        }
        Type[] typeArrM35697j = C8713x.m35697j(typeM43303d, clsM43302c);
        Type type = typeArrM35697j[0];
        Type type2 = typeArrM35697j[1];
        return new a(new C9685o(c7548f, m38776a(c7548f, type), type), new C9685o(c7548f, c7548f.m31298m(C10991a.m43299b(type2)), type2), this.f36370a.m35679w(c10991a, false));
    }
}
