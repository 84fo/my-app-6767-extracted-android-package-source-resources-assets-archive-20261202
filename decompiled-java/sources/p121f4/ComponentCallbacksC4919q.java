package p121f4;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import androidx.core.view.C0395m;
import androidx.p637lifecycle.AbstractC0676a0;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0685d0;
import androidx.p637lifecycle.C0709o0;
import androidx.p637lifecycle.C0719t0;
import androidx.p637lifecycle.C0720u;
import androidx.p637lifecycle.C14285e1;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0698j;
import androidx.p637lifecycle.InterfaceC0710p;
import androidx.p637lifecycle.InterfaceC0716s;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p095e5.C4069f;
import p095e5.C4071h;
import p095e5.C4076m;
import p095e5.InterfaceC4072i;
import p143g.AbstractC5477d;
import p143g.AbstractC5480g;
import p143g.InterfaceC5475b;
import p143g.InterfaceC5476c;
import p143g.InterfaceC5481h;
import p148g4.C5628c;
import p158h.AbstractC6062a;
import p235k2.AbstractC6966u;
import p235k2.C6948c;
import p263l4.C7434b;
import p263l4.CreationExtras;
import p301n4.AbstractC8602a;
import p446t.InterfaceC11160a;

/* JADX INFO: renamed from: f4.q */
/* JADX INFO: loaded from: classes.dex */
public class ComponentCallbacksC4919q implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC0716s, InterfaceC0683c1, InterfaceC0698j, InterfaceC4072i, InterfaceC5476c {

    /* JADX INFO: renamed from: e0 */
    public static final Object f19900e0 = new Object();

    /* JADX INFO: renamed from: A */
    public int f19901A;

    /* JADX INFO: renamed from: B */
    public String f19902B;

    /* JADX INFO: renamed from: C */
    public boolean f19903C;

    /* JADX INFO: renamed from: D */
    public boolean f19904D;

    /* JADX INFO: renamed from: E */
    public boolean f19905E;

    /* JADX INFO: renamed from: F */
    public boolean f19906F;

    /* JADX INFO: renamed from: G */
    public boolean f19907G;

    /* JADX INFO: renamed from: I */
    public boolean f19909I;

    /* JADX INFO: renamed from: J */
    public ViewGroup f19910J;

    /* JADX INFO: renamed from: K */
    public View f19911K;

    /* JADX INFO: renamed from: L */
    public boolean f19912L;

    /* JADX INFO: renamed from: N */
    public j f19914N;

    /* JADX INFO: renamed from: O */
    public Handler f19915O;

    /* JADX INFO: renamed from: Q */
    public boolean f19917Q;

    /* JADX INFO: renamed from: R */
    public LayoutInflater f19918R;

    /* JADX INFO: renamed from: S */
    public boolean f19919S;

    /* JADX INFO: renamed from: T */
    public String f19920T;

    /* JADX INFO: renamed from: V */
    public C0720u f19922V;

    /* JADX INFO: renamed from: W */
    public C4934x0 f19923W;

    /* JADX INFO: renamed from: Y */
    public C0677a1.c f19925Y;

    /* JADX INFO: renamed from: Z */
    public C4071h f19926Z;

    /* JADX INFO: renamed from: a0 */
    public int f19928a0;

    /* JADX INFO: renamed from: b */
    public Bundle f19929b;

    /* JADX INFO: renamed from: c */
    public SparseArray<Parcelable> f19931c;

    /* JADX INFO: renamed from: d */
    public Bundle f19933d;

    /* JADX INFO: renamed from: e */
    public Boolean f19935e;

    /* JADX INFO: renamed from: g */
    public Bundle f19937g;

    /* JADX INFO: renamed from: h */
    public ComponentCallbacksC4919q f19938h;

    /* JADX INFO: renamed from: j */
    public int f19940j;

    /* JADX INFO: renamed from: l */
    public boolean f19942l;

    /* JADX INFO: renamed from: m */
    public boolean f19943m;

    /* JADX INFO: renamed from: n */
    public boolean f19944n;

    /* JADX INFO: renamed from: o */
    public boolean f19945o;

    /* JADX INFO: renamed from: p */
    public boolean f19946p;

    /* JADX INFO: renamed from: q */
    public boolean f19947q;

    /* JADX INFO: renamed from: r */
    public boolean f19948r;

    /* JADX INFO: renamed from: s */
    public boolean f19949s;

    /* JADX INFO: renamed from: t */
    public boolean f19950t;

    /* JADX INFO: renamed from: u */
    public int f19951u;

    /* JADX INFO: renamed from: v */
    public AbstractC4908k0 f19952v;

    /* JADX INFO: renamed from: w */
    public AbstractC4883a0<?> f19953w;

    /* JADX INFO: renamed from: y */
    public ComponentCallbacksC4919q f19955y;

    /* JADX INFO: renamed from: z */
    public int f19956z;

    /* JADX INFO: renamed from: a */
    public int f19927a = -1;

    /* JADX INFO: renamed from: f */
    @NonNull
    public String f19936f = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: i */
    public String f19939i = null;

    /* JADX INFO: renamed from: k */
    public Boolean f19941k = null;

    /* JADX INFO: renamed from: x */
    @NonNull
    public AbstractC4908k0 f19954x = new C4910l0();

    /* JADX INFO: renamed from: H */
    public boolean f19908H = true;

    /* JADX INFO: renamed from: M */
    public boolean f19913M = true;

    /* JADX INFO: renamed from: P */
    public Runnable f19916P = new b();

    /* JADX INFO: renamed from: U */
    public AbstractC0702l.b f19921U = AbstractC0702l.b.RESUMED;

    /* JADX INFO: renamed from: X */
    public C0685d0<InterfaceC0716s> f19924X = new C0685d0<>();

    /* JADX INFO: renamed from: b0 */
    public final AtomicInteger f19930b0 = new AtomicInteger();

    /* JADX INFO: renamed from: c0 */
    public final ArrayList<l> f19932c0 = new ArrayList<>();

    /* JADX INFO: renamed from: d0 */
    public final l f19934d0 = new c();

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: f4.q$a */
    public class a<I> extends AbstractC5477d<I> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AtomicReference f19957a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC6062a f19958b;

