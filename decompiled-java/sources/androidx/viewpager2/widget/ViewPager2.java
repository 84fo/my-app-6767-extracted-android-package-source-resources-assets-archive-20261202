package androidx.viewpager2.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import androidx.recyclerview.widget.C0800o;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.mlkit.vision.barcode.common.Barcode;
import p452t5.C11181a;
import p470u5.InterfaceC11650a;
import p498v5.C11987b;
import p580y2.C13038p;
import p580y2.InterfaceC13041s;

/* JADX INFO: loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {

    /* JADX INFO: renamed from: u */
    public static boolean f3749u = true;

    /* JADX INFO: renamed from: a */
    public final Rect f3750a;

    /* JADX INFO: renamed from: b */
    public final Rect f3751b;

    /* JADX INFO: renamed from: c */
    public C0830a f3752c;

    /* JADX INFO: renamed from: d */
    public int f3753d;

    /* JADX INFO: renamed from: e */
    public boolean f3754e;

    /* JADX INFO: renamed from: f */
    public RecyclerView.AbstractC0763j f3755f;

    /* JADX INFO: renamed from: g */
    public LinearLayoutManager f3756g;

    /* JADX INFO: renamed from: h */
    public int f3757h;

    /* JADX INFO: renamed from: i */
    public Parcelable f3758i;

    /* JADX INFO: renamed from: j */
    public RecyclerView f3759j;

    /* JADX INFO: renamed from: k */
    public C0800o f3760k;

    /* JADX INFO: renamed from: l */
    public C0832c f3761l;

    /* JADX INFO: renamed from: m */
    public C0830a f3762m;

    /* JADX INFO: renamed from: n */
    public C11987b f3763n;

    /* JADX INFO: renamed from: o */
    public C0831b f3764o;

    /* JADX INFO: renamed from: p */
    public RecyclerView.AbstractC0767n f3765p;

    /* JADX INFO: renamed from: q */
    public boolean f3766q;

    /* JADX INFO: renamed from: r */
    public boolean f3767r;

    /* JADX INFO: renamed from: s */
    public int f3768s;

    /* JADX INFO: renamed from: t */
    public AbstractC0819e f3769t;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$a */
    public class C0815a extends AbstractC0821g {
        public C0815a() {
            super(null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0821g, androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: a */
        public void mo4246a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f3754e = true;
            viewPager2.f3761l.m4956l();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$b */
    public class C0816b extends AbstractC0823i {
        public C0816b() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823i
        /* JADX INFO: renamed from: a */
        public void mo4909a(int i10) {
            if (i10 == 0) {
                ViewPager2.this.m4908o();
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823i
        /* JADX INFO: renamed from: c */
        public void mo4910c(int i10) {
            ViewPager2 viewPager2 = ViewPager2.this;
            if (viewPager2.f3753d != i10) {
                viewPager2.f3753d = i10;
                viewPager2.f3769t.mo4928r();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$c */
    public class C0817c extends AbstractC0823i {
        public C0817c() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0823i
        /* JADX INFO: renamed from: c */
        public void mo4910c(int i10) {
            ViewPager2.this.clearFocus();
            if (ViewPager2.this.hasFocus()) {
                ViewPager2.this.f3759j.requestFocus(2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$d */
    public class C0818d implements RecyclerView.InterfaceC0772s {
        public C0818d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0772s
        /* JADX INFO: renamed from: a */
        public void mo4396a(@NonNull View view) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC0772s
        /* JADX INFO: renamed from: b */
        public void mo4397b(@NonNull View view) {
            RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
            if (((ViewGroup.MarginLayoutParams) c0771r).width != -1 || ((ViewGroup.MarginLayoutParams) c0771r).height != -1) {
                throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$e */
    public abstract class AbstractC0819e {
        public AbstractC0819e() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo4911a() {
            return false;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo4912b(int i10) {
            return false;
        }

        /* JADX INFO: renamed from: c */
        public boolean mo4913c(int i10, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: d */
        public boolean mo4914d() {
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void mo4915e(RecyclerView.AbstractC0761h<?> abstractC0761h) {
        }

        /* JADX INFO: renamed from: f */
        public void mo4916f(RecyclerView.AbstractC0761h<?> abstractC0761h) {
        }

        /* JADX INFO: renamed from: g */
        public String mo4917g() {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: h */
        public void mo4918h(@NonNull C0830a c0830a, @NonNull RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: i */
        public void mo4919i(AccessibilityNodeInfo accessibilityNodeInfo) {
        }

        /* JADX INFO: renamed from: j */
        public void mo4920j(@NonNull C13038p c13038p) {
        }

        /* JADX INFO: renamed from: k */
        public void mo4921k(@NonNull View view, @NonNull C13038p c13038p) {
        }

        /* JADX INFO: renamed from: l */
        public boolean mo4922l(int i10) {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: m */
        public boolean mo4923m(int i10, Bundle bundle) {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: n */
        public void mo4924n() {
        }

        /* JADX INFO: renamed from: o */
        public CharSequence mo4925o() {
            throw new IllegalStateException("Not implemented.");
        }

        /* JADX INFO: renamed from: p */
        public void mo4926p(@NonNull AccessibilityEvent accessibilityEvent) {
        }

        /* JADX INFO: renamed from: q */
        public void mo4927q() {
        }

        /* JADX INFO: renamed from: r */
        public void mo4928r() {
        }

        /* JADX INFO: renamed from: s */
        public void mo4929s() {
        }

        /* JADX INFO: renamed from: t */
        public void mo4930t() {
        }

        public /* synthetic */ AbstractC0819e(ViewPager2 viewPager2, C0815a c0815a) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$f */
    public class C0820f extends AbstractC0819e {
        public C0820f() {
            super(ViewPager2.this, null);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: b */
        public boolean mo4912b(int i10) {
            return (i10 == 8192 || i10 == 4096) && !ViewPager2.this.m4898e();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: d */
        public boolean mo4914d() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: j */
        public void mo4920j(@NonNull C13038p c13038p) {
            if (ViewPager2.this.m4898e()) {
                return;
            }
            c13038p.m49759d0(C13038p.a.f47767r);
            c13038p.m49759d0(C13038p.a.f47766q);
            c13038p.m49728G0(false);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: l */
        public boolean mo4922l(int i10) {
            if (mo4912b(i10)) {
                return false;
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: o */
        public CharSequence mo4925o() {
            if (mo4914d()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$g */
    public static abstract class AbstractC0821g extends RecyclerView.AbstractC0763j {
        public AbstractC0821g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: a */
        public abstract void mo4246a();

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: b */
        public final void mo4247b(int i10, int i11) {
            mo4246a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: c */
        public final void mo4248c(int i10, int i11, Object obj) {
            mo4246a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: d */
        public final void mo4249d(int i10, int i11) {
            mo4246a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: e */
        public final void mo4250e(int i10, int i11, int i12) {
            mo4246a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0763j
        /* JADX INFO: renamed from: f */
        public final void mo4251f(int i10, int i11) {
            mo4246a();
        }

        public /* synthetic */ AbstractC0821g(C0815a c0815a) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$h */
    public class C0822h extends LinearLayoutManager {
        public C0822h(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0770q
        /* JADX INFO: renamed from: R0 */
        public void mo3827R0(@NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0, @NonNull C13038p c13038p) {
            super.mo3827R0(c0777x, c0752c0, c13038p);
            ViewPager2.this.f3769t.mo4920j(c13038p);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* JADX INFO: renamed from: R1 */
        public void mo3910R1(@NonNull RecyclerView.C0752c0 c0752c0, @NonNull int[] iArr) {
            int offscreenPageLimit = ViewPager2.this.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.mo3910R1(c0752c0, iArr);
                return;
            }
            int pageSize = ViewPager2.this.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
        /* JADX INFO: renamed from: U0 */
        public void mo3832U0(@NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0, @NonNull View view, @NonNull C13038p c13038p) {
            ViewPager2.this.f3769t.mo4921k(view, c13038p);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
        /* JADX INFO: renamed from: m1 */
        public boolean mo4358m1(@NonNull RecyclerView.C0777x c0777x, @NonNull RecyclerView.C0752c0 c0752c0, int i10, Bundle bundle) {
            return ViewPager2.this.f3769t.mo4912b(i10) ? ViewPager2.this.f3769t.mo4922l(i10) : super.mo4358m1(c0777x, c0752c0, i10, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0770q
        /* JADX INFO: renamed from: x1 */
        public boolean mo4380x1(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$i */
    public static abstract class AbstractC0823i {
        /* JADX INFO: renamed from: a */
        public void mo4909a(int i10) {
        }

        /* JADX INFO: renamed from: b */
        public void mo4931b(int i10, float f10, int i11) {
        }

        /* JADX INFO: renamed from: c */
        public void mo4910c(int i10) {
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$j */
    public class C0824j extends AbstractC0819e {

        /* JADX INFO: renamed from: b */
        public final InterfaceC13041s f3777b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC13041s f3778c;

        /* JADX INFO: renamed from: d */
        public RecyclerView.AbstractC0763j f3779d;

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$j$a */
        public class a implements InterfaceC13041s {
            public a() {
            }

            @Override // p580y2.InterfaceC13041s
            /* JADX INFO: renamed from: a */
            public boolean mo4937a(@NonNull View view, InterfaceC13041s.a aVar) {
                C0824j.this.m4935x(((ViewPager2) view).getCurrentItem() + 1);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$j$b */
        public class b implements InterfaceC13041s {
            public b() {
            }

            @Override // p580y2.InterfaceC13041s
            /* JADX INFO: renamed from: a */
            public boolean mo4937a(@NonNull View view, InterfaceC13041s.a aVar) {
                C0824j.this.m4935x(((ViewPager2) view).getCurrentItem() - 1);
                return true;
            }
        }

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$j$c */
        public class c extends AbstractC0821g {
            public c() {
                super(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0821g, androidx.recyclerview.widget.RecyclerView.AbstractC0763j
            /* JADX INFO: renamed from: a */
            public void mo4246a() {
                C0824j.this.m4936y();
            }
        }

        public C0824j() {
            super(ViewPager2.this, null);
            this.f3777b = new a();
            this.f3778c = new b();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: a */
        public boolean mo4911a() {
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: c */
        public boolean mo4913c(int i10, Bundle bundle) {
            return i10 == 8192 || i10 == 4096;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: e */
        public void mo4915e(RecyclerView.AbstractC0761h<?> abstractC0761h) {
            m4936y();
            if (abstractC0761h != null) {
                abstractC0761h.m4237z(this.f3779d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: f */
        public void mo4916f(RecyclerView.AbstractC0761h<?> abstractC0761h) {
            if (abstractC0761h != null) {
                abstractC0761h.m4211B(this.f3779d);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: g */
        public String mo4917g() {
            if (mo4911a()) {
                return "androidx.viewpager.widget.ViewPager";
            }
            throw new IllegalStateException();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: h */
        public void mo4918h(@NonNull C0830a c0830a, @NonNull RecyclerView recyclerView) {
            C0400o0.m2303w0(recyclerView, 2);
            this.f3779d = new c();
            if (C0400o0.m2304x(ViewPager2.this) == 0) {
                C0400o0.m2303w0(ViewPager2.this, 1);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: i */
        public void mo4919i(AccessibilityNodeInfo accessibilityNodeInfo) {
            C13038p c13038pM49708O0 = C13038p.m49708O0(accessibilityNodeInfo);
            m4932u(c13038pM49708O0);
            m4934w(c13038pM49708O0);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: k */
        public void mo4921k(@NonNull View view, @NonNull C13038p c13038p) {
            m4933v(view, c13038p);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: m */
        public boolean mo4923m(int i10, Bundle bundle) {
            if (!mo4913c(i10, bundle)) {
                throw new IllegalStateException();
            }
            m4935x(i10 == 8192 ? ViewPager2.this.getCurrentItem() - 1 : ViewPager2.this.getCurrentItem() + 1);
            return true;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: n */
        public void mo4924n() {
            m4936y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: p */
        public void mo4926p(@NonNull AccessibilityEvent accessibilityEvent) {
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName(mo4917g());
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: q */
        public void mo4927q() {
            m4936y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: r */
        public void mo4928r() {
            m4936y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: s */
        public void mo4929s() {
            m4936y();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC0819e
        /* JADX INFO: renamed from: t */
        public void mo4930t() {
            m4936y();
        }

        /* JADX INFO: renamed from: u */
        public final void m4932u(C13038p c13038p) {
            int iMo4216e;
            int iMo4216e2;
            if (ViewPager2.this.getAdapter() != null) {
                iMo4216e2 = 1;
                if (ViewPager2.this.getOrientation() == 1) {
                    iMo4216e2 = ViewPager2.this.getAdapter().mo4216e();
                    iMo4216e = 1;
                } else {
                    iMo4216e = ViewPager2.this.getAdapter().mo4216e();
                }
            } else {
                iMo4216e = 0;
                iMo4216e2 = 0;
            }
            c13038p.m49778n0(C13038p.f.m49819b(iMo4216e2, iMo4216e, false, 0));
        }

        /* JADX INFO: renamed from: v */
        public final void m4933v(View view, C13038p c13038p) {
            c13038p.m49780o0(C13038p.g.m49821b(ViewPager2.this.getOrientation() == 1 ? ViewPager2.this.f3756g.m4356l0(view) : 0, 1, ViewPager2.this.getOrientation() == 0 ? ViewPager2.this.f3756g.m4356l0(view) : 0, 1, false, false));
        }

        /* JADX INFO: renamed from: w */
        public final void m4934w(C13038p c13038p) {
            int iMo4216e;
            RecyclerView.AbstractC0761h adapter = ViewPager2.this.getAdapter();
            if (adapter == null || (iMo4216e = adapter.mo4216e()) == 0 || !ViewPager2.this.m4898e()) {
                return;
            }
            if (ViewPager2.this.f3753d > 0) {
                c13038p.m49753a(8192);
            }
            if (ViewPager2.this.f3753d < iMo4216e - 1) {
                c13038p.m49753a(Barcode.FORMAT_AZTEC);
            }
            c13038p.m49728G0(true);
        }

        /* JADX INFO: renamed from: x */
        public void m4935x(int i10) {
            if (ViewPager2.this.m4898e()) {
                ViewPager2.this.m4904k(i10, true);
            }
        }

        /* JADX INFO: renamed from: y */
        public void m4936y() {
            int iMo4216e;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i10 = R.id.accessibilityActionPageLeft;
            C0400o0.m2271g0(viewPager2, R.id.accessibilityActionPageLeft);
            C0400o0.m2271g0(viewPager2, R.id.accessibilityActionPageRight);
            C0400o0.m2271g0(viewPager2, R.id.accessibilityActionPageUp);
            C0400o0.m2271g0(viewPager2, R.id.accessibilityActionPageDown);
            if (ViewPager2.this.getAdapter() == null || (iMo4216e = ViewPager2.this.getAdapter().mo4216e()) == 0 || !ViewPager2.this.m4898e()) {
                return;
            }
            if (ViewPager2.this.getOrientation() != 0) {
                if (ViewPager2.this.f3753d < iMo4216e - 1) {
                    C0400o0.m2275i0(viewPager2, new C13038p.a(R.id.accessibilityActionPageDown, null), null, this.f3777b);
                }
                if (ViewPager2.this.f3753d > 0) {
                    C0400o0.m2275i0(viewPager2, new C13038p.a(R.id.accessibilityActionPageUp, null), null, this.f3778c);
                    return;
                }
                return;
            }
            boolean zM4897d = ViewPager2.this.m4897d();
            int i11 = zM4897d ? 16908360 : 16908361;
            if (zM4897d) {
                i10 = 16908361;
            }
            if (ViewPager2.this.f3753d < iMo4216e - 1) {
                C0400o0.m2275i0(viewPager2, new C13038p.a(i11, null), null, this.f3777b);
            }
            if (ViewPager2.this.f3753d > 0) {
                C0400o0.m2275i0(viewPager2, new C13038p.a(i10, null), null, this.f3778c);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$k */
    public interface InterfaceC0825k {
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$l */
    public class C0826l extends C0800o {
        public C0826l() {
        }

        @Override // androidx.recyclerview.widget.C0800o, androidx.recyclerview.widget.AbstractC0804s
        /* JADX INFO: renamed from: f */
        public View mo4768f(RecyclerView.AbstractC0770q abstractC0770q) {
            if (ViewPager2.this.m4896c()) {
                return null;
            }
            return super.mo4768f(abstractC0770q);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$m */
    public class C0827m extends RecyclerView {
        public C0827m(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public CharSequence getAccessibilityClassName() {
            return ViewPager2.this.f3769t.mo4914d() ? ViewPager2.this.f3769t.mo4925o() : super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setFromIndex(ViewPager2.this.f3753d);
            accessibilityEvent.setToIndex(ViewPager2.this.f3753d);
            ViewPager2.this.f3769t.mo4926p(accessibilityEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m4898e() && super.onInterceptTouchEvent(motionEvent);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return ViewPager2.this.m4898e() && super.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$o */
    public static class RunnableC0829o implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f3789a;

        /* JADX INFO: renamed from: b */
        public final RecyclerView f3790b;

        public RunnableC0829o(int i10, RecyclerView recyclerView) {
            this.f3789a = i10;
            this.f3790b = recyclerView;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3790b.m3987C1(this.f3789a);
        }
    }

    public ViewPager2(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3750a = new Rect();
        this.f3751b = new Rect();
        this.f3752c = new C0830a(3);
        this.f3754e = false;
        this.f3755f = new C0815a();
        this.f3757h = -1;
        this.f3765p = null;
        this.f3766q = false;
        this.f3767r = true;
        this.f3768s = -1;
        m4895b(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    public final RecyclerView.InterfaceC0772s m4894a() {
        return new C0818d();
    }

    /* JADX INFO: renamed from: b */
    public final void m4895b(Context context, AttributeSet attributeSet) {
        this.f3769t = f3749u ? new C0824j() : new C0820f();
        C0827m c0827m = new C0827m(context);
        this.f3759j = c0827m;
        c0827m.setId(C0400o0.m2278k());
        this.f3759j.setDescendantFocusability(131072);
        C0822h c0822h = new C0822h(context);
        this.f3756g = c0822h;
        this.f3759j.setLayoutManager(c0822h);
        this.f3759j.setScrollingTouchSlop(1);
        m4905l(context, attributeSet);
        this.f3759j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f3759j.m4066l(m4894a());
        C0832c c0832c = new C0832c(this);
        this.f3761l = c0832c;
        this.f3763n = new C11987b(this, c0832c, this.f3759j);
        C0826l c0826l = new C0826l();
        this.f3760k = c0826l;
        c0826l.m4800b(this.f3759j);
        this.f3759j.m4072n(this.f3761l);
        C0830a c0830a = new C0830a(3);
        this.f3762m = c0830a;
        this.f3761l.m4959o(c0830a);
        C0816b c0816b = new C0816b();
        C0817c c0817c = new C0817c();
        this.f3762m.m4942d(c0816b);
        this.f3762m.m4942d(c0817c);
        this.f3769t.mo4918h(this.f3762m, this.f3759j);
        this.f3762m.m4942d(this.f3752c);
        C0831b c0831b = new C0831b(this.f3756g);
        this.f3764o = c0831b;
        this.f3762m.m4942d(c0831b);
        RecyclerView recyclerView = this.f3759j;
        attachViewToParent(recyclerView, 0, recyclerView.getLayoutParams());
    }

    /* JADX INFO: renamed from: c */
    public boolean m4896c() {
        return this.f3763n.m46515a();
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        return this.f3759j.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i10) {
        return this.f3759j.canScrollVertically(i10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m4897d() {
        return this.f3756g.m4337d0() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof C0828n) {
            int i10 = ((C0828n) parcelable).f3786a;
            sparseArray.put(this.f3759j.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m4902i();
    }

    /* JADX INFO: renamed from: e */
    public boolean m4898e() {
        return this.f3767r;
    }

    /* JADX INFO: renamed from: f */
    public final void m4899f(RecyclerView.AbstractC0761h<?> abstractC0761h) {
        if (abstractC0761h != null) {
            abstractC0761h.m4237z(this.f3755f);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m4900g(@NonNull AbstractC0823i abstractC0823i) {
        this.f3752c.m4942d(abstractC0823i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return this.f3769t.mo4911a() ? this.f3769t.mo4917g() : super.getAccessibilityClassName();
    }

    public RecyclerView.AbstractC0761h getAdapter() {
        return this.f3759j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f3753d;
    }

    public int getItemDecorationCount() {
        return this.f3759j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f3768s;
    }

    public int getOrientation() {
        return this.f3756g.m3937q2() == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        RecyclerView recyclerView = this.f3759j;
        if (getOrientation() == 0) {
            height = recyclerView.getWidth() - recyclerView.getPaddingLeft();
            paddingBottom = recyclerView.getPaddingRight();
        } else {
            height = recyclerView.getHeight() - recyclerView.getPaddingTop();
            paddingBottom = recyclerView.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f3761l.m4952h();
    }

    /* JADX INFO: renamed from: h */
    public void m4901h() {
        this.f3764o.m4945d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final void m4902i() {
        RecyclerView.AbstractC0761h adapter;
        if (this.f3757h == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f3758i;
        if (parcelable != null) {
            if (adapter instanceof InterfaceC11650a) {
                ((InterfaceC11650a) adapter).m45156b(parcelable);
            }
            this.f3758i = null;
        }
        int iMax = Math.max(0, Math.min(this.f3757h, adapter.mo4216e() - 1));
        this.f3753d = iMax;
        this.f3757h = -1;
        this.f3759j.m4089t1(iMax);
        this.f3769t.mo4924n();
    }

    /* JADX INFO: renamed from: j */
    public void m4903j(int i10, boolean z10) {
        if (m4896c()) {
            throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
        }
        m4904k(i10, z10);
    }

    /* JADX INFO: renamed from: k */
    public void m4904k(int i10, boolean z10) {
        RecyclerView.AbstractC0761h adapter = getAdapter();
        if (adapter == null) {
            if (this.f3757h != -1) {
                this.f3757h = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.mo4216e() <= 0) {
            return;
        }
        int iMin = Math.min(Math.max(i10, 0), adapter.mo4216e() - 1);
        if (iMin == this.f3753d && this.f3761l.m4954j()) {
            return;
        }
        int i11 = this.f3753d;
        if (iMin == i11 && z10) {
            return;
        }
        double dM4951g = i11;
        this.f3753d = iMin;
        this.f3769t.mo4928r();
        if (!this.f3761l.m4954j()) {
            dM4951g = this.f3761l.m4951g();
        }
        this.f3761l.m4957m(iMin, z10);
        if (!z10) {
            this.f3759j.m4089t1(iMin);
            return;
        }
        double d10 = iMin;
        if (Math.abs(d10 - dM4951g) <= 3.0d) {
            this.f3759j.m3987C1(iMin);
            return;
        }
        this.f3759j.m4089t1(d10 > dM4951g ? iMin - 3 : iMin + 3);
        RecyclerView recyclerView = this.f3759j;
        recyclerView.post(new RunnableC0829o(iMin, recyclerView));
    }

    /* JADX INFO: renamed from: l */
    public final void m4905l(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11181a.f41437a);
        C0400o0.m2279k0(this, context, C11181a.f41437a, attributeSet, typedArrayObtainStyledAttributes, 0, 0);
        try {
            setOrientation(typedArrayObtainStyledAttributes.getInt(C11181a.f41438b, 0));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4906m(RecyclerView.AbstractC0761h<?> abstractC0761h) {
        if (abstractC0761h != null) {
            abstractC0761h.m4211B(this.f3755f);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m4907n(@NonNull AbstractC0823i abstractC0823i) {
        this.f3752c.m4943e(abstractC0823i);
    }

    /* JADX INFO: renamed from: o */
    public void m4908o() {
        C0800o c0800o = this.f3760k;
        if (c0800o == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View viewMo4768f = c0800o.mo4768f(this.f3756g);
        if (viewMo4768f == null) {
            return;
        }
        int iM4356l0 = this.f3756g.m4356l0(viewMo4768f);
        if (iM4356l0 != this.f3753d && getScrollState() == 0) {
            this.f3762m.mo4910c(iM4356l0);
        }
        this.f3754e = false;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.f3769t.mo4919i(accessibilityNodeInfo);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f3759j.getMeasuredWidth();
        int measuredHeight = this.f3759j.getMeasuredHeight();
        this.f3750a.left = getPaddingLeft();
        this.f3750a.right = (i12 - i10) - getPaddingRight();
        this.f3750a.top = getPaddingTop();
        this.f3750a.bottom = (i13 - i11) - getPaddingBottom();
        Gravity.apply(8388659, measuredWidth, measuredHeight, this.f3750a, this.f3751b);
        RecyclerView recyclerView = this.f3759j;
        Rect rect = this.f3751b;
        recyclerView.layout(rect.left, rect.top, rect.right, rect.bottom);
        if (this.f3754e) {
            m4908o();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        measureChild(this.f3759j, i10, i11);
        int measuredWidth = this.f3759j.getMeasuredWidth();
        int measuredHeight = this.f3759j.getMeasuredHeight();
        int measuredState = this.f3759j.getMeasuredState();
        int paddingLeft = measuredWidth + getPaddingLeft() + getPaddingRight();
        int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0828n)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0828n c0828n = (C0828n) parcelable;
        super.onRestoreInstanceState(c0828n.getSuperState());
        this.f3757h = c0828n.f3787b;
        this.f3758i = c0828n.f3788c;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0828n c0828n = new C0828n(super.onSaveInstanceState());
        c0828n.f3786a = this.f3759j.getId();
        int i10 = this.f3757h;
        if (i10 == -1) {
            i10 = this.f3753d;
        }
        c0828n.f3787b = i10;
        Parcelable parcelable = this.f3758i;
        if (parcelable != null) {
            c0828n.f3788c = parcelable;
            return c0828n;
        }
        Object adapter = this.f3759j.getAdapter();
        if (adapter instanceof InterfaceC11650a) {
            c0828n.f3788c = ((InterfaceC11650a) adapter).m45155a();
        }
        return c0828n;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        throw new IllegalStateException(ViewPager2.class.getSimpleName() + " does not support direct child views");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i10, Bundle bundle) {
        return this.f3769t.mo4913c(i10, bundle) ? this.f3769t.mo4923m(i10, bundle) : super.performAccessibilityAction(i10, bundle);
    }

    public void setAdapter(RecyclerView.AbstractC0761h abstractC0761h) {
        RecyclerView.AbstractC0761h adapter = this.f3759j.getAdapter();
        this.f3769t.mo4916f(adapter);
        m4906m(adapter);
        this.f3759j.setAdapter(abstractC0761h);
        this.f3753d = 0;
        m4902i();
        this.f3769t.mo4915e(abstractC0761h);
        m4899f(abstractC0761h);
    }

    public void setCurrentItem(int i10) {
        m4903j(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.f3769t.mo4927q();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f3768s = i10;
        this.f3759j.requestLayout();
    }

    public void setOrientation(int i10) {
        this.f3756g.m3895E2(i10);
        this.f3769t.mo4929s();
    }

    public void setPageTransformer(InterfaceC0825k interfaceC0825k) {
        if (interfaceC0825k != null) {
            if (!this.f3766q) {
                this.f3765p = this.f3759j.getItemAnimator();
                this.f3766q = true;
            }
            this.f3759j.setItemAnimator(null);
        } else if (this.f3766q) {
            this.f3759j.setItemAnimator(this.f3765p);
            this.f3765p = null;
            this.f3766q = false;
        }
        this.f3764o.m4945d();
        if (interfaceC0825k == null) {
            return;
        }
        this.f3764o.m4946e(interfaceC0825k);
        m4901h();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f3767r = z10;
        this.f3769t.mo4930t();
    }

    /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$n */
    public static class C0828n extends View.BaseSavedState {
        public static final Parcelable.Creator<C0828n> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f3786a;

        /* JADX INFO: renamed from: b */
        public int f3787b;

        /* JADX INFO: renamed from: c */
        public Parcelable f3788c;

        /* JADX INFO: renamed from: androidx.viewpager2.widget.ViewPager2$n$a */
        public class a implements Parcelable.ClassLoaderCreator<C0828n> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0828n createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0828n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0828n(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C0828n[] newArray(int i10) {
                return new C0828n[i10];
            }
        }

        @SuppressLint({"ClassVerificationFailure"})
        public C0828n(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m4938a(parcel, classLoader);
        }

        /* JADX INFO: renamed from: a */
        public final void m4938a(Parcel parcel, ClassLoader classLoader) {
            this.f3786a = parcel.readInt();
            this.f3787b = parcel.readInt();
            this.f3788c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f3786a);
            parcel.writeInt(this.f3787b);
            parcel.writeParcelable(this.f3788c, i10);
        }

        public C0828n(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
