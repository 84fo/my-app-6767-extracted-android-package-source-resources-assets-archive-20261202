package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import androidx.annotation.NonNull;
import p129fd.C5154b;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6842k;

/* JADX INFO: renamed from: com.google.android.material.datepicker.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C2655c {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final C2654b f10116a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C2654b f10117b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C2654b f10118c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final C2654b f10119d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final C2654b f10120e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final C2654b f10121f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final C2654b f10122g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final Paint f10123h;

    public C2655c(@NonNull Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C5154b.m24052d(context, C6833b.f26335z, C2661i.class.getCanonicalName()), C6842k.f26837f3);
        this.f10116a = C2654b.m12951a(context, typedArrayObtainStyledAttributes.getResourceId(C6842k.f26873j3, 0));
        this.f10122g = C2654b.m12951a(context, typedArrayObtainStyledAttributes.getResourceId(C6842k.f26855h3, 0));
        this.f10117b = C2654b.m12951a(context, typedArrayObtainStyledAttributes.getResourceId(C6842k.f26864i3, 0));
        this.f10118c = C2654b.m12951a(context, typedArrayObtainStyledAttributes.getResourceId(C6842k.f26882k3, 0));
        ColorStateList colorStateListM24055a = C5155c.m24055a(context, typedArrayObtainStyledAttributes, C6842k.f26891l3);
        this.f10119d = C2654b.m12951a(context, typedArrayObtainStyledAttributes.getResourceId(C6842k.f26909n3, 0));
        this.f10120e = C2654b.m12951a(context, typedArrayObtainStyledAttributes.getResourceId(C6842k.f26900m3, 0));
        this.f10121f = C2654b.m12951a(context, typedArrayObtainStyledAttributes.getResourceId(C6842k.f26918o3, 0));
        Paint paint = new Paint();
        this.f10123h = paint;
        paint.setColor(colorStateListM24055a.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
