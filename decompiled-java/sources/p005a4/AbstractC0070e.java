package p005a4;

import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.annotation.NonNull;
import p549x2.C12778g;

/* JADX INFO: renamed from: a4.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0070e extends ReplacementSpan {

    /* JADX INFO: renamed from: b */
    @NonNull
    public final C0074i f145b;

    /* JADX INFO: renamed from: a */
    public final Paint.FontMetricsInt f144a = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: c */
    public short f146c = -1;

    /* JADX INFO: renamed from: d */
    public short f147d = -1;

    /* JADX INFO: renamed from: e */
    public float f148e = 1.0f;

    public AbstractC0070e(@NonNull C0074i c0074i) {
        C12778g.m48588h(c0074i, "rasterizer cannot be null");
        this.f145b = c0074i;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C0074i m158a() {
        return this.f145b;
    }

    /* JADX INFO: renamed from: b */
    public final int m159b() {
        return this.f146c;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(@NonNull Paint paint, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f144a);
        Paint.FontMetricsInt fontMetricsInt2 = this.f144a;
        this.f148e = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f145b.m184e();
        this.f147d = (short) (this.f145b.m184e() * this.f148e);
        short sM188i = (short) (this.f145b.m188i() * this.f148e);
        this.f146c = sM188i;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f144a;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sM188i;
    }
}
