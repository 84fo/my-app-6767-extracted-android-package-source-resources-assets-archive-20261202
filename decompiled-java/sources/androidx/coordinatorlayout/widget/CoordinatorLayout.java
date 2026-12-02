package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.core.view.C0389k;
import androidx.core.view.C0400o0;
import androidx.core.view.C0417x;
import androidx.core.view.InterfaceC0413v;
import androidx.core.view.InterfaceC0415w;
import androidx.core.view.InterfaceC0419y;
import androidx.core.view.WindowInsetsCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p161h2.C6083a;
import p161h2.C6084b;
import p161h2.C6085c;
import p186i2.C6409a;
import p186i2.C6410b;
import p261l2.C7418b;
import p374q2.C10220a;
import p407r3.AbstractC10584a;
import p549x2.C12773b;
import p549x2.C12777f;
import p549x2.InterfaceC12775d;

/* JADX INFO: loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC0413v, InterfaceC0415w {

    /* JADX INFO: renamed from: u */
    public static final String f1914u;

    /* JADX INFO: renamed from: v */
    public static final Class<?>[] f1915v;

    /* JADX INFO: renamed from: w */
    public static final ThreadLocal<Map<String, Constructor<AbstractC0325c>>> f1916w;

    /* JADX INFO: renamed from: x */
    public static final Comparator<View> f1917x;

    /* JADX INFO: renamed from: y */
    public static final InterfaceC12775d<Rect> f1918y;

    /* JADX INFO: renamed from: a */
    public final List<View> f1919a;

    /* JADX INFO: renamed from: b */
    public final C6409a<View> f1920b;

    /* JADX INFO: renamed from: c */
    public final List<View> f1921c;

    /* JADX INFO: renamed from: d */
    public final List<View> f1922d;

    /* JADX INFO: renamed from: e */
    public Paint f1923e;

    /* JADX INFO: renamed from: f */
    public final int[] f1924f;

    /* JADX INFO: renamed from: g */
    public final int[] f1925g;

    /* JADX INFO: renamed from: h */
    public boolean f1926h;

    /* JADX INFO: renamed from: i */
    public boolean f1927i;

    /* JADX INFO: renamed from: j */
    public int[] f1928j;

    /* JADX INFO: renamed from: k */
    public View f1929k;

    /* JADX INFO: renamed from: l */
    public View f1930l;

    /* JADX INFO: renamed from: m */
    public ViewTreeObserverOnPreDrawListenerC0329g f1931m;

    /* JADX INFO: renamed from: n */
    public boolean f1932n;

    /* JADX INFO: renamed from: o */
    public WindowInsetsCompat f1933o;

    /* JADX INFO: renamed from: p */
    public boolean f1934p;

    /* JADX INFO: renamed from: q */
    public Drawable f1935q;

    /* JADX INFO: renamed from: r */
    public ViewGroup.OnHierarchyChangeListener f1936r;

    /* JADX INFO: renamed from: s */
    public InterfaceC0419y f1937s;

    /* JADX INFO: renamed from: t */
    public final C0417x f1938t;

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$a */
    public class C0323a implements InterfaceC0419y {
        public C0323a() {
        }

        @Override // androidx.core.view.InterfaceC0419y
        /* JADX INFO: renamed from: J */
        public WindowInsetsCompat mo1838J(View view, WindowInsetsCompat windowInsetsCompat) {
            return CoordinatorLayout.this.m1818W(windowInsetsCompat);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$b */
    public interface InterfaceC0324b {
        @NonNull
        AbstractC0325c getBehavior();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$c */
    public static abstract class AbstractC0325c<V extends View> {
        public AbstractC0325c() {
        }

        /* JADX INFO: renamed from: A */
        public boolean mo1839A(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull Rect rect, boolean z10) {
            return false;
        }

        /* JADX INFO: renamed from: B */
        public void mo1840B(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: C */
        public Parcelable mo1841C(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        @Deprecated
        /* JADX INFO: renamed from: D */
        public boolean m1842D(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, @NonNull View view2, int i10) {
            return false;
        }

        /* JADX INFO: renamed from: E */
        public boolean mo1843E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, @NonNull View view2, int i10, int i11) {
            if (i11 == 0) {
                return m1842D(coordinatorLayout, v8, view, view2, i10);
            }
            return false;
        }

        @Deprecated
        /* JADX INFO: renamed from: F */
        public void m1844F(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view) {
        }

        /* JADX INFO: renamed from: G */
        public void mo1845G(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10) {
            if (i10 == 0) {
                m1844F(coordinatorLayout, v8, view);
            }
        }

        /* JADX INFO: renamed from: H */
        public boolean mo1846H(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: e */
        public boolean m1847e(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8) {
            return m1850h(coordinatorLayout, v8) > 0.0f;
        }

        /* JADX INFO: renamed from: f */
        public boolean mo1848f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull Rect rect) {
            return false;
        }

        /* JADX INFO: renamed from: g */
        public int m1849g(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8) {
            return -16777216;
        }

        /* JADX INFO: renamed from: h */
        public float m1850h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8) {
            return 0.0f;
        }

        /* JADX INFO: renamed from: i */
        public boolean mo1851i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view) {
            return false;
        }

        @NonNull
        /* JADX INFO: renamed from: j */
        public WindowInsetsCompat m1852j(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull WindowInsetsCompat windowInsetsCompat) {
            return windowInsetsCompat;
        }

        /* JADX INFO: renamed from: k */
        public void mo1853k(@NonNull C0328f c0328f) {
        }

        /* JADX INFO: renamed from: l */
        public boolean mo1854l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view) {
            return false;
        }

        /* JADX INFO: renamed from: m */
        public void mo1855m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view) {
        }

        /* JADX INFO: renamed from: n */
        public void mo1856n() {
        }

        /* JADX INFO: renamed from: o */
        public boolean mo1857o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull MotionEvent motionEvent) {
            return false;
        }

        /* JADX INFO: renamed from: p */
        public boolean mo1858p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10) {
            return false;
        }

        /* JADX INFO: renamed from: q */
        public boolean mo1859q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, int i10, int i11, int i12, int i13) {
            return false;
        }

        /* JADX INFO: renamed from: r */
        public boolean m1860r(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, float f10, float f11, boolean z10) {
            return false;
        }

        /* JADX INFO: renamed from: s */
        public boolean mo1861s(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, float f10, float f11) {
            return false;
        }

        @Deprecated
        /* JADX INFO: renamed from: t */
        public void m1862t(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        }

        /* JADX INFO: renamed from: u */
        public void mo1863u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
            if (i12 == 0) {
                m1862t(coordinatorLayout, v8, view, i10, i11, iArr);
            }
        }

        @Deprecated
        /* JADX INFO: renamed from: v */
        public void m1864v(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10, int i11, int i12, int i13) {
        }

        @Deprecated
        /* JADX INFO: renamed from: w */
        public void m1865w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10, int i11, int i12, int i13, int i14) {
            if (i14 == 0) {
                m1864v(coordinatorLayout, v8, view, i10, i11, i12, i13);
            }
        }

        /* JADX INFO: renamed from: x */
        public void mo1866x(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            m1865w(coordinatorLayout, v8, view, i10, i11, i12, i13, i14);
        }

        @Deprecated
        /* JADX INFO: renamed from: y */
        public void m1867y(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, @NonNull View view2, int i10) {
        }

        /* JADX INFO: renamed from: z */
        public void m1868z(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v8, @NonNull View view, @NonNull View view2, int i10, int i11) {
            if (i11 == 0) {
                m1867y(coordinatorLayout, v8, view, view2, i10);
            }
        }

        public AbstractC0325c(Context context, AttributeSet attributeSet) {
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$d */
    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    public @interface InterfaceC0326d {
        Class<? extends AbstractC0325c> value();
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$e */
    public class ViewGroupOnHierarchyChangeListenerC0327e implements ViewGroup.OnHierarchyChangeListener {
        public ViewGroupOnHierarchyChangeListenerC0327e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f1936r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout.this.m1808H(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f1936r;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$g */
    public class ViewTreeObserverOnPreDrawListenerC0329g implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC0329g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            CoordinatorLayout.this.m1808H(0);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$i */
    public static class C0331i implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            float fM2243L = C0400o0.m2243L(view);
            float fM2243L2 = C0400o0.m2243L(view2);
            if (fM2243L > fM2243L2) {
                return -1;
            }
            return fM2243L < fM2243L2 ? 1 : 0;
        }
    }

    static {
        Package r10 = CoordinatorLayout.class.getPackage();
        f1914u = r10 != null ? r10.getName() : null;
        f1917x = new C0331i();
        f1915v = new Class[]{Context.class, AttributeSet.class};
        f1916w = new ThreadLocal<>();
        f1918y = new C12777f(12);
    }

    public CoordinatorLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6083a.f23375a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public static AbstractC0325c m1794K(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = f1914u;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<AbstractC0325c>>> threadLocal = f1916w;
            Map<String, Constructor<AbstractC0325c>> map = threadLocal.get();
            if (map == null) {
                map = new HashMap<>();
                threadLocal.set(map);
            }
            Constructor<AbstractC0325c> constructor = map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(f1915v);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return constructor.newInstance(context, attributeSet);
        } catch (Exception e10) {
            throw new RuntimeException("Could not inflate Behavior subclass " + str, e10);
        }
    }

    /* JADX INFO: renamed from: O */
    public static void m1795O(@NonNull Rect rect) {
        rect.setEmpty();
        f1918y.mo48578a(rect);
    }

    /* JADX INFO: renamed from: R */
    public static int m1796R(int i10) {
        if (i10 == 0) {
            return 17;
        }
        return i10;
    }

    /* JADX INFO: renamed from: S */
    private static int m1797S(int i10) {
        if ((i10 & 7) == 0) {
            i10 |= 8388611;
        }
        return (i10 & 112) == 0 ? i10 | 48 : i10;
    }

    /* JADX INFO: renamed from: T */
    public static int m1798T(int i10) {
        if (i10 == 0) {
            return 8388661;
        }
        return i10;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static Rect m1799a() {
        Rect rectMo48579b = f1918y.mo48579b();
        return rectMo48579b == null ? new Rect() : rectMo48579b;
    }

    /* JADX INFO: renamed from: c */
    private static int m1800c(int i10, int i11, int i12) {
        if (i10 < i11) {
            return i11;
        }
        return i10 > i12 ? i12 : i10;
    }

    /* JADX INFO: renamed from: A */
    public final boolean m1801A(View view) {
        return this.f1920b.m27503j(view);
    }

    /* JADX INFO: renamed from: B */
    public boolean m1802B(@NonNull View view, int i10, int i11) {
        Rect rectM1799a = m1799a();
        m1831t(view, rectM1799a);
        try {
            return rectM1799a.contains(i10, i11);
        } finally {
            m1795O(rectM1799a);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m1803C(View view, int i10) {
        C0328f c0328f = (C0328f) view.getLayoutParams();
        Rect rectM1799a = m1799a();
        rectM1799a.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) c0328f).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin);
        if (this.f1933o != null && C0400o0.m2302w(this) && !C0400o0.m2302w(view)) {
            rectM1799a.left += this.f1933o.getSystemWindowInsetLeft();
            rectM1799a.top += this.f1933o.getSystemWindowInsetTop();
            rectM1799a.right -= this.f1933o.getSystemWindowInsetRight();
            rectM1799a.bottom -= this.f1933o.getSystemWindowInsetBottom();
        }
        Rect rectM1799a2 = m1799a();
        C0389k.m2172a(m1797S(c0328f.f1943c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectM1799a, rectM1799a2, i10);
        view.layout(rectM1799a2.left, rectM1799a2.top, rectM1799a2.right, rectM1799a2.bottom);
        m1795O(rectM1799a);
        m1795O(rectM1799a2);
    }

    /* JADX INFO: renamed from: D */
    public final void m1804D(View view, View view2, int i10) {
        Rect rectM1799a = m1799a();
        Rect rectM1799a2 = m1799a();
        try {
            m1831t(view2, rectM1799a);
            m1832u(view, i10, rectM1799a, rectM1799a2);
            view.layout(rectM1799a2.left, rectM1799a2.top, rectM1799a2.right, rectM1799a2.bottom);
        } finally {
            m1795O(rectM1799a);
            m1795O(rectM1799a2);
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m1805E(View view, int i10, int i11) {
        int i12;
        C0328f c0328f = (C0328f) view.getLayoutParams();
        int iM2173b = C0389k.m2173b(m1798T(c0328f.f1943c), i11);
        int i13 = iM2173b & 7;
        int i14 = iM2173b & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (i11 == 1) {
            i10 = width - i10;
        }
        int iM1834w = m1834w(i10) - measuredWidth;
        if (i13 == 1) {
            iM1834w += measuredWidth / 2;
        } else if (i13 == 5) {
            iM1834w += measuredWidth;
        }
        if (i14 != 16) {
            i12 = i14 != 80 ? 0 : measuredHeight;
        } else {
            i12 = measuredHeight / 2;
        }
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin, Math.min(iM1834w, ((width - getPaddingRight()) - measuredWidth) - ((ViewGroup.MarginLayoutParams) c0328f).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin, Math.min(i12, ((height - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin));
        view.layout(iMax, iMax2, measuredWidth + iMax, measuredHeight + iMax2);
    }

    /* JADX INFO: renamed from: F */
    public final void m1806F(View view, Rect rect, int i10) {
        boolean z10;
        boolean z11;
        int width;
        int i11;
        int i12;
        int i13;
        int height;
        int i14;
        int i15;
        int i16;
        if (C0400o0.m2249R(view) && view.getWidth() > 0 && view.getHeight() > 0) {
            C0328f c0328f = (C0328f) view.getLayoutParams();
            AbstractC0325c abstractC0325cM1874f = c0328f.m1874f();
            Rect rectM1799a = m1799a();
            Rect rectM1799a2 = m1799a();
            rectM1799a2.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            if (abstractC0325cM1874f == null || !abstractC0325cM1874f.mo1848f(this, view, rectM1799a)) {
                rectM1799a.set(rectM1799a2);
            } else if (!rectM1799a2.contains(rectM1799a)) {
                throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectM1799a.toShortString() + " | Bounds:" + rectM1799a2.toShortString());
            }
            m1795O(rectM1799a2);
            if (rectM1799a.isEmpty()) {
                m1795O(rectM1799a);
                return;
            }
            int iM2173b = C0389k.m2173b(c0328f.f1948h, i10);
            boolean z12 = true;
            if ((iM2173b & 48) != 48 || (i15 = (rectM1799a.top - ((ViewGroup.MarginLayoutParams) c0328f).topMargin) - c0328f.f1950j) >= (i16 = rect.top)) {
                z10 = false;
            } else {
                m1817V(view, i16 - i15);
                z10 = true;
            }
            if ((iM2173b & 80) == 80 && (height = ((getHeight() - rectM1799a.bottom) - ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin) + c0328f.f1950j) < (i14 = rect.bottom)) {
                m1817V(view, height - i14);
                z10 = true;
            }
            if (!z10) {
                m1817V(view, 0);
            }
            if ((iM2173b & 3) != 3 || (i12 = (rectM1799a.left - ((ViewGroup.MarginLayoutParams) c0328f).leftMargin) - c0328f.f1949i) >= (i13 = rect.left)) {
                z11 = false;
            } else {
                m1816U(view, i13 - i12);
                z11 = true;
            }
            if ((iM2173b & 5) != 5 || (width = ((getWidth() - rectM1799a.right) - ((ViewGroup.MarginLayoutParams) c0328f).rightMargin) + c0328f.f1949i) >= (i11 = rect.right)) {
                z12 = z11;
            } else {
                m1816U(view, width - i11);
            }
            if (!z12) {
                m1816U(view, 0);
            }
            m1795O(rectM1799a);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m1807G(View view, int i10) {
        AbstractC0325c abstractC0325cM1874f;
        C0328f c0328f = (C0328f) view.getLayoutParams();
        if (c0328f.f1951k != null) {
            Rect rectM1799a = m1799a();
            Rect rectM1799a2 = m1799a();
            Rect rectM1799a3 = m1799a();
            m1831t(c0328f.f1951k, rectM1799a);
            m1828q(view, false, rectM1799a2);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            m1833v(view, i10, rectM1799a, rectM1799a3, c0328f, measuredWidth, measuredHeight);
            boolean z10 = (rectM1799a3.left == rectM1799a2.left && rectM1799a3.top == rectM1799a2.top) ? false : true;
            m1821d(c0328f, rectM1799a3, measuredWidth, measuredHeight);
            int i11 = rectM1799a3.left - rectM1799a2.left;
            int i12 = rectM1799a3.top - rectM1799a2.top;
            if (i11 != 0) {
                C0400o0.m2254W(view, i11);
            }
            if (i12 != 0) {
                C0400o0.m2255X(view, i12);
            }
            if (z10 && (abstractC0325cM1874f = c0328f.m1874f()) != null) {
                abstractC0325cM1874f.mo1854l(this, view, c0328f.f1951k);
            }
            m1795O(rectM1799a);
            m1795O(rectM1799a2);
            m1795O(rectM1799a3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX INFO: renamed from: H */
    public final void m1808H(int i10) {
        int i11;
        AbstractC0325c abstractC0325cM1874f;
        boolean zMo1854l;
        int iM2308z = C0400o0.m2308z(this);
        int size = this.f1919a.size();
        Rect rectM1799a = m1799a();
        Rect rectM1799a2 = m1799a();
        Rect rectM1799a3 = m1799a();
        for (int i12 = 0; i12 < size; i12++) {
            View view = this.f1919a.get(i12);
            C0328f c0328f = (C0328f) view.getLayoutParams();
            if (i10 != 0 || view.getVisibility() != 8) {
                for (int i13 = 0; i13 < i12; i13++) {
                    if (c0328f.f1952l == this.f1919a.get(i13)) {
                        m1807G(view, iM2308z);
                    }
                }
                m1828q(view, true, rectM1799a2);
                if (c0328f.f1947g != 0 && !rectM1799a2.isEmpty()) {
                    int iM2173b = C0389k.m2173b(c0328f.f1947g, iM2308z);
                    int i14 = iM2173b & 112;
                    if (i14 == 48) {
                        rectM1799a.top = Math.max(rectM1799a.top, rectM1799a2.bottom);
                    } else if (i14 == 80) {
                        rectM1799a.bottom = Math.max(rectM1799a.bottom, getHeight() - rectM1799a2.top);
                    }
                    int i15 = iM2173b & 7;
                    if (i15 == 3) {
                        rectM1799a.left = Math.max(rectM1799a.left, rectM1799a2.right);
                    } else if (i15 == 5) {
                        rectM1799a.right = Math.max(rectM1799a.right, getWidth() - rectM1799a2.left);
                    }
                }
                if (c0328f.f1948h != 0 && view.getVisibility() == 0) {
                    m1806F(view, rectM1799a, iM2308z);
                }
                if (i10 != 2) {
                    m1835x(view, rectM1799a3);
                    if (!rectM1799a3.equals(rectM1799a2)) {
                        m1813N(view, rectM1799a2);
                        for (i11 = i12 + 1; i11 < size; i11++) {
                            View view2 = this.f1919a.get(i11);
                            C0328f c0328f2 = (C0328f) view2.getLayoutParams();
                            abstractC0325cM1874f = c0328f2.m1874f();
                            if (abstractC0325cM1874f == null && abstractC0325cM1874f.mo1851i(this, view2, view)) {
                                if (i10 == 0 && c0328f2.m1875g()) {
                                    c0328f2.m1879k();
                                } else {
                                    if (i10 != 2) {
                                        zMo1854l = abstractC0325cM1874f.mo1854l(this, view2, view);
                                    } else {
                                        abstractC0325cM1874f.mo1855m(this, view2, view);
                                        zMo1854l = true;
                                    }
                                    if (i10 == 1) {
                                        c0328f2.m1884p(zMo1854l);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    while (i11 < size) {
                        View view3 = this.f1919a.get(i11);
                        C0328f c0328f3 = (C0328f) view3.getLayoutParams();
                        abstractC0325cM1874f = c0328f3.m1874f();
                        if (abstractC0325cM1874f == null) {
                        }
                    }
                }
            }
        }
        m1795O(rectM1799a);
        m1795O(rectM1799a2);
        m1795O(rectM1799a3);
    }

    /* JADX INFO: renamed from: I */
    public void m1809I(@NonNull View view, int i10) {
        C0328f c0328f = (C0328f) view.getLayoutParams();
        if (c0328f.m1869a()) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        View view2 = c0328f.f1951k;
        if (view2 != null) {
            m1804D(view, view2, i10);
            return;
        }
        int i11 = c0328f.f1945e;
        if (i11 >= 0) {
            m1805E(view, i11, i10);
        } else {
            m1803C(view, i10);
        }
    }

    /* JADX INFO: renamed from: J */
    public void m1810J(View view, int i10, int i11, int i12, int i13) {
        measureChildWithMargins(view, i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: L */
    public final boolean m1811L(MotionEvent motionEvent, int i10) {
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.f1921c;
        m1837z(list);
        int size = list.size();
        MotionEvent motionEventObtain = null;
        boolean zMo1857o = false;
        boolean z10 = false;
        for (int i11 = 0; i11 < size; i11++) {
            View view = list.get(i11);
            C0328f c0328f = (C0328f) view.getLayoutParams();
            AbstractC0325c abstractC0325cM1874f = c0328f.m1874f();
            if (!(zMo1857o || z10) || actionMasked == 0) {
                if (!zMo1857o && abstractC0325cM1874f != null) {
                    if (i10 == 0) {
                        zMo1857o = abstractC0325cM1874f.mo1857o(this, view, motionEvent);
                    } else if (i10 == 1) {
                        zMo1857o = abstractC0325cM1874f.mo1846H(this, view, motionEvent);
                    }
                    if (zMo1857o) {
                        this.f1929k = view;
                    }
                }
                boolean zM1871c = c0328f.m1871c();
                boolean zM1877i = c0328f.m1877i(this, view);
                z10 = zM1877i && !zM1871c;
                if (zM1877i && !z10) {
                    break;
                }
            } else if (abstractC0325cM1874f != null) {
                if (motionEventObtain == null) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i10 == 0) {
                    abstractC0325cM1874f.mo1857o(this, view, motionEventObtain);
                } else if (i10 == 1) {
                    abstractC0325cM1874f.mo1846H(this, view, motionEventObtain);
                }
            }
        }
        list.clear();
        return zMo1857o;
    }

    /* JADX INFO: renamed from: M */
    public final void m1812M() {
        this.f1919a.clear();
        this.f1920b.m27496c();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            C0328f c0328fM1836y = m1836y(childAt);
            c0328fM1836y.m1872d(this, childAt);
            this.f1920b.m27495b(childAt);
            for (int i11 = 0; i11 < childCount; i11++) {
                if (i11 != i10) {
                    View childAt2 = getChildAt(i11);
                    if (c0328fM1836y.m1870b(this, childAt, childAt2)) {
                        if (!this.f1920b.m27497d(childAt2)) {
                            this.f1920b.m27495b(childAt2);
                        }
                        this.f1920b.m27494a(childAt2, childAt);
                    }
                }
            }
        }
        this.f1919a.addAll(this.f1920b.m27502i());
        Collections.reverse(this.f1919a);
    }

    /* JADX INFO: renamed from: N */
    public void m1813N(View view, Rect rect) {
        ((C0328f) view.getLayoutParams()).m1885q(rect);
    }

    /* JADX INFO: renamed from: P */
    public void m1814P() {
        if (this.f1927i && this.f1931m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1931m);
        }
        this.f1932n = false;
    }

    /* JADX INFO: renamed from: Q */
    public final void m1815Q(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            AbstractC0325c abstractC0325cM1874f = ((C0328f) childAt.getLayoutParams()).m1874f();
            if (abstractC0325cM1874f != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z10) {
                    abstractC0325cM1874f.mo1857o(this, childAt, motionEventObtain);
                } else {
                    abstractC0325cM1874f.mo1846H(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            ((C0328f) getChildAt(i11).getLayoutParams()).m1881m();
        }
        this.f1929k = null;
        this.f1926h = false;
    }

    /* JADX INFO: renamed from: U */
    public final void m1816U(View view, int i10) {
        C0328f c0328f = (C0328f) view.getLayoutParams();
        int i11 = c0328f.f1949i;
        if (i11 != i10) {
            C0400o0.m2254W(view, i10 - i11);
            c0328f.f1949i = i10;
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m1817V(View view, int i10) {
        C0328f c0328f = (C0328f) view.getLayoutParams();
        int i11 = c0328f.f1950j;
        if (i11 != i10) {
            C0400o0.m2255X(view, i10 - i11);
            c0328f.f1950j = i10;
        }
    }

    /* JADX INFO: renamed from: W */
    public final WindowInsetsCompat m1818W(WindowInsetsCompat windowInsetsCompat) {
        if (C12773b.m48572a(this.f1933o, windowInsetsCompat)) {
            return windowInsetsCompat;
        }
        this.f1933o = windowInsetsCompat;
        boolean z10 = false;
        boolean z11 = windowInsetsCompat != null && windowInsetsCompat.getSystemWindowInsetTop() > 0;
        this.f1934p = z11;
        if (!z11 && getBackground() == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        WindowInsetsCompat windowInsetsCompatM1822e = m1822e(windowInsetsCompat);
        requestLayout();
        return windowInsetsCompatM1822e;
    }

    /* JADX INFO: renamed from: X */
    public final void m1819X() {
        if (!C0400o0.m2302w(this)) {
            C0400o0.m2222A0(this, null);
            return;
        }
        if (this.f1937s == null) {
            this.f1937s = new C0323a();
        }
        C0400o0.m2222A0(this, this.f1937s);
        setSystemUiVisibility(1280);
    }

    /* JADX INFO: renamed from: b */
    public void m1820b() {
        if (this.f1927i) {
            if (this.f1931m == null) {
                this.f1931m = new ViewTreeObserverOnPreDrawListenerC0329g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1931m);
        }
        this.f1932n = true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0328f) && super.checkLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: d */
    public final void m1821d(C0328f c0328f, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) c0328f).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin));
        rect.set(iMax, iMax2, i10 + iMax, i11 + iMax2);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x008f  */
    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        C0328f c0328f = (C0328f) view.getLayoutParams();
        AbstractC0325c abstractC0325c = c0328f.f1941a;
        if (abstractC0325c != null) {
            float fM1850h = abstractC0325c.m1850h(this, view);
            if (fM1850h > 0.0f) {
                if (this.f1923e == null) {
                    this.f1923e = new Paint();
                }
                this.f1923e.setColor(c0328f.f1941a.m1849g(this, view));
                this.f1923e.setAlpha(m1800c(Math.round(fM1850h * 255.0f), 0, 255));
                int iSave = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom(), this.f1923e);
                canvas.restoreToCount(iSave);
            }
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1935q;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: e */
    public final WindowInsetsCompat m1822e(WindowInsetsCompat windowInsetsCompat) {
        AbstractC0325c abstractC0325cM1874f;
        if (windowInsetsCompat.isConsumed()) {
            return windowInsetsCompat;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (C0400o0.m2302w(childAt) && (abstractC0325cM1874f = ((C0328f) childAt.getLayoutParams()).m1874f()) != null) {
                windowInsetsCompat = abstractC0325cM1874f.m1852j(this, childAt, windowInsetsCompat);
                if (windowInsetsCompat.isConsumed()) {
                    return windowInsetsCompat;
                }
            }
        }
        return windowInsetsCompat;
    }

    /* JADX INFO: renamed from: f */
    public void m1823f(@NonNull View view) {
        List listM27500g = this.f1920b.m27500g(view);
        if (listM27500g == null || listM27500g.isEmpty()) {
            return;
        }
        for (int i10 = 0; i10 < listM27500g.size(); i10++) {
            View view2 = (View) listM27500g.get(i10);
            AbstractC0325c abstractC0325cM1874f = ((C0328f) view2.getLayoutParams()).m1874f();
            if (abstractC0325cM1874f != null) {
                abstractC0325cM1874f.mo1854l(this, view2, view);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m1824g() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (m1801A(getChildAt(i10))) {
                z10 = true;
                break;
            }
        }
        if (z10 != this.f1932n) {
            if (z10) {
                m1820b();
            } else {
                m1814P();
            }
        }
    }

    public final List<View> getDependencySortedChildren() {
        m1812M();
        return Collections.unmodifiableList(this.f1919a);
    }

    public final WindowInsetsCompat getLastWindowInsets() {
        return this.f1933o;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f1938t.m2462a();
    }

    public Drawable getStatusBarBackground() {
        return this.f1935q;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C0328f generateDefaultLayoutParams() {
        return new C0328f(-2, -2);
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: i */
    public void mo994i(View view, View view2, int i10, int i11) {
        AbstractC0325c abstractC0325cM1874f;
        View view3;
        View view4;
        int i12;
        int i13;
        this.f1938t.m2464c(view, view2, i10, i11);
        this.f1930l = view2;
        int childCount = getChildCount();
        int i14 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            C0328f c0328f = (C0328f) childAt.getLayoutParams();
            if (c0328f.m1878j(i11) && (abstractC0325cM1874f = c0328f.m1874f()) != null) {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
                abstractC0325cM1874f.m1868z(this, childAt, view3, view4, i12, i13);
            } else {
                view3 = view;
                view4 = view2;
                i12 = i10;
                i13 = i11;
            }
            i14++;
            view = view3;
            view2 = view4;
            i10 = i12;
            i11 = i13;
        }
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: j */
    public void mo995j(View view, int i10) {
        this.f1938t.m2466e(view, i10);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C0328f c0328f = (C0328f) childAt.getLayoutParams();
            if (c0328f.m1878j(i10)) {
                AbstractC0325c abstractC0325cM1874f = c0328f.m1874f();
                if (abstractC0325cM1874f != null) {
                    abstractC0325cM1874f.mo1845G(this, childAt, view, i10);
                }
                c0328f.m1880l(i10);
                c0328f.m1879k();
            }
        }
        this.f1930l = null;
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: k */
    public void mo996k(View view, int i10, int i11, int[] iArr, int i12) {
        AbstractC0325c abstractC0325cM1874f;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C0328f c0328f = (C0328f) childAt.getLayoutParams();
                if (c0328f.m1878j(i12) && (abstractC0325cM1874f = c0328f.m1874f()) != null) {
                    int[] iArr2 = this.f1924f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0325cM1874f.mo1863u(this, childAt, view, i10, i11, iArr2, i12);
                    int[] iArr3 = this.f1924f;
                    iMax = i10 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f1924f;
                    iMax2 = i11 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z10) {
            m1808H(1);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C0328f generateLayoutParams(AttributeSet attributeSet) {
        return new C0328f(getContext(), attributeSet);
    }

    @Override // androidx.core.view.InterfaceC0415w
    /* JADX INFO: renamed from: m */
    public void mo998m(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        AbstractC0325c abstractC0325cM1874f;
        int childCount = getChildCount();
        boolean z10 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                C0328f c0328f = (C0328f) childAt.getLayoutParams();
                if (c0328f.m1878j(i14) && (abstractC0325cM1874f = c0328f.m1874f()) != null) {
                    int[] iArr2 = this.f1924f;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0325cM1874f.mo1866x(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    int[] iArr3 = this.f1924f;
                    iMax = i12 > 0 ? Math.max(iMax, iArr3[0]) : Math.min(iMax, iArr3[0]);
                    int[] iArr4 = this.f1924f;
                    iMax2 = i13 > 0 ? Math.max(iMax2, iArr4[1]) : Math.min(iMax2, iArr4[1]);
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z10) {
            m1808H(1);
        }
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: n */
    public void mo999n(View view, int i10, int i11, int i12, int i13, int i14) {
        mo998m(view, i10, i11, i12, i13, 0, this.f1925g);
    }

    @Override // androidx.core.view.InterfaceC0413v
    /* JADX INFO: renamed from: o */
    public boolean mo1000o(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C0328f c0328f = (C0328f) childAt.getLayoutParams();
                AbstractC0325c abstractC0325cM1874f = c0328f.m1874f();
                if (abstractC0325cM1874f != null) {
                    boolean zMo1843E = abstractC0325cM1874f.mo1843E(this, childAt, view, view2, i10, i11);
                    z10 |= zMo1843E;
                    c0328f.m1886r(i11, zMo1843E);
                } else {
                    c0328f.m1886r(i11, false);
                }
            }
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m1815Q(false);
        if (this.f1932n) {
            if (this.f1931m == null) {
                this.f1931m = new ViewTreeObserverOnPreDrawListenerC0329g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1931m);
        }
        if (this.f1933o == null && C0400o0.m2302w(this)) {
            C0400o0.m2277j0(this);
        }
        this.f1927i = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1815Q(false);
        if (this.f1932n && this.f1931m != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1931m);
        }
        View view = this.f1930l;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f1927i = false;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1934p || this.f1935q == null) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.f1933o;
        int systemWindowInsetTop = windowInsetsCompat != null ? windowInsetsCompat.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f1935q.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f1935q.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m1815Q(true);
        }
        boolean zM1811L = m1811L(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM1811L;
        }
        m1815Q(true);
        return zM1811L;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AbstractC0325c abstractC0325cM1874f;
        int iM2308z = C0400o0.m2308z(this);
        int size = this.f1919a.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = this.f1919a.get(i14);
            if (view.getVisibility() != 8 && ((abstractC0325cM1874f = ((C0328f) view.getLayoutParams()).m1874f()) == null || !abstractC0325cM1874f.mo1858p(this, view, iM2308z))) {
                m1809I(view, iM2308z);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:47:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        AbstractC0325c abstractC0325cM1874f;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        View view;
        int i22;
        int i23;
        boolean zMo1859q;
        int iMax;
        CoordinatorLayout coordinatorLayout = this;
        coordinatorLayout.m1812M();
        coordinatorLayout.m1824g();
        int paddingLeft = coordinatorLayout.getPaddingLeft();
        int paddingTop = coordinatorLayout.getPaddingTop();
        int paddingRight = coordinatorLayout.getPaddingRight();
        int paddingBottom = coordinatorLayout.getPaddingBottom();
        int iM2308z = C0400o0.m2308z(coordinatorLayout);
        boolean z10 = iM2308z == 1;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i24 = paddingLeft + paddingRight;
        int i25 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = coordinatorLayout.getSuggestedMinimumWidth();
        int suggestedMinimumHeight = coordinatorLayout.getSuggestedMinimumHeight();
        boolean z11 = coordinatorLayout.f1933o != null && C0400o0.m2302w(coordinatorLayout);
        int size3 = coordinatorLayout.f1919a.size();
        int i26 = 0;
        int iCombineMeasuredStates = 0;
        while (i26 < size3) {
            View view2 = coordinatorLayout.f1919a.get(i26);
            int i27 = suggestedMinimumWidth;
            if (view2.getVisibility() == 8) {
                i17 = size3;
                i13 = i26;
                i18 = paddingLeft;
                i15 = iM2308z;
                suggestedMinimumWidth = i27;
                i22 = paddingRight;
            } else {
                C0328f c0328f = (C0328f) view2.getLayoutParams();
                int i28 = c0328f.f1945e;
                if (i28 < 0 || mode == 0) {
                    i12 = suggestedMinimumHeight;
                } else {
                    int iM1834w = coordinatorLayout.m1834w(i28);
                    int iM2173b = C0389k.m2173b(m1798T(c0328f.f1943c), iM2308z) & 7;
                    i12 = suggestedMinimumHeight;
                    if ((iM2173b != 3 || z10) && !(iM2173b == 5 && z10)) {
                        if ((iM2173b == 5 && !z10) || (iM2173b == 3 && z10)) {
                            iMax = Math.max(0, iM1834w - paddingLeft);
                        }
                        if (z11 || C0400o0.m2302w(view2)) {
                            iMakeMeasureSpec = i10;
                            iMakeMeasureSpec2 = i11;
                        } else {
                            int systemWindowInsetLeft = coordinatorLayout.f1933o.getSystemWindowInsetLeft() + coordinatorLayout.f1933o.getSystemWindowInsetRight();
                            int systemWindowInsetTop = coordinatorLayout.f1933o.getSystemWindowInsetTop() + coordinatorLayout.f1933o.getSystemWindowInsetBottom();
                            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - systemWindowInsetLeft, mode);
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - systemWindowInsetTop, mode2);
                        }
                        abstractC0325cM1874f = c0328f.m1874f();
                        if (abstractC0325cM1874f != null) {
                            i17 = size3;
                            int i29 = iMakeMeasureSpec;
                            view = view2;
                            int i30 = i12;
                            i15 = iM2308z;
                            i16 = i30;
                            i18 = paddingLeft;
                            i19 = i27;
                            i22 = paddingRight;
                            i23 = iCombineMeasuredStates;
                            int i31 = iMakeMeasureSpec2;
                            zMo1859q = abstractC0325cM1874f.mo1859q(this, view, i29, i14, i31, 0);
                            i21 = i29;
                            i20 = i31;
                            if (zMo1859q) {
                                coordinatorLayout = this;
                            }
                            suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin + ((ViewGroup.MarginLayoutParams) c0328f).rightMargin);
                            int iMax2 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin + ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        } else {
                            int i32 = i12;
                            i15 = iM2308z;
                            i16 = i32;
                            i17 = size3;
                            i18 = paddingLeft;
                            i19 = i27;
                            i20 = iMakeMeasureSpec2;
                            i21 = iMakeMeasureSpec;
                            view = view2;
                            i22 = paddingRight;
                            i23 = iCombineMeasuredStates;
                        }
                        View view3 = view;
                        coordinatorLayout = this;
                        coordinatorLayout.m1810J(view3, i21, i14, i20, 0);
                        view = view3;
                        suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin + ((ViewGroup.MarginLayoutParams) c0328f).rightMargin);
                        int iMax3 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin + ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                        suggestedMinimumHeight = iMax3;
                    } else {
                        iMax = Math.max(0, (size - paddingRight) - iM1834w);
                    }
                    int i33 = i26;
                    i14 = iMax;
                    i13 = i33;
                    if (z11) {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    } else {
                        iMakeMeasureSpec = i10;
                        iMakeMeasureSpec2 = i11;
                    }
                    abstractC0325cM1874f = c0328f.m1874f();
                    if (abstractC0325cM1874f != null) {
                        i17 = size3;
                        int i210 = iMakeMeasureSpec;
                        view = view2;
                        int i34 = i12;
                        i15 = iM2308z;
                        i16 = i34;
                        i18 = paddingLeft;
                        i19 = i27;
                        i22 = paddingRight;
                        i23 = iCombineMeasuredStates;
                        int i35 = iMakeMeasureSpec2;
                        zMo1859q = abstractC0325cM1874f.mo1859q(this, view, i210, i14, i35, 0);
                        i21 = i210;
                        i20 = i35;
                        if (zMo1859q) {
                            coordinatorLayout = this;
                        }
                        suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin + ((ViewGroup.MarginLayoutParams) c0328f).rightMargin);
                        int iMax4 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin + ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin);
                        iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                        suggestedMinimumHeight = iMax4;
                    } else {
                        int i36 = i12;
                        i15 = iM2308z;
                        i16 = i36;
                        i17 = size3;
                        i18 = paddingLeft;
                        i19 = i27;
                        i20 = iMakeMeasureSpec2;
                        i21 = iMakeMeasureSpec;
                        view = view2;
                        i22 = paddingRight;
                        i23 = iCombineMeasuredStates;
                    }
                    View view4 = view;
                    coordinatorLayout = this;
                    coordinatorLayout.m1810J(view4, i21, i14, i20, 0);
                    view = view4;
                    suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin + ((ViewGroup.MarginLayoutParams) c0328f).rightMargin);
                    int iMax5 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin + ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                    suggestedMinimumHeight = iMax5;
                }
                i13 = i26;
                i14 = 0;
                if (z11) {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                } else {
                    iMakeMeasureSpec = i10;
                    iMakeMeasureSpec2 = i11;
                }
                abstractC0325cM1874f = c0328f.m1874f();
                if (abstractC0325cM1874f != null) {
                    i17 = size3;
                    int i211 = iMakeMeasureSpec;
                    view = view2;
                    int i37 = i12;
                    i15 = iM2308z;
                    i16 = i37;
                    i18 = paddingLeft;
                    i19 = i27;
                    i22 = paddingRight;
                    i23 = iCombineMeasuredStates;
                    int i38 = iMakeMeasureSpec2;
                    zMo1859q = abstractC0325cM1874f.mo1859q(this, view, i211, i14, i38, 0);
                    i21 = i211;
                    i20 = i38;
                    if (zMo1859q) {
                        coordinatorLayout = this;
                    }
                    suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin + ((ViewGroup.MarginLayoutParams) c0328f).rightMargin);
                    int iMax6 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin + ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin);
                    iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                    suggestedMinimumHeight = iMax6;
                } else {
                    int i39 = i12;
                    i15 = iM2308z;
                    i16 = i39;
                    i17 = size3;
                    i18 = paddingLeft;
                    i19 = i27;
                    i20 = iMakeMeasureSpec2;
                    i21 = iMakeMeasureSpec;
                    view = view2;
                    i22 = paddingRight;
                    i23 = iCombineMeasuredStates;
                }
                View view5 = view;
                coordinatorLayout = this;
                coordinatorLayout.m1810J(view5, i21, i14, i20, 0);
                view = view5;
                suggestedMinimumWidth = Math.max(i19, i24 + view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) c0328f).leftMargin + ((ViewGroup.MarginLayoutParams) c0328f).rightMargin);
                int iMax7 = Math.max(i16, i25 + view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0328f).topMargin + ((ViewGroup.MarginLayoutParams) c0328f).bottomMargin);
                iCombineMeasuredStates = View.combineMeasuredStates(i23, view.getMeasuredState());
                suggestedMinimumHeight = iMax7;
            }
            i26 = i13 + 1;
            paddingLeft = i18;
            paddingRight = i22;
            iM2308z = i15;
            size3 = i17;
        }
        int i40 = iCombineMeasuredStates;
        coordinatorLayout.setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i10, (-16777216) & i40), View.resolveSizeAndState(suggestedMinimumHeight, i11, i40 << 16));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        AbstractC0325c abstractC0325cM1874f;
        View view2;
        float f12;
        float f13;
        boolean z11;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zM1860r = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
                z11 = z10;
            } else {
                C0328f c0328f = (C0328f) childAt.getLayoutParams();
                if (c0328f.m1878j(0) && (abstractC0325cM1874f = c0328f.m1874f()) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                    zM1860r |= abstractC0325cM1874f.m1860r(this, childAt, view2, f12, f13, z11);
                } else {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    z11 = z10;
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
            z10 = z11;
        }
        if (zM1860r) {
            m1808H(1);
        }
        return zM1860r;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0015  */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        AbstractC0325c abstractC0325cM1874f;
        View view2;
        float f12;
        float f13;
        int childCount = getChildCount();
        int i10 = 0;
        boolean zMo1861s = false;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8) {
                view2 = view;
                f12 = f10;
                f13 = f11;
            } else {
                C0328f c0328f = (C0328f) childAt.getLayoutParams();
                if (c0328f.m1878j(0) && (abstractC0325cM1874f = c0328f.m1874f()) != null) {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                    zMo1861s |= abstractC0325cM1874f.mo1861s(this, childAt, view2, f12, f13);
                } else {
                    view2 = view;
                    f12 = f10;
                    f13 = f11;
                }
            }
            i10++;
            view = view2;
            f10 = f12;
            f11 = f13;
        }
        return zMo1861s;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        mo996k(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        mo999n(view, i10, i11, i12, i13, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        mo994i(view, view2, i10, 0);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0330h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0330h c0330h = (C0330h) parcelable;
        super.onRestoreInstanceState(c0330h.m41866a());
        SparseArray<Parcelable> sparseArray = c0330h.f1960c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            AbstractC0325c abstractC0325cM1874f = m1836y(childAt).m1874f();
            if (id2 != -1 && abstractC0325cM1874f != null && (parcelable2 = sparseArray.get(id2)) != null) {
                abstractC0325cM1874f.mo1840B(this, childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableMo1841C;
        C0330h c0330h = new C0330h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            AbstractC0325c abstractC0325cM1874f = ((C0328f) childAt.getLayoutParams()).m1874f();
            if (id2 != -1 && abstractC0325cM1874f != null && (parcelableMo1841C = abstractC0325cM1874f.mo1841C(this, childAt)) != null) {
                sparseArray.append(id2, parcelableMo1841C);
            }
        }
        c0330h.f1960c = sparseArray;
        return c0330h;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return mo1000o(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        mo995j(view, 0);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015 A[PHI: r3
      0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0024, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zM1811L;
        boolean zMo1846H;
        MotionEvent motionEventObtain;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1929k == null) {
            zM1811L = m1811L(motionEvent, 1);
            if (!zM1811L) {
                zMo1846H = false;
            }
            motionEventObtain = null;
            if (this.f1929k == null) {
                zMo1846H |= super.onTouchEvent(motionEvent);
            } else if (zM1811L) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEventObtain);
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
            if (actionMasked == 1 && actionMasked != 3) {
                return zMo1846H;
            }
            m1815Q(false);
            return zMo1846H;
        }
        zM1811L = false;
        AbstractC0325c abstractC0325cM1874f = ((C0328f) this.f1929k.getLayoutParams()).m1874f();
        if (abstractC0325cM1874f != null) {
            zMo1846H = abstractC0325cM1874f.mo1846H(this, this.f1929k, motionEvent);
        } else {
            zMo1846H = false;
        }
        motionEventObtain = null;
        if (this.f1929k == null) {
            zMo1846H |= super.onTouchEvent(motionEvent);
        } else if (zM1811L) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            motionEventObtain = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
            super.onTouchEvent(motionEventObtain);
        }
        if (motionEventObtain != null) {
            motionEventObtain.recycle();
        }
        if (actionMasked == 1) {
        }
        m1815Q(false);
        return zMo1846H;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public C0328f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0328f) {
            return new C0328f((C0328f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0328f((ViewGroup.MarginLayoutParams) layoutParams) : new C0328f(layoutParams);
    }

    /* JADX INFO: renamed from: q */
    public void m1828q(View view, boolean z10, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z10) {
            m1831t(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public List<View> m1829r(@NonNull View view) {
        List<View> listM27501h = this.f1920b.m27501h(view);
        this.f1922d.clear();
        if (listM27501h != null) {
            this.f1922d.addAll(listM27501h);
        }
        return this.f1922d;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        AbstractC0325c abstractC0325cM1874f = ((C0328f) view.getLayoutParams()).m1874f();
        if (abstractC0325cM1874f == null || !abstractC0325cM1874f.mo1839A(this, view, rect, z10)) {
            return super.requestChildRectangleOnScreen(view, rect, z10);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (!z10 || this.f1926h) {
            return;
        }
        m1815Q(false);
        this.f1926h = true;
    }

    @NonNull
    /* JADX INFO: renamed from: s */
    public List<View> m1830s(@NonNull View view) {
        List listM27500g = this.f1920b.m27500g(view);
        this.f1922d.clear();
        if (listM27500g != null) {
            this.f1922d.addAll(listM27500g);
        }
        return this.f1922d;
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        m1819X();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1936r = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1935q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1935q = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1935q.setState(getDrawableState());
                }
                C10220a.m40950m(this.f1935q, C0400o0.m2308z(this));
                this.f1935q.setVisible(getVisibility() == 0, false);
                this.f1935q.setCallback(this);
            }
            C0400o0.m2265d0(this);
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        setStatusBarBackground(i10 != 0 ? C7418b.m30986f(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f1935q;
        if (drawable == null || drawable.isVisible() == z10) {
            return;
        }
        this.f1935q.setVisible(z10, false);
    }

    /* JADX INFO: renamed from: t */
    public void m1831t(View view, Rect rect) {
        C6410b.m27505a(this, view, rect);
    }

    /* JADX INFO: renamed from: u */
    public void m1832u(View view, int i10, Rect rect, Rect rect2) {
        C0328f c0328f = (C0328f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        m1833v(view, i10, rect, rect2, c0328f, measuredWidth, measuredHeight);
        m1821d(c0328f, rect2, measuredWidth, measuredHeight);
    }

    /* JADX INFO: renamed from: v */
    public final void m1833v(View view, int i10, Rect rect, Rect rect2, C0328f c0328f, int i11, int i12) {
        int iWidth;
        int iHeight;
        int iM2173b = C0389k.m2173b(m1796R(c0328f.f1943c), i10);
        int iM2173b2 = C0389k.m2173b(m1797S(c0328f.f1944d), i10);
        int i13 = iM2173b & 7;
        int i14 = iM2173b & 112;
        int i15 = iM2173b2 & 7;
        int i16 = iM2173b2 & 112;
        if (i15 != 1) {
            iWidth = i15 != 5 ? rect.left : rect.right;
        } else {
            iWidth = rect.left + (rect.width() / 2);
        }
        if (i16 != 16) {
            iHeight = i16 != 80 ? rect.top : rect.bottom;
        } else {
            iHeight = rect.top + (rect.height() / 2);
        }
        if (i13 == 1) {
            iWidth -= i11 / 2;
        } else if (i13 != 5) {
            iWidth -= i11;
        }
        if (i14 == 16) {
            iHeight -= i12 / 2;
        } else if (i14 != 80) {
            iHeight -= i12;
        }
        rect2.set(iWidth, iHeight, i11 + iWidth, i12 + iHeight);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1935q;
    }

    /* JADX INFO: renamed from: w */
    public final int m1834w(int i10) {
        int[] iArr = this.f1928j;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i10);
            return 0;
        }
        if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i10 + " out of range for " + this);
        return 0;
    }

    /* JADX INFO: renamed from: x */
    public void m1835x(View view, Rect rect) {
        rect.set(((C0328f) view.getLayoutParams()).m1876h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y */
    public C0328f m1836y(View view) {
        C0328f c0328f = (C0328f) view.getLayoutParams();
        if (!c0328f.f1942b) {
            if (view instanceof InterfaceC0324b) {
                AbstractC0325c behavior = ((InterfaceC0324b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                c0328f.m1883o(behavior);
                c0328f.f1942b = true;
                return c0328f;
            }
            InterfaceC0326d interfaceC0326d = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                interfaceC0326d = (InterfaceC0326d) superclass.getAnnotation(InterfaceC0326d.class);
                if (interfaceC0326d != null) {
                    break;
                }
            }
            if (interfaceC0326d != null) {
                try {
                    c0328f.m1883o(interfaceC0326d.value().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e10) {
                    Log.e("CoordinatorLayout", "Default behavior class " + interfaceC0326d.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                }
            }
            c0328f.f1942b = true;
        }
        return c0328f;
    }

    /* JADX INFO: renamed from: z */
    public final void m1837z(List<View> list) {
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i10) : i10));
        }
        Comparator<View> comparator = f1917x;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
    }

    public CoordinatorLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i10);
        this.f1919a = new ArrayList();
        this.f1920b = new C6409a<>();
        this.f1921c = new ArrayList();
        this.f1922d = new ArrayList();
        this.f1924f = new int[2];
        this.f1925g = new int[2];
        this.f1938t = new C0417x(this);
        TypedArray typedArrayObtainStyledAttributes = i10 == 0 ? context.obtainStyledAttributes(attributeSet, C6085c.f23378b, 0, C6084b.f23376a) : context.obtainStyledAttributes(attributeSet, C6085c.f23378b, i10, 0);
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i10 == 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, C6085c.f23378b, attributeSet, typedArrayObtainStyledAttributes, 0, C6084b.f23376a);
        } else {
            context2 = context;
            coordinatorLayout = this;
            coordinatorLayout.saveAttributeDataForStyleable(context2, C6085c.f23378b, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C6085c.f23379c, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.f1928j = resources.getIntArray(resourceId);
            float f10 = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.f1928j.length;
            for (int i11 = 0; i11 < length; i11++) {
                int[] iArr = coordinatorLayout.f1928j;
                iArr[i11] = (int) (iArr[i11] * f10);
            }
        }
        coordinatorLayout.f1935q = typedArrayObtainStyledAttributes.getDrawable(C6085c.f23380d);
        typedArrayObtainStyledAttributes.recycle();
        m1819X();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0327e());
        if (C0400o0.m2304x(this) == 0) {
            C0400o0.m2303w0(this, 1);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h */
    public static class C0330h extends AbstractC10584a {
        public static final Parcelable.Creator<C0330h> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public SparseArray<Parcelable> f1960c;

        /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$h$a */
        public static class a implements Parcelable.ClassLoaderCreator<C0330h> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0330h createFromParcel(Parcel parcel) {
                return new C0330h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0330h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0330h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C0330h[] newArray(int i10) {
                return new C0330h[i10];
            }
        }

        public C0330h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int i10 = parcel.readInt();
            int[] iArr = new int[i10];
            parcel.readIntArray(iArr);
            Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
            this.f1960c = new SparseArray<>(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f1960c.append(iArr[i11], parcelableArray[i11]);
            }
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            SparseArray<Parcelable> sparseArray = this.f1960c;
            int size = sparseArray != null ? sparseArray.size() : 0;
            parcel.writeInt(size);
            int[] iArr = new int[size];
            Parcelable[] parcelableArr = new Parcelable[size];
            for (int i11 = 0; i11 < size; i11++) {
                iArr[i11] = this.f1960c.keyAt(i11);
                parcelableArr[i11] = this.f1960c.valueAt(i11);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }

        public C0330h(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.coordinatorlayout.widget.CoordinatorLayout$f */
    public static class C0328f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public AbstractC0325c f1941a;

        /* JADX INFO: renamed from: b */
        public boolean f1942b;

        /* JADX INFO: renamed from: c */
        public int f1943c;

        /* JADX INFO: renamed from: d */
        public int f1944d;

        /* JADX INFO: renamed from: e */
        public int f1945e;

        /* JADX INFO: renamed from: f */
        public int f1946f;

        /* JADX INFO: renamed from: g */
        public int f1947g;

        /* JADX INFO: renamed from: h */
        public int f1948h;

        /* JADX INFO: renamed from: i */
        public int f1949i;

        /* JADX INFO: renamed from: j */
        public int f1950j;

        /* JADX INFO: renamed from: k */
        public View f1951k;

        /* JADX INFO: renamed from: l */
        public View f1952l;

        /* JADX INFO: renamed from: m */
        public boolean f1953m;

        /* JADX INFO: renamed from: n */
        public boolean f1954n;

        /* JADX INFO: renamed from: o */
        public boolean f1955o;

        /* JADX INFO: renamed from: p */
        public boolean f1956p;

        /* JADX INFO: renamed from: q */
        public final Rect f1957q;

        /* JADX INFO: renamed from: r */
        public Object f1958r;

        public C0328f(int i10, int i11) {
            super(i10, i11);
            this.f1942b = false;
            this.f1943c = 0;
            this.f1944d = 0;
            this.f1945e = -1;
            this.f1946f = -1;
            this.f1947g = 0;
            this.f1948h = 0;
            this.f1957q = new Rect();
        }

        /* JADX INFO: renamed from: a */
        public boolean m1869a() {
            return this.f1951k == null && this.f1946f != -1;
        }

        /* JADX INFO: renamed from: b */
        public boolean m1870b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 == this.f1952l || m1887s(view2, C0400o0.m2308z(coordinatorLayout))) {
                return true;
            }
            AbstractC0325c abstractC0325c = this.f1941a;
            return abstractC0325c != null && abstractC0325c.mo1851i(coordinatorLayout, view, view2);
        }

        /* JADX INFO: renamed from: c */
        public boolean m1871c() {
            if (this.f1941a == null) {
                this.f1953m = false;
            }
            return this.f1953m;
        }

        /* JADX INFO: renamed from: d */
        public View m1872d(CoordinatorLayout coordinatorLayout, View view) {
            if (this.f1946f == -1) {
                this.f1952l = null;
                this.f1951k = null;
                return null;
            }
            if (this.f1951k == null || !m1888t(view, coordinatorLayout)) {
                m1882n(view, coordinatorLayout);
            }
            return this.f1951k;
        }

        /* JADX INFO: renamed from: e */
        public int m1873e() {
            return this.f1946f;
        }

        /* JADX INFO: renamed from: f */
        public AbstractC0325c m1874f() {
            return this.f1941a;
        }

        /* JADX INFO: renamed from: g */
        public boolean m1875g() {
            return this.f1956p;
        }

        /* JADX INFO: renamed from: h */
        public Rect m1876h() {
            return this.f1957q;
        }

        /* JADX INFO: renamed from: i */
        public boolean m1877i(CoordinatorLayout coordinatorLayout, View view) {
            boolean z10 = this.f1953m;
            if (z10) {
                return true;
            }
            AbstractC0325c abstractC0325c = this.f1941a;
            boolean zM1847e = (abstractC0325c != null ? abstractC0325c.m1847e(coordinatorLayout, view) : false) | z10;
            this.f1953m = zM1847e;
            return zM1847e;
        }

        /* JADX INFO: renamed from: j */
        public boolean m1878j(int i10) {
            if (i10 == 0) {
                return this.f1954n;
            }
            if (i10 != 1) {
                return false;
            }
            return this.f1955o;
        }

        /* JADX INFO: renamed from: k */
        public void m1879k() {
            this.f1956p = false;
        }

        /* JADX INFO: renamed from: l */
        public void m1880l(int i10) {
            m1886r(i10, false);
        }

        /* JADX INFO: renamed from: m */
        public void m1881m() {
            this.f1953m = false;
        }

        /* JADX INFO: renamed from: n */
        public final void m1882n(View view, CoordinatorLayout coordinatorLayout) {
            View viewFindViewById = coordinatorLayout.findViewById(this.f1946f);
            this.f1951k = viewFindViewById;
            if (viewFindViewById == null) {
                if (coordinatorLayout.isInEditMode()) {
                    this.f1952l = null;
                    this.f1951k = null;
                    return;
                }
                throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + coordinatorLayout.getResources().getResourceName(this.f1946f) + " to anchor view " + view);
            }
            if (viewFindViewById == coordinatorLayout) {
                if (!coordinatorLayout.isInEditMode()) {
                    throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                }
                this.f1952l = null;
                this.f1951k = null;
                return;
            }
            for (ViewParent parent = viewFindViewById.getParent(); parent != coordinatorLayout && parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    if (!coordinatorLayout.isInEditMode()) {
                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                    }
                    this.f1952l = null;
                    this.f1951k = null;
                    return;
                }
                if (parent instanceof View) {
                    viewFindViewById = parent;
                }
            }
            this.f1952l = viewFindViewById;
        }

        /* JADX INFO: renamed from: o */
        public void m1883o(AbstractC0325c abstractC0325c) {
            AbstractC0325c abstractC0325c2 = this.f1941a;
            if (abstractC0325c2 != abstractC0325c) {
                if (abstractC0325c2 != null) {
                    abstractC0325c2.mo1856n();
                }
                this.f1941a = abstractC0325c;
                this.f1958r = null;
                this.f1942b = true;
                if (abstractC0325c != null) {
                    abstractC0325c.mo1853k(this);
                }
            }
        }

        /* JADX INFO: renamed from: p */
        public void m1884p(boolean z10) {
            this.f1956p = z10;
        }

        /* JADX INFO: renamed from: q */
        public void m1885q(Rect rect) {
            this.f1957q.set(rect);
        }

        /* JADX INFO: renamed from: r */
        public void m1886r(int i10, boolean z10) {
            if (i10 == 0) {
                this.f1954n = z10;
            } else {
                if (i10 != 1) {
                    return;
                }
                this.f1955o = z10;
            }
        }

        /* JADX INFO: renamed from: s */
        public final boolean m1887s(View view, int i10) {
            int iM2173b = C0389k.m2173b(((C0328f) view.getLayoutParams()).f1947g, i10);
            return iM2173b != 0 && (C0389k.m2173b(this.f1948h, i10) & iM2173b) == iM2173b;
        }

        /* JADX INFO: renamed from: t */
        public final boolean m1888t(View view, CoordinatorLayout coordinatorLayout) {
            if (this.f1951k.getId() != this.f1946f) {
                return false;
            }
            View view2 = this.f1951k;
            for (ViewParent parent = view2.getParent(); parent != coordinatorLayout; parent = parent.getParent()) {
                if (parent == null || parent == view) {
                    this.f1952l = null;
                    this.f1951k = null;
                    return false;
                }
                if (parent instanceof View) {
                    view2 = parent;
                }
            }
            this.f1952l = view2;
            return true;
        }

        public C0328f(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1942b = false;
            this.f1943c = 0;
            this.f1944d = 0;
            this.f1945e = -1;
            this.f1946f = -1;
            this.f1947g = 0;
            this.f1948h = 0;
            this.f1957q = new Rect();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6085c.f23381e);
            this.f1943c = typedArrayObtainStyledAttributes.getInteger(C6085c.f23382f, 0);
            this.f1946f = typedArrayObtainStyledAttributes.getResourceId(C6085c.f23383g, -1);
            this.f1944d = typedArrayObtainStyledAttributes.getInteger(C6085c.f23384h, 0);
            this.f1945e = typedArrayObtainStyledAttributes.getInteger(C6085c.f23388l, -1);
            this.f1947g = typedArrayObtainStyledAttributes.getInt(C6085c.f23387k, 0);
            this.f1948h = typedArrayObtainStyledAttributes.getInt(C6085c.f23386j, 0);
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C6085c.f23385i);
            this.f1942b = zHasValue;
            if (zHasValue) {
                this.f1941a = CoordinatorLayout.m1794K(context, attributeSet, typedArrayObtainStyledAttributes.getString(C6085c.f23385i));
            }
            typedArrayObtainStyledAttributes.recycle();
            AbstractC0325c abstractC0325c = this.f1941a;
            if (abstractC0325c != null) {
                abstractC0325c.mo1853k(this);
            }
        }

        public C0328f(C0328f c0328f) {
            super((ViewGroup.MarginLayoutParams) c0328f);
            this.f1942b = false;
            this.f1943c = 0;
            this.f1944d = 0;
            this.f1945e = -1;
            this.f1946f = -1;
            this.f1947g = 0;
            this.f1948h = 0;
            this.f1957q = new Rect();
        }

        public C0328f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1942b = false;
            this.f1943c = 0;
            this.f1944d = 0;
            this.f1945e = -1;
            this.f1946f = -1;
            this.f1947g = 0;
            this.f1948h = 0;
            this.f1957q = new Rect();
        }

        public C0328f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1942b = false;
            this.f1943c = 0;
            this.f1944d = 0;
            this.f1945e = -1;
            this.f1946f = -1;
            this.f1947g = 0;
            this.f1948h = 0;
            this.f1957q = new Rect();
        }
    }
}
