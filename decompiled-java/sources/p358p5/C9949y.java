package p358p5;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p519w1.C12396a;

/* JADX INFO: renamed from: p5.y */
/* JADX INFO: loaded from: classes.dex */
public class C9949y {

    /* JADX INFO: renamed from: a */
    public static AbstractC9941q f37453a = new C9909a();

    /* JADX INFO: renamed from: b */
    public static ThreadLocal<WeakReference<C12396a<ViewGroup, ArrayList<AbstractC9941q>>>> f37454b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c */
    public static ArrayList<ViewGroup> f37455c = new ArrayList<>();

    /* JADX INFO: renamed from: p5.y$a */
    public static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public AbstractC9941q f37456a;

        /* JADX INFO: renamed from: b */
        public ViewGroup f37457b;

        /* JADX INFO: renamed from: p5.y$a$a, reason: collision with other inner class name */
        public class C14203a extends C9948x {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12396a f37458a;

            public C14203a(C12396a c12396a) {
                this.f37458a = c12396a;
            }

            @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
            /* JADX INFO: renamed from: b */
            public void mo39560b(@NonNull AbstractC9941q abstractC9941q) {
                ((ArrayList) this.f37458a.get(a.this.f37457b)).remove(abstractC9941q);
                abstractC9941q.mo39592q0(this);
            }
        }

        public a(AbstractC9941q abstractC9941q, ViewGroup viewGroup) {
            this.f37456a = abstractC9941q;
            this.f37457b = viewGroup;
        }

        /* JADX INFO: renamed from: a */
        public final void m39764a() {
            this.f37457b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f37457b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            m39764a();
            if (!C9949y.f37455c.remove(this.f37457b)) {
                return true;
            }
            C12396a<ViewGroup, ArrayList<AbstractC9941q>> c12396aM39760e = C9949y.m39760e();
            ArrayList<AbstractC9941q> arrayList = c12396aM39760e.get(this.f37457b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                c12396aM39760e.put(this.f37457b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f37456a);
            this.f37456a.mo39587c(new C14203a(c12396aM39760e));
            int i10 = 0;
            this.f37456a.m39738r(this.f37457b, false);
            if (arrayList2 != null) {
                int size = arrayList2.size();
                while (i10 < size) {
                    Object obj = arrayList2.get(i10);
                    i10++;
                    ((AbstractC9941q) obj).mo39594s0(this.f37457b);
                }
            }
            this.f37456a.m39737o0(this.f37457b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            m39764a();
            C9949y.f37455c.remove(this.f37457b);
            ArrayList<AbstractC9941q> arrayList = C9949y.m39760e().get(this.f37457b);
            if (arrayList != null && arrayList.size() > 0) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    AbstractC9941q abstractC9941q = arrayList.get(i10);
                    i10++;
                    abstractC9941q.mo39594s0(this.f37457b);
                }
            }
            this.f37456a.m39739s(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39756a(@NonNull ViewGroup viewGroup, AbstractC9941q abstractC9941q) {
        if (f37455c.contains(viewGroup) || !viewGroup.isLaidOut()) {
            return;
        }
        f37455c.add(viewGroup);
        if (abstractC9941q == null) {
            abstractC9941q = f37453a;
        }
        AbstractC9941q abstractC9941qClone = abstractC9941q.clone();
        m39763h(viewGroup, abstractC9941qClone);
        C9935n.m39676f(viewGroup, null);
        m39762g(viewGroup, abstractC9941qClone);
    }

    /* JADX INFO: renamed from: b */
    public static void m39757b(C9935n c9935n, AbstractC9941q abstractC9941q) {
        ViewGroup viewGroupM39679d = c9935n.m39679d();
        if (f37455c.contains(viewGroupM39679d)) {
            return;
        }
        C9935n c9935nM39675c = C9935n.m39675c(viewGroupM39679d);
        if (abstractC9941q == null) {
            if (c9935nM39675c != null) {
                c9935nM39675c.m39678b();
            }
            c9935n.m39677a();
            return;
        }
        f37455c.add(viewGroupM39679d);
        AbstractC9941q abstractC9941qClone = abstractC9941q.clone();
        if (c9935nM39675c != null && c9935nM39675c.m39680e()) {
            abstractC9941qClone.mo39598v0(true);
        }
        m39763h(viewGroupM39679d, abstractC9941qClone);
        c9935n.m39677a();
        m39762g(viewGroupM39679d, abstractC9941qClone);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC9910a0 m39758c(@NonNull ViewGroup viewGroup, @NonNull AbstractC9941q abstractC9941q) {
        if (f37455c.contains(viewGroup) || !viewGroup.isLaidOut() || Build.VERSION.SDK_INT < 34) {
            return null;
        }
        if (!abstractC9941q.mo39546c0()) {
            throw new IllegalArgumentException("The Transition must support seeking.");
        }
        f37455c.add(viewGroup);
        AbstractC9941q abstractC9941qClone = abstractC9941q.clone();
        C9912b0 c9912b0 = new C9912b0();
        c9912b0.m39574H0(abstractC9941qClone);
        m39763h(viewGroup, c9912b0);
        C9935n.m39676f(viewGroup, null);
        m39762g(viewGroup, c9912b0);
        viewGroup.invalidate();
        return c9912b0.m39741x();
    }

    /* JADX INFO: renamed from: d */
    public static void m39759d(ViewGroup viewGroup) {
        f37455c.remove(viewGroup);
        ArrayList<AbstractC9941q> arrayList = m39760e().get(viewGroup);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (int size = arrayList2.size() - 1; size >= 0; size--) {
            ((AbstractC9941q) arrayList2.get(size)).mo39602z(viewGroup);
        }
    }

    /* JADX INFO: renamed from: e */
    public static C12396a<ViewGroup, ArrayList<AbstractC9941q>> m39760e() {
        C12396a<ViewGroup, ArrayList<AbstractC9941q>> c12396a;
        WeakReference<C12396a<ViewGroup, ArrayList<AbstractC9941q>>> weakReference = f37454b.get();
        if (weakReference != null && (c12396a = weakReference.get()) != null) {
            return c12396a;
        }
        C12396a<ViewGroup, ArrayList<AbstractC9941q>> c12396a2 = new C12396a<>();
        f37454b.set(new WeakReference<>(c12396a2));
        return c12396a2;
    }

    /* JADX INFO: renamed from: f */
    public static void m39761f(@NonNull C9935n c9935n, AbstractC9941q abstractC9941q) {
        m39757b(c9935n, abstractC9941q);
    }

    /* JADX INFO: renamed from: g */
    public static void m39762g(ViewGroup viewGroup, AbstractC9941q abstractC9941q) {
        if (abstractC9941q == null || viewGroup == null) {
            return;
        }
        a aVar = new a(abstractC9941q, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    /* JADX INFO: renamed from: h */
    public static void m39763h(ViewGroup viewGroup, AbstractC9941q abstractC9941q) {
        ArrayList<AbstractC9941q> arrayList = m39760e().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                AbstractC9941q abstractC9941q2 = arrayList.get(i10);
                i10++;
                abstractC9941q2.mo39589n0(viewGroup);
            }
        }
        if (abstractC9941q != null) {
            abstractC9941q.m39738r(viewGroup, true);
        }
        C9935n c9935nM39675c = C9935n.m39675c(viewGroup);
        if (c9935nM39675c != null) {
            c9935nM39675c.m39678b();
        }
    }
}
