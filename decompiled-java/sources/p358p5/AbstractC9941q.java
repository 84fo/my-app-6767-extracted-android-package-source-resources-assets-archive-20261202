package p358p5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowId;
import android.view.animation.AnimationUtils;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p519w1.C12396a;
import p519w1.C12402g;
import p549x2.InterfaceC12772a;
import p611z3.AbstractC13651b;
import p611z3.C13653d;
import p611z3.C13654e;
import p611z3.C13655f;

/* JADX INFO: renamed from: p5.q */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9941q implements Cloneable {

    /* JADX INFO: renamed from: M */
    public static final Animator[] f37386M = new Animator[0];

    /* JADX INFO: renamed from: N */
    public static final int[] f37387N = {2, 1, 3, 4};

    /* JADX INFO: renamed from: O */
    public static final AbstractC9929k f37388O = new a();

    /* JADX INFO: renamed from: P */
    public static ThreadLocal<C12396a<Animator, d>> f37389P = new ThreadLocal<>();

    /* JADX INFO: renamed from: F */
    public AbstractC9950z f37395F;

    /* JADX INFO: renamed from: G */
    public e f37396G;

    /* JADX INFO: renamed from: H */
    public C12396a<String, String> f37397H;

    /* JADX INFO: renamed from: J */
    public long f37399J;

    /* JADX INFO: renamed from: K */
    public g f37400K;

    /* JADX INFO: renamed from: L */
    public long f37401L;

    /* JADX INFO: renamed from: t */
    public ArrayList<C9916d0> f37421t;

    /* JADX INFO: renamed from: u */
    public ArrayList<C9916d0> f37422u;

    /* JADX INFO: renamed from: v */
    public h[] f37423v;

    /* JADX INFO: renamed from: a */
    public String f37402a = getClass().getName();

    /* JADX INFO: renamed from: b */
    public long f37403b = -1;

    /* JADX INFO: renamed from: c */
    public long f37404c = -1;

    /* JADX INFO: renamed from: d */
    public TimeInterpolator f37405d = null;

    /* JADX INFO: renamed from: e */
    public ArrayList<Integer> f37406e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public ArrayList<View> f37407f = new ArrayList<>();

    /* JADX INFO: renamed from: g */
    public ArrayList<String> f37408g = null;

    /* JADX INFO: renamed from: h */
    public ArrayList<Class<?>> f37409h = null;

    /* JADX INFO: renamed from: i */
    public ArrayList<Integer> f37410i = null;

    /* JADX INFO: renamed from: j */
    public ArrayList<View> f37411j = null;

    /* JADX INFO: renamed from: k */
    public ArrayList<Class<?>> f37412k = null;

    /* JADX INFO: renamed from: l */
    public ArrayList<String> f37413l = null;

    /* JADX INFO: renamed from: m */
    public ArrayList<Integer> f37414m = null;

    /* JADX INFO: renamed from: n */
    public ArrayList<View> f37415n = null;

    /* JADX INFO: renamed from: o */
    public ArrayList<Class<?>> f37416o = null;

    /* JADX INFO: renamed from: p */
    public C9918e0 f37417p = new C9918e0();

    /* JADX INFO: renamed from: q */
    public C9918e0 f37418q = new C9918e0();

    /* JADX INFO: renamed from: r */
    public C9912b0 f37419r = null;

    /* JADX INFO: renamed from: s */
    public int[] f37420s = f37387N;

    /* JADX INFO: renamed from: w */
    public boolean f37424w = false;

    /* JADX INFO: renamed from: x */
    public ArrayList<Animator> f37425x = new ArrayList<>();

    /* JADX INFO: renamed from: y */
    public Animator[] f37426y = f37386M;

    /* JADX INFO: renamed from: z */
    public int f37427z = 0;

    /* JADX INFO: renamed from: A */
    public boolean f37390A = false;

    /* JADX INFO: renamed from: B */
    public boolean f37391B = false;

    /* JADX INFO: renamed from: C */
    public AbstractC9941q f37392C = null;

    /* JADX INFO: renamed from: D */
    public ArrayList<h> f37393D = null;

    /* JADX INFO: renamed from: E */
    public ArrayList<Animator> f37394E = new ArrayList<>();

    /* JADX INFO: renamed from: I */
    public AbstractC9929k f37398I = f37388O;

    /* JADX INFO: renamed from: p5.q$a */
    public class a extends AbstractC9929k {
        @Override // p358p5.AbstractC9929k
        @NonNull
        /* JADX INFO: renamed from: a */
        public Path mo39668a(float f10, float f11, float f12, float f13) {
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f12, f13);
            return path;
        }
    }

    /* JADX INFO: renamed from: p5.q$b */
    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12396a f37428a;

        public b(C12396a c12396a) {
            this.f37428a = c12396a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f37428a.remove(animator);
            AbstractC9941q.this.f37425x.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractC9941q.this.f37425x.add(animator);
        }
    }

    /* JADX INFO: renamed from: p5.q$c */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC9941q.this.m39742y();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: renamed from: p5.q$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public View f37431a;

        /* JADX INFO: renamed from: b */
        public String f37432b;

        /* JADX INFO: renamed from: c */
        public C9916d0 f37433c;

        /* JADX INFO: renamed from: d */
        public WindowId f37434d;

        /* JADX INFO: renamed from: e */
        public AbstractC9941q f37435e;

        /* JADX INFO: renamed from: f */
        public Animator f37436f;

        public d(View view, String str, AbstractC9941q abstractC9941q, WindowId windowId, C9916d0 c9916d0, Animator animator) {
            this.f37431a = view;
            this.f37432b = str;
            this.f37433c = c9916d0;
            this.f37434d = windowId;
            this.f37435e = abstractC9941q;
            this.f37436f = animator;
        }
    }

    /* JADX INFO: renamed from: p5.q$e */
    public static abstract class e {
        /* JADX INFO: renamed from: a */
        public abstract Rect mo39632a(@NonNull AbstractC9941q abstractC9941q);
    }

    /* JADX INFO: renamed from: p5.q$f */
    public static class f {
        /* JADX INFO: renamed from: a */
        public static long m39743a(Animator animator) {
            return animator.getTotalDuration();
        }

        /* JADX INFO: renamed from: b */
        public static void m39744b(Animator animator, long j10) {
            ((AnimatorSet) animator).setCurrentPlayTime(j10);
        }
    }

    /* JADX INFO: renamed from: p5.q$g */
    public class g extends C9948x implements InterfaceC9910a0, AbstractC13651b.r {

        /* JADX INFO: renamed from: d */
        public boolean f37440d;

        /* JADX INFO: renamed from: e */
        public boolean f37441e;

        /* JADX INFO: renamed from: f */
        public C13654e f37442f;

        /* JADX INFO: renamed from: i */
        public Runnable f37445i;

        /* JADX INFO: renamed from: a */
        public long f37437a = -1;

        /* JADX INFO: renamed from: b */
        public ArrayList<InterfaceC12772a<InterfaceC9910a0>> f37438b = null;

        /* JADX INFO: renamed from: c */
        public ArrayList<InterfaceC12772a<InterfaceC9910a0>> f37439c = null;

        /* JADX INFO: renamed from: g */
        public InterfaceC12772a<InterfaceC9910a0>[] f37443g = null;

        /* JADX INFO: renamed from: h */
        public final C9922g0 f37444h = new C9922g0();

        public g() {
        }

        /* JADX INFO: renamed from: n */
        public static /* synthetic */ void m39745n(g gVar, AbstractC13651b abstractC13651b, boolean z10, float f10, float f11) {
            if (z10) {
                gVar.getClass();
                return;
            }
            if (f10 >= 1.0f) {
                AbstractC9941q.this.m39735m0(i.f37448b, false);
                return;
            }
            long jMo39541e = gVar.mo39541e();
            AbstractC9941q abstractC9941qM39576J0 = ((C9912b0) AbstractC9941q.this).m39576J0(0);
            AbstractC9941q abstractC9941q = abstractC9941qM39576J0.f37392C;
            abstractC9941qM39576J0.f37392C = null;
            AbstractC9941q.this.mo39599w0(-1L, gVar.f37437a);
            AbstractC9941q.this.mo39599w0(jMo39541e, -1L);
            gVar.f37437a = jMo39541e;
            Runnable runnable = gVar.f37445i;
            if (runnable != null) {
                runnable.run();
            }
            AbstractC9941q.this.f37394E.clear();
            if (abstractC9941q != null) {
                abstractC9941q.m39735m0(i.f37448b, true);
            }
        }

        @Override // p358p5.InterfaceC9910a0
        /* JADX INFO: renamed from: a */
        public boolean mo39539a() {
            return this.f37440d;
        }

        @Override // p358p5.InterfaceC9910a0
        /* JADX INFO: renamed from: d */
        public void mo39540d() {
            m39748p();
            this.f37442f.m52073s(mo39541e() + 1);
        }

        @Override // p358p5.InterfaceC9910a0
        /* JADX INFO: renamed from: e */
        public long mo39541e() {
            return AbstractC9941q.this.m39724X();
        }

        @Override // p358p5.InterfaceC9910a0
        /* JADX INFO: renamed from: i */
        public void mo39542i(long j10) {
            if (this.f37442f != null) {
                throw new IllegalStateException("setCurrentPlayTimeMillis() called after animation has been started");
            }
            if (j10 == this.f37437a || !mo39539a()) {
                return;
            }
            if (!this.f37441e) {
                if (j10 != 0 || this.f37437a <= 0) {
                    long jMo39541e = mo39541e();
                    if (j10 == jMo39541e && this.f37437a < jMo39541e) {
                        j10 = 1 + jMo39541e;
                    }
                } else {
                    j10 = -1;
                }
                long j11 = this.f37437a;
                if (j10 != j11) {
                    AbstractC9941q.this.mo39599w0(j10, j11);
                    this.f37437a = j10;
                }
            }
            m39747o();
            this.f37444h.m39633a(AnimationUtils.currentAnimationTimeMillis(), j10);
        }

        @Override // p358p5.C9948x, p358p5.AbstractC9941q.h
        /* JADX INFO: renamed from: k */
        public void mo39564k(@NonNull AbstractC9941q abstractC9941q) {
            this.f37441e = true;
        }

        @Override // p358p5.InterfaceC9910a0
        /* JADX INFO: renamed from: l */
        public void mo39543l(@NonNull Runnable runnable) {
            this.f37445i = runnable;
            m39748p();
            this.f37442f.m52073s(0.0f);
        }

        @Override // p611z3.AbstractC13651b.r
        /* JADX INFO: renamed from: m */
        public void mo39746m(AbstractC13651b abstractC13651b, float f10, float f11) {
            long jMax = Math.max(-1L, Math.min(mo39541e() + 1, Math.round(f10)));
            AbstractC9941q.this.mo39599w0(jMax, this.f37437a);
            this.f37437a = jMax;
            m39747o();
        }

        /* JADX INFO: renamed from: o */
        public final void m39747o() {
            ArrayList<InterfaceC12772a<InterfaceC9910a0>> arrayList = this.f37439c;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            int size = this.f37439c.size();
            if (this.f37443g == null) {
                this.f37443g = new InterfaceC12772a[size];
            }
            InterfaceC12772a<InterfaceC9910a0>[] interfaceC12772aArr = (InterfaceC12772a[]) this.f37439c.toArray(this.f37443g);
            this.f37443g = null;
            for (int i10 = 0; i10 < size; i10++) {
                interfaceC12772aArr[i10].accept(this);
                interfaceC12772aArr[i10] = null;
            }
            this.f37443g = interfaceC12772aArr;
        }

        /* JADX INFO: renamed from: p */
        public final void m39748p() {
            if (this.f37442f != null) {
                return;
            }
            this.f37444h.m39633a(AnimationUtils.currentAnimationTimeMillis(), this.f37437a);
            this.f37442f = new C13654e(new C13653d());
            C13655f c13655f = new C13655f();
            c13655f.m52082d(1.0f);
            c13655f.m52084f(200.0f);
            this.f37442f.m52077w(c13655f);
            this.f37442f.m52037m(this.f37437a);
            this.f37442f.m52028c(this);
            this.f37442f.m52038n(this.f37444h.m39634b());
            this.f37442f.m52033i(mo39541e() + 1);
            this.f37442f.m52034j(-1.0f);
            this.f37442f.m52035k(4.0f);
            this.f37442f.m52027b(new AbstractC13651b.q() { // from class: p5.r
                @Override // p611z3.AbstractC13651b.q
                /* JADX INFO: renamed from: a */
                public final void mo39755a(AbstractC13651b abstractC13651b, boolean z10, float f10, float f11) {
                    AbstractC9941q.g.m39745n(this.f37452a, abstractC13651b, z10, f10, f11);
                }
            });
        }

        /* JADX INFO: renamed from: q */
        public void m39749q() {
            long j10 = mo39541e() == 0 ? 1L : 0L;
            AbstractC9941q.this.mo39599w0(j10, this.f37437a);
            this.f37437a = j10;
        }

        /* JADX INFO: renamed from: r */
        public void m39750r() {
            this.f37440d = true;
            ArrayList<InterfaceC12772a<InterfaceC9910a0>> arrayList = this.f37438b;
            if (arrayList != null) {
                this.f37438b = null;
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    arrayList.get(i10).accept(this);
                }
            }
            m39747o();
        }
    }

    /* JADX INFO: renamed from: p5.q$h */
    public interface h {
        /* JADX INFO: renamed from: b */
        void mo39560b(@NonNull AbstractC9941q abstractC9941q);

        /* JADX INFO: renamed from: c */
        void mo39561c(@NonNull AbstractC9941q abstractC9941q);

        /* JADX INFO: renamed from: f */
        void mo39562f(@NonNull AbstractC9941q abstractC9941q);

        /* JADX INFO: renamed from: g */
        default void mo39628g(@NonNull AbstractC9941q abstractC9941q, boolean z10) {
            mo39560b(abstractC9941q);
        }

        /* JADX INFO: renamed from: h */
        void mo39563h(@NonNull AbstractC9941q abstractC9941q);

        /* JADX INFO: renamed from: j */
        default void mo39625j(@NonNull AbstractC9941q abstractC9941q, boolean z10) {
            mo39561c(abstractC9941q);
        }

        /* JADX INFO: renamed from: k */
        void mo39564k(@NonNull AbstractC9941q abstractC9941q);
    }

    /* JADX INFO: renamed from: p5.q$i */
    public interface i {

        /* JADX INFO: renamed from: a */
        public static final i f37447a = new i() { // from class: p5.s
            @Override // p358p5.AbstractC9941q.i
            /* JADX INFO: renamed from: a */
            public final void mo39754a(AbstractC9941q.h hVar, AbstractC9941q abstractC9941q, boolean z10) {
                hVar.mo39625j(abstractC9941q, z10);
            }
        };

        /* JADX INFO: renamed from: b */
        public static final i f37448b = new i() { // from class: p5.t
            @Override // p358p5.AbstractC9941q.i
            /* JADX INFO: renamed from: a */
            public final void mo39754a(AbstractC9941q.h hVar, AbstractC9941q abstractC9941q, boolean z10) {
                hVar.mo39628g(abstractC9941q, z10);
            }
        };

        /* JADX INFO: renamed from: c */
        public static final i f37449c = new i() { // from class: p5.u
            @Override // p358p5.AbstractC9941q.i
            /* JADX INFO: renamed from: a */
            public final void mo39754a(AbstractC9941q.h hVar, AbstractC9941q abstractC9941q, boolean z10) {
                hVar.mo39564k(abstractC9941q);
            }
        };

        /* JADX INFO: renamed from: d */
        public static final i f37450d = new i() { // from class: p5.v
            @Override // p358p5.AbstractC9941q.i
            /* JADX INFO: renamed from: a */
            public final void mo39754a(AbstractC9941q.h hVar, AbstractC9941q abstractC9941q, boolean z10) {
                hVar.mo39562f(abstractC9941q);
            }
        };

        /* JADX INFO: renamed from: e */
        public static final i f37451e = new i() { // from class: p5.w
            @Override // p358p5.AbstractC9941q.i
            /* JADX INFO: renamed from: a */
            public final void mo39754a(AbstractC9941q.h hVar, AbstractC9941q abstractC9941q, boolean z10) {
                hVar.mo39563h(abstractC9941q);
            }
        };

        /* JADX INFO: renamed from: a */
        void mo39754a(@NonNull h hVar, @NonNull AbstractC9941q abstractC9941q, boolean z10);
    }

    /* JADX INFO: renamed from: P */
    public static C12396a<Animator, d> m39704P() {
        C12396a<Animator, d> c12396a = f37389P.get();
        if (c12396a != null) {
            return c12396a;
        }
        C12396a<Animator, d> c12396a2 = new C12396a<>();
        f37389P.set(c12396a2);
        return c12396a2;
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m39707f0(C9916d0 c9916d0, C9916d0 c9916d1, String str) {
        Object obj = c9916d0.f37289a.get(str);
        Object obj2 = c9916d1.f37289a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    /* JADX INFO: renamed from: i */
    public static void m39708i(C9918e0 c9918e0, View view, C9916d0 c9916d0) {
        c9918e0.f37294a.put(view, c9916d0);
        int id2 = view.getId();
        if (id2 >= 0) {
            if (c9918e0.f37295b.indexOfKey(id2) >= 0) {
                c9918e0.f37295b.put(id2, null);
            } else {
                c9918e0.f37295b.put(id2, view);
            }
        }
        String strM2235H = C0400o0.m2235H(view);
        if (strM2235H != null) {
            if (c9918e0.f37297d.containsKey(strM2235H)) {
                c9918e0.f37297d.put(strM2235H, null);
            } else {
                c9918e0.f37297d.put(strM2235H, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (c9918e0.f37296c.m47882f(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    c9918e0.f37296c.m47884k(itemIdAtPosition, view);
                    return;
                }
                View viewM47881e = c9918e0.f37296c.m47881e(itemIdAtPosition);
                if (viewM47881e != null) {
                    viewM47881e.setHasTransientState(false);
                    c9918e0.f37296c.m47884k(itemIdAtPosition, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: A0 */
    public void mo39568A0(AbstractC9929k abstractC9929k) {
        if (abstractC9929k == null) {
            this.f37398I = f37388O;
        } else {
            this.f37398I = abstractC9929k;
        }
    }

    /* JADX INFO: renamed from: B */
    public long m39709B() {
        return this.f37404c;
    }

    /* JADX INFO: renamed from: B0 */
    public void mo39569B0(AbstractC9950z abstractC9950z) {
        this.f37395F = abstractC9950z;
    }

    /* JADX INFO: renamed from: C */
    public Rect m39710C() {
        e eVar = this.f37396G;
        if (eVar == null) {
            return null;
        }
        return eVar.mo39632a(this);
    }

    @NonNull
    /* JADX INFO: renamed from: C0 */
    public AbstractC9941q mo39570C0(long j10) {
        this.f37403b = j10;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public e m39711D() {
        return this.f37396G;
    }

    /* JADX INFO: renamed from: D0 */
    public void m39712D0() {
        if (this.f37427z == 0) {
            m39735m0(i.f37447a, false);
            this.f37391B = false;
        }
        this.f37427z++;
    }

    /* JADX INFO: renamed from: E0 */
    public String mo39571E0(String str) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(": ");
        if (this.f37404c != -1) {
            sb2.append("dur(");
            sb2.append(this.f37404c);
            sb2.append(") ");
        }
        if (this.f37403b != -1) {
            sb2.append("dly(");
            sb2.append(this.f37403b);
            sb2.append(") ");
        }
        if (this.f37405d != null) {
            sb2.append("interp(");
            sb2.append(this.f37405d);
            sb2.append(") ");
        }
        if (this.f37406e.size() > 0 || this.f37407f.size() > 0) {
            sb2.append("tgts(");
            if (this.f37406e.size() > 0) {
                for (int i10 = 0; i10 < this.f37406e.size(); i10++) {
                    if (i10 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f37406e.get(i10));
                }
            }
            if (this.f37407f.size() > 0) {
                for (int i11 = 0; i11 < this.f37407f.size(); i11++) {
                    if (i11 > 0) {
                        sb2.append(", ");
                    }
                    sb2.append(this.f37407f.get(i11));
                }
            }
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: F */
    public TimeInterpolator m39713F() {
        return this.f37405d;
    }

    /* JADX INFO: renamed from: G */
    public C9916d0 m39714G(View view, boolean z10) {
        C9912b0 c9912b0 = this.f37419r;
        if (c9912b0 != null) {
            return c9912b0.m39714G(view, z10);
        }
        ArrayList<C9916d0> arrayList = z10 ? this.f37421t : this.f37422u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            }
            C9916d0 c9916d0 = arrayList.get(i10);
            if (c9916d0 == null) {
                return null;
            }
            if (c9916d0.f37290b == view) {
                break;
            }
            i10++;
        }
        if (i10 >= 0) {
            return (z10 ? this.f37422u : this.f37421t).get(i10);
        }
        return null;
    }

    @NonNull
    /* JADX INFO: renamed from: H */
    public String m39715H() {
        return this.f37402a;
    }

    @NonNull
    /* JADX INFO: renamed from: J */
    public AbstractC9929k m39716J() {
        return this.f37398I;
    }

    /* JADX INFO: renamed from: M */
    public AbstractC9950z m39717M() {
        return this.f37395F;
    }

    @NonNull
    /* JADX INFO: renamed from: O */
    public final AbstractC9941q m39718O() {
        C9912b0 c9912b0 = this.f37419r;
        return c9912b0 != null ? c9912b0.m39718O() : this;
    }

    /* JADX INFO: renamed from: R */
    public long m39719R() {
        return this.f37403b;
    }

    @NonNull
    /* JADX INFO: renamed from: S */
    public List<Integer> m39720S() {
        return this.f37406e;
    }

    /* JADX INFO: renamed from: U */
    public List<String> m39721U() {
        return this.f37408g;
    }

    /* JADX INFO: renamed from: V */
    public List<Class<?>> m39722V() {
        return this.f37409h;
    }

    @NonNull
    /* JADX INFO: renamed from: W */
    public List<View> m39723W() {
        return this.f37407f;
    }

    /* JADX INFO: renamed from: X */
    public final long m39724X() {
        return this.f37399J;
    }

    /* JADX INFO: renamed from: Y */
    public String[] mo39545Y() {
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public C9916d0 m39725Z(@NonNull View view, boolean z10) {
        C9912b0 c9912b0 = this.f37419r;
        if (c9912b0 != null) {
            return c9912b0.m39725Z(view, z10);
        }
        return (z10 ? this.f37417p : this.f37418q).f37294a.get(view);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean mo39586a0() {
        return !this.f37425x.isEmpty();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public AbstractC9941q mo39587c(@NonNull h hVar) {
        if (this.f37393D == null) {
            this.f37393D = new ArrayList<>();
        }
        this.f37393D.add(hVar);
        return this;
    }

    /* JADX INFO: renamed from: c0 */
    public boolean mo39546c0() {
        return false;
    }

    public void cancel() {
        int size = this.f37425x.size();
        Animator[] animatorArr = (Animator[]) this.f37425x.toArray(this.f37426y);
        this.f37426y = f37386M;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.cancel();
        }
        this.f37426y = animatorArr;
        m39735m0(i.f37449c, false);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean mo39690d0(C9916d0 c9916d0, C9916d0 c9916d1) {
        if (c9916d0 != null && c9916d1 != null) {
            String[] strArrMo39545Y = mo39545Y();
            if (strArrMo39545Y != null) {
                for (String str : strArrMo39545Y) {
                    if (m39707f0(c9916d0, c9916d1, str)) {
                        return true;
                    }
                }
            } else {
                Iterator<String> it = c9916d0.f37289a.keySet().iterator();
                while (it.hasNext()) {
                    if (m39707f0(c9916d0, c9916d1, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public AbstractC9941q mo39588e(@NonNull View view) {
        this.f37407f.add(view);
        return this;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m39726e0(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id2 = view.getId();
        ArrayList<Integer> arrayList3 = this.f37410i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id2))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.f37411j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.f37412k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (this.f37412k.get(i10).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.f37413l != null && C0400o0.m2235H(view) != null && this.f37413l.contains(C0400o0.m2235H(view))) {
            return false;
        }
        if ((this.f37406e.size() == 0 && this.f37407f.size() == 0 && (((arrayList = this.f37409h) == null || arrayList.isEmpty()) && ((arrayList2 = this.f37408g) == null || arrayList2.isEmpty()))) || this.f37406e.contains(Integer.valueOf(id2)) || this.f37407f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.f37408g;
        if (arrayList6 != null && arrayList6.contains(C0400o0.m2235H(view))) {
            return true;
        }
        if (this.f37409h != null) {
            for (int i11 = 0; i11 < this.f37409h.size(); i11++) {
                if (this.f37409h.get(i11).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m39727f(C12396a<View, C9916d0> c12396a, C12396a<View, C9916d0> c12396a2) {
        for (int i10 = 0; i10 < c12396a.getSize(); i10++) {
            C9916d0 c9916d0M47908j = c12396a.m47908j(i10);
            if (m39726e0(c9916d0M47908j.f37290b)) {
                this.f37421t.add(c9916d0M47908j);
                this.f37422u.add(null);
            }
        }
        for (int i11 = 0; i11 < c12396a2.getSize(); i11++) {
            C9916d0 c9916d0M47908j2 = c12396a2.m47908j(i11);
            if (m39726e0(c9916d0M47908j2.f37290b)) {
                this.f37422u.add(c9916d0M47908j2);
                this.f37421t.add(null);
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m39728g0(C12396a<View, C9916d0> c12396a, C12396a<View, C9916d0> c12396a2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            View viewValueAt = sparseArray.valueAt(i10);
            if (viewValueAt != null && m39726e0(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i10))) != null && m39726e0(view)) {
                C9916d0 c9916d0 = c12396a.get(viewValueAt);
                C9916d0 c9916d1 = c12396a2.get(view);
                if (c9916d0 != null && c9916d1 != null) {
                    this.f37421t.add(c9916d0);
                    this.f37422u.add(c9916d1);
                    c12396a.remove(viewValueAt);
                    c12396a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m39729h0(C12396a<View, C9916d0> c12396a, C12396a<View, C9916d0> c12396a2) {
        C9916d0 c9916d0Remove;
        for (int size = c12396a.getSize() - 1; size >= 0; size--) {
            View viewM47904f = c12396a.m47904f(size);
            if (viewM47904f != null && m39726e0(viewM47904f) && (c9916d0Remove = c12396a2.remove(viewM47904f)) != null && m39726e0(c9916d0Remove.f37290b)) {
                this.f37421t.add(c12396a.m47906h(size));
                this.f37422u.add(c9916d0Remove);
            }
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m39730i0(C12396a<View, C9916d0> c12396a, C12396a<View, C9916d0> c12396a2, C12402g<View> c12402g, C12402g<View> c12402g2) {
        View viewM47881e;
        int iM47887p = c12402g.m47887p();
        for (int i10 = 0; i10 < iM47887p; i10++) {
            View viewM47888q = c12402g.m47888q(i10);
            if (viewM47888q != null && m39726e0(viewM47888q) && (viewM47881e = c12402g2.m47881e(c12402g.m47883i(i10))) != null && m39726e0(viewM47881e)) {
                C9916d0 c9916d0 = c12396a.get(viewM47888q);
                C9916d0 c9916d1 = c12396a2.get(viewM47881e);
                if (c9916d0 != null && c9916d1 != null) {
                    this.f37421t.add(c9916d0);
                    this.f37422u.add(c9916d1);
                    c12396a.remove(viewM47888q);
                    c12396a2.remove(viewM47881e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final void m39731j0(C12396a<View, C9916d0> c12396a, C12396a<View, C9916d0> c12396a2, C12396a<String, View> c12396a3, C12396a<String, View> c12396a4) {
        View view;
        int size = c12396a3.getSize();
        for (int i10 = 0; i10 < size; i10++) {
            View viewM47908j = c12396a3.m47908j(i10);
            if (viewM47908j != null && m39726e0(viewM47908j) && (view = c12396a4.get(c12396a3.m47904f(i10))) != null && m39726e0(view)) {
                C9916d0 c9916d0 = c12396a.get(viewM47908j);
                C9916d0 c9916d1 = c12396a2.get(view);
                if (c9916d0 != null && c9916d1 != null) {
                    this.f37421t.add(c9916d0);
                    this.f37422u.add(c9916d1);
                    c12396a.remove(viewM47908j);
                    c12396a2.remove(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m39732k(Animator animator) {
        if (animator == null) {
            m39742y();
            return;
        }
        if (m39709B() >= 0) {
            animator.setDuration(m39709B());
        }
        if (m39719R() >= 0) {
            animator.setStartDelay(m39719R() + animator.getStartDelay());
        }
        if (m39713F() != null) {
            animator.setInterpolator(m39713F());
        }
        animator.addListener(new c());
        animator.start();
    }

    /* JADX INFO: renamed from: k0 */
    public final void m39733k0(C9918e0 c9918e0, C9918e0 c9918e1) {
        C12396a<View, C9916d0> c12396a = new C12396a<>(c9918e0.f37294a);
        C12396a<View, C9916d0> c12396a2 = new C12396a<>(c9918e1.f37294a);
        int i10 = 0;
        while (true) {
            int[] iArr = this.f37420s;
            if (i10 >= iArr.length) {
                m39727f(c12396a, c12396a2);
                return;
            }
            int i11 = iArr[i10];
            if (i11 == 1) {
                m39729h0(c12396a, c12396a2);
            } else if (i11 == 2) {
                m39731j0(c12396a, c12396a2, c9918e0.f37297d, c9918e1.f37297d);
            } else if (i11 == 3) {
                m39728g0(c12396a, c12396a2, c9918e0.f37295b, c9918e1.f37295b);
            } else if (i11 == 4) {
                m39730i0(c12396a, c12396a2, c9918e0.f37296c, c9918e1.f37296c);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo39547l(@NonNull C9916d0 c9916d0);

    /* JADX INFO: renamed from: l0 */
    public final void m39734l0(AbstractC9941q abstractC9941q, i iVar, boolean z10) {
        AbstractC9941q abstractC9941q2 = this.f37392C;
        if (abstractC9941q2 != null) {
            abstractC9941q2.m39734l0(abstractC9941q, iVar, z10);
        }
        ArrayList<h> arrayList = this.f37393D;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.f37393D.size();
        h[] hVarArr = this.f37423v;
        if (hVarArr == null) {
            hVarArr = new h[size];
        }
        this.f37423v = null;
        h[] hVarArr2 = (h[]) this.f37393D.toArray(hVarArr);
        for (int i10 = 0; i10 < size; i10++) {
            iVar.mo39754a(hVarArr2[i10], abstractC9941q, z10);
            hVarArr2[i10] = null;
        }
        this.f37423v = hVarArr2;
    }

    /* JADX INFO: renamed from: m0 */
    public void m39735m0(i iVar, boolean z10) {
        m39734l0(this, iVar, z10);
    }

    /* JADX INFO: renamed from: n0 */
    public void mo39589n0(View view) {
        if (this.f37391B) {
            return;
        }
        int size = this.f37425x.size();
        Animator[] animatorArr = (Animator[]) this.f37425x.toArray(this.f37426y);
        this.f37426y = f37386M;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            animator.pause();
        }
        this.f37426y = animatorArr;
        m39735m0(i.f37450d, false);
        this.f37390A = true;
    }

    /* JADX INFO: renamed from: o */
    public final void m39736o(View view, boolean z10) {
        if (view == null) {
            return;
        }
        int id2 = view.getId();
        ArrayList<Integer> arrayList = this.f37410i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id2))) {
            ArrayList<View> arrayList2 = this.f37411j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.f37412k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f37412k.get(i10).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    C9916d0 c9916d0 = new C9916d0(view);
                    if (z10) {
                        mo39548q(c9916d0);
                    } else {
                        mo39547l(c9916d0);
                    }
                    c9916d0.f37291c.add(this);
                    mo39590p(c9916d0);
                    if (z10) {
                        m39708i(this.f37417p, view, c9916d0);
                    } else {
                        m39708i(this.f37418q, view, c9916d0);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.f37414m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id2))) {
                        ArrayList<View> arrayList5 = this.f37415n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.f37416o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i11 = 0; i11 < size2; i11++) {
                                    if (this.f37416o.get(i11).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i12 = 0; i12 < viewGroup.getChildCount(); i12++) {
                                m39736o(viewGroup.getChildAt(i12), z10);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public void m39737o0(@NonNull ViewGroup viewGroup) {
        d dVar;
        this.f37421t = new ArrayList<>();
        this.f37422u = new ArrayList<>();
        m39733k0(this.f37417p, this.f37418q);
        C12396a<Animator, d> c12396aM39704P = m39704P();
        int size = c12396aM39704P.getSize();
        WindowId windowId = viewGroup.getWindowId();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            Animator animatorM47904f = c12396aM39704P.m47904f(i10);
            if (animatorM47904f != null && (dVar = c12396aM39704P.get(animatorM47904f)) != null && dVar.f37431a != null && windowId.equals(dVar.f37434d)) {
                C9916d0 c9916d0 = dVar.f37433c;
                View view = dVar.f37431a;
                C9916d0 c9916d0M39725Z = m39725Z(view, true);
                C9916d0 c9916d0M39714G = m39714G(view, true);
                if (c9916d0M39725Z == null && c9916d0M39714G == null) {
                    c9916d0M39714G = this.f37418q.f37294a.get(view);
                }
                if ((c9916d0M39725Z != null || c9916d0M39714G != null) && dVar.f37435e.mo39690d0(c9916d0, c9916d0M39714G)) {
                    AbstractC9941q abstractC9941q = dVar.f37435e;
                    if (abstractC9941q.m39718O().f37400K != null) {
                        animatorM47904f.cancel();
                        abstractC9941q.f37425x.remove(animatorM47904f);
                        c12396aM39704P.remove(animatorM47904f);
                        if (abstractC9941q.f37425x.size() == 0) {
                            abstractC9941q.m39735m0(i.f37449c, false);
                            if (!abstractC9941q.f37391B) {
                                abstractC9941q.f37391B = true;
                                abstractC9941q.m39735m0(i.f37448b, false);
                            }
                        }
                    } else if (animatorM47904f.isRunning() || animatorM47904f.isStarted()) {
                        animatorM47904f.cancel();
                    } else {
                        c12396aM39704P.remove(animatorM47904f);
                    }
                }
            }
        }
        mo39597v(viewGroup, this.f37417p, this.f37418q, this.f37421t, this.f37422u);
        if (this.f37400K == null) {
            mo39596u0();
        } else if (Build.VERSION.SDK_INT >= 34) {
            mo39591p0();
            this.f37400K.m39749q();
            this.f37400K.m39750r();
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo39590p(C9916d0 c9916d0) {
        String[] strArrMo39700b;
        if (this.f37395F == null || c9916d0.f37289a.isEmpty() || (strArrMo39700b = this.f37395F.mo39700b()) == null) {
            return;
        }
        for (String str : strArrMo39700b) {
            if (!c9916d0.f37289a.containsKey(str)) {
                this.f37395F.mo39699a(c9916d0);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: p0 */
    public void mo39591p0() {
        C12396a<Animator, d> c12396aM39704P = m39704P();
        this.f37399J = 0L;
        for (int i10 = 0; i10 < this.f37394E.size(); i10++) {
            Animator animator = this.f37394E.get(i10);
            d dVar = c12396aM39704P.get(animator);
            if (animator != null && dVar != null) {
                if (m39709B() >= 0) {
                    dVar.f37436f.setDuration(m39709B());
                }
                if (m39719R() >= 0) {
                    dVar.f37436f.setStartDelay(m39719R() + dVar.f37436f.getStartDelay());
                }
                if (m39713F() != null) {
                    dVar.f37436f.setInterpolator(m39713F());
                }
                this.f37425x.add(animator);
                this.f37399J = Math.max(this.f37399J, f.m39743a(animator));
            }
        }
        this.f37394E.clear();
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo39548q(@NonNull C9916d0 c9916d0);

    @NonNull
    /* JADX INFO: renamed from: q0 */
    public AbstractC9941q mo39592q0(@NonNull h hVar) {
        AbstractC9941q abstractC9941q;
        ArrayList<h> arrayList = this.f37393D;
        if (arrayList != null) {
            if (!arrayList.remove(hVar) && (abstractC9941q = this.f37392C) != null) {
                abstractC9941q.mo39592q0(hVar);
            }
            if (this.f37393D.size() == 0) {
                this.f37393D = null;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: r */
    public void m39738r(@NonNull ViewGroup viewGroup, boolean z10) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        C12396a<String, String> c12396a;
        m39739s(z10);
        if ((this.f37406e.size() > 0 || this.f37407f.size() > 0) && (((arrayList = this.f37408g) == null || arrayList.isEmpty()) && ((arrayList2 = this.f37409h) == null || arrayList2.isEmpty()))) {
            for (int i10 = 0; i10 < this.f37406e.size(); i10++) {
                View viewFindViewById = viewGroup.findViewById(this.f37406e.get(i10).intValue());
                if (viewFindViewById != null) {
                    C9916d0 c9916d0 = new C9916d0(viewFindViewById);
                    if (z10) {
                        mo39548q(c9916d0);
                    } else {
                        mo39547l(c9916d0);
                    }
                    c9916d0.f37291c.add(this);
                    mo39590p(c9916d0);
                    if (z10) {
                        m39708i(this.f37417p, viewFindViewById, c9916d0);
                    } else {
                        m39708i(this.f37418q, viewFindViewById, c9916d0);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f37407f.size(); i11++) {
                View view = this.f37407f.get(i11);
                C9916d0 c9916d1 = new C9916d0(view);
                if (z10) {
                    mo39548q(c9916d1);
                } else {
                    mo39547l(c9916d1);
                }
                c9916d1.f37291c.add(this);
                mo39590p(c9916d1);
                if (z10) {
                    m39708i(this.f37417p, view, c9916d1);
                } else {
                    m39708i(this.f37418q, view, c9916d1);
                }
            }
        } else {
            m39736o(viewGroup, z10);
        }
        if (z10 || (c12396a = this.f37397H) == null) {
            return;
        }
        int size = c12396a.getSize();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i12 = 0; i12 < size; i12++) {
            arrayList3.add(this.f37417p.f37297d.remove(this.f37397H.m47904f(i12)));
        }
        for (int i13 = 0; i13 < size; i13++) {
            View view2 = (View) arrayList3.get(i13);
            if (view2 != null) {
                this.f37417p.f37297d.put(this.f37397H.m47908j(i13), view2);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: r0 */
    public AbstractC9941q mo39593r0(@NonNull View view) {
        this.f37407f.remove(view);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public void m39739s(boolean z10) {
        if (z10) {
            this.f37417p.f37294a.clear();
            this.f37417p.f37295b.clear();
            this.f37417p.f37296c.m47878a();
        } else {
            this.f37418q.f37294a.clear();
            this.f37418q.f37295b.clear();
            this.f37418q.f37296c.m47878a();
        }
    }

    /* JADX INFO: renamed from: s0 */
    public void mo39594s0(View view) {
        if (this.f37390A) {
            if (!this.f37391B) {
                int size = this.f37425x.size();
                Animator[] animatorArr = (Animator[]) this.f37425x.toArray(this.f37426y);
                this.f37426y = f37386M;
                for (int i10 = size - 1; i10 >= 0; i10--) {
                    Animator animator = animatorArr[i10];
                    animatorArr[i10] = null;
                    animator.resume();
                }
                this.f37426y = animatorArr;
                m39735m0(i.f37451e, false);
            }
            this.f37390A = false;
        }
    }

    @Override // 
    @NonNull
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public AbstractC9941q clone() {
        try {
            AbstractC9941q abstractC9941q = (AbstractC9941q) super.clone();
            abstractC9941q.f37394E = new ArrayList<>();
            abstractC9941q.f37417p = new C9918e0();
            abstractC9941q.f37418q = new C9918e0();
            abstractC9941q.f37421t = null;
            abstractC9941q.f37422u = null;
            abstractC9941q.f37400K = null;
            abstractC9941q.f37392C = this;
            abstractC9941q.f37393D = null;
            return abstractC9941q;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m39740t0(Animator animator, C12396a<Animator, d> c12396a) {
        if (animator != null) {
            animator.addListener(new b(c12396a));
            m39732k(animator);
        }
    }

    @NonNull
    public String toString() {
        return mo39571E0(BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: u */
    public Animator mo39549u(@NonNull ViewGroup viewGroup, C9916d0 c9916d0, C9916d0 c9916d1) {
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public void mo39596u0() {
        m39712D0();
        C12396a<Animator, d> c12396aM39704P = m39704P();
        ArrayList<Animator> arrayList = this.f37394E;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Animator animator = arrayList.get(i10);
            i10++;
            Animator animator2 = animator;
            if (c12396aM39704P.containsKey(animator2)) {
                m39712D0();
                m39740t0(animator2, c12396aM39704P);
            }
        }
        this.f37394E.clear();
        m39742y();
    }

    /* JADX INFO: renamed from: v */
    public void mo39597v(@NonNull ViewGroup viewGroup, @NonNull C9918e0 c9918e0, @NonNull C9918e0 c9918e1, @NonNull ArrayList<C9916d0> arrayList, @NonNull ArrayList<C9916d0> arrayList2) {
        Animator animatorMo39549u;
        Animator animator;
        int i10;
        boolean z10;
        int i11;
        View view;
        C9916d0 c9916d0;
        Animator animator2;
        View view2;
        Animator animator3;
        C12396a<Animator, d> c12396aM39704P = m39704P();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z11 = m39718O().f37400K != null;
        long jMin = Long.MAX_VALUE;
        int i12 = 0;
        while (i12 < size) {
            C9916d0 c9916d1 = arrayList.get(i12);
            C9916d0 c9916d2 = arrayList2.get(i12);
            if (c9916d1 != null && !c9916d1.f37291c.contains(this)) {
                c9916d1 = null;
            }
            if (c9916d2 != null && !c9916d2.f37291c.contains(this)) {
                c9916d2 = null;
            }
            if (!(c9916d1 == null && c9916d2 == null) && ((c9916d1 == null || c9916d2 == null || mo39690d0(c9916d1, c9916d2)) && (animatorMo39549u = mo39549u(viewGroup, c9916d1, c9916d2)) != null)) {
                if (c9916d2 != null) {
                    View view3 = c9916d2.f37290b;
                    String[] strArrMo39545Y = mo39545Y();
                    if (strArrMo39545Y != null && strArrMo39545Y.length > 0) {
                        c9916d0 = new C9916d0(view3);
                        i10 = size;
                        z10 = z11;
                        C9916d0 c9916d3 = c9918e1.f37294a.get(view3);
                        i11 = i12;
                        if (c9916d3 != null) {
                            int i13 = 0;
                            while (i13 < strArrMo39545Y.length) {
                                Map<String, Object> map = c9916d0.f37289a;
                                int i14 = i13;
                                String str = strArrMo39545Y[i14];
                                map.put(str, c9916d3.f37289a.get(str));
                                i13 = i14 + 1;
                                strArrMo39545Y = strArrMo39545Y;
                            }
                        }
                        int size2 = c12396aM39704P.getSize();
                        int i15 = 0;
                        while (true) {
                            if (i15 >= size2) {
                                view2 = view3;
                                animator3 = animatorMo39549u;
                                break;
                            }
                            d dVar = c12396aM39704P.get(c12396aM39704P.m47904f(i15));
                            if (dVar.f37433c != null && dVar.f37431a == view3) {
                                view2 = view3;
                                if (dVar.f37432b.equals(m39715H()) && dVar.f37433c.equals(c9916d0)) {
                                    animator3 = null;
                                    break;
                                }
                            } else {
                                view2 = view3;
                            }
                            i15++;
                            view3 = view2;
                        }
                    } else {
                        view2 = view3;
                        i10 = size;
                        z10 = z11;
                        i11 = i12;
                        animator3 = animatorMo39549u;
                        c9916d0 = null;
                    }
                    animator = animator3;
                    view = view2;
                } else {
                    animator = animatorMo39549u;
                    i10 = size;
                    z10 = z11;
                    i11 = i12;
                    view = c9916d1.f37290b;
                    c9916d0 = null;
                }
                if (animator != null) {
                    AbstractC9950z abstractC9950z = this.f37395F;
                    if (abstractC9950z != null) {
                        long jMo39681c = abstractC9950z.mo39681c(viewGroup, this, c9916d1, c9916d2);
                        sparseIntArray.put(this.f37394E.size(), (int) jMo39681c);
                        jMin = Math.min(jMo39681c, jMin);
                    }
                    long j10 = jMin;
                    View view4 = view;
                    C9916d0 c9916d4 = c9916d0;
                    Animator animator4 = animator;
                    d dVar2 = new d(view4, m39715H(), this, viewGroup.getWindowId(), c9916d4, animator4);
                    if (z10) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(animator4);
                        animator2 = animatorSet;
                    } else {
                        animator2 = animator4;
                    }
                    c12396aM39704P.put(animator2, dVar2);
                    this.f37394E.add(animator2);
                    jMin = j10;
                }
            } else {
                i10 = size;
                z10 = z11;
                i11 = i12;
            }
            i12 = i11 + 1;
            size = i10;
            z11 = z10;
        }
        if (sparseIntArray.size() != 0) {
            for (int i16 = 0; i16 < sparseIntArray.size(); i16++) {
                d dVar3 = c12396aM39704P.get(this.f37394E.get(sparseIntArray.keyAt(i16)));
                dVar3.f37436f.setStartDelay((((long) sparseIntArray.valueAt(i16)) - jMin) + dVar3.f37436f.getStartDelay());
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public void mo39598v0(boolean z10) {
        this.f37424w = z10;
    }

    /* JADX INFO: renamed from: w0 */
    public void mo39599w0(long j10, long j11) {
        long jM39724X = m39724X();
        int i10 = 0;
        boolean z10 = j10 < j11;
        if ((j11 < 0 && j10 >= 0) || (j11 > jM39724X && j10 <= jM39724X)) {
            this.f37391B = false;
            m39735m0(i.f37447a, z10);
        }
        int size = this.f37425x.size();
        Animator[] animatorArr = (Animator[]) this.f37425x.toArray(this.f37426y);
        this.f37426y = f37386M;
        while (i10 < size) {
            Animator animator = animatorArr[i10];
            animatorArr[i10] = null;
            f.m39744b(animator, Math.min(Math.max(0L, j10), f.m39743a(animator)));
            i10++;
            jM39724X = jM39724X;
        }
        long j12 = jM39724X;
        this.f37426y = animatorArr;
        if ((j10 <= j12 || j11 > j12) && (j10 >= 0 || j11 < 0)) {
            return;
        }
        if (j10 > j12) {
            this.f37391B = true;
        }
        m39735m0(i.f37448b, z10);
    }

    @NonNull
    /* JADX INFO: renamed from: x */
    public InterfaceC9910a0 m39741x() {
        g gVar = new g();
        this.f37400K = gVar;
        mo39587c(gVar);
        return this.f37400K;
    }

    @NonNull
    /* JADX INFO: renamed from: x0 */
    public AbstractC9941q mo39600x0(long j10) {
        this.f37404c = j10;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public void m39742y() {
        int i10 = this.f37427z - 1;
        this.f37427z = i10;
        if (i10 == 0) {
            m39735m0(i.f37448b, false);
            for (int i11 = 0; i11 < this.f37417p.f37296c.m47887p(); i11++) {
                View viewM47888q = this.f37417p.f37296c.m47888q(i11);
                if (viewM47888q != null) {
                    viewM47888q.setHasTransientState(false);
                }
            }
            for (int i12 = 0; i12 < this.f37418q.f37296c.m47887p(); i12++) {
                View viewM47888q2 = this.f37418q.f37296c.m47888q(i12);
                if (viewM47888q2 != null) {
                    viewM47888q2.setHasTransientState(false);
                }
            }
            this.f37391B = true;
        }
    }

    /* JADX INFO: renamed from: y0 */
    public void mo39601y0(e eVar) {
        this.f37396G = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public void mo39602z(ViewGroup viewGroup) {
        C12396a<Animator, d> c12396aM39704P = m39704P();
        int size = c12396aM39704P.getSize();
        if (viewGroup == null || size == 0) {
            return;
        }
        WindowId windowId = viewGroup.getWindowId();
        C12396a c12396a = new C12396a(c12396aM39704P);
        c12396aM39704P.clear();
        for (int i10 = size - 1; i10 >= 0; i10--) {
            d dVar = (d) c12396a.m47908j(i10);
            if (dVar.f37431a != null && windowId.equals(dVar.f37434d)) {
                ((Animator) c12396a.m47904f(i10)).end();
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: z0 */
    public AbstractC9941q mo39603z0(TimeInterpolator timeInterpolator) {
        this.f37405d = timeInterpolator;
        return this;
    }
}
