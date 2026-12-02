package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.view.menu.C0229g;
import androidx.appcompat.view.menu.InterfaceC0231i;
import androidx.appcompat.view.menu.SubMenuC0234l;
import androidx.core.view.C0389k;
import androidx.core.view.C0400o0;
import androidx.core.view.C0401p;
import androidx.core.view.InterfaceC0399o;
import androidx.core.view.InterfaceC0405r;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p183i.C6366a;
import p183i.C6375j;
import p204j.AbstractC6689a;
import p232k.C6936a;
import p319o.C9068g;
import p319o.InterfaceC9064c;
import p371q.C10154b1;
import p371q.C10156c0;
import p371q.C10166f1;
import p371q.C10172h1;
import p371q.C10190q;
import p371q.C10199u0;
import p371q.InterfaceC10168g0;
import p407r3.AbstractC10584a;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC0399o {

    /* JADX INFO: renamed from: A */
    public ColorStateList f1277A;

    /* JADX INFO: renamed from: B */
    public boolean f1278B;

    /* JADX INFO: renamed from: C */
    public boolean f1279C;

    /* JADX INFO: renamed from: D */
    public final ArrayList<View> f1280D;

    /* JADX INFO: renamed from: E */
    public final ArrayList<View> f1281E;

    /* JADX INFO: renamed from: F */
    public final int[] f1282F;

    /* JADX INFO: renamed from: G */
    public final C0401p f1283G;

    /* JADX INFO: renamed from: H */
    public ArrayList<MenuItem> f1284H;

    /* JADX INFO: renamed from: I */
    public final ActionMenuView.InterfaceC0247e f1285I;

    /* JADX INFO: renamed from: J */
    public C0290d f1286J;

    /* JADX INFO: renamed from: K */
    public C0287a f1287K;

    /* JADX INFO: renamed from: L */
    public C0282f f1288L;

    /* JADX INFO: renamed from: M */
    public InterfaceC0231i.a f1289M;

    /* JADX INFO: renamed from: N */
    public C0227e.a f1290N;

    /* JADX INFO: renamed from: O */
    public boolean f1291O;

    /* JADX INFO: renamed from: P */
    public OnBackInvokedCallback f1292P;

    /* JADX INFO: renamed from: Q */
    public OnBackInvokedDispatcher f1293Q;

    /* JADX INFO: renamed from: R */
    public boolean f1294R;

    /* JADX INFO: renamed from: S */
    public final Runnable f1295S;

    /* JADX INFO: renamed from: a */
    public ActionMenuView f1296a;

    /* JADX INFO: renamed from: b */
    public TextView f1297b;

    /* JADX INFO: renamed from: c */
    public TextView f1298c;

    /* JADX INFO: renamed from: d */
    public ImageButton f1299d;

    /* JADX INFO: renamed from: e */
    public ImageView f1300e;

    /* JADX INFO: renamed from: f */
    public Drawable f1301f;

    /* JADX INFO: renamed from: g */
    public CharSequence f1302g;

    /* JADX INFO: renamed from: h */
    public ImageButton f1303h;

    /* JADX INFO: renamed from: i */
    public View f1304i;

    /* JADX INFO: renamed from: j */
    public Context f1305j;

    /* JADX INFO: renamed from: k */
    public int f1306k;

    /* JADX INFO: renamed from: l */
    public int f1307l;

    /* JADX INFO: renamed from: m */
    public int f1308m;

    /* JADX INFO: renamed from: n */
    public int f1309n;

    /* JADX INFO: renamed from: o */
    public int f1310o;

    /* JADX INFO: renamed from: p */
    public int f1311p;

    /* JADX INFO: renamed from: q */
    public int f1312q;

    /* JADX INFO: renamed from: r */
    public int f1313r;

    /* JADX INFO: renamed from: s */
    public int f1314s;

    /* JADX INFO: renamed from: t */
    public C10199u0 f1315t;

    /* JADX INFO: renamed from: u */
    public int f1316u;

    /* JADX INFO: renamed from: v */
    public int f1317v;

    /* JADX INFO: renamed from: w */
    public int f1318w;

    /* JADX INFO: renamed from: x */
    public CharSequence f1319x;

    /* JADX INFO: renamed from: y */
    public CharSequence f1320y;

    /* JADX INFO: renamed from: z */
    public ColorStateList f1321z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$a */
    public class C0277a implements ActionMenuView.InterfaceC0247e {
        public C0277a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0247e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.f1283G.m2382d(menuItem)) {
                return true;
            }
            Toolbar.this.getClass();
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$b */
    public class RunnableC0278b implements Runnable {
        public RunnableC0278b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.m1154R();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$c */
    public class C0279c implements C0227e.a {
        public C0279c() {
        }

        @Override // androidx.appcompat.view.menu.C0227e.a
        /* JADX INFO: renamed from: a */
        public boolean mo923a(@NonNull C0227e c0227e, @NonNull MenuItem menuItem) {
            C0227e.a aVar = Toolbar.this.f1290N;
            return aVar != null && aVar.mo923a(c0227e, menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0227e.a
        /* JADX INFO: renamed from: b */
        public void mo924b(@NonNull C0227e c0227e) {
            if (!Toolbar.this.f1296a.m1025H()) {
                Toolbar.this.f1283G.m2383e(c0227e);
            }
            C0227e.a aVar = Toolbar.this.f1290N;
            if (aVar != null) {
                aVar.mo924b(c0227e);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$d */
    public class ViewOnClickListenerC0280d implements View.OnClickListener {
        public ViewOnClickListenerC0280d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.m1160e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$e */
    public static class C0281e {
        /* JADX INFO: renamed from: a */
        public static OnBackInvokedDispatcher m1183a(@NonNull View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public static OnBackInvokedCallback m1184b(@NonNull final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: q.e1
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        /* JADX INFO: renamed from: c */
        public static void m1185c(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        /* JADX INFO: renamed from: d */
        public static void m1186d(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$f */
    public class C0282f implements InterfaceC0231i {

        /* JADX INFO: renamed from: a */
        public C0227e f1326a;

        /* JADX INFO: renamed from: b */
        public C0229g f1327b;

        public C0282f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i
        /* JADX INFO: renamed from: b */
        public void mo820b(C0227e c0227e, boolean z10) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i
        /* JADX INFO: renamed from: c */
        public boolean mo821c(C0227e c0227e, C0229g c0229g) {
            Toolbar.this.m1162g();
            ViewParent parent = Toolbar.this.f1303h.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.f1303h);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.f1303h);
            }
            Toolbar.this.f1304i = c0229g.getActionView();
            this.f1327b = c0229g;
            ViewParent parent2 = Toolbar.this.f1304i.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.f1304i);
                }
                C0283g c0283gGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                c0283gGenerateDefaultLayoutParams.f25686a = (toolbar4.f1309n & 112) | 8388611;
                c0283gGenerateDefaultLayoutParams.f1329b = 2;
                toolbar4.f1304i.setLayoutParams(c0283gGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.f1304i);
            }
            Toolbar.this.m1145I();
            Toolbar.this.requestLayout();
            c0229g.m948r(true);
            KeyEvent.Callback callback = Toolbar.this.f1304i;
            if (callback instanceof InterfaceC9064c) {
                ((InterfaceC9064c) callback).onActionViewExpanded();
            }
            Toolbar.this.m1155S();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i
        /* JADX INFO: renamed from: e */
        public boolean mo823e(SubMenuC0234l subMenuC0234l) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i
        /* JADX INFO: renamed from: f */
        public void mo824f(boolean z10) {
            if (this.f1327b != null) {
                C0227e c0227e = this.f1326a;
                if (c0227e != null) {
                    int size = c0227e.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (this.f1326a.getItem(i10) == this.f1327b) {
                            return;
                        }
                    }
                }
                mo825h(this.f1326a, this.f1327b);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i
        /* JADX INFO: renamed from: g */
        public boolean mo842g() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i
        /* JADX INFO: renamed from: h */
        public boolean mo825h(C0227e c0227e, C0229g c0229g) {
            KeyEvent.Callback callback = Toolbar.this.f1304i;
            if (callback instanceof InterfaceC9064c) {
                ((InterfaceC9064c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.f1304i);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.f1303h);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.f1304i = null;
            toolbar3.m1156a();
            this.f1327b = null;
            Toolbar.this.requestLayout();
            c0229g.m948r(false);
            Toolbar.this.m1155S();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i
        /* JADX INFO: renamed from: i */
        public void mo826i(Context context, C0227e c0227e) {
            C0229g c0229g;
            C0227e c0227e2 = this.f1326a;
            if (c0227e2 != null && (c0229g = this.f1327b) != null) {
                c0227e2.mo903f(c0229g);
            }
            this.f1326a = c0227e;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$h */
    public interface InterfaceC0284h {
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6366a.f24260Q);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i10 = 0; i10 < menu.size(); i10++) {
            arrayList.add(menu.getItem(i10));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C9068g(getContext());
    }

    /* JADX INFO: renamed from: A */
    public boolean m1137A() {
        ActionMenuView actionMenuView = this.f1296a;
        return actionMenuView != null && actionMenuView.m1024G();
    }

    /* JADX INFO: renamed from: B */
    public boolean m1138B() {
        ActionMenuView actionMenuView = this.f1296a;
        return actionMenuView != null && actionMenuView.m1025H();
    }

    /* JADX INFO: renamed from: C */
    public final int m1139C(View view, int i10, int[] iArr, int i11) {
        C0283g c0283g = (C0283g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c0283g).leftMargin - iArr[0];
        int iMax = i10 + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        int iM1173q = m1173q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iM1173q, iMax + measuredWidth, view.getMeasuredHeight() + iM1173q);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) c0283g).rightMargin;
    }

    /* JADX INFO: renamed from: D */
    public final int m1140D(View view, int i10, int[] iArr, int i11) {
        C0283g c0283g = (C0283g) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c0283g).rightMargin - iArr[1];
        int iMax = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int iM1173q = m1173q(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iM1173q, iMax, view.getMeasuredHeight() + iM1173q);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c0283g).leftMargin);
    }

    /* JADX INFO: renamed from: E */
    public final int m1141E(View view, int i10, int i11, int i12, int i13, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i14) + Math.max(0, i15);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + iMax + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    /* JADX INFO: renamed from: F */
    public final void m1142F(View view, int i10, int i11, int i12, int i13, int i14) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i14 >= 0) {
            if (mode != 0) {
                i14 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i14);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    /* JADX INFO: renamed from: G */
    public final void m1143G() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.f1283G.m2380b(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f1284H = currentMenuItems2;
    }

    /* JADX INFO: renamed from: H */
    public final void m1144H() {
        removeCallbacks(this.f1295S);
        post(this.f1295S);
    }

    /* JADX INFO: renamed from: I */
    public void m1145I() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((C0283g) childAt.getLayoutParams()).f1329b != 2 && childAt != this.f1296a) {
                removeViewAt(childCount);
                this.f1281E.add(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public void m1146J(int i10, int i11) {
        m1163h();
        this.f1315t.m40852e(i10, i11);
    }

    /* JADX INFO: renamed from: K */
    public void m1147K(int i10, int i11) {
        m1163h();
        this.f1315t.m40854g(i10, i11);
    }

    /* JADX INFO: renamed from: L */
    public void m1148L(C0227e c0227e, C0287a c0287a) {
        if (c0227e == null && this.f1296a == null) {
            return;
        }
        m1166k();
        C0227e c0227eM1028L = this.f1296a.m1028L();
        if (c0227eM1028L == c0227e) {
            return;
        }
        if (c0227eM1028L != null) {
            c0227eM1028L.m882P(this.f1287K);
            c0227eM1028L.m882P(this.f1288L);
        }
        if (this.f1288L == null) {
            this.f1288L = new C0282f();
        }
        c0287a.m1206H(true);
        if (c0227e != null) {
            c0227e.m897c(c0287a, this.f1305j);
            c0227e.m897c(this.f1288L, this.f1305j);
        } else {
            c0287a.mo826i(this.f1305j, null);
            this.f1288L.mo826i(this.f1305j, null);
            c0287a.mo824f(true);
            this.f1288L.mo824f(true);
        }
        this.f1296a.setPopupTheme(this.f1306k);
        this.f1296a.setPresenter(c0287a);
        this.f1287K = c0287a;
        m1155S();
    }

    /* JADX INFO: renamed from: M */
    public void m1149M(Context context, int i10) {
        this.f1308m = i10;
        TextView textView = this.f1298c;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m1150N(Context context, int i10) {
        this.f1307l = i10;
        TextView textView = this.f1297b;
        if (textView != null) {
            textView.setTextAppearance(context, i10);
        }
    }

    /* JADX INFO: renamed from: O */
    public final boolean m1151O() {
        if (!this.f1291O) {
            return false;
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (m1152P(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m1152P(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    @Override // androidx.core.view.InterfaceC0399o
    /* JADX INFO: renamed from: Q */
    public void mo1153Q(@NonNull InterfaceC0405r interfaceC0405r) {
        this.f1283G.m2384f(interfaceC0405r);
    }

    /* JADX INFO: renamed from: R */
    public boolean m1154R() {
        ActionMenuView actionMenuView = this.f1296a;
        return actionMenuView != null && actionMenuView.m1030N();
    }

    /* JADX INFO: renamed from: S */
    public void m1155S() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM1183a = C0281e.m1183a(this);
            boolean z10 = m1178v() && onBackInvokedDispatcherM1183a != null && isAttachedToWindow() && this.f1294R;
            if (z10 && this.f1293Q == null) {
                if (this.f1292P == null) {
                    this.f1292P = C0281e.m1184b(new Runnable() { // from class: q.c1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f38199a.m1160e();
                        }
                    });
                }
                C0281e.m1185c(onBackInvokedDispatcherM1183a, this.f1292P);
                this.f1293Q = onBackInvokedDispatcherM1183a;
                return;
            }
            if (z10 || (onBackInvokedDispatcher = this.f1293Q) == null) {
                return;
            }
            C0281e.m1186d(onBackInvokedDispatcher, this.f1292P);
            this.f1293Q = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1156a() {
        for (int size = this.f1281E.size() - 1; size >= 0; size--) {
            addView(this.f1281E.get(size));
        }
        this.f1281E.clear();
    }

    /* JADX INFO: renamed from: b */
    public final void m1157b(List<View> list, int i10) {
        boolean z10 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iM2173b = C0389k.m2173b(i10, getLayoutDirection());
        list.clear();
        if (!z10) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                C0283g c0283g = (C0283g) childAt.getLayoutParams();
                if (c0283g.f1329b == 0 && m1152P(childAt) && m1172p(c0283g.f25686a) == iM2173b) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            View childAt2 = getChildAt(i12);
            C0283g c0283g2 = (C0283g) childAt2.getLayoutParams();
            if (c0283g2.f1329b == 0 && m1152P(childAt2) && m1172p(c0283g2.f25686a) == iM2173b) {
                list.add(childAt2);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m1158c(View view, boolean z10) {
        C0283g c0283gGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            c0283gGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            c0283gGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (C0283g) layoutParams;
        }
        c0283gGenerateLayoutParams.f1329b = 1;
        if (!z10 || this.f1304i == null) {
            addView(view, c0283gGenerateLayoutParams);
        } else {
            view.setLayoutParams(c0283gGenerateLayoutParams);
            this.f1281E.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0283g);
    }

    /* JADX INFO: renamed from: d */
    public boolean m1159d() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.f1296a) != null && actionMenuView.m1026I();
    }

    /* JADX INFO: renamed from: e */
    public void m1160e() {
        C0282f c0282f = this.f1288L;
        C0229g c0229g = c0282f == null ? null : c0282f.f1327b;
        if (c0229g != null) {
            c0229g.collapseActionView();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m1161f() {
        ActionMenuView actionMenuView = this.f1296a;
        if (actionMenuView != null) {
            actionMenuView.m1034z();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m1162g() {
        if (this.f1303h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, C6366a.f24259P);
            this.f1303h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f1301f);
            this.f1303h.setContentDescription(this.f1302g);
            C0283g c0283gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0283gGenerateDefaultLayoutParams.f25686a = (this.f1309n & 112) | 8388611;
            c0283gGenerateDefaultLayoutParams.f1329b = 2;
            this.f1303h.setLayoutParams(c0283gGenerateDefaultLayoutParams);
            this.f1303h.setOnClickListener(new ViewOnClickListenerC0280d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.f1303h;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.f1303h;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C10199u0 c10199u0 = this.f1315t;
        if (c10199u0 != null) {
            return c10199u0.m40848a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f1317v;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C10199u0 c10199u0 = this.f1315t;
        if (c10199u0 != null) {
            return c10199u0.m40849b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C10199u0 c10199u0 = this.f1315t;
        if (c10199u0 != null) {
            return c10199u0.m40850c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C10199u0 c10199u0 = this.f1315t;
        if (c10199u0 != null) {
            return c10199u0.m40851d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f1316u;
        return i10 != Integer.MIN_VALUE ? i10 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C0227e c0227eM1028L;
        ActionMenuView actionMenuView = this.f1296a;
        return (actionMenuView == null || (c0227eM1028L = actionMenuView.m1028L()) == null || !c0227eM1028L.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f1317v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f1316u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.f1300e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.f1300e;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m1165j();
        return this.f1296a.getMenu();
    }

    public View getNavButtonView() {
        return this.f1299d;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.f1299d;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.f1299d;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public C0287a getOuterActionMenuPresenter() {
        return this.f1287K;
    }

    public Drawable getOverflowIcon() {
        m1165j();
        return this.f1296a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f1305j;
    }

    public int getPopupTheme() {
        return this.f1306k;
    }

    public CharSequence getSubtitle() {
        return this.f1320y;
    }

    public final TextView getSubtitleTextView() {
        return this.f1298c;
    }

    public CharSequence getTitle() {
        return this.f1319x;
    }

    public int getTitleMarginBottom() {
        return this.f1314s;
    }

    public int getTitleMarginEnd() {
        return this.f1312q;
    }

    public int getTitleMarginStart() {
        return this.f1311p;
    }

    public int getTitleMarginTop() {
        return this.f1313r;
    }

    public final TextView getTitleTextView() {
        return this.f1297b;
    }

    public InterfaceC10168g0 getWrapper() {
        if (this.f1286J == null) {
            this.f1286J = new C0290d(this, true);
        }
        return this.f1286J;
    }

    /* JADX INFO: renamed from: h */
    public final void m1163h() {
        if (this.f1315t == null) {
            this.f1315t = new C10199u0();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m1164i() {
        if (this.f1300e == null) {
            this.f1300e = new C10190q(getContext());
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m1165j() {
        m1166k();
        if (this.f1296a.m1028L() == null) {
            C0227e c0227e = (C0227e) this.f1296a.getMenu();
            if (this.f1288L == null) {
                this.f1288L = new C0282f();
            }
            this.f1296a.setExpandedActionViewsExclusive(true);
            c0227e.m897c(this.f1288L, this.f1305j);
            m1155S();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m1166k() {
        if (this.f1296a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f1296a = actionMenuView;
            actionMenuView.setPopupTheme(this.f1306k);
            this.f1296a.setOnMenuItemClickListener(this.f1285I);
            this.f1296a.m1029M(this.f1289M, new C0279c());
            C0283g c0283gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0283gGenerateDefaultLayoutParams.f25686a = (this.f1309n & 112) | 8388613;
            this.f1296a.setLayoutParams(c0283gGenerateDefaultLayoutParams);
            m1158c(this.f1296a, false);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1167l() {
        if (this.f1299d == null) {
            this.f1299d = new AppCompatImageButton(getContext(), null, C6366a.f24259P);
            C0283g c0283gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0283gGenerateDefaultLayoutParams.f25686a = (this.f1309n & 112) | 8388611;
            this.f1299d.setLayoutParams(c0283gGenerateDefaultLayoutParams);
        }
    }

    @Override // androidx.core.view.InterfaceC0399o
    /* JADX INFO: renamed from: l0 */
    public void mo1168l0(@NonNull InterfaceC0405r interfaceC0405r) {
        this.f1283G.m2379a(interfaceC0405r);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C0283g generateDefaultLayoutParams() {
        return new C0283g(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C0283g generateLayoutParams(AttributeSet attributeSet) {
        return new C0283g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C0283g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0283g) {
            return new C0283g((C0283g) layoutParams);
        }
        if (layoutParams instanceof AbstractC6689a.a) {
            return new C0283g((AbstractC6689a.a) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0283g((ViewGroup.MarginLayoutParams) layoutParams) : new C0283g(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m1155S();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f1295S);
        m1155S();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1279C = false;
        }
        if (!this.f1279C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1279C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1279C = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0280  */
    /* JADX WARN: Code duplicated, block: B:102:0x0283  */
    /* JADX WARN: Code duplicated, block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:112:0x02dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x02df  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02ec A[LOOP:2: B:116:0x02ea->B:117:0x02ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:26:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x011d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:53:0x0133  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0166  */
    /* JADX WARN: Code duplicated, block: B:67:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x017d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x0212  */
    /* JADX WARN: Code duplicated, block: B:88:0x0215  */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:93:0x0224  */
    /* JADX WARN: Code duplicated, block: B:96:0x0238  */
    /* JADX WARN: Code duplicated, block: B:97:0x025b  */
    /* JADX WARN: Code duplicated, block: B:99:0x025e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int iM1139C;
        int iM1140D;
        int iMax;
        int iMin;
        boolean zM1152P;
        boolean zM1152P2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        C0283g c0283g;
        C0283g c0283g2;
        int i14;
        boolean z11;
        int i15;
        int i16;
        int paddingTop;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int iMax2;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int size;
        int iM1139C2;
        int i29;
        int size2;
        int i30;
        int i31;
        int i32;
        int size3;
        boolean z12 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i33 = width - paddingRight;
        int[] iArr = this.f1282F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iM2221A = C0400o0.m2221A(this);
        int iMin2 = iM2221A >= 0 ? Math.min(iM2221A, i13 - i11) : 0;
        if (m1152P(this.f1299d)) {
            if (z12) {
                iM1140D = m1140D(this.f1299d, i33, iArr, iMin2);
                iM1139C = paddingLeft;
            } else {
                iM1139C = m1139C(this.f1299d, paddingLeft, iArr, iMin2);
            }
            if (m1152P(this.f1303h)) {
                if (z12) {
                    iM1140D = m1140D(this.f1303h, iM1140D, iArr, iMin2);
                } else {
                    iM1139C = m1139C(this.f1303h, iM1139C, iArr, iMin2);
                }
            }
            if (m1152P(this.f1296a)) {
                if (z12) {
                    iM1139C = m1139C(this.f1296a, iM1139C, iArr, iMin2);
                } else {
                    iM1140D = m1140D(this.f1296a, iM1140D, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iM1139C);
            iArr[1] = Math.max(0, currentContentInsetRight - (i33 - iM1140D));
            iMax = Math.max(iM1139C, currentContentInsetLeft);
            iMin = Math.min(iM1140D, i33 - currentContentInsetRight);
            if (m1152P(this.f1304i)) {
                if (z12) {
                    iMin = m1140D(this.f1304i, iMin, iArr, iMin2);
                } else {
                    iMax = m1139C(this.f1304i, iMax, iArr, iMin2);
                }
            }
            if (m1152P(this.f1300e)) {
                if (z12) {
                    iMin = m1140D(this.f1300e, iMin, iArr, iMin2);
                } else {
                    iMax = m1139C(this.f1300e, iMax, iArr, iMin2);
                }
            }
            zM1152P = m1152P(this.f1297b);
            zM1152P2 = m1152P(this.f1298c);
            if (zM1152P) {
                C0283g c0283g3 = (C0283g) this.f1297b.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) c0283g3).bottomMargin + ((ViewGroup.MarginLayoutParams) c0283g3).topMargin + this.f1297b.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            if (zM1152P2) {
                C0283g c0283g4 = (C0283g) this.f1298c.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) c0283g4).topMargin + this.f1298c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0283g4).bottomMargin;
            }
            if (!zM1152P || zM1152P2) {
                if (zM1152P) {
                    textView = this.f1297b;
                } else {
                    textView = this.f1298c;
                }
                if (zM1152P2) {
                    textView2 = this.f1298c;
                } else {
                    textView2 = this.f1297b;
                }
                c0283g = (C0283g) textView.getLayoutParams();
                c0283g2 = (C0283g) textView2.getLayoutParams();
                i14 = measuredHeight;
                z11 = (!zM1152P && this.f1297b.getMeasuredWidth() > 0) || (zM1152P2 && this.f1298c.getMeasuredWidth() > 0);
                i15 = this.f1318w & 112;
                i16 = iMax;
                if (i15 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0283g).topMargin + this.f1313r;
                } else if (i15 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                    i24 = ((ViewGroup.MarginLayoutParams) c0283g).topMargin;
                    i25 = this.f1313r;
                    if (iMax2 < i24 + i25) {
                        iMax2 = i24 + i25;
                    } else {
                        i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                        i27 = ((ViewGroup.MarginLayoutParams) c0283g).bottomMargin;
                        i28 = this.f1314s;
                        if (i26 < i27 + i28) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c0283g2).bottomMargin + i28) - i26));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0283g2).bottomMargin) - this.f1314s) - i14;
                }
                if (z12) {
                    if (z11) {
                        i21 = this.f1311p;
                    } else {
                        i21 = 0;
                    }
                    int i34 = i21 - iArr[1];
                    iMin -= Math.max(0, i34);
                    iArr[1] = Math.max(0, -i34);
                    if (zM1152P) {
                        C0283g c0283g5 = (C0283g) this.f1297b.getLayoutParams();
                        int measuredWidth = iMin - this.f1297b.getMeasuredWidth();
                        int measuredHeight2 = this.f1297b.getMeasuredHeight() + paddingTop;
                        this.f1297b.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i22 = measuredWidth - this.f1312q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c0283g5).bottomMargin;
                    } else {
                        i22 = iMin;
                    }
                    if (zM1152P2) {
                        int i35 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0283g) this.f1298c.getLayoutParams())).topMargin;
                        this.f1298c.layout(iMin - this.f1298c.getMeasuredWidth(), i35, iMin, this.f1298c.getMeasuredHeight() + i35);
                        i23 = iMin - this.f1312q;
                    } else {
                        i23 = iMin;
                    }
                    if (z11) {
                        iMin = Math.min(i22, i23);
                    }
                    iMax = i16;
                    i18 = 0;
                } else {
                    if (z11) {
                        i17 = this.f1311p;
                    } else {
                        i17 = 0;
                    }
                    i18 = 0;
                    int i36 = i17 - iArr[0];
                    iMax = i16 + Math.max(0, i36);
                    iArr[0] = Math.max(0, -i36);
                    if (zM1152P) {
                        C0283g c0283g6 = (C0283g) this.f1297b.getLayoutParams();
                        int measuredWidth2 = this.f1297b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f1297b.getMeasuredHeight() + paddingTop;
                        this.f1297b.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i19 = measuredWidth2 + this.f1312q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c0283g6).bottomMargin;
                    } else {
                        i19 = iMax;
                    }
                    if (zM1152P2) {
                        int i37 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0283g) this.f1298c.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.f1298c.getMeasuredWidth() + iMax;
                        this.f1298c.layout(iMax, i37, measuredWidth3, this.f1298c.getMeasuredHeight() + i37);
                        i20 = measuredWidth3 + this.f1312q;
                    } else {
                        i20 = iMax;
                    }
                    if (z11) {
                        iMax = Math.max(i19, i20);
                    }
                }
            } else {
                i18 = 0;
            }
            m1157b(this.f1280D, 3);
            size = this.f1280D.size();
            iM1139C2 = iMax;
            for (i29 = i18; i29 < size; i29++) {
                iM1139C2 = m1139C(this.f1280D.get(i29), iM1139C2, iArr, iMin2);
            }
            m1157b(this.f1280D, 5);
            size2 = this.f1280D.size();
            for (i30 = i18; i30 < size2; i30++) {
                iMin = m1140D(this.f1280D.get(i30), iMin, iArr, iMin2);
            }
            m1157b(this.f1280D, 1);
            int iM1177u = m1177u(this.f1280D, iArr);
            i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM1177u / 2);
            i32 = iM1177u + i31;
            if (i31 >= iM1139C2) {
                if (i32 > iMin) {
                    iM1139C2 = i31 - (i32 - iMin);
                } else {
                    iM1139C2 = i31;
                }
            }
            size3 = this.f1280D.size();
            while (i18 < size3) {
                iM1139C2 = m1139C(this.f1280D.get(i18), iM1139C2, iArr, iMin2);
                i18++;
            }
            this.f1280D.clear();
        }
        iM1139C = paddingLeft;
        iM1140D = i33;
        if (m1152P(this.f1303h)) {
            if (z12) {
                iM1140D = m1140D(this.f1303h, iM1140D, iArr, iMin2);
            } else {
                iM1139C = m1139C(this.f1303h, iM1139C, iArr, iMin2);
            }
        }
        if (m1152P(this.f1296a)) {
            if (z12) {
                iM1139C = m1139C(this.f1296a, iM1139C, iArr, iMin2);
            } else {
                iM1140D = m1140D(this.f1296a, iM1140D, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iM1139C);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i33 - iM1140D));
        iMax = Math.max(iM1139C, currentContentInsetLeft2);
        iMin = Math.min(iM1140D, i33 - currentContentInsetRight2);
        if (m1152P(this.f1304i)) {
            if (z12) {
                iMin = m1140D(this.f1304i, iMin, iArr, iMin2);
            } else {
                iMax = m1139C(this.f1304i, iMax, iArr, iMin2);
            }
        }
        if (m1152P(this.f1300e)) {
            if (z12) {
                iMin = m1140D(this.f1300e, iMin, iArr, iMin2);
            } else {
                iMax = m1139C(this.f1300e, iMax, iArr, iMin2);
            }
        }
        zM1152P = m1152P(this.f1297b);
        zM1152P2 = m1152P(this.f1298c);
        if (zM1152P) {
            C0283g c0283g7 = (C0283g) this.f1297b.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) c0283g7).bottomMargin + ((ViewGroup.MarginLayoutParams) c0283g7).topMargin + this.f1297b.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        if (zM1152P2) {
            C0283g c0283g8 = (C0283g) this.f1298c.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) c0283g8).topMargin + this.f1298c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0283g8).bottomMargin;
        }
        if (zM1152P) {
            if (zM1152P) {
                textView = this.f1297b;
            } else {
                textView = this.f1298c;
            }
            if (zM1152P2) {
                textView2 = this.f1298c;
            } else {
                textView2 = this.f1297b;
            }
            c0283g = (C0283g) textView.getLayoutParams();
            c0283g2 = (C0283g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zM1152P) {
            }
            i15 = this.f1318w & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0283g).topMargin + this.f1313r;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) c0283g).topMargin;
                i25 = this.f1313r;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) c0283g).bottomMargin;
                    i28 = this.f1314s;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c0283g2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0283g2).bottomMargin) - this.f1314s) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f1311p;
                } else {
                    i21 = 0;
                }
                int i38 = i21 - iArr[1];
                iMin -= Math.max(0, i38);
                iArr[1] = Math.max(0, -i38);
                if (zM1152P) {
                    C0283g c0283g9 = (C0283g) this.f1297b.getLayoutParams();
                    int measuredWidth4 = iMin - this.f1297b.getMeasuredWidth();
                    int measuredHeight4 = this.f1297b.getMeasuredHeight() + paddingTop;
                    this.f1297b.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i22 = measuredWidth4 - this.f1312q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) c0283g9).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zM1152P2) {
                    int i39 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0283g) this.f1298c.getLayoutParams())).topMargin;
                    this.f1298c.layout(iMin - this.f1298c.getMeasuredWidth(), i39, iMin, this.f1298c.getMeasuredHeight() + i39);
                    i23 = iMin - this.f1312q;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f1311p;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i310 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i310);
                iArr[0] = Math.max(0, -i310);
                if (zM1152P) {
                    C0283g c0283g10 = (C0283g) this.f1297b.getLayoutParams();
                    int measuredWidth5 = this.f1297b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f1297b.getMeasuredHeight() + paddingTop;
                    this.f1297b.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i19 = measuredWidth5 + this.f1312q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) c0283g10).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zM1152P2) {
                    int i311 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0283g) this.f1298c.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.f1298c.getMeasuredWidth() + iMax;
                    this.f1298c.layout(iMax, i311, measuredWidth6, this.f1298c.getMeasuredHeight() + i311);
                    i20 = measuredWidth6 + this.f1312q;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        } else {
            if (zM1152P) {
                textView = this.f1297b;
            } else {
                textView = this.f1298c;
            }
            if (zM1152P2) {
                textView2 = this.f1298c;
            } else {
                textView2 = this.f1297b;
            }
            c0283g = (C0283g) textView.getLayoutParams();
            c0283g2 = (C0283g) textView2.getLayoutParams();
            i14 = measuredHeight;
            if (zM1152P) {
            }
            i15 = this.f1318w & 112;
            i16 = iMax;
            if (i15 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0283g).topMargin + this.f1313r;
            } else if (i15 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i14) / 2;
                i24 = ((ViewGroup.MarginLayoutParams) c0283g).topMargin;
                i25 = this.f1313r;
                if (iMax2 < i24 + i25) {
                    iMax2 = i24 + i25;
                } else {
                    i26 = (((height - paddingBottom) - i14) - iMax2) - paddingTop2;
                    i27 = ((ViewGroup.MarginLayoutParams) c0283g).bottomMargin;
                    i28 = this.f1314s;
                    if (i26 < i27 + i28) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c0283g2).bottomMargin + i28) - i26));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0283g2).bottomMargin) - this.f1314s) - i14;
            }
            if (z12) {
                if (z11) {
                    i21 = this.f1311p;
                } else {
                    i21 = 0;
                }
                int i312 = i21 - iArr[1];
                iMin -= Math.max(0, i312);
                iArr[1] = Math.max(0, -i312);
                if (zM1152P) {
                    C0283g c0283g11 = (C0283g) this.f1297b.getLayoutParams();
                    int measuredWidth7 = iMin - this.f1297b.getMeasuredWidth();
                    int measuredHeight6 = this.f1297b.getMeasuredHeight() + paddingTop;
                    this.f1297b.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i22 = measuredWidth7 - this.f1312q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) c0283g11).bottomMargin;
                } else {
                    i22 = iMin;
                }
                if (zM1152P2) {
                    int i313 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0283g) this.f1298c.getLayoutParams())).topMargin;
                    this.f1298c.layout(iMin - this.f1298c.getMeasuredWidth(), i313, iMin, this.f1298c.getMeasuredHeight() + i313);
                    i23 = iMin - this.f1312q;
                } else {
                    i23 = iMin;
                }
                if (z11) {
                    iMin = Math.min(i22, i23);
                }
                iMax = i16;
                i18 = 0;
            } else {
                if (z11) {
                    i17 = this.f1311p;
                } else {
                    i17 = 0;
                }
                i18 = 0;
                int i314 = i17 - iArr[0];
                iMax = i16 + Math.max(0, i314);
                iArr[0] = Math.max(0, -i314);
                if (zM1152P) {
                    C0283g c0283g12 = (C0283g) this.f1297b.getLayoutParams();
                    int measuredWidth8 = this.f1297b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f1297b.getMeasuredHeight() + paddingTop;
                    this.f1297b.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i19 = measuredWidth8 + this.f1312q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) c0283g12).bottomMargin;
                } else {
                    i19 = iMax;
                }
                if (zM1152P2) {
                    int i315 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0283g) this.f1298c.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.f1298c.getMeasuredWidth() + iMax;
                    this.f1298c.layout(iMax, i315, measuredWidth9, this.f1298c.getMeasuredHeight() + i315);
                    i20 = measuredWidth9 + this.f1312q;
                } else {
                    i20 = iMax;
                }
                if (z11) {
                    iMax = Math.max(i19, i20);
                }
            }
        }
        m1157b(this.f1280D, 3);
        size = this.f1280D.size();
        iM1139C2 = iMax;
        while (i29 < size) {
            iM1139C2 = m1139C(this.f1280D.get(i29), iM1139C2, iArr, iMin2);
        }
        m1157b(this.f1280D, 5);
        size2 = this.f1280D.size();
        while (i30 < size2) {
            iMin = m1140D(this.f1280D.get(i30), iMin, iArr, iMin2);
        }
        m1157b(this.f1280D, 1);
        int iM1177u2 = m1177u(this.f1280D, iArr);
        i31 = (paddingLeft + (((width - paddingLeft) - paddingRight) / 2)) - (iM1177u2 / 2);
        i32 = iM1177u2 + i31;
        if (i31 >= iM1139C2) {
            if (i32 > iMin) {
                iM1139C2 = i31 - (i32 - iMin);
            } else {
                iM1139C2 = i31;
            }
        }
        size3 = this.f1280D.size();
        while (i18 < size3) {
            iM1139C2 = m1139C(this.f1280D.get(i18), iM1139C2, iArr, iMin2);
            i18++;
        }
        this.f1280D.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.f1282F;
        boolean zM40656b = C10172h1.m40656b(this);
        int i12 = !zM40656b ? 1 : 0;
        if (m1152P(this.f1299d)) {
            m1142F(this.f1299d, i10, 0, i11, 0, this.f1310o);
            measuredWidth = this.f1299d.getMeasuredWidth() + m1175s(this.f1299d);
            iMax = Math.max(0, this.f1299d.getMeasuredHeight() + m1176t(this.f1299d));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1299d.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (m1152P(this.f1303h)) {
            m1142F(this.f1303h, i10, 0, i11, 0, this.f1310o);
            measuredWidth = this.f1303h.getMeasuredWidth() + m1175s(this.f1303h);
            iMax = Math.max(iMax, this.f1303h.getMeasuredHeight() + m1176t(this.f1303h));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1303h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zM40656b ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (m1152P(this.f1296a)) {
            m1142F(this.f1296a, i10, iMax3, i11, 0, this.f1310o);
            measuredWidth2 = this.f1296a.getMeasuredWidth() + m1175s(this.f1296a);
            iMax = Math.max(iMax, this.f1296a.getMeasuredHeight() + m1176t(this.f1296a));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1296a.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i12] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (m1152P(this.f1304i)) {
            iArr = iArr2;
            iMax4 += m1141E(this.f1304i, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f1304i.getMeasuredHeight() + m1176t(this.f1304i));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1304i.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (m1152P(this.f1300e)) {
            iMax4 += m1141E(this.f1300e, i10, iMax4, i11, 0, iArr);
            iMax = Math.max(iMax, this.f1300e.getMeasuredHeight() + m1176t(this.f1300e));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f1300e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (((C0283g) childAt.getLayoutParams()).f1329b == 0 && m1152P(childAt)) {
                iMax4 += m1141E(childAt, i10, iMax4, i11, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + m1176t(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i14 = iMax4;
        int i15 = this.f1313r + this.f1314s;
        int i16 = this.f1311p + this.f1312q;
        if (m1152P(this.f1297b)) {
            m1141E(this.f1297b, i10, i14 + i16, i11, i15, iArr);
            int measuredWidth3 = this.f1297b.getMeasuredWidth() + m1175s(this.f1297b);
            int measuredHeight2 = this.f1297b.getMeasuredHeight() + m1176t(this.f1297b);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1297b.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (m1152P(this.f1298c)) {
            iMax2 = Math.max(iMax2, m1141E(this.f1298c, i10, i14 + i16, i11, i15 + measuredHeight, iArr));
            measuredHeight += this.f1298c.getMeasuredHeight() + m1176t(this.f1298c);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f1298c.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i14 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, (-16777216) & iCombineMeasuredStates2), m1151O() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof C0285i)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0285i c0285i = (C0285i) parcelable;
        super.onRestoreInstanceState(c0285i.m41866a());
        ActionMenuView actionMenuView = this.f1296a;
        C0227e c0227eM1028L = actionMenuView != null ? actionMenuView.m1028L() : null;
        int i10 = c0285i.f1330c;
        if (i10 != 0 && this.f1288L != null && c0227eM1028L != null && (menuItemFindItem = c0227eM1028L.findItem(i10)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (c0285i.f1331d) {
            m1144H();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        m1163h();
        this.f1315t.m40853f(i10 == 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0229g c0229g;
        C0285i c0285i = new C0285i(super.onSaveInstanceState());
        C0282f c0282f = this.f1288L;
        if (c0282f != null && (c0229g = c0282f.f1327b) != null) {
            c0285i.f1330c = c0229g.getItemId();
        }
        c0285i.f1331d = m1138B();
        return c0285i;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1278B = false;
        }
        if (!this.f1278B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1278B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1278B = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final int m1172p(int i10) {
        int layoutDirection = getLayoutDirection();
        int iM2173b = C0389k.m2173b(i10, layoutDirection) & 7;
        if (iM2173b == 1 || iM2173b == 3 || iM2173b == 5) {
            return iM2173b;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    /* JADX INFO: renamed from: q */
    public final int m1173q(View view, int i10) {
        C0283g c0283g = (C0283g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i11 = i10 > 0 ? (measuredHeight - i10) / 2 : 0;
        int iM1174r = m1174r(c0283g.f25686a);
        if (iM1174r == 48) {
            return getPaddingTop() - i11;
        }
        if (iM1174r == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0283g).bottomMargin) - i11;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = ((ViewGroup.MarginLayoutParams) c0283g).topMargin;
        if (iMax < i12) {
            iMax = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i14 = ((ViewGroup.MarginLayoutParams) c0283g).bottomMargin;
            if (i13 < i14) {
                iMax = Math.max(0, iMax - (i14 - i13));
            }
        }
        return paddingTop + iMax;
    }

    /* JADX INFO: renamed from: r */
    public final int m1174r(int i10) {
        int i11 = i10 & 112;
        return (i11 == 16 || i11 == 48 || i11 == 80) ? i11 : this.f1318w & 112;
    }

    /* JADX INFO: renamed from: s */
    public final int m1175s(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    public void setBackInvokedCallbackEnabled(boolean z10) {
        if (this.f1294R != z10) {
            this.f1294R = z10;
            m1155S();
        }
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(C6936a.m29095b(getContext(), i10));
    }

    public void setCollapsible(boolean z10) {
        this.f1291O = z10;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f1317v) {
            this.f1317v = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f1316u) {
            this.f1316u = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(C6936a.m29095b(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(C6936a.m29095b(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m1167l();
        this.f1299d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC0284h interfaceC0284h) {
    }

    public void setOverflowIcon(Drawable drawable) {
        m1165j();
        this.f1296a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f1306k != i10) {
            this.f1306k = i10;
            if (i10 == 0) {
                this.f1305j = getContext();
            } else {
                this.f1305j = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.f1314s = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f1312q = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f1311p = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f1313r = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    /* JADX INFO: renamed from: t */
    public final int m1176t(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX INFO: renamed from: u */
    public final int m1177u(List<View> list, int[] iArr) {
        int i10 = iArr[0];
        int i11 = iArr[1];
        int size = list.size();
        int i12 = 0;
        int measuredWidth = 0;
        while (i12 < size) {
            View view = list.get(i12);
            C0283g c0283g = (C0283g) view.getLayoutParams();
            int i13 = ((ViewGroup.MarginLayoutParams) c0283g).leftMargin - i10;
            int i14 = ((ViewGroup.MarginLayoutParams) c0283g).rightMargin - i11;
            int iMax = Math.max(0, i13);
            int iMax2 = Math.max(0, i14);
            int iMax3 = Math.max(0, -i13);
            int iMax4 = Math.max(0, -i14);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i12++;
            i11 = iMax4;
            i10 = iMax3;
        }
        return measuredWidth;
    }

    /* JADX INFO: renamed from: v */
    public boolean m1178v() {
        C0282f c0282f = this.f1288L;
        return (c0282f == null || c0282f.f1327b == null) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public boolean m1179w() {
        ActionMenuView actionMenuView = this.f1296a;
        return actionMenuView != null && actionMenuView.m1023F();
    }

    /* JADX INFO: renamed from: x */
    public void mo1180x(int i10) {
        getMenuInflater().inflate(i10, getMenu());
    }

    /* JADX INFO: renamed from: y */
    public void m1181y() {
        ArrayList<MenuItem> arrayList = this.f1284H;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            MenuItem menuItem = arrayList.get(i10);
            i10++;
            getMenu().removeItem(menuItem.getItemId());
        }
        m1143G();
    }

    /* JADX INFO: renamed from: z */
    public final boolean m1182z(View view) {
        return view.getParent() == this || this.f1281E.contains(view);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$g */
    public static class C0283g extends AbstractC6689a.a {

        /* JADX INFO: renamed from: b */
        public int f1329b;

        public C0283g(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1329b = 0;
        }

        /* JADX INFO: renamed from: a */
        public void m1187a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public C0283g(int i10, int i11) {
            super(i10, i11);
            this.f1329b = 0;
            this.f25686a = 8388627;
        }

        public C0283g(C0283g c0283g) {
            super((AbstractC6689a.a) c0283g);
            this.f1329b = 0;
            this.f1329b = c0283g.f1329b;
        }

        public C0283g(AbstractC6689a.a aVar) {
            super(aVar);
            this.f1329b = 0;
        }

        public C0283g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1329b = 0;
            m1187a(marginLayoutParams);
        }

        public C0283g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1329b = 0;
        }
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1318w = 8388627;
        this.f1280D = new ArrayList<>();
        this.f1281E = new ArrayList<>();
        this.f1282F = new int[2];
        this.f1283G = new C0401p(new Runnable() { // from class: q.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f38217a.m1181y();
            }
        });
        this.f1284H = new ArrayList<>();
        this.f1285I = new C0277a();
        this.f1295S = new RunnableC0278b();
        C10154b1 c10154b1M40545v = C10154b1.m40545v(getContext(), attributeSet, C6375j.f24594f3, i10, 0);
        C0400o0.m2279k0(this, context, C6375j.f24594f3, attributeSet, c10154b1M40545v.m40563r(), i10, 0);
        this.f1307l = c10154b1M40545v.m40559n(C6375j.f24480H3, 0);
        this.f1308m = c10154b1M40545v.m40559n(C6375j.f24689y3, 0);
        this.f1318w = c10154b1M40545v.m40557l(C6375j.f24599g3, this.f1318w);
        this.f1309n = c10154b1M40545v.m40557l(C6375j.f24604h3, 48);
        int iM40550e = c10154b1M40545v.m40550e(C6375j.f24450B3, 0);
        iM40550e = c10154b1M40545v.m40564s(C6375j.f24475G3) ? c10154b1M40545v.m40550e(C6375j.f24475G3, iM40550e) : iM40550e;
        this.f1314s = iM40550e;
        this.f1313r = iM40550e;
        this.f1312q = iM40550e;
        this.f1311p = iM40550e;
        int iM40550e2 = c10154b1M40545v.m40550e(C6375j.f24465E3, -1);
        if (iM40550e2 >= 0) {
            this.f1311p = iM40550e2;
        }
        int iM40550e3 = c10154b1M40545v.m40550e(C6375j.f24460D3, -1);
        if (iM40550e3 >= 0) {
            this.f1312q = iM40550e3;
        }
        int iM40550e4 = c10154b1M40545v.m40550e(C6375j.f24470F3, -1);
        if (iM40550e4 >= 0) {
            this.f1313r = iM40550e4;
        }
        int iM40550e5 = c10154b1M40545v.m40550e(C6375j.f24455C3, -1);
        if (iM40550e5 >= 0) {
            this.f1314s = iM40550e5;
        }
        this.f1310o = c10154b1M40545v.m40551f(C6375j.f24659s3, -1);
        int iM40550e6 = c10154b1M40545v.m40550e(C6375j.f24639o3, Integer.MIN_VALUE);
        int iM40550e7 = c10154b1M40545v.m40550e(C6375j.f24619k3, Integer.MIN_VALUE);
        int iM40551f = c10154b1M40545v.m40551f(C6375j.f24629m3, 0);
        int iM40551f2 = c10154b1M40545v.m40551f(C6375j.f24634n3, 0);
        m1163h();
        this.f1315t.m40852e(iM40551f, iM40551f2);
        if (iM40550e6 != Integer.MIN_VALUE || iM40550e7 != Integer.MIN_VALUE) {
            this.f1315t.m40854g(iM40550e6, iM40550e7);
        }
        this.f1316u = c10154b1M40545v.m40550e(C6375j.f24644p3, Integer.MIN_VALUE);
        this.f1317v = c10154b1M40545v.m40550e(C6375j.f24624l3, Integer.MIN_VALUE);
        this.f1301f = c10154b1M40545v.m40552g(C6375j.f24614j3);
        this.f1302g = c10154b1M40545v.m40561p(C6375j.f24609i3);
        CharSequence charSequenceM40561p = c10154b1M40545v.m40561p(C6375j.f24445A3);
        if (!TextUtils.isEmpty(charSequenceM40561p)) {
            setTitle(charSequenceM40561p);
        }
        CharSequence charSequenceM40561p2 = c10154b1M40545v.m40561p(C6375j.f24684x3);
        if (!TextUtils.isEmpty(charSequenceM40561p2)) {
            setSubtitle(charSequenceM40561p2);
        }
        this.f1305j = getContext();
        setPopupTheme(c10154b1M40545v.m40559n(C6375j.f24679w3, 0));
        Drawable drawableM40552g = c10154b1M40545v.m40552g(C6375j.f24674v3);
        if (drawableM40552g != null) {
            setNavigationIcon(drawableM40552g);
        }
        CharSequence charSequenceM40561p3 = c10154b1M40545v.m40561p(C6375j.f24669u3);
        if (!TextUtils.isEmpty(charSequenceM40561p3)) {
            setNavigationContentDescription(charSequenceM40561p3);
        }
        Drawable drawableM40552g2 = c10154b1M40545v.m40552g(C6375j.f24649q3);
        if (drawableM40552g2 != null) {
            setLogo(drawableM40552g2);
        }
        CharSequence charSequenceM40561p4 = c10154b1M40545v.m40561p(C6375j.f24654r3);
        if (!TextUtils.isEmpty(charSequenceM40561p4)) {
            setLogoDescription(charSequenceM40561p4);
        }
        if (c10154b1M40545v.m40564s(C6375j.f24485I3)) {
            setTitleTextColor(c10154b1M40545v.m40548c(C6375j.f24485I3));
        }
        if (c10154b1M40545v.m40564s(C6375j.f24694z3)) {
            setSubtitleTextColor(c10154b1M40545v.m40548c(C6375j.f24694z3));
        }
        if (c10154b1M40545v.m40564s(C6375j.f24664t3)) {
            mo1180x(c10154b1M40545v.m40559n(C6375j.f24664t3, 0));
        }
        c10154b1M40545v.m40566x();
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1162g();
        }
        ImageButton imageButton = this.f1303h;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m1162g();
            this.f1303h.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.f1303h;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.f1301f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            m1164i();
            if (!m1182z(this.f1300e)) {
                m1158c(this.f1300e, true);
            }
        } else {
            ImageView imageView = this.f1300e;
            if (imageView != null && m1182z(imageView)) {
                removeView(this.f1300e);
                this.f1281E.remove(this.f1300e);
            }
        }
        ImageView imageView2 = this.f1300e;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1164i();
        }
        ImageView imageView = this.f1300e;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m1167l();
        }
        ImageButton imageButton = this.f1299d;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            C10166f1.m40650a(this.f1299d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m1167l();
            if (!m1182z(this.f1299d)) {
                m1158c(this.f1299d, true);
            }
        } else {
            ImageButton imageButton = this.f1299d;
            if (imageButton != null && m1182z(imageButton)) {
                removeView(this.f1299d);
                this.f1281E.remove(this.f1299d);
            }
        }
        ImageButton imageButton2 = this.f1299d;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1298c;
            if (textView != null && m1182z(textView)) {
                removeView(this.f1298c);
                this.f1281E.remove(this.f1298c);
            }
        } else {
            if (this.f1298c == null) {
                Context context = getContext();
                C10156c0 c10156c0 = new C10156c0(context);
                this.f1298c = c10156c0;
                c10156c0.setSingleLine();
                this.f1298c.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f1308m;
                if (i10 != 0) {
                    this.f1298c.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f1277A;
                if (colorStateList != null) {
                    this.f1298c.setTextColor(colorStateList);
                }
            }
            if (!m1182z(this.f1298c)) {
                m1158c(this.f1298c, true);
            }
        }
        TextView textView2 = this.f1298c;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1320y = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1277A = colorStateList;
        TextView textView = this.f1298c;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.f1297b;
            if (textView != null && m1182z(textView)) {
                removeView(this.f1297b);
                this.f1281E.remove(this.f1297b);
            }
        } else {
            if (this.f1297b == null) {
                Context context = getContext();
                C10156c0 c10156c0 = new C10156c0(context);
                this.f1297b = c10156c0;
                c10156c0.setSingleLine();
                this.f1297b.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f1307l;
                if (i10 != 0) {
                    this.f1297b.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f1321z;
                if (colorStateList != null) {
                    this.f1297b.setTextColor(colorStateList);
                }
            }
            if (!m1182z(this.f1297b)) {
                m1158c(this.f1297b, true);
            }
        }
        TextView textView2 = this.f1297b;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.f1319x = charSequence;
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f1321z = colorStateList;
        TextView textView = this.f1297b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$i */
    public static class C0285i extends AbstractC10584a {
        public static final Parcelable.Creator<C0285i> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public int f1330c;

        /* JADX INFO: renamed from: d */
        public boolean f1331d;

        /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$i$a */
        public class a implements Parcelable.ClassLoaderCreator<C0285i> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0285i createFromParcel(Parcel parcel) {
                return new C0285i(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C0285i createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C0285i(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C0285i[] newArray(int i10) {
                return new C0285i[i10];
            }
        }

        public C0285i(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1330c = parcel.readInt();
            this.f1331d = parcel.readInt() != 0;
        }

        @Override // p407r3.AbstractC10584a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f1330c);
            parcel.writeInt(this.f1331d ? 1 : 0);
        }

        public C0285i(Parcelable parcelable) {
            super(parcelable);
        }
    }
}
