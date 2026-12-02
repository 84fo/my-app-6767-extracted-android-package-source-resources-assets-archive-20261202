package com.google.android.material.textfield;

import android.R;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Filterable;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import bd.C1193h;
import bd.C1200o;
import com.github.luben.zstd.BuildConfig;
import id.C6502g;
import java.util.List;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6839h;
import p217jc.C6841j;
import p217jc.C6842k;
import p333od.C9636a;
import p371q.C10158d;
import p371q.C10189p0;
import p374q2.C10220a;
import vc.C12025a;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialAutoCompleteTextView extends C10158d {

    /* JADX INFO: renamed from: e */
    @NonNull
    public final C10189p0 f10610e;

    /* JADX INFO: renamed from: f */
    public final AccessibilityManager f10611f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final Rect f10612g;

    /* JADX INFO: renamed from: h */
    public final int f10613h;

    /* JADX INFO: renamed from: i */
    public final float f10614i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f10615j;

    /* JADX INFO: renamed from: k */
    public int f10616k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f10617l;

    /* JADX INFO: renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$a */
    public class C2720a implements AdapterView.OnItemClickListener {
        public C2720a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            MaterialAutoCompleteTextView materialAutoCompleteTextView = MaterialAutoCompleteTextView.this;
            MaterialAutoCompleteTextView.this.m13449l(i10 < 0 ? materialAutoCompleteTextView.f10610e.m40795u() : materialAutoCompleteTextView.getAdapter().getItem(i10));
            AdapterView.OnItemClickListener onItemClickListener = MaterialAutoCompleteTextView.this.getOnItemClickListener();
            if (onItemClickListener != null) {
                if (view == null || i10 < 0) {
                    view = MaterialAutoCompleteTextView.this.f10610e.m40798x();
                    i10 = MaterialAutoCompleteTextView.this.f10610e.m40797w();
                    j10 = MaterialAutoCompleteTextView.this.f10610e.m40796v();
                }
                onItemClickListener.onItemClick(MaterialAutoCompleteTextView.this.f10610e.mo846o(), view, i10, j10);
            }
            MaterialAutoCompleteTextView.this.f10610e.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.MaterialAutoCompleteTextView$b */
    public class C2721b<T> extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a */
        public ColorStateList f10619a;

        /* JADX INFO: renamed from: b */
        public ColorStateList f10620b;

        public C2721b(Context context, @NonNull int i10, String[] strArr) {
            super(context, i10, strArr);
            m13455f();
        }

        /* JADX INFO: renamed from: a */
        public final ColorStateList m13450a() {
            if (!m13452c() || !m13453d()) {
                return null;
            }
            int[] iArr = {R.attr.state_hovered, -16842919};
            int[] iArr2 = {R.attr.state_selected, -16842919};
            int colorForState = MaterialAutoCompleteTextView.this.f10617l.getColorForState(iArr2, 0);
            int colorForState2 = MaterialAutoCompleteTextView.this.f10617l.getColorForState(iArr, 0);
            return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{C12025a.m46593i(MaterialAutoCompleteTextView.this.f10616k, colorForState), C12025a.m46593i(MaterialAutoCompleteTextView.this.f10616k, colorForState2), MaterialAutoCompleteTextView.this.f10616k});
        }

        /* JADX INFO: renamed from: b */
        public final Drawable m13451b() {
            if (!m13452c()) {
                return null;
            }
            ColorDrawable colorDrawable = new ColorDrawable(MaterialAutoCompleteTextView.this.f10616k);
            if (this.f10620b == null) {
                return colorDrawable;
            }
            C10220a.m40952o(colorDrawable, this.f10619a);
            return new RippleDrawable(this.f10620b, colorDrawable, null);
        }

        /* JADX INFO: renamed from: c */
        public final boolean m13452c() {
            return MaterialAutoCompleteTextView.this.f10616k != 0;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m13453d() {
            return MaterialAutoCompleteTextView.this.f10617l != null;
        }

        /* JADX INFO: renamed from: e */
        public final ColorStateList m13454e() {
            if (!m13453d()) {
                return null;
            }
            int[] iArr = {R.attr.state_pressed};
            return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{MaterialAutoCompleteTextView.this.f10617l.getColorForState(iArr, 0), 0});
        }

        /* JADX INFO: renamed from: f */
        public void m13455f() {
            this.f10620b = m13454e();
            this.f10619a = m13450a();
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view2 instanceof TextView) {
                TextView textView = (TextView) view2;
                C0400o0.m2291q0(textView, MaterialAutoCompleteTextView.this.getText().toString().contentEquals(textView.getText()) ? m13451b() : null);
            }
            return view2;
        }
    }

    public MaterialAutoCompleteTextView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26301a);
    }

    @Override // android.widget.AutoCompleteTextView
    public void dismissDropDown() {
        if (m13444g()) {
            this.f10610e.dismiss();
        } else {
            super.dismissDropDown();
        }
    }

    /* JADX INFO: renamed from: f */
    public final TextInputLayout m13443f() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof TextInputLayout) {
                return (TextInputLayout) parent;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m13444g() {
        return m13446i() || m13445h();
    }

    public ColorStateList getDropDownBackgroundTintList() {
        return this.f10615j;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayoutM13443f = m13443f();
        return (textInputLayoutM13443f == null || !textInputLayoutM13443f.m13485R()) ? super.getHint() : textInputLayoutM13443f.getHint();
    }

    public float getPopupElevation() {
        return this.f10614i;
    }

    public int getSimpleItemSelectedColor() {
        return this.f10616k;
    }

    public ColorStateList getSimpleItemSelectedRippleColor() {
        return this.f10617l;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m13445h() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        AccessibilityManager accessibilityManager = this.f10611f;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (enabledAccessibilityServiceList = this.f10611f.getEnabledAccessibilityServiceList(16)) != null) {
            for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                if (accessibilityServiceInfo.getSettingsActivityName() != null && accessibilityServiceInfo.getSettingsActivityName().contains("SwitchAccess")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m13446i() {
        AccessibilityManager accessibilityManager = this.f10611f;
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX INFO: renamed from: j */
    public final int m13447j() {
        ListAdapter adapter = getAdapter();
        TextInputLayout textInputLayoutM13443f = m13443f();
        int i10 = 0;
        if (adapter == null || textInputLayoutM13443f == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMin = Math.min(adapter.getCount(), Math.max(0, this.f10610e.m40797w()) + 15);
        View view = null;
        int iMax = 0;
        for (int iMax2 = Math.max(0, iMin - 15); iMax2 < iMin; iMax2++) {
            int itemViewType = adapter.getItemViewType(iMax2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = adapter.getView(iMax2, view, textInputLayoutM13443f);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax = Math.max(iMax, view.getMeasuredWidth());
        }
        Drawable drawableM40786g = this.f10610e.m40786g();
        if (drawableM40786g != null) {
            drawableM40786g.getPadding(this.f10612g);
            Rect rect = this.f10612g;
            iMax += rect.left + rect.right;
        }
        return iMax + textInputLayoutM13443f.getEndIconView().getMeasuredWidth();
    }

    /* JADX INFO: renamed from: k */
    public final void m13448k() {
        TextInputLayout textInputLayoutM13443f = m13443f();
        if (textInputLayoutM13443f != null) {
            textInputLayoutM13443f.m13519r0();
        }
    }

    /* JADX INFO: renamed from: l */
    public final <T extends ListAdapter & Filterable> void m13449l(Object obj) {
        setText(convertSelectionToString(obj), false);
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayoutM13443f = m13443f();
        if (textInputLayoutM13443f != null && textInputLayoutM13443f.m13485R() && super.getHint() == null && C1193h.m6549b()) {
            setHint(BuildConfig.FLAVOR);
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f10610e.dismiss();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m13447j()), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
    public void onWindowFocusChanged(boolean z10) {
        if (m13444g()) {
            return;
        }
        super.onWindowFocusChanged(z10);
    }

    @Override // android.widget.AutoCompleteTextView
    public <T extends ListAdapter & Filterable> void setAdapter(T t8) {
        super.setAdapter(t8);
        this.f10610e.mo40789m(getAdapter());
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundDrawable(Drawable drawable) {
        super.setDropDownBackgroundDrawable(drawable);
        C10189p0 c10189p0 = this.f10610e;
        if (c10189p0 != null) {
            c10189p0.m40783b(drawable);
        }
    }

    public void setDropDownBackgroundTint(int i10) {
        setDropDownBackgroundTintList(ColorStateList.valueOf(i10));
    }

    public void setDropDownBackgroundTintList(ColorStateList colorStateList) {
        this.f10615j = colorStateList;
        Drawable dropDownBackground = getDropDownBackground();
        if (dropDownBackground instanceof C6502g) {
            ((C6502g) dropDownBackground).m27694a0(this.f10615j);
        }
    }

    @Override // android.widget.AutoCompleteTextView
    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        super.setOnItemSelectedListener(onItemSelectedListener);
        this.f10610e.m40777L(getOnItemSelectedListener());
    }

    @Override // android.widget.TextView
    public void setRawInputType(int i10) {
        super.setRawInputType(i10);
        m13448k();
    }

    public void setSimpleItemSelectedColor(int i10) {
        this.f10616k = i10;
        if (getAdapter() instanceof C2721b) {
            ((C2721b) getAdapter()).m13455f();
        }
    }

    public void setSimpleItemSelectedRippleColor(ColorStateList colorStateList) {
        this.f10617l = colorStateList;
        if (getAdapter() instanceof C2721b) {
            ((C2721b) getAdapter()).m13455f();
        }
    }

    public void setSimpleItems(int i10) {
        setSimpleItems(getResources().getStringArray(i10));
    }

    @Override // android.widget.AutoCompleteTextView
    public void showDropDown() {
        if (m13444g()) {
            this.f10610e.show();
        } else {
            super.showDropDown();
        }
    }

    public MaterialAutoCompleteTextView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(C9636a.m38607c(context, attributeSet, i10, 0), attributeSet, i10);
        this.f10612g = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM6584i = C1200o.m6584i(context2, attributeSet, C6842k.f26998x2, i10, C6841j.f26529e, new int[0]);
        if (typedArrayM6584i.hasValue(C6842k.f27007y2) && typedArrayM6584i.getInt(C6842k.f27007y2, 0) == 0) {
            setKeyListener(null);
        }
        this.f10613h = typedArrayM6584i.getResourceId(C6842k.f26563B2, C6839h.f26487m);
        this.f10614i = typedArrayM6584i.getDimensionPixelOffset(C6842k.f27016z2, C6835d.f26371Z);
        if (typedArrayM6584i.hasValue(C6842k.f26554A2)) {
            this.f10615j = ColorStateList.valueOf(typedArrayM6584i.getColor(C6842k.f26554A2, 0));
        }
        this.f10616k = typedArrayM6584i.getColor(C6842k.f26572C2, 0);
        this.f10617l = C5155c.m24055a(context2, typedArrayM6584i, C6842k.f26581D2);
        this.f10611f = (AccessibilityManager) context2.getSystemService("accessibility");
        C10189p0 c10189p0 = new C10189p0(context2);
        this.f10610e = c10189p0;
        c10189p0.m40774I(true);
        c10189p0.m40768C(this);
        c10189p0.m40773H(2);
        c10189p0.mo40789m(getAdapter());
        c10189p0.m40776K(new C2720a());
        if (typedArrayM6584i.hasValue(C6842k.f26590E2)) {
            setSimpleItems(typedArrayM6584i.getResourceId(C6842k.f26590E2, 0));
        }
        typedArrayM6584i.recycle();
    }

    public void setSimpleItems(@NonNull String[] strArr) {
        setAdapter(new C2721b(getContext(), this.f10613h, strArr));
    }
}
