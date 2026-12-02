package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.share.attribution.RequestError;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import java.util.ArrayList;
import java.util.HashMap;
import p038c2.C1445d;
import p038c2.C1446e;
import p038c2.C1447f;
import p038c2.C1449h;
import p038c2.C1452k;
import p038c2.C1453l;
import p064d2.C3529b;
import p146g2.AbstractC5591b;
import p146g2.AbstractC5595f;
import p146g2.C5590a;
import p146g2.C5593d;
import p146g2.C5594e;
import p609z1.C13643e;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: y */
    public static C5594e f1626y;

    /* JADX INFO: renamed from: a */
    public SparseArray<View> f1627a;

    /* JADX INFO: renamed from: b */
    public ArrayList<AbstractC0319b> f1628b;

    /* JADX INFO: renamed from: c */
    public C1447f f1629c;

    /* JADX INFO: renamed from: d */
    public int f1630d;

    /* JADX INFO: renamed from: e */
    public int f1631e;

    /* JADX INFO: renamed from: f */
    public int f1632f;

    /* JADX INFO: renamed from: g */
    public int f1633g;

    /* JADX INFO: renamed from: h */
    public boolean f1634h;

    /* JADX INFO: renamed from: i */
    public int f1635i;

    /* JADX INFO: renamed from: j */
    public C0320c f1636j;

    /* JADX INFO: renamed from: k */
    public C5590a f1637k;

    /* JADX INFO: renamed from: l */
    public int f1638l;

    /* JADX INFO: renamed from: m */
    public HashMap<String, Integer> f1639m;

    /* JADX INFO: renamed from: n */
    public int f1640n;

    /* JADX INFO: renamed from: o */
    public int f1641o;

    /* JADX INFO: renamed from: p */
    public int f1642p;

    /* JADX INFO: renamed from: q */
    public int f1643q;

    /* JADX INFO: renamed from: r */
    public int f1644r;

    /* JADX INFO: renamed from: s */
    public int f1645s;

    /* JADX INFO: renamed from: t */
    public SparseArray<C1446e> f1646t;

    /* JADX INFO: renamed from: u */
    public C0316c f1647u;

    /* JADX INFO: renamed from: v */
    public int f1648v;

    /* JADX INFO: renamed from: w */
    public int f1649w;

    /* JADX INFO: renamed from: x */
    public ArrayList<InterfaceC0317d> f1650x;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    public static /* synthetic */ class C0314a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1651a;

        static {
            int[] iArr = new int[C1446e.b.values().length];
            f1651a = iArr;
            try {
                iArr[C1446e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1651a[C1446e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1651a[C1446e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1651a[C1446e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$c */
    public class C0316c implements C3529b.b {

        /* JADX INFO: renamed from: a */
        public ConstraintLayout f1728a;

        /* JADX INFO: renamed from: b */
        public int f1729b;

        /* JADX INFO: renamed from: c */
        public int f1730c;

        /* JADX INFO: renamed from: d */
        public int f1731d;

        /* JADX INFO: renamed from: e */
        public int f1732e;

        /* JADX INFO: renamed from: f */
        public int f1733f;

        /* JADX INFO: renamed from: g */
        public int f1734g;

        public C0316c(ConstraintLayout constraintLayout) {
            this.f1728a = constraintLayout;
        }

        @Override // p064d2.C3529b.b
        /* JADX INFO: renamed from: a */
        public final void mo1710a() {
            int childCount = this.f1728a.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = this.f1728a.getChildAt(i10);
                if (childAt instanceof C0322e) {
                    ((C0322e) childAt).m1792a(this.f1728a);
                }
            }
            int size = this.f1728a.f1628b.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    ((AbstractC0319b) this.f1728a.f1628b.get(i11)).m1732p(this.f1728a);
                }
            }
        }

        @Override // p064d2.C3529b.b
        @SuppressLint({"WrongCall"})
        /* JADX INFO: renamed from: b */
        public final void mo1711b(C1446e c1446e, C3529b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i10;
            if (c1446e == null) {
                return;
            }
            if (c1446e.m7803V() == 8 && !c1446e.m7836j0()) {
                aVar.f15221e = 0;
                aVar.f15222f = 0;
                aVar.f15223g = 0;
                return;
            }
            if (c1446e.m7781K() == null) {
                return;
            }
            ConstraintLayout.m1687b(ConstraintLayout.this);
            C1446e.b bVar = aVar.f15217a;
            C1446e.b bVar2 = aVar.f15218b;
            int i11 = aVar.f15219c;
            int i12 = aVar.f15220d;
            int i13 = this.f1729b + this.f1730c;
            int i14 = this.f1731d;
            View view = (View) c1446e.m7860s();
            int[] iArr = C0314a.f1651a;
            int i15 = iArr[bVar.ordinal()];
            if (i15 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
            } else if (i15 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1733f, i14, -2);
            } else if (i15 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1733f, i14 + c1446e.m7763B(), -1);
            } else if (i15 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1733f, i14, -2);
                boolean z10 = c1446e.f6072w == 1;
                int i16 = aVar.f15226j;
                if (i16 == C3529b.a.f15215l || i16 == C3529b.a.f15216m) {
                    boolean z11 = view.getMeasuredHeight() == c1446e.m7870x();
                    if (aVar.f15226j == C3529b.a.f15216m || !z10 || ((z10 && z11) || (view instanceof C0322e) || c1446e.mo7726n0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c1446e.m7805W(), 1073741824);
                    }
                }
            }
            int i17 = iArr[bVar2.ordinal()];
            if (i17 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else if (i17 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1734g, i13, -2);
            } else if (i17 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1734g, i13 + c1446e.m7801U(), -1);
            } else if (i17 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1734g, i13, -2);
                boolean z12 = c1446e.f6074x == 1;
                int i18 = aVar.f15226j;
                if (i18 == C3529b.a.f15215l || i18 == C3529b.a.f15216m) {
                    boolean z13 = view.getMeasuredWidth() == c1446e.m7805W();
                    if (aVar.f15226j == C3529b.a.f15216m || !z12 || ((z12 && z13) || (view instanceof C0322e) || c1446e.mo7727o0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c1446e.m7870x(), 1073741824);
                    }
                }
            }
            C1447f c1447f = (C1447f) c1446e.m7781K();
            if (c1447f != null && C1452k.m7984b(ConstraintLayout.this.f1635i, Barcode.FORMAT_QR_CODE) && view.getMeasuredWidth() == c1446e.m7805W() && view.getMeasuredWidth() < c1447f.m7805W() && view.getMeasuredHeight() == c1446e.m7870x() && view.getMeasuredHeight() < c1447f.m7870x() && view.getBaseline() == c1446e.m7851p() && !c1446e.m7845m0() && m1713d(c1446e.m7765C(), iMakeMeasureSpec, c1446e.m7805W()) && m1713d(c1446e.m7767D(), iMakeMeasureSpec2, c1446e.m7870x())) {
                aVar.f15221e = c1446e.m7805W();
                aVar.f15222f = c1446e.m7870x();
                aVar.f15223g = c1446e.m7851p();
                return;
            }
            C1446e.b bVar3 = C1446e.b.MATCH_CONSTRAINT;
            boolean z14 = bVar == bVar3;
            boolean z15 = bVar2 == bVar3;
            C1446e.b bVar4 = C1446e.b.MATCH_PARENT;
            boolean z16 = bVar2 == bVar4 || bVar2 == C1446e.b.FIXED;
            boolean z17 = bVar == bVar4 || bVar == C1446e.b.FIXED;
            boolean z18 = z14 && c1446e.f6035d0 > 0.0f;
            boolean z19 = z15 && c1446e.f6035d0 > 0.0f;
            if (view == null) {
                return;
            }
            C0315b c0315b = (C0315b) view.getLayoutParams();
            int i19 = aVar.f15226j;
            if (i19 != C3529b.a.f15215l && i19 != C3529b.a.f15216m && z14 && c1446e.f6072w == 0 && z15 && c1446e.f6074x == 0) {
                i10 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof AbstractC5595f) && (c1446e instanceof C1453l)) {
                    ((AbstractC5595f) view).mo1685t((C1453l) c1446e, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                c1446e.m7806W0(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i20 = c1446e.f6078z;
                iMax = i20 > 0 ? Math.max(i20, measuredWidth) : measuredWidth;
                int i21 = c1446e.f5992A;
                if (i21 > 0) {
                    iMax = Math.min(i21, iMax);
                }
                int i22 = c1446e.f5996C;
                iMax2 = i22 > 0 ? Math.max(i22, measuredHeight) : measuredHeight;
                boolean z20 = z17;
                int i23 = c1446e.f5998D;
                if (i23 > 0) {
                    iMax2 = Math.min(i23, iMax2);
                }
                boolean z21 = z16;
                if (!C1452k.m7984b(ConstraintLayout.this.f1635i, 1)) {
                    if (z18 && z21) {
                        iMax = (int) ((iMax2 * c1446e.f6035d0) + 0.5f);
                    } else if (z19 && z20) {
                        iMax2 = (int) ((iMax / c1446e.f6035d0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    c1446e.m7806W0(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i10 = -1;
            }
            boolean z22 = baseline != i10;
            aVar.f15225i = (iMax == aVar.f15219c && iMax2 == aVar.f15220d) ? false : true;
            if (c0315b.f1691g0) {
                z22 = true;
            }
            if (z22 && baseline != -1 && c1446e.m7851p() != baseline) {
                aVar.f15225i = true;
            }
            aVar.f15221e = iMax;
            aVar.f15222f = iMax2;
            aVar.f15224h = z22;
            aVar.f15223g = baseline;
            ConstraintLayout.m1687b(ConstraintLayout.this);
        }

        /* JADX INFO: renamed from: c */
        public void m1712c(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f1729b = i12;
            this.f1730c = i13;
            this.f1731d = i14;
            this.f1732e = i15;
            this.f1733f = i10;
            this.f1734g = i11;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m1713d(int i10, int i11, int i12) {
            if (i10 == i11) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i12 == size;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$d */
    public interface InterfaceC0317d {
        /* JADX INFO: renamed from: a */
        boolean m1714a(int i10, int i11, int i12, View view, C0315b c0315b);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1627a = new SparseArray<>();
        this.f1628b = new ArrayList<>(4);
        this.f1629c = new C1447f();
        this.f1630d = 0;
        this.f1631e = 0;
        this.f1632f = Integer.MAX_VALUE;
        this.f1633g = Integer.MAX_VALUE;
        this.f1634h = true;
        this.f1635i = 257;
        this.f1636j = null;
        this.f1637k = null;
        this.f1638l = -1;
        this.f1639m = new HashMap<>();
        this.f1640n = -1;
        this.f1641o = -1;
        this.f1642p = -1;
        this.f1643q = -1;
        this.f1644r = 0;
        this.f1645s = 0;
        this.f1646t = new SparseArray<>();
        this.f1647u = new C0316c(this);
        this.f1648v = 0;
        this.f1649w = 0;
        m1690s(attributeSet, 0, 0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C13643e m1687b(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static C5594e getSharedValues() {
        if (f1626y == null) {
            f1626y = new C5594e();
        }
        return f1626y;
    }

    /* JADX INFO: renamed from: s */
    private void m1690s(AttributeSet attributeSet, int i10, int i11) {
        this.f1629c.m7766C0(this);
        this.f1629c.m7900X1(this.f1647u);
        this.f1627a.put(getId(), this);
        this.f1636j = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5593d.f22074V0, i10, i11);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i12 = 0; i12 < indexCount; i12++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i12);
                if (index == C5593d.f22160f1) {
                    this.f1630d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1630d);
                } else if (index == C5593d.f22169g1) {
                    this.f1631e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1631e);
                } else if (index == C5593d.f22142d1) {
                    this.f1632f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1632f);
                } else if (index == C5593d.f22151e1) {
                    this.f1633g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1633g);
                } else if (index == C5593d.f22020O2) {
                    this.f1635i = typedArrayObtainStyledAttributes.getInt(index, this.f1635i);
                } else if (index == C5593d.f21979J1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            mo1704v(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f1637k = null;
                        }
                    }
                } else if (index == C5593d.f22232n1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C0320c c0320c = new C0320c();
                        this.f1636j = c0320c;
                        c0320c.m1767t(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f1636j = null;
                    }
                    this.f1638l = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f1629c.m7901Y1(this.f1635i);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 c2.e$b) = (r2v3 c2.e$b), (r2v0 c2.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: A */
    public void m1691A(C1447f c1447f, int i10, int i11, int i12, int i13) {
        C1446e.b bVar;
        C0316c c0316c = this.f1647u;
        int i14 = c0316c.f1732e;
        int i15 = c0316c.f1731d;
        C1446e.b bVar2 = C1446e.b.FIXED;
        int childCount = getChildCount();
        if (i10 == Integer.MIN_VALUE) {
            bVar = C1446e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f1630d);
            }
        } else if (i10 == 0) {
            bVar = C1446e.b.WRAP_CONTENT;
            i11 = childCount == 0 ? Math.max(0, this.f1630d) : 0;
        } else if (i10 != 1073741824) {
            bVar = bVar2;
        } else {
            i11 = Math.min(this.f1632f - i15, i11);
            bVar = bVar2;
        }
        if (i12 == Integer.MIN_VALUE) {
            bVar2 = C1446e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f1631e);
            }
        } else if (i12 == 0) {
            bVar2 = C1446e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i13 = Math.max(0, this.f1631e);
            } else {
                i13 = 0;
            }
        } else if (i12 != 1073741824) {
            i13 = 0;
        } else {
            i13 = Math.min(this.f1633g - i14, i13);
        }
        if (i11 != c1447f.m7805W() || i13 != c1447f.m7870x()) {
            c1447f.m7893P1();
        }
        c1447f.m7848n1(0);
        c1447f.m7850o1(0);
        c1447f.m7810Y0(this.f1632f - i15);
        c1447f.m7808X0(this.f1633g - i14);
        c1447f.m7816b1(0);
        c1447f.m7814a1(0);
        c1447f.m7794Q0(bVar);
        c1447f.m7843l1(i11);
        c1447f.m7831h1(bVar2);
        c1447f.m7786M0(i13);
        c1447f.m7816b1(this.f1630d - i15);
        c1447f.m7814a1(this.f1631e - i14);
    }

    /* JADX INFO: renamed from: B */
    public final void m1692B(C1446e c1446e, C0315b c0315b, SparseArray<C1446e> sparseArray, int i10, C1445d.a aVar) {
        View view = this.f1627a.get(i10);
        C1446e c1446e2 = sparseArray.get(i10);
        if (c1446e2 == null || view == null || !(view.getLayoutParams() instanceof C0315b)) {
            return;
        }
        c0315b.f1691g0 = true;
        C1445d.a aVar2 = C1445d.a.BASELINE;
        if (aVar == aVar2) {
            C0315b c0315b2 = (C0315b) view.getLayoutParams();
            c0315b2.f1691g0 = true;
            c0315b2.f1721v0.m7784L0(true);
        }
        c1446e.mo7849o(aVar2).m7740b(c1446e2.mo7849o(aVar), c0315b.f1655D, c0315b.f1654C, true);
        c1446e.m7784L0(true);
        c1446e.mo7849o(C1445d.a.TOP).m7755q();
        c1446e.mo7849o(C1445d.a.BOTTOM).m7755q();
    }

    /* JADX INFO: renamed from: C */
    public final boolean m1693C() {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            if (getChildAt(i10).isLayoutRequested()) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            m1707y();
        }
        return z10;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0315b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<AbstractC0319b> arrayList = this.f1628b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i10 = 0; i10 < size; i10++) {
                this.f1628b.get(i10).m1733q(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i12 = Integer.parseInt(strArrSplit[0]);
                        int i13 = Integer.parseInt(strArrSplit[1]);
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = (int) ((i12 / 1080.0f) * width);
                        int i16 = (int) ((i13 / 1920.0f) * height);
                        int i17 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f10 = i15;
                        float f11 = i16;
                        float f12 = i15 + ((int) ((i14 / 1080.0f) * width));
                        canvas.drawLine(f10, f11, f12, f11, paint);
                        float f13 = i16 + i17;
                        canvas.drawLine(f12, f11, f12, f13, paint);
                        canvas.drawLine(f12, f13, f10, f13, paint);
                        canvas.drawLine(f10, f13, f10, f11, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f10, f11, f12, f13, paint);
                        canvas.drawLine(f10, f13, f12, f11, paint);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX INFO: renamed from: e */
    public void m1694e(boolean z10, View view, C1446e c1446e, C0315b c0315b, SparseArray<C1446e> sparseArray) {
        C1446e c1446e2;
        C1446e c1446e3;
        C1446e c1446e4;
        C1446e c1446e5;
        C0315b c0315b2;
        C1446e c1446e6;
        float f10;
        int i10;
        c0315b.m1709a();
        c0315b.f1723w0 = false;
        c1446e.m7840k1(view.getVisibility());
        if (c0315b.f1697j0) {
            c1446e.m7802U0(true);
            c1446e.m7840k1(8);
        }
        c1446e.m7766C0(view);
        if (view instanceof AbstractC0319b) {
            ((AbstractC0319b) view).mo1684n(c1446e, this.f1629c.m7895R1());
        }
        if (c0315b.f1693h0) {
            C1449h c1449h = (C1449h) c1446e;
            int i11 = c0315b.f1715s0;
            int i12 = c0315b.f1717t0;
            float f11 = c0315b.f1719u0;
            if (f11 != -1.0f) {
                c1449h.m7968A1(f11);
                return;
            } else if (i11 != -1) {
                c1449h.m7976y1(i11);
                return;
            } else {
                if (i12 != -1) {
                    c1449h.m7977z1(i12);
                    return;
                }
                return;
            }
        }
        int i13 = c0315b.f1701l0;
        int i14 = c0315b.f1703m0;
        int i15 = c0315b.f1705n0;
        int i16 = c0315b.f1707o0;
        int i17 = c0315b.f1709p0;
        int i18 = c0315b.f1711q0;
        float f12 = c0315b.f1713r0;
        int i19 = c0315b.f1708p;
        if (i19 != -1) {
            C1446e c1446e7 = sparseArray.get(i19);
            if (c1446e7 != null) {
                c1446e.m7841l(c1446e7, c0315b.f1712r, c0315b.f1710q);
            }
            c1446e6 = c1446e;
            c0315b2 = c0315b;
        } else {
            if (i13 != -1) {
                C1446e c1446e8 = sparseArray.get(i13);
                if (c1446e8 != null) {
                    C1445d.a aVar = C1445d.a.LEFT;
                    c1446e.m7823e0(aVar, c1446e8, aVar, ((ViewGroup.MarginLayoutParams) c0315b).leftMargin, i17);
                }
            } else if (i14 != -1 && (c1446e2 = sparseArray.get(i14)) != null) {
                c1446e.m7823e0(C1445d.a.LEFT, c1446e2, C1445d.a.RIGHT, ((ViewGroup.MarginLayoutParams) c0315b).leftMargin, i17);
            }
            if (i15 != -1) {
                C1446e c1446e9 = sparseArray.get(i15);
                if (c1446e9 != null) {
                    c1446e.m7823e0(C1445d.a.RIGHT, c1446e9, C1445d.a.LEFT, ((ViewGroup.MarginLayoutParams) c0315b).rightMargin, i18);
                }
            } else if (i16 != -1 && (c1446e3 = sparseArray.get(i16)) != null) {
                C1445d.a aVar2 = C1445d.a.RIGHT;
                c1446e.m7823e0(aVar2, c1446e3, aVar2, ((ViewGroup.MarginLayoutParams) c0315b).rightMargin, i18);
            }
            int i20 = c0315b.f1694i;
            if (i20 != -1) {
                C1446e c1446e10 = sparseArray.get(i20);
                if (c1446e10 != null) {
                    C1445d.a aVar3 = C1445d.a.TOP;
                    c1446e.m7823e0(aVar3, c1446e10, aVar3, ((ViewGroup.MarginLayoutParams) c0315b).topMargin, c0315b.f1724x);
                }
            } else {
                int i21 = c0315b.f1696j;
                if (i21 != -1 && (c1446e4 = sparseArray.get(i21)) != null) {
                    c1446e.m7823e0(C1445d.a.TOP, c1446e4, C1445d.a.BOTTOM, ((ViewGroup.MarginLayoutParams) c0315b).topMargin, c0315b.f1724x);
                }
            }
            int i22 = c0315b.f1698k;
            if (i22 != -1) {
                C1446e c1446e11 = sparseArray.get(i22);
                if (c1446e11 != null) {
                    c1446e.m7823e0(C1445d.a.BOTTOM, c1446e11, C1445d.a.TOP, ((ViewGroup.MarginLayoutParams) c0315b).bottomMargin, c0315b.f1726z);
                }
            } else {
                int i23 = c0315b.f1700l;
                if (i23 != -1 && (c1446e5 = sparseArray.get(i23)) != null) {
                    C1445d.a aVar4 = C1445d.a.BOTTOM;
                    c1446e.m7823e0(aVar4, c1446e5, aVar4, ((ViewGroup.MarginLayoutParams) c0315b).bottomMargin, c0315b.f1726z);
                }
            }
            int i24 = c0315b.f1702m;
            if (i24 != -1) {
                c0315b2 = c0315b;
                m1692B(c1446e, c0315b2, sparseArray, i24, C1445d.a.BASELINE);
            } else {
                c0315b2 = c0315b;
                int i25 = c0315b2.f1704n;
                if (i25 != -1) {
                    m1692B(c1446e, c0315b2, sparseArray, i25, C1445d.a.TOP);
                } else {
                    int i26 = c0315b2.f1706o;
                    if (i26 != -1) {
                        m1692B(c1446e, c0315b2, sparseArray, i26, C1445d.a.BOTTOM);
                        c1446e6 = c1446e;
                    }
                    if (f12 >= 0.0f) {
                        c1446e6.m7788N0(f12);
                    }
                    f10 = c0315b2.f1659H;
                    if (f10 >= 0.0f) {
                        c1446e6.m7824e1(f10);
                    }
                }
            }
            c1446e6 = c1446e;
            if (f12 >= 0.0f) {
                c1446e6.m7788N0(f12);
            }
            f10 = c0315b2.f1659H;
            if (f10 >= 0.0f) {
                c1446e6.m7824e1(f10);
            }
        }
        if (z10 && ((i10 = c0315b2.f1675X) != -1 || c0315b2.f1676Y != -1)) {
            c1446e6.m7818c1(i10, c0315b2.f1676Y);
        }
        if (c0315b2.f1687e0) {
            c1446e6.m7794Q0(C1446e.b.FIXED);
            c1446e6.m7843l1(((ViewGroup.MarginLayoutParams) c0315b2).width);
            if (((ViewGroup.MarginLayoutParams) c0315b2).width == -2) {
                c1446e6.m7794Q0(C1446e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c0315b2).width == -1) {
            if (c0315b2.f1679a0) {
                c1446e6.m7794Q0(C1446e.b.MATCH_CONSTRAINT);
            } else {
                c1446e6.m7794Q0(C1446e.b.MATCH_PARENT);
            }
            c1446e6.mo7849o(C1445d.a.LEFT).f5978g = ((ViewGroup.MarginLayoutParams) c0315b2).leftMargin;
            c1446e6.mo7849o(C1445d.a.RIGHT).f5978g = ((ViewGroup.MarginLayoutParams) c0315b2).rightMargin;
        } else {
            c1446e6.m7794Q0(C1446e.b.MATCH_CONSTRAINT);
            c1446e6.m7843l1(0);
        }
        if (c0315b2.f1689f0) {
            c1446e6.m7831h1(C1446e.b.FIXED);
            c1446e6.m7786M0(((ViewGroup.MarginLayoutParams) c0315b2).height);
            if (((ViewGroup.MarginLayoutParams) c0315b2).height == -2) {
                c1446e6.m7831h1(C1446e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c0315b2).height == -1) {
            if (c0315b2.f1681b0) {
                c1446e6.m7831h1(C1446e.b.MATCH_CONSTRAINT);
            } else {
                c1446e6.m7831h1(C1446e.b.MATCH_PARENT);
            }
            c1446e6.mo7849o(C1445d.a.TOP).f5978g = ((ViewGroup.MarginLayoutParams) c0315b2).topMargin;
            c1446e6.mo7849o(C1445d.a.BOTTOM).f5978g = ((ViewGroup.MarginLayoutParams) c0315b2).bottomMargin;
        } else {
            c1446e6.m7831h1(C1446e.b.MATCH_CONSTRAINT);
            c1446e6.m7786M0(0);
        }
        c1446e6.m7770E0(c0315b2.f1660I);
        c1446e6.m7798S0(c0315b2.f1663L);
        c1446e6.m7837j1(c0315b2.f1664M);
        c1446e6.m7790O0(c0315b2.f1665N);
        c1446e6.m7827f1(c0315b2.f1666O);
        c1446e6.m7846m1(c0315b2.f1685d0);
        c1446e6.m7796R0(c0315b2.f1667P, c0315b2.f1669R, c0315b2.f1671T, c0315b2.f1673V);
        c1446e6.m7834i1(c0315b2.f1668Q, c0315b2.f1670S, c0315b2.f1672U, c0315b2.f1674W);
    }

    /* JADX INFO: renamed from: f */
    public boolean m1695f(int i10, int i11) {
        if (this.f1650x == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        ArrayList<InterfaceC0317d> arrayList = this.f1650x;
        int size3 = arrayList.size();
        boolean zM1714a = false;
        int i12 = 0;
        while (i12 < size3) {
            int i13 = i12 + 1;
            InterfaceC0317d interfaceC0317d = arrayList.get(i12);
            ArrayList<C1446e> arrayListM8007s1 = this.f1629c.m8007s1();
            int size4 = arrayListM8007s1.size();
            for (int i14 = 0; i14 < size4; i14++) {
                View view = (View) arrayListM8007s1.get(i14).m7860s();
                zM1714a |= interfaceC0317d.m1714a(size, size2, view.getId(), view, (C0315b) view.getLayoutParams());
            }
            i12 = i13;
        }
        return zM1714a;
    }

    @Override // android.view.View
    public void forceLayout() {
        m1703u();
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C0315b generateDefaultLayoutParams() {
        return new C0315b(-2, -2);
    }

    public int getMaxHeight() {
        return this.f1633g;
    }

    public int getMaxWidth() {
        return this.f1632f;
    }

    public int getMinHeight() {
        return this.f1631e;
    }

    public int getMinWidth() {
        return this.f1630d;
    }

    public int getOptimizationLevel() {
        return this.f1629c.m7889L1();
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        if (this.f1629c.f6056o == null) {
            int id3 = getId();
            if (id3 != -1) {
                this.f1629c.f6056o = getContext().getResources().getResourceEntryName(id3);
            } else {
                this.f1629c.f6056o = "parent";
            }
        }
        if (this.f1629c.m7862t() == null) {
            C1447f c1447f = this.f1629c;
            c1447f.m7768D0(c1447f.f6056o);
            Log.v("ConstraintLayout", " setDebugName " + this.f1629c.m7862t());
        }
        ArrayList<C1446e> arrayListM8007s1 = this.f1629c.m8007s1();
        int size = arrayListM8007s1.size();
        int i10 = 0;
        while (i10 < size) {
            C1446e c1446e = arrayListM8007s1.get(i10);
            i10++;
            C1446e c1446e2 = c1446e;
            View view = (View) c1446e2.m7860s();
            if (view != null) {
                if (c1446e2.f6056o == null && (id2 = view.getId()) != -1) {
                    c1446e2.f6056o = getContext().getResources().getResourceEntryName(id2);
                }
                if (c1446e2.m7862t() == null) {
                    c1446e2.m7768D0(c1446e2.f6056o);
                    Log.v("ConstraintLayout", " setDebugName " + c1446e2.m7862t());
                }
            }
        }
        this.f1629c.mo7789O(sb2);
        return sb2.toString();
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public C0315b generateLayoutParams(AttributeSet attributeSet) {
        return new C0315b(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: l */
    public Object m1698l(int i10, Object obj) {
        if (i10 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f1639m;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f1639m.get(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            C0315b c0315b = (C0315b) childAt.getLayoutParams();
            C1446e c1446e = c0315b.f1721v0;
            if ((childAt.getVisibility() != 8 || c0315b.f1693h0 || c0315b.f1695i0 || c0315b.f1699k0 || zIsInEditMode) && !c0315b.f1697j0) {
                int iM7807X = c1446e.m7807X();
                int iM7809Y = c1446e.m7809Y();
                int iM7805W = c1446e.m7805W() + iM7807X;
                int iM7870x = c1446e.m7870x() + iM7809Y;
                childAt.layout(iM7807X, iM7809Y, iM7805W, iM7870x);
                if ((childAt instanceof C0322e) && (content = ((C0322e) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iM7807X, iM7809Y, iM7805W, iM7870x);
                }
            }
        }
        int size = this.f1628b.size();
        if (size > 0) {
            for (int i15 = 0; i15 < size; i15++) {
                this.f1628b.get(i15).m1731o(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        boolean zM1695f = this.f1634h | m1695f(i10, i11);
        this.f1634h = zM1695f;
        if (!zM1695f) {
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                if (getChildAt(i12).isLayoutRequested()) {
                    this.f1634h = true;
                    break;
                }
            }
        }
        this.f1648v = i10;
        this.f1649w = i11;
        this.f1629c.m7903a2(m1702t());
        if (this.f1634h) {
            this.f1634h = false;
            if (m1693C()) {
                this.f1629c.m7905c2();
            }
        }
        this.f1629c.m7887J1(null);
        m1706x(this.f1629c, this.f1635i, i10, i11);
        m1705w(i10, i11, this.f1629c.m7805W(), this.f1629c.m7870x(), this.f1629c.m7896S1(), this.f1629c.m7894Q1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C1446e c1446eM1701r = m1701r(view);
        if ((view instanceof Guideline) && !(c1446eM1701r instanceof C1449h)) {
            C0315b c0315b = (C0315b) view.getLayoutParams();
            C1449h c1449h = new C1449h();
            c0315b.f1721v0 = c1449h;
            c0315b.f1693h0 = true;
            c1449h.m7969B1(c0315b.f1677Z);
        }
        if (view instanceof AbstractC0319b) {
            AbstractC0319b abstractC0319b = (AbstractC0319b) view;
            abstractC0319b.m1735s();
            ((C0315b) view.getLayoutParams()).f1695i0 = true;
            if (!this.f1628b.contains(abstractC0319b)) {
                this.f1628b.add(abstractC0319b);
            }
        }
        this.f1627a.put(view.getId(), view);
        this.f1634h = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f1627a.remove(view.getId());
        this.f1629c.m8008u1(m1701r(view));
        this.f1628b.remove(view);
        this.f1634h = true;
    }

    /* JADX INFO: renamed from: p */
    public final C1446e m1699p(int i10) {
        if (i10 == 0) {
            return this.f1629c;
        }
        View viewFindViewById = this.f1627a.get(i10);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i10)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f1629c;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((C0315b) viewFindViewById.getLayoutParams()).f1721v0;
    }

    /* JADX INFO: renamed from: q */
    public View m1700q(int i10) {
        return this.f1627a.get(i10);
    }

    /* JADX INFO: renamed from: r */
    public final C1446e m1701r(View view) {
        if (view == this) {
            return this.f1629c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C0315b) {
            return ((C0315b) view.getLayoutParams()).f1721v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C0315b) {
            return ((C0315b) view.getLayoutParams()).f1721v0;
        }
        return null;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m1703u();
        super.requestLayout();
    }

    public void setConstraintSet(C0320c c0320c) {
        this.f1636j = c0320c;
    }

    @Override // android.view.View
    public void setId(int i10) {
        this.f1627a.remove(getId());
        super.setId(i10);
        this.f1627a.put(getId(), this);
    }

    public void setMaxHeight(int i10) {
        if (i10 == this.f1633g) {
            return;
        }
        this.f1633g = i10;
        requestLayout();
    }

    public void setMaxWidth(int i10) {
        if (i10 == this.f1632f) {
            return;
        }
        this.f1632f = i10;
        requestLayout();
    }

    public void setMinHeight(int i10) {
        if (i10 == this.f1631e) {
            return;
        }
        this.f1631e = i10;
        requestLayout();
    }

    public void setMinWidth(int i10) {
        if (i10 == this.f1630d) {
            return;
        }
        this.f1630d = i10;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC5591b abstractC5591b) {
        C5590a c5590a = this.f1637k;
        if (c5590a != null) {
            c5590a.m25498c(abstractC5591b);
        }
    }

    public void setOptimizationLevel(int i10) {
        this.f1635i = i10;
        this.f1629c.m7901Y1(i10);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    public boolean m1702t() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    /* JADX INFO: renamed from: u */
    public final void m1703u() {
        this.f1634h = true;
        this.f1640n = -1;
        this.f1641o = -1;
        this.f1642p = -1;
        this.f1643q = -1;
        this.f1644r = 0;
        this.f1645s = 0;
    }

    /* JADX INFO: renamed from: v */
    public void mo1704v(int i10) {
        this.f1637k = new C5590a(getContext(), this, i10);
    }

    /* JADX INFO: renamed from: w */
    public void m1705w(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        C0316c c0316c = this.f1647u;
        int i14 = c0316c.f1732e;
        int iResolveSizeAndState = View.resolveSizeAndState(i12 + c0316c.f1731d, i10, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i13 + i14, i11, 0) & 16777215;
        int iMin = Math.min(this.f1632f, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f1633g, iResolveSizeAndState2);
        if (z10) {
            iMin |= 16777216;
        }
        if (z11) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f1640n = iMin;
        this.f1641o = iMin2;
    }

    /* JADX INFO: renamed from: x */
    public void m1706x(C1447f c1447f, int i10, int i11, int i12) {
        int i13;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i14 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.f1647u.m1712c(i11, i12, iMax, iMax2, paddingWidth, i14);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (m1702t()) {
                i13 = iMax4;
            }
            int i15 = size - paddingWidth;
            int i16 = size2 - i14;
            m1691A(c1447f, mode, i15, mode2, i16);
            c1447f.m7897T1(i10, mode, i15, mode2, i16, this.f1640n, this.f1641o, i13, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i13 = iMax3;
        int i17 = size - paddingWidth;
        int i18 = size2 - i14;
        m1691A(c1447f, mode, i17, mode2, i18);
        c1447f.m7897T1(i10, mode, i17, mode2, i18, this.f1640n, this.f1641o, i13, iMax);
    }

    /* JADX INFO: renamed from: y */
    public final void m1707y() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            C1446e c1446eM1701r = m1701r(getChildAt(i10));
            if (c1446eM1701r != null) {
                c1446eM1701r.mo7863t0();
            }
        }
        if (zIsInEditMode) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    m1708z(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    m1699p(childAt.getId()).m7768D0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f1638l != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getId() == this.f1638l && (childAt2 instanceof C0321d)) {
                    this.f1636j = ((C0321d) childAt2).getConstraintSet();
                }
            }
        }
        C0320c c0320c = this.f1636j;
        if (c0320c != null) {
            c0320c.m1751d(this, true);
        }
        this.f1629c.m8009v1();
        int size = this.f1628b.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                this.f1628b.get(i13).m1734r(this);
            }
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            if (childAt3 instanceof C0322e) {
                ((C0322e) childAt3).m1793b(this);
            }
        }
        this.f1646t.clear();
        this.f1646t.put(0, this.f1629c);
        this.f1646t.put(getId(), this.f1629c);
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt4 = getChildAt(i15);
            this.f1646t.put(childAt4.getId(), m1701r(childAt4));
        }
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt5 = getChildAt(i16);
            C1446e c1446eM1701r2 = m1701r(childAt5);
            if (c1446eM1701r2 != null) {
                C0315b c0315b = (C0315b) childAt5.getLayoutParams();
                this.f1629c.m8006a(c1446eM1701r2);
                m1694e(zIsInEditMode, childAt5, c1446eM1701r2, c0315b, this.f1646t);
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m1708z(int i10, Object obj, Object obj2) {
        if (i10 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f1639m == null) {
                this.f1639m = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f1639m.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C0315b(layoutParams);
    }

    public ConstraintLayout(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1627a = new SparseArray<>();
        this.f1628b = new ArrayList<>(4);
        this.f1629c = new C1447f();
        this.f1630d = 0;
        this.f1631e = 0;
        this.f1632f = Integer.MAX_VALUE;
        this.f1633g = Integer.MAX_VALUE;
        this.f1634h = true;
        this.f1635i = 257;
        this.f1636j = null;
        this.f1637k = null;
        this.f1638l = -1;
        this.f1639m = new HashMap<>();
        this.f1640n = -1;
        this.f1641o = -1;
        this.f1642p = -1;
        this.f1643q = -1;
        this.f1644r = 0;
        this.f1645s = 0;
        this.f1646t = new SparseArray<>();
        this.f1647u = new C0316c(this);
        this.f1648v = 0;
        this.f1649w = 0;
        m1690s(attributeSet, i10, 0);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    public static class C0315b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A */
        public int f1652A;

        /* JADX INFO: renamed from: B */
        public int f1653B;

        /* JADX INFO: renamed from: C */
        public int f1654C;

        /* JADX INFO: renamed from: D */
        public int f1655D;

        /* JADX INFO: renamed from: E */
        public boolean f1656E;

        /* JADX INFO: renamed from: F */
        public boolean f1657F;

        /* JADX INFO: renamed from: G */
        public float f1658G;

        /* JADX INFO: renamed from: H */
        public float f1659H;

        /* JADX INFO: renamed from: I */
        public String f1660I;

        /* JADX INFO: renamed from: J */
        public float f1661J;

        /* JADX INFO: renamed from: K */
        public int f1662K;

        /* JADX INFO: renamed from: L */
        public float f1663L;

        /* JADX INFO: renamed from: M */
        public float f1664M;

        /* JADX INFO: renamed from: N */
        public int f1665N;

        /* JADX INFO: renamed from: O */
        public int f1666O;

        /* JADX INFO: renamed from: P */
        public int f1667P;

        /* JADX INFO: renamed from: Q */
        public int f1668Q;

        /* JADX INFO: renamed from: R */
        public int f1669R;

        /* JADX INFO: renamed from: S */
        public int f1670S;

        /* JADX INFO: renamed from: T */
        public int f1671T;

        /* JADX INFO: renamed from: U */
        public int f1672U;

        /* JADX INFO: renamed from: V */
        public float f1673V;

        /* JADX INFO: renamed from: W */
        public float f1674W;

        /* JADX INFO: renamed from: X */
        public int f1675X;

        /* JADX INFO: renamed from: Y */
        public int f1676Y;

        /* JADX INFO: renamed from: Z */
        public int f1677Z;

        /* JADX INFO: renamed from: a */
        public int f1678a;

        /* JADX INFO: renamed from: a0 */
        public boolean f1679a0;

        /* JADX INFO: renamed from: b */
        public int f1680b;

        /* JADX INFO: renamed from: b0 */
        public boolean f1681b0;

        /* JADX INFO: renamed from: c */
        public float f1682c;

        /* JADX INFO: renamed from: c0 */
        public String f1683c0;

        /* JADX INFO: renamed from: d */
        public boolean f1684d;

        /* JADX INFO: renamed from: d0 */
        public int f1685d0;

        /* JADX INFO: renamed from: e */
        public int f1686e;

        /* JADX INFO: renamed from: e0 */
        public boolean f1687e0;

        /* JADX INFO: renamed from: f */
        public int f1688f;

        /* JADX INFO: renamed from: f0 */
        public boolean f1689f0;

        /* JADX INFO: renamed from: g */
        public int f1690g;

        /* JADX INFO: renamed from: g0 */
        public boolean f1691g0;

        /* JADX INFO: renamed from: h */
        public int f1692h;

        /* JADX INFO: renamed from: h0 */
        public boolean f1693h0;

        /* JADX INFO: renamed from: i */
        public int f1694i;

        /* JADX INFO: renamed from: i0 */
        public boolean f1695i0;

        /* JADX INFO: renamed from: j */
        public int f1696j;

        /* JADX INFO: renamed from: j0 */
        public boolean f1697j0;

        /* JADX INFO: renamed from: k */
        public int f1698k;

        /* JADX INFO: renamed from: k0 */
        public boolean f1699k0;

        /* JADX INFO: renamed from: l */
        public int f1700l;

        /* JADX INFO: renamed from: l0 */
        public int f1701l0;

        /* JADX INFO: renamed from: m */
        public int f1702m;

        /* JADX INFO: renamed from: m0 */
        public int f1703m0;

        /* JADX INFO: renamed from: n */
        public int f1704n;

        /* JADX INFO: renamed from: n0 */
        public int f1705n0;

        /* JADX INFO: renamed from: o */
        public int f1706o;

        /* JADX INFO: renamed from: o0 */
        public int f1707o0;

        /* JADX INFO: renamed from: p */
        public int f1708p;

        /* JADX INFO: renamed from: p0 */
        public int f1709p0;

        /* JADX INFO: renamed from: q */
        public int f1710q;

        /* JADX INFO: renamed from: q0 */
        public int f1711q0;

        /* JADX INFO: renamed from: r */
        public float f1712r;

        /* JADX INFO: renamed from: r0 */
        public float f1713r0;

        /* JADX INFO: renamed from: s */
        public int f1714s;

        /* JADX INFO: renamed from: s0 */
        public int f1715s0;

        /* JADX INFO: renamed from: t */
        public int f1716t;

        /* JADX INFO: renamed from: t0 */
        public int f1717t0;

        /* JADX INFO: renamed from: u */
        public int f1718u;

        /* JADX INFO: renamed from: u0 */
        public float f1719u0;

        /* JADX INFO: renamed from: v */
        public int f1720v;

        /* JADX INFO: renamed from: v0 */
        public C1446e f1721v0;

        /* JADX INFO: renamed from: w */
        public int f1722w;

        /* JADX INFO: renamed from: w0 */
        public boolean f1723w0;

        /* JADX INFO: renamed from: x */
        public int f1724x;

        /* JADX INFO: renamed from: y */
        public int f1725y;

        /* JADX INFO: renamed from: z */
        public int f1726z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public static final SparseIntArray f1727a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f1727a = sparseIntArray;
                sparseIntArray.append(C5593d.f22332z2, 64);
                sparseIntArray.append(C5593d.f22134c2, 65);
                sparseIntArray.append(C5593d.f22215l2, 8);
                sparseIntArray.append(C5593d.f22224m2, 9);
                sparseIntArray.append(C5593d.f22242o2, 10);
                sparseIntArray.append(C5593d.f22251p2, 11);
                sparseIntArray.append(C5593d.f22300v2, 12);
                sparseIntArray.append(C5593d.f22292u2, 13);
                sparseIntArray.append(C5593d.f22051S1, 14);
                sparseIntArray.append(C5593d.f22043R1, 15);
                sparseIntArray.append(C5593d.f22011N1, 16);
                sparseIntArray.append(C5593d.f22027P1, 52);
                sparseIntArray.append(C5593d.f22019O1, 53);
                sparseIntArray.append(C5593d.f22059T1, 2);
                sparseIntArray.append(C5593d.f22075V1, 3);
                sparseIntArray.append(C5593d.f22067U1, 4);
                sparseIntArray.append(C5593d.f21940E2, 49);
                sparseIntArray.append(C5593d.f21948F2, 50);
                sparseIntArray.append(C5593d.f22107Z1, 5);
                sparseIntArray.append(C5593d.f22116a2, 6);
                sparseIntArray.append(C5593d.f22125b2, 7);
                sparseIntArray.append(C5593d.f21971I1, 67);
                sparseIntArray.append(C5593d.f22082W0, 1);
                sparseIntArray.append(C5593d.f22260q2, 17);
                sparseIntArray.append(C5593d.f22268r2, 18);
                sparseIntArray.append(C5593d.f22099Y1, 19);
                sparseIntArray.append(C5593d.f22091X1, 20);
                sparseIntArray.append(C5593d.f21980J2, 21);
                sparseIntArray.append(C5593d.f22004M2, 22);
                sparseIntArray.append(C5593d.f21988K2, 23);
                sparseIntArray.append(C5593d.f21964H2, 24);
                sparseIntArray.append(C5593d.f21996L2, 25);
                sparseIntArray.append(C5593d.f21972I2, 26);
                sparseIntArray.append(C5593d.f21956G2, 55);
                sparseIntArray.append(C5593d.f22012N2, 54);
                sparseIntArray.append(C5593d.f22179h2, 29);
                sparseIntArray.append(C5593d.f22308w2, 30);
                sparseIntArray.append(C5593d.f22083W1, 44);
                sparseIntArray.append(C5593d.f22197j2, 45);
                sparseIntArray.append(C5593d.f22324y2, 46);
                sparseIntArray.append(C5593d.f22188i2, 47);
                sparseIntArray.append(C5593d.f22316x2, 48);
                sparseIntArray.append(C5593d.f21995L1, 27);
                sparseIntArray.append(C5593d.f21987K1, 28);
                sparseIntArray.append(C5593d.f21908A2, 31);
                sparseIntArray.append(C5593d.f22143d2, 32);
                sparseIntArray.append(C5593d.f21924C2, 33);
                sparseIntArray.append(C5593d.f21916B2, 34);
                sparseIntArray.append(C5593d.f21932D2, 35);
                sparseIntArray.append(C5593d.f22161f2, 36);
                sparseIntArray.append(C5593d.f22152e2, 37);
                sparseIntArray.append(C5593d.f22170g2, 38);
                sparseIntArray.append(C5593d.f22206k2, 39);
                sparseIntArray.append(C5593d.f22284t2, 40);
                sparseIntArray.append(C5593d.f22233n2, 41);
                sparseIntArray.append(C5593d.f22035Q1, 42);
                sparseIntArray.append(C5593d.f22003M1, 43);
                sparseIntArray.append(C5593d.f22276s2, 51);
                sparseIntArray.append(C5593d.f22028P2, 66);
            }
        }

        @SuppressLint({"ClassVerificationFailure"})
        public C0315b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1678a = -1;
            this.f1680b = -1;
            this.f1682c = -1.0f;
            this.f1684d = true;
            this.f1686e = -1;
            this.f1688f = -1;
            this.f1690g = -1;
            this.f1692h = -1;
            this.f1694i = -1;
            this.f1696j = -1;
            this.f1698k = -1;
            this.f1700l = -1;
            this.f1702m = -1;
            this.f1704n = -1;
            this.f1706o = -1;
            this.f1708p = -1;
            this.f1710q = 0;
            this.f1712r = 0.0f;
            this.f1714s = -1;
            this.f1716t = -1;
            this.f1718u = -1;
            this.f1720v = -1;
            this.f1722w = Integer.MIN_VALUE;
            this.f1724x = Integer.MIN_VALUE;
            this.f1725y = Integer.MIN_VALUE;
            this.f1726z = Integer.MIN_VALUE;
            this.f1652A = Integer.MIN_VALUE;
            this.f1653B = Integer.MIN_VALUE;
            this.f1654C = Integer.MIN_VALUE;
            this.f1655D = 0;
            this.f1656E = true;
            this.f1657F = true;
            this.f1658G = 0.5f;
            this.f1659H = 0.5f;
            this.f1660I = null;
            this.f1661J = 0.0f;
            this.f1662K = 1;
            this.f1663L = -1.0f;
            this.f1664M = -1.0f;
            this.f1665N = 0;
            this.f1666O = 0;
            this.f1667P = 0;
            this.f1668Q = 0;
            this.f1669R = 0;
            this.f1670S = 0;
            this.f1671T = 0;
            this.f1672U = 0;
            this.f1673V = 1.0f;
            this.f1674W = 1.0f;
            this.f1675X = -1;
            this.f1676Y = -1;
            this.f1677Z = -1;
            this.f1679a0 = false;
            this.f1681b0 = false;
            this.f1683c0 = null;
            this.f1685d0 = 0;
            this.f1687e0 = true;
            this.f1689f0 = true;
            this.f1691g0 = false;
            this.f1693h0 = false;
            this.f1695i0 = false;
            this.f1697j0 = false;
            this.f1699k0 = false;
            this.f1701l0 = -1;
            this.f1703m0 = -1;
            this.f1705n0 = -1;
            this.f1707o0 = -1;
            this.f1709p0 = Integer.MIN_VALUE;
            this.f1711q0 = Integer.MIN_VALUE;
            this.f1713r0 = 0.5f;
            this.f1721v0 = new C1446e();
            this.f1723w0 = false;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof C0315b) {
                C0315b c0315b = (C0315b) layoutParams;
                this.f1678a = c0315b.f1678a;
                this.f1680b = c0315b.f1680b;
                this.f1682c = c0315b.f1682c;
                this.f1684d = c0315b.f1684d;
                this.f1686e = c0315b.f1686e;
                this.f1688f = c0315b.f1688f;
                this.f1690g = c0315b.f1690g;
                this.f1692h = c0315b.f1692h;
                this.f1694i = c0315b.f1694i;
                this.f1696j = c0315b.f1696j;
                this.f1698k = c0315b.f1698k;
                this.f1700l = c0315b.f1700l;
                this.f1702m = c0315b.f1702m;
                this.f1704n = c0315b.f1704n;
                this.f1706o = c0315b.f1706o;
                this.f1708p = c0315b.f1708p;
                this.f1710q = c0315b.f1710q;
                this.f1712r = c0315b.f1712r;
                this.f1714s = c0315b.f1714s;
                this.f1716t = c0315b.f1716t;
                this.f1718u = c0315b.f1718u;
                this.f1720v = c0315b.f1720v;
                this.f1722w = c0315b.f1722w;
                this.f1724x = c0315b.f1724x;
                this.f1725y = c0315b.f1725y;
                this.f1726z = c0315b.f1726z;
                this.f1652A = c0315b.f1652A;
                this.f1653B = c0315b.f1653B;
                this.f1654C = c0315b.f1654C;
                this.f1655D = c0315b.f1655D;
                this.f1658G = c0315b.f1658G;
                this.f1659H = c0315b.f1659H;
                this.f1660I = c0315b.f1660I;
                this.f1661J = c0315b.f1661J;
                this.f1662K = c0315b.f1662K;
                this.f1663L = c0315b.f1663L;
                this.f1664M = c0315b.f1664M;
                this.f1665N = c0315b.f1665N;
                this.f1666O = c0315b.f1666O;
                this.f1679a0 = c0315b.f1679a0;
                this.f1681b0 = c0315b.f1681b0;
                this.f1667P = c0315b.f1667P;
                this.f1668Q = c0315b.f1668Q;
                this.f1669R = c0315b.f1669R;
                this.f1671T = c0315b.f1671T;
                this.f1670S = c0315b.f1670S;
                this.f1672U = c0315b.f1672U;
                this.f1673V = c0315b.f1673V;
                this.f1674W = c0315b.f1674W;
                this.f1675X = c0315b.f1675X;
                this.f1676Y = c0315b.f1676Y;
                this.f1677Z = c0315b.f1677Z;
                this.f1687e0 = c0315b.f1687e0;
                this.f1689f0 = c0315b.f1689f0;
                this.f1691g0 = c0315b.f1691g0;
                this.f1693h0 = c0315b.f1693h0;
                this.f1701l0 = c0315b.f1701l0;
                this.f1703m0 = c0315b.f1703m0;
                this.f1705n0 = c0315b.f1705n0;
                this.f1707o0 = c0315b.f1707o0;
                this.f1709p0 = c0315b.f1709p0;
                this.f1711q0 = c0315b.f1711q0;
                this.f1713r0 = c0315b.f1713r0;
                this.f1683c0 = c0315b.f1683c0;
                this.f1685d0 = c0315b.f1685d0;
                this.f1721v0 = c0315b.f1721v0;
                this.f1656E = c0315b.f1656E;
                this.f1657F = c0315b.f1657F;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m1709a() {
            this.f1693h0 = false;
            this.f1687e0 = true;
            this.f1689f0 = true;
            int i10 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i10 == -2 && this.f1679a0) {
                this.f1687e0 = false;
                if (this.f1667P == 0) {
                    this.f1667P = 1;
                }
            }
            int i11 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i11 == -2 && this.f1681b0) {
                this.f1689f0 = false;
                if (this.f1668Q == 0) {
                    this.f1668Q = 1;
                }
            }
            if (i10 == 0 || i10 == -1) {
                this.f1687e0 = false;
                if (i10 == 0 && this.f1667P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f1679a0 = true;
                }
            }
            if (i11 == 0 || i11 == -1) {
                this.f1689f0 = false;
                if (i11 == 0 && this.f1668Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f1681b0 = true;
                }
            }
            if (this.f1682c == -1.0f && this.f1678a == -1 && this.f1680b == -1) {
                return;
            }
            this.f1693h0 = true;
            this.f1687e0 = true;
            this.f1689f0 = true;
            if (!(this.f1721v0 instanceof C1449h)) {
                this.f1721v0 = new C1449h();
            }
            ((C1449h) this.f1721v0).m7969B1(this.f1677Z);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i10) {
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i16 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i10);
            boolean z10 = false;
            boolean z11 = 1 == getLayoutDirection();
            this.f1705n0 = -1;
            this.f1707o0 = -1;
            this.f1701l0 = -1;
            this.f1703m0 = -1;
            this.f1709p0 = this.f1722w;
            this.f1711q0 = this.f1725y;
            float f10 = this.f1658G;
            this.f1713r0 = f10;
            int i17 = this.f1678a;
            this.f1715s0 = i17;
            int i18 = this.f1680b;
            this.f1717t0 = i18;
            float f11 = this.f1682c;
            this.f1719u0 = f11;
            if (z11) {
                int i19 = this.f1714s;
                if (i19 != -1) {
                    this.f1705n0 = i19;
                } else {
                    int i20 = this.f1716t;
                    if (i20 != -1) {
                        this.f1707o0 = i20;
                    } else {
                        i11 = this.f1718u;
                        if (i11 != -1) {
                            this.f1703m0 = i11;
                            z10 = true;
                        }
                        i12 = this.f1720v;
                        if (i12 != -1) {
                            this.f1701l0 = i12;
                            z10 = true;
                        }
                        i13 = this.f1652A;
                        if (i13 != Integer.MIN_VALUE) {
                            this.f1711q0 = i13;
                        }
                        i14 = this.f1653B;
                        if (i14 != Integer.MIN_VALUE) {
                            this.f1709p0 = i14;
                        }
                        if (z10) {
                            this.f1713r0 = 1.0f - f10;
                        }
                        if (this.f1693h0 && this.f1677Z == 1 && this.f1684d) {
                            if (f11 != -1.0f) {
                                this.f1719u0 = 1.0f - f11;
                                this.f1715s0 = -1;
                                this.f1717t0 = -1;
                            } else if (i17 != -1) {
                                this.f1717t0 = i17;
                                this.f1715s0 = -1;
                                this.f1719u0 = -1.0f;
                            } else if (i18 != -1) {
                                this.f1715s0 = i18;
                                this.f1717t0 = -1;
                                this.f1719u0 = -1.0f;
                            }
                        }
                    }
                }
                z10 = true;
                i11 = this.f1718u;
                if (i11 != -1) {
                    this.f1703m0 = i11;
                    z10 = true;
                }
                i12 = this.f1720v;
                if (i12 != -1) {
                    this.f1701l0 = i12;
                    z10 = true;
                }
                i13 = this.f1652A;
                if (i13 != Integer.MIN_VALUE) {
                    this.f1711q0 = i13;
                }
                i14 = this.f1653B;
                if (i14 != Integer.MIN_VALUE) {
                    this.f1709p0 = i14;
                }
                if (z10) {
                    this.f1713r0 = 1.0f - f10;
                }
                if (this.f1693h0) {
                    if (f11 != -1.0f) {
                        this.f1719u0 = 1.0f - f11;
                        this.f1715s0 = -1;
                        this.f1717t0 = -1;
                    } else if (i17 != -1) {
                        this.f1717t0 = i17;
                        this.f1715s0 = -1;
                        this.f1719u0 = -1.0f;
                    } else if (i18 != -1) {
                        this.f1715s0 = i18;
                        this.f1717t0 = -1;
                        this.f1719u0 = -1.0f;
                    }
                }
            } else {
                int i21 = this.f1714s;
                if (i21 != -1) {
                    this.f1703m0 = i21;
                }
                int i22 = this.f1716t;
                if (i22 != -1) {
                    this.f1701l0 = i22;
                }
                int i23 = this.f1718u;
                if (i23 != -1) {
                    this.f1705n0 = i23;
                }
                int i24 = this.f1720v;
                if (i24 != -1) {
                    this.f1707o0 = i24;
                }
                int i25 = this.f1652A;
                if (i25 != Integer.MIN_VALUE) {
                    this.f1709p0 = i25;
                }
                int i26 = this.f1653B;
                if (i26 != Integer.MIN_VALUE) {
                    this.f1711q0 = i26;
                }
            }
            if (this.f1718u == -1 && this.f1720v == -1 && this.f1716t == -1 && this.f1714s == -1) {
                int i27 = this.f1690g;
                if (i27 != -1) {
                    this.f1705n0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                    }
                } else {
                    int i28 = this.f1692h;
                    if (i28 != -1) {
                        this.f1707o0 = i28;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i16 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i16;
                        }
                    }
                }
                int i29 = this.f1686e;
                if (i29 != -1) {
                    this.f1701l0 = i29;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                    return;
                }
                int i30 = this.f1688f;
                if (i30 != -1) {
                    this.f1703m0 = i30;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i15 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i15;
                }
            }
        }

        public C0315b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1678a = -1;
            this.f1680b = -1;
            this.f1682c = -1.0f;
            this.f1684d = true;
            this.f1686e = -1;
            this.f1688f = -1;
            this.f1690g = -1;
            this.f1692h = -1;
            this.f1694i = -1;
            this.f1696j = -1;
            this.f1698k = -1;
            this.f1700l = -1;
            this.f1702m = -1;
            this.f1704n = -1;
            this.f1706o = -1;
            this.f1708p = -1;
            this.f1710q = 0;
            this.f1712r = 0.0f;
            this.f1714s = -1;
            this.f1716t = -1;
            this.f1718u = -1;
            this.f1720v = -1;
            this.f1722w = Integer.MIN_VALUE;
            this.f1724x = Integer.MIN_VALUE;
            this.f1725y = Integer.MIN_VALUE;
            this.f1726z = Integer.MIN_VALUE;
            this.f1652A = Integer.MIN_VALUE;
            this.f1653B = Integer.MIN_VALUE;
            this.f1654C = Integer.MIN_VALUE;
            this.f1655D = 0;
            this.f1656E = true;
            this.f1657F = true;
            this.f1658G = 0.5f;
            this.f1659H = 0.5f;
            this.f1660I = null;
            this.f1661J = 0.0f;
            this.f1662K = 1;
            this.f1663L = -1.0f;
            this.f1664M = -1.0f;
            this.f1665N = 0;
            this.f1666O = 0;
            this.f1667P = 0;
            this.f1668Q = 0;
            this.f1669R = 0;
            this.f1670S = 0;
            this.f1671T = 0;
            this.f1672U = 0;
            this.f1673V = 1.0f;
            this.f1674W = 1.0f;
            this.f1675X = -1;
            this.f1676Y = -1;
            this.f1677Z = -1;
            this.f1679a0 = false;
            this.f1681b0 = false;
            this.f1683c0 = null;
            this.f1685d0 = 0;
            this.f1687e0 = true;
            this.f1689f0 = true;
            this.f1691g0 = false;
            this.f1693h0 = false;
            this.f1695i0 = false;
            this.f1697j0 = false;
            this.f1699k0 = false;
            this.f1701l0 = -1;
            this.f1703m0 = -1;
            this.f1705n0 = -1;
            this.f1707o0 = -1;
            this.f1709p0 = Integer.MIN_VALUE;
            this.f1711q0 = Integer.MIN_VALUE;
            this.f1713r0 = 0.5f;
            this.f1721v0 = new C1446e();
            this.f1723w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5593d.f22074V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                int i11 = a.f1727a.get(index);
                switch (i11) {
                    case 1:
                        this.f1677Z = typedArrayObtainStyledAttributes.getInt(index, this.f1677Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f1708p);
                        this.f1708p = resourceId;
                        if (resourceId == -1) {
                            this.f1708p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f1710q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1710q);
                        break;
                    case 4:
                        float f10 = typedArrayObtainStyledAttributes.getFloat(index, this.f1712r) % 360.0f;
                        this.f1712r = f10;
                        if (f10 < 0.0f) {
                            this.f1712r = (360.0f - f10) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f1678a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1678a);
                        break;
                    case 6:
                        this.f1680b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1680b);
                        break;
                    case 7:
                        this.f1682c = typedArrayObtainStyledAttributes.getFloat(index, this.f1682c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1686e);
                        this.f1686e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f1686e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1688f);
                        this.f1688f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f1688f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1690g);
                        this.f1690g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f1690g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1692h);
                        this.f1692h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f1692h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1694i);
                        this.f1694i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f1694i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1696j);
                        this.f1696j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f1696j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1698k);
                        this.f1698k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f1698k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1700l);
                        this.f1700l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f1700l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1702m);
                        this.f1702m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f1702m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1714s);
                        this.f1714s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f1714s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case MlKitException.UNSUPPORTED /* 18 */:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1716t);
                        this.f1716t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f1716t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1718u);
                        this.f1718u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f1718u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1720v);
                        this.f1720v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f1720v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f1722w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1722w);
                        break;
                    case 22:
                        this.f1724x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1724x);
                        break;
                    case 23:
                        this.f1725y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1725y);
                        break;
                    case 24:
                        this.f1726z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1726z);
                        break;
                    case 25:
                        this.f1652A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1652A);
                        break;
                    case 26:
                        this.f1653B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1653B);
                        break;
                    case 27:
                        this.f1679a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1679a0);
                        break;
                    case 28:
                        this.f1681b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f1681b0);
                        break;
                    case 29:
                        this.f1658G = typedArrayObtainStyledAttributes.getFloat(index, this.f1658G);
                        break;
                    case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                        this.f1659H = typedArrayObtainStyledAttributes.getFloat(index, this.f1659H);
                        break;
                    case 31:
                        int i12 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f1667P = i12;
                        if (i12 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case Barcode.FORMAT_EAN_13 /* 32 */:
                        int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f1668Q = i13;
                        if (i13 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f1669R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1669R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1669R) == -2) {
                                this.f1669R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f1671T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1671T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1671T) == -2) {
                                this.f1671T = -2;
                            }
                        }
                        break;
                    case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        this.f1673V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f1673V));
                        this.f1667P = 2;
                        break;
                    case 36:
                        try {
                            this.f1670S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1670S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1670S) == -2) {
                                this.f1670S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f1672U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1672U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f1672U) == -2) {
                                this.f1672U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f1674W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f1674W));
                        this.f1668Q = 2;
                        break;
                    default:
                        switch (i11) {
                            case 44:
                                C0320c.m1742y(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f1663L = typedArrayObtainStyledAttributes.getFloat(index, this.f1663L);
                                break;
                            case 46:
                                this.f1664M = typedArrayObtainStyledAttributes.getFloat(index, this.f1664M);
                                break;
                            case 47:
                                this.f1665N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f1666O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f1675X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1675X);
                                break;
                            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                                this.f1676Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1676Y);
                                break;
                            case 51:
                                this.f1683c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1704n);
                                this.f1704n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f1704n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f1706o);
                                this.f1706o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f1706o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.f1655D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1655D);
                                break;
                            case 55:
                                this.f1654C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f1654C);
                                break;
                            default:
                                switch (i11) {
                                    case Barcode.FORMAT_EAN_8 /* 64 */:
                                        C0320c.m1740w(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.f1656E = true;
                                        break;
                                    case 65:
                                        C0320c.m1740w(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.f1657F = true;
                                        break;
                                    case 66:
                                        this.f1685d0 = typedArrayObtainStyledAttributes.getInt(index, this.f1685d0);
                                        break;
                                    case 67:
                                        this.f1684d = typedArrayObtainStyledAttributes.getBoolean(index, this.f1684d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m1709a();
        }

        public C0315b(int i10, int i11) {
            super(i10, i11);
            this.f1678a = -1;
            this.f1680b = -1;
            this.f1682c = -1.0f;
            this.f1684d = true;
            this.f1686e = -1;
            this.f1688f = -1;
            this.f1690g = -1;
            this.f1692h = -1;
            this.f1694i = -1;
            this.f1696j = -1;
            this.f1698k = -1;
            this.f1700l = -1;
            this.f1702m = -1;
            this.f1704n = -1;
            this.f1706o = -1;
            this.f1708p = -1;
            this.f1710q = 0;
            this.f1712r = 0.0f;
            this.f1714s = -1;
            this.f1716t = -1;
            this.f1718u = -1;
            this.f1720v = -1;
            this.f1722w = Integer.MIN_VALUE;
            this.f1724x = Integer.MIN_VALUE;
            this.f1725y = Integer.MIN_VALUE;
            this.f1726z = Integer.MIN_VALUE;
            this.f1652A = Integer.MIN_VALUE;
            this.f1653B = Integer.MIN_VALUE;
            this.f1654C = Integer.MIN_VALUE;
            this.f1655D = 0;
            this.f1656E = true;
            this.f1657F = true;
            this.f1658G = 0.5f;
            this.f1659H = 0.5f;
            this.f1660I = null;
            this.f1661J = 0.0f;
            this.f1662K = 1;
            this.f1663L = -1.0f;
            this.f1664M = -1.0f;
            this.f1665N = 0;
            this.f1666O = 0;
            this.f1667P = 0;
            this.f1668Q = 0;
            this.f1669R = 0;
            this.f1670S = 0;
            this.f1671T = 0;
            this.f1672U = 0;
            this.f1673V = 1.0f;
            this.f1674W = 1.0f;
            this.f1675X = -1;
            this.f1676Y = -1;
            this.f1677Z = -1;
            this.f1679a0 = false;
            this.f1681b0 = false;
            this.f1683c0 = null;
            this.f1685d0 = 0;
            this.f1687e0 = true;
            this.f1689f0 = true;
            this.f1691g0 = false;
            this.f1693h0 = false;
            this.f1695i0 = false;
            this.f1697j0 = false;
            this.f1699k0 = false;
            this.f1701l0 = -1;
            this.f1703m0 = -1;
            this.f1705n0 = -1;
            this.f1707o0 = -1;
            this.f1709p0 = Integer.MIN_VALUE;
            this.f1711q0 = Integer.MIN_VALUE;
            this.f1713r0 = 0.5f;
            this.f1721v0 = new C1446e();
            this.f1723w0 = false;
        }
    }
}
