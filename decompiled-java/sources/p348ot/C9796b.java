package p348ot;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import mt.C8383c;
import st.AbstractC11117c;

/* JADX INFO: renamed from: ot.b */
/* JADX INFO: loaded from: classes3.dex */
public class C9796b implements LeadingMarginSpan {

    /* JADX INFO: renamed from: f */
    public static final boolean f36894f = false;

    /* JADX INFO: renamed from: a */
    public C8383c f36895a;

    /* JADX INFO: renamed from: b */
    public final Paint f36896b = AbstractC9802h.m39201a();

    /* JADX INFO: renamed from: c */
    public final RectF f36897c = AbstractC9802h.m39203c();

    /* JADX INFO: renamed from: d */
    public final Rect f36898d = AbstractC9802h.m39202b();

    /* JADX INFO: renamed from: e */
    public final int f36899e;

    public C9796b(@NonNull C8383c c8383c, int i10) {
        this.f36895a = c8383c;
        this.f36899e = i10;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int iMin;
        int iMax;
        if (z10 && AbstractC11117c.m43757b(i15, charSequence, this)) {
            this.f36896b.set(paint);
            this.f36895a.m34124g(this.f36896b);
            int iSave = canvas.save();
            try {
                int iM34126j = this.f36895a.m34126j();
                int iM34128l = this.f36895a.m34128l((int) ((this.f36896b.descent() - this.f36896b.ascent()) + 0.5f));
                int i17 = (iM34126j - iM34128l) / 2;
                if (f36894f) {
                    int width = i11 < 0 ? i10 - (layout.getWidth() - (iM34126j * this.f36899e)) : (iM34126j * this.f36899e) - i10;
                    int i18 = i10 + (i17 * i11);
                    int i19 = (i11 * iM34128l) + i18;
                    int i20 = i11 * width;
                    iMin = Math.min(i18, i19) + i20;
                    iMax = Math.max(i18, i19) + i20;
                } else {
                    if (i11 <= 0) {
                        i10 -= iM34126j;
                    }
                    iMin = i10 + i17;
                    iMax = iMin + iM34128l;
                }
                int iDescent = (i13 + ((int) (((this.f36896b.descent() + this.f36896b.ascent()) / 2.0f) + 0.5f))) - (iM34128l / 2);
                int i21 = iM34128l + iDescent;
                int i22 = this.f36899e;
                if (i22 == 0 || i22 == 1) {
                    this.f36897c.set(iMin, iDescent, iMax, i21);
                    this.f36896b.setStyle(this.f36899e == 0 ? Paint.Style.FILL : Paint.Style.STROKE);
                    canvas.drawOval(this.f36897c, this.f36896b);
                } else {
                    this.f36898d.set(iMin, iDescent, iMax, i21);
                    this.f36896b.setStyle(Paint.Style.FILL);
                    canvas.drawRect(this.f36898d, this.f36896b);
                }
            } finally {
                canvas.restoreToCount(iSave);
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        return this.f36895a.m34126j();
    }
}
