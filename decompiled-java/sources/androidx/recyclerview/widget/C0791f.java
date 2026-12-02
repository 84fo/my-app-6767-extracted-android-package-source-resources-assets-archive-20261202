package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f */
/* JADX INFO: loaded from: classes.dex */
public class C0791f extends AbstractC0803r {

    /* JADX INFO: renamed from: s */
    public static TimeInterpolator f3511s;

    /* JADX INFO: renamed from: h */
    public ArrayList<RecyclerView.AbstractC0760g0> f3512h = new ArrayList<>();

    /* JADX INFO: renamed from: i */
    public ArrayList<RecyclerView.AbstractC0760g0> f3513i = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    public ArrayList<j> f3514j = new ArrayList<>();

    /* JADX INFO: renamed from: k */
    public ArrayList<i> f3515k = new ArrayList<>();

    /* JADX INFO: renamed from: l */
    public ArrayList<ArrayList<RecyclerView.AbstractC0760g0>> f3516l = new ArrayList<>();

    /* JADX INFO: renamed from: m */
    public ArrayList<ArrayList<j>> f3517m = new ArrayList<>();

    /* JADX INFO: renamed from: n */
    public ArrayList<ArrayList<i>> f3518n = new ArrayList<>();

    /* JADX INFO: renamed from: o */
    public ArrayList<RecyclerView.AbstractC0760g0> f3519o = new ArrayList<>();

    /* JADX INFO: renamed from: p */
    public ArrayList<RecyclerView.AbstractC0760g0> f3520p = new ArrayList<>();

    /* JADX INFO: renamed from: q */
    public ArrayList<RecyclerView.AbstractC0760g0> f3521q = new ArrayList<>();

    /* JADX INFO: renamed from: r */
    public ArrayList<RecyclerView.AbstractC0760g0> f3522r = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f3523a;

