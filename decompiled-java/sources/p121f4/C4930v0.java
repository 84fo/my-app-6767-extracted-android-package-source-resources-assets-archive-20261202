package p121f4;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p467u2.C11582e;

/* JADX INFO: renamed from: f4.v0 */
/* JADX INFO: loaded from: classes.dex */
public class C4930v0 extends AbstractC4932w0 {

    /* JADX INFO: renamed from: f4.v0$a */
    public class a extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f20063a;

        public a(Rect rect) {
            this.f20063a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            return this.f20063a;
        }
    }

    /* JADX INFO: renamed from: f4.v0$b */
    public class b implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f20065a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f20066b;

        public b(View view, ArrayList arrayList) {
            this.f20065a = view;
            this.f20066b = arrayList;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
            this.f20065a.setVisibility(8);
            int size = this.f20066b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f20066b.get(i10)).setVisibility(0);
            }
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            transition.removeListener(this);
            transition.addListener(this);
        }
    }

    /* JADX INFO: renamed from: f4.v0$c */
    public class c implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f20068a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f20069b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Object f20070c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ArrayList f20071d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f20072e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ ArrayList f20073f;

        public c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f20068a = obj;
            this.f20069b = arrayList;
            this.f20070c = obj2;
            this.f20071d = arrayList2;
            this.f20072e = obj3;
            this.f20073f = arrayList3;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            transition.removeListener(this);
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            Object obj = this.f20068a;
            if (obj != null) {
                C4930v0.this.m23634D(obj, this.f20069b, null);
            }
            Object obj2 = this.f20070c;
            if (obj2 != null) {
                C4930v0.this.m23634D(obj2, this.f20071d, null);
            }
            Object obj3 = this.f20072e;
            if (obj3 != null) {
                C4930v0.this.m23634D(obj3, this.f20073f, null);
            }
        }
    }

    /* JADX INFO: renamed from: f4.v0$d */
    public class d implements Transition.TransitionListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f20075a;

        public d(Runnable runnable) {
            this.f20075a = runnable;
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.f20075a.run();
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }
    }

    /* JADX INFO: renamed from: f4.v0$e */
    public class e extends Transition.EpicenterCallback {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Rect f20077a;

        public e(Rect rect) {
            this.f20077a = rect;
        }

        @Override // android.transition.Transition.EpicenterCallback
        public Rect onGetEpicenter(Transition transition) {
            Rect rect = this.f20077a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f20077a;
        }
    }

    /* JADX INFO: renamed from: C */
    public static boolean m23631C(Transition transition) {
        return (AbstractC4932w0.m23656l(transition.getTargetIds()) && AbstractC4932w0.m23656l(transition.getTargetNames()) && AbstractC4932w0.m23656l(transition.getTargetTypes())) ? false : true;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: A */
    public void mo23632A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            m23634D(transitionSet, arrayList, arrayList2);
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: B */
    public Object mo23633B(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    /* JADX INFO: renamed from: D */
    public void m23634D(@NonNull Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                m23634D(transitionSet.getTransitionAt(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (m23631C(transition) || (targets = transition.getTargets()) == null || targets.size() != arrayList.size() || !targets.containsAll(arrayList)) {
            return;
        }
        int size = arrayList2 == null ? 0 : arrayList2.size();
        while (i10 < size) {
            transition.addTarget(arrayList2.get(i10));
            i10++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            transition.removeTarget(arrayList.get(size2));
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: a */
    public void mo23635a(@NonNull Object obj, @NonNull View view) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: b */
    public void mo23636b(@NonNull Object obj, @NonNull ArrayList<View> arrayList) {
        Transition transition = (Transition) obj;
        if (transition == null) {
            return;
        }
        int i10 = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i10 < transitionCount) {
                mo23636b(transitionSet.getTransitionAt(i10), arrayList);
                i10++;
            }
            return;
        }
        if (m23631C(transition) || !AbstractC4932w0.m23656l(transition.getTargets())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            transition.addTarget(arrayList.get(i10));
            i10++;
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: e */
    public void mo23637e(@NonNull ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: g */
    public boolean mo23638g(@NonNull Object obj) {
        return obj instanceof Transition;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: h */
    public Object mo23639h(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: m */
    public boolean mo23640m() {
        if (!AbstractC4908k0.m23245N0(4)) {
            return false;
        }
        Log.i("FragmentManager", "Predictive back not available using Framework Transitions. Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: n */
    public boolean mo23641n(@NonNull Object obj) {
        if (!AbstractC4908k0.m23245N0(2)) {
            return false;
        }
        Log.v("FragmentManager", "Predictive back not available for framework transition " + obj + ". Please switch to AndroidX Transition 1.5.0 or higher to enable seeking.");
        return false;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: o */
    public Object mo23642o(Object obj, Object obj2, Object obj3) {
        Transition ordering = (Transition) obj;
        Transition transition = (Transition) obj2;
        Transition transition2 = (Transition) obj3;
        if (ordering != null && transition != null) {
            ordering = new TransitionSet().addTransition(ordering).addTransition(transition).setOrdering(1);
        } else if (ordering == null) {
            ordering = transition != null ? transition : null;
        }
        if (transition2 == null) {
            return ordering;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (ordering != null) {
            transitionSet.addTransition(ordering);
        }
        transitionSet.addTransition(transition2);
        return transitionSet;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: p */
    public Object mo23643p(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: r */
    public void mo23644r(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList) {
        ((Transition) obj).addListener(new b(view, arrayList));
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: s */
    public void mo23645s(@NonNull Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((Transition) obj).addListener(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: u */
    public void mo23646u(@NonNull Object obj, @NonNull Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new e(rect));
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: v */
    public void mo23647v(@NonNull Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            m23660k(view, rect);
            ((Transition) obj).setEpicenterCallback(new a(rect));
        }
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: w */
    public void mo23648w(@NonNull ComponentCallbacksC4919q componentCallbacksC4919q, @NonNull Object obj, @NonNull C11582e c11582e, @NonNull Runnable runnable) {
        ((Transition) obj).addListener(new d(runnable));
    }

    @Override // p121f4.AbstractC4932w0
    /* JADX INFO: renamed from: z */
    public void mo23649z(@NonNull Object obj, @NonNull View view, @NonNull ArrayList<View> arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC4932w0.m23654f(targets, arrayList.get(i10));
        }
        targets.add(view);
        arrayList.add(view);
        mo23636b(transitionSet, arrayList);
    }
}
