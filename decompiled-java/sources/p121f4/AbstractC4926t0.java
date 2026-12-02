package p121f4;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.p637lifecycle.AbstractC0702l;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import p148g4.C5628c;

/* JADX INFO: renamed from: f4.t0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4926t0 {

    /* JADX INFO: renamed from: a */
    public final C4937z f20025a;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f20026b;

    /* JADX INFO: renamed from: d */
    public int f20028d;

    /* JADX INFO: renamed from: e */
    public int f20029e;

    /* JADX INFO: renamed from: f */
    public int f20030f;

    /* JADX INFO: renamed from: g */
    public int f20031g;

    /* JADX INFO: renamed from: h */
    public int f20032h;

    /* JADX INFO: renamed from: i */
    public boolean f20033i;

    /* JADX INFO: renamed from: k */
    public String f20035k;

    /* JADX INFO: renamed from: l */
    public int f20036l;

    /* JADX INFO: renamed from: m */
    public CharSequence f20037m;

    /* JADX INFO: renamed from: n */
    public int f20038n;

    /* JADX INFO: renamed from: o */
    public CharSequence f20039o;

    /* JADX INFO: renamed from: p */
    public ArrayList<String> f20040p;

    /* JADX INFO: renamed from: q */
    public ArrayList<String> f20041q;

    /* JADX INFO: renamed from: s */
    public ArrayList<Runnable> f20043s;

    /* JADX INFO: renamed from: c */
    public ArrayList<a> f20027c = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    public boolean f20034j = true;

    /* JADX INFO: renamed from: r */
    public boolean f20042r = false;

    /* JADX INFO: renamed from: f4.t0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f20044a;

        /* JADX INFO: renamed from: b */
        public ComponentCallbacksC4919q f20045b;

        /* JADX INFO: renamed from: c */
        public boolean f20046c;

        /* JADX INFO: renamed from: d */
        public int f20047d;

        /* JADX INFO: renamed from: e */
        public int f20048e;

        /* JADX INFO: renamed from: f */
        public int f20049f;

        /* JADX INFO: renamed from: g */
        public int f20050g;

        /* JADX INFO: renamed from: h */
        public AbstractC0702l.b f20051h;

        /* JADX INFO: renamed from: i */
        public AbstractC0702l.b f20052i;

        public a() {
        }

        public a(int i10, ComponentCallbacksC4919q componentCallbacksC4919q) {
            this.f20044a = i10;
            this.f20045b = componentCallbacksC4919q;
            this.f20046c = false;
            AbstractC0702l.b bVar = AbstractC0702l.b.RESUMED;
            this.f20051h = bVar;
            this.f20052i = bVar;
        }

        public a(int i10, ComponentCallbacksC4919q componentCallbacksC4919q, boolean z10) {
            this.f20044a = i10;
            this.f20045b = componentCallbacksC4919q;
            this.f20046c = z10;
            AbstractC0702l.b bVar = AbstractC0702l.b.RESUMED;
            this.f20051h = bVar;
            this.f20052i = bVar;
        }
    }

    public AbstractC4926t0(@NonNull C4937z c4937z, ClassLoader classLoader) {
        this.f20025a = c4937z;
        this.f20026b = classLoader;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public AbstractC4926t0 m23599b(int i10, @NonNull ComponentCallbacksC4919q componentCallbacksC4919q, String str) {
        mo23083l(i10, componentCallbacksC4919q, str, 1);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final AbstractC4926t0 m23600c(@NonNull ViewGroup viewGroup, @NonNull ComponentCallbacksC4919q componentCallbacksC4919q, String str) {
        componentCallbacksC4919q.f19910J = viewGroup;
        componentCallbacksC4919q.f19948r = true;
        return m23599b(viewGroup.getId(), componentCallbacksC4919q, str);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public AbstractC4926t0 m23601d(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, String str) {
        mo23083l(0, componentCallbacksC4919q, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public void m23602e(a aVar) {
        this.f20027c.add(aVar);
        aVar.f20047d = this.f20028d;
        aVar.f20048e = this.f20029e;
        aVar.f20049f = this.f20030f;
        aVar.f20050g = this.f20031g;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public AbstractC4926t0 m23603f(String str) {
        if (!this.f20034j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f20033i = true;
        this.f20035k = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo23079g();

    /* JADX INFO: renamed from: h */
    public abstract int mo23080h();

    /* JADX INFO: renamed from: i */
    public abstract void mo23081i();

    /* JADX INFO: renamed from: j */
    public abstract void mo23082j();

    @NonNull
    /* JADX INFO: renamed from: k */
    public AbstractC4926t0 m23604k() {
        if (this.f20033i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f20034j = false;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public void mo23083l(int i10, ComponentCallbacksC4919q componentCallbacksC4919q, String str, int i11) {
        String str2 = componentCallbacksC4919q.f19920T;
        if (str2 != null) {
            C5628c.m25506f(componentCallbacksC4919q, str2);
        }
        Class<?> cls = componentCallbacksC4919q.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = componentCallbacksC4919q.f19902B;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + componentCallbacksC4919q + ": was " + componentCallbacksC4919q.f19902B + " now " + str);
            }
            componentCallbacksC4919q.f19902B = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + componentCallbacksC4919q + " with tag " + str + " to container view with no id");
            }
            int i12 = componentCallbacksC4919q.f19956z;
            if (i12 != 0 && i12 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + componentCallbacksC4919q + ": was " + componentCallbacksC4919q.f19956z + " now " + i10);
            }
            componentCallbacksC4919q.f19956z = i10;
            componentCallbacksC4919q.f19901A = i10;
        }
        m23602e(new a(i11, componentCallbacksC4919q));
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public AbstractC4926t0 mo23084m(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        m23602e(new a(3, componentCallbacksC4919q));
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public AbstractC4926t0 m23605n(int i10, @NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        return m23606o(i10, componentCallbacksC4919q, null);
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public AbstractC4926t0 m23606o(int i10, @NonNull ComponentCallbacksC4919q componentCallbacksC4919q, String str) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo23083l(i10, componentCallbacksC4919q, str, 2);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: p */
    public AbstractC4926t0 m23607p(boolean z10, @NonNull Runnable runnable) {
        if (!z10) {
            m23604k();
        }
        if (this.f20043s == null) {
            this.f20043s = new ArrayList<>();
        }
        this.f20043s.add(runnable);
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public AbstractC4926t0 m23608q(int i10, int i11) {
        return m23609r(i10, i11, 0, 0);
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public AbstractC4926t0 m23609r(int i10, int i11, int i12, int i13) {
        this.f20028d = i10;
        this.f20029e = i11;
        this.f20030f = i12;
        this.f20031g = i13;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public AbstractC4926t0 m23610s(boolean z10) {
        this.f20042r = z10;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public AbstractC4926t0 mo23085t(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        m23602e(new a(5, componentCallbacksC4919q));
        return this;
    }
}
