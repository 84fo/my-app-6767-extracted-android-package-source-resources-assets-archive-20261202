package p371q;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;
import p065d3.C3551h;
import p183i.C6366a;
import p183i.C6375j;
import p352p.InterfaceC9816f;

/* JADX INFO: renamed from: q.p0 */
/* JADX INFO: loaded from: classes.dex */
public class C10189p0 implements InterfaceC9816f {

    /* JADX INFO: renamed from: G */
    public static Method f38321G;

    /* JADX INFO: renamed from: H */
    public static Method f38322H;

    /* JADX INFO: renamed from: A */
    public Runnable f38323A;

    /* JADX INFO: renamed from: B */
    public final Handler f38324B;

    /* JADX INFO: renamed from: C */
    public final Rect f38325C;

    /* JADX INFO: renamed from: D */
    public Rect f38326D;

    /* JADX INFO: renamed from: E */
    public boolean f38327E;

    /* JADX INFO: renamed from: F */
    public PopupWindow f38328F;

    /* JADX INFO: renamed from: a */
    public Context f38329a;

    /* JADX INFO: renamed from: b */
    public ListAdapter f38330b;

    /* JADX INFO: renamed from: c */
    public C10183m0 f38331c;

    /* JADX INFO: renamed from: d */
    public int f38332d;

    /* JADX INFO: renamed from: e */
    public int f38333e;

    /* JADX INFO: renamed from: f */
    public int f38334f;

    /* JADX INFO: renamed from: g */
    public int f38335g;

    /* JADX INFO: renamed from: h */
    public int f38336h;

    /* JADX INFO: renamed from: i */
    public boolean f38337i;

    /* JADX INFO: renamed from: j */
    public boolean f38338j;

    /* JADX INFO: renamed from: k */
    public boolean f38339k;

    /* JADX INFO: renamed from: l */
    public int f38340l;

    /* JADX INFO: renamed from: m */
    public boolean f38341m;

    /* JADX INFO: renamed from: n */
    public boolean f38342n;

    /* JADX INFO: renamed from: o */
    public int f38343o;

    /* JADX INFO: renamed from: p */
    public View f38344p;

    /* JADX INFO: renamed from: q */
    public int f38345q;

    /* JADX INFO: renamed from: r */
    public DataSetObserver f38346r;

    /* JADX INFO: renamed from: s */
    public View f38347s;

    /* JADX INFO: renamed from: t */
    public Drawable f38348t;

    /* JADX INFO: renamed from: u */
    public AdapterView.OnItemClickListener f38349u;

    /* JADX INFO: renamed from: v */
    public AdapterView.OnItemSelectedListener f38350v;

    /* JADX INFO: renamed from: w */
    public final i f38351w;

    /* JADX INFO: renamed from: x */
    public final h f38352x;

    /* JADX INFO: renamed from: y */
    public final g f38353y;

    /* JADX INFO: renamed from: z */
    public final e f38354z;

    /* JADX INFO: renamed from: q.p0$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewM40793s = C10189p0.this.m40793s();
            if (viewM40793s == null || viewM40793s.getWindowToken() == null) {
                return;
            }
            C10189p0.this.show();
        }
    }

    /* JADX INFO: renamed from: q.p0$b */
    public class b implements AdapterView.OnItemSelectedListener {
        public b() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            C10183m0 c10183m0;
            if (i10 == -1 || (c10183m0 = C10189p0.this.f38331c) == null) {
                return;
            }
            c10183m0.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: q.p0$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static int m40801a(PopupWindow popupWindow, View view, int i10, boolean z10) {
            return popupWindow.getMaxAvailableHeight(view, i10, z10);
        }
    }

    /* JADX INFO: renamed from: q.p0$d */
    public static class d {
        /* JADX INFO: renamed from: a */
        public static void m40802a(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        /* JADX INFO: renamed from: b */
        public static void m40803b(PopupWindow popupWindow, boolean z10) {
            popupWindow.setIsClippedToScreen(z10);
        }
    }

