package mw;

import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.greenrobot.eventbus.ThreadMode;
import p318nw.InterfaceC9061b;

/* JADX INFO: renamed from: mw.c */
/* JADX INFO: loaded from: classes2.dex */
public class C8426c {

    /* JADX INFO: renamed from: q */
    public static String f32217q = "EventBus";

    /* JADX INFO: renamed from: r */
    public static volatile C8426c f32218r;

    /* JADX INFO: renamed from: s */
    public static final C8427d f32219s = new C8427d();

    /* JADX INFO: renamed from: t */
    public static final Map<Class<?>, List<Class<?>>> f32220t = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, CopyOnWriteArrayList<C8437n>> f32221a;

    /* JADX INFO: renamed from: b */
    public final Map<Object, List<Class<?>>> f32222b;

    /* JADX INFO: renamed from: c */
    public final Map<Class<?>, Object> f32223c;

    /* JADX INFO: renamed from: d */
    public final ThreadLocal<c> f32224d;

    /* JADX INFO: renamed from: e */
    public final HandlerC8429f f32225e;

    /* JADX INFO: renamed from: f */
    public final RunnableC8425b f32226f;

    /* JADX INFO: renamed from: g */
    public final RunnableC8424a f32227g;

    /* JADX INFO: renamed from: h */
    public final C8436m f32228h;

    /* JADX INFO: renamed from: i */
    public final ExecutorService f32229i;

    /* JADX INFO: renamed from: j */
    public final boolean f32230j;

    /* JADX INFO: renamed from: k */
    public final boolean f32231k;

    /* JADX INFO: renamed from: l */
    public final boolean f32232l;

    /* JADX INFO: renamed from: m */
    public final boolean f32233m;

    /* JADX INFO: renamed from: n */
    public final boolean f32234n;

    /* JADX INFO: renamed from: o */
    public final boolean f32235o;

    /* JADX INFO: renamed from: p */
    public final int f32236p;

    /* JADX INFO: renamed from: mw.c$a */
    public class a extends ThreadLocal<c> {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c initialValue() {
            return new c();
        }
    }

    /* JADX INFO: renamed from: mw.c$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32238a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f32238a = iArr;
            try {
                iArr[ThreadMode.POSTING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32238a[ThreadMode.MAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32238a[ThreadMode.BACKGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32238a[ThreadMode.ASYNC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: mw.c$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final List<Object> f32239a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public boolean f32240b;

        /* JADX INFO: renamed from: c */
        public boolean f32241c;

        /* JADX INFO: renamed from: d */
        public C8437n f32242d;

        /* JADX INFO: renamed from: e */
        public Object f32243e;

