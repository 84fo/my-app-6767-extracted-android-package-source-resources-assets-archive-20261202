package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0400o0;
import java.util.List;
import p618zc.InterfaceC13799a;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.AbstractC0325c<View> {

    /* JADX INFO: renamed from: a */
    public int f10809a;

    /* JADX INFO: renamed from: com.google.android.material.transformation.ExpandableBehavior$a */
    public class ViewTreeObserverOnPreDrawListenerC2748a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ View f10810a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f10811b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC13799a f10812c;

        public ViewTreeObserverOnPreDrawListenerC2748a(View view, int i10, InterfaceC13799a interfaceC13799a) {
            this.f10810a = view;
            this.f10811b = i10;
            this.f10812c = interfaceC13799a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f10810a.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.f10809a == this.f10811b) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                InterfaceC13799a interfaceC13799a = this.f10812c;
                expandableBehavior.mo13679L((View) interfaceC13799a, this.f10810a, interfaceC13799a.mo13119a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.f10809a = 0;
    }

    /* JADX INFO: renamed from: J */
    public final boolean m13677J(boolean z10) {
        if (!z10) {
            return this.f10809a == 1;
        }
        int i10 = this.f10809a;
        return i10 == 0 || i10 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public InterfaceC13799a m13678K(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view) {
        List<View> listM1829r = coordinatorLayout.m1829r(view);
        int size = listM1829r.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = listM1829r.get(i10);
            if (mo1851i(coordinatorLayout, view, view2)) {
                return (InterfaceC13799a) view2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L */
    public abstract boolean mo13679L(View view, View view2, boolean z10, boolean z11);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: i */
    public abstract boolean mo1851i(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: l */
    public boolean mo1854l(CoordinatorLayout coordinatorLayout, View view, View view2) {
        InterfaceC13799a interfaceC13799a = (InterfaceC13799a) view2;
        if (!m13677J(interfaceC13799a.mo13119a())) {
            return false;
        }
        this.f10809a = interfaceC13799a.mo13119a() ? 1 : 2;
        return mo13679L((View) interfaceC13799a, view, interfaceC13799a.mo13119a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: p */
    public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
        InterfaceC13799a interfaceC13799aM13678K;
        if (C0400o0.m2249R(view) || (interfaceC13799aM13678K = m13678K(coordinatorLayout, view)) == null || !m13677J(interfaceC13799aM13678K.mo13119a())) {
            return false;
        }
        int i11 = interfaceC13799aM13678K.mo13119a() ? 1 : 2;
        this.f10809a = i11;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC2748a(view, i11, interfaceC13799aM13678K));
        return false;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10809a = 0;
    }
}
