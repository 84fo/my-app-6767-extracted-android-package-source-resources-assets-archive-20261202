package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import bd.C1200o;
import id.C6502g;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6841j;
import p217jc.C6842k;
import p261l2.C7418b;
import p333od.C9636a;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialDivider extends View {

    /* JADX INFO: renamed from: f */
    public static final int f10247f = C6841j.f26550z;

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C6502g f10248a;

    /* JADX INFO: renamed from: b */
    public int f10249b;

    /* JADX INFO: renamed from: c */
    public int f10250c;

    /* JADX INFO: renamed from: d */
    public int f10251d;

    /* JADX INFO: renamed from: e */
    public int f10252e;

    public MaterialDivider(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26277C);
    }

    public int getDividerColor() {
        return this.f10250c;
    }

    public int getDividerInsetEnd() {
        return this.f10252e;
    }

    public int getDividerInsetStart() {
        return this.f10251d;
    }

    public int getDividerThickness() {
        return this.f10249b;
    }

    @Override // android.view.View
    public void onDraw(@NonNull Canvas canvas) {
        int width;
        int i10;
        super.onDraw(canvas);
        boolean z10 = C0400o0.m2308z(this) == 1;
        int i11 = z10 ? this.f10252e : this.f10251d;
        if (z10) {
            width = getWidth();
            i10 = this.f10251d;
        } else {
            width = getWidth();
            i10 = this.f10252e;
        }
        this.f10248a.setBounds(i11, 0, width - i10, getBottom() - getTop());
        this.f10248a.draw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i12 = this.f10249b;
            if (i12 > 0 && measuredHeight != i12) {
                measuredHeight = i12;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i10) {
        if (this.f10250c != i10) {
            this.f10250c = i10;
            this.f10248a.m27694a0(ColorStateList.valueOf(i10));
            invalidate();
        }
    }

    public void setDividerColorResource(int i10) {
        setDividerColor(C7418b.m30983c(getContext(), i10));
    }

    public void setDividerInsetEnd(int i10) {
        this.f10252e = i10;
    }

    public void setDividerInsetEndResource(int i10) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerInsetStart(int i10) {
        this.f10251d = i10;
    }

    public void setDividerInsetStartResource(int i10) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i10));
    }

    public void setDividerThickness(int i10) {
        if (this.f10249b != i10) {
            this.f10249b = i10;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i10) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i10));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialDivider(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int i11 = f10247f;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        this.f10248a = new C6502g();
        TypedArray typedArrayM6584i = C1200o.m6584i(context2, attributeSet, C6842k.f26762X3, i10, i11, new int[0]);
        this.f10249b = typedArrayM6584i.getDimensionPixelSize(C6842k.f26800b4, getResources().getDimensionPixelSize(C6835d.f26409z));
        this.f10251d = typedArrayM6584i.getDimensionPixelOffset(C6842k.f26790a4, 0);
        this.f10252e = typedArrayM6584i.getDimensionPixelOffset(C6842k.f26780Z3, 0);
        setDividerColor(C5155c.m24055a(context2, typedArrayM6584i, C6842k.f26771Y3).getDefaultColor());
        typedArrayM6584i.recycle();
    }
}
