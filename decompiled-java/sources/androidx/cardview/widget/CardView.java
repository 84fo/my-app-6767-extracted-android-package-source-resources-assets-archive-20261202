package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import p466u1.C11574a;
import p466u1.C11575b;
import p466u1.C11576c;
import p466u1.C11577d;
import p494v1.C11960a;
import p494v1.InterfaceC11961b;
import p494v1.InterfaceC11962c;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: h */
    public static final int[] f1611h = {R.attr.colorBackground};

    /* JADX INFO: renamed from: i */
    public static final InterfaceC11962c f1612i;

    /* JADX INFO: renamed from: a */
    public boolean f1613a;

    /* JADX INFO: renamed from: b */
    public boolean f1614b;

    /* JADX INFO: renamed from: c */
    public int f1615c;

    /* JADX INFO: renamed from: d */
    public int f1616d;

    /* JADX INFO: renamed from: e */
    public final Rect f1617e;

    /* JADX INFO: renamed from: f */
    public final Rect f1618f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC11961b f1619g;

    /* JADX INFO: renamed from: androidx.cardview.widget.CardView$a */
    public class C0313a implements InterfaceC11961b {

        /* JADX INFO: renamed from: a */
        public Drawable f1620a;

        public C0313a() {
        }

        @Override // p494v1.InterfaceC11961b
        /* JADX INFO: renamed from: a */
        public void mo1677a(int i10, int i11, int i12, int i13) {
            CardView.this.f1618f.set(i10, i11, i12, i13);
            CardView cardView = CardView.this;
            Rect rect = cardView.f1617e;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }

        @Override // p494v1.InterfaceC11961b
        /* JADX INFO: renamed from: b */
        public void mo1678b(Drawable drawable) {
            this.f1620a = drawable;
            CardView.this.setBackgroundDrawable(drawable);
        }

        @Override // p494v1.InterfaceC11961b
        /* JADX INFO: renamed from: c */
        public boolean mo1679c() {
            return CardView.this.getUseCompatPadding();
        }

        @Override // p494v1.InterfaceC11961b
        /* JADX INFO: renamed from: d */
        public Drawable mo1680d() {
            return this.f1620a;
        }

        @Override // p494v1.InterfaceC11961b
        /* JADX INFO: renamed from: e */
        public boolean mo1681e() {
            return CardView.this.getPreventCornerOverlap();
        }

        @Override // p494v1.InterfaceC11961b
        /* JADX INFO: renamed from: f */
        public View mo1682f() {
            return CardView.this;
        }
    }

    static {
        C11960a c11960a = new C11960a();
        f1612i = c11960a;
        c11960a.mo46379o();
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C11574a.f42371a);
    }

    /* JADX INFO: renamed from: d */
    public void m1676d(int i10, int i11, int i12, int i13) {
        this.f1617e.set(i10, i11, i12, i13);
        f1612i.mo46376l(this.f1619g);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return f1612i.mo46371g(this.f1619g);
    }

    public float getCardElevation() {
        return f1612i.mo46368d(this.f1619g);
    }

    public int getContentPaddingBottom() {
        return this.f1617e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f1617e.left;
    }

    public int getContentPaddingRight() {
        return this.f1617e.right;
    }

    public int getContentPaddingTop() {
        return this.f1617e.top;
    }

    public float getMaxCardElevation() {
        return f1612i.mo46373i(this.f1619g);
    }

    public boolean getPreventCornerOverlap() {
        return this.f1614b;
    }

    public float getRadius() {
        return f1612i.mo46365a(this.f1619g);
    }

    public boolean getUseCompatPadding() {
        return this.f1613a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        InterfaceC11962c interfaceC11962c = f1612i;
        if (interfaceC11962c instanceof C11960a) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC11962c.mo46366b(this.f1619g)), View.MeasureSpec.getSize(i10)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(interfaceC11962c.mo46372h(this.f1619g)), View.MeasureSpec.getSize(i11)), mode2);
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        f1612i.mo46367c(this.f1619g, ColorStateList.valueOf(i10));
    }

    public void setCardElevation(float f10) {
        f1612i.mo46375k(this.f1619g, f10);
    }

    public void setMaxCardElevation(float f10) {
        f1612i.mo46370f(this.f1619g, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        this.f1616d = i10;
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        this.f1615c = i10;
        super.setMinimumWidth(i10);
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f1614b) {
            this.f1614b = z10;
            f1612i.mo46374j(this.f1619g);
        }
    }

    public void setRadius(float f10) {
        f1612i.mo46378n(this.f1619g, f10);
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f1613a != z10) {
            this.f1613a = z10;
            f1612i.mo46377m(this.f1619g);
        }
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i10);
        Rect rect = new Rect();
        this.f1617e = rect;
        this.f1618f = new Rect();
        C0313a c0313a = new C0313a();
        this.f1619g = c0313a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C11577d.f42375a, i10, C11576c.f42374a);
        if (typedArrayObtainStyledAttributes.hasValue(C11577d.f42378d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(C11577d.f42378d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f1611h);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(C11575b.f42373b) : getResources().getColor(C11575b.f42372a));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(C11577d.f42379e, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(C11577d.f42380f, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(C11577d.f42381g, 0.0f);
        this.f1613a = typedArrayObtainStyledAttributes.getBoolean(C11577d.f42383i, false);
        this.f1614b = typedArrayObtainStyledAttributes.getBoolean(C11577d.f42382h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11577d.f42384j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11577d.f42386l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11577d.f42388n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11577d.f42387m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11577d.f42385k, dimensionPixelSize);
        float f10 = dimension2 > dimension3 ? dimension2 : dimension3;
        this.f1615c = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11577d.f42376b, 0);
        this.f1616d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11577d.f42377c, 0);
        typedArrayObtainStyledAttributes.recycle();
        f1612i.mo46369e(c0313a, context, colorStateList, dimension, dimension2, f10);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        f1612i.mo46367c(this.f1619g, colorStateList);
    }
}
