package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import id.C6502g;
import id.C6506k;
import p129fd.C5155c;
import p217jc.C6842k;
import p549x2.C12778g;

/* JADX INFO: renamed from: com.google.android.material.datepicker.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C2654b {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final Rect f10110a;

    /* JADX INFO: renamed from: b */
    public final ColorStateList f10111b;

    /* JADX INFO: renamed from: c */
    public final ColorStateList f10112c;

    /* JADX INFO: renamed from: d */
    public final ColorStateList f10113d;

    /* JADX INFO: renamed from: e */
    public final int f10114e;

    /* JADX INFO: renamed from: f */
    public final C6506k f10115f;

    public C2654b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i10, C6506k c6506k, @NonNull Rect rect) {
        C12778g.m48584d(rect.left);
        C12778g.m48584d(rect.top);
        C12778g.m48584d(rect.right);
        C12778g.m48584d(rect.bottom);
        this.f10110a = rect;
        this.f10111b = colorStateList2;
        this.f10112c = colorStateList;
        this.f10113d = colorStateList3;
        this.f10114e = i10;
        this.f10115f = c6506k;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C2654b m12951a(@NonNull Context context, int i10) {
        C12778g.m48582b(i10 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, C6842k.f26927p3);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(C6842k.f26936q3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C6842k.f26954s3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C6842k.f26945r3, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(C6842k.f26963t3, 0));
        ColorStateList colorStateListM24055a = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26972u3);
        ColorStateList colorStateListM24055a2 = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f27017z3);
        ColorStateList colorStateListM24055a3 = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26999x3);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C6842k.f27008y3, 0);
        C6506k c6506kM27781m = C6506k.m27738b(context, typedArrayObtainStyledAttributes.getResourceId(C6842k.f26981v3, 0), typedArrayObtainStyledAttributes.getResourceId(C6842k.f26990w3, 0)).m27781m();
        typedArrayObtainStyledAttributes.recycle();
        return new C2654b(colorStateListM24055a, colorStateListM24055a2, colorStateListM24055a3, dimensionPixelSize, c6506kM27781m, rect);
    }

    /* JADX INFO: renamed from: b */
    public int m12952b() {
        return this.f10110a.bottom;
    }

    /* JADX INFO: renamed from: c */
    public int m12953c() {
        return this.f10110a.top;
    }

    /* JADX INFO: renamed from: d */
    public void m12954d(@NonNull TextView textView) {
        m12955e(textView, null, null);
    }

    /* JADX INFO: renamed from: e */
    public void m12955e(@NonNull TextView textView, ColorStateList colorStateList, ColorStateList colorStateList2) {
        C6502g c6502g = new C6502g();
        C6502g c6502g2 = new C6502g();
        c6502g.setShapeAppearanceModel(this.f10115f);
        c6502g2.setShapeAppearanceModel(this.f10115f);
        if (colorStateList == null) {
            colorStateList = this.f10112c;
        }
        c6502g.m27694a0(colorStateList);
        c6502g.m27704h0(this.f10114e, this.f10113d);
        if (colorStateList2 == null) {
            colorStateList2 = this.f10111b;
        }
        textView.setTextColor(colorStateList2);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f10111b.withAlpha(30), c6502g, c6502g2);
        Rect rect = this.f10110a;
        C0400o0.m2291q0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
