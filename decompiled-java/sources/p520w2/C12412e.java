package p520w2;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import p549x2.C12773b;

/* JADX INFO: renamed from: w2.e */
/* JADX INFO: loaded from: classes.dex */
public class C12412e implements Spannable {

    /* JADX INFO: renamed from: d */
    public static final Object f45644d = new Object();

    /* JADX INFO: renamed from: a */
    public final Spannable f45645a;

    /* JADX INFO: renamed from: b */
    public final a f45646b;

    /* JADX INFO: renamed from: c */
    public final PrecomputedText f45647c;

    /* JADX INFO: renamed from: a */
    public a m47948a() {
        return this.f45646b;
    }

    /* JADX INFO: renamed from: b */
    public PrecomputedText m47949b() {
        Spannable spannable = this.f45645a;
        if (C12409b.m47945a(spannable)) {
            return C12410c.m47946a(spannable);
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f45645a.charAt(i10);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f45645a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f45645a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f45645a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.f45647c.getSpans(i10, i11, cls) : (T[]) this.f45645a.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f45645a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f45645a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f45647c.removeSpan(obj);
        } else {
            this.f45645a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f45647c.setSpan(obj, i10, i11, i12);
        } else {
            this.f45645a.setSpan(obj, i10, i11, i12);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f45645a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f45645a.toString();
    }

    /* JADX INFO: renamed from: w2.e$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final TextPaint f45648a;

        /* JADX INFO: renamed from: b */
        public final TextDirectionHeuristic f45649b;

        /* JADX INFO: renamed from: c */
        public final int f45650c;

        /* JADX INFO: renamed from: d */
        public final int f45651d;

        /* JADX INFO: renamed from: e */
        public final PrecomputedText.Params f45652e;

        /* JADX INFO: renamed from: w2.e$a$a, reason: collision with other inner class name */
        public static class C14270a {

            /* JADX INFO: renamed from: a */
            public final TextPaint f45653a;

            /* JADX INFO: renamed from: c */
            public int f45655c = 1;

            /* JADX INFO: renamed from: d */
            public int f45656d = 1;

            /* JADX INFO: renamed from: b */
            public TextDirectionHeuristic f45654b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C14270a(TextPaint textPaint) {
                this.f45653a = textPaint;
            }

            /* JADX INFO: renamed from: a */
            public a m47955a() {
                return new a(this.f45653a, this.f45654b, this.f45655c, this.f45656d);
            }

            /* JADX INFO: renamed from: b */
            public C14270a m47956b(int i10) {
                this.f45655c = i10;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public C14270a m47957c(int i10) {
                this.f45656d = i10;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public C14270a m47958d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f45654b = textDirectionHeuristic;
                return this;
            }
        }

        public a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f45652e = C12411d.m47947a(textPaint).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f45652e = null;
            }
            this.f45648a = textPaint;
            this.f45649b = textDirectionHeuristic;
            this.f45650c = i10;
            this.f45651d = i11;
        }

        /* JADX INFO: renamed from: a */
        public boolean m47950a(a aVar) {
            if (this.f45650c != aVar.m47951b() || this.f45651d != aVar.m47952c() || this.f45648a.getTextSize() != aVar.m47954e().getTextSize() || this.f45648a.getTextScaleX() != aVar.m47954e().getTextScaleX() || this.f45648a.getTextSkewX() != aVar.m47954e().getTextSkewX() || this.f45648a.getLetterSpacing() != aVar.m47954e().getLetterSpacing() || !TextUtils.equals(this.f45648a.getFontFeatureSettings(), aVar.m47954e().getFontFeatureSettings()) || this.f45648a.getFlags() != aVar.m47954e().getFlags() || !this.f45648a.getTextLocales().equals(aVar.m47954e().getTextLocales())) {
                return false;
            }
            if (this.f45648a.getTypeface() == null) {
                return aVar.m47954e().getTypeface() == null;
            }
            return this.f45648a.getTypeface().equals(aVar.m47954e().getTypeface());
        }

        /* JADX INFO: renamed from: b */
        public int m47951b() {
            return this.f45650c;
        }

        /* JADX INFO: renamed from: c */
        public int m47952c() {
            return this.f45651d;
        }

        /* JADX INFO: renamed from: d */
        public TextDirectionHeuristic m47953d() {
            return this.f45649b;
        }

        /* JADX INFO: renamed from: e */
        public TextPaint m47954e() {
            return this.f45648a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m47950a(aVar) && this.f45649b == aVar.m47953d();
        }

        public int hashCode() {
            return C12773b.m48573b(Float.valueOf(this.f45648a.getTextSize()), Float.valueOf(this.f45648a.getTextScaleX()), Float.valueOf(this.f45648a.getTextSkewX()), Float.valueOf(this.f45648a.getLetterSpacing()), Integer.valueOf(this.f45648a.getFlags()), this.f45648a.getTextLocales(), this.f45648a.getTypeface(), Boolean.valueOf(this.f45648a.isElegantTextHeight()), this.f45649b, Integer.valueOf(this.f45650c), Integer.valueOf(this.f45651d));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f45648a.getTextSize());
            sb2.append(", textScaleX=" + this.f45648a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f45648a.getTextSkewX());
            sb2.append(", letterSpacing=" + this.f45648a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f45648a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f45648a.getTextLocales());
            sb2.append(", typeface=" + this.f45648a.getTypeface());
            sb2.append(", variationSettings=" + this.f45648a.getFontVariationSettings());
            sb2.append(", textDir=" + this.f45649b);
            sb2.append(", breakStrategy=" + this.f45650c);
            sb2.append(", hyphenationFrequency=" + this.f45651d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f45648a = params.getTextPaint();
            this.f45649b = params.getTextDirection();
            this.f45650c = params.getBreakStrategy();
            this.f45651d = params.getHyphenationFrequency();
            this.f45652e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
