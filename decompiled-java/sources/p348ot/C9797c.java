package p348ot;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import mt.C8383c;

/* JADX INFO: renamed from: ot.c */
/* JADX INFO: loaded from: classes3.dex */
public class C9797c extends MetricAffectingSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a */
    public final C8383c f36900a;

    /* JADX INFO: renamed from: b */
    public final Rect f36901b = AbstractC9802h.m39202b();

    /* JADX INFO: renamed from: c */
    public final Paint f36902c = AbstractC9802h.m39201a();

    public C9797c(@NonNull C8383c c8383c) {
        this.f36900a = c8383c;
    }

    /* JADX INFO: renamed from: a */
    public final void m39198a(TextPaint textPaint) {
        this.f36900a.m34119b(textPaint);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int width;
        this.f36902c.setStyle(Paint.Style.FILL);
        this.f36902c.setColor(this.f36900a.m34130n(paint));
        if (i11 > 0) {
            width = canvas.getWidth();
        } else {
            i10 -= canvas.getWidth();
            width = i10;
        }
        this.f36901b.set(i10, i12, width, i14);
        canvas.drawRect(this.f36901b, this.f36902c);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        return this.f36900a.m34131o();
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m39198a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m39198a(textPaint);
    }
}
