package p371q;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.core.view.C0420y0;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p065d3.C3550g;
import p183i.C6366a;
import p258l.C7396a;
import p374q2.C10220a;

/* JADX INFO: renamed from: q.m0 */
/* JADX INFO: loaded from: classes.dex */
public class C10183m0 extends ListView {

    /* JADX INFO: renamed from: a */
    public final Rect f38283a;

    /* JADX INFO: renamed from: b */
    public int f38284b;

    /* JADX INFO: renamed from: c */
    public int f38285c;

    /* JADX INFO: renamed from: d */
    public int f38286d;

    /* JADX INFO: renamed from: e */
    public int f38287e;

    /* JADX INFO: renamed from: f */
    public int f38288f;

    /* JADX INFO: renamed from: g */
    public d f38289g;

    /* JADX INFO: renamed from: h */
    public boolean f38290h;

    /* JADX INFO: renamed from: i */
    public boolean f38291i;

    /* JADX INFO: renamed from: j */
    public boolean f38292j;

    /* JADX INFO: renamed from: k */
    public C0420y0 f38293k;

    /* JADX INFO: renamed from: l */
    public C3550g f38294l;

    /* JADX INFO: renamed from: m */
    public f f38295m;

    /* JADX INFO: renamed from: q.m0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m40729a(View view, float f10, float f11) {
            view.drawableHotspotChanged(f10, f11);
        }
    }

    /* JADX INFO: renamed from: q.m0$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static Method f38296a;

        /* JADX INFO: renamed from: b */
        public static Method f38297b;

        /* JADX INFO: renamed from: c */
        public static Method f38298c;

