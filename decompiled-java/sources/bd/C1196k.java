package bd;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: bd.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C1196k {

    /* JADX INFO: renamed from: n */
    public static final int f4993n = 1;

    /* JADX INFO: renamed from: a */
    public CharSequence f4994a;

    /* JADX INFO: renamed from: b */
    public final TextPaint f4995b;

    /* JADX INFO: renamed from: c */
    public final int f4996c;

    /* JADX INFO: renamed from: e */
    public int f4998e;

    /* JADX INFO: renamed from: l */
    public boolean f5005l;

    /* JADX INFO: renamed from: d */
    public int f4997d = 0;

    /* JADX INFO: renamed from: f */
    public Layout.Alignment f4999f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g */
    public int f5000g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h */
    public float f5001h = 0.0f;

    /* JADX INFO: renamed from: i */
    public float f5002i = 1.0f;

    /* JADX INFO: renamed from: j */
    public int f5003j = f4993n;

    /* JADX INFO: renamed from: k */
    public boolean f5004k = true;

    /* JADX INFO: renamed from: m */
    public TextUtils.TruncateAt f5006m = null;

    /* JADX INFO: renamed from: bd.k$a */
    public static class a extends Exception {
    }

    public C1196k(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f4994a = charSequence;
        this.f4995b = textPaint;
        this.f4996c = i10;
        this.f4998e = charSequence.length();
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static C1196k m6551b(@NonNull CharSequence charSequence, @NonNull TextPaint textPaint, int i10) {
        return new C1196k(charSequence, textPaint, i10);
    }

    /* JADX INFO: renamed from: a */
    public StaticLayout m6552a() {
        if (this.f4994a == null) {
            this.f4994a = BuildConfig.FLAVOR;
        }
        int iMax = Math.max(0, this.f4996c);
        CharSequence charSequenceEllipsize = this.f4994a;
        if (this.f5000g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f4995b, iMax, this.f5006m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f4998e);
        this.f4998e = iMin;
        if (this.f5005l && this.f5000g == 1) {
            this.f4999f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f4997d, iMin, this.f4995b, iMax);
        builderObtain.setAlignment(this.f4999f);
        builderObtain.setIncludePad(this.f5004k);
        builderObtain.setTextDirection(this.f5005l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f5006m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f5000g);
        float f10 = this.f5001h;
        if (f10 != 0.0f || this.f5002i != 1.0f) {
            builderObtain.setLineSpacing(f10, this.f5002i);
        }
        if (this.f5000g > 1) {
            builderObtain.setHyphenationFrequency(this.f5003j);
        }
        return builderObtain.build();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C1196k m6553c(@NonNull Layout.Alignment alignment) {
        this.f4999f = alignment;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public C1196k m6554d(TextUtils.TruncateAt truncateAt) {
        this.f5006m = truncateAt;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public C1196k m6555e(int i10) {
        this.f5003j = i10;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public C1196k m6556f(boolean z10) {
        this.f5004k = z10;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C1196k m6557g(boolean z10) {
        this.f5005l = z10;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public C1196k m6558h(float f10, float f11) {
        this.f5001h = f10;
        this.f5002i = f11;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C1196k m6559i(int i10) {
        this.f5000g = i10;
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public C1196k m6560j(InterfaceC1197l interfaceC1197l) {
        return this;
    }
}
