package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import bd.C1200o;
import p065d3.C3547d;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6841j;
import p217jc.C6842k;
import p333od.C9636a;
import p371q.C10198u;
import vc.C12025a;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialRadioButton extends C10198u {

    /* JADX INFO: renamed from: g */
    public static final int f10440g = C6841j.f26546v;

    /* JADX INFO: renamed from: h */
    public static final int[][] f10441h = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e */
    public ColorStateList f10442e;

    /* JADX INFO: renamed from: f */
    public boolean f10443f;

    public MaterialRadioButton(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C6833b.f26294T);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f10442e == null) {
            int iM46588d = C12025a.m46588d(this, C6833b.f26313g);
            int iM46588d2 = C12025a.m46588d(this, C6833b.f26319j);
            int iM46588d3 = C12025a.m46588d(this, C6833b.f26324o);
            int[][] iArr = f10441h;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = C12025a.m46594j(iM46588d3, iM46588d, 1.0f);
            iArr2[1] = C12025a.m46594j(iM46588d3, iM46588d2, 0.54f);
            iArr2[2] = C12025a.m46594j(iM46588d3, iM46588d2, 0.38f);
            iArr2[3] = C12025a.m46594j(iM46588d3, iM46588d2, 0.38f);
            this.f10442e = new ColorStateList(iArr, iArr2);
        }
        return this.f10442e;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f10443f && C3547d.m18801b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f10443f = z10;
        if (z10) {
            C3547d.m18803d(this, getMaterialThemeColorsTintList());
        } else {
            C3547d.m18803d(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(@NonNull Context context, AttributeSet attributeSet, int i10) {
        int i11 = f10440g;
        super(C9636a.m38607c(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayM6584i = C1200o.m6584i(context2, attributeSet, C6842k.f26810c4, i10, i11, new int[0]);
        if (typedArrayM6584i.hasValue(C6842k.f26820d4)) {
            C3547d.m18803d(this, C5155c.m24055a(context2, typedArrayM6584i, C6842k.f26820d4));
        }
        this.f10443f = typedArrayM6584i.getBoolean(C6842k.f26829e4, false);
        typedArrayM6584i.recycle();
    }
}
