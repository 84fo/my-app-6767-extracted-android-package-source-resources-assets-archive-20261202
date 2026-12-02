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
import st.AbstractC11117c;

/* JADX INFO: renamed from: ot.f */
/* JADX INFO: loaded from: classes3.dex */
public class C9800f extends MetricAffectingSpan implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a */
    public final C8383c f36904a;

    /* JADX INFO: renamed from: b */
    public final Rect f36905b = AbstractC9802h.m39202b();

    /* JADX INFO: renamed from: c */
    public final Paint f36906c = AbstractC9802h.m39201a();

    /* JADX INFO: renamed from: d */
    public final int f36907d;

    public C9800f(@NonNull C8383c c8383c, int i10) {
        this.f36904a = c8383c;
        this.f36907d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m39200a(TextPaint textPaint) {
        this.f36904a.m34122e(textPaint, this.f36907d);
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int width;
        int i17 = this.f36907d;
        if ((i17 == 1 || i17 == 2) && AbstractC11117c.m43756a(i16, charSequence, this)) {
            this.f36906c.set(paint);
            this.f36904a.m34121d(this.f36906c);
            float strokeWidth = this.f36906c.getStrokeWidth();
            if (strokeWidth > 0.0f) {
                int i18 = (int) ((i14 - strokeWidth) + 0.5f);
                if (i11 > 0) {
                    width = canvas.getWidth();
                } else {
                    width = i10;
                    i10 -= canvas.getWidth();
                }
                this.f36905b.set(i10, i18, width, i14);
                canvas.drawRect(this.f36905b, this.f36906c);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        return 0;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m39200a(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m39200a(textPaint);
    }
}
