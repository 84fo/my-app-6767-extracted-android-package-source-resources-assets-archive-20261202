package com.roblox.client.qrscanner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import bh.C1288m0;
import p261l2.C7418b;

/* JADX INFO: loaded from: classes2.dex */
public class CustomViewfinderView extends View {

    /* JADX INFO: renamed from: a */
    public final float f12099a;

    /* JADX INFO: renamed from: b */
    public final float f12100b;

    /* JADX INFO: renamed from: c */
    public final int f12101c;

    /* JADX INFO: renamed from: d */
    public final int f12102d;

    /* JADX INFO: renamed from: e */
    public final int f12103e;

    /* JADX INFO: renamed from: f */
    public final int f12104f;

    /* JADX INFO: renamed from: g */
    public int f12105g;

    /* JADX INFO: renamed from: h */
    public int f12106h;

    public CustomViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12099a = 16.0f;
        this.f12100b = 16.0f;
        this.f12101c = 400;
        this.f12102d = 80;
        this.f12103e = m15846a(16.0f, context);
        this.f12104f = m15846a(16.0f, context);
    }

    /* JADX INFO: renamed from: a */
    public final int m15846a(float f10, Context context) {
        return (int) (f10 * (context.getResources().getDisplayMetrics().densityDpi / 160));
    }

    /* JADX INFO: renamed from: b */
    public final void m15847b(Canvas canvas, Context context) {
        Rect rectM15850e = m15850e(context);
        int i10 = rectM15850e.left;
        int i11 = rectM15850e.top;
        int iWidth = rectM15850e.width();
        Paint paint = new Paint();
        paint.setColor(2130706432);
        float f10 = i11;
        canvas.drawRect(0.0f, 0.0f, this.f12105g, f10, paint);
        float f11 = i11 + iWidth;
        canvas.drawRect(0.0f, f10, i10, f11, paint);
        canvas.drawRect(i10 + iWidth, f10, this.f12105g, f11, paint);
        canvas.drawRect(0.0f, f11, this.f12105g, this.f12106h, paint);
    }

    /* JADX INFO: renamed from: c */
    public final void m15848c(Canvas canvas, Context context, int i10, Rect rect) {
        Drawable drawableM30986f = C7418b.m30986f(context, i10);
        drawableM30986f.setBounds(rect);
        drawableM30986f.draw(canvas);
    }

    /* JADX INFO: renamed from: d */
    public final void m15849d(Canvas canvas, Context context) {
        Rect rectM15850e = m15850e(context);
        int i10 = rectM15850e.left;
        int i11 = rectM15850e.top;
        int iWidth = rectM15850e.width();
        Rect rect = new Rect();
        rect.set(i10, i11, this.f12103e + i10, this.f12104f + i11);
        m15848c(canvas, context, C1288m0.f5215e, rect);
        int i12 = i10 + iWidth;
        rect.set(i12 - this.f12103e, i11, i12, this.f12104f + i11);
        m15848c(canvas, context, C1288m0.f5217g, rect);
        int i13 = i11 + iWidth;
        rect.set(i10, i13 - this.f12104f, this.f12103e + i10, i13);
        m15848c(canvas, context, C1288m0.f5214d, rect);
        rect.set(i12 - this.f12103e, i13 - this.f12104f, i12, i13);
        m15848c(canvas, context, C1288m0.f5216f, rect);
    }

    /* JADX INFO: renamed from: e */
    public final Rect m15850e(Context context) {
        int iM15846a = m15846a(80.0f, context);
        int iM15846a2 = m15846a(400.0f, context);
        int i10 = this.f12105g;
        int i11 = i10 - (iM15846a * 2);
        if (i11 > iM15846a2) {
            iM15846a = (i10 - iM15846a2) / 2;
        } else {
            iM15846a2 = i11;
        }
        int i12 = (this.f12106h - iM15846a2) / 2;
        return new Rect(iM15846a, i12, iM15846a + iM15846a2, iM15846a2 + i12);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Context context = getContext();
        this.f12105g = getWidth();
        this.f12106h = getHeight();
        m15847b(canvas, context);
        m15849d(canvas, context);
    }
}
