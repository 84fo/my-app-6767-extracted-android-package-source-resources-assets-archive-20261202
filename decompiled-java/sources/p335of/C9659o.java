package p335of;

import ag.InterfaceC0177b;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p354p1.C9880t;
import p442sf.InterfaceC10990a;
import p560xf.InterfaceC12841c;
import p560xf.InterfaceC12842d;

/* JADX INFO: renamed from: of.o */
/* JADX INFO: loaded from: classes2.dex */
public class C9659o implements InterfaceC9645d, InterfaceC10990a {

    /* JADX INFO: renamed from: i */
    public static final InterfaceC0177b<Set<Object>> f36304i = new InterfaceC0177b() { // from class: of.k
        @Override // ag.InterfaceC0177b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* JADX INFO: renamed from: a */
    public final Map<C9643c<?>, InterfaceC0177b<?>> f36305a;

    /* JADX INFO: renamed from: b */
    public final Map<C9648e0<?>, InterfaceC0177b<?>> f36306b;

    /* JADX INFO: renamed from: c */
    public final Map<C9648e0<?>, C9669y<?>> f36307c;

    /* JADX INFO: renamed from: d */
    public final List<InterfaceC0177b<ComponentRegistrar>> f36308d;

    /* JADX INFO: renamed from: e */
    public Set<String> f36309e;

    /* JADX INFO: renamed from: f */
    public final C9666v f36310f;

    /* JADX INFO: renamed from: g */
    public final AtomicReference<Boolean> f36311g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC9653i f36312h;

    /* JADX INFO: renamed from: of.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Executor f36313a;

        /* JADX INFO: renamed from: b */
        public final List<InterfaceC0177b<ComponentRegistrar>> f36314b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public final List<C9643c<?>> f36315c = new ArrayList();

        /* JADX INFO: renamed from: d */
        public InterfaceC9653i f36316d = InterfaceC9653i.f36296a;

        public b(Executor executor) {
            this.f36313a = executor;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ ComponentRegistrar m38676a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }

        /* JADX INFO: renamed from: b */
        public b m38677b(C9643c<?> c9643c) {
            this.f36315c.add(c9643c);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m38678c(final ComponentRegistrar componentRegistrar) {
            this.f36314b.add(new InterfaceC0177b() { // from class: of.p
                @Override // ag.InterfaceC0177b
                public final Object get() {
                    return C9659o.b.m38676a(componentRegistrar);
                }
            });
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m38679d(Collection<InterfaceC0177b<ComponentRegistrar>> collection) {
            this.f36314b.addAll(collection);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public C9659o m38680e() {
            return new C9659o(this.f36313a, this.f36314b, this.f36315c, this.f36316d);
        }

        /* JADX INFO: renamed from: f */
        public b m38681f(InterfaceC9653i interfaceC9653i) {
            this.f36316d = interfaceC9653i;
            return this;
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m38662h(C9659o c9659o, C9643c c9643c) {
        c9659o.getClass();
        return c9643c.m38620h().create(new C9650f0(c9643c, c9659o));
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ ComponentRegistrar m38664j(ComponentRegistrar componentRegistrar) {
        return componentRegistrar;
    }

    /* JADX INFO: renamed from: l */
    public static b m38666l(Executor executor) {
        return new b(executor);
    }

    /* JADX INFO: renamed from: p */
    public static <T> List<T> m38667p(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    public static Iterable<InterfaceC0177b<ComponentRegistrar>> m38668u(Iterable<ComponentRegistrar> iterable) {
        ArrayList arrayList = new ArrayList();
        for (final ComponentRegistrar componentRegistrar : iterable) {
            arrayList.add(new InterfaceC0177b() { // from class: of.j
                @Override // ag.InterfaceC0177b
                public final Object get() {
                    return C9659o.m38664j(componentRegistrar);
                }
            });
        }
        return arrayList;
    }

    @Override // p335of.InterfaceC9645d
    /* JADX INFO: renamed from: b */
    public synchronized <T> InterfaceC0177b<Set<T>> mo38643b(C9648e0<T> c9648e0) {
        C9669y<?> c9669y = this.f36307c.get(c9648e0);
        if (c9669y != null) {
            return c9669y;
        }
        return (InterfaceC0177b<Set<T>>) f36304i;
    }

    @Override // p335of.InterfaceC9645d
    /* JADX INFO: renamed from: g */
    public synchronized <T> InterfaceC0177b<T> mo38648g(C9648e0<T> c9648e0) {
        C9646d0.m38651c(c9648e0, "Null interface requested.");
        return (InterfaceC0177b) this.f36306b.get(c9648e0);
    }

    /* JADX INFO: renamed from: m */
    public final void m38669m(List<C9643c<?>> list) {
        int i10;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<InterfaceC0177b<ComponentRegistrar>> it = this.f36308d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = it.next().get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f36312h.mo29935a(componentRegistrar));
                        it.remove();
                    }
                } catch (C9667w e10) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            Iterator<C9643c<?>> it2 = list.iterator();
            while (true) {
                i10 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                Object[] array = it2.next().m38622j().toArray();
                int length = array.length;
                while (i10 < length) {
                    Object obj = array[i10];
                    if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (this.f36309e.contains(obj.toString())) {
                            it2.remove();
                            break;
                        }
                        this.f36309e.add(obj.toString());
                    }
                    i10++;
                }
            }
            if (this.f36305a.isEmpty()) {
                C9661q.m38682a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f36305a.keySet());
                arrayList2.addAll(list);
                C9661q.m38682a(arrayList2);
            }
            for (final C9643c<?> c9643c : list) {
                this.f36305a.put(c9643c, new C9668x(new InterfaceC0177b() { // from class: of.l
                    @Override // ag.InterfaceC0177b
                    public final Object get() {
                        return C9659o.m38662h(this.f36298a, c9643c);
                    }
                }));
            }
            arrayList.addAll(m38674s(list));
            arrayList.addAll(m38675t());
            m38673r();
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            ((Runnable) obj2).run();
        }
        m38672q();
    }

    /* JADX INFO: renamed from: n */
    public final void m38670n(Map<C9643c<?>, InterfaceC0177b<?>> map, boolean z10) {
        for (Map.Entry<C9643c<?>, InterfaceC0177b<?>> entry : map.entrySet()) {
            C9643c<?> key = entry.getKey();
            InterfaceC0177b<?> value = entry.getValue();
            if (key.m38624n() || (key.m38625o() && z10)) {
                value.get();
            }
        }
        this.f36310f.m38709d();
    }

    /* JADX INFO: renamed from: o */
    public void m38671o(boolean z10) {
        HashMap map;
        if (C9880t.m39450a(this.f36311g, null, Boolean.valueOf(z10))) {
            synchronized (this) {
                map = new HashMap(this.f36305a);
            }
            m38670n(map, z10);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m38672q() {
        Boolean bool = this.f36311g.get();
        if (bool != null) {
            m38670n(this.f36305a, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m38673r() {
        for (C9643c<?> c9643c : this.f36305a.keySet()) {
            for (C9662r c9662r : c9643c.m38619g()) {
                if (c9662r.m38705f() && !this.f36307c.containsKey(c9662r.m38701b())) {
                    this.f36307c.put(c9662r.m38701b(), C9669y.m38712b(Collections.EMPTY_SET));
                } else if (this.f36306b.containsKey(c9662r.m38701b())) {
                    continue;
                } else {
                    if (c9662r.m38704e()) {
                        throw new C9670z(String.format("Unsatisfied dependency for component %s: %s", c9643c, c9662r.m38701b()));
                    }
                    if (!c9662r.m38705f()) {
                        this.f36306b.put(c9662r.m38701b(), C9644c0.m38640c());
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final List<Runnable> m38674s(List<C9643c<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (C9643c<?> c9643c : list) {
            if (c9643c.m38626p()) {
                final InterfaceC0177b<?> interfaceC0177b = this.f36305a.get(c9643c);
                for (C9648e0<? super Object> c9648e0 : c9643c.m38622j()) {
                    if (this.f36306b.containsKey(c9648e0)) {
                        final C9644c0 c9644c0 = (C9644c0) this.f36306b.get(c9648e0);
                        arrayList.add(new Runnable() { // from class: of.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                c9644c0.m38641d(interfaceC0177b);
                            }
                        });
                    } else {
                        this.f36306b.put(c9648e0, interfaceC0177b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: t */
    public final List<Runnable> m38675t() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<C9643c<?>, InterfaceC0177b<?>> entry : this.f36305a.entrySet()) {
            C9643c<?> key = entry.getKey();
            if (!key.m38626p()) {
                InterfaceC0177b<?> value = entry.getValue();
                for (C9648e0<? super Object> c9648e0 : key.m38622j()) {
                    if (!map.containsKey(c9648e0)) {
                        map.put(c9648e0, new HashSet());
                    }
                    ((Set) map.get(c9648e0)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f36307c.containsKey(entry2.getKey())) {
                final C9669y<?> c9669y = this.f36307c.get(entry2.getKey());
                for (final InterfaceC0177b interfaceC0177b : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: of.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            c9669y.m38713a(interfaceC0177b);
                        }
                    });
                }
            } else {
                this.f36307c.put((C9648e0) entry2.getKey(), C9669y.m38712b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Deprecated
    public C9659o(Executor executor, Iterable<ComponentRegistrar> iterable, C9643c<?>... c9643cArr) {
        this(executor, m38668u(iterable), Arrays.asList(c9643cArr), InterfaceC9653i.f36296a);
    }

    public C9659o(Executor executor, Iterable<InterfaceC0177b<ComponentRegistrar>> iterable, Collection<C9643c<?>> collection, InterfaceC9653i interfaceC9653i) {
        this.f36305a = new HashMap();
        this.f36306b = new HashMap();
        this.f36307c = new HashMap();
        this.f36309e = new HashSet();
        this.f36311g = new AtomicReference<>();
        C9666v c9666v = new C9666v(executor);
        this.f36310f = c9666v;
        this.f36312h = interfaceC9653i;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C9643c.m38618q(c9666v, C9666v.class, InterfaceC12842d.class, InterfaceC12841c.class));
        arrayList.add(C9643c.m38618q(this, InterfaceC10990a.class, new Class[0]));
        for (C9643c<?> c9643c : collection) {
            if (c9643c != null) {
                arrayList.add(c9643c);
            }
        }
        this.f36308d = m38667p(iterable);
        m38669m(arrayList);
    }
}
