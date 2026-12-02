package hn;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p225jn.C6898c;

/* JADX INFO: renamed from: hn.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C6249w {

    /* JADX INFO: renamed from: e */
    public static final List<AbstractC6234h.e> f23858e;

    /* JADX INFO: renamed from: a */
    public final List<AbstractC6234h.e> f23859a;

    /* JADX INFO: renamed from: b */
    public final int f23860b;

    /* JADX INFO: renamed from: c */
    public final ThreadLocal<d> f23861c = new ThreadLocal<>();

    /* JADX INFO: renamed from: d */
    public final Map<Object, AbstractC6234h<?>> f23862d = new LinkedHashMap();

    /* JADX INFO: renamed from: hn.w$a */
    public class a implements AbstractC6234h.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Type f23863a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC6234h f23864b;

        public a(Type type, AbstractC6234h abstractC6234h) {
            this.f23863a = type;
            this.f23864b = abstractC6234h;
        }

        @Override // hn.AbstractC6234h.e
        public AbstractC6234h<?> create(Type type, Set<? extends Annotation> set, C6249w c6249w) {
            if (set.isEmpty() && C6898c.m28993w(this.f23863a, type)) {
                return this.f23864b;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: hn.w$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<AbstractC6234h.e> f23865a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public int f23866b = 0;

        /* JADX INFO: renamed from: a */
        public b m27077a(AbstractC6234h.e eVar) {
            if (eVar == null) {
                throw new IllegalArgumentException("factory == null");
            }
            List<AbstractC6234h.e> list = this.f23865a;
            int i10 = this.f23866b;
            this.f23866b = i10 + 1;
            list.add(i10, eVar);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public b m27078b(Object obj) {
            if (obj != null) {
                return m27077a(C6226a.m26914c(obj));
            }
            throw new IllegalArgumentException("adapter == null");
        }

        /* JADX INFO: renamed from: c */
        public <T> b m27079c(Type type, AbstractC6234h<T> abstractC6234h) {
            return m27077a(C6249w.m27070h(type, abstractC6234h));
        }

        /* JADX INFO: renamed from: d */
        public C6249w m27080d() {
            return new C6249w(this);
        }
    }

    /* JADX INFO: renamed from: hn.w$c */
    public static final class c<T> extends AbstractC6234h<T> {

        /* JADX INFO: renamed from: a */
        public final Type f23867a;

        /* JADX INFO: renamed from: b */
        public final String f23868b;

        /* JADX INFO: renamed from: c */
        public final Object f23869c;

        /* JADX INFO: renamed from: d */
        public AbstractC6234h<T> f23870d;

        public c(Type type, String str, Object obj) {
            this.f23867a = type;
            this.f23868b = str;
            this.f23869c = obj;
        }

        @Override // hn.AbstractC6234h
        public T fromJson(AbstractC6239m abstractC6239m) {
            AbstractC6234h<T> abstractC6234h = this.f23870d;
            if (abstractC6234h != null) {
                return abstractC6234h.fromJson(abstractC6239m);
            }
            throw new IllegalStateException("JsonAdapter isn't ready");
        }

        @Override // hn.AbstractC6234h
        public void toJson(AbstractC6246t abstractC6246t, T t8) {
            AbstractC6234h<T> abstractC6234h = this.f23870d;
            if (abstractC6234h == null) {
                throw new IllegalStateException("JsonAdapter isn't ready");
            }
            abstractC6234h.toJson(abstractC6246t, t8);
        }

        public String toString() {
            AbstractC6234h<T> abstractC6234h = this.f23870d;
            return abstractC6234h != null ? abstractC6234h.toString() : super.toString();
        }
    }

    /* JADX INFO: renamed from: hn.w$d */
    public final class d {

        /* JADX INFO: renamed from: a */
        public final List<c<?>> f23871a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Deque<c<?>> f23872b = new ArrayDeque();

        /* JADX INFO: renamed from: c */
        public boolean f23873c;

        public d() {
        }

        /* JADX INFO: renamed from: a */
        public <T> void m27081a(AbstractC6234h<T> abstractC6234h) {
            this.f23872b.getLast().f23870d = abstractC6234h;
        }

        /* JADX INFO: renamed from: b */
        public IllegalArgumentException m27082b(IllegalArgumentException illegalArgumentException) {
            if (!this.f23873c) {
                this.f23873c = true;
                if (this.f23872b.size() != 1 || this.f23872b.getFirst().f23868b != null) {
                    StringBuilder sb2 = new StringBuilder(illegalArgumentException.getMessage());
                    Iterator<c<?>> itDescendingIterator = this.f23872b.descendingIterator();
                    while (itDescendingIterator.hasNext()) {
                        c<?> next = itDescendingIterator.next();
                        sb2.append("\nfor ");
                        sb2.append(next.f23867a);
                        if (next.f23868b != null) {
                            sb2.append(' ');
                            sb2.append(next.f23868b);
                        }
                    }
                    return new IllegalArgumentException(sb2.toString(), illegalArgumentException);
                }
            }
            return illegalArgumentException;
        }

        /* JADX INFO: renamed from: c */
        public void m27083c(boolean z10) {
            this.f23872b.removeLast();
            if (this.f23872b.isEmpty()) {
                C6249w.this.f23861c.remove();
                if (z10) {
                    synchronized (C6249w.this.f23862d) {
                        try {
                            int size = this.f23871a.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                c<?> cVar = this.f23871a.get(i10);
                                AbstractC6234h<T> abstractC6234h = (AbstractC6234h) C6249w.this.f23862d.put(cVar.f23869c, cVar.f23870d);
                                if (abstractC6234h != 0) {
                                    cVar.f23870d = abstractC6234h;
                                    C6249w.this.f23862d.put(cVar.f23869c, abstractC6234h);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public <T> AbstractC6234h<T> m27084d(Type type, String str, Object obj) {
            int size = this.f23871a.size();
            for (int i10 = 0; i10 < size; i10++) {
                c<?> cVar = this.f23871a.get(i10);
                if (cVar.f23869c.equals(obj)) {
                    this.f23872b.add(cVar);
                    AbstractC6234h<T> abstractC6234h = (AbstractC6234h<T>) cVar.f23870d;
                    return abstractC6234h != null ? abstractC6234h : cVar;
                }
            }
            c<?> cVar2 = new c<>(type, str, obj);
            this.f23871a.add(cVar2);
            this.f23872b.add(cVar2);
            return null;
        }
    }

    static {
        ArrayList arrayList = new ArrayList(5);
        f23858e = arrayList;
        arrayList.add(C6251y.f23876a);
        arrayList.add(AbstractC6231e.f23745b);
        arrayList.add(C6248v.f23855c);
        arrayList.add(C6228b.f23725c);
        arrayList.add(C6250x.f23875a);
        arrayList.add(C6230d.f23738d);
    }

    public C6249w(b bVar) {
        int size = bVar.f23865a.size();
        List<AbstractC6234h.e> list = f23858e;
        ArrayList arrayList = new ArrayList(size + list.size());
        arrayList.addAll(bVar.f23865a);
        arrayList.addAll(list);
        this.f23859a = Collections.unmodifiableList(arrayList);
        this.f23860b = bVar.f23866b;
    }

    /* JADX INFO: renamed from: h */
    public static <T> AbstractC6234h.e m27070h(Type type, AbstractC6234h<T> abstractC6234h) {
        if (type == null) {
            throw new IllegalArgumentException("type == null");
        }
        if (abstractC6234h != null) {
            return new a(type, abstractC6234h);
        }
        throw new IllegalArgumentException("jsonAdapter == null");
    }

    /* JADX INFO: renamed from: c */
    public <T> AbstractC6234h<T> m27071c(Class<T> cls) {
        return m27073e(cls, C6898c.f27168a);
    }

    /* JADX INFO: renamed from: d */
    public <T> AbstractC6234h<T> m27072d(Type type) {
        return m27073e(type, C6898c.f27168a);
    }

    /* JADX INFO: renamed from: e */
    public <T> AbstractC6234h<T> m27073e(Type type, Set<? extends Annotation> set) {
        return m27074f(type, set, null);
    }

    /* JADX INFO: renamed from: f */
    public <T> AbstractC6234h<T> m27074f(Type type, Set<? extends Annotation> set, String str) {
        if (type == null) {
            throw new NullPointerException("type == null");
        }
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type typeM28986p = C6898c.m28986p(C6898c.m28971a(type));
        Object objM27075g = m27075g(typeM28986p, set);
        synchronized (this.f23862d) {
            try {
                AbstractC6234h<T> abstractC6234h = (AbstractC6234h) this.f23862d.get(objM27075g);
                if (abstractC6234h != null) {
                    return abstractC6234h;
                }
                d dVar = this.f23861c.get();
                if (dVar == null) {
                    dVar = new d();
                    this.f23861c.set(dVar);
                }
                AbstractC6234h<T> abstractC6234hM27084d = dVar.m27084d(typeM28986p, str, objM27075g);
                try {
                    if (abstractC6234hM27084d != null) {
                        dVar.m27083c(false);
                        return abstractC6234hM27084d;
                    }
                    try {
                        int size = this.f23859a.size();
                        for (int i10 = 0; i10 < size; i10++) {
                            AbstractC6234h<T> abstractC6234h2 = (AbstractC6234h<T>) this.f23859a.get(i10).create(typeM28986p, set, this);
                            if (abstractC6234h2 != null) {
                                dVar.m27081a(abstractC6234h2);
                                dVar.m27083c(true);
                                return abstractC6234h2;
                            }
                        }
                        throw new IllegalArgumentException("No JsonAdapter for " + C6898c.m28991u(typeM28986p, set));
                    } catch (IllegalArgumentException e10) {
                        throw dVar.m27082b(e10);
                    }
                } catch (Throwable th2) {
                    dVar.m27083c(false);
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final Object m27075g(Type type, Set<? extends Annotation> set) {
        return set.isEmpty() ? type : Arrays.asList(type, set);
    }

    /* JADX INFO: renamed from: i */
    public <T> AbstractC6234h<T> m27076i(AbstractC6234h.e eVar, Type type, Set<? extends Annotation> set) {
        if (set == null) {
            throw new NullPointerException("annotations == null");
        }
        Type typeM28986p = C6898c.m28986p(C6898c.m28971a(type));
        int iIndexOf = this.f23859a.indexOf(eVar);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Unable to skip past unknown factory " + eVar);
        }
        int size = this.f23859a.size();
        for (int i10 = iIndexOf + 1; i10 < size; i10++) {
            AbstractC6234h<T> abstractC6234h = (AbstractC6234h<T>) this.f23859a.get(i10).create(typeM28986p, set, this);
            if (abstractC6234h != null) {
                return abstractC6234h;
            }
        }
        throw new IllegalArgumentException("No next JsonAdapter for " + C6898c.m28991u(typeM28986p, set));
    }
}
