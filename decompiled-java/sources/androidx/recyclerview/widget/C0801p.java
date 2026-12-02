package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import java.util.Map;
import java.util.WeakHashMap;
import p580y2.C13038p;
import p580y2.C13039q;

/* JADX INFO: renamed from: androidx.recyclerview.widget.p */
/* JADX INFO: loaded from: classes.dex */
public class C0801p extends C0359a {

    /* JADX INFO: renamed from: d */
    public final RecyclerView f3666d;

    /* JADX INFO: renamed from: e */
    public final a f3667e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$a */
    public static class a extends C0359a {

        /* JADX INFO: renamed from: d */
        public final C0801p f3668d;

        /* JADX INFO: renamed from: e */
        public Map<View, C0359a> f3669e = new WeakHashMap();

        public a(@NonNull C0801p c0801p) {
            this.f3668d = c0801p;
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: a */
        public boolean mo2036a(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0359a c0359a = this.f3669e.get(view);
            return c0359a != null ? c0359a.mo2036a(view, accessibilityEvent) : super.mo2036a(view, accessibilityEvent);
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: b */
        public C13039q mo2037b(@NonNull View view) {
            C0359a c0359a = this.f3669e.get(view);
            return c0359a != null ? c0359a.mo2037b(view) : super.mo2037b(view);
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: f */
        public void mo2040f(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0359a c0359a = this.f3669e.get(view);
            if (c0359a != null) {
                c0359a.mo2040f(view, accessibilityEvent);
            } else {
                super.mo2040f(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, @NonNull @SuppressLint({"InvalidNullabilityOverride"}) C13038p c13038p) {
            if (this.f3668d.m4778o() || this.f3668d.f3666d.getLayoutManager() == null) {
                super.mo2041g(view, c13038p);
                return;
            }
            this.f3668d.f3666d.getLayoutManager().m4325T0(view, c13038p);
            C0359a c0359a = this.f3669e.get(view);
            if (c0359a != null) {
                c0359a.mo2041g(view, c13038p);
            } else {
                super.mo2041g(view, c13038p);
            }
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: h */
        public void mo2042h(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0359a c0359a = this.f3669e.get(view);
            if (c0359a != null) {
                c0359a.mo2042h(view, accessibilityEvent);
            } else {
                super.mo2042h(view, accessibilityEvent);
            }
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: i */
        public boolean mo2043i(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0359a c0359a = this.f3669e.get(viewGroup);
            return c0359a != null ? c0359a.mo2043i(viewGroup, view, accessibilityEvent) : super.mo2043i(viewGroup, view, accessibilityEvent);
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: j */
        public boolean mo2044j(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
            if (this.f3668d.m4778o() || this.f3668d.f3666d.getLayoutManager() == null) {
                return super.mo2044j(view, i10, bundle);
            }
            C0359a c0359a = this.f3669e.get(view);
            if (c0359a != null) {
                if (c0359a.mo2044j(view, i10, bundle)) {
                    return true;
                }
            } else if (super.mo2044j(view, i10, bundle)) {
                return true;
            }
            return this.f3668d.f3666d.getLayoutManager().m4361n1(view, i10, bundle);
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: l */
        public void mo2046l(@NonNull View view, int i10) {
            C0359a c0359a = this.f3669e.get(view);
            if (c0359a != null) {
                c0359a.mo2046l(view, i10);
            } else {
                super.mo2046l(view, i10);
            }
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: m */
        public void mo2047m(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            C0359a c0359a = this.f3669e.get(view);
            if (c0359a != null) {
                c0359a.mo2047m(view, accessibilityEvent);
            } else {
                super.mo2047m(view, accessibilityEvent);
            }
        }

        /* JADX INFO: renamed from: n */
        public C0359a m4779n(View view) {
            return this.f3669e.remove(view);
        }

        /* JADX INFO: renamed from: o */
        public void m4780o(View view) {
            C0359a c0359aM2280l = C0400o0.m2280l(view);
            if (c0359aM2280l == null || c0359aM2280l == this) {
                return;
            }
            this.f3669e.put(view, c0359aM2280l);
        }
    }

    public C0801p(@NonNull RecyclerView recyclerView) {
        this.f3666d = recyclerView;
        C0359a c0359aM4777n = m4777n();
        if (c0359aM4777n == null || !(c0359aM4777n instanceof a)) {
            this.f3667e = new a(this);
        } else {
            this.f3667e = (a) c0359aM4777n;
        }
    }

    @Override // androidx.core.view.C0359a
    /* JADX INFO: renamed from: f */
    public void mo2040f(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, @NonNull @SuppressLint({"InvalidNullabilityOverride"}) AccessibilityEvent accessibilityEvent) {
        super.mo2040f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || m4778o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo3909P0(accessibilityEvent);
        }
    }

    @Override // androidx.core.view.C0359a
    /* JADX INFO: renamed from: g */
    public void mo2041g(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, @NonNull @SuppressLint({"InvalidNullabilityOverride"}) C13038p c13038p) {
        super.mo2041g(view, c13038p);
        if (m4778o() || this.f3666d.getLayoutManager() == null) {
            return;
        }
        this.f3666d.getLayoutManager().m4323S0(c13038p);
    }

    @Override // androidx.core.view.C0359a
    /* JADX INFO: renamed from: j */
    public boolean mo2044j(@NonNull @SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.mo2044j(view, i10, bundle)) {
            return true;
        }
        if (m4778o() || this.f3666d.getLayoutManager() == null) {
            return false;
        }
        return this.f3666d.getLayoutManager().mo3858l1(i10, bundle);
    }

    @NonNull
    /* JADX INFO: renamed from: n */
    public C0359a m4777n() {
        return this.f3667e;
    }

    /* JADX INFO: renamed from: o */
    public boolean m4778o() {
        return this.f3666d.m4093v0();
    }
}
