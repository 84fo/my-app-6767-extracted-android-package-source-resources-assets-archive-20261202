package p121f4;

import android.app.Activity;
import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import androidx.fragment.app.FragmentContainerView;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0683c1;
import p094e4.C4062b;
import p148g4.C5628c;

/* JADX INFO: renamed from: f4.r0 */
/* JADX INFO: loaded from: classes.dex */
public class C4922r0 {

    /* JADX INFO: renamed from: a */
    public final C4892d0 f20011a;

    /* JADX INFO: renamed from: b */
    public final C4924s0 f20012b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final ComponentCallbacksC4919q f20013c;

    /* JADX INFO: renamed from: d */
    public boolean f20014d = false;

    /* JADX INFO: renamed from: e */
    public int f20015e = -1;

    /* JADX INFO: renamed from: f4.r0$a */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f20016a;

        public a(View view) {
            this.f20016a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f20016a.removeOnAttachStateChangeListener(this);
            C0400o0.m2277j0(this.f20016a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: f4.r0$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20018a;

        static {
            int[] iArr = new int[AbstractC0702l.b.values().length];
            f20018a = iArr;
            try {
                iArr[AbstractC0702l.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20018a[AbstractC0702l.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20018a[AbstractC0702l.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20018a[AbstractC0702l.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C4922r0(@NonNull C4892d0 c4892d0, @NonNull C4924s0 c4924s0, @NonNull ComponentCallbacksC4919q componentCallbacksC4919q) {
        this.f20011a = c4892d0;
        this.f20012b = c4924s0;
        this.f20013c = componentCallbacksC4919q;
    }

    /* JADX INFO: renamed from: a */
    public void m23550a() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f20013c);
        }
        Bundle bundle = this.f20013c.f19929b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        this.f20013c.m23496g1(bundle2);
        this.f20011a.m23173a(this.f20013c, bundle2, false);
    }

    /* JADX INFO: renamed from: b */
    public void m23551b() {
        ComponentCallbacksC4919q componentCallbacksC4919qM23259q0 = AbstractC4908k0.m23259q0(this.f20013c.f19910J);
        ComponentCallbacksC4919q componentCallbacksC4919qM23452J = this.f20013c.m23452J();
        if (componentCallbacksC4919qM23259q0 != null && !componentCallbacksC4919qM23259q0.equals(componentCallbacksC4919qM23452J)) {
            ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
            C5628c.m25512l(componentCallbacksC4919q, componentCallbacksC4919qM23259q0, componentCallbacksC4919q.f19901A);
        }
        int iM23582j = this.f20012b.m23582j(this.f20013c);
        ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f20013c;
        componentCallbacksC4919q2.f19910J.addView(componentCallbacksC4919q2.f19911K, iM23582j);
    }

    /* JADX INFO: renamed from: c */
    public void m23552c() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f20013c);
        }
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        ComponentCallbacksC4919q componentCallbacksC4919q2 = componentCallbacksC4919q.f19938h;
        C4922r0 c4922r0M23586n = null;
        if (componentCallbacksC4919q2 != null) {
            C4922r0 c4922r0M23586n2 = this.f20012b.m23586n(componentCallbacksC4919q2.f19936f);
            if (c4922r0M23586n2 == null) {
                throw new IllegalStateException("Fragment " + this.f20013c + " declared target fragment " + this.f20013c.f19938h + " that does not belong to this FragmentManager!");
            }
            ComponentCallbacksC4919q componentCallbacksC4919q3 = this.f20013c;
            componentCallbacksC4919q3.f19939i = componentCallbacksC4919q3.f19938h.f19936f;
            componentCallbacksC4919q3.f19938h = null;
            c4922r0M23586n = c4922r0M23586n2;
        } else {
            String str = componentCallbacksC4919q.f19939i;
            if (str != null && (c4922r0M23586n = this.f20012b.m23586n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f20013c + " declared target fragment " + this.f20013c.f19939i + " that does not belong to this FragmentManager!");
            }
        }
        if (c4922r0M23586n != null) {
            c4922r0M23586n.m23562m();
        }
        ComponentCallbacksC4919q componentCallbacksC4919q4 = this.f20013c;
        componentCallbacksC4919q4.f19953w = componentCallbacksC4919q4.f19952v.m23261A0();
        ComponentCallbacksC4919q componentCallbacksC4919q5 = this.f20013c;
        componentCallbacksC4919q5.f19955y = componentCallbacksC4919q5.f19952v.m23268D0();
        this.f20011a.m23179g(this.f20013c, false);
        this.f20013c.m23498h1();
        this.f20011a.m23174b(this.f20013c, false);
    }

    /* JADX INFO: renamed from: d */
    public int m23553d() {
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        if (componentCallbacksC4919q.f19952v == null) {
            return componentCallbacksC4919q.f19927a;
        }
        int iMin = this.f20015e;
        int i10 = b.f20018a[componentCallbacksC4919q.f19921U.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f20013c;
        if (componentCallbacksC4919q2.f19946p) {
            if (componentCallbacksC4919q2.f19947q) {
                iMin = Math.max(this.f20015e, 2);
                View view = this.f20013c.f19911K;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f20015e < 4 ? Math.min(iMin, componentCallbacksC4919q2.f19927a) : Math.min(iMin, 1);
            }
        }
        ComponentCallbacksC4919q componentCallbacksC4919q3 = this.f20013c;
        if (componentCallbacksC4919q3.f19948r && componentCallbacksC4919q3.f19910J == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!this.f20013c.f19942l) {
            iMin = Math.min(iMin, 1);
        }
        ComponentCallbacksC4919q componentCallbacksC4919q4 = this.f20013c;
        ViewGroup viewGroup = componentCallbacksC4919q4.f19910J;
        AbstractC4890c1.d.a aVarM23134s = viewGroup != null ? AbstractC4890c1.m23114u(viewGroup, componentCallbacksC4919q4.m23455L()).m23134s(this) : null;
        if (aVarM23134s == AbstractC4890c1.d.a.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (aVarM23134s == AbstractC4890c1.d.a.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            ComponentCallbacksC4919q componentCallbacksC4919q5 = this.f20013c;
            if (componentCallbacksC4919q5.f19943m) {
                iMin = componentCallbacksC4919q5.m23525s0() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        ComponentCallbacksC4919q componentCallbacksC4919q6 = this.f20013c;
        if (componentCallbacksC4919q6.f19912L && componentCallbacksC4919q6.f19927a < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (this.f20013c.f19944n) {
            iMin = Math.max(iMin, 3);
        }
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f20013c);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    public void m23554e() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f20013c);
        }
        Bundle bundle = this.f20013c.f19929b;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        if (componentCallbacksC4919q.f19919S) {
            componentCallbacksC4919q.f19927a = 1;
            componentCallbacksC4919q.m23454K1();
        } else {
            this.f20011a.m23180h(componentCallbacksC4919q, bundle2, false);
            this.f20013c.m23505k1(bundle2);
            this.f20011a.m23175c(this.f20013c, bundle2, false);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m23555f() {
        String resourceName;
        if (this.f20013c.f19946p) {
            return;
        }
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f20013c);
        }
        Bundle bundle = this.f20013c.f19929b;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterM23520q1 = this.f20013c.m23520q1(bundle2);
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        ViewGroup viewGroup2 = componentCallbacksC4919q.f19910J;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i10 = componentCallbacksC4919q.f19901A;
            if (i10 != 0) {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f20013c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) componentCallbacksC4919q.f19952v.m23364w0().mo23092d(this.f20013c.f19901A);
                if (viewGroup == null) {
                    ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f20013c;
                    if (!componentCallbacksC4919q2.f19949s && !componentCallbacksC4919q2.f19948r) {
                        try {
                            resourceName = componentCallbacksC4919q2.m23471S().getResourceName(this.f20013c.f19901A);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f20013c.f19901A) + " (" + resourceName + ") for fragment " + this.f20013c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C5628c.m25511k(this.f20013c, viewGroup);
                }
            }
        }
        ComponentCallbacksC4919q componentCallbacksC4919q3 = this.f20013c;
        componentCallbacksC4919q3.f19910J = viewGroup;
        componentCallbacksC4919q3.mo23418m1(layoutInflaterM23520q1, viewGroup, bundle2);
        if (this.f20013c.f19911K != null) {
            if (AbstractC4908k0.m23245N0(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + this.f20013c);
            }
            this.f20013c.f19911K.setSaveFromParentEnabled(false);
            ComponentCallbacksC4919q componentCallbacksC4919q4 = this.f20013c;
            componentCallbacksC4919q4.f19911K.setTag(C4062b.f17030a, componentCallbacksC4919q4);
            if (viewGroup != null) {
                m23551b();
            }
            ComponentCallbacksC4919q componentCallbacksC4919q5 = this.f20013c;
            if (componentCallbacksC4919q5.f19903C) {
                componentCallbacksC4919q5.f19911K.setVisibility(8);
            }
            if (this.f20013c.f19911K.isAttachedToWindow()) {
                C0400o0.m2277j0(this.f20013c.f19911K);
            } else {
                View view = this.f20013c.f19911K;
                view.addOnAttachStateChangeListener(new a(view));
            }
            this.f20013c.m23437D1();
            C4892d0 c4892d0 = this.f20011a;
            ComponentCallbacksC4919q componentCallbacksC4919q6 = this.f20013c;
            c4892d0.m23185m(componentCallbacksC4919q6, componentCallbacksC4919q6.f19911K, bundle2, false);
            int visibility = this.f20013c.f19911K.getVisibility();
            this.f20013c.m23478U1(this.f20013c.f19911K.getAlpha());
            ComponentCallbacksC4919q componentCallbacksC4919q7 = this.f20013c;
            if (componentCallbacksC4919q7.f19910J != null && visibility == 0) {
                View viewFindFocus = componentCallbacksC4919q7.f19911K.findFocus();
                if (viewFindFocus != null) {
                    this.f20013c.m23470R1(viewFindFocus);
                    if (AbstractC4908k0.m23245N0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f20013c);
                    }
                }
                this.f20013c.f19911K.setAlpha(0.0f);
            }
        }
        this.f20013c.f19927a = 2;
    }

    /* JADX INFO: renamed from: g */
    public void m23556g() {
        ComponentCallbacksC4919q componentCallbacksC4919qM23578f;
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f20013c);
        }
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        boolean zIsChangingConfigurations = true;
        boolean z10 = componentCallbacksC4919q.f19943m && !componentCallbacksC4919q.m23525s0();
        if (z10) {
            ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f20013c;
            if (!componentCallbacksC4919q2.f19945o) {
                this.f20012b.m23572B(componentCallbacksC4919q2.f19936f, null);
            }
        }
        if (!z10 && !this.f20012b.m23588p().m23405q(this.f20013c)) {
            String str = this.f20013c.f19939i;
            if (str != null && (componentCallbacksC4919qM23578f = this.f20012b.m23578f(str)) != null && componentCallbacksC4919qM23578f.f19905E) {
                this.f20013c.f19938h = componentCallbacksC4919qM23578f;
            }
            this.f20013c.f19927a = 0;
            return;
        }
        AbstractC4883a0<?> abstractC4883a0 = this.f20013c.f19953w;
        if (abstractC4883a0 instanceof InterfaceC0683c1) {
            zIsChangingConfigurations = this.f20012b.m23588p().m23402n();
        } else if (abstractC4883a0.getContext() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC4883a0.getContext()).isChangingConfigurations();
        }
        if ((z10 && !this.f20013c.f19945o) || zIsChangingConfigurations) {
            this.f20012b.m23588p().m23395f(this.f20013c, false);
        }
        this.f20013c.m23513n1();
        this.f20011a.m23176d(this.f20013c, false);
        for (C4922r0 c4922r0 : this.f20012b.m23583k()) {
            if (c4922r0 != null) {
                ComponentCallbacksC4919q componentCallbacksC4919qM23560k = c4922r0.m23560k();
                if (this.f20013c.f19936f.equals(componentCallbacksC4919qM23560k.f19939i)) {
                    componentCallbacksC4919qM23560k.f19938h = this.f20013c;
                    componentCallbacksC4919qM23560k.f19939i = null;
                }
            }
        }
        ComponentCallbacksC4919q componentCallbacksC4919q3 = this.f20013c;
        String str2 = componentCallbacksC4919q3.f19939i;
        if (str2 != null) {
            componentCallbacksC4919q3.f19938h = this.f20012b.m23578f(str2);
        }
        this.f20012b.m23591s(this);
    }

    /* JADX INFO: renamed from: h */
    public void m23557h() {
        View view;
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f20013c);
        }
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        ViewGroup viewGroup = componentCallbacksC4919q.f19910J;
        if (viewGroup != null && (view = componentCallbacksC4919q.f19911K) != null) {
            viewGroup.removeView(view);
        }
        this.f20013c.m23515o1();
        this.f20011a.m23186n(this.f20013c, false);
        ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f20013c;
        componentCallbacksC4919q2.f19910J = null;
        componentCallbacksC4919q2.f19911K = null;
        componentCallbacksC4919q2.f19923W = null;
        componentCallbacksC4919q2.f19924X.mo3601o(null);
        this.f20013c.f19947q = false;
    }

    /* JADX INFO: renamed from: i */
    public void m23558i() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f20013c);
        }
        this.f20013c.m23518p1();
        this.f20011a.m23177e(this.f20013c, false);
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        componentCallbacksC4919q.f19927a = -1;
        componentCallbacksC4919q.f19953w = null;
        componentCallbacksC4919q.f19955y = null;
        componentCallbacksC4919q.f19952v = null;
        if ((!componentCallbacksC4919q.f19943m || componentCallbacksC4919q.m23525s0()) && !this.f20012b.m23588p().m23405q(this.f20013c)) {
            return;
        }
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f20013c);
        }
        this.f20013c.m23512n0();
    }

    /* JADX INFO: renamed from: j */
    public void m23559j() {
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        if (componentCallbacksC4919q.f19946p && componentCallbacksC4919q.f19947q && !componentCallbacksC4919q.f19950t) {
            if (AbstractC4908k0.m23245N0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f20013c);
            }
            Bundle bundle = this.f20013c.f19929b;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f20013c;
            componentCallbacksC4919q2.mo23418m1(componentCallbacksC4919q2.m23520q1(bundle2), null, bundle2);
            View view = this.f20013c.f19911K;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                ComponentCallbacksC4919q componentCallbacksC4919q3 = this.f20013c;
                componentCallbacksC4919q3.f19911K.setTag(C4062b.f17030a, componentCallbacksC4919q3);
                ComponentCallbacksC4919q componentCallbacksC4919q4 = this.f20013c;
                if (componentCallbacksC4919q4.f19903C) {
                    componentCallbacksC4919q4.f19911K.setVisibility(8);
                }
                this.f20013c.m23437D1();
                C4892d0 c4892d0 = this.f20011a;
                ComponentCallbacksC4919q componentCallbacksC4919q5 = this.f20013c;
                c4892d0.m23185m(componentCallbacksC4919q5, componentCallbacksC4919q5.f19911K, bundle2, false);
                this.f20013c.f19927a = 2;
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public ComponentCallbacksC4919q m23560k() {
        return this.f20013c;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m23561l(@NonNull View view) {
        if (view == this.f20013c.f19911K) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f20013c.f19911K) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public void m23562m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f20014d) {
            if (AbstractC4908k0.m23245N0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m23560k());
                return;
            }
            return;
        }
        try {
            this.f20014d = true;
            boolean z10 = false;
            while (true) {
                int iM23553d = m23553d();
                ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
                int i10 = componentCallbacksC4919q.f19927a;
                if (iM23553d == i10) {
                    if (!z10 && i10 == -1 && componentCallbacksC4919q.f19943m && !componentCallbacksC4919q.m23525s0() && !this.f20013c.f19945o) {
                        if (AbstractC4908k0.m23245N0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f20013c);
                        }
                        this.f20012b.m23588p().m23395f(this.f20013c, true);
                        this.f20012b.m23591s(this);
                        if (AbstractC4908k0.m23245N0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f20013c);
                        }
                        this.f20013c.m23512n0();
                    }
                    ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f20013c;
                    if (componentCallbacksC4919q2.f19917Q) {
                        if (componentCallbacksC4919q2.f19911K != null && (viewGroup = componentCallbacksC4919q2.f19910J) != null) {
                            AbstractC4890c1 abstractC4890c1M23114u = AbstractC4890c1.m23114u(viewGroup, componentCallbacksC4919q2.m23455L());
                            if (this.f20013c.f19903C) {
                                abstractC4890c1M23114u.m23126k(this);
                            } else {
                                abstractC4890c1M23114u.m23128m(this);
                            }
                        }
                        ComponentCallbacksC4919q componentCallbacksC4919q3 = this.f20013c;
                        AbstractC4908k0 abstractC4908k0 = componentCallbacksC4919q3.f19952v;
                        if (abstractC4908k0 != null) {
                            abstractC4908k0.m23283L0(componentCallbacksC4919q3);
                        }
                        ComponentCallbacksC4919q componentCallbacksC4919q4 = this.f20013c;
                        componentCallbacksC4919q4.f19917Q = false;
                        componentCallbacksC4919q4.mo7018P0(componentCallbacksC4919q4.f19903C);
                        this.f20013c.f19954x.m23286N();
                    }
                    return;
                }
                if (iM23553d <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            m23558i();
                            break;
                        case 0:
                            if (componentCallbacksC4919q.f19945o && this.f20012b.m23589q(componentCallbacksC4919q.f19936f) == null) {
                                this.f20012b.m23572B(this.f20013c.f19936f, m23566q());
                            }
                            m23556g();
                            break;
                        case 1:
                            m23557h();
                            this.f20013c.f19927a = 1;
                            break;
                        case 2:
                            componentCallbacksC4919q.f19947q = false;
                            componentCallbacksC4919q.f19927a = 2;
                            break;
                        case 3:
                            if (AbstractC4908k0.m23245N0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f20013c);
                            }
                            ComponentCallbacksC4919q componentCallbacksC4919q5 = this.f20013c;
                            if (componentCallbacksC4919q5.f19945o) {
                                this.f20012b.m23572B(componentCallbacksC4919q5.f19936f, m23566q());
                            } else if (componentCallbacksC4919q5.f19911K != null && componentCallbacksC4919q5.f19931c == null) {
                                m23567r();
                            }
                            ComponentCallbacksC4919q componentCallbacksC4919q6 = this.f20013c;
                            if (componentCallbacksC4919q6.f19911K != null && (viewGroup2 = componentCallbacksC4919q6.f19910J) != null) {
                                AbstractC4890c1.m23114u(viewGroup2, componentCallbacksC4919q6.m23455L()).m23127l(this);
                            }
                            this.f20013c.f19927a = 3;
                            break;
                        case 4:
                            m23570u();
                            break;
                        case 5:
                            componentCallbacksC4919q.f19927a = 5;
                            break;
                        case 6:
                            m23563n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            m23552c();
                            break;
                        case 1:
                            m23554e();
                            break;
                        case 2:
                            m23559j();
                            m23555f();
                            break;
                        case 3:
                            m23550a();
                            break;
                        case 4:
                            if (componentCallbacksC4919q.f19911K != null && (viewGroup3 = componentCallbacksC4919q.f19910J) != null) {
                                AbstractC4890c1.m23114u(viewGroup3, componentCallbacksC4919q.m23455L()).m23125j(AbstractC4890c1.d.b.m23169c(this.f20013c.f19911K.getVisibility()), this);
                            }
                            this.f20013c.f19927a = 4;
                            break;
                        case 5:
                            m23569t();
                            break;
                        case 6:
                            componentCallbacksC4919q.f19927a = 6;
                            break;
                        case 7:
                            m23565p();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.f20014d = false;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m23563n() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f20013c);
        }
        this.f20013c.m23534v1();
        this.f20011a.m23178f(this.f20013c, false);
    }

    /* JADX INFO: renamed from: o */
    public void m23564o(@NonNull ClassLoader classLoader) {
        Bundle bundle = this.f20013c.f19929b;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (this.f20013c.f19929b.getBundle("savedInstanceState") == null) {
            this.f20013c.f19929b.putBundle("savedInstanceState", new Bundle());
        }
        try {
            ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
            componentCallbacksC4919q.f19931c = componentCallbacksC4919q.f19929b.getSparseParcelableArray("viewState");
            ComponentCallbacksC4919q componentCallbacksC4919q2 = this.f20013c;
            componentCallbacksC4919q2.f19933d = componentCallbacksC4919q2.f19929b.getBundle("viewRegistryState");
            C4920q0 c4920q0 = (C4920q0) this.f20013c.f19929b.getParcelable("state");
            if (c4920q0 != null) {
                ComponentCallbacksC4919q componentCallbacksC4919q3 = this.f20013c;
                componentCallbacksC4919q3.f19939i = c4920q0.f20007m;
                componentCallbacksC4919q3.f19940j = c4920q0.f20008n;
                Boolean bool = componentCallbacksC4919q3.f19935e;
                if (bool != null) {
                    componentCallbacksC4919q3.f19913M = bool.booleanValue();
                    this.f20013c.f19935e = null;
                } else {
                    componentCallbacksC4919q3.f19913M = c4920q0.f20009o;
                }
            }
            ComponentCallbacksC4919q componentCallbacksC4919q4 = this.f20013c;
            if (componentCallbacksC4919q4.f19913M) {
                return;
            }
            componentCallbacksC4919q4.f19912L = true;
        } catch (BadParcelableException e10) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + m23560k(), e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m23565p() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f20013c);
        }
        View viewM23438E = this.f20013c.m23438E();
        if (viewM23438E != null && m23561l(viewM23438E)) {
            boolean zRequestFocus = viewM23438E.requestFocus();
            if (AbstractC4908k0.m23245N0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(viewM23438E);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f20013c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f20013c.f19911K.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f20013c.m23470R1(null);
        this.f20013c.m23544z1();
        this.f20011a.m23181i(this.f20013c, false);
        this.f20012b.m23572B(this.f20013c.f19936f, null);
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        componentCallbacksC4919q.f19929b = null;
        componentCallbacksC4919q.f19931c = null;
        componentCallbacksC4919q.f19933d = null;
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public Bundle m23566q() {
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        ComponentCallbacksC4919q componentCallbacksC4919q = this.f20013c;
        if (componentCallbacksC4919q.f19927a == -1 && (bundle = componentCallbacksC4919q.f19929b) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putParcelable("state", new C4920q0(this.f20013c));
        if (this.f20013c.f19927a > 0) {
            Bundle bundle3 = new Bundle();
            this.f20013c.m23430A1(bundle3);
            if (!bundle3.isEmpty()) {
                bundle2.putBundle("savedInstanceState", bundle3);
            }
            this.f20011a.m23182j(this.f20013c, bundle3, false);
            Bundle bundle4 = new Bundle();
            this.f20013c.f19926Z.m20407e(bundle4);
            if (!bundle4.isEmpty()) {
                bundle2.putBundle("registryState", bundle4);
            }
            Bundle bundleM23345p1 = this.f20013c.f19954x.m23345p1();
            if (!bundleM23345p1.isEmpty()) {
                bundle2.putBundle("childFragmentManager", bundleM23345p1);
            }
            if (this.f20013c.f19911K != null) {
                m23567r();
            }
            SparseArray<Parcelable> sparseArray = this.f20013c.f19931c;
            if (sparseArray != null) {
                bundle2.putSparseParcelableArray("viewState", sparseArray);
            }
            Bundle bundle5 = this.f20013c.f19933d;
            if (bundle5 != null) {
                bundle2.putBundle("viewRegistryState", bundle5);
            }
        }
        Bundle bundle6 = this.f20013c.f19937g;
        if (bundle6 != null) {
            bundle2.putBundle("arguments", bundle6);
        }
        return bundle2;
    }

    /* JADX INFO: renamed from: r */
    public void m23567r() {
        if (this.f20013c.f19911K == null) {
            return;
        }
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f20013c + " with view " + this.f20013c.f19911K);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f20013c.f19911K.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f20013c.f19931c = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f20013c.f19923W.m23670f(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f20013c.f19933d = bundle;
    }

    /* JADX INFO: renamed from: s */
    public void m23568s(int i10) {
        this.f20015e = i10;
    }

    /* JADX INFO: renamed from: t */
    public void m23569t() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f20013c);
        }
        this.f20013c.m23432B1();
        this.f20011a.m23183k(this.f20013c, false);
    }

    /* JADX INFO: renamed from: u */
    public void m23570u() {
        if (AbstractC4908k0.m23245N0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f20013c);
        }
        this.f20013c.m23434C1();
        this.f20011a.m23184l(this.f20013c, false);
    }

    public C4922r0(@NonNull C4892d0 c4892d0, @NonNull C4924s0 c4924s0, @NonNull ClassLoader classLoader, @NonNull C4937z c4937z, @NonNull Bundle bundle) {
        this.f20011a = c4892d0;
        this.f20012b = c4924s0;
        ComponentCallbacksC4919q componentCallbacksC4919qM23547a = ((C4920q0) bundle.getParcelable("state")).m23547a(c4937z, classLoader);
        this.f20013c = componentCallbacksC4919qM23547a;
        componentCallbacksC4919qM23547a.f19929b = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        componentCallbacksC4919qM23547a.m23463O1(bundle2);
        if (AbstractC4908k0.m23245N0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + componentCallbacksC4919qM23547a);
        }
    }

    public C4922r0(@NonNull C4892d0 c4892d0, @NonNull C4924s0 c4924s0, @NonNull ComponentCallbacksC4919q componentCallbacksC4919q, @NonNull Bundle bundle) {
        this.f20011a = c4892d0;
        this.f20012b = c4924s0;
        this.f20013c = componentCallbacksC4919q;
        componentCallbacksC4919q.f19931c = null;
        componentCallbacksC4919q.f19933d = null;
        componentCallbacksC4919q.f19951u = 0;
        componentCallbacksC4919q.f19947q = false;
        componentCallbacksC4919q.f19942l = false;
        ComponentCallbacksC4919q componentCallbacksC4919q2 = componentCallbacksC4919q.f19938h;
        componentCallbacksC4919q.f19939i = componentCallbacksC4919q2 != null ? componentCallbacksC4919q2.f19936f : null;
        componentCallbacksC4919q.f19938h = null;
        componentCallbacksC4919q.f19929b = bundle;
        componentCallbacksC4919q.f19937g = bundle.getBundle("arguments");
    }
}
