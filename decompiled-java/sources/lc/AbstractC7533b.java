package lc;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0389k;
import androidx.core.view.C0400o0;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import p435s2.C10875a;

/* JADX INFO: renamed from: lc.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7533b extends C7534c<View> {

    /* JADX INFO: renamed from: d */
    public final Rect f28765d;

    /* JADX INFO: renamed from: e */
    public final Rect f28766e;

    /* JADX INFO: renamed from: f */
    public int f28767f;

    /* JADX INFO: renamed from: g */
    public int f28768g;

    public AbstractC7533b() {
        this.f28765d = new Rect();
        this.f28766e = new Rect();
        this.f28767f = 0;
    }

    /* JADX INFO: renamed from: R */
    public static int m31256R(int i10) {
        if (i10 == 0) {
            return 8388659;
        }
        return i10;
    }

    @Override // lc.C7534c
    /* JADX INFO: renamed from: J */
    public void mo31257J(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
        View viewMo12341L = mo12341L(coordinatorLayout.m1829r(view));
        if (viewMo12341L == null) {
            super.mo31257J(coordinatorLayout, view, i10);
            this.f28767f = 0;
            return;
        }
        CoordinatorLayout.C0328f c0328f = (CoordinatorLayout.C0328f) view.getLayoutParams();
        Rect rect = this.f28765d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin, viewMo12341L.getBottom() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0328f).rightMargin, ((coordinatorLayout.getHeight() + viewMo12341L.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin);
        WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && C0400o0.m2302w(coordinatorLayout) && !C0400o0.m2302w(view)) {
            rect.left += lastWindowInsets.getSystemWindowInsetLeft();
            rect.right -= lastWindowInsets.getSystemWindowInsetRight();
        }
        Rect rect2 = this.f28766e;
        C0389k.m2172a(m31256R(c0328f.f1943c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
        int iM31258M = m31258M(viewMo12341L);
        view.layout(rect2.left, rect2.top - iM31258M, rect2.right, rect2.bottom - iM31258M);
        this.f28767f = rect2.top - viewMo12341L.getBottom();
    }

    /* JADX INFO: renamed from: L */
    public abstract View mo12341L(List<View> list);

    /* JADX INFO: renamed from: M */
    public final int m31258M(View view) {
        if (this.f28768g == 0) {
            return 0;
        }
        float fMo12342N = mo12342N(view);
        int i10 = this.f28768g;
        return C10875a.m42897c((int) (fMo12342N * i10), 0, i10);
    }

    /* JADX INFO: renamed from: N */
    public float mo12342N(View view) {
        return 1.0f;
    }

    /* JADX INFO: renamed from: O */
    public final int m31259O() {
        return this.f28768g;
    }

    /* JADX INFO: renamed from: P */
    public int mo12343P(@NonNull View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: Q */
    public final int m31260Q() {
        return this.f28767f;
    }

    /* JADX INFO: renamed from: S */
    public final void m31261S(int i10) {
        this.f28768g = i10;
    }

    /* JADX INFO: renamed from: T */
    public boolean mo13251T() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC0325c
    /* JADX INFO: renamed from: q */
    public boolean mo1859q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12, int i13) {
        View viewMo12341L;
        WindowInsetsCompat lastWindowInsets;
        int i14 = view.getLayoutParams().height;
        if ((i14 != -1 && i14 != -2) || (viewMo12341L = mo12341L(coordinatorLayout.m1829r(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (C0400o0.m2302w(viewMo12341L) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.getSystemWindowInsetTop() + lastWindowInsets.getSystemWindowInsetBottom();
        }
        int iMo12343P = size + mo12343P(viewMo12341L);
        int measuredHeight = viewMo12341L.getMeasuredHeight();
        if (mo13251T()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iMo12343P -= measuredHeight;
        }
        coordinatorLayout.m1810J(view, i10, i11, View.MeasureSpec.makeMeasureSpec(iMo12343P, i14 == -1 ? 1073741824 : Integer.MIN_VALUE), i13);
        return true;
    }

    public AbstractC7533b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f28765d = new Rect();
        this.f28766e = new Rect();
        this.f28767f = 0;
    }
}
