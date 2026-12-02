package p360p7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p151g7.C5731h0;
import p151g7.C5732i;
import p151g7.InterfaceC5745o0;
import p191i7.C6431d;
import p212j7.AbstractC6735a;
import p212j7.C6738d;
import p212j7.C6749o;
import p212j7.C6751q;
import p289m7.C7891b;
import p289m7.C7892c;
import p289m7.C7893d;
import p304n7.C8634a;
import p304n7.C8635b;
import p304n7.C8637d;
import p304n7.C8644k;
import p304n7.C8645l;
import p304n7.C8646m;
import p327o7.C9117q;
import p327o7.EnumC9121u;
import p454t7.C11193b;
import p454t7.C11204m;
import p472u7.C11672c;
import p519w1.C12402g;

/* JADX INFO: renamed from: p7.i */
/* JADX INFO: loaded from: classes3.dex */
public class C9974i extends AbstractC9967b {

    /* JADX INFO: renamed from: E */
    public final StringBuilder f37593E;

    /* JADX INFO: renamed from: F */
    public final RectF f37594F;

    /* JADX INFO: renamed from: G */
    public final Matrix f37595G;

    /* JADX INFO: renamed from: H */
    public final Paint f37596H;

    /* JADX INFO: renamed from: I */
    public final Paint f37597I;

    /* JADX INFO: renamed from: J */
    public final Map<C7893d, List<C6431d>> f37598J;

    /* JADX INFO: renamed from: K */
    public final C12402g<String> f37599K;

    /* JADX INFO: renamed from: L */
    public final List<d> f37600L;

    /* JADX INFO: renamed from: M */
    public final C6749o f37601M;

    /* JADX INFO: renamed from: N */
    public final C5731h0 f37602N;

    /* JADX INFO: renamed from: O */
    public final C5732i f37603O;

    /* JADX INFO: renamed from: P */
    public EnumC9121u f37604P;

    /* JADX INFO: renamed from: Q */
    public AbstractC6735a<Integer, Integer> f37605Q;

    /* JADX INFO: renamed from: R */
    public AbstractC6735a<Integer, Integer> f37606R;

    /* JADX INFO: renamed from: S */
    public AbstractC6735a<Integer, Integer> f37607S;

    /* JADX INFO: renamed from: T */
    public AbstractC6735a<Integer, Integer> f37608T;

    /* JADX INFO: renamed from: U */
    public AbstractC6735a<Float, Float> f37609U;

    /* JADX INFO: renamed from: V */
    public AbstractC6735a<Float, Float> f37610V;

    /* JADX INFO: renamed from: W */
    public AbstractC6735a<Float, Float> f37611W;

    /* JADX INFO: renamed from: X */
    public AbstractC6735a<Float, Float> f37612X;

    /* JADX INFO: renamed from: Y */
    public AbstractC6735a<Integer, Integer> f37613Y;

    /* JADX INFO: renamed from: Z */
    public AbstractC6735a<Float, Float> f37614Z;

    /* JADX INFO: renamed from: a0 */
    public AbstractC6735a<Typeface, Typeface> f37615a0;

    /* JADX INFO: renamed from: b0 */
    public AbstractC6735a<Integer, Integer> f37616b0;

    /* JADX INFO: renamed from: c0 */
    public AbstractC6735a<Integer, Integer> f37617c0;

    /* JADX INFO: renamed from: d0 */
    public AbstractC6735a<Integer, Integer> f37618d0;

    /* JADX INFO: renamed from: p7.i$a */
    public class a extends Paint {
        public a(int i10) {
            super(i10);
            setStyle(Paint.Style.FILL);
        }
    }

