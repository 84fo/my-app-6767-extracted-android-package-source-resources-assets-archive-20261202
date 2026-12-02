package p005a4;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import androidx.annotation.NonNull;
import androidx.emoji2.text.C0670c;

/* JADX INFO: renamed from: a4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0075j extends AbstractC0070e {

    /* JADX INFO: renamed from: g */
    public static Paint f161g;

    /* JADX INFO: renamed from: f */
    public TextPaint f162f;

    public C0075j(@NonNull C0074i c0074i) {
        super(c0074i);
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public static Paint m193e() {
        if (f161g == null) {
            TextPaint textPaint = new TextPaint();
            f161g = textPaint;
            textPaint.setColor(C0670c.m3510c().m3515d());
            f161g.setStyle(Paint.Style.FILL);
        }
        return f161g;
    }

    /* JADX INFO: renamed from: c */
    public final TextPaint m194c(CharSequence charSequence, int i10, int i11, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i10, i11, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f162f;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f162f = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m195d(Canvas canvas, TextPaint textPaint, float f10, float f11, float f12, float f13) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f10, f12, f11, f13, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@NonNull Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, @NonNull Paint paint) {
        TextPaint textPaintM194c = m194c(charSequence, i10, i11, paint);
        if (textPaintM194c != null && textPaintM194c.bgColor != 0) {
            m195d(canvas, textPaintM194c, f10, f10 + m159b(), i12, i14);
        }
        Paint paint2 = textPaintM194c;
        if (C0670c.m3510c().m3517j()) {
            canvas.drawRect(f10, i12, f10 + m159b(), i14, m193e());
        }
        C0074i c0074iM158a = m158a();
        float f11 = i13;
        if (paint2 == null) {
            paint2 = paint;
        }
        c0074iM158a.m180a(canvas, f10, f11, paint2);
    }
}