        /* JADX INFO: renamed from: f */
        public boolean f32244f;
    }

    public C8426c() {
        this(f32219s);
    }

    /* JADX INFO: renamed from: a */
    public static void m34650a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m34650a(list, cls.getInterfaces());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C8427d m34651b() {
        return new C8427d();
    }

    /* JADX INFO: renamed from: d */
    public static C8426c m34652d() {
        if (f32218r == null) {
            synchronized (C8426c.class) {
                try {
                    if (f32218r == null) {
                        f32218r = new C8426c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32218r;
    }

    /* JADX INFO: renamed from: i */
    public static List<Class<?>> m34653i(Class<?> cls) {
        List<Class<?>> arrayList;
        Map<Class<?>, List<Class<?>>> map = f32220t;
        synchronized (map) {
            try {
                arrayList = map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        m34650a(arrayList, superclass.getInterfaces());
                    }
                    f32220t.put(cls, arrayList);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final void m34654c(C8437n c8437n, Object obj) {
        if (obj != null) {
            m34662m(c8437n, obj, Looper.getMainLooper() == Looper.myLooper());
        }
    }

    /* JADX INFO: renamed from: e */
    public ExecutorService m34655e() {
        return this.f32229i;
    }

    /* JADX INFO: renamed from: f */
    public final void m34656f(C8437n c8437n, Object obj, Throwable th2) {
        if (!(obj instanceof C8434k)) {
            if (this.f32230j) {
                throw new C8428e("Invoking subscriber failed", th2);
            }
            if (this.f32231k) {
                Log.e(f32217q, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + c8437n.f32290a.getClass(), th2);
            }
            if (this.f32233m) {
                m34659j(new C8434k(this, th2, obj, c8437n.f32290a));
                return;
            }
            return;
        }
        if (this.f32231k) {
            Log.e(f32217q, "SubscriberExceptionEvent subscriber " + c8437n.f32290a.getClass() + " threw an exception", th2);
            C8434k c8434k = (C8434k) obj;
            Log.e(f32217q, "Initial event " + c8434k.f32270c + " caused exception in " + c8434k.f32271d, c8434k.f32269b);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m34657g(C8431h c8431h) {
        Object obj = c8431h.f32263a;
        C8437n c8437n = c8431h.f32264b;
        C8431h.m34671b(c8431h);
        if (c8437n.f32292c) {
            m34658h(c8437n, obj);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m34658h(C8437n c8437n, Object obj) {
        try {
            c8437n.f32291b.f32272a.invoke(c8437n.f32290a, obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalStateException("Unexpected exception", e10);
        } catch (InvocationTargetException e11) {
            m34656f(c8437n, obj, e11.getCause());
        }
    }

    /* JADX INFO: renamed from: j */
    public void m34659j(Object obj) {
        c cVar = this.f32224d.get();
        List<Object> list = cVar.f32239a;
        list.add(obj);
        if (cVar.f32240b) {
            return;
        }
        cVar.f32241c = Looper.getMainLooper() == Looper.myLooper();
        cVar.f32240b = true;
        if (cVar.f32244f) {
            throw new C8428e("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                m34660k(list.remove(0), cVar);
            } catch (Throwable th2) {
                cVar.f32240b = false;
                cVar.f32241c = false;
                throw th2;
            }
        }
        cVar.f32240b = false;
        cVar.f32241c = false;
    }

    /* JADX INFO: renamed from: k */
    public final void m34660k(Object obj, c cVar) {
        boolean zM34661l;
        Class<?> cls = obj.getClass();
        if (this.f32235o) {
            List<Class<?>> listM34653i = m34653i(cls);
            int size = listM34653i.size();
            zM34661l = false;
            for (int i10 = 0; i10 < size; i10++) {
                zM34661l |= m34661l(obj, cVar, listM34653i.get(i10));
            }
        } else {
            zM34661l = m34661l(obj, cVar, cls);
        }
        if (zM34661l) {
            return;
        }
        if (this.f32232l) {
            Log.d(f32217q, "No subscribers registered for event " + cls);
        }
        if (!this.f32234n || cls == C8430g.class || cls == C8434k.class) {
            return;
        }
        m34659j(new C8430g(this, obj));
    }

    /* JADX INFO: renamed from: l */
    public final boolean m34661l(Object obj, c cVar, Class<?> cls) {
        CopyOnWriteArrayList<C8437n> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f32221a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (C8437n c8437n : copyOnWriteArrayList) {
            cVar.f32243e = obj;
            cVar.f32242d = c8437n;
            try {
                m34662m(c8437n, obj, cVar.f32241c);
                boolean z10 = cVar.f32244f;
                cVar.f32243e = null;
                cVar.f32242d = null;
                cVar.f32244f = false;
                if (z10) {
                    return true;
                }
            } catch (Throwable th2) {
                cVar.f32243e = null;
                cVar.f32242d = null;
                cVar.f32244f = false;
                throw th2;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: m */
    public final void m34662m(C8437n c8437n, Object obj, boolean z10) {
        int i10 = b.f32238a[c8437n.f32291b.f32273b.ordinal()];
        if (i10 == 1) {
            m34658h(c8437n, obj);
            return;
        }
        if (i10 == 2) {
            if (z10) {
                m34658h(c8437n, obj);
                return;
            } else {
                this.f32225e.m34669a(c8437n, obj);
                return;
            }
        }
        if (i10 == 3) {
            if (z10) {
                this.f32226f.m34649a(c8437n, obj);
                return;
            } else {
                m34658h(c8437n, obj);
                return;
            }
        }
        if (i10 == 4) {
            this.f32227g.m34648a(c8437n, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + c8437n.f32291b.f32273b);
    }

    /* JADX INFO: renamed from: n */
    public void m34663n(Object obj) {
        List<C8435l> listM34676a = this.f32228h.m34676a(obj.getClass());
        synchronized (this) {
            try {
                Iterator<C8435l> it = listM34676a.iterator();
                while (it.hasNext()) {
                    m34664o(obj, it.next());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m34664o(Object obj, C8435l c8435l) {
        Class<?> cls = c8435l.f32274c;
        C8437n c8437n = new C8437n(obj, c8435l);
        CopyOnWriteArrayList<C8437n> copyOnWriteArrayList = this.f32221a.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f32221a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(c8437n)) {
            throw new C8428e("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i10 = 0; i10 <= size; i10++) {
            if (i10 == size || c8435l.f32275d > copyOnWriteArrayList.get(i10).f32291b.f32275d) {
                copyOnWriteArrayList.add(i10, c8437n);
                break;
            }
        }
        List<Class<?>> arrayList = this.f32222b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f32222b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (c8435l.f32276e) {
            if (!this.f32235o) {
                m34654c(c8437n, this.f32223c.get(cls));
                return;
            }
            for (Map.Entry<Class<?>, Object> entry : this.f32223c.entrySet()) {
                if (cls.isAssignableFrom(entry.getKey())) {
                    m34654c(c8437n, entry.getValue());
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public synchronized void m34665p(Object obj) {
        try {
            List<Class<?>> list = this.f32222b.get(obj);
            if (list != null) {
                Iterator<Class<?>> it = list.iterator();
                while (it.hasNext()) {
                    m34666q(obj, it.next());
                }
                this.f32222b.remove(obj);
            } else {
                Log.w(f32217q, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m34666q(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<C8437n> copyOnWriteArrayList = this.f32221a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i10 = 0;
            while (i10 < size) {
                C8437n c8437n = copyOnWriteArrayList.get(i10);
                if (c8437n.f32290a == obj) {
                    c8437n.f32292c = false;
                    copyOnWriteArrayList.remove(i10);
                    i10--;
                    size--;
                }
                i10++;
            }
        }
    }

    public String toString() {
        return "EventBus[indexCount=" + this.f32236p + ", eventInheritance=" + this.f32235o + "]";
    }

    public C8426c(C8427d c8427d) {
        this.f32224d = new a();
        this.f32221a = new HashMap();
        this.f32222b = new HashMap();
        this.f32223c = new ConcurrentHashMap();
        this.f32225e = new HandlerC8429f(this, Looper.getMainLooper(), 10);
        this.f32226f = new RunnableC8425b(this);
        this.f32227g = new RunnableC8424a(this);
        List<InterfaceC9061b> list = c8427d.f32255j;
        this.f32236p = list != null ? list.size() : 0;
        this.f32228h = new C8436m(c8427d.f32255j, c8427d.f32253h, c8427d.f32252g);
        this.f32231k = c8427d.f32246a;
        this.f32232l = c8427d.f32247b;
        this.f32233m = c8427d.f32248c;
        this.f32234n = c8427d.f32249d;
        this.f32230j = c8427d.f32250e;
        this.f32235o = c8427d.f32251f;
        this.f32229i = c8427d.f32254i;
    }
}