        public a(AtomicReference atomicReference, AbstractC6062a abstractC6062a) {
            this.f19957a = atomicReference;
            this.f19958b = abstractC6062a;
        }

        @Override // p143g.AbstractC5477d
        @NonNull
        /* JADX INFO: renamed from: a */
        public AbstractC6062a<I, ?> mo5385a() {
            return this.f19958b;
        }

        @Override // p143g.AbstractC5477d
        /* JADX INFO: renamed from: c */
        public void mo5386c(I i10, C6948c c6948c) {
            AbstractC5477d abstractC5477d = (AbstractC5477d) this.f19957a.get();
            if (abstractC5477d == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            abstractC5477d.mo5386c(i10, c6948c);
        }

        @Override // p143g.AbstractC5477d
        /* JADX INFO: renamed from: d */
        public void mo5387d() {
            AbstractC5477d abstractC5477d = (AbstractC5477d) this.f19957a.getAndSet(null);
            if (abstractC5477d != null) {
                abstractC5477d.mo5387d();
            }
        }
    }

    /* JADX INFO: renamed from: f4.q$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacksC4919q.this.m23491a2();
        }
    }

    /* JADX INFO: renamed from: f4.q$c */
    public class c extends l {
        public c() {
            super(null);
        }

        @Override // p121f4.ComponentCallbacksC4919q.l
        /* JADX INFO: renamed from: a */
        public void mo23545a() {
            ComponentCallbacksC4919q.this.f19926Z.m20405c();
            C0709o0.m3709c(ComponentCallbacksC4919q.this);
            Bundle bundle = ComponentCallbacksC4919q.this.f19929b;
            ComponentCallbacksC4919q.this.f19926Z.m20406d(bundle != null ? bundle.getBundle("registryState") : null);
        }
    }

    /* JADX INFO: renamed from: f4.q$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacksC4919q.this.m23501j(false);
        }
    }

    /* JADX INFO: renamed from: f4.q$e */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC4890c1 f19963a;