    /* JADX INFO: renamed from: p7.i$b */
    public class b extends Paint {
        public b(int i10) {
            super(i10);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* JADX INFO: renamed from: p7.i$c */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37621a;

        static {
            int[] iArr = new int[C7891b.a.values().length];
            f37621a = iArr;
            try {
                iArr[C7891b.a.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37621a[C7891b.a.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37621a[C7891b.a.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C9974i(C5731h0 c5731h0, C9970e c9970e) {
        C8645l c8645l;
        C8645l c8645l2;
        C8637d c8637d;
        C8645l c8645l3;
        C8637d c8637d2;
        C8645l c8645l4;
        C8637d c8637d3;
        C8646m c8646m;
        C8637d c8637d4;
        C8646m c8646m2;
        C8635b c8635b;
        C8646m c8646m3;
        C8635b c8635b2;
        C8646m c8646m4;
        C8634a c8634a;
        C8646m c8646m5;
        C8634a c8634a2;
        super(c5731h0, c9970e);
        this.f37593E = new StringBuilder(2);
        this.f37594F = new RectF();
        this.f37595G = new Matrix();
        this.f37596H = new a(1);
        this.f37597I = new b(1);
        this.f37598J = new HashMap();
        this.f37599K = new C12402g<>();
        this.f37600L = new ArrayList();
        this.f37604P = EnumC9121u.INDEX;
        this.f37602N = c5731h0;
        this.f37603O = c9970e.m39829c();
        C6749o c6749oMo35562a = c9970e.m39846t().mo35562a();
        this.f37601M = c6749oMo35562a;
        c6749oMo35562a.m28603a(this);
        m39809j(c6749oMo35562a);
        C8644k c8644kM39847u = c9970e.m39847u();
        if (c8644kM39847u != null && (c8646m5 = c8644kM39847u.f33065a) != null && (c8634a2 = c8646m5.f33071a) != null) {
            AbstractC6735a<Integer, Integer> abstractC6735aMo35562a = c8634a2.mo35562a();
            this.f37605Q = abstractC6735aMo35562a;
            abstractC6735aMo35562a.m28603a(this);
            m39809j(this.f37605Q);
        }
        if (c8644kM39847u != null && (c8646m4 = c8644kM39847u.f33065a) != null && (c8634a = c8646m4.f33072b) != null) {
            AbstractC6735a<Integer, Integer> abstractC6735aMo35562a2 = c8634a.mo35562a();
            this.f37607S = abstractC6735aMo35562a2;
            abstractC6735aMo35562a2.m28603a(this);
            m39809j(this.f37607S);
        }
        if (c8644kM39847u != null && (c8646m3 = c8644kM39847u.f33065a) != null && (c8635b2 = c8646m3.f33073c) != null) {
            C6738d c6738dMo35562a = c8635b2.mo35562a();
            this.f37609U = c6738dMo35562a;
            c6738dMo35562a.m28603a(this);
            m39809j(this.f37609U);
        }
        if (c8644kM39847u != null && (c8646m2 = c8644kM39847u.f33065a) != null && (c8635b = c8646m2.f33074d) != null) {
            C6738d c6738dMo35562a2 = c8635b.mo35562a();
            this.f37611W = c6738dMo35562a2;
            c6738dMo35562a2.m28603a(this);
            m39809j(this.f37611W);
        }
        if (c8644kM39847u != null && (c8646m = c8644kM39847u.f33065a) != null && (c8637d4 = c8646m.f33075e) != null) {
            AbstractC6735a<Integer, Integer> abstractC6735aMo35562a3 = c8637d4.mo35562a();
            this.f37613Y = abstractC6735aMo35562a3;
            abstractC6735aMo35562a3.m28603a(this);
            m39809j(this.f37613Y);
        }
        if (c8644kM39847u != null && (c8645l4 = c8644kM39847u.f33066b) != null && (c8637d3 = c8645l4.f33067a) != null) {
            AbstractC6735a<Integer, Integer> abstractC6735aMo35562a4 = c8637d3.mo35562a();
            this.f37616b0 = abstractC6735aMo35562a4;
            abstractC6735aMo35562a4.m28603a(this);
            m39809j(this.f37616b0);
        }
        if (c8644kM39847u != null && (c8645l3 = c8644kM39847u.f33066b) != null && (c8637d2 = c8645l3.f33068b) != null) {
            AbstractC6735a<Integer, Integer> abstractC6735aMo35562a5 = c8637d2.mo35562a();
            this.f37617c0 = abstractC6735aMo35562a5;
            abstractC6735aMo35562a5.m28603a(this);
            m39809j(this.f37617c0);
        }
        if (c8644kM39847u != null && (c8645l2 = c8644kM39847u.f33066b) != null && (c8637d = c8645l2.f33069c) != null) {
            AbstractC6735a<Integer, Integer> abstractC6735aMo35562a6 = c8637d.mo35562a();
            this.f37618d0 = abstractC6735aMo35562a6;
            abstractC6735aMo35562a6.m28603a(this);
            m39809j(this.f37618d0);
        }
        if (c8644kM39847u == null || (c8645l = c8644kM39847u.f33066b) == null) {
            return;
        }
        this.f37604P = c8645l.f33070d;
    }

    /* JADX INFO: renamed from: Q */
    public final String m39855Q(String str, int i10) {
        int iCodePointAt = str.codePointAt(i10);
        int iCharCount = Character.charCount(iCodePointAt) + i10;
        while (iCharCount < str.length()) {
            int iCodePointAt2 = str.codePointAt(iCharCount);
            if (!m39870f0(iCodePointAt2)) {
                break;
            }
            iCharCount += Character.charCount(iCodePointAt2);
            iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
        }
        long j10 = iCodePointAt;
        if (this.f37599K.m47880c(j10)) {
            return this.f37599K.m47881e(j10);
        }
        this.f37593E.setLength(0);
        while (i10 < iCharCount) {
            int iCodePointAt3 = str.codePointAt(i10);
            this.f37593E.appendCodePoint(iCodePointAt3);
            i10 += Character.charCount(iCodePointAt3);
        }
        String string = this.f37593E.toString();
        this.f37599K.m47884k(j10, string);
        return string;
    }

    /* JADX INFO: renamed from: R */
    public final void m39856R(C7891b c7891b, int i10, int i11) {
        AbstractC6735a<Integer, Integer> abstractC6735a = this.f37606R;
        if (abstractC6735a != null) {
            this.f37596H.setColor(abstractC6735a.mo28610h().intValue());
        } else if (this.f37605Q == null || !m39869e0(i11)) {
            this.f37596H.setColor(c7891b.f29853h);
        } else {
            this.f37596H.setColor(this.f37605Q.mo28610h().intValue());
        }
        AbstractC6735a<Integer, Integer> abstractC6735a2 = this.f37608T;
        if (abstractC6735a2 != null) {
            this.f37597I.setColor(abstractC6735a2.mo28610h().intValue());
        } else if (this.f37607S == null || !m39869e0(i11)) {
            this.f37597I.setColor(c7891b.f29854i);
        } else {
            this.f37597I.setColor(this.f37607S.mo28610h().intValue());
        }
        int iIntValue = 100;
        int iIntValue2 = this.f37517x.m28666h() == null ? 100 : this.f37517x.m28666h().mo28610h().intValue();
        if (this.f37613Y != null && m39869e0(i11)) {
            iIntValue = this.f37613Y.mo28610h().intValue();
        }
        int iRound = Math.round(((((iIntValue2 * 255.0f) / 100.0f) * (iIntValue / 100.0f)) * i10) / 255.0f);
        this.f37596H.setAlpha(iRound);
        this.f37597I.setAlpha(iRound);
        AbstractC6735a<Float, Float> abstractC6735a3 = this.f37610V;
        if (abstractC6735a3 != null) {
            this.f37597I.setStrokeWidth(abstractC6735a3.mo28610h().floatValue());
        } else if (this.f37609U == null || !m39869e0(i11)) {
            this.f37597I.setStrokeWidth(c7891b.f29855j * C11204m.m44119e());
        } else {
            this.f37597I.setStrokeWidth(this.f37609U.mo28610h().floatValue());
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m39857S(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    /* JADX INFO: renamed from: T */
    public final void m39858T(C7893d c7893d, float f10, C7891b c7891b, Canvas canvas, int i10, int i11) {
        m39856R(c7891b, i11, i10);
        List<C6431d> listM39866b0 = m39866b0(c7893d);
        for (int i12 = 0; i12 < listM39866b0.size(); i12++) {
            Path pathMo27564x = listM39866b0.get(i12).mo27564x();
            pathMo27564x.computeBounds(this.f37594F, false);
            this.f37595G.reset();
            this.f37595G.preTranslate(0.0f, (-c7891b.f29852g) * C11204m.m44119e());
            this.f37595G.preScale(f10, f10);
            pathMo27564x.transform(this.f37595G);
            if (c7891b.f29856k) {
                m39861W(pathMo27564x, this.f37596H, canvas);
                m39861W(pathMo27564x, this.f37597I, canvas);
            } else {
                m39861W(pathMo27564x, this.f37597I, canvas);
                m39861W(pathMo27564x, this.f37596H, canvas);
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m39859U(String str, C7891b c7891b, Canvas canvas, int i10, int i11) {
        m39856R(c7891b, i11, i10);
        if (c7891b.f29856k) {
            m39857S(str, this.f37596H, canvas);
            m39857S(str, this.f37597I, canvas);
        } else {
            m39857S(str, this.f37597I, canvas);
            m39857S(str, this.f37596H, canvas);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m39860V(String str, C7891b c7891b, Canvas canvas, float f10, int i10, int i11) {
        int length = 0;
        while (length < str.length()) {
            String strM39855Q = m39855Q(str, length);
            C7891b c7891b2 = c7891b;
            Canvas canvas2 = canvas;
            m39859U(strM39855Q, c7891b2, canvas2, i10 + length, i11);
            canvas2.translate(this.f37596H.measureText(strM39855Q) + f10, 0.0f);
            length += strM39855Q.length();
            c7891b = c7891b2;
            canvas = canvas2;
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m39861W(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    /* JADX INFO: renamed from: X */
    public final void m39862X(String str, C7891b c7891b, C7892c c7892c, Canvas canvas, float f10, float f11, float f12, int i10) {
        C7891b c7891b2;
        Canvas canvas2;
        float f13;
        int i11;
        int i12 = 0;
        while (i12 < str.length()) {
            C7893d c7893dM47912e = this.f37603O.m25857c().m47912e(C7893d.m32385c(str.charAt(i12), c7892c.m32380a(), c7892c.m32382c()));
            if (c7893dM47912e == null) {
                c7891b2 = c7891b;
                canvas2 = canvas;
                f13 = f11;
                i11 = i10;
            } else {
                c7891b2 = c7891b;
                canvas2 = canvas;
                f13 = f11;
                i11 = i10;
                m39858T(c7893dM47912e, f13, c7891b2, canvas2, i12, i11);
                canvas2.translate((((float) c7893dM47912e.m32387b()) * f13 * C11204m.m44119e()) + f12, 0.0f);
            }
            i12++;
            f11 = f13;
            c7891b = c7891b2;
            canvas = canvas2;
            i10 = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0088  */
    /* JADX WARN: Code duplicated, block: B:20:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x0095  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e3  */
    /* JADX INFO: renamed from: Y */
    public final void m39863Y(C7891b c7891b, C7892c c7892c, Canvas canvas, int i10) {
        float fFloatValue;
        float fM44119e;
        List<String> listM39867c0;
        int size;
        int i11;
        int i12;
        int length;
        PointF pointF;
        float f10;
        float f11;
        List<d> listM39872h0;
        int i13;
        d dVar;
        float fMeasureText;
        float f12;
        int i14;
        C9974i c9974i = this;
        C7891b c7891b2 = c7891b;
        C7892c c7892c2 = c7892c;
        Typeface typefaceM39868d0 = c9974i.m39868d0(c7892c2);
        if (typefaceM39868d0 == null) {
            return;
        }
        String str = c7891b2.f29846a;
        c9974i.f37602N.m25818a0();
        c9974i.f37596H.setTypeface(typefaceM39868d0);
        AbstractC6735a<Float, Float> abstractC6735a = c9974i.f37614Z;
        float fFloatValue2 = abstractC6735a != null ? abstractC6735a.mo28610h().floatValue() : c7891b2.f29848c;
        c9974i.f37596H.setTextSize(C11204m.m44119e() * fFloatValue2);
        c9974i.f37597I.setTypeface(c9974i.f37596H.getTypeface());
        c9974i.f37597I.setTextSize(c9974i.f37596H.getTextSize());
        float f13 = c7891b2.f29850e / 10.0f;
        AbstractC6735a<Float, Float> abstractC6735a2 = c9974i.f37612X;
        if (abstractC6735a2 == null) {
            AbstractC6735a<Float, Float> abstractC6735a3 = c9974i.f37611W;
            if (abstractC6735a3 != null) {
                fFloatValue = abstractC6735a3.mo28610h().floatValue();
            }
            fM44119e = ((f13 * C11204m.m44119e()) * fFloatValue2) / 100.0f;
            listM39867c0 = c9974i.m39867c0(str);
            size = listM39867c0.size();
            i11 = -1;
            i12 = 0;
            length = 0;
            while (i12 < size) {
                String str2 = listM39867c0.get(i12);
                pointF = c7891b2.f29858m;
                if (pointF == null) {
                    f10 = 0.0f;
                } else {
                    f10 = pointF.x;
                }
                f11 = fM44119e;
                listM39872h0 = c9974i.m39872h0(str2, f10, c7892c2, 0.0f, f11, false);
                i13 = 0;
                while (i13 < listM39872h0.size()) {
                    dVar = listM39872h0.get(i13);
                    i11++;
                    canvas.save();
                    if (c9974i.f37601M != null && c9974i.f37614Z == null && c9974i.f37612X == null) {
                        fMeasureText = dVar.f37623b;
                    } else {
                        fMeasureText = c9974i.f37596H.measureText(dVar.f37622a);
                    }
                    if (c9974i.m39871g0(canvas, c7891b2, i11, fMeasureText)) {
                        f12 = f11;
                        i14 = length;
                        c9974i.m39860V(dVar.f37622a, c7891b2, canvas, f12, i14, i10);
                    } else {
                        f12 = f11;
                        i14 = length;
                    }
                    length = i14 + dVar.f37622a.length();
                    canvas.restore();
                    i13++;
                    c9974i = this;
                    c7891b2 = c7891b;
                    f11 = f12;
                }
                fM44119e = f11;
                i12++;
                c9974i = this;
                c7891b2 = c7891b;
                c7892c2 = c7892c;
            }
        }
        fFloatValue = abstractC6735a2.mo28610h().floatValue();
        f13 += fFloatValue;
        fM44119e = ((f13 * C11204m.m44119e()) * fFloatValue2) / 100.0f;
        listM39867c0 = c9974i.m39867c0(str);
        size = listM39867c0.size();
        i11 = -1;
        i12 = 0;
        length = 0;
        while (i12 < size) {
            String str3 = listM39867c0.get(i12);
            pointF = c7891b2.f29858m;
            if (pointF == null) {
                f10 = 0.0f;
            } else {
                f10 = pointF.x;
            }
            f11 = fM44119e;
            listM39872h0 = c9974i.m39872h0(str3, f10, c7892c2, 0.0f, f11, false);
            i13 = 0;
            while (i13 < listM39872h0.size()) {
                dVar = listM39872h0.get(i13);
                i11++;
                canvas.save();
                if (c9974i.f37601M != null) {
                    fMeasureText = c9974i.f37596H.measureText(dVar.f37622a);
                } else {
                    fMeasureText = c9974i.f37596H.measureText(dVar.f37622a);
                }
                if (c9974i.m39871g0(canvas, c7891b2, i11, fMeasureText)) {
                    f12 = f11;
                    i14 = length;
                    c9974i.m39860V(dVar.f37622a, c7891b2, canvas, f12, i14, i10);
                } else {
                    f12 = f11;
                    i14 = length;
                }
                length = i14 + dVar.f37622a.length();
                canvas.restore();
                i13++;
                c9974i = this;
                c7891b2 = c7891b;
                f11 = f12;
            }
            fM44119e = f11;
            i12++;
            c9974i = this;
            c7891b2 = c7891b;
            c7892c2 = c7892c;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053  */
    /* JADX WARN: Code duplicated, block: B:18:0x005d  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:26:0x0098  */
    /* JADX INFO: renamed from: Z */
    public final void m39864Z(C7891b c7891b, Matrix matrix, C7892c c7892c, Canvas canvas, int i10) {
        float fFloatValue;
        float f10;
        int i11;
        int i12;
        PointF pointF;
        float f11;
        List<d> listM39872h0;
        int i13;
        d dVar;
        float f12;
        float f13;
        C9974i c9974i = this;
        C7891b c7891b2 = c7891b;
        AbstractC6735a<Float, Float> abstractC6735a = c9974i.f37614Z;
        float fFloatValue2 = (abstractC6735a != null ? abstractC6735a.mo28610h().floatValue() : c7891b2.f29848c) / 100.0f;
        float fM44121g = C11204m.m44121g(matrix);
        List<String> listM39867c0 = c9974i.m39867c0(c7891b2.f29846a);
        int size = listM39867c0.size();
        float f14 = c7891b2.f29850e / 10.0f;
        AbstractC6735a<Float, Float> abstractC6735a2 = c9974i.f37612X;
        if (abstractC6735a2 == null) {
            AbstractC6735a<Float, Float> abstractC6735a3 = c9974i.f37611W;
            if (abstractC6735a3 != null) {
                fFloatValue = abstractC6735a3.mo28610h().floatValue();
            }
            f10 = f14;
            i11 = -1;
            i12 = 0;
            while (i12 < size) {
                String str = listM39867c0.get(i12);
                pointF = c7891b2.f29858m;
                if (pointF == null) {
                    f11 = 0.0f;
                } else {
                    f11 = pointF.x;
                }
                listM39872h0 = c9974i.m39872h0(str, f11, c7892c, fFloatValue2, f10, true);
                i13 = 0;
                while (i13 < listM39872h0.size()) {
                    dVar = listM39872h0.get(i13);
                    i11++;
                    canvas.save();
                    if (c9974i.m39871g0(canvas, c7891b2, i11, dVar.f37623b)) {
                        float f15 = fFloatValue2;
                        C7891b c7891b3 = c7891b2;
                        f12 = f10;
                        f13 = fM44121g;
                        c9974i.m39862X(dVar.f37622a, c7891b3, c7892c, canvas, f13, f15, f12, i10);
                        fFloatValue2 = f15;
                    } else {
                        f12 = f10;
                        f13 = fM44121g;
                    }
                    canvas.restore();
                    i13++;
                    c9974i = this;
                    fM44121g = f13;
                    f10 = f12;
                    c7891b2 = c7891b;
                }
                i12++;
                c9974i = this;
                f10 = f10;
                c7891b2 = c7891b;
            }
        }
        fFloatValue = abstractC6735a2.mo28610h().floatValue();
        f14 += fFloatValue;
        f10 = f14;
        i11 = -1;
        i12 = 0;
        while (i12 < size) {
            String str2 = listM39867c0.get(i12);
            pointF = c7891b2.f29858m;
            if (pointF == null) {
                f11 = 0.0f;
            } else {
                f11 = pointF.x;
            }
            listM39872h0 = c9974i.m39872h0(str2, f11, c7892c, fFloatValue2, f10, true);
            i13 = 0;
            while (i13 < listM39872h0.size()) {
                dVar = listM39872h0.get(i13);
                i11++;
                canvas.save();
                if (c9974i.m39871g0(canvas, c7891b2, i11, dVar.f37623b)) {
                    float f16 = fFloatValue2;
                    C7891b c7891b4 = c7891b2;
                    f12 = f10;
                    f13 = fM44121g;
                    c9974i.m39862X(dVar.f37622a, c7891b4, c7892c, canvas, f13, f16, f12, i10);
                    fFloatValue2 = f16;
                } else {
                    f12 = f10;
                    f13 = fM44121g;
                }
                canvas.restore();
                i13++;
                c9974i = this;
                fM44121g = f13;
                f10 = f12;
                c7891b2 = c7891b;
            }
            i12++;
            c9974i = this;
            f10 = f10;
            c7891b2 = c7891b;
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final d m39865a0(int i10) {
        for (int size = this.f37600L.size(); size < i10; size++) {
            this.f37600L.add(new d(null));
        }
        return this.f37600L.get(i10 - 1);
    }

    /* JADX INFO: renamed from: b0 */
    public final List<C6431d> m39866b0(C7893d c7893d) {
        if (this.f37598J.containsKey(c7893d)) {
            return this.f37598J.get(c7893d);
        }
        List<C9117q> listM32386a = c7893d.m32386a();
        int size = listM32386a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new C6431d(this.f37602N, this, listM32386a.get(i10), this.f37603O));
        }
        this.f37598J.put(c7893d, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: c0 */
    public final List<String> m39867c0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    /* JADX INFO: renamed from: d0 */
    public final Typeface m39868d0(C7892c c7892c) {
        Typeface typefaceMo28610h;
        AbstractC6735a<Typeface, Typeface> abstractC6735a = this.f37615a0;
        if (abstractC6735a != null && (typefaceMo28610h = abstractC6735a.mo28610h()) != null) {
            return typefaceMo28610h;
        }
        Typeface typefaceM25819b0 = this.f37602N.m25819b0(c7892c);
        return typefaceM25819b0 != null ? typefaceM25819b0 : c7892c.m32383d();
    }

    @Override // p360p7.AbstractC9967b, p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        super.mo27550e(t8, c11672c);
        if (t8 == InterfaceC5745o0.f22717a) {
            AbstractC6735a<Integer, Integer> abstractC6735a = this.f37606R;
            if (abstractC6735a != null) {
                m39801I(abstractC6735a);
            }
            if (c11672c == null) {
                this.f37606R = null;
                return;
            }
            C6751q c6751q = new C6751q(c11672c);
            this.f37606R = c6751q;
            c6751q.m28603a(this);
            m39809j(this.f37606R);
            return;
        }
        if (t8 == InterfaceC5745o0.f22718b) {
            AbstractC6735a<Integer, Integer> abstractC6735a2 = this.f37608T;
            if (abstractC6735a2 != null) {
                m39801I(abstractC6735a2);
            }
            if (c11672c == null) {
                this.f37608T = null;
                return;
            }
            C6751q c6751q2 = new C6751q(c11672c);
            this.f37608T = c6751q2;
            c6751q2.m28603a(this);
            m39809j(this.f37608T);
            return;
        }
        if (t8 == InterfaceC5745o0.f22735s) {
            AbstractC6735a<Float, Float> abstractC6735a3 = this.f37610V;
            if (abstractC6735a3 != null) {
                m39801I(abstractC6735a3);
            }
            if (c11672c == null) {
                this.f37610V = null;
                return;
            }
            C6751q c6751q3 = new C6751q(c11672c);
            this.f37610V = c6751q3;
            c6751q3.m28603a(this);
            m39809j(this.f37610V);
            return;
        }
        if (t8 == InterfaceC5745o0.f22736t) {
            AbstractC6735a<Float, Float> abstractC6735a4 = this.f37612X;
            if (abstractC6735a4 != null) {
                m39801I(abstractC6735a4);
            }
            if (c11672c == null) {
                this.f37612X = null;
                return;
            }
            C6751q c6751q4 = new C6751q(c11672c);
            this.f37612X = c6751q4;
            c6751q4.m28603a(this);
            m39809j(this.f37612X);
            return;
        }
        if (t8 == InterfaceC5745o0.f22706F) {
            AbstractC6735a<Float, Float> abstractC6735a5 = this.f37614Z;
            if (abstractC6735a5 != null) {
                m39801I(abstractC6735a5);
            }
            if (c11672c == null) {
                this.f37614Z = null;
                return;
            }
            C6751q c6751q5 = new C6751q(c11672c);
            this.f37614Z = c6751q5;
            c6751q5.m28603a(this);
            m39809j(this.f37614Z);
            return;
        }
        if (t8 != InterfaceC5745o0.f22713M) {
            if (t8 == InterfaceC5745o0.f22715O) {
                this.f37601M.m28657s(c11672c);
                return;
            }
            return;
        }
        AbstractC6735a<Typeface, Typeface> abstractC6735a6 = this.f37615a0;
        if (abstractC6735a6 != null) {
            m39801I(abstractC6735a6);
        }
        if (c11672c == null) {
            this.f37615a0 = null;
            return;
        }
        C6751q c6751q6 = new C6751q(c11672c);
        this.f37615a0 = c6751q6;
        c6751q6.m28603a(this);
        m39809j(this.f37615a0);
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m39869e0(int i10) {
        int length = this.f37601M.mo28610h().f29846a.length();
        AbstractC6735a<Integer, Integer> abstractC6735a = this.f37616b0;
        if (abstractC6735a == null || this.f37617c0 == null) {
            return true;
        }
        int iMin = Math.min(abstractC6735a.mo28610h().intValue(), this.f37617c0.mo28610h().intValue());
        int iMax = Math.max(this.f37616b0.mo28610h().intValue(), this.f37617c0.mo28610h().intValue());
        AbstractC6735a<Integer, Integer> abstractC6735a2 = this.f37618d0;
        if (abstractC6735a2 != null) {
            int iIntValue = abstractC6735a2.mo28610h().intValue();
            iMin += iIntValue;
            iMax += iIntValue;
        }
        if (this.f37604P == EnumC9121u.INDEX) {
            return i10 >= iMin && i10 < iMax;
        }
        float f10 = (i10 / length) * 100.0f;
        return f10 >= ((float) iMin) && f10 < ((float) iMax);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m39870f0(int i10) {
        return Character.getType(i10) == 16 || Character.getType(i10) == 27 || Character.getType(i10) == 6 || Character.getType(i10) == 28 || Character.getType(i10) == 8 || Character.getType(i10) == 19;
    }

    @Override // p360p7.AbstractC9967b, p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        super.mo27551g(rectF, matrix, z10);
        rectF.set(0.0f, 0.0f, this.f37603O.m25856b().width(), this.f37603O.m25856b().height());
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m39871g0(Canvas canvas, C7891b c7891b, int i10, float f10) {
        PointF pointF = c7891b.f29857l;
        PointF pointF2 = c7891b.f29858m;
        float fM44119e = C11204m.m44119e();
        float f11 = (i10 * c7891b.f29851f * fM44119e) + (pointF == null ? 0.0f : (c7891b.f29851f * fM44119e) + pointF.y);
        if (this.f37602N.m25782H() && pointF2 != null && pointF != null && f11 >= pointF.y + pointF2.y + c7891b.f29848c) {
            return false;
        }
        float f12 = pointF == null ? 0.0f : pointF.x;
        float f13 = pointF2 != null ? pointF2.x : 0.0f;
        int i11 = c.f37621a[c7891b.f29849d.ordinal()];
        if (i11 == 1) {
            canvas.translate(f12, f11);
        } else if (i11 == 2) {
            canvas.translate((f12 + f13) - f10, f11);
        } else if (i11 == 3) {
            canvas.translate((f12 + (f13 / 2.0f)) - (f10 / 2.0f), f11);
        }
        return true;
    }

    /* JADX INFO: renamed from: h0 */
    public final List<d> m39872h0(String str, float f10, C7892c c7892c, float f11, float f12, boolean z10) {
        float fMeasureText;
        int i10 = 0;
        int i11 = 0;
        boolean z11 = false;
        int i12 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char cCharAt = str.charAt(i13);
            if (z10) {
                C7893d c7893dM47912e = this.f37603O.m25857c().m47912e(C7893d.m32385c(cCharAt, c7892c.m32380a(), c7892c.m32382c()));
                if (c7893dM47912e != null) {
                    fMeasureText = ((float) c7893dM47912e.m32387b()) * f11 * C11204m.m44119e();
                }
            } else {
                fMeasureText = this.f37596H.measureText(str.substring(i13, i13 + 1));
            }
            float f16 = fMeasureText + f12;
            if (cCharAt == ' ') {
                z11 = true;
                f15 = f16;
            } else if (z11) {
                z11 = false;
                i12 = i13;
                f14 = f16;
            } else {
                f14 += f16;
            }
            f13 += f16;
            if (f10 > 0.0f && f13 >= f10 && cCharAt != ' ') {
                i10++;
                d dVarM39865a0 = m39865a0(i10);
                if (i12 == i11) {
                    String strSubstring = str.substring(i11, i13);
                    String strTrim = strSubstring.trim();
                    dVarM39865a0.m39875c(strTrim, (f13 - f16) - ((strTrim.length() - strSubstring.length()) * f15));
                    i11 = i13;
                    i12 = i11;
                    f13 = f16;
                    f14 = f13;
                } else {
                    String strSubstring2 = str.substring(i11, i12 - 1);
                    String strTrim2 = strSubstring2.trim();
                    dVarM39865a0.m39875c(strTrim2, ((f13 - f14) - ((strSubstring2.length() - strTrim2.length()) * f15)) - f15);
                    f13 = f14;
                    i11 = i12;
                }
            }
        }
        if (f13 > 0.0f) {
            i10++;
            m39865a0(i10).m39875c(str.substring(i11), f13);
        }
        return this.f37600L.subList(0, i10);
    }

    @Override // p360p7.AbstractC9967b
    /* JADX INFO: renamed from: u */
    public void mo39820u(Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        Canvas canvas2;
        C7891b c7891bMo28610h = this.f37601M.mo28610h();
        C7892c c7892c = this.f37603O.m25861g().get(c7891bMo28610h.f29847b);
        if (c7892c == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        m39856R(c7891bMo28610h, i10, 0);
        if (this.f37602N.m25815X0()) {
            canvas2 = canvas;
            m39864Z(c7891bMo28610h, matrix, c7892c, canvas2, i10);
        } else {
            canvas2 = canvas;
            m39863Y(c7891bMo28610h, c7892c, canvas2, i10);
        }
        canvas2.restore();
    }

    /* JADX INFO: renamed from: p7.i$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public String f37622a;

        /* JADX INFO: renamed from: b */
        public float f37623b;

        public d() {
            this.f37622a = BuildConfig.FLAVOR;
            this.f37623b = 0.0f;
        }

        /* JADX INFO: renamed from: c */
        public void m39875c(String str, float f10) {
            this.f37622a = str;
            this.f37623b = f10;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }
}
