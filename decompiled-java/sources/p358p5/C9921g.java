package p358p5;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p121f4.AbstractC4932w0;
import p121f4.ComponentCallbacksC4919q;
import p467u2.C11582e;

/* JADX INFO: renamed from: p5.g */
/* JADX INFO: loaded from: classes.dex */
public class C9921g extends AbstractC4932w0 {

    /* JADX INFO: renamed from: p5.g$a */
    public class a extends AbstractC9941q.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f37309a;

        public a(Rect rect) {
            this.f37309a = rect;
        }

        @Override // p358p5.AbstractC9941q.e
        /* JADX INFO: renamed from: a */
        public Rect mo39632a(@NonNull AbstractC9941q abstractC9941q) {
            return this.f37309a;
        }
    }

    /* JADX INFO: renamed from: p5.g$b */
    public class b implements AbstractC9941q.h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f37311a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f37312b;

        public b(View view, ArrayList arrayList) {
            this.f37311a = view;
            this.f37312b = arrayList;
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
            abstractC9941q.mo39592q0(this);
            this.f37311a.setVisibility(8);
            int size = this.f37312b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f37312b.get(i10)).setVisibility(0);
            }
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
            abstractC9941q.mo39592q0(this);
            abstractC9941q.mo39587c(this);
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: f */
        public void mo39562f(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
        }
    }

    /* JADX INFO: renamed from: p5.g$c */
    public class c extends C9948x {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f37314a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f37315b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Object f37316c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ArrayList f37317d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f37318e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ArrayList f37319f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f37314a = obj;
            this.f37315b = arrayList;
            this.f37316c = obj2;
            this.f37317d = arrayList2;
            this.f37318e = obj3;
            this.f37319f = arrayList3;
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
            abstractC9941q.mo39592q0(this);
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
            Object obj = this.f37314a;
            if (obj != null) {
                C9921g.this.m39631E(obj, this.f37315b, null);
            }
            Object obj2 = this.f37316c;
            if (obj2 != null) {
                C9921g.this.m39631E(obj2, this.f37317d, null);
            }
            Object obj3 = this.f37318e;
            if (obj3 != null) {
                C9921g.this.m39631E(obj3, this.f37319f, null);
            }
        }
    }

    /* JADX INFO: renamed from: p5.g$d */
    public class d implements AbstractC9941q.h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f37321a;

        public d(Runnable runnable) {
            this.f37321a = runnable;
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: b */
        public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
            this.f37321a.run();
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: c */
        public void mo39561c(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: f */
        public void mo39562f(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: h */
        public void mo39563h(@NonNull AbstractC9941q abstractC9941q) {
        }

        @Override // p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
        }
    }

    /* JADX INFO: renamed from: p5.g$e */
    public class e extends AbstractC9941q.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f37323a;

        public e(Rect rect) {
            this.f37323a = rect;
        }

        @Override // p358p5.AbstractC9941q.e
        /* JADX INFO: renamed from: a */
        public Rect mo39632a(@NonNull AbstractC9941q abstractC9941q) {
            Rect rect = this.f37323a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f37323a;
        }
    }

    /* JADX INFO: renamed from: C */
    public static /* synthetic */ void m39629C(Runnable runnable, AbstractC9941q abstractC9941q, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            abstractC9941q.cancel();
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: D */
    public static boolean m39630D(AbstractC9941q abstractC9941q) {
        return (AbstractC4932w0.m23656l(abstractC9941q.m39720S()) && AbstractC4932w0.m23656l(abstractC9941q.m39721U()) && AbstractC4932w0.m23656l(abstractC9941q.m39722V())) ? false : true;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: A */
    public void mo23632A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        C9912b0 c9912b0 = (C9912b0) obj;
        if (c9912b0 != null) {
            c9912b0.m39723W().clear();
            c9912b0.m39723W().addAll(arrayList2);
            m39631E(c9912b0, arrayList, arrayList2);
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: B */
    public Object mo23633B(Object obj) {
        if (obj == null) {
            return null;
        }
        C9912b0 c9912b0 = new C9912b0();
        c9912b0.m39574H0((AbstractC9941q) obj);
        return c9912b0;
    }

    /* JADX INFO: renamed from: E */
    public void m39631E(@NonNull Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        AbstractC9941q abstractC9941q = (AbstractC9941q) obj;
        int i10 = 0;
        if (abstractC9941q instanceof C9912b0) {
            C9912b0 c9912b0 = (C9912b0) abstractC9941q;
            int iM39577K0 = c9912b0.m39577K0();
            while (i10 < iM39577K0) {
                m39631E(c9912b0.m39576J0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (m39630D(abstractC9941q)) {
            return;
        }
        List<View> listM39723W = abstractC9941q.m39723W();
        if (listM39723W.size() == arrayList.size() && listM39723W.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                abstractC9941q.mo39588e(arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                abstractC9941q.mo39593r0(arrayList.get(size2));
            }
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: a */
    public void mo23635a(@NonNull Object obj, @NonNull View view) {
        if (obj != null) {
            ((AbstractC9941q) obj).mo39588e(view);
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: b */
    public void mo23636b(@NonNull Object obj, @NonNull ArrayList<View> arrayList) {
        AbstractC9941q abstractC9941q = (AbstractC9941q) obj;
        if (abstractC9941q == null) {
            return;
        }
        int i10 = 0;
        if (abstractC9941q instanceof C9912b0) {
            C9912b0 c9912b0 = (C9912b0) abstractC9941q;
            int iM39577K0 = c9912b0.m39577K0();
            while (i10 < iM39577K0) {
                mo23636b(c9912b0.m39576J0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (m39630D(abstractC9941q) || !AbstractC4932w0.m23656l(abstractC9941q.m39723W())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            abstractC9941q.mo39588e(arrayList.get(i10));
            i10++;
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: c */
    public void mo23657c(@NonNull Object obj) {
        ((InterfaceC9910a0) obj).mo39540d();
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: d */
    public void mo23658d(@NonNull Object obj, @NonNull Runnable runnable) {
        ((InterfaceC9910a0) obj).mo39543l(runnable);
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: e */
    public void mo23637e(@NonNull ViewGroup viewGroup, Object obj) {
        C9949y.m39756a(viewGroup, (AbstractC9941q) obj);
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: g */
    public boolean mo23638g(@NonNull Object obj) {
        return obj instanceof AbstractC9941q;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: h */
    public Object mo23639h(Object obj) {
        if (obj != null) {
            return ((AbstractC9941q) obj).clone();
        }
        return null;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: j */
    public Object mo23659j(@NonNull ViewGroup viewGroup, @NonNull Object obj) {
        return C9949y.m39758c(viewGroup, (AbstractC9941q) obj);
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: m */
    public boolean mo23640m() {
        return true;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: n */
    public boolean mo23641n(@NonNull Object obj) {
        boolean zMo39546c0 = ((AbstractC9941q) obj).mo39546c0();
        if (!zMo39546c0) {
            Log.v("FragmentManager", "Predictive back not available for AndroidX Transition " + obj + ". Please enable seeking support for the designated transition by overriding isSeekingSupported().");
        }
        return zMo39546c0;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: o */
    public Object mo23642o(Object obj, Object obj2, Object obj3) {
        AbstractC9941q abstractC9941qM39583Q0 = (AbstractC9941q) obj;
        AbstractC9941q abstractC9941q = (AbstractC9941q) obj2;
        AbstractC9941q abstractC9941q2 = (AbstractC9941q) obj3;
        if (abstractC9941qM39583Q0 != null && abstractC9941q != null) {
            abstractC9941qM39583Q0 = new C9912b0().m39574H0(abstractC9941qM39583Q0).m39574H0(abstractC9941q).m39583Q0(1);
        } else if (abstractC9941qM39583Q0 == null) {
            abstractC9941qM39583Q0 = abstractC9941q != null ? abstractC9941q : null;
        }
        if (abstractC9941q2 == null) {
            return abstractC9941qM39583Q0;
        }
        C9912b0 c9912b0 = new C9912b0();
        if (abstractC9941qM39583Q0 != null) {
            c9912b0.m39574H0(abstractC9941qM39583Q0);
        }
        c9912b0.m39574H0(abstractC9941q2);
        return c9912b0;
    }

    @Override // p121f4.AbstractC4932w0
    @NonNull
    /* JADX INFO: renamed from: p */
    public Object mo23643p(Object obj, Object obj2, Object obj3) {
        C9912b0 c9912b0 = new C9912b0();
        if (obj != null) {
            c9912b0.m39574H0((AbstractC9941q) obj);
        }
        if (obj2 != null) {
            c9912b0.m39574H0((AbstractC9941q) obj2);
        }
        if (obj3 != null) {
            c9912b0.m39574H0((AbstractC9941q) obj3);
        }
        return c9912b0;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: r */
    public void mo23644r(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList) {
        ((AbstractC9941q) obj).mo39587c(new b(view, arrayList));
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: s */
    public void mo23645s(@NonNull Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((AbstractC9941q) obj).mo39587c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: t */
    public void mo23662t(@NonNull Object obj, float f10) {
        InterfaceC9910a0 interfaceC9910a0 = (InterfaceC9910a0) obj;
        if (interfaceC9910a0.mo39539a()) {
            long jMo39541e = (long) (f10 * interfaceC9910a0.mo39541e());
            if (jMo39541e == 0) {
                jMo39541e = 1;
            }
            if (jMo39541e == interfaceC9910a0.mo39541e()) {
                jMo39541e = interfaceC9910a0.mo39541e() - 1;
            }
            interfaceC9910a0.mo39542i(jMo39541e);
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: u */
    public void mo23646u(@NonNull Object obj, @NonNull Rect rect) {
        if (obj != null) {
            ((AbstractC9941q) obj).mo39601y0(new e(rect));
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: v */
    public void mo23647v(@NonNull Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m23660k(view, rect);
            ((AbstractC9941q) obj).mo39601y0(new a(rect));
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: w */
    public void mo23648w(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, @NonNull Object obj, @NonNull C11582e c11582e, @NonNull Runnable runnable) {
        mo23663x(componentCallbacksC4919q, obj, c11582e, null, runnable);
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: x */
    public void mo23663x(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, @NonNull Object obj, @NonNull C11582e c11582e, final Runnable runnable, @NonNull final Runnable runnable2) {
        final AbstractC9941q abstractC9941q = (AbstractC9941q) obj;
        c11582e.m44980b(new C11582e.a() { // from class: p5.f
            @Override // p467u2.C11582e.a
            public final void onCancel() {
                C9921g.m39629C(runnable, abstractC9941q, runnable2);
            }
        });
        abstractC9941q.mo39587c(new d(runnable2));
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: z */
    public void mo23649z(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList) {
        C9912b0 c9912b0 = (C9912b0) obj;
        List<View> listM39723W = c9912b0.m39723W();
        listM39723W.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC4932w0.m23654f(listM39723W, arrayList.get(i10));
        }
        listM39723W.add(view);
        arrayList.add(view);
        mo23636b(c9912b0, arrayList);
    }
}
