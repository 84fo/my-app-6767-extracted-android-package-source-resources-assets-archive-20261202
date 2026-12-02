package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0340d;

/* JADX INFO: renamed from: androidx.emoji2.text.b */
/* JADX INFO: loaded from: classes.dex */
public class C0669b implements C0670c.e {

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<StringBuilder> f2857b = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public final TextPaint f2858a;

    public C0669b() {
        TextPaint textPaint = new TextPaint();
        this.f2858a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    /* JADX INFO: renamed from: b */
    public static StringBuilder m3506b() {
        ThreadLocal<StringBuilder> threadLocal = f2857b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return threadLocal.get();
    }

    @Override // androidx.emoji2.text.C0670c.e
    /* JADX INFO: renamed from: a */
    public boolean mo3507a(@NonNull CharSequence charSequence, int i10, int i11, int i12) {
        StringBuilder sbM3506b = m3506b();
        sbM3506b.setLength(0);
        while (i10 < i11) {
            sbM3506b.append(charSequence.charAt(i10));
            i10++;
        }
        return C0340d.m1925a(this.f2858a, sbM3506b.toString());
    }
}
