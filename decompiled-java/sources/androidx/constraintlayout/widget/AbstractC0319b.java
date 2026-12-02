package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.HashMap;
import p038c2.C1446e;
import p038c2.InterfaceC1450i;
import p146g2.C5592c;
import p146g2.C5593d;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0319b extends View {

    /* JADX INFO: renamed from: a */
    public int[] f1754a;

    /* JADX INFO: renamed from: b */
    public int f1755b;

    /* JADX INFO: renamed from: c */
    public Context f1756c;

    /* JADX INFO: renamed from: d */
    public InterfaceC1450i f1757d;

    /* JADX INFO: renamed from: e */
    public boolean f1758e;

    /* JADX INFO: renamed from: f */
    public String f1759f;

    /* JADX INFO: renamed from: g */
    public String f1760g;

    /* JADX INFO: renamed from: h */
    public View[] f1761h;

    /* JADX INFO: renamed from: i */
    public HashMap<Integer, String> f1762i;

    public AbstractC0319b(Context context) {
        super(context);
        this.f1754a = new int[32];
        this.f1758e = false;
        this.f1761h = null;
        this.f1762i = new HashMap<>();
        this.f1756c = context;
        mo1683m(null);
    }

    /* JADX INFO: renamed from: d */
    public final void m1722d(String str) {
        if (str == null || str.length() == 0 || this.f1756c == null) {
            return;
        }
        String strTrim = str.trim();
        int iM1729k = m1729k(strTrim);
        if (iM1729k != 0) {
            this.f1762i.put(Integer.valueOf(iM1729k), strTrim);
            m1723e(iM1729k);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    /* JADX INFO: renamed from: e */
    public final void m1723e(int i10) {
        if (i10 == getId()) {
            return;
        }
        int i11 = this.f1755b + 1;
        int[] iArr = this.f1754a;
        if (i11 > iArr.length) {
            this.f1754a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1754a;
        int i12 = this.f1755b;
        iArr2[i12] = i10;
        this.f1755b = i12 + 1;
    }

    /* JADX INFO: renamed from: f */
    public final void m1724f(String str) {
        if (str == null || str.length() == 0 || this.f1756c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.C0315b) && strTrim.equals(((ConstraintLayout.C0315b) layoutParams).f1683c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m1723e(childAt.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m1725g() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m1726h((ConstraintLayout) parent);
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1754a, this.f1755b);
    }

    /* JADX INFO: renamed from: h */
    public void m1726h(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i10 = 0; i10 < this.f1755b; i10++) {
            View viewM1700q = constraintLayout.m1700q(this.f1754a[i10]);
            if (viewM1700q != null) {
                viewM1700q.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewM1700q.setTranslationZ(viewM1700q.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo1727i(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: j */
    public final int m1728j(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f1756c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final int m1729k(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM1728j = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objM1698l = constraintLayout.m1698l(0, str);
            if (objM1698l instanceof Integer) {
                iM1728j = ((Integer) objM1698l).intValue();
            }
        }
        if (iM1728j == 0 && constraintLayout != null) {
            iM1728j = m1728j(constraintLayout, str);
        }
        if (iM1728j == 0) {
            try {
                iM1728j = C5592c.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM1728j == 0 ? this.f1756c.getResources().getIdentifier(str, "id", this.f1756c.getPackageName()) : iM1728j;
    }

    /* JADX INFO: renamed from: l */
    public View[] m1730l(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f1761h;
        if (viewArr == null || viewArr.length != this.f1755b) {
            this.f1761h = new View[this.f1755b];
        }
        for (int i10 = 0; i10 < this.f1755b; i10++) {
            this.f1761h[i10] = constraintLayout.m1700q(this.f1754a[i10]);
        }
        return this.f1761h;
    }

    /* JADX INFO: renamed from: m */
    public void mo1683m(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C5593d.f22074V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == C5593d.f22241o1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f1759f = string;
                    setIds(string);
                } else if (index == C5593d.f22250p1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f1760g = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: n */
    public void mo1684n(C1446e c1446e, boolean z10) {
    }

    /* JADX INFO: renamed from: o */
    public void m1731o(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f1759f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f1760g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.f1758e) {
            super.onMeasure(i10, i11);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m1732p(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: q */
    public void m1733q(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: r */
    public void m1734r(ConstraintLayout constraintLayout) {
        String str;
        int iM1728j;
        if (isInEditMode()) {
            setIds(this.f1759f);
        }
        InterfaceC1450i interfaceC1450i = this.f1757d;
        if (interfaceC1450i == null) {
            return;
        }
        interfaceC1450i.mo7980c();
        for (int i10 = 0; i10 < this.f1755b; i10++) {
            int i11 = this.f1754a[i10];
            View viewM1700q = constraintLayout.m1700q(i11);
            if (viewM1700q == null && (iM1728j = m1728j(constraintLayout, (str = this.f1762i.get(Integer.valueOf(i11))))) != 0) {
                this.f1754a[i10] = iM1728j;
                this.f1762i.put(Integer.valueOf(iM1728j), str);
                viewM1700q = constraintLayout.m1700q(iM1728j);
            }
            if (viewM1700q != null) {
                this.f1757d.mo7978a(constraintLayout.m1701r(viewM1700q));
            }
        }
        this.f1757d.mo7979b(constraintLayout.f1629c);
    }

    /* JADX INFO: renamed from: s */
    public void m1735s() {
        if (this.f1757d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C0315b) {
            ((ConstraintLayout.C0315b) layoutParams).f1721v0 = (C1446e) this.f1757d;
        }
    }

    public void setIds(String str) {
        this.f1759f = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f1755b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                m1722d(str.substring(i10));
                return;
            } else {
                m1722d(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f1760g = str;
        if (str == null) {
            return;
        }
        int i10 = 0;
        this.f1755b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i10);
            if (iIndexOf == -1) {
                m1724f(str.substring(i10));
                return;
            } else {
                m1724f(str.substring(i10, iIndexOf));
                i10 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f1759f = null;
        this.f1755b = 0;
        for (int i10 : iArr) {
            m1723e(i10);
        }
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        super.setTag(i10, obj);
        if (obj == null && this.f1759f == null) {
            m1723e(i10);
        }
    }

    public AbstractC0319b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1754a = new int[32];
        this.f1758e = false;
        this.f1761h = null;
        this.f1762i = new HashMap<>();
        this.f1756c = context;
        mo1683m(attributeSet);
    }
}
