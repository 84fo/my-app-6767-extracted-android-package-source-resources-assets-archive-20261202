package p348ot;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.annotation.NonNull;
import mt.C8383c;

/* JADX INFO: renamed from: ot.a */
/* JADX INFO: loaded from: classes3.dex */
public class C9795a implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a */
    public final C8383c f36891a;

    /* JADX INFO: renamed from: b */
    public final Rect f36892b = AbstractC9802h.m39202b();

    /* JADX INFO: renamed from: c */
    public final Paint f36893c = AbstractC9802h.m39201a();

    public C9795a(@NonNull C8383c c8383c) {
        this.f36891a = c8383c;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int iM34127k = this.f36891a.m34127k();
        this.f36893c.set(paint);
        this.f36891a.m34118a(this.f36893c);
        int i17 = i11 * iM34127k;
        int i18 = i10 + i17;
        int i19 = i17 + i18;
        this.f36892b.set(Math.min(i18, i19), i12, Math.max(i18, i19), i14);
        canvas.drawRect(this.f36892b, this.f36893c);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        return this.f36891a.m34126j();
    }
}