        public a(ArrayList arrayList) {
            this.f3523a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f3523a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                j jVar = (j) obj;
                C0791f.this.m4648S(jVar.f3557a, jVar.f3558b, jVar.f3559c, jVar.f3560d, jVar.f3561e);
            }
            this.f3523a.clear();
            C0791f.this.f3517m.remove(this.f3523a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f3525a;

        public b(ArrayList arrayList) {
            this.f3525a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f3525a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                C0791f.this.m4647R((i) obj);
            }
            this.f3525a.clear();
            C0791f.this.f3518n.remove(this.f3525a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f3527a;

        public c(ArrayList arrayList) {
            this.f3527a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList arrayList = this.f3527a;
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                C0791f.this.m4646Q((RecyclerView.AbstractC0760g0) obj);
            }
            this.f3527a.clear();
            C0791f.this.f3516l.remove(this.f3527a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$d */
    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerView.AbstractC0760g0 f3529a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewPropertyAnimator f3530b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f3531c;

        public d(RecyclerView.AbstractC0760g0 abstractC0760g0, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3529a = abstractC0760g0;
            this.f3530b = viewPropertyAnimator;
            this.f3531c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3530b.setListener(null);
            this.f3531c.setAlpha(1.0f);
            C0791f.this.m4790G(this.f3529a);
            C0791f.this.f3521q.remove(this.f3529a);
            C0791f.this.m4651V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0791f.this.m4791H(this.f3529a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$e */
    public class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerView.AbstractC0760g0 f3533a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f3534b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ViewPropertyAnimator f3535c;

        public e(RecyclerView.AbstractC0760g0 abstractC0760g0, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3533a = abstractC0760g0;
            this.f3534b = view;
            this.f3535c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3534b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3535c.setListener(null);
            C0791f.this.m4784A(this.f3533a);
            C0791f.this.f3519o.remove(this.f3533a);
            C0791f.this.m4651V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0791f.this.m4785B(this.f3533a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$f */
    public class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ RecyclerView.AbstractC0760g0 f3537a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f3538b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f3539c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f3540d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ViewPropertyAnimator f3541e;

        public f(RecyclerView.AbstractC0760g0 abstractC0760g0, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f3537a = abstractC0760g0;
            this.f3538b = i10;
            this.f3539c = view;
            this.f3540d = i11;
            this.f3541e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f3538b != 0) {
                this.f3539c.setTranslationX(0.0f);
            }
            if (this.f3540d != 0) {
                this.f3539c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3541e.setListener(null);
            C0791f.this.m4788E(this.f3537a);
            C0791f.this.f3520p.remove(this.f3537a);
            C0791f.this.m4651V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0791f.this.m4789F(this.f3537a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$g */
    public class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ i f3543a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewPropertyAnimator f3544b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f3545c;

        public g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3543a = iVar;
            this.f3544b = viewPropertyAnimator;
            this.f3545c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3544b.setListener(null);
            this.f3545c.setAlpha(1.0f);
            this.f3545c.setTranslationX(0.0f);
            this.f3545c.setTranslationY(0.0f);
            C0791f.this.m4786C(this.f3543a.f3551a, true);
            C0791f.this.f3522r.remove(this.f3543a.f3551a);
            C0791f.this.m4651V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0791f.this.m4787D(this.f3543a.f3551a, true);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$h */
    public class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ i f3547a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewPropertyAnimator f3548b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f3549c;

        public h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f3547a = iVar;
            this.f3548b = viewPropertyAnimator;
            this.f3549c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f3548b.setListener(null);
            this.f3549c.setAlpha(1.0f);
            this.f3549c.setTranslationX(0.0f);
            this.f3549c.setTranslationY(0.0f);
            C0791f.this.m4786C(this.f3547a.f3552b, false);
            C0791f.this.f3522r.remove(this.f3547a.f3552b);
            C0791f.this.m4651V();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            C0791f.this.m4787D(this.f3547a.f3552b, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$j */
    public static class j {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC0760g0 f3557a;

        /* JADX INFO: renamed from: b */
        public int f3558b;

        /* JADX INFO: renamed from: c */
        public int f3559c;

        /* JADX INFO: renamed from: d */
        public int f3560d;

        /* JADX INFO: renamed from: e */
        public int f3561e;

        public j(RecyclerView.AbstractC0760g0 abstractC0760g0, int i10, int i11, int i12, int i13) {
            this.f3557a = abstractC0760g0;
            this.f3558b = i10;
            this.f3559c = i11;
            this.f3560d = i12;
            this.f3561e = i13;
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m4646Q(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        View view = abstractC0760g0.f3329a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f3519o.add(abstractC0760g0);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(m4264l()).setListener(new e(abstractC0760g0, view, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: renamed from: R */
    public void m4647R(i iVar) {
        RecyclerView.AbstractC0760g0 abstractC0760g0 = iVar.f3551a;
        View view = abstractC0760g0 == null ? null : abstractC0760g0.f3329a;
        RecyclerView.AbstractC0760g0 abstractC0760g1 = iVar.f3552b;
        View view2 = abstractC0760g1 != null ? abstractC0760g1.f3329a : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m4265m());
            this.f3522r.add(iVar.f3551a);
            duration.translationX(iVar.f3555e - iVar.f3553c);
            duration.translationY(iVar.f3556f - iVar.f3554d);
            duration.alpha(0.0f).setListener(new g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f3522r.add(iVar.f3552b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m4265m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    /* JADX INFO: renamed from: S */
    public void m4648S(RecyclerView.AbstractC0760g0 abstractC0760g0, int i10, int i11, int i12, int i13) {
        View view = abstractC0760g0.f3329a;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f3520p.add(abstractC0760g0);
        viewPropertyAnimatorAnimate.setDuration(m4266n()).setListener(new f(abstractC0760g0, i14, view, i15, viewPropertyAnimatorAnimate)).start();
    }

    /* JADX INFO: renamed from: T */
    public final void m4649T(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        View view = abstractC0760g0.f3329a;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f3521q.add(abstractC0760g0);
        viewPropertyAnimatorAnimate.setDuration(m4267o()).alpha(0.0f).setListener(new d(abstractC0760g0, viewPropertyAnimatorAnimate, view)).start();
    }

    /* JADX INFO: renamed from: U */
    public void m4650U(List<RecyclerView.AbstractC0760g0> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).f3329a.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: V */
    public void m4651V() {
        if (mo4268p()) {
            return;
        }
        m4261i();
    }

    /* JADX INFO: renamed from: W */
    public final void m4652W(List<i> list, RecyclerView.AbstractC0760g0 abstractC0760g0) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (m4654Y(iVar, abstractC0760g0) && iVar.f3551a == null && iVar.f3552b == null) {
                list.remove(iVar);
            }
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m4653X(i iVar) {
        RecyclerView.AbstractC0760g0 abstractC0760g0 = iVar.f3551a;
        if (abstractC0760g0 != null) {
            m4654Y(iVar, abstractC0760g0);
        }
        RecyclerView.AbstractC0760g0 abstractC0760g1 = iVar.f3552b;
        if (abstractC0760g1 != null) {
            m4654Y(iVar, abstractC0760g1);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final boolean m4654Y(i iVar, RecyclerView.AbstractC0760g0 abstractC0760g0) {
        boolean z10 = false;
        if (iVar.f3552b == abstractC0760g0) {
            iVar.f3552b = null;
        } else {
            if (iVar.f3551a != abstractC0760g0) {
                return false;
            }
            iVar.f3551a = null;
            z10 = true;
        }
        abstractC0760g0.f3329a.setAlpha(1.0f);
        abstractC0760g0.f3329a.setTranslationX(0.0f);
        abstractC0760g0.f3329a.setTranslationY(0.0f);
        m4786C(abstractC0760g0, z10);
        return true;
    }

    /* JADX INFO: renamed from: Z */
    public final void m4655Z(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        if (f3511s == null) {
            f3511s = new ValueAnimator().getInterpolator();
        }
        abstractC0760g0.f3329a.animate().setInterpolator(f3511s);
        mo4262j(abstractC0760g0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    /* JADX INFO: renamed from: g */
    public boolean mo4259g(@NonNull RecyclerView.AbstractC0760g0 abstractC0760g0, @NonNull List<Object> list) {
        return !list.isEmpty() || super.mo4259g(abstractC0760g0, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: j */
    public void mo4262j(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        View view = abstractC0760g0.f3329a;
        view.animate().cancel();
        int size = this.f3514j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f3514j.get(size).f3557a == abstractC0760g0) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                m4788E(abstractC0760g0);
                this.f3514j.remove(size);
            }
        }
        m4652W(this.f3515k, abstractC0760g0);
        if (this.f3512h.remove(abstractC0760g0)) {
            view.setAlpha(1.0f);
            m4790G(abstractC0760g0);
        }
        if (this.f3513i.remove(abstractC0760g0)) {
            view.setAlpha(1.0f);
            m4784A(abstractC0760g0);
        }
        for (int size2 = this.f3518n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f3518n.get(size2);
            m4652W(arrayList, abstractC0760g0);
            if (arrayList.isEmpty()) {
                this.f3518n.remove(size2);
            }
        }
        for (int size3 = this.f3517m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f3517m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).f3557a == abstractC0760g0) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    m4788E(abstractC0760g0);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f3517m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f3516l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.AbstractC0760g0> arrayList3 = this.f3516l.get(size5);
            if (arrayList3.remove(abstractC0760g0)) {
                view.setAlpha(1.0f);
                m4784A(abstractC0760g0);
                if (arrayList3.isEmpty()) {
                    this.f3516l.remove(size5);
                }
            }
        }
        this.f3521q.remove(abstractC0760g0);
        this.f3519o.remove(abstractC0760g0);
        this.f3522r.remove(abstractC0760g0);
        this.f3520p.remove(abstractC0760g0);
        m4651V();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    /* JADX INFO: renamed from: k */
    public void mo4263k() {
        int size = this.f3514j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f3514j.get(size);
            View view = jVar.f3557a.f3329a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            m4788E(jVar.f3557a);
            this.f3514j.remove(size);
        }
        for (int size2 = this.f3512h.size() - 1; size2 >= 0; size2--) {
            m4790G(this.f3512h.get(size2));
            this.f3512h.remove(size2);
        }
        int size3 = this.f3513i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.AbstractC0760g0 abstractC0760g0 = this.f3513i.get(size3);
            abstractC0760g0.f3329a.setAlpha(1.0f);
            m4784A(abstractC0760g0);
            this.f3513i.remove(size3);
        }
        for (int size4 = this.f3515k.size() - 1; size4 >= 0; size4--) {
            m4653X(this.f3515k.get(size4));
        }
        this.f3515k.clear();
        if (mo4268p()) {
            for (int size5 = this.f3517m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.f3517m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f3557a.f3329a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    m4788E(jVar2.f3557a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f3517m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f3516l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.AbstractC0760g0> arrayList2 = this.f3516l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.AbstractC0760g0 abstractC0760g1 = arrayList2.get(size8);
                    abstractC0760g1.f3329a.setAlpha(1.0f);
                    m4784A(abstractC0760g1);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f3516l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f3518n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.f3518n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    m4653X(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f3518n.remove(arrayList3);
                    }
                }
            }
            m4650U(this.f3521q);
            m4650U(this.f3520p);
            m4650U(this.f3519o);
            m4650U(this.f3522r);
            m4261i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    /* JADX INFO: renamed from: p */
    public boolean mo4268p() {
        return (this.f3513i.isEmpty() && this.f3515k.isEmpty() && this.f3514j.isEmpty() && this.f3512h.isEmpty() && this.f3520p.isEmpty() && this.f3521q.isEmpty() && this.f3519o.isEmpty() && this.f3522r.isEmpty() && this.f3517m.isEmpty() && this.f3516l.isEmpty() && this.f3518n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0767n
    /* JADX INFO: renamed from: u */
    public void mo4273u() {
        boolean zIsEmpty = this.f3512h.isEmpty();
        boolean zIsEmpty2 = this.f3514j.isEmpty();
        boolean zIsEmpty3 = this.f3515k.isEmpty();
        boolean zIsEmpty4 = this.f3513i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        ArrayList<RecyclerView.AbstractC0760g0> arrayList = this.f3512h;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            RecyclerView.AbstractC0760g0 abstractC0760g0 = arrayList.get(i10);
            i10++;
            m4649T(abstractC0760g0);
        }
        this.f3512h.clear();
        if (!zIsEmpty2) {
            ArrayList<j> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f3514j);
            this.f3517m.add(arrayList2);
            this.f3514j.clear();
            a aVar = new a(arrayList2);
            if (zIsEmpty) {
                aVar.run();
            } else {
                C0400o0.m2269f0(arrayList2.get(0).f3557a.f3329a, aVar, m4267o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<i> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.f3515k);
            this.f3518n.add(arrayList3);
            this.f3515k.clear();
            b bVar = new b(arrayList3);
            if (zIsEmpty) {
                bVar.run();
            } else {
                C0400o0.m2269f0(arrayList3.get(0).f3551a.f3329a, bVar, m4267o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.AbstractC0760g0> arrayList4 = new ArrayList<>();
        arrayList4.addAll(this.f3513i);
        this.f3516l.add(arrayList4);
        this.f3513i.clear();
        c cVar = new c(arrayList4);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            C0400o0.m2269f0(arrayList4.get(0).f3329a, cVar, (!zIsEmpty ? m4267o() : 0L) + Math.max(!zIsEmpty2 ? m4266n() : 0L, zIsEmpty3 ? 0L : m4265m()));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0803r
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: w */
    public boolean mo4656w(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        m4655Z(abstractC0760g0);
        abstractC0760g0.f3329a.setAlpha(0.0f);
        this.f3513i.add(abstractC0760g0);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0803r
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: x */
    public boolean mo4657x(RecyclerView.AbstractC0760g0 abstractC0760g0, RecyclerView.AbstractC0760g0 abstractC0760g1, int i10, int i11, int i12, int i13) {
        if (abstractC0760g0 == abstractC0760g1) {
            return mo4658y(abstractC0760g0, i10, i11, i12, i13);
        }
        float translationX = abstractC0760g0.f3329a.getTranslationX();
        float translationY = abstractC0760g0.f3329a.getTranslationY();
        float alpha = abstractC0760g0.f3329a.getAlpha();
        m4655Z(abstractC0760g0);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        abstractC0760g0.f3329a.setTranslationX(translationX);
        abstractC0760g0.f3329a.setTranslationY(translationY);
        abstractC0760g0.f3329a.setAlpha(alpha);
        if (abstractC0760g1 != null) {
            m4655Z(abstractC0760g1);
            abstractC0760g1.f3329a.setTranslationX(-i14);
            abstractC0760g1.f3329a.setTranslationY(-i15);
            abstractC0760g1.f3329a.setAlpha(0.0f);
        }
        this.f3515k.add(new i(abstractC0760g0, abstractC0760g1, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0803r
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: y */
    public boolean mo4658y(RecyclerView.AbstractC0760g0 abstractC0760g0, int i10, int i11, int i12, int i13) {
        View view = abstractC0760g0.f3329a;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) abstractC0760g0.f3329a.getTranslationY());
        m4655Z(abstractC0760g0);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            m4788E(abstractC0760g0);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f3514j.add(new j(abstractC0760g0, translationX, translationY, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0803r
    @SuppressLint({"UnknownNullness"})
    /* JADX INFO: renamed from: z */
    public boolean mo4659z(RecyclerView.AbstractC0760g0 abstractC0760g0) {
        m4655Z(abstractC0760g0);
        this.f3512h.add(abstractC0760g0);
        return true;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.f$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public RecyclerView.AbstractC0760g0 f3551a;

        /* JADX INFO: renamed from: b */
        public RecyclerView.AbstractC0760g0 f3552b;

        /* JADX INFO: renamed from: c */
        public int f3553c;

        /* JADX INFO: renamed from: d */
        public int f3554d;

        /* JADX INFO: renamed from: e */
        public int f3555e;

        /* JADX INFO: renamed from: f */
        public int f3556f;

        public i(RecyclerView.AbstractC0760g0 abstractC0760g0, RecyclerView.AbstractC0760g0 abstractC0760g1) {
            this.f3551a = abstractC0760g0;
            this.f3552b = abstractC0760g1;
        }

        @SuppressLint({"UnknownNullness"})
        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f3551a + ", newHolder=" + this.f3552b + ", fromX=" + this.f3553c + ", fromY=" + this.f3554d + ", toX=" + this.f3555e + ", toY=" + this.f3556f + '}';
        }

        public i(RecyclerView.AbstractC0760g0 abstractC0760g0, RecyclerView.AbstractC0760g0 abstractC0760g1, int i10, int i11, int i12, int i13) {
            this(abstractC0760g0, abstractC0760g1);
            this.f3553c = i10;
            this.f3554d = i11;
            this.f3555e = i12;
            this.f3556f = i13;
        }
    }
}
