package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import androidx.core.view.C0359a;
import androidx.core.view.C0397n;
import androidx.core.view.C0400o0;
import bd.C1200o;
import bd.C1203r;
import id.C6496a;
import id.C6506k;
import id.InterfaceC6498c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import p217jc.C6833b;
import p217jc.C6841j;
import p217jc.C6842k;
import p333od.C9636a;
import p580y2.C13038p;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: k */
    public static final int f9898k = C6841j.f26548x;

    /* JADX INFO: renamed from: a */
    public final List<C2633c> f9899a;

    /* JADX INFO: renamed from: b */
    public final C2635e f9900b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet<InterfaceC2634d> f9901c;

    /* JADX INFO: renamed from: d */
    public final Comparator<MaterialButton> f9902d;

    /* JADX INFO: renamed from: e */
    public Integer[] f9903e;

    /* JADX INFO: renamed from: f */
    public boolean f9904f;

    /* JADX INFO: renamed from: g */
    public boolean f9905g;

    /* JADX INFO: renamed from: h */
    public boolean f9906h;

    /* JADX INFO: renamed from: i */
    public final int f9907i;

    /* JADX INFO: renamed from: j */
    public Set<Integer> f9908j;

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    public class C2631a implements Comparator<MaterialButton> {
        public C2631a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    public class C2632b extends C0359a {
        public C2632b() {
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View view, @NonNull C13038p c13038p) {
            super.mo2041g(view, c13038p);
            c13038p.m49780o0(C13038p.g.m49821b(0, 1, MaterialButtonToggleGroup.this.m12592i(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    public static class C2633c {

        /* JADX INFO: renamed from: e */
        public static final InterfaceC6498c f9911e = new C6496a(0.0f);

        /* JADX INFO: renamed from: a */
        public InterfaceC6498c f9912a;

        /* JADX INFO: renamed from: b */
        public InterfaceC6498c f9913b;

        /* JADX INFO: renamed from: c */
        public InterfaceC6498c f9914c;

        /* JADX INFO: renamed from: d */
        public InterfaceC6498c f9915d;

        public C2633c(InterfaceC6498c interfaceC6498c, InterfaceC6498c interfaceC6498c2, InterfaceC6498c interfaceC6498c3, InterfaceC6498c interfaceC6498c4) {
            this.f9912a = interfaceC6498c;
            this.f9913b = interfaceC6498c3;
            this.f9914c = interfaceC6498c4;
            this.f9915d = interfaceC6498c2;
        }

        /* JADX INFO: renamed from: a */
        public static C2633c m12604a(C2633c c2633c) {
            InterfaceC6498c interfaceC6498c = f9911e;
            return new C2633c(interfaceC6498c, c2633c.f9915d, interfaceC6498c, c2633c.f9914c);
        }

        /* JADX INFO: renamed from: b */
        public static C2633c m12605b(C2633c c2633c, View view) {
            return C1203r.m6601h(view) ? m12606c(c2633c) : m12607d(c2633c);
        }

        /* JADX INFO: renamed from: c */
        public static C2633c m12606c(C2633c c2633c) {
            InterfaceC6498c interfaceC6498c = c2633c.f9912a;
            InterfaceC6498c interfaceC6498c2 = c2633c.f9915d;
            InterfaceC6498c interfaceC6498c3 = f9911e;
            return new C2633c(interfaceC6498c, interfaceC6498c2, interfaceC6498c3, interfaceC6498c3);
        }

        /* JADX INFO: renamed from: d */
        public static C2633c m12607d(C2633c c2633c) {
            InterfaceC6498c interfaceC6498c = f9911e;
            return new C2633c(interfaceC6498c, interfaceC6498c, c2633c.f9913b, c2633c.f9914c);
        }

        /* JADX INFO: renamed from: e */
        public static C2633c m12608e(C2633c c2633c, View view) {
            return C1203r.m6601h(view) ? m12607d(c2633c) : m12606c(c2633c);
        }

        /* JADX INFO: renamed from: f */
        public static C2633c m12609f(C2633c c2633c) {
            InterfaceC6498c interfaceC6498c = c2633c.f9912a;
            InterfaceC6498c interfaceC6498c2 = f9911e;
            return new C2633c(interfaceC6498c, interfaceC6498c2, c2633c.f9913b, interfaceC6498c2);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    public interface InterfaceC2634d {
        /* JADX INFO: renamed from: a */
        void mo12610a(MaterialButtonToggleGroup materialButtonToggleGroup, int i10, boolean z10);
    }

    /* JADX INFO: renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    public class C2635e implements MaterialButton.InterfaceC2629b {
        public C2635e() {
        }

        @Override // com.google.android.material.button.MaterialButton.InterfaceC2629b
        /* JADX INFO: renamed from: a */
        public void mo12578a(@NonNull MaterialButton materialButton, boolean z10) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        public /* synthetic */ C2635e(MaterialButtonToggleGroup materialButtonToggleGroup, C2631a c2631a) {
            this();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26334y);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (m12594k(i10)) {
                return i10;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m12594k(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if ((getChildAt(i11) instanceof MaterialButton) && m12594k(i11)) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: p */
    public static void m12584p(C6506k.b bVar, C2633c c2633c) {
        if (c2633c == null) {
            bVar.m27782o(0.0f);
        } else {
            bVar.m27776B(c2633c.f9912a).m27787t(c2633c.f9915d).m27780F(c2633c.f9913b).m27791x(c2633c.f9914c);
        }
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(C0400o0.m2278k());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f9900b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i10, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        m12588e(materialButton.getId(), materialButton.isChecked());
        C6506k shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f9899a.add(new C2633c(shapeAppearanceModel.m27754r(), shapeAppearanceModel.m27747j(), shapeAppearanceModel.m27756t(), shapeAppearanceModel.m27749l()));
        materialButton.setEnabled(isEnabled());
        C0400o0.m2283m0(materialButton, new C2632b());
    }

    /* JADX INFO: renamed from: b */
    public void m12585b(@NonNull InterfaceC2634d interfaceC2634d) {
        this.f9901c.add(interfaceC2634d);
    }

    /* JADX INFO: renamed from: c */
    public final void m12586c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i10 = firstVisibleChildIndex + 1; i10 < getChildCount(); i10++) {
            MaterialButton materialButtonM12591h = m12591h(i10);
            int iMin = Math.min(materialButtonM12591h.getStrokeWidth(), m12591h(i10 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsM12587d = m12587d(materialButtonM12591h);
            if (getOrientation() == 0) {
                C0397n.m2219c(layoutParamsM12587d, 0);
                C0397n.m2220d(layoutParamsM12587d, -iMin);
                layoutParamsM12587d.topMargin = 0;
            } else {
                layoutParamsM12587d.bottomMargin = 0;
                layoutParamsM12587d.topMargin = -iMin;
                C0397n.m2220d(layoutParamsM12587d, 0);
            }
            materialButtonM12591h.setLayoutParams(layoutParamsM12587d);
        }
        m12597n(firstVisibleChildIndex);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final LinearLayout.LayoutParams m12587d(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NonNull Canvas canvas) {
        m12600r();
        super.dispatchDraw(canvas);
    }

    /* JADX INFO: renamed from: e */
    public final void m12588e(int i10, boolean z10) {
        if (i10 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i10);
            return;
        }
        HashSet hashSet = new HashSet(this.f9908j);
        if (z10 && !hashSet.contains(Integer.valueOf(i10))) {
            if (this.f9905g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i10));
        } else {
            if (z10 || !hashSet.contains(Integer.valueOf(i10))) {
                return;
            }
            if (!this.f9906h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i10));
            }
        }
        m12599q(hashSet);
    }

    /* JADX INFO: renamed from: f */
    public void m12589f() {
        m12599q(new HashSet());
    }

    /* JADX INFO: renamed from: g */
    public final void m12590g(int i10, boolean z10) {
        Iterator<InterfaceC2634d> it = this.f9901c.iterator();
        while (it.hasNext()) {
            it.next().mo12610a(this, i10, z10);
        }
    }

    public int getCheckedButtonId() {
        if (!this.f9905g || this.f9908j.isEmpty()) {
            return -1;
        }
        return this.f9908j.iterator().next().intValue();
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = m12591h(i10).getId();
            if (this.f9908j.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        Integer[] numArr = this.f9903e;
        if (numArr != null && i11 < numArr.length) {
            return numArr[i11].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i11;
    }

    /* JADX INFO: renamed from: h */
    public final MaterialButton m12591h(int i10) {
        return (MaterialButton) getChildAt(i10);
    }

    /* JADX INFO: renamed from: i */
    public final int m12592i(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            if (getChildAt(i11) == view) {
                return i10;
            }
            if ((getChildAt(i11) instanceof MaterialButton) && m12594k(i11)) {
                i10++;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public final C2633c m12593j(int i10, int i11, int i12) {
        C2633c c2633c = this.f9899a.get(i10);
        if (i11 == i12) {
            return c2633c;
        }
        boolean z10 = getOrientation() == 0;
        if (i10 == i11) {
            return z10 ? C2633c.m12608e(c2633c, this) : C2633c.m12609f(c2633c);
        }
        if (i10 == i12) {
            return z10 ? C2633c.m12605b(c2633c, this) : C2633c.m12604a(c2633c);
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m12594k(int i10) {
        return getChildAt(i10).getVisibility() != 8;
    }

    /* JADX INFO: renamed from: l */
    public boolean m12595l() {
        return this.f9905g;
    }

    /* JADX INFO: renamed from: m */
    public void m12596m(@NonNull MaterialButton materialButton, boolean z10) {
        if (this.f9904f) {
            return;
        }
        m12588e(materialButton.getId(), z10);
    }

    /* JADX INFO: renamed from: n */
    public final void m12597n(int i10) {
        if (getChildCount() == 0 || i10 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m12591h(i10).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            C0397n.m2219c(layoutParams, 0);
            C0397n.m2220d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m12598o(int i10, boolean z10) {
        View viewFindViewById = findViewById(i10);
        if (viewFindViewById instanceof MaterialButton) {
            this.f9904f = true;
            ((MaterialButton) viewFindViewById).setChecked(z10);
            this.f9904f = false;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i10 = this.f9907i;
        if (i10 != -1) {
            m12599q(Collections.singleton(Integer.valueOf(i10)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C13038p.m49708O0(accessibilityNodeInfo).m49778n0(C13038p.f.m49819b(1, getVisibleButtonCount(), false, m12595l() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        m12601s();
        m12586c();
        super.onMeasure(i10, i11);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f9899a.remove(iIndexOfChild);
        }
        m12601s();
        m12586c();
    }

    /* JADX INFO: renamed from: q */
    public final void m12599q(Set<Integer> set) {
        Set<Integer> set2 = this.f9908j;
        this.f9908j = new HashSet(set);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            int id2 = m12591h(i10).getId();
            m12598o(id2, set.contains(Integer.valueOf(id2)));
            if (set2.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                m12590g(id2, set.contains(Integer.valueOf(id2)));
            }
        }
        invalidate();
    }

    /* JADX INFO: renamed from: r */
    public final void m12600r() {
        TreeMap treeMap = new TreeMap(this.f9902d);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            treeMap.put(m12591h(i10), Integer.valueOf(i10));
        }
        this.f9903e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    /* JADX INFO: renamed from: s */
    public void m12601s() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i10 = 0; i10 < childCount; i10++) {
            MaterialButton materialButtonM12591h = m12591h(i10);
            if (materialButtonM12591h.getVisibility() != 8) {
                C6506k.b bVarM27758v = materialButtonM12591h.getShapeAppearanceModel().m27758v();
                m12584p(bVarM27758v, m12593j(i10, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonM12591h.setShapeAppearanceModel(bVarM27758v.m27781m());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            m12591h(i10).setEnabled(z10);
        }
    }

    public void setSelectionRequired(boolean z10) {
        this.f9906h = z10;
    }

    public void setSingleSelection(boolean z10) {
        if (this.f9905g != z10) {
            this.f9905g = z10;
            m12589f();
        }
        m12602t();
    }

    /* JADX INFO: renamed from: t */
    public final void m12602t() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            m12591h(i10).setA11yClassName((this.f9905g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int i11 = f9898k;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        this.f9899a = new ArrayList();
        this.f9900b = new C2635e(this, null);
        this.f9901c = new LinkedHashSet<>();
        this.f9902d = new C2631a();
        this.f9904f = false;
        this.f9908j = new HashSet();
        TypedArray typedArrayM6584i = C1200o.m6584i(getContext(), attributeSet, C6842k.f26789a3, i10, i11, new int[0]);
        setSingleSelection(typedArrayM6584i.getBoolean(C6842k.f26828e3, false));
        this.f9907i = typedArrayM6584i.getResourceId(C6842k.f26809c3, -1);
        this.f9906h = typedArrayM6584i.getBoolean(C6842k.f26819d3, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM6584i.getBoolean(C6842k.f26799b3, true));
        typedArrayM6584i.recycle();
        C0400o0.m2303w0(this, 1);
    }

    public void setSingleSelection(int i10) {
        setSingleSelection(getResources().getBoolean(i10));
    }
}