        /* JADX INFO: renamed from: d */
        public static boolean f38299d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Boolean.TYPE;
                Class cls3 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
                f38296a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f38297b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f38298c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f38299d = true;
            } catch (NoSuchMethodException e10) {
                e10.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        public static boolean m40730a() {
            return f38299d;
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: b */
        public static void m40731b(C10183m0 c10183m0, int i10, View view) {
            try {
                f38296a.invoke(c10183m0, Integer.valueOf(i10), view, Boolean.FALSE, -1, -1);
                f38297b.invoke(c10183m0, Integer.valueOf(i10));
                f38298c.invoke(c10183m0, Integer.valueOf(i10));
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            } catch (InvocationTargetException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: q.m0$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static boolean m40732a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        /* JADX INFO: renamed from: b */
        public static void m40733b(AbsListView absListView, boolean z10) {
            absListView.setSelectedChildViewEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: q.m0$d */
    public static class d extends C7396a {

        /* JADX INFO: renamed from: b */
        public boolean f38300b;

        public d(Drawable drawable) {
            super(drawable);
            this.f38300b = true;
        }

        /* JADX INFO: renamed from: b */
        public void m40734b(boolean z10) {
            this.f38300b = z10;
        }

        @Override // p258l.C7396a, android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            if (this.f38300b) {
                super.draw(canvas);
            }
        }

        @Override // p258l.C7396a, android.graphics.drawable.Drawable
        public void setHotspot(float f10, float f11) {
            if (this.f38300b) {
                super.setHotspot(f10, f11);
            }
        }

        @Override // p258l.C7396a, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i10, int i11, int i12, int i13) {
            if (this.f38300b) {
                super.setHotspotBounds(i10, i11, i12, i13);
            }
        }

        @Override // p258l.C7396a, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f38300b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p258l.C7396a, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z10, boolean z11) {
            if (this.f38300b) {
                return super.setVisible(z10, z11);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: q.m0$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public static final Field f38301a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e10) {
                e10.printStackTrace();
            }
            f38301a = declaredField;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m40735a(AbsListView absListView) {
            Field field = f38301a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m40736b(AbsListView absListView, boolean z10) {
            Field field = f38301a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z10));
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: q.m0$f */
    public class f implements Runnable {
        public f() {
        }

        /* JADX INFO: renamed from: a */
        public void m40737a() {
            C10183m0 c10183m0 = C10183m0.this;
            c10183m0.f38295m = null;
            c10183m0.removeCallbacks(this);
        }

        /* JADX INFO: renamed from: b */
        public void m40738b() {
            C10183m0.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            C10183m0 c10183m0 = C10183m0.this;
            c10183m0.f38295m = null;
            c10183m0.drawableStateChanged();
        }
    }

    public C10183m0(@NonNull Context context, boolean z10) {
        super(context, null, C6366a.f24246C);
        this.f38283a = new Rect();
        this.f38284b = 0;
        this.f38285c = 0;
        this.f38286d = 0;
        this.f38287e = 0;
        this.f38291i = z10;
        setCacheColorHint(0);
    }

    private void setSelectorEnabled(boolean z10) {
        d dVar = this.f38289g;
        if (dVar != null) {
            dVar.m40734b(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m40716a() {
        this.f38292j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f38288f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C0420y0 c0420y0 = this.f38293k;
        if (c0420y0 != null) {
            c0420y0.m2469c();
            this.f38293k = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m40717b(View view, int i10) {
        performItemClick(view, i10, getItemIdAtPosition(i10));
    }

    /* JADX INFO: renamed from: c */
    public final void m40718c(Canvas canvas) {
        Drawable selector;
        if (this.f38283a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f38283a);
        selector.draw(canvas);
    }

    /* JADX INFO: renamed from: d */
    public int mo40719d(int i10, int i11, int i12, int i13, int i14) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        View view = null;
        while (i15 < count) {
            int itemViewType = adapter.getItemViewType(i15);
            if (itemViewType != i16) {
                view = null;
                i16 = itemViewType;
            }
            view = adapter.getView(i15, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i18 = layoutParams.height;
            view.measure(i10, i18 > 0 ? View.MeasureSpec.makeMeasureSpec(i18, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i15 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i13) {
                return (i14 < 0 || i15 <= i14 || i17 <= 0 || measuredHeight == i13) ? i13 : i17;
            }
            if (i14 >= 0 && i15 >= i14) {
                i17 = measuredHeight;
            }
            i15++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        m40718c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f38295m != null) {
            return;
        }
        super.drawableStateChanged();
        setSelectorEnabled(true);
        m40728m();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    /* JADX INFO: renamed from: e */
    public boolean mo40720e(MotionEvent motionEvent, int i10) {
        boolean z10;
        boolean z11;
        C3550g c3550g;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z10 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z10 = true;
                    z11 = false;
                } else {
                    z11 = false;
                    z10 = false;
                }
                if (z10 || z11) {
                    m40716a();
                }
                if (z10) {
                    c3550g = this.f38294l;
                    if (c3550g != null) {
                        c3550g.m18772m(false);
                    }
                    return z10;
                }
                if (this.f38294l == null) {
                    this.f38294l = new C3550g(this);
                }
                this.f38294l.m18772m(true);
                this.f38294l.onTouch(this, motionEvent);
                return z10;
            }
            z10 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i10);
        if (iFindPointerIndex < 0) {
            z11 = false;
            z10 = false;
        } else {
            int x5 = (int) motionEvent.getX(iFindPointerIndex);
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x5, y10);
            if (iPointToPosition == -1) {
                z11 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                m40724i(childAt, iPointToPosition, x5, y10);
                if (actionMasked == 1) {
                    m40717b(childAt, iPointToPosition);
                }
                z10 = true;
                z11 = false;
            }
        }
        if (z10) {
            m40716a();
        } else {
            m40716a();
        }
        if (z10) {
            c3550g = this.f38294l;
            if (c3550g != null) {
                c3550g.m18772m(false);
            }
            return z10;
        }
        if (this.f38294l == null) {
            this.f38294l = new C3550g(this);
        }
        this.f38294l.m18772m(true);
        this.f38294l.onTouch(this, motionEvent);
        return z10;
    }

    /* JADX INFO: renamed from: f */
    public final void m40721f(int i10, View view) {
        Rect rect = this.f38283a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f38284b;
        rect.top -= this.f38285c;
        rect.right += this.f38286d;
        rect.bottom += this.f38287e;
        boolean zM40725j = m40725j();
        if (view.isEnabled() != zM40725j) {
            m40726k(!zM40725j);
            if (i10 != -1) {
                refreshDrawableState();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m40722g(int i10, View view) {
        Drawable selector = getSelector();
        boolean z10 = (selector == null || i10 == -1) ? false : true;
        if (z10) {
            selector.setVisible(false, false);
        }
        m40721f(i10, view);
        if (z10) {
            Rect rect = this.f38283a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            C10220a.m40948k(selector, fExactCenterX, fExactCenterY);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m40723h(int i10, View view, float f10, float f11) {
        m40722g(i10, view);
        Drawable selector = getSelector();
        if (selector == null || i10 == -1) {
            return;
        }
        C10220a.m40948k(selector, f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f38291i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f38291i || super.hasWindowFocus();
    }

    /* JADX INFO: renamed from: i */
    public final void m40724i(View view, int i10, float f10, float f11) {
        View childAt;
        this.f38292j = true;
        a.m40729a(this, f10, f11);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i11 = this.f38288f;
        if (i11 != -1 && (childAt = getChildAt(i11 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f38288f = i10;
        a.m40729a(view, f10 - view.getLeft(), f11 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m40723h(i10, view, f10, f11);
        setSelectorEnabled(false);
        refreshDrawableState();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f38291i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f38291i && this.f38290h) || super.isInTouchMode();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m40725j() {
        return Build.VERSION.SDK_INT >= 33 ? c.m40732a(this) : e.m40735a(this);
    }

    /* JADX INFO: renamed from: k */
    public final void m40726k(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            c.m40733b(this, z10);
        } else {
            e.m40736b(this, z10);
        }
    }

    /* JADX INFO: renamed from: l */
    public final boolean m40727l() {
        return this.f38292j;
    }

    /* JADX INFO: renamed from: m */
    public final void m40728m() {
        Drawable selector = getSelector();
        if (selector != null && m40727l() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f38295m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(@NonNull MotionEvent motionEvent) {
        int i10 = Build.VERSION.SDK_INT;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f38295m == null) {
            f fVar = new f();
            this.f38295m = fVar;
            fVar.m40738b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i10 < 30 || !b.m40730a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    b.m40731b(this, iPointToPosition, childAt);
                }
            }
            m40728m();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f38288f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f38295m;
        if (fVar != null) {
            fVar.m40737a();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z10) {
        this.f38290h = z10;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f38289g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f38284b = rect.left;
        this.f38285c = rect.top;
        this.f38286d = rect.right;
        this.f38287e = rect.bottom;
    }
}
