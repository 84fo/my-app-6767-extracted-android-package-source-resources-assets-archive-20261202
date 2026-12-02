package p353p0;

import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import java.util.Comparator;
import p518w0.C12393d;
import p549x2.C12778g;

/* JADX INFO: renamed from: p0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C9818a {

    /* JADX INFO: renamed from: a */
    public static final Rational f36961a = new Rational(4, 3);

    /* JADX INFO: renamed from: b */
    public static final Rational f36962b = new Rational(3, 4);

    /* JADX INFO: renamed from: c */
    public static final Rational f36963c = new Rational(16, 9);

    /* JADX INFO: renamed from: d */
    public static final Rational f36964d = new Rational(9, 16);

    /* JADX INFO: renamed from: p0.a$a */
    public static final class a implements Comparator<Rational> {

        /* JADX INFO: renamed from: a */
        public final Rational f36965a;

        /* JADX INFO: renamed from: b */
        public final RectF f36966b;

        /* JADX INFO: renamed from: c */
        public final Rational f36967c;

        public a(Rational rational, Rational rational2) {
            this.f36965a = rational;
            this.f36967c = rational2 == null ? new Rational(4, 3) : rational2;
            this.f36966b = m39236d(rational);
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            RectF rectFM39236d = m39236d(rational);
            RectF rectFM39236d2 = m39236d(rational2);
            boolean zM39237e = m39237e(rectFM39236d, this.f36966b);
            boolean zM39237e2 = m39237e(rectFM39236d2, this.f36966b);
            if (zM39237e && zM39237e2) {
                return (int) Math.signum(m39234b(rectFM39236d) - m39234b(rectFM39236d2));
            }
            if (zM39237e) {
                return -1;
            }
            if (zM39237e2) {
                return 1;
            }
            return -((int) Math.signum(m39235c(rectFM39236d, this.f36966b) - m39235c(rectFM39236d2, this.f36966b)));
        }

        /* JADX INFO: renamed from: b */
        public final float m39234b(RectF rectF) {
            return rectF.width() * rectF.height();
        }

        /* JADX INFO: renamed from: c */
        public final float m39235c(RectF rectF, RectF rectF2) {
            return (rectF.width() < rectF2.width() ? rectF.width() : rectF2.width()) * (rectF.height() < rectF2.height() ? rectF.height() : rectF2.height());
        }

        /* JADX INFO: renamed from: d */
        public final RectF m39236d(Rational rational) {
            if (rational.floatValue() == this.f36967c.floatValue()) {
                return new RectF(0.0f, 0.0f, this.f36967c.getNumerator(), this.f36967c.getDenominator());
            }
            return rational.floatValue() > this.f36967c.floatValue() ? new RectF(0.0f, 0.0f, this.f36967c.getNumerator(), (rational.getDenominator() * this.f36967c.getNumerator()) / rational.getNumerator()) : new RectF(0.0f, 0.0f, (rational.getNumerator() * this.f36967c.getDenominator()) / rational.getDenominator(), this.f36967c.getDenominator());
        }

        /* JADX INFO: renamed from: e */
        public final boolean m39237e(RectF rectF, RectF rectF2) {
            return rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m39229a(Size size, Rational rational) {
        return m39230b(size, rational, C12393d.f45578c);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m39230b(Size size, Rational rational, Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (C12393d.m47851c(size) >= C12393d.m47851c(size2)) {
            return m39231c(size, rational);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m39231c(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i10 = width % 16;
        if (i10 == 0 && height % 16 == 0) {
            return m39232d(Math.max(0, height + (-16)), width, rational) || m39232d(Math.max(0, width + (-16)), height, rational2);
        }
        if (i10 == 0) {
            return m39232d(height, width, rational);
        }
        if (height % 16 == 0) {
            return m39232d(width, height, rational2);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m39232d(int i10, int i11, Rational rational) {
        C12778g.m48581a(i11 % 16 == 0);
        double numerator = ((double) (i10 * rational.getNumerator())) / ((double) rational.getDenominator());
        return numerator > ((double) Math.max(0, i11 + (-16))) && numerator < ((double) (i11 + 16));
    }
}
