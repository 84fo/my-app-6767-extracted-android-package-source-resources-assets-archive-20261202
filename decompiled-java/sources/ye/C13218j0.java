package ye;

import cf.C1610j0;
import cf.EnumC1604g0;
import cf.EnumC1622p0;
import gf.C5927a;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import re.AbstractC10697l;
import re.C10687f;

/* JADX INFO: renamed from: ye.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C13218j0<P> {

    /* JADX INFO: renamed from: a */
    public final Map<C5927a, List<c<P>>> f48431a;

    /* JADX INFO: renamed from: b */
    public final List<c<P>> f48432b;

    /* JADX INFO: renamed from: c */
    public final c<P> f48433c;

    /* JADX INFO: renamed from: d */
    public final Class<P> f48434d;

    /* JADX INFO: renamed from: e */
    public final C13233r f48435e;

    /* JADX INFO: renamed from: ye.j0$b */
    public static class b<P> {

        /* JADX INFO: renamed from: a */
        public final Class<P> f48436a;

        /* JADX INFO: renamed from: b */
        public Map<C5927a, List<c<P>>> f48437b;

        /* JADX INFO: renamed from: c */
        public final List<c<P>> f48438c;

        /* JADX INFO: renamed from: d */
        public c<P> f48439d;

        /* JADX INFO: renamed from: e */
        public C13233r f48440e;

        /* JADX INFO: renamed from: a */
        public final b<P> m50542a(P p8, AbstractC10697l abstractC10697l, C1610j0.c cVar, boolean z10) throws GeneralSecurityException {
            if (this.f48437b == null) {
                throw new IllegalStateException("addEntry cannot be called after build");
            }
            if (p8 == null) {
                throw new NullPointerException("`fullPrimitive` must not be null");
            }
            if (cVar.m8606h0() != EnumC1604g0.ENABLED) {
                throw new GeneralSecurityException("only ENABLED key is allowed");
            }
            c<P> cVar2 = new c<>(p8, C5927a.m26152a(C10687f.m42103a(cVar)), cVar.m8606h0(), cVar.m8605g0(), cVar.m8604f0(), cVar.m8603e0().m8509f0(), abstractC10697l);
            C13218j0.m50534j(cVar2, this.f48437b, this.f48438c);
            if (!z10) {
                return this;
            }
            if (this.f48439d != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f48439d = cVar2;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b<P> m50543b(P p8, AbstractC10697l abstractC10697l, C1610j0.c cVar) {
            return m50542a(p8, abstractC10697l, cVar, false);
        }

        /* JADX INFO: renamed from: c */
        public b<P> m50544c(P p8, AbstractC10697l abstractC10697l, C1610j0.c cVar) {
            return m50542a(p8, abstractC10697l, cVar, true);
        }

        /* JADX INFO: renamed from: d */
        public C13218j0<P> m50545d() {
            Map<C5927a, List<c<P>>> map = this.f48437b;
            if (map == null) {
                throw new IllegalStateException("build cannot be called twice");
            }
            C13218j0<P> c13218j0 = new C13218j0<>(map, this.f48438c, this.f48439d, this.f48440e, this.f48436a);
            this.f48437b = null;
            return c13218j0;
        }

        /* JADX INFO: renamed from: e */
        public b<P> m50546e(C13233r c13233r) {
            if (this.f48437b == null) {
                throw new IllegalStateException("setAnnotations cannot be called after build");
            }
            this.f48440e = c13233r;
            return this;
        }

        public b(Class<P> cls) {
            this.f48437b = new HashMap();
            this.f48438c = new ArrayList();
            this.f48436a = cls;
            this.f48440e = C13233r.f48492b;
        }
    }

    /* JADX INFO: renamed from: ye.j0$c */
    public static final class c<P> {

        /* JADX INFO: renamed from: a */
        public final P f48441a;

        /* JADX INFO: renamed from: b */
        public final C5927a f48442b;

        /* JADX INFO: renamed from: c */
        public final EnumC1604g0 f48443c;

        /* JADX INFO: renamed from: d */
        public final EnumC1622p0 f48444d;

        /* JADX INFO: renamed from: e */
        public final int f48445e;

        /* JADX INFO: renamed from: f */
        public final String f48446f;

        /* JADX INFO: renamed from: g */
        public final AbstractC10697l f48447g;

        /* JADX INFO: renamed from: b */
        public P m50548b() {
            return this.f48441a;
        }

        /* JADX INFO: renamed from: c */
        public int m50549c() {
            return this.f48445e;
        }

        /* JADX INFO: renamed from: d */
        public String m50550d() {
            return this.f48446f;
        }

        /* JADX INFO: renamed from: e */
        public final C5927a m50551e() {
            return this.f48442b;
        }

        /* JADX INFO: renamed from: f */
        public EnumC1622p0 m50552f() {
            return this.f48444d;
        }

        /* JADX INFO: renamed from: g */
        public EnumC1604g0 m50553g() {
            return this.f48443c;
        }

        public c(P p8, C5927a c5927a, EnumC1604g0 enumC1604g0, EnumC1622p0 enumC1622p0, int i10, String str, AbstractC10697l abstractC10697l) {
            this.f48441a = p8;
            this.f48442b = c5927a;
            this.f48443c = enumC1604g0;
            this.f48444d = enumC1622p0;
            this.f48445e = i10;
            this.f48446f = str;
            this.f48447g = abstractC10697l;
        }
    }

    /* JADX INFO: renamed from: i */
    public static <P> b<P> m50533i(Class<P> cls) {
        return new b<>(cls);
    }

    /* JADX INFO: renamed from: j */
    public static <P> void m50534j(c<P> cVar, Map<C5927a, List<c<P>>> map, List<c<P>> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cVar);
        List<c<P>> listPut = map.put(cVar.m50551e(), Collections.unmodifiableList(arrayList));
        if (listPut != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(listPut);
            arrayList2.add(cVar);
            map.put(cVar.m50551e(), Collections.unmodifiableList(arrayList2));
        }
        list.add(cVar);
    }

    /* JADX INFO: renamed from: b */
    public Collection<List<c<P>>> m50535b() {
        return this.f48431a.values();
    }

    /* JADX INFO: renamed from: c */
    public C13233r m50536c() {
        return this.f48435e;
    }

    /* JADX INFO: renamed from: d */
    public c<P> m50537d() {
        return this.f48433c;
    }

    /* JADX INFO: renamed from: e */
    public List<c<P>> m50538e(byte[] bArr) {
        List<c<P>> list = this.f48431a.get(C5927a.m26152a(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: f */
    public Class<P> m50539f() {
        return this.f48434d;
    }

    /* JADX INFO: renamed from: g */
    public List<c<P>> m50540g() {
        return m50538e(C10687f.f39701a);
    }

    /* JADX INFO: renamed from: h */
    public boolean m50541h() {
        return !this.f48435e.m50620b().isEmpty();
    }

    public C13218j0(Map<C5927a, List<c<P>>> map, List<c<P>> list, c<P> cVar, C13233r c13233r, Class<P> cls) {
        this.f48431a = map;
        this.f48432b = list;
        this.f48433c = cVar;
        this.f48434d = cls;
        this.f48435e = c13233r;
    }
}
