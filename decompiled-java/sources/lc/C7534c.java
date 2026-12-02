package lc;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: lc.c */
/* JADX INFO: loaded from: classes2.dex */
public class C7534c<V extends View> extends CoordinatorLayout.AbstractC0325c<V> {

    /* JADX INFO: renamed from: a */
    public C7535d f28769a;

    /* JADX INFO: renamed from: b */
    public int f28770b;

    /* JADX INFO: renamed from: c */
    public int f28771c;

    public C7534c() {
        this.f28770b = 0;
        this.f28771c = 0;
    }

    /* JADX INFO: renamed from: I */
    public int mo12338I() {
        C7535d c7535d = this.f28769a;
        if (c7535d != null) {
            return c7535d.m31263b();
        }
        return 0;
    }

    /* JADX INFO: renamed from: J */
    public void mo31257J(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10) {
        coordinatorLayout.m1809I(v8, i10);
    }

    /* JADX INFO: renamed from: K */
    public boolean mo12339K(int i10) {
        C7535d c7535d = this.f28769a;
        if (c7535d != null) {
            return c7535d.m31266e(i10);
        }
        this.f28770b = i10;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: p */
    public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10) {
        mo31257J(coordinatorLayout, v8, i10);
        if (this.f28769a == null) {
            this.f28769a = new C7535d(v8);
        }
        this.f28769a.m31264c();
        this.f28769a.m31262a();
        int i11 = this.f28770b;
        if (i11 != 0) {
            this.f28769a.m31266e(i11);
            this.f28770b = 0;
        }
        int i12 = this.f28771c;
        if (i12 == 0) {
            return true;
        }
        this.f28769a.m31265d(i12);
        this.f28771c = 0;
        return true;
    }

    public C7534c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28770b = 0;
        this.f28771c = 0;
    }
}