    /* JADX INFO: renamed from: q.p0$e */
    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C10189p0.this.m40791q();
        }
    }

    /* JADX INFO: renamed from: q.p0$f */
    public class f extends DataSetObserver {
        public f() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (C10189p0.this.mo841a()) {
                C10189p0.this.show();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            C10189p0.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: q.p0$g */
    public class g implements AbsListView.OnScrollListener {
        public g() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i10) {
            if (i10 != 1 || C10189p0.this.m40800z() || C10189p0.this.f38328F.getContentView() == null) {
                return;
            }
            C10189p0 c10189p0 = C10189p0.this;
            c10189p0.f38324B.removeCallbacks(c10189p0.f38351w);
            C10189p0.this.f38351w.run();
        }
    }

    /* JADX INFO: renamed from: q.p0$h */
    public class h implements View.OnTouchListener {
        public h() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x5 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = C10189p0.this.f38328F) != null && popupWindow.isShowing() && x5 >= 0 && x5 < C10189p0.this.f38328F.getWidth() && y10 >= 0 && y10 < C10189p0.this.f38328F.getHeight()) {
                C10189p0 c10189p0 = C10189p0.this;
                c10189p0.f38324B.postDelayed(c10189p0.f38351w, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            C10189p0 c10189p1 = C10189p0.this;
            c10189p1.f38324B.removeCallbacks(c10189p1.f38351w);
            return false;
        }
    }

    /* JADX INFO: renamed from: q.p0$i */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C10183m0 c10183m0 = C10189p0.this.f38331c;
            if (c10183m0 == null || !c10183m0.isAttachedToWindow() || C10189p0.this.f38331c.getCount() <= C10189p0.this.f38331c.getChildCount()) {
                return;
            }
            int childCount = C10189p0.this.f38331c.getChildCount();
            C10189p0 c10189p0 = C10189p0.this;
            if (childCount <= c10189p0.f38343o) {
                c10189p0.f38328F.setInputMethodMode(2);
                C10189p0.this.show();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f38321G = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                f38322H = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public C10189p0(@NonNull Context context) {
        this(context, null, C6366a.f24250G);
    }

    /* JADX INFO: renamed from: A */
    public boolean m40766A() {
        return this.f38327E;
    }

    /* JADX INFO: renamed from: B */
    public final void m40767B() {
        View view = this.f38344p;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f38344p);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public void m40768C(View view) {
        this.f38347s = view;
    }

    /* JADX INFO: renamed from: D */
    public void m40769D(int i10) {
        this.f38328F.setAnimationStyle(i10);
    }

    /* JADX INFO: renamed from: E */
    public void m40770E(int i10) {
        Drawable background = this.f38328F.getBackground();
        if (background == null) {
            m40782Q(i10);
            return;
        }
        background.getPadding(this.f38325C);
        Rect rect = this.f38325C;
        this.f38333e = rect.left + rect.right + i10;
    }

    /* JADX INFO: renamed from: F */
    public void m40771F(int i10) {
        this.f38340l = i10;
    }

    /* JADX INFO: renamed from: G */
    public void m40772G(Rect rect) {
        this.f38326D = rect != null ? new Rect(rect) : null;
    }

    /* JADX INFO: renamed from: H */
    public void m40773H(int i10) {
        this.f38328F.setInputMethodMode(i10);
    }

    /* JADX INFO: renamed from: I */
    public void m40774I(boolean z10) {
        this.f38327E = z10;
        this.f38328F.setFocusable(z10);
    }

    /* JADX INFO: renamed from: J */
    public void m40775J(PopupWindow.OnDismissListener onDismissListener) {
        this.f38328F.setOnDismissListener(onDismissListener);
    }

    /* JADX INFO: renamed from: K */
    public void m40776K(AdapterView.OnItemClickListener onItemClickListener) {
        this.f38349u = onItemClickListener;
    }

    /* JADX INFO: renamed from: L */
    public void m40777L(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f38350v = onItemSelectedListener;
    }

    /* JADX INFO: renamed from: M */
    public void m40778M(boolean z10) {
        this.f38339k = true;
        this.f38338j = z10;
    }

    /* JADX INFO: renamed from: N */
    public final void m40779N(boolean z10) {
        if (Build.VERSION.SDK_INT > 28) {
            d.m40803b(this.f38328F, z10);
            return;
        }
        Method method = f38321G;
        if (method != null) {
            try {
                method.invoke(this.f38328F, Boolean.valueOf(z10));
            } catch (Exception unused) {
                Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public void m40780O(int i10) {
        this.f38345q = i10;
    }

    /* JADX INFO: renamed from: P */
    public void m40781P(int i10) {
        C10183m0 c10183m0 = this.f38331c;
        if (!mo841a() || c10183m0 == null) {
            return;
        }
        c10183m0.setListSelectionHidden(false);
        c10183m0.setSelection(i10);
        if (c10183m0.getChoiceMode() != 0) {
            c10183m0.setItemChecked(i10, true);
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m40782Q(int i10) {
        this.f38333e = i10;
    }

    @Override // p352p.InterfaceC9816f
    /* JADX INFO: renamed from: a */
    public boolean mo841a() {
        return this.f38328F.isShowing();
    }

    /* JADX INFO: renamed from: b */
    public void m40783b(Drawable drawable) {
        this.f38328F.setBackgroundDrawable(drawable);
    }

    /* JADX INFO: renamed from: c */
    public int m40784c() {
        return this.f38334f;
    }

    @Override // p352p.InterfaceC9816f
    public void dismiss() {
        this.f38328F.dismiss();
        m40767B();
        this.f38328F.setContentView(null);
        this.f38331c = null;
        this.f38324B.removeCallbacks(this.f38351w);
    }

    /* JADX INFO: renamed from: e */
    public void m40785e(int i10) {
        this.f38334f = i10;
    }

    /* JADX INFO: renamed from: g */
    public Drawable m40786g() {
        return this.f38328F.getBackground();
    }

    /* JADX INFO: renamed from: i */
    public void m40787i(int i10) {
        this.f38335g = i10;
        this.f38337i = true;
    }

    /* JADX INFO: renamed from: l */
    public int m40788l() {
        if (this.f38337i) {
            return this.f38335g;
        }
        return 0;
    }

    /* JADX INFO: renamed from: m */
    public void mo40789m(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.f38346r;
        if (dataSetObserver == null) {
            this.f38346r = new f();
        } else {
            ListAdapter listAdapter2 = this.f38330b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f38330b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f38346r);
        }
        C10183m0 c10183m0 = this.f38331c;
        if (c10183m0 != null) {
            c10183m0.setAdapter(this.f38330b);
        }
    }

    @Override // p352p.InterfaceC9816f
    /* JADX INFO: renamed from: o */
    public ListView mo846o() {
        return this.f38331c;
    }

    /* JADX INFO: renamed from: p */
    public final int m40790p() {
        int measuredHeight;
        int i10;
        int iMakeMeasureSpec;
        View view;
        int i11;
        if (this.f38331c == null) {
            Context context = this.f38329a;
            this.f38323A = new a();
            C10183m0 c10183m0Mo40792r = mo40792r(context, !this.f38327E);
            this.f38331c = c10183m0Mo40792r;
            Drawable drawable = this.f38348t;
            if (drawable != null) {
                c10183m0Mo40792r.setSelector(drawable);
            }
            this.f38331c.setAdapter(this.f38330b);
            this.f38331c.setOnItemClickListener(this.f38349u);
            this.f38331c.setFocusable(true);
            this.f38331c.setFocusableInTouchMode(true);
            this.f38331c.setOnItemSelectedListener(new b());
            this.f38331c.setOnScrollListener(this.f38353y);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f38350v;
            if (onItemSelectedListener != null) {
                this.f38331c.setOnItemSelectedListener(onItemSelectedListener);
            }
            C10183m0 c10183m0 = this.f38331c;
            View view2 = this.f38344p;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i12 = this.f38345q;
                if (i12 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(c10183m0, layoutParams);
                } else if (i12 != 1) {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.f38345q);
                } else {
                    linearLayout.addView(c10183m0, layoutParams);
                    linearLayout.addView(view2);
                }
                int i13 = this.f38333e;
                if (i13 >= 0) {
                    i11 = Integer.MIN_VALUE;
                } else {
                    i13 = 0;
                    i11 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i13, i11), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = c10183m0;
            }
            this.f38328F.setContentView(view);
        } else {
            View view3 = this.f38344p;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.f38328F.getBackground();
        if (background != null) {
            background.getPadding(this.f38325C);
            Rect rect = this.f38325C;
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.f38337i) {
                this.f38335g = -i14;
            }
        } else {
            this.f38325C.setEmpty();
            i10 = 0;
        }
        int iM40794t = m40794t(m40793s(), this.f38335g, this.f38328F.getInputMethodMode() == 2);
        if (this.f38341m || this.f38332d == -1) {
            return iM40794t + i10;
        }
        int i15 = this.f38333e;
        if (i15 == -2) {
            int i16 = this.f38329a.getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.f38325C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - (rect2.left + rect2.right), Integer.MIN_VALUE);
        } else if (i15 != -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
        } else {
            int i17 = this.f38329a.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.f38325C;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - (rect3.left + rect3.right), 1073741824);
        }
        int iMo40719d = this.f38331c.mo40719d(iMakeMeasureSpec, 0, -1, iM40794t - measuredHeight, -1);
        if (iMo40719d > 0) {
            measuredHeight += i10 + this.f38331c.getPaddingTop() + this.f38331c.getPaddingBottom();
        }
        return iMo40719d + measuredHeight;
    }

    /* JADX INFO: renamed from: q */
    public void m40791q() {
        C10183m0 c10183m0 = this.f38331c;
        if (c10183m0 != null) {
            c10183m0.setListSelectionHidden(true);
            c10183m0.requestLayout();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: r */
    public C10183m0 mo40792r(Context context, boolean z10) {
        return new C10183m0(context, z10);
    }

    /* JADX INFO: renamed from: s */
    public View m40793s() {
        return this.f38347s;
    }

    @Override // p352p.InterfaceC9816f
    public void show() {
        int iM40790p = m40790p();
        boolean zM40800z = m40800z();
        C3551h.m18827b(this.f38328F, this.f38336h);
        if (this.f38328F.isShowing()) {
            if (m40793s().isAttachedToWindow()) {
                int width = this.f38333e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = m40793s().getWidth();
                }
                int i10 = this.f38332d;
                if (i10 == -1) {
                    if (!zM40800z) {
                        iM40790p = -1;
                    }
                    if (zM40800z) {
                        this.f38328F.setWidth(this.f38333e == -1 ? -1 : 0);
                        this.f38328F.setHeight(0);
                    } else {
                        this.f38328F.setWidth(this.f38333e == -1 ? -1 : 0);
                        this.f38328F.setHeight(-1);
                    }
                } else if (i10 != -2) {
                    iM40790p = i10;
                }
                this.f38328F.setOutsideTouchable((this.f38342n || this.f38341m) ? false : true);
                this.f38328F.update(m40793s(), this.f38334f, this.f38335g, width < 0 ? -1 : width, iM40790p < 0 ? -1 : iM40790p);
                return;
            }
            return;
        }
        int width2 = this.f38333e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = m40793s().getWidth();
        }
        int i11 = this.f38332d;
        if (i11 == -1) {
            iM40790p = -1;
        } else if (i11 != -2) {
            iM40790p = i11;
        }
        this.f38328F.setWidth(width2);
        this.f38328F.setHeight(iM40790p);
        m40779N(true);
        this.f38328F.setOutsideTouchable((this.f38342n || this.f38341m) ? false : true);
        this.f38328F.setTouchInterceptor(this.f38352x);
        if (this.f38339k) {
            C3551h.m18826a(this.f38328F, this.f38338j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f38322H;
            if (method != null) {
                try {
                    method.invoke(this.f38328F, this.f38326D);
                } catch (Exception e10) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e10);
                }
            }
        } else {
            d.m40802a(this.f38328F, this.f38326D);
        }
        C3551h.m18828c(this.f38328F, m40793s(), this.f38334f, this.f38335g, this.f38340l);
        this.f38331c.setSelection(-1);
        if (!this.f38327E || this.f38331c.isInTouchMode()) {
            m40791q();
        }
        if (this.f38327E) {
            return;
        }
        this.f38324B.post(this.f38354z);
    }

    /* JADX INFO: renamed from: t */
    public final int m40794t(View view, int i10, boolean z10) {
        return c.m40801a(this.f38328F, view, i10, z10);
    }

    /* JADX INFO: renamed from: u */
    public Object m40795u() {
        if (mo841a()) {
            return this.f38331c.getSelectedItem();
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public long m40796v() {
        if (mo841a()) {
            return this.f38331c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: w */
    public int m40797w() {
        if (mo841a()) {
            return this.f38331c.getSelectedItemPosition();
        }
        return -1;
    }

    /* JADX INFO: renamed from: x */
    public View m40798x() {
        if (mo841a()) {
            return this.f38331c.getSelectedView();
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public int m40799y() {
        return this.f38333e;
    }

    /* JADX INFO: renamed from: z */
    public boolean m40800z() {
        return this.f38328F.getInputMethodMode() == 2;
    }

    public C10189p0(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public C10189p0(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f38332d = -2;
        this.f38333e = -2;
        this.f38336h = 1002;
        this.f38340l = 0;
        this.f38341m = false;
        this.f38342n = false;
        this.f38343o = Integer.MAX_VALUE;
        this.f38345q = 0;
        this.f38351w = new i();
        this.f38352x = new h();
        this.f38353y = new g();
        this.f38354z = new e();
        this.f38325C = new Rect();
        this.f38329a = context;
        this.f38324B = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6375j.f24632n1, i10, i11);
        this.f38334f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C6375j.f24637o1, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C6375j.f24642p1, 0);
        this.f38335g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f38337i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C10194s c10194s = new C10194s(context, attributeSet, i10, i11);
        this.f38328F = c10194s;
        c10194s.setInputMethodMode(1);
    }
}
