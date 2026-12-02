package p348ot;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import mt.C8383c;

/* JADX INFO: renamed from: ot.l */
/* JADX INFO: loaded from: classes3.dex */
public class C9806l implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a */
    public final C8383c f36919a;

    /* JADX INFO: renamed from: b */
    public final Rect f36920b = AbstractC9802h.m39202b();

    /* JADX INFO: renamed from: c */
    public final Paint f36921c = AbstractC9802h.m39201a();

    public C9806l(@NonNull C8383c c8383c) {
        this.f36919a = c8383c;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int width;
        int i17 = i12 + ((i14 - i12) / 2);
        this.f36921c.set(paint);
        this.f36919a.m34125h(this.f36921c);
        int strokeWidth = (int) ((((int) (this.f36921c.getStrokeWidth() + 0.5f)) / 2.0f) + 0.5f);
        if (i11 > 0) {
            width = canvas.getWidth();
        } else {
            width = i10;
            i10 -= canvas.getWidth();
        }
        this.f36920b.set(i10, i17 - strokeWidth, width, i17 + strokeWidth);
        canvas.drawRect(this.f36920b, this.f36921c);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        return 0;
    }
}
