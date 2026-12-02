package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.AbstractC0223a;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0227e;
import androidx.appcompat.view.menu.C0229g;
import androidx.appcompat.view.menu.C0230h;
import androidx.appcompat.view.menu.InterfaceC0231i;
import androidx.appcompat.view.menu.InterfaceC0232j;
import androidx.appcompat.view.menu.SubMenuC0234l;
import androidx.core.view.AbstractC0362b;
import java.util.ArrayList;
import p183i.C6366a;
import p183i.C6372g;
import p319o.C9062a;
import p352p.InterfaceC9816f;
import p371q.AbstractViewOnTouchListenerC10187o0;
import p371q.C10166f1;
import p371q.C10190q;
import p374q2.C10220a;

/* JADX INFO: renamed from: androidx.appcompat.widget.a */
/* JADX INFO: loaded from: classes.dex */
public class C0287a extends AbstractC0223a implements AbstractC0362b.a {

    /* JADX INFO: renamed from: A */
    public c f1336A;

    /* JADX INFO: renamed from: B */
    public b f1337B;

    /* JADX INFO: renamed from: C */
    public final f f1338C;

    /* JADX INFO: renamed from: D */
    public int f1339D;

    /* JADX INFO: renamed from: k */
    public d f1340k;

    /* JADX INFO: renamed from: l */
    public Drawable f1341l;

    /* JADX INFO: renamed from: m */
    public boolean f1342m;

    /* JADX INFO: renamed from: n */
    public boolean f1343n;

    /* JADX INFO: renamed from: o */
    public boolean f1344o;

    /* JADX INFO: renamed from: p */
    public int f1345p;

    /* JADX INFO: renamed from: q */
    public int f1346q;

    /* JADX INFO: renamed from: r */
    public int f1347r;

    /* JADX INFO: renamed from: s */
    public boolean f1348s;

    /* JADX INFO: renamed from: t */
    public boolean f1349t;

    /* JADX INFO: renamed from: u */
    public boolean f1350u;

    /* JADX INFO: renamed from: v */
    public boolean f1351v;

    /* JADX INFO: renamed from: w */
    public int f1352w;

    /* JADX INFO: renamed from: x */
    public final SparseBooleanArray f1353x;

    /* JADX INFO: renamed from: y */
    public e f1354y;

    /* JADX INFO: renamed from: z */
    public a f1355z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a */
    public class a extends C0230h {
        public a(Context context, SubMenuC0234l subMenuC0234l, View view) {
            super(context, subMenuC0234l, view, false, C6366a.f24273m);
            if (!((C0229g) subMenuC0234l.getItem()).m942l()) {
                View view2 = C0287a.this.f1340k;
                m962f(view2 == null ? (View) C0287a.this.f866i : view2);
            }
            m966j(C0287a.this.f1338C);
        }

