package p348ot;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.annotation.NonNull;
import mt.C8383c;

/* JADX INFO: renamed from: ot.d */
/* JADX INFO: loaded from: classes3.dex */
public class C9798d extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a */
    public final C8383c f36903a;

    public C9798d(@NonNull C8383c c8383c) {
        this.f36903a = c8383c;
    }

    /* JADX INFO: renamed from: a */
    public final void m39199a(TextPaint textPaint) {
        this.f36903a.m34120c(textPaint);
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        m39199a(textPaint);
        textPaint.bgColor = this.f36903a.m34129m(textPaint);
    }

    @Override // android.text.style.MetricAffectingSpan
    public void updateMeasureState(TextPaint textPaint) {
        m39199a(textPaint);
    }
}
