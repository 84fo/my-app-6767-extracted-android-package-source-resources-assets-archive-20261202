package p348ot;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.LeadingMarginSpan;
import android.widget.TextView;
import androidx.annotation.NonNull;
import mt.C8383c;
import st.AbstractC11117c;

/* JADX INFO: renamed from: ot.i */
/* JADX INFO: loaded from: classes3.dex */
public class C9803i implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a */
    public final C8383c f36914a;

    /* JADX INFO: renamed from: b */
    public final String f36915b;

    /* JADX INFO: renamed from: c */
    public final Paint f36916c = AbstractC9802h.m39201a();

    /* JADX INFO: renamed from: d */
    public int f36917d;

    public C9803i(@NonNull C8383c c8383c, @NonNull String str) {
        this.f36914a = c8383c;
        this.f36915b = str;
    }

    /* JADX INFO: renamed from: a */
    public static void m39204a(@NonNull TextView textView, @NonNull CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            C9803i[] c9803iArr = (C9803i[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), C9803i.class);
            if (c9803iArr != null) {
                TextPaint paint = textView.getPaint();
                for (C9803i c9803i : c9803iArr) {
                    c9803i.f36917d = (int) (paint.measureText(c9803i.f36915b) + 0.5f);
                }
            }
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        if (z10 && AbstractC11117c.m43757b(i15, charSequence, this)) {
            this.f36916c.set(paint);
            this.f36914a.m34124g(this.f36916c);
            int iMeasureText = (int) (this.f36916c.measureText(this.f36915b) + 0.5f);
            int iM34126j = this.f36914a.m34126j();
            if (iMeasureText > iM34126j) {
                this.f36917d = iMeasureText;
                iM34126j = iMeasureText;
            } else {
                this.f36917d = 0;
            }
            canvas.drawText(this.f36915b, i11 > 0 ? (i10 + (iM34126j * i11)) - iMeasureText : i10 + (i11 * iM34126j) + (iM34126j - iMeasureText), i13, this.f36916c);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        return Math.max(this.f36917d, this.f36914a.m34126j());
    }
}