        @Override // androidx.appcompat.view.menu.C0230h
        /* JADX INFO: renamed from: e */
        public void mo961e() {
            C0287a c0287a = C0287a.this;
            c0287a.f1355z = null;
            c0287a.f1339D = 0;
            super.mo961e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$b */
    public class b extends ActionMenuItemView.AbstractC0222b {
        public b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.AbstractC0222b
        /* JADX INFO: renamed from: a */
        public InterfaceC9816f mo811a() {
            a aVar = C0287a.this.f1355z;
            if (aVar != null) {
                return aVar.m959c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public e f1358a;

        public c(e eVar) {
            this.f1358a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C0287a.this.f860c != null) {
                C0287a.this.f860c.m899d();
            }
            View view = (View) C0287a.this.f866i;
            if (view != null && view.getWindowToken() != null && this.f1358a.m969m()) {
                C0287a.this.f1354y = this.f1358a;
            }
            C0287a.this.f1336A = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$d */
    public class d extends C10190q implements ActionMenuView.InterfaceC0243a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.a$d$a */
        public class a extends AbstractViewOnTouchListenerC10187o0 {

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C0287a f1361j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, C0287a c0287a) {
                super(view);
                this.f1361j = c0287a;
            }

            @Override // p371q.AbstractViewOnTouchListenerC10187o0
            /* JADX INFO: renamed from: b */
            public InterfaceC9816f mo809b() {
                e eVar = C0287a.this.f1354y;
                if (eVar == null) {
                    return null;
                }
                return eVar.m959c();
            }

            @Override // p371q.AbstractViewOnTouchListenerC10187o0
            /* JADX INFO: renamed from: c */
            public boolean mo810c() {
                C0287a.this.m1210L();
                return true;
            }

            @Override // p371q.AbstractViewOnTouchListenerC10187o0
            /* JADX INFO: renamed from: d */
            public boolean mo1040d() {
                C0287a c0287a = C0287a.this;
                if (c0287a.f1336A != null) {
                    return false;
                }
                c0287a.m1201C();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, C6366a.f24272l);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            C10166f1.m40650a(this, getContentDescription());
            setOnTouchListener(new a(this, C0287a.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0243a
        /* JADX INFO: renamed from: a */
        public boolean mo802a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0243a
        /* JADX INFO: renamed from: b */
        public boolean mo803b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C0287a.this.m1210L();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                C10220a.m40949l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$e */
    public class e extends C0230h {
        public e(Context context, C0227e c0227e, View view, boolean z10) {
            super(context, c0227e, view, z10, C6366a.f24273m);
            m964h(8388613);
            m966j(C0287a.this.f1338C);
        }

        @Override // androidx.appcompat.view.menu.C0230h
        /* JADX INFO: renamed from: e */
        public void mo961e() {
            if (C0287a.this.f860c != null) {
                C0287a.this.f860c.close();
            }
            C0287a.this.f1354y = null;
            super.mo961e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$f */
    public class f implements InterfaceC0231i.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
        /* JADX INFO: renamed from: b */
        public void mo926b(@NonNull C0227e c0227e, boolean z10) {
            if (c0227e instanceof SubMenuC0234l) {
                c0227e.mo870D().m901e(false);
            }
            InterfaceC0231i.a aVarM831n = C0287a.this.m831n();
            if (aVarM831n != null) {
                aVarM831n.mo926b(c0227e, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0231i.a
        /* JADX INFO: renamed from: c */
        public boolean mo927c(@NonNull C0227e c0227e) {
            if (c0227e == C0287a.this.f860c) {
                return false;
            }
            C0287a.this.f1339D = ((SubMenuC0234l) c0227e).getItem().getItemId();
            InterfaceC0231i.a aVarM831n = C0287a.this.m831n();
            if (aVarM831n != null) {
                return aVarM831n.mo927c(c0227e);
            }
            return false;
        }
    }

    public C0287a(Context context) {
        super(context, C6372g.f24401c, C6372g.f24400b);
        this.f1353x = new SparseBooleanArray();
        this.f1338C = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public final View m1199A(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f866i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof InterfaceC0232j.a) && ((InterfaceC0232j.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public Drawable m1200B() {
        d dVar = this.f1340k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f1342m) {
            return this.f1341l;
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public boolean m1201C() {
        Object obj;
        c cVar = this.f1336A;
        if (cVar != null && (obj = this.f866i) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.f1336A = null;
            return true;
        }
        e eVar = this.f1354y;
        if (eVar == null) {
            return false;
        }
        eVar.m958b();
        return true;
    }

    /* JADX INFO: renamed from: D */
    public boolean m1202D() {
        a aVar = this.f1355z;
        if (aVar == null) {
            return false;
        }
        aVar.m958b();
        return true;
    }

    /* JADX INFO: renamed from: E */
    public boolean m1203E() {
        return this.f1336A != null || m1204F();
    }

    /* JADX INFO: renamed from: F */
    public boolean m1204F() {
        e eVar = this.f1354y;
        return eVar != null && eVar.m960d();
    }

    /* JADX INFO: renamed from: G */
    public void m1205G(Configuration configuration) {
        if (!this.f1348s) {
            this.f1347r = C9062a.m37043b(this.f859b).m37046d();
        }
        C0227e c0227e = this.f860c;
        if (c0227e != null) {
            c0227e.m878L(true);
        }
    }

    /* JADX INFO: renamed from: H */
    public void m1206H(boolean z10) {
        this.f1351v = z10;
    }

    /* JADX INFO: renamed from: I */
    public void m1207I(ActionMenuView actionMenuView) {
        this.f866i = actionMenuView;
        actionMenuView.mo812a(this.f860c);
    }

    /* JADX INFO: renamed from: J */
    public void m1208J(Drawable drawable) {
        d dVar = this.f1340k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f1342m = true;
            this.f1341l = drawable;
        }
    }

    /* JADX INFO: renamed from: K */
    public void m1209K(boolean z10) {
        this.f1343n = z10;
        this.f1344o = true;
    }

    /* JADX INFO: renamed from: L */
    public boolean m1210L() {
        C0227e c0227e;
        if (!this.f1343n || m1204F() || (c0227e = this.f860c) == null || this.f866i == null || this.f1336A != null || c0227e.m922z().isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f859b, this.f860c, this.f1340k, true));
        this.f1336A = cVar;
        ((View) this.f866i).post(cVar);
        return true;
    }

    @Override // androidx.core.view.AbstractC0362b.a
    /* JADX INFO: renamed from: a */
    public void mo1211a(boolean z10) {
        if (z10) {
            super.mo823e(null);
            return;
        }
        C0227e c0227e = this.f860c;
        if (c0227e != null) {
            c0227e.m901e(false);
        }
    }

    @Override // androidx.appcompat.view.menu.AbstractC0223a, androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: b */
    public void mo820b(C0227e c0227e, boolean z10) {
        m1212z();
        super.mo820b(c0227e, z10);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0223a, androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: e */
    public boolean mo823e(SubMenuC0234l subMenuC0234l) {
        boolean z10 = false;
        if (!subMenuC0234l.hasVisibleItems()) {
            return false;
        }
        SubMenuC0234l subMenuC0234l2 = subMenuC0234l;
        while (subMenuC0234l2.m972f0() != this.f860c) {
            subMenuC0234l2 = (SubMenuC0234l) subMenuC0234l2.m972f0();
        }
        View viewM1199A = m1199A(subMenuC0234l2.getItem());
        if (viewM1199A == null) {
            return false;
        }
        this.f1339D = subMenuC0234l.getItem().getItemId();
        int size = subMenuC0234l.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = subMenuC0234l.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        a aVar = new a(this.f859b, subMenuC0234l, viewM1199A);
        this.f1355z = aVar;
        aVar.m963g(z10);
        this.f1355z.m967k();
        super.mo823e(subMenuC0234l);
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0223a, androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: f */
    public void mo824f(boolean z10) {
        super.mo824f(z10);
        ((View) this.f866i).requestLayout();
        C0227e c0227e = this.f860c;
        boolean z11 = false;
        if (c0227e != null) {
            ArrayList<C0229g> arrayListM915s = c0227e.m915s();
            int size = arrayListM915s.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC0362b abstractC0362bMo932a = arrayListM915s.get(i10).mo932a();
                if (abstractC0362bMo932a != null) {
                    abstractC0362bMo932a.m2054i(this);
                }
            }
        }
        C0227e c0227e2 = this.f860c;
        ArrayList<C0229g> arrayListM922z = c0227e2 != null ? c0227e2.m922z() : null;
        if (this.f1343n && arrayListM922z != null) {
            int size2 = arrayListM922z.size();
            if (size2 == 1) {
                z11 = !arrayListM922z.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f1340k == null) {
                this.f1340k = new d(this.f858a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1340k.getParent();
            if (viewGroup != this.f866i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1340k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f866i;
                actionMenuView.addView(this.f1340k, actionMenuView.m1021D());
            }
        } else {
            d dVar = this.f1340k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f866i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f1340k);
                }
            }
        }
        ((ActionMenuView) this.f866i).setOverflowReserved(this.f1343n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.a] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.g] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: g */
    public boolean mo842g() {
        ArrayList<C0229g> arrayListM871E;
        int size;
        int i10;
        int iM1017J;
        ?? r10;
        C0287a c0287a = this;
        C0227e c0227e = c0287a.f860c;
        View view = null;
        ?? r11 = 0;
        if (c0227e != null) {
            arrayListM871E = c0227e.m871E();
            size = arrayListM871E.size();
        } else {
            arrayListM871E = null;
            size = 0;
        }
        int i11 = c0287a.f1347r;
        int i12 = c0287a.f1346q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c0287a.f866i;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            C0229g c0229g = arrayListM871E.get(i15);
            if (c0229g.m945o()) {
                i13++;
            } else if (c0229g.m944n()) {
                i14++;
            } else {
                z10 = true;
            }
            if (c0287a.f1351v && c0229g.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (c0287a.f1343n && (z10 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = c0287a.f1353x;
        sparseBooleanArray.clear();
        if (c0287a.f1349t) {
            int i17 = c0287a.f1352w;
            iM1017J = i12 / i17;
            i10 = i17 + ((i12 % i17) / iM1017J);
        } else {
            i10 = 0;
            iM1017J = 0;
        }
        int i18 = 0;
        int i19 = 0;
        ?? r12 = c0287a;
        while (i18 < size) {
            C0229g c0229g2 = arrayListM871E.get(i18);
            if (c0229g2.m945o()) {
                View viewMo832o = r12.mo832o(c0229g2, view, viewGroup);
                if (r12.f1349t) {
                    iM1017J -= ActionMenuView.m1017J(viewMo832o, i10, iM1017J, iMakeMeasureSpec, r11);
                } else {
                    viewMo832o.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewMo832o.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = c0229g2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c0229g2.m951u(true);
                r10 = r11;
            } else if (c0229g2.m944n()) {
                int groupId2 = c0229g2.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i16 > 0 || z11) && i12 > 0 && (!r12.f1349t || iM1017J > 0);
                boolean z13 = z12;
                if (z12) {
                    View viewMo832o2 = r12.mo832o(c0229g2, null, viewGroup);
                    if (r12.f1349t) {
                        int iM1017J2 = ActionMenuView.m1017J(viewMo832o2, i10, iM1017J, iMakeMeasureSpec, 0);
                        iM1017J -= iM1017J2;
                        if (iM1017J2 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewMo832o2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewMo832o2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 = z14 & (!r12.f1349t ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        C0229g c0229g3 = arrayListM871E.get(i20);
                        if (c0229g3.getGroupId() == groupId2) {
                            if (c0229g3.m942l()) {
                                i16++;
                            }
                            c0229g3.m951u(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                c0229g2.m951u(z12);
                r10 = 0;
            } else {
                r10 = r11;
                c0229g2.m951u(r10);
            }
            i18++;
            r11 = r10;
            size = size;
            view = null;
            r12 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0223a, androidx.appcompat.view.menu.InterfaceC0231i
    /* JADX INFO: renamed from: i */
    public void mo826i(@NonNull Context context, C0227e c0227e) {
        super.mo826i(context, c0227e);
        Resources resources = context.getResources();
        C9062a c9062aM37043b = C9062a.m37043b(context);
        if (!this.f1344o) {
            this.f1343n = c9062aM37043b.m37050h();
        }
        if (!this.f1350u) {
            this.f1345p = c9062aM37043b.m37045c();
        }
        if (!this.f1348s) {
            this.f1347r = c9062aM37043b.m37046d();
        }
        int measuredWidth = this.f1345p;
        if (this.f1343n) {
            if (this.f1340k == null) {
                d dVar = new d(this.f858a);
                this.f1340k = dVar;
                if (this.f1342m) {
                    dVar.setImageDrawable(this.f1341l);
                    this.f1341l = null;
                    this.f1342m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1340k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f1340k.getMeasuredWidth();
        } else {
            this.f1340k = null;
        }
        this.f1346q = measuredWidth;
        this.f1352w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0223a
    /* JADX INFO: renamed from: k */
    public void mo828k(C0229g c0229g, InterfaceC0232j.a aVar) {
        aVar.mo804c(c0229g, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f866i);
        if (this.f1337B == null) {
            this.f1337B = new b();
        }
        actionMenuItemView.setPopupCallback(this.f1337B);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0223a
    /* JADX INFO: renamed from: m */
    public boolean mo830m(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f1340k) {
            return false;
        }
        return super.mo830m(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.AbstractC0223a
    /* JADX INFO: renamed from: o */
    public View mo832o(C0229g c0229g, View view, ViewGroup viewGroup) {
        View actionView = c0229g.getActionView();
        if (actionView == null || c0229g.m940j()) {
            actionView = super.mo832o(c0229g, view, viewGroup);
        }
        actionView.setVisibility(c0229g.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0223a
    /* JADX INFO: renamed from: p */
    public InterfaceC0232j mo833p(ViewGroup viewGroup) {
        InterfaceC0232j interfaceC0232j = this.f866i;
        InterfaceC0232j interfaceC0232jMo833p = super.mo833p(viewGroup);
        if (interfaceC0232j != interfaceC0232jMo833p) {
            ((ActionMenuView) interfaceC0232jMo833p).setPresenter(this);
        }
        return interfaceC0232jMo833p;
    }

    @Override // androidx.appcompat.view.menu.AbstractC0223a
    /* JADX INFO: renamed from: r */
    public boolean mo835r(int i10, C0229g c0229g) {
        return c0229g.m942l();
    }

    /* JADX INFO: renamed from: z */
    public boolean m1212z() {
        return m1201C() | m1202D();
    }
}