        public e(AbstractC4890c1 abstractC4890c1) {
            this.f19963a = abstractC4890c1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f19963a.m23138y()) {
                this.f19963a.m23129n();
            }
        }
    }

    /* JADX INFO: renamed from: f4.q$f */
    public class f extends AbstractC4933x {
        public f() {
        }

        @Override // p121f4.AbstractC4933x
        /* JADX INFO: renamed from: d */
        public View mo23092d(int i10) {
            View view = ComponentCallbacksC4919q.this.f19911K;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + ComponentCallbacksC4919q.this + " does not have a view");
        }

        @Override // p121f4.AbstractC4933x
        /* JADX INFO: renamed from: e */
        public boolean mo23093e() {
            return ComponentCallbacksC4919q.this.f19911K != null;
        }
    }

    /* JADX INFO: renamed from: f4.q$g */
    public class g implements InterfaceC0710p {
        public g() {
        }

        @Override // androidx.p637lifecycle.InterfaceC0710p
        /* JADX INFO: renamed from: g */
        public void mo3605g(@NonNull InterfaceC0716s interfaceC0716s, @NonNull AbstractC0702l.a aVar) {
            View view;
            if (aVar != AbstractC0702l.a.ON_STOP || (view = ComponentCallbacksC4919q.this.f19911K) == null) {
                return;
            }
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: f4.q$h */
    public class h implements InterfaceC11160a<Void, AbstractC5480g> {
        public h() {
        }

        @Override // p446t.InterfaceC11160a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC5480g apply(Void r10) {
            ComponentCallbacksC4919q componentCallbacksC4919q = ComponentCallbacksC4919q.this;
            Object obj = componentCallbacksC4919q.f19953w;
            return obj instanceof InterfaceC5481h ? ((InterfaceC5481h) obj).getActivityResultRegistry() : componentCallbacksC4919q.m23448H1().getActivityResultRegistry();
        }
    }

    /* JADX INFO: renamed from: f4.q$i */
    public class i extends l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC11160a f19968a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AtomicReference f19969b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ AbstractC6062a f19970c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC5475b f19971d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC11160a interfaceC11160a, AtomicReference atomicReference, AbstractC6062a abstractC6062a, InterfaceC5475b interfaceC5475b) {
            super(null);
            this.f19968a = interfaceC11160a;
            this.f19969b = atomicReference;
            this.f19970c = abstractC6062a;
            this.f19971d = interfaceC5475b;
        }

        @Override // p121f4.ComponentCallbacksC4919q.l
        /* JADX INFO: renamed from: a */
        public void mo23545a() {
            String strM23514o = ComponentCallbacksC4919q.this.m23514o();
            this.f19969b.set(((AbstractC5480g) this.f19968a.apply(null)).m24971n(strM23514o, ComponentCallbacksC4919q.this, this.f19970c, this.f19971d));
        }
    }

    /* JADX INFO: renamed from: f4.q$j */
    public static class j {

        /* JADX INFO: renamed from: a */
        public View f19973a;

        /* JADX INFO: renamed from: b */
        public boolean f19974b;

        /* JADX INFO: renamed from: c */
        public int f19975c;

        /* JADX INFO: renamed from: d */
        public int f19976d;

        /* JADX INFO: renamed from: e */
        public int f19977e;

        /* JADX INFO: renamed from: f */
        public int f19978f;

        /* JADX INFO: renamed from: g */
        public int f19979g;

        /* JADX INFO: renamed from: h */
        public ArrayList<String> f19980h;

        /* JADX INFO: renamed from: i */
        public ArrayList<String> f19981i;

        /* JADX INFO: renamed from: j */
        public Object f19982j = null;

        /* JADX INFO: renamed from: k */
        public Object f19983k;

        /* JADX INFO: renamed from: l */
        public Object f19984l;

        /* JADX INFO: renamed from: m */
        public Object f19985m;

        /* JADX INFO: renamed from: n */
        public Object f19986n;

        /* JADX INFO: renamed from: o */
        public Object f19987o;

        /* JADX INFO: renamed from: p */
        public Boolean f19988p;

        /* JADX INFO: renamed from: q */
        public Boolean f19989q;

        /* JADX INFO: renamed from: r */
        public AbstractC6966u f19990r;

        /* JADX INFO: renamed from: s */
        public AbstractC6966u f19991s;

        /* JADX INFO: renamed from: t */
        public float f19992t;

        /* JADX INFO: renamed from: u */
        public View f19993u;

        /* JADX INFO: renamed from: v */
        public boolean f19994v;

        public j() {
            Object obj = ComponentCallbacksC4919q.f19900e0;
            this.f19983k = obj;
            this.f19984l = null;
            this.f19985m = obj;
            this.f19986n = null;
            this.f19987o = obj;
            this.f19990r = null;
            this.f19991s = null;
            this.f19992t = 1.0f;
            this.f19993u = null;
        }
    }

    /* JADX INFO: renamed from: f4.q$k */
    public static class k extends RuntimeException {
        public k(@NonNull String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: renamed from: f4.q$l */
    public static abstract class l {
        public l() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo23545a();

        public /* synthetic */ l(b bVar) {
            this();
        }
    }

    public ComponentCallbacksC4919q() {
        m23510m0();
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m23428i(ComponentCallbacksC4919q componentCallbacksC4919q) {
        componentCallbacksC4919q.f19923W.m23669e(componentCallbacksC4919q.f19933d);
        componentCallbacksC4919q.f19933d = null;
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: o0 */
    public static ComponentCallbacksC4919q m23429o0(@NonNull Context context, @NonNull String str, Bundle bundle) {
        try {
            ComponentCallbacksC4919q componentCallbacksC4919qNewInstance = C4937z.m23692d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return componentCallbacksC4919qNewInstance;
            }
            bundle.setClassLoader(componentCallbacksC4919qNewInstance.getClass().getClassLoader());
            componentCallbacksC4919qNewInstance.m23463O1(bundle);
            return componentCallbacksC4919qNewInstance;
        } catch (IllegalAccessException e10) {
            throw new k("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (InstantiationException e11) {
            throw new k("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e11);
        } catch (NoSuchMethodException e12) {
            throw new k("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e12);
        } catch (InvocationTargetException e13) {
            throw new k("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e13);
        }
    }

    @Override // p095e5.InterfaceC4072i
    @NonNull
    /* JADX INFO: renamed from: A */
    public final C4069f mo20176A() {
        return this.f19926Z.getSavedStateRegistry();
    }

    @Deprecated
    /* JADX INFO: renamed from: A0 */
    public void mo7007A0(int i10, int i11, Intent intent) {
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i10 + " resultCode: " + i11 + " data: " + intent);
        }
    }

    /* JADX INFO: renamed from: A1 */
    public void m23430A1(Bundle bundle) {
        mo12997b1(bundle);
    }

    /* JADX INFO: renamed from: B */
    public int m23431B() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return 0;
        }
        return jVar.f19976d;
    }

    @Deprecated
    /* JADX INFO: renamed from: B0 */
    public void mo21041B0(@NonNull Activity activity) {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: B1 */
    public void m23432B1() {
        this.f19954x.m23306X0();
        this.f19954x.m23321f0(true);
        this.f19927a = 5;
        this.f19909I = false;
        mo6835c1();
        if (!this.f19909I) {
            throw new C4896e1("Fragment " + this + " did not call through to super.onStart()");
        }
        C0720u c0720u = this.f19922V;
        AbstractC0702l.a aVar = AbstractC0702l.a.ON_START;
        c0720u.m3729j(aVar);
        if (this.f19911K != null) {
            this.f19923W.m23666b(aVar);
        }
        this.f19954x.m23303W();
    }

    /* JADX INFO: renamed from: C */
    public Object m23433C() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        return jVar.f19984l;
    }

    /* JADX INFO: renamed from: C0 */
    public void mo6963C0(@NonNull Context context) {
        this.f19909I = true;
        AbstractC4883a0<?> abstractC4883a0 = this.f19953w;
        Activity activityM23094f = abstractC4883a0 == null ? null : abstractC4883a0.getActivity();
        if (activityM23094f != null) {
            this.f19909I = false;
            mo21041B0(activityM23094f);
        }
    }

    /* JADX INFO: renamed from: C1 */
    public void m23434C1() {
        this.f19954x.m23307Y();
        if (this.f19911K != null) {
            this.f19923W.m23666b(AbstractC0702l.a.ON_STOP);
        }
        this.f19922V.m3729j(AbstractC0702l.a.ON_STOP);
        this.f19927a = 4;
        this.f19909I = false;
        mo6836d1();
        if (this.f19909I) {
            return;
        }
        throw new C4896e1("Fragment " + this + " did not call through to super.onStop()");
    }

    /* JADX INFO: renamed from: D */
    public AbstractC6966u m23435D() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        return jVar.f19991s;
    }

    @Deprecated
    /* JADX INFO: renamed from: D0 */
    public void m23436D0(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
    }

    /* JADX INFO: renamed from: D1 */
    public void m23437D1() {
        Bundle bundle = this.f19929b;
        mo6936e1(this.f19911K, bundle != null ? bundle.getBundle("savedInstanceState") : null);
        this.f19954x.m23309Z();
    }

    /* JADX INFO: renamed from: E */
    public View m23438E() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        return jVar.f19993u;
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m23439E0(@NonNull MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: E1 */
    public void m23440E1() {
        m23509m().f19994v = true;
    }

    /* JADX INFO: renamed from: F */
    public final Object m23441F() {
        AbstractC4883a0<?> abstractC4883a0 = this.f19953w;
        if (abstractC4883a0 == null) {
            return null;
        }
        return abstractC4883a0.mo23099l();
    }

    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(Bundle bundle) {
        this.f19909I = true;
        m23454K1();
        if (this.f19954x.m23298T0(1)) {
            return;
        }
        this.f19954x.m23273G();
    }

    @NonNull
    /* JADX INFO: renamed from: F1 */
    public final <I, O> AbstractC5477d<I> m23442F1(@NonNull AbstractC6062a<I, O> abstractC6062a, @NonNull InterfaceC11160a<Void, AbstractC5480g> interfaceC11160a, @NonNull InterfaceC5475b<O> interfaceC5475b) {
        if (this.f19927a <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            m23445G1(new i(interfaceC11160a, atomicReference, abstractC6062a, interfaceC5475b));
            return new a(atomicReference, abstractC6062a);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: G */
    public LayoutInflater m23443G(Bundle bundle) {
        AbstractC4883a0<?> abstractC4883a0 = this.f19953w;
        if (abstractC4883a0 == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterMo23100m = abstractC4883a0.mo23100m();
        C0395m.m2210a(layoutInflaterMo23100m, this.f19954x.m23264B0());
        return layoutInflaterMo23100m;
    }

    /* JADX INFO: renamed from: G0 */
    public Animation m23444G0(int i10, boolean z10, int i11) {
        return null;
    }

    /* JADX INFO: renamed from: G1 */
    public final void m23445G1(@NonNull l lVar) {
        if (this.f19927a >= 0) {
            lVar.mo23545a();
        } else {
            this.f19932c0.add(lVar);
        }
    }

    /* JADX INFO: renamed from: H */
    public final int m23446H() {
        AbstractC0702l.b bVar = this.f19921U;
        return (bVar == AbstractC0702l.b.INITIALIZED || this.f19955y == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.f19955y.m23446H());
    }

    /* JADX INFO: renamed from: H0 */
    public Animator m23447H0(int i10, boolean z10, int i11) {
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: H1 */
    public final ActivityC4929v m23448H1() {
        ActivityC4929v activityC4929vM23516p = m23516p();
        if (activityC4929vM23516p != null) {
            return activityC4929vM23516p;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    /* JADX INFO: renamed from: I */
    public int m23449I() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return 0;
        }
        return jVar.f19979g;
    }

    @Deprecated
    /* JADX INFO: renamed from: I0 */
    public void m23450I0(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
    }

    @NonNull
    /* JADX INFO: renamed from: I1 */
    public final Context m23451I1() {
        Context contextMo17065v = mo17065v();
        if (contextMo17065v != null) {
            return contextMo17065v;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    /* JADX INFO: renamed from: J */
    public final ComponentCallbacksC4919q m23452J() {
        return this.f19955y;
    }

    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.f19928a0;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: J1 */
    public final View m23453J1() {
        View viewM23502j0 = m23502j0();
        if (viewM23502j0 != null) {
            return viewM23502j0;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    /* JADX INFO: renamed from: K0 */
    public void mo7015K0() {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: K1 */
    public void m23454K1() {
        Bundle bundle;
        Bundle bundle2 = this.f19929b;
        if (bundle2 == null || (bundle = bundle2.getBundle("childFragmentManager")) == null) {
            return;
        }
        this.f19954x.m23341n1(bundle);
        this.f19954x.m23273G();
    }

    @NonNull
    /* JADX INFO: renamed from: L */
    public final AbstractC4908k0 m23455L() {
        AbstractC4908k0 abstractC4908k0 = this.f19952v;
        if (abstractC4908k0 != null) {
            return abstractC4908k0;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Deprecated
    /* JADX INFO: renamed from: L0 */
    public void m23456L0() {
    }

    /* JADX INFO: renamed from: L1 */
    public final void m23457L1() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.f19911K != null) {
            Bundle bundle = this.f19929b;
            m23459M1(bundle != null ? bundle.getBundle("savedInstanceState") : null);
        }
        this.f19929b = null;
    }

    /* JADX INFO: renamed from: M */
    public boolean m23458M() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return false;
        }
        return jVar.f19974b;
    }

    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: M1 */
    public final void m23459M1(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.f19931c;
        if (sparseArray != null) {
            this.f19911K.restoreHierarchyState(sparseArray);
            this.f19931c = null;
        }
        this.f19909I = false;
        mo23410f1(bundle);
        if (this.f19909I) {
            if (this.f19911K != null) {
                this.f19923W.m23666b(AbstractC0702l.a.ON_CREATE);
            }
        } else {
            throw new C4896e1("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    /* JADX INFO: renamed from: N */
    public int m23460N() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return 0;
        }
        return jVar.f19977e;
    }

    /* JADX INFO: renamed from: N0 */
    public void mo6967N0() {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: N1 */
    public void m23461N1(int i10, int i11, int i12, int i13) {
        if (this.f19914N == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        m23509m().f19975c = i10;
        m23509m().f19976d = i11;
        m23509m().f19977e = i12;
        m23509m().f19978f = i13;
    }

    /* JADX INFO: renamed from: O */
    public int m23462O() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return 0;
        }
        return jVar.f19978f;
    }

    @NonNull
    /* JADX INFO: renamed from: O0 */
    public LayoutInflater mo23409O0(Bundle bundle) {
        return m23443G(bundle);
    }

    /* JADX INFO: renamed from: O1 */
    public void m23463O1(Bundle bundle) {
        if (this.f19952v != null && m23535w0()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.f19937g = bundle;
    }

    /* JADX INFO: renamed from: P0 */
    public void mo7018P0(boolean z10) {
    }

    /* JADX INFO: renamed from: P1 */
    public void m23464P1(Object obj) {
        m23509m().f19982j = obj;
    }

    /* JADX INFO: renamed from: Q */
    public float m23465Q() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return 1.0f;
        }
        return jVar.f19992t;
    }

    @Deprecated
    /* JADX INFO: renamed from: Q0 */
    public void m23466Q0(@NonNull Activity activity, @NonNull AttributeSet attributeSet, Bundle bundle) {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m23467Q1(Object obj) {
        m23509m().f19984l = obj;
    }

    /* JADX INFO: renamed from: R */
    public Object m23468R() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f19985m;
        return obj == f19900e0 ? m23433C() : obj;
    }

    /* JADX INFO: renamed from: R0 */
    public void m23469R0(@NonNull Context context, @NonNull AttributeSet attributeSet, Bundle bundle) {
        this.f19909I = true;
        AbstractC4883a0<?> abstractC4883a0 = this.f19953w;
        Activity activityM23094f = abstractC4883a0 == null ? null : abstractC4883a0.getActivity();
        if (activityM23094f != null) {
            this.f19909I = false;
            m23466Q0(activityM23094f, attributeSet, bundle);
        }
    }

    /* JADX INFO: renamed from: R1 */
    public void m23470R1(View view) {
        m23509m().f19993u = view;
    }

    @NonNull
    /* JADX INFO: renamed from: S */
    public final Resources m23471S() {
        return m23451I1().getResources();
    }

    /* JADX INFO: renamed from: S0 */
    public void m23472S0(boolean z10) {
    }

    /* JADX INFO: renamed from: S1 */
    public void m23473S1(int i10) {
        if (this.f19914N == null && i10 == 0) {
            return;
        }
        m23509m();
        this.f19914N.f19979g = i10;
    }

    @Deprecated
    /* JADX INFO: renamed from: T0 */
    public boolean m23474T0(@NonNull MenuItem menuItem) {
        return false;
    }

    /* JADX INFO: renamed from: T1 */
    public void m23475T1(boolean z10) {
        if (this.f19914N == null) {
            return;
        }
        m23509m().f19974b = z10;
    }

    @Deprecated
    /* JADX INFO: renamed from: U */
    public final boolean m23476U() {
        C5628c.m25508h(this);
        return this.f19905E;
    }

    @Deprecated
    /* JADX INFO: renamed from: U0 */
    public void m23477U0(@NonNull Menu menu) {
    }

    /* JADX INFO: renamed from: U1 */
    public void m23478U1(float f10) {
        m23509m().f19992t = f10;
    }

    /* JADX INFO: renamed from: V0 */
    public void mo6968V0() {
        this.f19909I = true;
    }

    @Deprecated
    /* JADX INFO: renamed from: V1 */
    public void m23479V1(boolean z10) {
        C5628c.m25510j(this);
        this.f19905E = z10;
        AbstractC4908k0 abstractC4908k0 = this.f19952v;
        if (abstractC4908k0 == null) {
            this.f19906F = true;
        } else if (z10) {
            abstractC4908k0.m23339n(this);
        } else {
            abstractC4908k0.m23335l1(this);
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0698j
    @NonNull
    /* JADX INFO: renamed from: W */
    public C0677a1.c mo3661W() {
        Application application;
        if (this.f19952v == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.f19925Y == null) {
            Context applicationContext = m23451I1().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && AbstractC4908k0.m23245N0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + m23451I1().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.f19925Y = new C0719t0(application, this, m23527t());
        }
        return this.f19925Y;
    }

    /* JADX INFO: renamed from: W0 */
    public void m23480W0(boolean z10) {
    }

    /* JADX INFO: renamed from: W1 */
    public void m23481W1(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        m23509m();
        j jVar = this.f19914N;
        jVar.f19980h = arrayList;
        jVar.f19981i = arrayList2;
    }

    /* JADX INFO: renamed from: X */
    public Object m23482X() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f19983k;
        return obj == f19900e0 ? m23540y() : obj;
    }

    @Deprecated
    /* JADX INFO: renamed from: X0 */
    public void m23483X0(@NonNull Menu menu) {
    }

    /* JADX INFO: renamed from: X1 */
    public void m23484X1(@NonNull Intent intent) {
        m23486Y1(intent, null);
    }

    @Override // androidx.p637lifecycle.InterfaceC0698j
    @NonNull
    /* JADX INFO: renamed from: Y */
    public CreationExtras mo3662Y() {
        Application application;
        Context applicationContext = m23451I1().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + m23451I1().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C7434b c7434b = new C7434b();
        if (application != null) {
            c7434b.m31020c(C0677a1.a.f2958h, application);
        }
        c7434b.m31020c(C0709o0.f3061a, this);
        c7434b.m31020c(C0709o0.f3062b, this);
        if (m23527t() != null) {
            c7434b.m31020c(C0709o0.f3063c, m23527t());
        }
        return c7434b;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m23485Y0(boolean z10) {
    }

    /* JADX INFO: renamed from: Y1 */
    public void m23486Y1(@NonNull Intent intent, Bundle bundle) {
        AbstractC4883a0<?> abstractC4883a0 = this.f19953w;
        if (abstractC4883a0 != null) {
            abstractC4883a0.m23101n(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    /* JADX INFO: renamed from: Z */
    public Object m23487Z() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        return jVar.f19986n;
    }

    @Deprecated
    /* JADX INFO: renamed from: Z0 */
    public void m23488Z0(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
    }

    @Deprecated
    /* JADX INFO: renamed from: Z1 */
    public void m23489Z1(@NonNull Intent intent, int i10, Bundle bundle) {
        if (this.f19953w != null) {
            m23455L().m23302V0(this, intent, i10, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Override // androidx.p637lifecycle.InterfaceC0716s
    @NonNull
    /* JADX INFO: renamed from: a */
    public AbstractC0702l mo3649a() {
        return this.f19922V;
    }

    /* JADX INFO: renamed from: a0 */
    public Object m23490a0() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        Object obj = jVar.f19987o;
        return obj == f19900e0 ? m23487Z() : obj;
    }

    /* JADX INFO: renamed from: a1 */
    public void mo6969a1() {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: a2 */
    public void m23491a2() {
        if (this.f19914N == null || !m23509m().f19994v) {
            return;
        }
        if (this.f19953w == null) {
            m23509m().f19994v = false;
        } else if (Looper.myLooper() != this.f19953w.getHandler().getLooper()) {
            this.f19953w.getHandler().postAtFrontOfQueue(new d());
        } else {
            m23501j(true);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: b0 */
    public ArrayList<String> m23492b0() {
        ArrayList<String> arrayList;
        j jVar = this.f19914N;
        return (jVar == null || (arrayList = jVar.f19980h) == null) ? new ArrayList<>() : arrayList;
    }

    /* JADX INFO: renamed from: b1 */
    public void mo12997b1(@NonNull Bundle bundle) {
    }

    @NonNull
    /* JADX INFO: renamed from: c0 */
    public ArrayList<String> m23493c0() {
        ArrayList<String> arrayList;
        j jVar = this.f19914N;
        return (jVar == null || (arrayList = jVar.f19981i) == null) ? new ArrayList<>() : arrayList;
    }

    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        this.f19909I = true;
    }

    @NonNull
    /* JADX INFO: renamed from: d0 */
    public final String m23494d0(int i10) {
        return m23471S().getString(i10);
    }

    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NonNull View view, Bundle bundle) {
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @NonNull
    /* JADX INFO: renamed from: f0 */
    public final String m23495f0(int i10, Object... objArr) {
        return m23471S().getString(i10, objArr);
    }

    /* JADX INFO: renamed from: f1 */
    public void mo23410f1(Bundle bundle) {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: g1 */
    public void m23496g1(Bundle bundle) {
        this.f19954x.m23306X0();
        this.f19927a = 3;
        this.f19909I = false;
        mo6943z0(bundle);
        if (this.f19909I) {
            m23457L1();
            this.f19954x.m23265C();
        } else {
            throw new C4896e1("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    @Override // p143g.InterfaceC5476c
    @NonNull
    /* JADX INFO: renamed from: h */
    public final <I, O> AbstractC5477d<I> mo20193h(@NonNull AbstractC6062a<I, O> abstractC6062a, @NonNull InterfaceC5475b<O> interfaceC5475b) {
        return m23442F1(abstractC6062a, new h(), interfaceC5475b);
    }

    /* JADX INFO: renamed from: h0 */
    public final String m23497h0() {
        return this.f19902B;
    }

    /* JADX INFO: renamed from: h1 */
    public void m23498h1() {
        ArrayList<l> arrayList = this.f19932c0;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            l lVar = arrayList.get(i10);
            i10++;
            lVar.mo23545a();
        }
        this.f19932c0.clear();
        this.f19954x.m23344p(this.f19953w, mo23416k(), this);
        this.f19927a = 0;
        this.f19909I = false;
        mo6963C0(this.f19953w.getContext());
        if (this.f19909I) {
            this.f19952v.m23284M(this);
            this.f19954x.m23267D();
        } else {
            throw new C4896e1("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* JADX INFO: renamed from: i0 */
    public final ComponentCallbacksC4919q m23499i0(boolean z10) {
        String str;
        if (z10) {
            C5628c.m25509i(this);
        }
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f19938h;
        if (componentCallbacksC4919q != null) {
            return componentCallbacksC4919q;
        }
        AbstractC4908k0 abstractC4908k0 = this.f19952v;
        if (abstractC4908k0 == null || (str = this.f19939i) == null) {
            return null;
        }
        return abstractC4908k0.m23331k0(str);
    }

    /* JADX INFO: renamed from: i1 */
    public void m23500i1(@NonNull Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    /* JADX INFO: renamed from: j */
    public void m23501j(boolean z10) {
        ViewGroup viewGroup;
        AbstractC4908k0 abstractC4908k0;
        j jVar = this.f19914N;
        if (jVar != null) {
            jVar.f19994v = false;
        }
        if (this.f19911K == null || (viewGroup = this.f19910J) == null || (abstractC4908k0 = this.f19952v) == null) {
            return;
        }
        AbstractC4890c1 abstractC4890c1M23114u = AbstractC4890c1.m23114u(viewGroup, abstractC4908k0);
        abstractC4890c1M23114u.m23139z();
        if (z10) {
            this.f19953w.getHandler().post(new e(abstractC4890c1M23114u));
        } else {
            abstractC4890c1M23114u.m23129n();
        }
        Handler handler = this.f19915O;
        if (handler != null) {
            handler.removeCallbacks(this.f19916P);
            this.f19915O = null;
        }
    }

    /* JADX INFO: renamed from: j0 */
    public View m23502j0() {
        return this.f19911K;
    }

    /* JADX INFO: renamed from: j1 */
    public boolean m23503j1(@NonNull MenuItem menuItem) {
        if (this.f19903C) {
            return false;
        }
        if (m23439E0(menuItem)) {
            return true;
        }
        return this.f19954x.m23271F(menuItem);
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public AbstractC4933x mo23416k() {
        return new f();
    }

    @NonNull
    /* JADX INFO: renamed from: k0 */
    public InterfaceC0716s m23504k0() {
        C4934x0 c4934x0 = this.f19923W;
        if (c4934x0 != null) {
            return c4934x0;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner for " + this + " when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    /* JADX INFO: renamed from: k1 */
    public void m23505k1(Bundle bundle) {
        this.f19954x.m23306X0();
        this.f19927a = 1;
        this.f19909I = false;
        this.f19922V.mo3678a(new g());
        mo6933F0(bundle);
        this.f19919S = true;
        if (this.f19909I) {
            this.f19922V.m3729j(AbstractC0702l.a.ON_CREATE);
            return;
        }
        throw new C4896e1("Fragment " + this + " did not call through to super.onCreate()");
    }

    /* JADX INFO: renamed from: l */
    public void mo23506l(@NonNull String str, FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f19956z));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f19901A));
        printWriter.print(" mTag=");
        printWriter.println(this.f19902B);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f19927a);
        printWriter.print(" mWho=");
        printWriter.print(this.f19936f);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f19951u);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f19942l);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f19943m);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f19946p);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f19947q);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.f19903C);
        printWriter.print(" mDetached=");
        printWriter.print(this.f19904D);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.f19908H);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.f19907G);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f19905E);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.f19913M);
        if (this.f19952v != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f19952v);
        }
        if (this.f19953w != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f19953w);
        }
        if (this.f19955y != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.f19955y);
        }
        if (this.f19937g != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f19937g);
        }
        if (this.f19929b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f19929b);
        }
        if (this.f19931c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f19931c);
        }
        if (this.f19933d != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.f19933d);
        }
        ComponentCallbacksC4919q componentCallbacksC4919qM23499i0 = m23499i0(false);
        if (componentCallbacksC4919qM23499i0 != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(componentCallbacksC4919qM23499i0);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f19940j);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(m23458M());
        if (m23537x() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(m23537x());
        }
        if (m23431B() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(m23431B());
        }
        if (m23460N() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(m23460N());
        }
        if (m23462O() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(m23462O());
        }
        if (this.f19910J != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.f19910J);
        }
        if (this.f19911K != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.f19911K);
        }
        if (m23524s() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(m23524s());
        }
        if (mo17065v() != null) {
            AbstractC8602a.m35419b(this).mo35420a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f19954x + ":");
        this.f19954x.m23313b0(str + "  ", fileDescriptor, printWriter, strArr);
    }

    @NonNull
    /* JADX INFO: renamed from: l0 */
    public AbstractC0676a0<InterfaceC0716s> m23507l0() {
        return this.f19924X;
    }

    /* JADX INFO: renamed from: l1 */
    public boolean m23508l1(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.f19903C) {
            return false;
        }
        if (this.f19907G && this.f19908H) {
            m23450I0(menu, menuInflater);
            z10 = true;
        }
        return this.f19954x.m23275H(menu, menuInflater) | z10;
    }

    /* JADX INFO: renamed from: m */
    public final j m23509m() {
        if (this.f19914N == null) {
            this.f19914N = new j();
        }
        return this.f19914N;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m23510m0() {
        this.f19922V = new C0720u(this);
        this.f19926Z = C4071h.m20403a(this);
        this.f19925Y = null;
        if (this.f19932c0.contains(this.f19934d0)) {
            return;
        }
        m23445G1(this.f19934d0);
    }

    /* JADX INFO: renamed from: m1 */
    public void mo23418m1(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f19954x.m23306X0();
        this.f19950t = true;
        this.f19923W = new C4934x0(this, mo3632w(), new Runnable() { // from class: f4.p
            @Override // java.lang.Runnable
            public final void run() {
                ComponentCallbacksC4919q.m23428i(this.f19899a);
            }
        });
        View viewMo6840J0 = mo6840J0(layoutInflater, viewGroup, bundle);
        this.f19911K = viewMo6840J0;
        if (viewMo6840J0 == null) {
            if (this.f19923W.m23668d()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.f19923W = null;
            return;
        }
        this.f19923W.m23667c();
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "Setting ViewLifecycleOwner on View " + this.f19911K + " for Fragment " + this);
        }
        androidx.p637lifecycle.View.m3642b(this.f19911K, this.f19923W);
        C14285e1.m3643a(this.f19911K, this.f19923W);
        C4076m.m20419b(this.f19911K, this.f19923W);
        this.f19924X.mo3601o(this.f19923W);
    }

    /* JADX INFO: renamed from: n */
    public ComponentCallbacksC4919q m23511n(@NonNull String str) {
        return str.equals(this.f19936f) ? this : this.f19954x.m23343o0(str);
    }

    /* JADX INFO: renamed from: n0 */
    public void m23512n0() {
        m23510m0();
        this.f19920T = this.f19936f;
        this.f19936f = UUID.randomUUID().toString();
        this.f19942l = false;
        this.f19943m = false;
        this.f19946p = false;
        this.f19947q = false;
        this.f19949s = false;
        this.f19951u = 0;
        this.f19952v = null;
        this.f19954x = new C4910l0();
        this.f19953w = null;
        this.f19956z = 0;
        this.f19901A = 0;
        this.f19902B = null;
        this.f19903C = false;
        this.f19904D = false;
    }

    /* JADX INFO: renamed from: n1 */
    public void m23513n1() {
        this.f19954x.m23276I();
        this.f19922V.m3729j(AbstractC0702l.a.ON_DESTROY);
        this.f19927a = 0;
        this.f19909I = false;
        this.f19919S = false;
        mo7015K0();
        if (this.f19909I) {
            return;
        }
        throw new C4896e1("Fragment " + this + " did not call through to super.onDestroy()");
    }

    @NonNull
    /* JADX INFO: renamed from: o */
    public String m23514o() {
        return "fragment_" + this.f19936f + "_rq#" + this.f19930b0.getAndIncrement();
    }

    /* JADX INFO: renamed from: o1 */
    public void m23515o1() {
        this.f19954x.m23278J();
        if (this.f19911K != null && this.f19923W.mo3649a().getState().m3688b(AbstractC0702l.b.CREATED)) {
            this.f19923W.m23666b(AbstractC0702l.a.ON_DESTROY);
        }
        this.f19927a = 1;
        this.f19909I = false;
        mo7016M0();
        if (this.f19909I) {
            AbstractC8602a.m35419b(this).mo35422d();
            this.f19950t = false;
        } else {
            throw new C4896e1("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        this.f19909I = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(@NonNull ContextMenu contextMenu, @NonNull View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        m23448H1().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: p */
    public final ActivityC4929v m23516p() {
        AbstractC4883a0<?> abstractC4883a0 = this.f19953w;
        if (abstractC4883a0 == null) {
            return null;
        }
        return (ActivityC4929v) abstractC4883a0.getActivity();
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m23517p0() {
        return this.f19953w != null && this.f19942l;
    }

    /* JADX INFO: renamed from: p1 */
    public void m23518p1() {
        this.f19927a = -1;
        this.f19909I = false;
        mo6967N0();
        this.f19918R = null;
        if (this.f19909I) {
            if (this.f19954x.m23285M0()) {
                return;
            }
            this.f19954x.m23276I();
            this.f19954x = new C4910l0();
            return;
        }
        throw new C4896e1("Fragment " + this + " did not call through to super.onDetach()");
    }

    /* JADX INFO: renamed from: q */
    public boolean m23519q() {
        Boolean bool;
        j jVar = this.f19914N;
        if (jVar == null || (bool = jVar.f19989q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    @NonNull
    /* JADX INFO: renamed from: q1 */
    public LayoutInflater m23520q1(Bundle bundle) {
        LayoutInflater layoutInflaterMo23409O0 = mo23409O0(bundle);
        this.f19918R = layoutInflaterMo23409O0;
        return layoutInflaterMo23409O0;
    }

    /* JADX INFO: renamed from: r */
    public boolean m23521r() {
        Boolean bool;
        j jVar = this.f19914N;
        if (jVar == null || (bool = jVar.f19988p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: r0 */
    public final boolean m23522r0() {
        if (this.f19903C) {
            return true;
        }
        AbstractC4908k0 abstractC4908k0 = this.f19952v;
        return abstractC4908k0 != null && abstractC4908k0.m23292Q0(this.f19955y);
    }

    /* JADX INFO: renamed from: r1 */
    public void m23523r1() {
        onLowMemory();
    }

    /* JADX INFO: renamed from: s */
    public View m23524s() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        return jVar.f19973a;
    }

    /* JADX INFO: renamed from: s0 */
    public final boolean m23525s0() {
        return this.f19951u > 0;
    }

    /* JADX INFO: renamed from: s1 */
    public void m23526s1(boolean z10) {
        m23472S0(z10);
    }

    @Deprecated
    public void startActivityForResult(@NonNull Intent intent, int i10) {
        m23489Z1(intent, i10, null);
    }

    /* JADX INFO: renamed from: t */
    public final Bundle m23527t() {
        return this.f19937g;
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m23528t0() {
        if (!this.f19908H) {
            return false;
        }
        AbstractC4908k0 abstractC4908k0 = this.f19952v;
        return abstractC4908k0 == null || abstractC4908k0.m23294R0(this.f19955y);
    }

    /* JADX INFO: renamed from: t1 */
    public boolean m23529t1(@NonNull MenuItem menuItem) {
        if (this.f19903C) {
            return false;
        }
        if (this.f19907G && this.f19908H && m23474T0(menuItem)) {
            return true;
        }
        return this.f19954x.m23287O(menuItem);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder(Barcode.FORMAT_ITF);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("}");
        sb2.append(" (");
        sb2.append(this.f19936f);
        if (this.f19956z != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f19956z));
        }
        if (this.f19902B != null) {
            sb2.append(" tag=");
            sb2.append(this.f19902B);
        }
        sb2.append(")");
        return sb2.toString();
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public final AbstractC4908k0 m23530u() {
        if (this.f19953w != null) {
            return this.f19954x;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m23531u0() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return false;
        }
        return jVar.f19994v;
    }

    /* JADX INFO: renamed from: u1 */
    public void m23532u1(@NonNull Menu menu) {
        if (this.f19903C) {
            return;
        }
        if (this.f19907G && this.f19908H) {
            m23477U0(menu);
        }
        this.f19954x.m23289P(menu);
    }

    /* JADX INFO: renamed from: v */
    public Context mo17065v() {
        AbstractC4883a0<?> abstractC4883a0 = this.f19953w;
        if (abstractC4883a0 == null) {
            return null;
        }
        return abstractC4883a0.getContext();
    }

    /* JADX INFO: renamed from: v0 */
    public final boolean m23533v0() {
        return this.f19943m;
    }

    /* JADX INFO: renamed from: v1 */
    public void m23534v1() {
        this.f19954x.m23293R();
        if (this.f19911K != null) {
            this.f19923W.m23666b(AbstractC0702l.a.ON_PAUSE);
        }
        this.f19922V.m3729j(AbstractC0702l.a.ON_PAUSE);
        this.f19927a = 6;
        this.f19909I = false;
        mo6968V0();
        if (this.f19909I) {
            return;
        }
        throw new C4896e1("Fragment " + this + " did not call through to super.onPause()");
    }

    @Override // androidx.p637lifecycle.InterfaceC0683c1
    @NonNull
    /* JADX INFO: renamed from: w */
    public C0680b1 mo3632w() {
        if (this.f19952v == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m23446H() != AbstractC0702l.b.INITIALIZED.ordinal()) {
            return this.f19952v.m23277I0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    /* JADX INFO: renamed from: w0 */
    public final boolean m23535w0() {
        AbstractC4908k0 abstractC4908k0 = this.f19952v;
        if (abstractC4908k0 == null) {
            return false;
        }
        return abstractC4908k0.m23300U0();
    }

    /* JADX INFO: renamed from: w1 */
    public void m23536w1(boolean z10) {
        m23480W0(z10);
    }

    /* JADX INFO: renamed from: x */
    public int m23537x() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return 0;
        }
        return jVar.f19975c;
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m23538x0() {
        View view;
        return (!m23517p0() || m23522r0() || (view = this.f19911K) == null || view.getWindowToken() == null || this.f19911K.getVisibility() != 0) ? false : true;
    }

    /* JADX INFO: renamed from: x1 */
    public boolean m23539x1(@NonNull Menu menu) {
        boolean z10 = false;
        if (this.f19903C) {
            return false;
        }
        if (this.f19907G && this.f19908H) {
            m23483X0(menu);
            z10 = true;
        }
        return this.f19954x.m23297T(menu) | z10;
    }

    /* JADX INFO: renamed from: y */
    public Object m23540y() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        return jVar.f19982j;
    }

    /* JADX INFO: renamed from: y0 */
    public void m23541y0() {
        this.f19954x.m23306X0();
    }

    /* JADX INFO: renamed from: y1 */
    public void m23542y1() {
        boolean zM23296S0 = this.f19952v.m23296S0(this);
        Boolean bool = this.f19941k;
        if (bool == null || bool.booleanValue() != zM23296S0) {
            this.f19941k = Boolean.valueOf(zM23296S0);
            m23485Y0(zM23296S0);
            this.f19954x.m23299U();
        }
    }

    /* JADX INFO: renamed from: z */
    public AbstractC6966u m23543z() {
        j jVar = this.f19914N;
        if (jVar == null) {
            return null;
        }
        return jVar.f19990r;
    }

    @Deprecated
    /* JADX INFO: renamed from: z0 */
    public void mo6943z0(Bundle bundle) {
        this.f19909I = true;
    }

    /* JADX INFO: renamed from: z1 */
    public void m23544z1() {
        this.f19954x.m23306X0();
        this.f19954x.m23321f0(true);
        this.f19927a = 7;
        this.f19909I = false;
        mo6969a1();
        if (!this.f19909I) {
            throw new C4896e1("Fragment " + this + " did not call through to super.onResume()");
        }
        C0720u c0720u = this.f19922V;
        AbstractC0702l.a aVar = AbstractC0702l.a.ON_RESUME;
        c0720u.m3729j(aVar);
        if (this.f19911K != null) {
            this.f19923W.m23666b(aVar);
        }
        this.f19954x.m23301V();
    }
}
