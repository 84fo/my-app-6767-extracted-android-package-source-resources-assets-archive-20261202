package p553x7;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Log;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* JADX INFO: renamed from: x7.h */
/* JADX INFO: loaded from: classes.dex */
public class C12804h {

    /* JADX INFO: renamed from: i */
    public static HashSet<String> f46831i;

    /* JADX INFO: renamed from: a */
    public Canvas f46832a;

    /* JADX INFO: renamed from: b */
    public float f46833b;

    /* JADX INFO: renamed from: c */
    public C12803g f46834c;

    /* JADX INFO: renamed from: d */
    public h f46835d;

    /* JADX INFO: renamed from: e */
    public Stack<h> f46836e;

    /* JADX INFO: renamed from: f */
    public Stack<C12803g.j0> f46837f;

    /* JADX INFO: renamed from: g */
    public Stack<Matrix> f46838g;

    /* JADX INFO: renamed from: h */
    public C12798b.q f46839h = null;

    /* JADX INFO: renamed from: x7.h$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46840a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f46841b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f46842c;

        static {
            int[] iArr = new int[C12803g.e0.d.values().length];
            f46842c = iArr;
            try {
                iArr[C12803g.e0.d.Miter.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46842c[C12803g.e0.d.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46842c[C12803g.e0.d.Bevel.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[C12803g.e0.c.values().length];
            f46841b = iArr2;
            try {
                iArr2[C12803g.e0.c.Butt.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46841b[C12803g.e0.c.Round.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46841b[C12803g.e0.c.Square.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[C12801e.a.values().length];
            f46840a = iArr3;
            try {
                iArr3[C12801e.a.xMidYMin.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46840a[C12801e.a.xMidYMid.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46840a[C12801e.a.xMidYMax.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f46840a[C12801e.a.xMaxYMin.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f46840a[C12801e.a.xMaxYMid.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f46840a[C12801e.a.xMaxYMax.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f46840a[C12801e.a.xMinYMid.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f46840a[C12801e.a.xMinYMax.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* JADX INFO: renamed from: x7.h$b */
    public class b implements C12803g.x {

        /* JADX INFO: renamed from: b */
        public float f46844b;

        /* JADX INFO: renamed from: c */
        public float f46845c;

        /* JADX INFO: renamed from: h */
        public boolean f46850h;

        /* JADX INFO: renamed from: a */
        public List<c> f46843a = new ArrayList();

        /* JADX INFO: renamed from: d */
        public c f46846d = null;

        /* JADX INFO: renamed from: e */
        public boolean f46847e = false;

        /* JADX INFO: renamed from: f */
        public boolean f46848f = true;

        /* JADX INFO: renamed from: g */
        public int f46849g = -1;

        public b(C12803g.w wVar) {
            if (wVar == null) {
                return;
            }
            wVar.m48811h(this);
            if (this.f46850h) {
                this.f46846d.m48920b(this.f46843a.get(this.f46849g));
                this.f46843a.set(this.f46849g, this.f46846d);
                this.f46850h = false;
            }
            c cVar = this.f46846d;
            if (cVar != null) {
                this.f46843a.add(cVar);
            }
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: a */
        public void mo48804a(float f10, float f11, float f12, float f13) {
            this.f46846d.m48919a(f10, f11);
            this.f46843a.add(this.f46846d);
            this.f46846d = C12804h.this.new c(f12, f13, f12 - f10, f13 - f11);
            this.f46850h = false;
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: b */
        public void mo48805b(float f10, float f11) {
            if (this.f46850h) {
                this.f46846d.m48920b(this.f46843a.get(this.f46849g));
                this.f46843a.set(this.f46849g, this.f46846d);
                this.f46850h = false;
            }
            c cVar = this.f46846d;
            if (cVar != null) {
                this.f46843a.add(cVar);
            }
            this.f46844b = f10;
            this.f46845c = f11;
            this.f46846d = C12804h.this.new c(f10, f11, 0.0f, 0.0f);
            this.f46849g = this.f46843a.size();
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: c */
        public void mo48806c(float f10, float f11, float f12, float f13, float f14, float f15) {
            if (this.f46848f || this.f46847e) {
                this.f46846d.m48919a(f10, f11);
                this.f46843a.add(this.f46846d);
                this.f46847e = false;
            }
            this.f46846d = C12804h.this.new c(f14, f15, f14 - f12, f15 - f13);
            this.f46850h = false;
        }

        @Override // p553x7.C12803g.x
        public void close() {
            this.f46843a.add(this.f46846d);
            mo48808e(this.f46844b, this.f46845c);
            this.f46850h = true;
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: d */
        public void mo48807d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            this.f46847e = true;
            this.f46848f = false;
            c cVar = this.f46846d;
            C12804h.m48824h(cVar.f46852a, cVar.f46853b, f10, f11, f12, z10, z11, f13, f14, this);
            this.f46848f = true;
            this.f46850h = false;
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: e */
        public void mo48808e(float f10, float f11) {
            this.f46846d.m48919a(f10, f11);
            this.f46843a.add(this.f46846d);
            C12804h c12804h = C12804h.this;
            c cVar = this.f46846d;
            this.f46846d = c12804h.new c(f10, f11, f10 - cVar.f46852a, f11 - cVar.f46853b);
            this.f46850h = false;
        }

        /* JADX INFO: renamed from: f */
        public List<c> m48918f() {
            return this.f46843a;
        }
    }

    /* JADX INFO: renamed from: x7.h$c */
    public class c {

        /* JADX INFO: renamed from: a */
        public float f46852a;

        /* JADX INFO: renamed from: b */
        public float f46853b;

        /* JADX INFO: renamed from: c */
        public float f46854c;

        /* JADX INFO: renamed from: d */
        public float f46855d;

        /* JADX INFO: renamed from: e */
        public boolean f46856e = false;

        public c(float f10, float f11, float f12, float f13) {
            this.f46854c = 0.0f;
            this.f46855d = 0.0f;
            this.f46852a = f10;
            this.f46853b = f11;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                this.f46854c = (float) (((double) f12) / dSqrt);
                this.f46855d = (float) (((double) f13) / dSqrt);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m48919a(float f10, float f11) {
            float f12 = f10 - this.f46852a;
            float f13 = f11 - this.f46853b;
            double dSqrt = Math.sqrt((f12 * f12) + (f13 * f13));
            if (dSqrt != 0.0d) {
                f12 = (float) (((double) f12) / dSqrt);
                f13 = (float) (((double) f13) / dSqrt);
            }
            float f14 = this.f46854c;
            if (f12 != (-f14) || f13 != (-this.f46855d)) {
                this.f46854c = f14 + f12;
                this.f46855d += f13;
            } else {
                this.f46856e = true;
                this.f46854c = -f13;
                this.f46855d = f12;
            }
        }

        /* JADX INFO: renamed from: b */
        public void m48920b(c cVar) {
            float f10 = cVar.f46854c;
            float f11 = this.f46854c;
            if (f10 == (-f11)) {
                float f12 = cVar.f46855d;
                if (f12 == (-this.f46855d)) {
                    this.f46856e = true;
                    this.f46854c = -f12;
                    this.f46855d = cVar.f46854c;
                    return;
                }
            }
            this.f46854c = f11 + f10;
            this.f46855d += cVar.f46855d;
        }

        public String toString() {
            return "(" + this.f46852a + "," + this.f46853b + " " + this.f46854c + "," + this.f46855d + ")";
        }
    }

    /* JADX INFO: renamed from: x7.h$d */
    public class d implements C12803g.x {

        /* JADX INFO: renamed from: a */
        public Path f46858a = new Path();

        /* JADX INFO: renamed from: b */
        public float f46859b;

        /* JADX INFO: renamed from: c */
        public float f46860c;

        public d(C12803g.w wVar) {
            if (wVar == null) {
                return;
            }
            wVar.m48811h(this);
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: a */
        public void mo48804a(float f10, float f11, float f12, float f13) {
            this.f46858a.quadTo(f10, f11, f12, f13);
            this.f46859b = f12;
            this.f46860c = f13;
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: b */
        public void mo48805b(float f10, float f11) {
            this.f46858a.moveTo(f10, f11);
            this.f46859b = f10;
            this.f46860c = f11;
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: c */
        public void mo48806c(float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f46858a.cubicTo(f10, f11, f12, f13, f14, f15);
            this.f46859b = f14;
            this.f46860c = f15;
        }

        @Override // p553x7.C12803g.x
        public void close() {
            this.f46858a.close();
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: d */
        public void mo48807d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            C12804h.m48824h(this.f46859b, this.f46860c, f10, f11, f12, z10, z11, f13, f14, this);
            this.f46859b = f13;
            this.f46860c = f14;
        }

        @Override // p553x7.C12803g.x
        /* JADX INFO: renamed from: e */
        public void mo48808e(float f10, float f11) {
            this.f46858a.lineTo(f10, f11);
            this.f46859b = f10;
            this.f46860c = f11;
        }

        /* JADX INFO: renamed from: f */
        public Path m48921f() {
            return this.f46858a;
        }
    }

    /* JADX INFO: renamed from: x7.h$e */
    public class e extends f {

        /* JADX INFO: renamed from: e */
        public Path f46862e;

        public e(Path path, float f10, float f11) {
            super(f10, f11);
            this.f46862e = path;
        }

        @Override // p553x7.C12804h.f, p553x7.C12804h.j
        /* JADX INFO: renamed from: b */
        public void mo48922b(String str) {
            String str2;
            if (C12804h.this.m48877Y0()) {
                if (C12804h.this.f46835d.f46872b) {
                    str2 = str;
                    C12804h.this.f46832a.drawTextOnPath(str2, this.f46862e, this.f46864b, this.f46865c, C12804h.this.f46835d.f46874d);
                } else {
                    str2 = str;
                }
                if (C12804h.this.f46835d.f46873c) {
                    C12804h.this.f46832a.drawTextOnPath(str2, this.f46862e, this.f46864b, this.f46865c, C12804h.this.f46835d.f46875e);
                }
            } else {
                str2 = str;
            }
            this.f46864b += C12804h.this.f46835d.f46874d.measureText(str2);
        }
    }

    /* JADX INFO: renamed from: x7.h$f */
    public class f extends j {

        /* JADX INFO: renamed from: b */
        public float f46864b;

        /* JADX INFO: renamed from: c */
        public float f46865c;

        public f(float f10, float f11) {
            super(C12804h.this, null);
            this.f46864b = f10;
            this.f46865c = f11;
        }

        @Override // p553x7.C12804h.j
        /* JADX INFO: renamed from: b */
        public void mo48922b(String str) {
            C12804h.m48829y("TextSequence render", new Object[0]);
            if (C12804h.this.m48877Y0()) {
                if (C12804h.this.f46835d.f46872b) {
                    C12804h.this.f46832a.drawText(str, this.f46864b, this.f46865c, C12804h.this.f46835d.f46874d);
                }
                if (C12804h.this.f46835d.f46873c) {
                    C12804h.this.f46832a.drawText(str, this.f46864b, this.f46865c, C12804h.this.f46835d.f46875e);
                }
            }
            this.f46864b += C12804h.this.f46835d.f46874d.measureText(str);
        }
    }

    /* JADX INFO: renamed from: x7.h$g */
    public class g extends j {

        /* JADX INFO: renamed from: b */
        public float f46867b;

        /* JADX INFO: renamed from: c */
        public float f46868c;

        /* JADX INFO: renamed from: d */
        public Path f46869d;

        public g(float f10, float f11, Path path) {
            super(C12804h.this, null);
            this.f46867b = f10;
            this.f46868c = f11;
            this.f46869d = path;
        }

        @Override // p553x7.C12804h.j
        /* JADX INFO: renamed from: a */
        public boolean mo48923a(C12803g.y0 y0Var) {
            if (!(y0Var instanceof C12803g.z0)) {
                return true;
            }
            C12804h.m48816Z0("Using <textPath> elements in a clip path is not supported.", new Object[0]);
            return false;
        }

        @Override // p553x7.C12804h.j
        /* JADX INFO: renamed from: b */
        public void mo48922b(String str) {
            String str2;
            if (C12804h.this.m48877Y0()) {
                Path path = new Path();
                str2 = str;
                C12804h.this.f46835d.f46874d.getTextPath(str2, 0, str.length(), this.f46867b, this.f46868c, path);
                this.f46869d.addPath(path);
            } else {
                str2 = str;
            }
            this.f46867b += C12804h.this.f46835d.f46874d.measureText(str2);
        }
    }

    /* JADX INFO: renamed from: x7.h$i */
    public class i extends j {

        /* JADX INFO: renamed from: b */
        public float f46880b;

        /* JADX INFO: renamed from: c */
        public float f46881c;

        /* JADX INFO: renamed from: d */
        public RectF f46882d;

        public i(float f10, float f11) {
            super(C12804h.this, null);
            this.f46882d = new RectF();
            this.f46880b = f10;
            this.f46881c = f11;
        }

        @Override // p553x7.C12804h.j
        /* JADX INFO: renamed from: a */
        public boolean mo48923a(C12803g.y0 y0Var) {
            if (!(y0Var instanceof C12803g.z0)) {
                return true;
            }
            C12803g.z0 z0Var = (C12803g.z0) y0Var;
            C12803g.n0 n0VarM48765p = y0Var.f46774a.m48765p(z0Var.f46828o);
            if (n0VarM48765p == null) {
                C12804h.m48814F("TextPath path reference '%s' not found", z0Var.f46828o);
                return false;
            }
            C12803g.v vVar = (C12803g.v) n0VarM48765p;
            Path pathM48921f = C12804h.this.new d(vVar.f46811o).m48921f();
            Matrix matrix = vVar.f46763n;
            if (matrix != null) {
                pathM48921f.transform(matrix);
            }
            RectF rectF = new RectF();
            pathM48921f.computeBounds(rectF, true);
            this.f46882d.union(rectF);
            return false;
        }

        @Override // p553x7.C12804h.j
        /* JADX INFO: renamed from: b */
        public void mo48922b(String str) {
            if (C12804h.this.m48877Y0()) {
                Rect rect = new Rect();
                C12804h.this.f46835d.f46874d.getTextBounds(str, 0, str.length(), rect);
                RectF rectF = new RectF(rect);
                rectF.offset(this.f46880b, this.f46881c);
                this.f46882d.union(rectF);
            }
            this.f46880b += C12804h.this.f46835d.f46874d.measureText(str);
        }
    }

    /* JADX INFO: renamed from: x7.h$j */
    public abstract class j {
        public j() {
        }

        /* JADX INFO: renamed from: a */
        public boolean mo48923a(C12803g.y0 y0Var) {
            return true;
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo48922b(String str);

        public /* synthetic */ j(C12804h c12804h, a aVar) {
            this();
        }
    }

    public C12804h(Canvas canvas, float f10) {
        this.f46832a = canvas;
        this.f46833b = f10;
    }

    /* JADX INFO: renamed from: F */
    public static void m48814F(String str, Object... objArr) {
        Log.e("SVGAndroidRenderer", String.format(str, objArr));
    }

    /* JADX INFO: renamed from: V */
    public static synchronized void m48815V() {
        HashSet<String> hashSet = new HashSet<>();
        f46831i = hashSet;
        hashSet.add("Structure");
        f46831i.add("BasicStructure");
        f46831i.add("ConditionalProcessing");
        f46831i.add("Image");
        f46831i.add("Style");
        f46831i.add("ViewportAttribute");
        f46831i.add("Shape");
        f46831i.add("BasicText");
        f46831i.add("PaintAttribute");
        f46831i.add("BasicPaintAttribute");
        f46831i.add("OpacityAttribute");
        f46831i.add("BasicGraphicsAttribute");
        f46831i.add("Marker");
        f46831i.add("Gradient");
        f46831i.add("Pattern");
        f46831i.add("Clip");
        f46831i.add("BasicClip");
        f46831i.add("Mask");
        f46831i.add("View");
    }

    /* JADX INFO: renamed from: Z0 */
    public static void m48816Z0(String str, Object... objArr) {
        Log.w("SVGAndroidRenderer", String.format(str, objArr));
    }

    /* JADX INFO: renamed from: h */
    public static void m48824h(float f10, float f11, float f12, float f13, float f14, boolean z10, boolean z11, float f15, float f16, C12803g.x xVar) {
        if (f10 == f15 && f11 == f16) {
            return;
        }
        if (f12 == 0.0f || f13 == 0.0f) {
            xVar.mo48808e(f15, f16);
            return;
        }
        float fAbs = Math.abs(f12);
        float fAbs2 = Math.abs(f13);
        double radians = Math.toRadians(((double) f14) % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d10 = ((double) (f10 - f15)) / 2.0d;
        double d11 = ((double) (f11 - f16)) / 2.0d;
        double d12 = (dCos * d10) + (dSin * d11);
        double d13 = ((-dSin) * d10) + (dCos * d11);
        double d14 = fAbs * fAbs;
        double d15 = fAbs2 * fAbs2;
        double d16 = d12 * d12;
        double d17 = d13 * d13;
        double d18 = (d16 / d14) + (d17 / d15);
        if (d18 > 0.99999d) {
            double dSqrt = Math.sqrt(d18) * 1.00001d;
            fAbs = (float) (((double) fAbs) * dSqrt);
            fAbs2 = (float) (dSqrt * ((double) fAbs2));
            d14 = fAbs * fAbs;
            d15 = fAbs2 * fAbs2;
        }
        double d19 = z10 == z11 ? -1.0d : 1.0d;
        double d20 = d14 * d15;
        double d21 = d14 * d17;
        double d22 = d15 * d16;
        double d23 = ((d20 - d21) - d22) / (d21 + d22);
        if (d23 < 0.0d) {
            d23 = 0.0d;
        }
        double dSqrt2 = d19 * Math.sqrt(d23);
        double d24 = fAbs;
        double d25 = fAbs2;
        double d26 = ((d24 * d13) / d25) * dSqrt2;
        double d27 = (-((d25 * d12) / d24)) * dSqrt2;
        double d28 = (((double) (f10 + f15)) / 2.0d) + ((dCos * d26) - (dSin * d27));
        double d29 = (((double) (f11 + f16)) / 2.0d) + (dSin * d26) + (dCos * d27);
        double d30 = (d12 - d26) / d24;
        double d31 = (d13 - d27) / d25;
        double d32 = ((-d12) - d26) / d24;
        double d33 = ((-d13) - d27) / d25;
        double d34 = (d30 * d30) + (d31 * d31);
        double dAcos = (d31 < 0.0d ? -1.0d : 1.0d) * Math.acos(d30 / Math.sqrt(d34));
        double dM48826v = ((d30 * d33) - (d31 * d32) < 0.0d ? -1.0d : 1.0d) * m48826v(((d30 * d32) + (d31 * d33)) / Math.sqrt(d34 * ((d32 * d32) + (d33 * d33))));
        if (!z11 && dM48826v > 0.0d) {
            dM48826v -= 6.283185307179586d;
        } else if (z11 && dM48826v < 0.0d) {
            dM48826v += 6.283185307179586d;
        }
        float[] fArrM48825i = m48825i(dAcos % 6.283185307179586d, dM48826v % 6.283185307179586d);
        Matrix matrix = new Matrix();
        matrix.postScale(fAbs, fAbs2);
        matrix.postRotate(f14);
        matrix.postTranslate((float) d28, (float) d29);
        matrix.mapPoints(fArrM48825i);
        fArrM48825i[fArrM48825i.length - 2] = f15;
        fArrM48825i[fArrM48825i.length - 1] = f16;
        for (int i10 = 0; i10 < fArrM48825i.length; i10 += 6) {
            xVar.mo48806c(fArrM48825i[i10], fArrM48825i[i10 + 1], fArrM48825i[i10 + 2], fArrM48825i[i10 + 3], fArrM48825i[i10 + 4], fArrM48825i[i10 + 5]);
        }
    }

    /* JADX INFO: renamed from: i */
    public static float[] m48825i(double d10, double d11) {
        int iCeil = (int) Math.ceil((Math.abs(d11) * 2.0d) / 3.141592653589793d);
        double d12 = d11 / ((double) iCeil);
        double d13 = d12 / 2.0d;
        double dSin = (Math.sin(d13) * 1.3333333333333333d) / (Math.cos(d13) + 1.0d);
        float[] fArr = new float[iCeil * 6];
        int i10 = 0;
        int i11 = 0;
        while (i10 < iCeil) {
            double d14 = d10 + (((double) i10) * d12);
            double dCos = Math.cos(d14);
            double dSin2 = Math.sin(d14);
            float[] fArr2 = fArr;
            fArr2[i11] = (float) (dCos - (dSin * dSin2));
            fArr2[i11 + 1] = (float) (dSin2 + (dCos * dSin));
            double d15 = d14 + d12;
            double dCos2 = Math.cos(d15);
            double dSin3 = Math.sin(d15);
            fArr2[i11 + 2] = (float) ((dSin * dSin3) + dCos2);
            fArr2[i11 + 3] = (float) (dSin3 - (dSin * dCos2));
            int i12 = i11 + 5;
            fArr2[i11 + 4] = (float) dCos2;
            i11 += 6;
            fArr2[i12] = (float) dSin3;
            i10++;
            fArr = fArr2;
            iCeil = iCeil;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: v */
    public static double m48826v(double d10) {
        if (d10 < -1.0d) {
            return 3.141592653589793d;
        }
        if (d10 > 1.0d) {
            return 0.0d;
        }
        return Math.acos(d10);
    }

    /* JADX INFO: renamed from: w */
    public static int m48827w(float f10) {
        int i10 = (int) (f10 * 256.0f);
        if (i10 < 0) {
            return 0;
        }
        if (i10 > 255) {
            return 255;
        }
        return i10;
    }

    /* JADX INFO: renamed from: x */
    public static int m48828x(int i10, float f10) {
        int i11 = 255;
        int iRound = Math.round(((i10 >> 24) & 255) * f10);
        if (iRound < 0) {
            i11 = 0;
        } else if (iRound <= 255) {
            i11 = iRound;
        }
        return (i10 & 16777215) | (i11 << 24);
    }

    /* JADX INFO: renamed from: y */
    public static void m48829y(String str, Object... objArr) {
    }

    /* JADX INFO: renamed from: A */
    public final boolean m48830A() {
        Boolean bool = this.f46835d.f46871a.f46650A;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m48831A0(C12803g.n0 n0Var) {
        if (n0Var instanceof C12803g.t) {
            return;
        }
        m48866S0();
        m48910u(n0Var);
        if (n0Var instanceof C12803g.f0) {
            m48914x0((C12803g.f0) n0Var);
        } else if (n0Var instanceof C12803g.e1) {
            m48839E0((C12803g.e1) n0Var);
        } else if (n0Var instanceof C12803g.s0) {
            m48833B0((C12803g.s0) n0Var);
        } else if (n0Var instanceof C12803g.m) {
            m48903q0((C12803g.m) n0Var);
        } else if (n0Var instanceof C12803g.o) {
            m48905r0((C12803g.o) n0Var);
        } else if (n0Var instanceof C12803g.v) {
            m48909t0((C12803g.v) n0Var);
        } else if (n0Var instanceof C12803g.b0) {
            m48913w0((C12803g.b0) n0Var);
        } else if (n0Var instanceof C12803g.d) {
            m48899o0((C12803g.d) n0Var);
        } else if (n0Var instanceof C12803g.i) {
            m48901p0((C12803g.i) n0Var);
        } else if (n0Var instanceof C12803g.q) {
            m48907s0((C12803g.q) n0Var);
        } else if (n0Var instanceof C12803g.a0) {
            m48912v0((C12803g.a0) n0Var);
        } else if (n0Var instanceof C12803g.z) {
            m48911u0((C12803g.z) n0Var);
        } else if (n0Var instanceof C12803g.w0) {
            m48837D0((C12803g.w0) n0Var);
        }
        m48864R0();
    }

    /* JADX INFO: renamed from: B */
    public final void m48832B(C12803g.k0 k0Var, Path path) {
        C12803g.o0 o0Var = this.f46835d.f46871a.f46664b;
        if (o0Var instanceof C12803g.u) {
            C12803g.n0 n0VarM48765p = this.f46834c.m48765p(((C12803g.u) o0Var).f46807a);
            if (n0VarM48765p instanceof C12803g.y) {
                m48851L(k0Var, path, (C12803g.y) n0VarM48765p);
                return;
            }
        }
        this.f46832a.drawPath(path, this.f46835d.f46874d);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m48833B0(C12803g.s0 s0Var) {
        m48829y("Switch render", new Object[0]);
        m48873W0(this.f46835d, s0Var);
        if (m48830A()) {
            Matrix matrix = s0Var.f46769o;
            if (matrix != null) {
                this.f46832a.concat(matrix);
            }
            m48900p(s0Var);
            boolean zM48895m0 = m48895m0();
            m48850K0(s0Var);
            if (zM48895m0) {
                m48889j0(s0Var);
            }
            m48870U0(s0Var);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m48834C(Path path) {
        h hVar = this.f46835d;
        if (hVar.f46871a.f46661L != C12803g.e0.i.NonScalingStroke) {
            this.f46832a.drawPath(path, hVar.f46875e);
            return;
        }
        Matrix matrix = this.f46832a.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        this.f46832a.setMatrix(new Matrix());
        Shader shader = this.f46835d.f46875e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        this.f46832a.drawPath(path2, this.f46835d.f46875e);
        this.f46832a.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m48835C0(C12803g.t0 t0Var, C12803g.b bVar) {
        m48829y("Symbol render", new Object[0]);
        if (bVar.f46621c == 0.0f || bVar.f46622d == 0.0f) {
            return;
        }
        C12801e c12801e = t0Var.f46784o;
        if (c12801e == null) {
            c12801e = C12801e.f46578e;
        }
        m48873W0(this.f46835d, t0Var);
        h hVar = this.f46835d;
        hVar.f46876f = bVar;
        if (!hVar.f46871a.f46684v.booleanValue()) {
            C12803g.b bVar2 = this.f46835d.f46876f;
            m48858O0(bVar2.f46619a, bVar2.f46620b, bVar2.f46621c, bVar2.f46622d);
        }
        C12803g.b bVar3 = t0Var.f46800p;
        if (bVar3 != null) {
            this.f46832a.concat(m48898o(this.f46835d.f46876f, bVar3, c12801e));
            this.f46835d.f46877g = t0Var.f46800p;
        } else {
            Canvas canvas = this.f46832a;
            C12803g.b bVar4 = this.f46835d.f46876f;
            canvas.translate(bVar4.f46619a, bVar4.f46620b);
        }
        boolean zM48895m0 = m48895m0();
        m48840F0(t0Var, true);
        if (zM48895m0) {
            m48889j0(t0Var);
        }
        m48870U0(t0Var);
    }

    /* JADX INFO: renamed from: D */
    public final float m48836D(float f10, float f11, float f12, float f13) {
        return (f10 * f12) + (f11 * f13);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m48837D0(C12803g.w0 w0Var) {
        m48829y("Text render", new Object[0]);
        m48873W0(this.f46835d, w0Var);
        if (m48830A()) {
            Matrix matrix = w0Var.f46818s;
            if (matrix != null) {
                this.f46832a.concat(matrix);
            }
            List<C12803g.p> list = w0Var.f46615o;
            float fM48799i = 0.0f;
            float fM48798f = (list == null || list.size() == 0) ? 0.0f : w0Var.f46615o.get(0).m48798f(this);
            List<C12803g.p> list2 = w0Var.f46616p;
            float fM48799i2 = (list2 == null || list2.size() == 0) ? 0.0f : w0Var.f46616p.get(0).m48799i(this);
            List<C12803g.p> list3 = w0Var.f46617q;
            float fM48798f2 = (list3 == null || list3.size() == 0) ? 0.0f : w0Var.f46617q.get(0).m48798f(this);
            List<C12803g.p> list4 = w0Var.f46618r;
            if (list4 != null && list4.size() != 0) {
                fM48799i = w0Var.f46618r.get(0).m48799i(this);
            }
            C12803g.e0.f fVarM48857O = m48857O();
            if (fVarM48857O != C12803g.e0.f.Start) {
                float fM48896n = m48896n(w0Var);
                if (fVarM48857O == C12803g.e0.f.Middle) {
                    fM48896n /= 2.0f;
                }
                fM48798f -= fM48896n;
            }
            if (w0Var.f46762h == null) {
                i iVar = new i(fM48798f, fM48799i2);
                m48838E(w0Var, iVar);
                RectF rectF = iVar.f46882d;
                w0Var.f46762h = new C12803g.b(rectF.left, rectF.top, rectF.width(), iVar.f46882d.height());
            }
            m48870U0(w0Var);
            m48904r(w0Var);
            m48900p(w0Var);
            boolean zM48895m0 = m48895m0();
            m48838E(w0Var, new f(fM48798f + fM48798f2, fM48799i2 + fM48799i));
            if (zM48895m0) {
                m48889j0(w0Var);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m48838E(C12803g.y0 y0Var, j jVar) {
        if (m48830A()) {
            Iterator<C12803g.n0> it = y0Var.f46738i.iterator();
            boolean z10 = true;
            while (it.hasNext()) {
                C12803g.n0 next = it.next();
                if (next instanceof C12803g.c1) {
                    jVar.mo48922b(m48868T0(((C12803g.c1) next).f46633c, z10, !it.hasNext()));
                } else {
                    m48893l0(next, jVar);
                }
                z10 = false;
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m48839E0(C12803g.e1 e1Var) {
        m48829y("Use render", new Object[0]);
        C12803g.p pVar = e1Var.f46727s;
        if (pVar == null || !pVar.m48801l()) {
            C12803g.p pVar2 = e1Var.f46728t;
            if (pVar2 == null || !pVar2.m48801l()) {
                m48873W0(this.f46835d, e1Var);
                if (m48830A()) {
                    C12803g.n0 n0VarM48765p = e1Var.f46774a.m48765p(e1Var.f46724p);
                    if (n0VarM48765p == null) {
                        m48814F("Use reference '%s' not found", e1Var.f46724p);
                        return;
                    }
                    Matrix matrix = e1Var.f46769o;
                    if (matrix != null) {
                        this.f46832a.concat(matrix);
                    }
                    C12803g.p pVar3 = e1Var.f46725q;
                    float fM48798f = pVar3 != null ? pVar3.m48798f(this) : 0.0f;
                    C12803g.p pVar4 = e1Var.f46726r;
                    this.f46832a.translate(fM48798f, pVar4 != null ? pVar4.m48799i(this) : 0.0f);
                    m48900p(e1Var);
                    boolean zM48895m0 = m48895m0();
                    m48887i0(e1Var);
                    if (n0VarM48765p instanceof C12803g.f0) {
                        C12803g.b bVarM48884f0 = m48884f0(null, null, e1Var.f46727s, e1Var.f46728t);
                        m48866S0();
                        m48915y0((C12803g.f0) n0VarM48765p, bVarM48884f0);
                        m48864R0();
                    } else if (n0VarM48765p instanceof C12803g.t0) {
                        C12803g.p pVar5 = e1Var.f46727s;
                        if (pVar5 == null) {
                            pVar5 = new C12803g.p(100.0f, C12803g.d1.percent);
                        }
                        C12803g.p pVar6 = e1Var.f46728t;
                        if (pVar6 == null) {
                            pVar6 = new C12803g.p(100.0f, C12803g.d1.percent);
                        }
                        C12803g.b bVarM48884f1 = m48884f0(null, null, pVar5, pVar6);
                        m48866S0();
                        m48835C0((C12803g.t0) n0VarM48765p, bVarM48884f1);
                        m48864R0();
                    } else {
                        m48831A0(n0VarM48765p);
                    }
                    m48886h0();
                    if (zM48895m0) {
                        m48889j0(e1Var);
                    }
                    m48870U0(e1Var);
                }
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m48840F0(C12803g.j0 j0Var, boolean z10) {
        if (z10) {
            m48887i0(j0Var);
        }
        Iterator<C12803g.n0> it = j0Var.getChildren().iterator();
        while (it.hasNext()) {
            m48831A0(it.next());
        }
        if (z10) {
            m48886h0();
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m48841G(C12803g.y0 y0Var, StringBuilder sb2) {
        Iterator<C12803g.n0> it = y0Var.f46738i.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            C12803g.n0 next = it.next();
            if (next instanceof C12803g.y0) {
                m48841G((C12803g.y0) next, sb2);
            } else if (next instanceof C12803g.c1) {
                sb2.append(m48868T0(((C12803g.c1) next).f46633c, z10, !it.hasNext()));
            }
            z10 = false;
        }
    }

    /* JADX INFO: renamed from: G0 */
    public void m48842G0(C12803g c12803g, C12802f c12802f) {
        C12803g.b bVar;
        C12801e c12801e;
        if (c12802f == null) {
            throw new NullPointerException("renderOptions shouldn't be null");
        }
        this.f46834c = c12803g;
        C12803g.f0 f0VarM48762m = c12803g.m48762m();
        if (f0VarM48762m == null) {
            m48816Z0("Nothing to render. Document is empty.", new Object[0]);
            return;
        }
        if (c12802f.m48746e()) {
            C12803g.l0 l0VarM48760i = this.f46834c.m48760i(c12802f.f46605e);
            if (l0VarM48760i == null || !(l0VarM48760i instanceof C12803g.f1)) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" not found.", c12802f.f46605e));
                return;
            }
            C12803g.f1 f1Var = (C12803g.f1) l0VarM48760i;
            bVar = f1Var.f46800p;
            if (bVar == null) {
                Log.w("SVGAndroidRenderer", String.format("View element with id \"%s\" is missing a viewBox attribute.", c12802f.f46605e));
                return;
            }
            c12801e = f1Var.f46784o;
        } else {
            bVar = c12802f.m48747f() ? c12802f.f46604d : f0VarM48762m.f46800p;
            c12801e = c12802f.m48744c() ? c12802f.f46602b : f0VarM48762m.f46784o;
        }
        if (c12802f.m48743b()) {
            c12803g.m48752a(c12802f.f46601a);
        }
        if (c12802f.m48745d()) {
            C12798b.q qVar = new C12798b.q();
            this.f46839h = qVar;
            qVar.f46560a = c12803g.m48760i(c12802f.f46603c);
        }
        m48856N0();
        m48910u(f0VarM48762m);
        m48866S0();
        C12803g.b bVar2 = new C12803g.b(c12802f.f46606f);
        C12803g.p pVar = f0VarM48762m.f46734s;
        if (pVar != null) {
            bVar2.f46621c = pVar.m48797e(this, bVar2.f46621c);
        }
        C12803g.p pVar2 = f0VarM48762m.f46735t;
        if (pVar2 != null) {
            bVar2.f46622d = pVar2.m48797e(this, bVar2.f46622d);
        }
        m48917z0(f0VarM48762m, bVar2, bVar, c12801e);
        m48864R0();
        if (c12802f.m48743b()) {
            c12803g.m48753b();
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m48843H(C12803g.j jVar, String str) {
        C12803g.n0 n0VarM48765p = jVar.f46774a.m48765p(str);
        if (n0VarM48765p == null) {
            m48816Z0("Gradient reference '%s' not found", str);
            return;
        }
        if (!(n0VarM48765p instanceof C12803g.j)) {
            m48814F("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (n0VarM48765p == jVar) {
            m48814F("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        C12803g.j jVar2 = (C12803g.j) n0VarM48765p;
        if (jVar.f46754i == null) {
            jVar.f46754i = jVar2.f46754i;
        }
        if (jVar.f46755j == null) {
            jVar.f46755j = jVar2.f46755j;
        }
        if (jVar.f46756k == null) {
            jVar.f46756k = jVar2.f46756k;
        }
        if (jVar.f46753h.isEmpty()) {
            jVar.f46753h = jVar2.f46753h;
        }
        try {
            if (jVar instanceof C12803g.m0) {
                m48845I((C12803g.m0) jVar, (C12803g.m0) n0VarM48765p);
            } else {
                m48847J((C12803g.q0) jVar, (C12803g.q0) n0VarM48765p);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = jVar2.f46757l;
        if (str2 != null) {
            m48843H(jVar, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0033  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0101, code lost:
    
        if (r7 != 8) goto L68;
     */
    /* JADX INFO: renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m48844H0(C12803g.r rVar, c cVar) {
        float fFloatValue;
        float f10;
        float f11;
        float f12;
        m48866S0();
        Float f13 = rVar.f46799v;
        float f14 = 0.0f;
        if (f13 == null) {
            fFloatValue = 0.0f;
        } else if (Float.isNaN(f13.floatValue())) {
            float f15 = cVar.f46854c;
            if (f15 == 0.0f && cVar.f46855d == 0.0f) {
                fFloatValue = 0.0f;
            } else {
                fFloatValue = (float) Math.toDegrees(Math.atan2(cVar.f46855d, f15));
            }
        } else {
            fFloatValue = rVar.f46799v.floatValue();
        }
        float fM48795b = rVar.f46794q ? 1.0f : this.f46835d.f46871a.f46669g.m48795b(this.f46833b);
        this.f46835d = m48853M(rVar);
        Matrix matrix = new Matrix();
        matrix.preTranslate(cVar.f46852a, cVar.f46853b);
        matrix.preRotate(fFloatValue);
        matrix.preScale(fM48795b, fM48795b);
        C12803g.p pVar = rVar.f46795r;
        float fM48798f = pVar != null ? pVar.m48798f(this) : 0.0f;
        C12803g.p pVar2 = rVar.f46796s;
        float fM48799i = pVar2 != null ? pVar2.m48799i(this) : 0.0f;
        C12803g.p pVar3 = rVar.f46797t;
        float fM48798f2 = pVar3 != null ? pVar3.m48798f(this) : 3.0f;
        C12803g.p pVar4 = rVar.f46798u;
        float fM48799i2 = pVar4 != null ? pVar4.m48799i(this) : 3.0f;
        C12803g.b bVar = rVar.f46800p;
        if (bVar != null) {
            float fMax = fM48798f2 / bVar.f46621c;
            float f16 = fM48799i2 / bVar.f46622d;
            C12801e c12801e = rVar.f46784o;
            if (c12801e == null) {
                c12801e = C12801e.f46578e;
            }
            if (!c12801e.equals(C12801e.f46577d)) {
                fMax = c12801e.m48741b() == C12801e.b.slice ? Math.max(fMax, f16) : Math.min(fMax, f16);
                f16 = fMax;
            }
            matrix.preTranslate((-fM48798f) * fMax, (-fM48799i) * f16);
            this.f46832a.concat(matrix);
            C12803g.b bVar2 = rVar.f46800p;
            float f17 = bVar2.f46621c * fMax;
            float f18 = bVar2.f46622d * f16;
            int[] iArr = a.f46840a;
            switch (iArr[c12801e.m48740a().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    f10 = (fM48798f2 - f17) / 2.0f;
                    f11 = 0.0f - f10;
                    break;
                case 4:
                case 5:
                case 6:
                    f10 = fM48798f2 - f17;
                    f11 = 0.0f - f10;
                    break;
                default:
                    f11 = 0.0f;
                    break;
            }
            int i10 = iArr[c12801e.m48740a().ordinal()];
            if (i10 == 2) {
                f12 = (fM48799i2 - f18) / 2.0f;
                f14 = 0.0f - f12;
            } else {
                if (i10 != 3) {
                    if (i10 != 5) {
                        if (i10 != 6) {
                            if (i10 != 7) {
                            }
                        }
                    }
                    f12 = (fM48799i2 - f18) / 2.0f;
                    f14 = 0.0f - f12;
                }
                f12 = fM48799i2 - f18;
                f14 = 0.0f - f12;
            }
            if (!this.f46835d.f46871a.f46684v.booleanValue()) {
                m48858O0(f11, f14, fM48798f2, fM48799i2);
            }
            matrix.reset();
            matrix.preScale(fMax, f16);
            this.f46832a.concat(matrix);
        } else {
            matrix.preTranslate(-fM48798f, -fM48799i);
            this.f46832a.concat(matrix);
            if (!this.f46835d.f46871a.f46684v.booleanValue()) {
                m48858O0(0.0f, 0.0f, fM48798f2, fM48799i2);
            }
        }
        boolean zM48895m0 = m48895m0();
        m48840F0(rVar, false);
        if (zM48895m0) {
            m48889j0(rVar);
        }
        m48864R0();
    }

    /* JADX INFO: renamed from: I */
    public final void m48845I(C12803g.m0 m0Var, C12803g.m0 m0Var2) {
        if (m0Var.f46770m == null) {
            m0Var.f46770m = m0Var2.f46770m;
        }
        if (m0Var.f46771n == null) {
            m0Var.f46771n = m0Var2.f46771n;
        }
        if (m0Var.f46772o == null) {
            m0Var.f46772o = m0Var2.f46772o;
        }
        if (m0Var.f46773p == null) {
            m0Var.f46773p = m0Var2.f46773p;
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m48846I0(C12803g.l lVar) {
        C12803g.r rVar;
        C12803g.r rVar2;
        C12803g.r rVar3;
        List<c> listM48890k;
        int size;
        C12803g.e0 e0Var = this.f46835d.f46871a;
        String str = e0Var.f46686x;
        if (str == null && e0Var.f46687y == null && e0Var.f46688z == null) {
            return;
        }
        if (str == null) {
            rVar = null;
        } else {
            C12803g.n0 n0VarM48765p = lVar.f46774a.m48765p(str);
            if (n0VarM48765p != null) {
                rVar = (C12803g.r) n0VarM48765p;
            } else {
                m48814F("Marker reference '%s' not found", this.f46835d.f46871a.f46686x);
                rVar = null;
            }
        }
        String str2 = this.f46835d.f46871a.f46687y;
        if (str2 == null) {
            rVar2 = null;
        } else {
            C12803g.n0 n0VarM48765p2 = lVar.f46774a.m48765p(str2);
            if (n0VarM48765p2 != null) {
                rVar2 = (C12803g.r) n0VarM48765p2;
            } else {
                m48814F("Marker reference '%s' not found", this.f46835d.f46871a.f46687y);
                rVar2 = null;
            }
        }
        String str3 = this.f46835d.f46871a.f46688z;
        if (str3 == null) {
            rVar3 = null;
        } else {
            C12803g.n0 n0VarM48765p3 = lVar.f46774a.m48765p(str3);
            if (n0VarM48765p3 != null) {
                rVar3 = (C12803g.r) n0VarM48765p3;
            } else {
                m48814F("Marker reference '%s' not found", this.f46835d.f46871a.f46688z);
                rVar3 = null;
            }
        }
        if (lVar instanceof C12803g.v) {
            listM48890k = new b(((C12803g.v) lVar).f46811o).m48918f();
        } else {
            listM48890k = lVar instanceof C12803g.q ? m48890k((C12803g.q) lVar) : m48892l((C12803g.z) lVar);
        }
        if (listM48890k == null || (size = listM48890k.size()) == 0) {
            return;
        }
        C12803g.e0 e0Var2 = this.f46835d.f46871a;
        e0Var2.f46688z = null;
        e0Var2.f46687y = null;
        e0Var2.f46686x = null;
        if (rVar != null) {
            m48844H0(rVar, listM48890k.get(0));
        }
        if (rVar2 != null && listM48890k.size() > 2) {
            c cVarM48897n0 = listM48890k.get(0);
            c cVar = listM48890k.get(1);
            int i10 = 1;
            while (i10 < size - 1) {
                i10++;
                c cVar2 = listM48890k.get(i10);
                cVarM48897n0 = cVar.f46856e ? m48897n0(cVarM48897n0, cVar, cVar2) : cVar;
                m48844H0(rVar2, cVarM48897n0);
                cVar = cVar2;
            }
        }
        if (rVar3 != null) {
            m48844H0(rVar3, listM48890k.get(size - 1));
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m48847J(C12803g.q0 q0Var, C12803g.q0 q0Var2) {
        if (q0Var.f46789m == null) {
            q0Var.f46789m = q0Var2.f46789m;
        }
        if (q0Var.f46790n == null) {
            q0Var.f46790n = q0Var2.f46790n;
        }
        if (q0Var.f46791o == null) {
            q0Var.f46791o = q0Var2.f46791o;
        }
        if (q0Var.f46792p == null) {
            q0Var.f46792p = q0Var2.f46792p;
        }
        if (q0Var.f46793q == null) {
            q0Var.f46793q = q0Var2.f46793q;
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final void m48848J0(C12803g.s sVar, C12803g.k0 k0Var, C12803g.b bVar) {
        float fM48798f;
        float fM48799i;
        m48829y("Mask render", new Object[0]);
        Boolean bool = sVar.f46801o;
        if (bool == null || !bool.booleanValue()) {
            C12803g.p pVar = sVar.f46805s;
            float fM48797e = pVar != null ? pVar.m48797e(this, 1.0f) : 1.2f;
            C12803g.p pVar2 = sVar.f46806t;
            float fM48797e2 = pVar2 != null ? pVar2.m48797e(this, 1.0f) : 1.2f;
            fM48798f = fM48797e * bVar.f46621c;
            fM48799i = fM48797e2 * bVar.f46622d;
        } else {
            C12803g.p pVar3 = sVar.f46805s;
            fM48798f = pVar3 != null ? pVar3.m48798f(this) : bVar.f46621c;
            C12803g.p pVar4 = sVar.f46806t;
            fM48799i = pVar4 != null ? pVar4.m48799i(this) : bVar.f46622d;
        }
        if (fM48798f == 0.0f || fM48799i == 0.0f) {
            return;
        }
        m48866S0();
        h hVarM48853M = m48853M(sVar);
        this.f46835d = hVarM48853M;
        hVarM48853M.f46871a.f46675m = Float.valueOf(1.0f);
        boolean zM48895m0 = m48895m0();
        this.f46832a.save();
        Boolean bool2 = sVar.f46802p;
        if (bool2 != null && !bool2.booleanValue()) {
            this.f46832a.translate(bVar.f46619a, bVar.f46620b);
            this.f46832a.scale(bVar.f46621c, bVar.f46622d);
        }
        m48840F0(sVar, false);
        this.f46832a.restore();
        if (zM48895m0) {
            m48891k0(k0Var, bVar);
        }
        m48864R0();
    }

    /* JADX INFO: renamed from: K */
    public final void m48849K(C12803g.y yVar, String str) {
        C12803g.n0 n0VarM48765p = yVar.f46774a.m48765p(str);
        if (n0VarM48765p == null) {
            m48816Z0("Pattern reference '%s' not found", str);
            return;
        }
        if (!(n0VarM48765p instanceof C12803g.y)) {
            m48814F("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (n0VarM48765p == yVar) {
            m48814F("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        C12803g.y yVar2 = (C12803g.y) n0VarM48765p;
        if (yVar.f46819q == null) {
            yVar.f46819q = yVar2.f46819q;
        }
        if (yVar.f46820r == null) {
            yVar.f46820r = yVar2.f46820r;
        }
        if (yVar.f46821s == null) {
            yVar.f46821s = yVar2.f46821s;
        }
        if (yVar.f46822t == null) {
            yVar.f46822t = yVar2.f46822t;
        }
        if (yVar.f46823u == null) {
            yVar.f46823u = yVar2.f46823u;
        }
        if (yVar.f46824v == null) {
            yVar.f46824v = yVar2.f46824v;
        }
        if (yVar.f46825w == null) {
            yVar.f46825w = yVar2.f46825w;
        }
        if (yVar.f46738i.isEmpty()) {
            yVar.f46738i = yVar2.f46738i;
        }
        if (yVar.f46800p == null) {
            yVar.f46800p = yVar2.f46800p;
        }
        if (yVar.f46784o == null) {
            yVar.f46784o = yVar2.f46784o;
        }
        String str2 = yVar2.f46826x;
        if (str2 != null) {
            m48849K(yVar, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K0 */
    public final void m48850K0(C12803g.s0 s0Var) {
        Set<String> setMo48783a;
        String language = Locale.getDefault().getLanguage();
        C12803g.m48750k();
        for (C12803g.n0 n0Var : s0Var.getChildren()) {
            if (n0Var instanceof C12803g.g0) {
                C12803g.g0 g0Var = (C12803g.g0) n0Var;
                if (g0Var.mo48784b() == null && ((setMo48783a = g0Var.mo48783a()) == null || (!setMo48783a.isEmpty() && setMo48783a.contains(language)))) {
                    Set<String> setMo48787f = g0Var.mo48787f();
                    if (setMo48787f != null) {
                        if (f46831i == null) {
                            m48815V();
                        }
                        if (setMo48787f.isEmpty() || !f46831i.containsAll(setMo48787f)) {
                        }
                    }
                    Set<String> setMo48791l = g0Var.mo48791l();
                    if (setMo48791l != null) {
                        setMo48791l.isEmpty();
                    } else {
                        Set<String> setMo48792m = g0Var.mo48792m();
                        if (setMo48792m == null) {
                            m48831A0(n0Var);
                            return;
                        }
                        setMo48792m.isEmpty();
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x015a  */
    /* JADX INFO: renamed from: L */
    public final void m48851L(C12803g.k0 k0Var, Path path, C12803g.y yVar) {
        float fM48798f;
        float fM48799i;
        float fM48799i2;
        float fM48798f2;
        boolean z10;
        boolean z11;
        Boolean bool = yVar.f46819q;
        boolean z12 = bool != null && bool.booleanValue();
        String str = yVar.f46826x;
        if (str != null) {
            m48849K(yVar, str);
        }
        if (z12) {
            C12803g.p pVar = yVar.f46822t;
            fM48798f = pVar != null ? pVar.m48798f(this) : 0.0f;
            C12803g.p pVar2 = yVar.f46823u;
            fM48799i2 = pVar2 != null ? pVar2.m48799i(this) : 0.0f;
            C12803g.p pVar3 = yVar.f46824v;
            fM48798f2 = pVar3 != null ? pVar3.m48798f(this) : 0.0f;
            C12803g.p pVar4 = yVar.f46825w;
            fM48799i = pVar4 != null ? pVar4.m48799i(this) : 0.0f;
        } else {
            C12803g.p pVar5 = yVar.f46822t;
            float fM48797e = pVar5 != null ? pVar5.m48797e(this, 1.0f) : 0.0f;
            C12803g.p pVar6 = yVar.f46823u;
            float fM48797e2 = pVar6 != null ? pVar6.m48797e(this, 1.0f) : 0.0f;
            C12803g.p pVar7 = yVar.f46824v;
            float fM48797e3 = pVar7 != null ? pVar7.m48797e(this, 1.0f) : 0.0f;
            C12803g.p pVar8 = yVar.f46825w;
            float fM48797e4 = pVar8 != null ? pVar8.m48797e(this, 1.0f) : 0.0f;
            C12803g.b bVar = k0Var.f46762h;
            float f10 = bVar.f46619a;
            float f11 = bVar.f46621c;
            fM48798f = (fM48797e * f11) + f10;
            float f12 = bVar.f46620b;
            float f13 = bVar.f46622d;
            float f14 = fM48797e3 * f11;
            fM48799i = fM48797e4 * f13;
            fM48799i2 = (fM48797e2 * f13) + f12;
            fM48798f2 = f14;
        }
        if (fM48798f2 == 0.0f || fM48799i == 0.0f) {
            return;
        }
        C12801e c12801e = yVar.f46784o;
        if (c12801e == null) {
            c12801e = C12801e.f46578e;
        }
        m48866S0();
        this.f46832a.clipPath(path);
        h hVar = new h();
        m48871V0(hVar, C12803g.e0.m48780a());
        hVar.f46871a.f46684v = Boolean.FALSE;
        this.f46835d = m48855N(yVar, hVar);
        C12803g.b bVar2 = k0Var.f46762h;
        Matrix matrix = yVar.f46821s;
        if (matrix != null) {
            this.f46832a.concat(matrix);
            Matrix matrix2 = new Matrix();
            if (yVar.f46821s.invert(matrix2)) {
                C12803g.b bVar3 = k0Var.f46762h;
                float f15 = bVar3.f46619a;
                float f16 = bVar3.f46620b;
                float fM48774b = bVar3.m48774b();
                C12803g.b bVar4 = k0Var.f46762h;
                z10 = false;
                float f17 = bVar4.f46620b;
                float fM48774b2 = bVar4.m48774b();
                z11 = true;
                float fM48775c = k0Var.f46762h.m48775c();
                C12803g.b bVar5 = k0Var.f46762h;
                float[] fArr = {f15, f16, fM48774b, f17, fM48774b2, fM48775c, bVar5.f46619a, bVar5.m48775c()};
                matrix2.mapPoints(fArr);
                float f18 = fArr[0];
                float f19 = fArr[1];
                RectF rectF = new RectF(f18, f19, f18, f19);
                for (int i10 = 2; i10 <= 6; i10 += 2) {
                    float f20 = fArr[i10];
                    if (f20 < rectF.left) {
                        rectF.left = f20;
                    }
                    if (f20 > rectF.right) {
                        rectF.right = f20;
                    }
                    float f21 = fArr[i10 + 1];
                    if (f21 < rectF.top) {
                        rectF.top = f21;
                    }
                    if (f21 > rectF.bottom) {
                        rectF.bottom = f21;
                    }
                }
                float f22 = rectF.left;
                float f23 = rectF.top;
                bVar2 = new C12803g.b(f22, f23, rectF.right - f22, rectF.bottom - f23);
            } else {
                z10 = false;
                z11 = true;
            }
        } else {
            z10 = false;
            z11 = true;
        }
        float fFloor = fM48798f + (((float) Math.floor((bVar2.f46619a - fM48798f) / fM48798f2)) * fM48798f2);
        float fM48774b3 = bVar2.m48774b();
        float fM48775c2 = bVar2.m48775c();
        C12803g.b bVar6 = new C12803g.b(0.0f, 0.0f, fM48798f2, fM48799i);
        boolean zM48895m0 = m48895m0();
        for (float fFloor2 = fM48799i2 + (((float) Math.floor((bVar2.f46620b - fM48799i2) / fM48799i)) * fM48799i); fFloor2 < fM48775c2; fFloor2 += fM48799i) {
            float f24 = fFloor;
            while (f24 < fM48774b3) {
                bVar6.f46619a = f24;
                bVar6.f46620b = fFloor2;
                m48866S0();
                if (!this.f46835d.f46871a.f46684v.booleanValue()) {
                    m48858O0(bVar6.f46619a, bVar6.f46620b, bVar6.f46621c, bVar6.f46622d);
                }
                C12803g.b bVar7 = yVar.f46800p;
                if (bVar7 != null) {
                    this.f46832a.concat(m48898o(bVar6, bVar7, c12801e));
                } else {
                    Boolean bool2 = yVar.f46820r;
                    boolean z13 = (bool2 == null || bool2.booleanValue()) ? z11 : z10;
                    this.f46832a.translate(f24, fFloor2);
                    if (!z13) {
                        Canvas canvas = this.f46832a;
                        C12803g.b bVar8 = k0Var.f46762h;
                        canvas.scale(bVar8.f46621c, bVar8.f46622d);
                    }
                }
                Iterator<C12803g.n0> it = yVar.f46738i.iterator();
                while (it.hasNext()) {
                    m48831A0(it.next());
                }
                m48864R0();
                f24 += fM48798f2;
                fFloor = fFloor;
            }
        }
        if (zM48895m0) {
            m48889j0(yVar);
        }
        m48864R0();
    }

    /* JADX INFO: renamed from: L0 */
    public final void m48852L0(C12803g.z0 z0Var) {
        m48829y("TextPath render", new Object[0]);
        m48873W0(this.f46835d, z0Var);
        if (m48830A() && m48877Y0()) {
            C12803g.n0 n0VarM48765p = z0Var.f46774a.m48765p(z0Var.f46828o);
            if (n0VarM48765p == null) {
                m48814F("TextPath reference '%s' not found", z0Var.f46828o);
                return;
            }
            C12803g.v vVar = (C12803g.v) n0VarM48765p;
            Path pathM48921f = new d(vVar.f46811o).m48921f();
            Matrix matrix = vVar.f46763n;
            if (matrix != null) {
                pathM48921f.transform(matrix);
            }
            PathMeasure pathMeasure = new PathMeasure(pathM48921f, false);
            C12803g.p pVar = z0Var.f46829p;
            float fM48797e = pVar != null ? pVar.m48797e(this, pathMeasure.getLength()) : 0.0f;
            C12803g.e0.f fVarM48857O = m48857O();
            if (fVarM48857O != C12803g.e0.f.Start) {
                float fM48896n = m48896n(z0Var);
                if (fVarM48857O == C12803g.e0.f.Middle) {
                    fM48896n /= 2.0f;
                }
                fM48797e -= fM48896n;
            }
            m48904r((C12803g.k0) z0Var.mo48779d());
            boolean zM48895m0 = m48895m0();
            m48838E(z0Var, new e(pathM48921f, fM48797e, 0.0f));
            if (zM48895m0) {
                m48889j0(z0Var);
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public final h m48853M(C12803g.n0 n0Var) {
        h hVar = new h();
        m48871V0(hVar, C12803g.e0.m48780a());
        return m48855N(n0Var, hVar);
    }

    /* JADX INFO: renamed from: M0 */
    public final boolean m48854M0() {
        return this.f46835d.f46871a.f46675m.floatValue() < 1.0f || this.f46835d.f46871a.f46656G != null;
    }

    /* JADX INFO: renamed from: N */
    public final h m48855N(C12803g.n0 n0Var, h hVar) {
        int i10;
        ArrayList arrayList = new ArrayList();
        while (true) {
            i10 = 0;
            if (n0Var instanceof C12803g.l0) {
                arrayList.add(0, (C12803g.l0) n0Var);
            }
            Object obj = n0Var.f46775b;
            if (obj == null) {
                break;
            }
            n0Var = (C12803g.n0) obj;
        }
        int size = arrayList.size();
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            m48873W0(hVar, (C12803g.l0) obj2);
        }
        h hVar2 = this.f46835d;
        hVar.f46877g = hVar2.f46877g;
        hVar.f46876f = hVar2.f46876f;
        return hVar;
    }

    /* JADX INFO: renamed from: N0 */
    public final void m48856N0() {
        this.f46835d = new h();
        this.f46836e = new Stack<>();
        m48871V0(this.f46835d, C12803g.e0.m48780a());
        h hVar = this.f46835d;
        hVar.f46876f = null;
        hVar.f46878h = false;
        this.f46836e.push(new h(hVar));
        this.f46838g = new Stack<>();
        this.f46837f = new Stack<>();
    }

    /* JADX INFO: renamed from: O */
    public final C12803g.e0.f m48857O() {
        C12803g.e0.f fVar;
        C12803g.e0 e0Var = this.f46835d.f46871a;
        if (e0Var.f46682t == C12803g.e0.h.LTR || (fVar = e0Var.f46683u) == C12803g.e0.f.Middle) {
            return e0Var.f46683u;
        }
        C12803g.e0.f fVar2 = C12803g.e0.f.Start;
        return fVar == fVar2 ? C12803g.e0.f.End : fVar2;
    }

    /* JADX INFO: renamed from: O0 */
    public final void m48858O0(float f10, float f11, float f12, float f13) {
        float fM48798f = f12 + f10;
        float fM48799i = f13 + f11;
        C12803g.c cVar = this.f46835d.f46871a.f46685w;
        if (cVar != null) {
            f10 += cVar.f46632d.m48798f(this);
            f11 += this.f46835d.f46871a.f46685w.f46629a.m48799i(this);
            fM48798f -= this.f46835d.f46871a.f46685w.f46630b.m48798f(this);
            fM48799i -= this.f46835d.f46871a.f46685w.f46631c.m48799i(this);
        }
        this.f46832a.clipRect(f10, f11, fM48798f, fM48799i);
    }

    /* JADX INFO: renamed from: P */
    public final Path.FillType m48859P() {
        C12803g.e0.a aVar = this.f46835d.f46871a.f46655F;
        return (aVar == null || aVar != C12803g.e0.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* JADX INFO: renamed from: P0 */
    public final void m48860P0(h hVar, boolean z10, C12803g.o0 o0Var) {
        int i10;
        C12803g.e0 e0Var = hVar.f46871a;
        float fFloatValue = (z10 ? e0Var.f46666d : e0Var.f46668f).floatValue();
        if (o0Var instanceof C12803g.f) {
            i10 = ((C12803g.f) o0Var).f46731a;
        } else if (!(o0Var instanceof C12803g.g)) {
            return;
        } else {
            i10 = hVar.f46871a.f46676n.f46731a;
        }
        int iM48828x = m48828x(i10, fFloatValue);
        if (z10) {
            hVar.f46874d.setColor(iM48828x);
        } else {
            hVar.f46875e.setColor(iM48828x);
        }
    }

    /* JADX INFO: renamed from: Q */
    public float m48861Q() {
        return this.f46835d.f46874d.getTextSize();
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m48862Q0(boolean z10, C12803g.c0 c0Var) {
        if (z10) {
            if (m48872W(c0Var.f46766e, 2147483648L)) {
                h hVar = this.f46835d;
                C12803g.e0 e0Var = hVar.f46871a;
                C12803g.o0 o0Var = c0Var.f46766e.f46657H;
                e0Var.f46664b = o0Var;
                hVar.f46872b = o0Var != null;
            }
            if (m48872W(c0Var.f46766e, 4294967296L)) {
                this.f46835d.f46871a.f46666d = c0Var.f46766e.f46658I;
            }
            if (m48872W(c0Var.f46766e, 6442450944L)) {
                h hVar2 = this.f46835d;
                m48860P0(hVar2, z10, hVar2.f46871a.f46664b);
                return;
            }
            return;
        }
        if (m48872W(c0Var.f46766e, 2147483648L)) {
            h hVar3 = this.f46835d;
            C12803g.e0 e0Var2 = hVar3.f46871a;
            C12803g.o0 o0Var2 = c0Var.f46766e.f46657H;
            e0Var2.f46667e = o0Var2;
            hVar3.f46873c = o0Var2 != null;
        }
        if (m48872W(c0Var.f46766e, 4294967296L)) {
            this.f46835d.f46871a.f46668f = c0Var.f46766e.f46658I;
        }
        if (m48872W(c0Var.f46766e, 6442450944L)) {
            h hVar4 = this.f46835d;
            m48860P0(hVar4, z10, hVar4.f46871a.f46667e);
        }
    }

    /* JADX INFO: renamed from: R */
    public float m48863R() {
        return this.f46835d.f46874d.getTextSize() / 2.0f;
    }

    /* JADX INFO: renamed from: R0 */
    public final void m48864R0() {
        this.f46832a.restore();
        this.f46835d = this.f46836e.pop();
    }

    /* JADX INFO: renamed from: S */
    public C12803g.b m48865S() {
        h hVar = this.f46835d;
        C12803g.b bVar = hVar.f46877g;
        return bVar != null ? bVar : hVar.f46876f;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m48866S0() {
        this.f46832a.save();
        this.f46836e.push(this.f46835d);
        this.f46835d = new h(this.f46835d);
    }

    /* JADX INFO: renamed from: T */
    public float m48867T() {
        return this.f46833b;
    }

    /* JADX INFO: renamed from: T0 */
    public final String m48868T0(String str, boolean z10, boolean z11) {
        if (this.f46835d.f46878h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", BuildConfig.FLAVOR).replaceAll("\\t", " ");
        if (z10) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", BuildConfig.FLAVOR);
        }
        if (z11) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", BuildConfig.FLAVOR);
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    /* JADX INFO: renamed from: U */
    public final Path.FillType m48869U() {
        C12803g.e0.a aVar = this.f46835d.f46871a.f46665c;
        return (aVar == null || aVar != C12803g.e0.a.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m48870U0(C12803g.k0 k0Var) {
        if (k0Var.f46775b == null || k0Var.f46762h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (this.f46838g.peek().invert(matrix)) {
            C12803g.b bVar = k0Var.f46762h;
            float f10 = bVar.f46619a;
            float f11 = bVar.f46620b;
            float fM48774b = bVar.m48774b();
            C12803g.b bVar2 = k0Var.f46762h;
            float f12 = bVar2.f46620b;
            float fM48774b2 = bVar2.m48774b();
            float fM48775c = k0Var.f46762h.m48775c();
            C12803g.b bVar3 = k0Var.f46762h;
            float[] fArr = {f10, f11, fM48774b, f12, fM48774b2, fM48775c, bVar3.f46619a, bVar3.m48775c()};
            matrix.preConcat(this.f46832a.getMatrix());
            matrix.mapPoints(fArr);
            float f13 = fArr[0];
            float f14 = fArr[1];
            RectF rectF = new RectF(f13, f14, f13, f14);
            for (int i10 = 2; i10 <= 6; i10 += 2) {
                float f15 = fArr[i10];
                if (f15 < rectF.left) {
                    rectF.left = f15;
                }
                if (f15 > rectF.right) {
                    rectF.right = f15;
                }
                float f16 = fArr[i10 + 1];
                if (f16 < rectF.top) {
                    rectF.top = f16;
                }
                if (f16 > rectF.bottom) {
                    rectF.bottom = f16;
                }
            }
            C12803g.k0 k0Var2 = (C12803g.k0) this.f46837f.peek();
            C12803g.b bVar4 = k0Var2.f46762h;
            if (bVar4 == null) {
                k0Var2.f46762h = C12803g.b.m48773a(rectF.left, rectF.top, rectF.right, rectF.bottom);
            } else {
                bVar4.m48777e(C12803g.b.m48773a(rectF.left, rectF.top, rectF.right, rectF.bottom));
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final void m48871V0(h hVar, C12803g.e0 e0Var) {
        if (m48872W(e0Var, 4096L)) {
            hVar.f46871a.f46676n = e0Var.f46676n;
        }
        if (m48872W(e0Var, 2048L)) {
            hVar.f46871a.f46675m = e0Var.f46675m;
        }
        if (m48872W(e0Var, 1L)) {
            hVar.f46871a.f46664b = e0Var.f46664b;
            C12803g.o0 o0Var = e0Var.f46664b;
            hVar.f46872b = (o0Var == null || o0Var == C12803g.f.f46730c) ? false : true;
        }
        if (m48872W(e0Var, 4L)) {
            hVar.f46871a.f46666d = e0Var.f46666d;
        }
        if (m48872W(e0Var, 6149L)) {
            m48860P0(hVar, true, hVar.f46871a.f46664b);
        }
        if (m48872W(e0Var, 2L)) {
            hVar.f46871a.f46665c = e0Var.f46665c;
        }
        if (m48872W(e0Var, 8L)) {
            hVar.f46871a.f46667e = e0Var.f46667e;
            C12803g.o0 o0Var2 = e0Var.f46667e;
            hVar.f46873c = (o0Var2 == null || o0Var2 == C12803g.f.f46730c) ? false : true;
        }
        if (m48872W(e0Var, 16L)) {
            hVar.f46871a.f46668f = e0Var.f46668f;
        }
        if (m48872W(e0Var, 6168L)) {
            m48860P0(hVar, false, hVar.f46871a.f46667e);
        }
        if (m48872W(e0Var, 34359738368L)) {
            hVar.f46871a.f46661L = e0Var.f46661L;
        }
        if (m48872W(e0Var, 32L)) {
            C12803g.e0 e0Var2 = hVar.f46871a;
            C12803g.p pVar = e0Var.f46669g;
            e0Var2.f46669g = pVar;
            hVar.f46875e.setStrokeWidth(pVar.m48796c(this));
        }
        if (m48872W(e0Var, 64L)) {
            hVar.f46871a.f46670h = e0Var.f46670h;
            int i10 = a.f46841b[e0Var.f46670h.ordinal()];
            if (i10 == 1) {
                hVar.f46875e.setStrokeCap(Paint.Cap.BUTT);
            } else if (i10 == 2) {
                hVar.f46875e.setStrokeCap(Paint.Cap.ROUND);
            } else if (i10 == 3) {
                hVar.f46875e.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (m48872W(e0Var, 128L)) {
            hVar.f46871a.f46671i = e0Var.f46671i;
            int i11 = a.f46842c[e0Var.f46671i.ordinal()];
            if (i11 == 1) {
                hVar.f46875e.setStrokeJoin(Paint.Join.MITER);
            } else if (i11 == 2) {
                hVar.f46875e.setStrokeJoin(Paint.Join.ROUND);
            } else if (i11 == 3) {
                hVar.f46875e.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (m48872W(e0Var, 256L)) {
            hVar.f46871a.f46672j = e0Var.f46672j;
            hVar.f46875e.setStrokeMiter(e0Var.f46672j.floatValue());
        }
        if (m48872W(e0Var, 512L)) {
            hVar.f46871a.f46673k = e0Var.f46673k;
        }
        if (m48872W(e0Var, 1024L)) {
            hVar.f46871a.f46674l = e0Var.f46674l;
        }
        Typeface typefaceM48908t = null;
        if (m48872W(e0Var, 1536L)) {
            C12803g.p[] pVarArr = hVar.f46871a.f46673k;
            if (pVarArr == null) {
                hVar.f46875e.setPathEffect(null);
            } else {
                int length = pVarArr.length;
                int i12 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i12];
                float f10 = 0.0f;
                for (int i13 = 0; i13 < i12; i13++) {
                    float fM48796c = hVar.f46871a.f46673k[i13 % length].m48796c(this);
                    fArr[i13] = fM48796c;
                    f10 += fM48796c;
                }
                if (f10 == 0.0f) {
                    hVar.f46875e.setPathEffect(null);
                } else {
                    float fM48796c2 = hVar.f46871a.f46674l.m48796c(this);
                    if (fM48796c2 < 0.0f) {
                        fM48796c2 = (fM48796c2 % f10) + f10;
                    }
                    hVar.f46875e.setPathEffect(new DashPathEffect(fArr, fM48796c2));
                }
            }
        }
        if (m48872W(e0Var, 16384L)) {
            float fM48861Q = m48861Q();
            hVar.f46871a.f46678p = e0Var.f46678p;
            hVar.f46874d.setTextSize(e0Var.f46678p.m48797e(this, fM48861Q));
            hVar.f46875e.setTextSize(e0Var.f46678p.m48797e(this, fM48861Q));
        }
        if (m48872W(e0Var, 8192L)) {
            hVar.f46871a.f46677o = e0Var.f46677o;
        }
        if (m48872W(e0Var, 32768L)) {
            if (e0Var.f46679q.intValue() == -1 && hVar.f46871a.f46679q.intValue() > 100) {
                C12803g.e0 e0Var3 = hVar.f46871a;
                e0Var3.f46679q = Integer.valueOf(e0Var3.f46679q.intValue() - 100);
            } else if (e0Var.f46679q.intValue() != 1 || hVar.f46871a.f46679q.intValue() >= 900) {
                hVar.f46871a.f46679q = e0Var.f46679q;
            } else {
                C12803g.e0 e0Var4 = hVar.f46871a;
                e0Var4.f46679q = Integer.valueOf(e0Var4.f46679q.intValue() + 100);
            }
        }
        if (m48872W(e0Var, 65536L)) {
            hVar.f46871a.f46680r = e0Var.f46680r;
        }
        if (m48872W(e0Var, 106496L)) {
            if (hVar.f46871a.f46677o != null && this.f46834c != null) {
                C12803g.m48750k();
                for (String str : hVar.f46871a.f46677o) {
                    C12803g.e0 e0Var5 = hVar.f46871a;
                    typefaceM48908t = m48908t(str, e0Var5.f46679q, e0Var5.f46680r);
                    if (typefaceM48908t != null) {
                        break;
                    }
                }
            }
            if (typefaceM48908t == null) {
                C12803g.e0 e0Var6 = hVar.f46871a;
                typefaceM48908t = m48908t("serif", e0Var6.f46679q, e0Var6.f46680r);
            }
            hVar.f46874d.setTypeface(typefaceM48908t);
            hVar.f46875e.setTypeface(typefaceM48908t);
        }
        if (m48872W(e0Var, 131072L)) {
            hVar.f46871a.f46681s = e0Var.f46681s;
            Paint paint = hVar.f46874d;
            C12803g.e0.g gVar = e0Var.f46681s;
            C12803g.e0.g gVar2 = C12803g.e0.g.LineThrough;
            paint.setStrikeThruText(gVar == gVar2);
            Paint paint2 = hVar.f46874d;
            C12803g.e0.g gVar3 = e0Var.f46681s;
            C12803g.e0.g gVar4 = C12803g.e0.g.Underline;
            paint2.setUnderlineText(gVar3 == gVar4);
            hVar.f46875e.setStrikeThruText(e0Var.f46681s == gVar2);
            hVar.f46875e.setUnderlineText(e0Var.f46681s == gVar4);
        }
        if (m48872W(e0Var, 68719476736L)) {
            hVar.f46871a.f46682t = e0Var.f46682t;
        }
        if (m48872W(e0Var, 262144L)) {
            hVar.f46871a.f46683u = e0Var.f46683u;
        }
        if (m48872W(e0Var, 524288L)) {
            hVar.f46871a.f46684v = e0Var.f46684v;
        }
        if (m48872W(e0Var, 2097152L)) {
            hVar.f46871a.f46686x = e0Var.f46686x;
        }
        if (m48872W(e0Var, 4194304L)) {
            hVar.f46871a.f46687y = e0Var.f46687y;
        }
        if (m48872W(e0Var, 8388608L)) {
            hVar.f46871a.f46688z = e0Var.f46688z;
        }
        if (m48872W(e0Var, 16777216L)) {
            hVar.f46871a.f46650A = e0Var.f46650A;
        }
        if (m48872W(e0Var, 33554432L)) {
            hVar.f46871a.f46651B = e0Var.f46651B;
        }
        if (m48872W(e0Var, 1048576L)) {
            hVar.f46871a.f46685w = e0Var.f46685w;
        }
        if (m48872W(e0Var, 268435456L)) {
            hVar.f46871a.f46654E = e0Var.f46654E;
        }
        if (m48872W(e0Var, 536870912L)) {
            hVar.f46871a.f46655F = e0Var.f46655F;
        }
        if (m48872W(e0Var, 1073741824L)) {
            hVar.f46871a.f46656G = e0Var.f46656G;
        }
        if (m48872W(e0Var, 67108864L)) {
            hVar.f46871a.f46652C = e0Var.f46652C;
        }
        if (m48872W(e0Var, 134217728L)) {
            hVar.f46871a.f46653D = e0Var.f46653D;
        }
        if (m48872W(e0Var, 8589934592L)) {
            hVar.f46871a.f46659J = e0Var.f46659J;
        }
        if (m48872W(e0Var, 17179869184L)) {
            hVar.f46871a.f46660K = e0Var.f46660K;
        }
        if (m48872W(e0Var, 137438953472L)) {
            hVar.f46871a.f46662M = e0Var.f46662M;
        }
    }

    /* JADX INFO: renamed from: W */
    public final boolean m48872W(C12803g.e0 e0Var, long j10) {
        return (e0Var.f46663a & j10) != 0;
    }

    /* JADX INFO: renamed from: W0 */
    public final void m48873W0(h hVar, C12803g.l0 l0Var) {
        hVar.f46871a.m48781b(l0Var.f46775b == null);
        C12803g.e0 e0Var = l0Var.f46766e;
        if (e0Var != null) {
            m48871V0(hVar, e0Var);
        }
        if (this.f46834c.m48763n()) {
            for (C12798b.p pVar : this.f46834c.m48755d()) {
                if (C12798b.m48691l(this.f46839h, pVar.f46557a, l0Var)) {
                    m48871V0(hVar, pVar.f46558b);
                }
            }
        }
        C12803g.e0 e0Var2 = l0Var.f46767f;
        if (e0Var2 != null) {
            m48871V0(hVar, e0Var2);
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m48874X(boolean z10, C12803g.b bVar, C12803g.m0 m0Var) {
        float fM48797e;
        float f10;
        float fM48797e2;
        float f11;
        String str = m0Var.f46757l;
        if (str != null) {
            m48843H(m0Var, str);
        }
        Boolean bool = m0Var.f46754i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        h hVar = this.f46835d;
        Paint paint = z10 ? hVar.f46874d : hVar.f46875e;
        if (z11) {
            C12803g.b bVarM48865S = m48865S();
            C12803g.p pVar = m0Var.f46770m;
            float fM48798f = pVar != null ? pVar.m48798f(this) : 0.0f;
            C12803g.p pVar2 = m0Var.f46771n;
            fM48797e = pVar2 != null ? pVar2.m48799i(this) : 0.0f;
            C12803g.p pVar3 = m0Var.f46772o;
            float fM48798f2 = pVar3 != null ? pVar3.m48798f(this) : bVarM48865S.f46621c;
            C12803g.p pVar4 = m0Var.f46773p;
            f11 = fM48798f2;
            f10 = fM48798f;
            fM48797e2 = pVar4 != null ? pVar4.m48799i(this) : 0.0f;
        } else {
            C12803g.p pVar5 = m0Var.f46770m;
            float fM48797e3 = pVar5 != null ? pVar5.m48797e(this, 1.0f) : 0.0f;
            C12803g.p pVar6 = m0Var.f46771n;
            fM48797e = pVar6 != null ? pVar6.m48797e(this, 1.0f) : 0.0f;
            C12803g.p pVar7 = m0Var.f46772o;
            float fM48797e4 = pVar7 != null ? pVar7.m48797e(this, 1.0f) : 1.0f;
            C12803g.p pVar8 = m0Var.f46773p;
            f10 = fM48797e3;
            fM48797e2 = pVar8 != null ? pVar8.m48797e(this, 1.0f) : 0.0f;
            f11 = fM48797e4;
        }
        float f12 = fM48797e;
        m48866S0();
        this.f46835d = m48853M(m0Var);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(bVar.f46619a, bVar.f46620b);
            matrix.preScale(bVar.f46621c, bVar.f46622d);
        }
        Matrix matrix2 = m0Var.f46755j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = m0Var.f46753h.size();
        if (size == 0) {
            m48864R0();
            if (z10) {
                this.f46835d.f46872b = false;
                return;
            } else {
                this.f46835d.f46873c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<C12803g.n0> it = m0Var.f46753h.iterator();
        float f13 = -1.0f;
        while (it.hasNext()) {
            C12803g.d0 d0Var = (C12803g.d0) it.next();
            Float f14 = d0Var.f46638h;
            float fFloatValue = f14 != null ? f14.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f13) {
                fArr[i10] = fFloatValue;
                f13 = fFloatValue;
            } else {
                fArr[i10] = f13;
            }
            m48866S0();
            m48873W0(this.f46835d, d0Var);
            C12803g.e0 e0Var = this.f46835d.f46871a;
            C12803g.f fVar = (C12803g.f) e0Var.f46652C;
            if (fVar == null) {
                fVar = C12803g.f.f46729b;
            }
            iArr[i10] = m48828x(fVar.f46731a, e0Var.f46653D.floatValue());
            i10++;
            m48864R0();
        }
        if ((f10 == f11 && f12 == fM48797e2) || size == 1) {
            m48864R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        C12803g.k kVar = m0Var.f46756k;
        if (kVar != null) {
            if (kVar == C12803g.k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (kVar == C12803g.k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        m48864R0();
        LinearGradient linearGradient = new LinearGradient(f10, f12, f11, fM48797e2, iArr, fArr, tileMode2);
        linearGradient.setLocalMatrix(matrix);
        paint.setShader(linearGradient);
        paint.setAlpha(m48827w(this.f46835d.f46871a.f46666d.floatValue()));
    }

    /* JADX INFO: renamed from: X0 */
    public final void m48875X0() {
        int iM48828x;
        C12803g.e0 e0Var = this.f46835d.f46871a;
        C12803g.o0 o0Var = e0Var.f46659J;
        if (o0Var instanceof C12803g.f) {
            iM48828x = ((C12803g.f) o0Var).f46731a;
        } else if (!(o0Var instanceof C12803g.g)) {
            return;
        } else {
            iM48828x = e0Var.f46676n.f46731a;
        }
        Float f10 = e0Var.f46660K;
        if (f10 != null) {
            iM48828x = m48828x(iM48828x, f10.floatValue());
        }
        this.f46832a.drawColor(iM48828x);
    }

    /* JADX INFO: renamed from: Y */
    public final Path m48876Y(C12803g.d dVar) {
        C12803g.p pVar = dVar.f46635o;
        float fM48798f = pVar != null ? pVar.m48798f(this) : 0.0f;
        C12803g.p pVar2 = dVar.f46636p;
        float fM48799i = pVar2 != null ? pVar2.m48799i(this) : 0.0f;
        float fM48796c = dVar.f46637q.m48796c(this);
        float f10 = fM48798f - fM48796c;
        float f11 = fM48799i - fM48796c;
        float f12 = fM48798f + fM48796c;
        float f13 = fM48799i + fM48796c;
        if (dVar.f46762h == null) {
            float f14 = 2.0f * fM48796c;
            dVar.f46762h = new C12803g.b(f10, f11, f14, f14);
        }
        float f15 = fM48796c * 0.5522848f;
        Path path = new Path();
        path.moveTo(fM48798f, f11);
        float f16 = fM48798f + f15;
        float f17 = fM48799i - f15;
        path.cubicTo(f16, f11, f12, f17, f12, fM48799i);
        float f18 = fM48799i + f15;
        path.cubicTo(f12, f18, f16, f13, fM48798f, f13);
        float f19 = fM48798f - f15;
        path.cubicTo(f19, f13, f10, f18, f10, fM48799i);
        path.cubicTo(f10, f17, f19, f11, fM48798f, f11);
        path.close();
        return path;
    }

    /* JADX INFO: renamed from: Y0 */
    public final boolean m48877Y0() {
        Boolean bool = this.f46835d.f46871a.f46651B;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: Z */
    public final Path m48878Z(C12803g.i iVar) {
        C12803g.p pVar = iVar.f46744o;
        float fM48798f = pVar != null ? pVar.m48798f(this) : 0.0f;
        C12803g.p pVar2 = iVar.f46745p;
        float fM48799i = pVar2 != null ? pVar2.m48799i(this) : 0.0f;
        float fM48798f2 = iVar.f46746q.m48798f(this);
        float fM48799i2 = iVar.f46747r.m48799i(this);
        float f10 = fM48798f - fM48798f2;
        float f11 = fM48799i - fM48799i2;
        float f12 = fM48798f + fM48798f2;
        float f13 = fM48799i + fM48799i2;
        if (iVar.f46762h == null) {
            iVar.f46762h = new C12803g.b(f10, f11, fM48798f2 * 2.0f, 2.0f * fM48799i2);
        }
        float f14 = fM48798f2 * 0.5522848f;
        float f15 = fM48799i2 * 0.5522848f;
        Path path = new Path();
        path.moveTo(fM48798f, f11);
        float f16 = fM48798f + f14;
        float f17 = fM48799i - f15;
        path.cubicTo(f16, f11, f12, f17, f12, fM48799i);
        float f18 = fM48799i + f15;
        path.cubicTo(f12, f18, f16, f13, fM48798f, f13);
        float f19 = fM48798f - f14;
        path.cubicTo(f19, f13, f10, f18, f10, fM48799i);
        path.cubicTo(f10, f17, f19, f11, fM48798f, f11);
        path.close();
        return path;
    }

    /* JADX INFO: renamed from: a0 */
    public final Path m48879a0(C12803g.q qVar) {
        C12803g.p pVar = qVar.f46785o;
        float fM48798f = pVar == null ? 0.0f : pVar.m48798f(this);
        C12803g.p pVar2 = qVar.f46786p;
        float fM48799i = pVar2 == null ? 0.0f : pVar2.m48799i(this);
        C12803g.p pVar3 = qVar.f46787q;
        float fM48798f2 = pVar3 == null ? 0.0f : pVar3.m48798f(this);
        C12803g.p pVar4 = qVar.f46788r;
        float fM48799i2 = pVar4 != null ? pVar4.m48799i(this) : 0.0f;
        if (qVar.f46762h == null) {
            qVar.f46762h = new C12803g.b(Math.min(fM48798f, fM48798f2), Math.min(fM48799i, fM48799i2), Math.abs(fM48798f2 - fM48798f), Math.abs(fM48799i2 - fM48799i));
        }
        Path path = new Path();
        path.moveTo(fM48798f, fM48799i);
        path.lineTo(fM48798f2, fM48799i2);
        return path;
    }

    /* JADX INFO: renamed from: b0 */
    public final Path m48880b0(C12803g.z zVar) {
        Path path = new Path();
        float[] fArr = zVar.f46827o;
        path.moveTo(fArr[0], fArr[1]);
        int i10 = 2;
        while (true) {
            float[] fArr2 = zVar.f46827o;
            if (i10 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i10], fArr2[i10 + 1]);
            i10 += 2;
        }
        if (zVar instanceof C12803g.a0) {
            path.close();
        }
        if (zVar.f46762h == null) {
            zVar.f46762h = m48894m(path);
        }
        return path;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:24:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX INFO: renamed from: c0 */
    public final Path m48881c0(C12803g.b0 b0Var) {
        float fM48798f;
        float fM48799i;
        float fMin;
        C12803g.p pVar;
        float fM48798f2;
        C12803g.p pVar2;
        float fM48799i2;
        float fM48798f3;
        float fM48799i3;
        float f10;
        float f11;
        Path path;
        C12803g.p pVar3 = b0Var.f46627s;
        if (pVar3 == null && b0Var.f46628t == null) {
            fM48798f = 0.0f;
        } else {
            if (pVar3 != null) {
                if (b0Var.f46628t == null) {
                    fM48798f = pVar3.m48798f(this);
                } else {
                    fM48798f = pVar3.m48798f(this);
                    fM48799i = b0Var.f46628t.m48799i(this);
                }
                fMin = Math.min(fM48798f, b0Var.f46625q.m48798f(this) / 2.0f);
                float fMin2 = Math.min(fM48799i, b0Var.f46626r.m48799i(this) / 2.0f);
                pVar = b0Var.f46623o;
                if (pVar != null) {
                    fM48798f2 = pVar.m48798f(this);
                } else {
                    fM48798f2 = 0.0f;
                }
                pVar2 = b0Var.f46624p;
                if (pVar2 != null) {
                    fM48799i2 = pVar2.m48799i(this);
                } else {
                    fM48799i2 = 0.0f;
                }
                fM48798f3 = b0Var.f46625q.m48798f(this);
                fM48799i3 = b0Var.f46626r.m48799i(this);
                if (b0Var.f46762h == null) {
                    b0Var.f46762h = new C12803g.b(fM48798f2, fM48799i2, fM48798f3, fM48799i3);
                }
                f10 = fM48798f3 + fM48798f2;
                f11 = fM48799i2 + fM48799i3;
                path = new Path();
                if (fMin != 0.0f || fMin2 == 0.0f) {
                    path.moveTo(fM48798f2, fM48799i2);
                    path.lineTo(f10, fM48799i2);
                    path.lineTo(f10, f11);
                    path.lineTo(fM48798f2, f11);
                    path.lineTo(fM48798f2, fM48799i2);
                } else {
                    float f12 = fMin * 0.5522848f;
                    float f13 = 0.5522848f * fMin2;
                    float f14 = fM48799i2 + fMin2;
                    path.moveTo(fM48798f2, f14);
                    float f15 = f14 - f13;
                    float f16 = fM48798f2 + fMin;
                    float f17 = f16 - f12;
                    path.cubicTo(fM48798f2, f15, f17, fM48799i2, f16, fM48799i2);
                    float f18 = f10 - fMin;
                    path.lineTo(f18, fM48799i2);
                    float f19 = f18 + f12;
                    path.cubicTo(f19, fM48799i2, f10, f15, f10, f14);
                    float f20 = f11 - fMin2;
                    path.lineTo(f10, f20);
                    float f21 = f20 + f13;
                    path.cubicTo(f10, f21, f19, f11, f18, f11);
                    path.lineTo(f16, f11);
                    float f22 = fM48798f2;
                    path.cubicTo(f17, f11, f22, f21, fM48798f2, f20);
                    path.lineTo(f22, f14);
                }
                path.close();
                return path;
            }
            fM48798f = b0Var.f46628t.m48799i(this);
        }
        fM48799i = fM48798f;
        fMin = Math.min(fM48798f, b0Var.f46625q.m48798f(this) / 2.0f);
        float fMin3 = Math.min(fM48799i, b0Var.f46626r.m48799i(this) / 2.0f);
        pVar = b0Var.f46623o;
        if (pVar != null) {
            fM48798f2 = pVar.m48798f(this);
        } else {
            fM48798f2 = 0.0f;
        }
        pVar2 = b0Var.f46624p;
        if (pVar2 != null) {
            fM48799i2 = pVar2.m48799i(this);
        } else {
            fM48799i2 = 0.0f;
        }
        fM48798f3 = b0Var.f46625q.m48798f(this);
        fM48799i3 = b0Var.f46626r.m48799i(this);
        if (b0Var.f46762h == null) {
            b0Var.f46762h = new C12803g.b(fM48798f2, fM48799i2, fM48798f3, fM48799i3);
        }
        f10 = fM48798f3 + fM48798f2;
        f11 = fM48799i2 + fM48799i3;
        path = new Path();
        if (fMin != 0.0f) {
            path.moveTo(fM48798f2, fM48799i2);
            path.lineTo(f10, fM48799i2);
            path.lineTo(f10, f11);
            path.lineTo(fM48798f2, f11);
            path.lineTo(fM48798f2, fM48799i2);
        } else {
            path.moveTo(fM48798f2, fM48799i2);
            path.lineTo(f10, fM48799i2);
            path.lineTo(f10, f11);
            path.lineTo(fM48798f2, f11);
            path.lineTo(fM48798f2, fM48799i2);
        }
        path.close();
        return path;
    }

    /* JADX INFO: renamed from: d0 */
    public final Path m48882d0(C12803g.w0 w0Var) {
        List<C12803g.p> list = w0Var.f46615o;
        float fM48799i = 0.0f;
        float fM48798f = (list == null || list.size() == 0) ? 0.0f : w0Var.f46615o.get(0).m48798f(this);
        List<C12803g.p> list2 = w0Var.f46616p;
        float fM48799i2 = (list2 == null || list2.size() == 0) ? 0.0f : w0Var.f46616p.get(0).m48799i(this);
        List<C12803g.p> list3 = w0Var.f46617q;
        float fM48798f2 = (list3 == null || list3.size() == 0) ? 0.0f : w0Var.f46617q.get(0).m48798f(this);
        List<C12803g.p> list4 = w0Var.f46618r;
        if (list4 != null && list4.size() != 0) {
            fM48799i = w0Var.f46618r.get(0).m48799i(this);
        }
        if (this.f46835d.f46871a.f46683u != C12803g.e0.f.Start) {
            float fM48896n = m48896n(w0Var);
            if (this.f46835d.f46871a.f46683u == C12803g.e0.f.Middle) {
                fM48896n /= 2.0f;
            }
            fM48798f -= fM48896n;
        }
        if (w0Var.f46762h == null) {
            i iVar = new i(fM48798f, fM48799i2);
            m48838E(w0Var, iVar);
            RectF rectF = iVar.f46882d;
            w0Var.f46762h = new C12803g.b(rectF.left, rectF.top, rectF.width(), iVar.f46882d.height());
        }
        Path path = new Path();
        m48838E(w0Var, new g(fM48798f + fM48798f2, fM48799i2 + fM48799i, path));
        return path;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m48883e0(boolean z10, C12803g.b bVar, C12803g.q0 q0Var) {
        float f10;
        float fM48797e;
        float f11;
        String str = q0Var.f46757l;
        if (str != null) {
            m48843H(q0Var, str);
        }
        Boolean bool = q0Var.f46754i;
        int i10 = 0;
        boolean z11 = bool != null && bool.booleanValue();
        h hVar = this.f46835d;
        Paint paint = z10 ? hVar.f46874d : hVar.f46875e;
        if (z11) {
            C12803g.p pVar = new C12803g.p(50.0f, C12803g.d1.percent);
            C12803g.p pVar2 = q0Var.f46789m;
            float fM48798f = pVar2 != null ? pVar2.m48798f(this) : pVar.m48798f(this);
            C12803g.p pVar3 = q0Var.f46790n;
            float fM48799i = pVar3 != null ? pVar3.m48799i(this) : pVar.m48799i(this);
            C12803g.p pVar4 = q0Var.f46791o;
            fM48797e = pVar4 != null ? pVar4.m48796c(this) : pVar.m48796c(this);
            f10 = fM48798f;
            f11 = fM48799i;
        } else {
            C12803g.p pVar5 = q0Var.f46789m;
            float fM48797e2 = pVar5 != null ? pVar5.m48797e(this, 1.0f) : 0.5f;
            C12803g.p pVar6 = q0Var.f46790n;
            float fM48797e3 = pVar6 != null ? pVar6.m48797e(this, 1.0f) : 0.5f;
            C12803g.p pVar7 = q0Var.f46791o;
            f10 = fM48797e2;
            fM48797e = pVar7 != null ? pVar7.m48797e(this, 1.0f) : 0.5f;
            f11 = fM48797e3;
        }
        m48866S0();
        this.f46835d = m48853M(q0Var);
        Matrix matrix = new Matrix();
        if (!z11) {
            matrix.preTranslate(bVar.f46619a, bVar.f46620b);
            matrix.preScale(bVar.f46621c, bVar.f46622d);
        }
        Matrix matrix2 = q0Var.f46755j;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        int size = q0Var.f46753h.size();
        if (size == 0) {
            m48864R0();
            if (z10) {
                this.f46835d.f46872b = false;
                return;
            } else {
                this.f46835d.f46873c = false;
                return;
            }
        }
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        Iterator<C12803g.n0> it = q0Var.f46753h.iterator();
        float f12 = -1.0f;
        while (it.hasNext()) {
            C12803g.d0 d0Var = (C12803g.d0) it.next();
            Float f13 = d0Var.f46638h;
            float fFloatValue = f13 != null ? f13.floatValue() : 0.0f;
            if (i10 == 0 || fFloatValue >= f12) {
                fArr[i10] = fFloatValue;
                f12 = fFloatValue;
            } else {
                fArr[i10] = f12;
            }
            m48866S0();
            m48873W0(this.f46835d, d0Var);
            C12803g.e0 e0Var = this.f46835d.f46871a;
            C12803g.f fVar = (C12803g.f) e0Var.f46652C;
            if (fVar == null) {
                fVar = C12803g.f.f46729b;
            }
            iArr[i10] = m48828x(fVar.f46731a, e0Var.f46653D.floatValue());
            i10++;
            m48864R0();
        }
        if (fM48797e == 0.0f || size == 1) {
            m48864R0();
            paint.setColor(iArr[size - 1]);
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        C12803g.k kVar = q0Var.f46756k;
        if (kVar != null) {
            if (kVar == C12803g.k.reflect) {
                tileMode = Shader.TileMode.MIRROR;
            } else if (kVar == C12803g.k.repeat) {
                tileMode = Shader.TileMode.REPEAT;
            }
        }
        Shader.TileMode tileMode2 = tileMode;
        m48864R0();
        RadialGradient radialGradient = new RadialGradient(f10, f11, fM48797e, iArr, fArr, tileMode2);
        radialGradient.setLocalMatrix(matrix);
        paint.setShader(radialGradient);
        paint.setAlpha(m48827w(this.f46835d.f46871a.f46666d.floatValue()));
    }

    /* JADX INFO: renamed from: f0 */
    public final C12803g.b m48884f0(C12803g.p pVar, C12803g.p pVar2, C12803g.p pVar3, C12803g.p pVar4) {
        float fM48798f = pVar != null ? pVar.m48798f(this) : 0.0f;
        float fM48799i = pVar2 != null ? pVar2.m48799i(this) : 0.0f;
        C12803g.b bVarM48865S = m48865S();
        return new C12803g.b(fM48798f, fM48799i, pVar3 != null ? pVar3.m48798f(this) : bVarM48865S.f46621c, pVar4 != null ? pVar4.m48799i(this) : bVarM48865S.f46622d);
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: g0 */
    public final Path m48885g0(C12803g.k0 k0Var, boolean z10) {
        Path pathM48882d0;
        Path pathM48888j;
        this.f46836e.push(this.f46835d);
        h hVar = new h(this.f46835d);
        this.f46835d = hVar;
        m48873W0(hVar, k0Var);
        if (!m48830A() || !m48877Y0()) {
            this.f46835d = this.f46836e.pop();
            return null;
        }
        if (k0Var instanceof C12803g.e1) {
            if (!z10) {
                m48814F("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            C12803g.e1 e1Var = (C12803g.e1) k0Var;
            C12803g.n0 n0VarM48765p = k0Var.f46774a.m48765p(e1Var.f46724p);
            if (n0VarM48765p == null) {
                m48814F("Use reference '%s' not found", e1Var.f46724p);
                this.f46835d = this.f46836e.pop();
                return null;
            }
            if (!(n0VarM48765p instanceof C12803g.k0)) {
                this.f46835d = this.f46836e.pop();
                return null;
            }
            pathM48882d0 = m48885g0((C12803g.k0) n0VarM48765p, false);
            if (pathM48882d0 == null) {
                return null;
            }
            if (e1Var.f46762h == null) {
                e1Var.f46762h = m48894m(pathM48882d0);
            }
            Matrix matrix = e1Var.f46769o;
            if (matrix != null) {
                pathM48882d0.transform(matrix);
            }
        } else if (k0Var instanceof C12803g.l) {
            C12803g.l lVar = (C12803g.l) k0Var;
            if (k0Var instanceof C12803g.v) {
                pathM48882d0 = new d(((C12803g.v) k0Var).f46811o).m48921f();
                if (k0Var.f46762h == null) {
                    k0Var.f46762h = m48894m(pathM48882d0);
                }
            } else if (k0Var instanceof C12803g.b0) {
                pathM48882d0 = m48881c0((C12803g.b0) k0Var);
            } else if (k0Var instanceof C12803g.d) {
                pathM48882d0 = m48876Y((C12803g.d) k0Var);
            } else if (k0Var instanceof C12803g.i) {
                pathM48882d0 = m48878Z((C12803g.i) k0Var);
            } else {
                pathM48882d0 = k0Var instanceof C12803g.z ? m48880b0((C12803g.z) k0Var) : null;
            }
            if (pathM48882d0 == null) {
                return null;
            }
            if (lVar.f46762h == null) {
                lVar.f46762h = m48894m(pathM48882d0);
            }
            Matrix matrix2 = lVar.f46763n;
            if (matrix2 != null) {
                pathM48882d0.transform(matrix2);
            }
            pathM48882d0.setFillType(m48859P());
        } else {
            if (!(k0Var instanceof C12803g.w0)) {
                m48814F("Invalid %s element found in clipPath definition", k0Var.mo48772n());
                return null;
            }
            C12803g.w0 w0Var = (C12803g.w0) k0Var;
            pathM48882d0 = m48882d0(w0Var);
            if (pathM48882d0 == null) {
                return null;
            }
            Matrix matrix3 = w0Var.f46818s;
            if (matrix3 != null) {
                pathM48882d0.transform(matrix3);
            }
            pathM48882d0.setFillType(m48859P());
        }
        if (this.f46835d.f46871a.f46654E != null && (pathM48888j = m48888j(k0Var, k0Var.f46762h)) != null) {
            pathM48882d0.op(pathM48888j, Path.Op.INTERSECT);
        }
        this.f46835d = this.f46836e.pop();
        return pathM48882d0;
    }

    /* JADX INFO: renamed from: h0 */
    public final void m48886h0() {
        this.f46837f.pop();
        this.f46838g.pop();
    }

    /* JADX INFO: renamed from: i0 */
    public final void m48887i0(C12803g.j0 j0Var) {
        this.f46837f.push(j0Var);
        this.f46838g.push(this.f46832a.getMatrix());
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: j */
    public final Path m48888j(C12803g.k0 k0Var, C12803g.b bVar) {
        Path pathM48885g0;
        C12803g.n0 n0VarM48765p = k0Var.f46774a.m48765p(this.f46835d.f46871a.f46654E);
        if (n0VarM48765p == null) {
            m48814F("ClipPath reference '%s' not found", this.f46835d.f46871a.f46654E);
            return null;
        }
        C12803g.e eVar = (C12803g.e) n0VarM48765p;
        this.f46836e.push(this.f46835d);
        this.f46835d = m48853M(eVar);
        Boolean bool = eVar.f46649p;
        boolean z10 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z10) {
            matrix.preTranslate(bVar.f46619a, bVar.f46620b);
            matrix.preScale(bVar.f46621c, bVar.f46622d);
        }
        Matrix matrix2 = eVar.f46769o;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (C12803g.n0 n0Var : eVar.f46738i) {
            if ((n0Var instanceof C12803g.k0) && (pathM48885g0 = m48885g0((C12803g.k0) n0Var, true)) != null) {
                path.op(pathM48885g0, Path.Op.UNION);
            }
        }
        if (this.f46835d.f46871a.f46654E != null) {
            if (eVar.f46762h == null) {
                eVar.f46762h = m48894m(path);
            }
            Path pathM48888j = m48888j(eVar, eVar.f46762h);
            if (pathM48888j != null) {
                path.op(pathM48888j, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f46835d = this.f46836e.pop();
        return path;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m48889j0(C12803g.k0 k0Var) {
        m48891k0(k0Var, k0Var.f46762h);
    }

    /* JADX INFO: renamed from: k */
    public final List<c> m48890k(C12803g.q qVar) {
        C12803g.p pVar = qVar.f46785o;
        float fM48798f = pVar != null ? pVar.m48798f(this) : 0.0f;
        C12803g.p pVar2 = qVar.f46786p;
        float fM48799i = pVar2 != null ? pVar2.m48799i(this) : 0.0f;
        C12803g.p pVar3 = qVar.f46787q;
        float fM48798f2 = pVar3 != null ? pVar3.m48798f(this) : 0.0f;
        C12803g.p pVar4 = qVar.f46788r;
        float fM48799i2 = pVar4 != null ? pVar4.m48799i(this) : 0.0f;
        ArrayList arrayList = new ArrayList(2);
        float f10 = fM48798f2 - fM48798f;
        float f11 = fM48799i2 - fM48799i;
        arrayList.add(new c(fM48798f, fM48799i, f10, f11));
        arrayList.add(new c(fM48798f2, fM48799i2, f10, f11));
        return arrayList;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m48891k0(C12803g.k0 k0Var, C12803g.b bVar) {
        if (this.f46835d.f46871a.f46656G != null) {
            Paint paint = new Paint();
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint.setXfermode(new PorterDuffXfermode(mode));
            this.f46832a.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            this.f46832a.saveLayer(null, paint2, 31);
            C12803g.s sVar = (C12803g.s) this.f46834c.m48765p(this.f46835d.f46871a.f46656G);
            m48848J0(sVar, k0Var, bVar);
            this.f46832a.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(mode));
            this.f46832a.saveLayer(null, paint3, 31);
            m48848J0(sVar, k0Var, bVar);
            this.f46832a.restore();
            this.f46832a.restore();
        }
        m48864R0();
    }

    /* JADX INFO: renamed from: l */
    public final List<c> m48892l(C12803g.z zVar) {
        int length = zVar.f46827o.length;
        int i10 = 2;
        if (length < 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        float[] fArr = zVar.f46827o;
        c cVar = new c(fArr[0], fArr[1], 0.0f, 0.0f);
        float f10 = 0.0f;
        float f11 = 0.0f;
        while (i10 < length) {
            float[] fArr2 = zVar.f46827o;
            float f12 = fArr2[i10];
            float f13 = fArr2[i10 + 1];
            cVar.m48919a(f12, f13);
            arrayList.add(cVar);
            i10 += 2;
            cVar = new c(f12, f13, f12 - cVar.f46852a, f13 - cVar.f46853b);
            f10 = f12;
            f11 = f13;
        }
        if (!(zVar instanceof C12803g.a0)) {
            arrayList.add(cVar);
            return arrayList;
        }
        float[] fArr3 = zVar.f46827o;
        float f14 = fArr3[0];
        if (f10 != f14) {
            float f15 = fArr3[1];
            if (f11 != f15) {
                cVar.m48919a(f14, f15);
                arrayList.add(cVar);
                c cVar2 = new c(f14, f15, f14 - cVar.f46852a, f15 - cVar.f46853b);
                cVar2.m48920b((c) arrayList.get(0));
                arrayList.add(cVar2);
                arrayList.set(0, cVar2);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m48893l0(C12803g.n0 n0Var, j jVar) {
        float f10;
        float fM48799i;
        float fM48798f;
        C12803g.e0.f fVarM48857O;
        if (jVar.mo48923a((C12803g.y0) n0Var)) {
            if (n0Var instanceof C12803g.z0) {
                m48866S0();
                m48852L0((C12803g.z0) n0Var);
                m48864R0();
                return;
            }
            if (!(n0Var instanceof C12803g.v0)) {
                if (n0Var instanceof C12803g.u0) {
                    m48866S0();
                    C12803g.u0 u0Var = (C12803g.u0) n0Var;
                    m48873W0(this.f46835d, u0Var);
                    if (m48830A()) {
                        m48904r((C12803g.k0) u0Var.mo48779d());
                        C12803g.n0 n0VarM48765p = n0Var.f46774a.m48765p(u0Var.f46809o);
                        if (n0VarM48765p == null || !(n0VarM48765p instanceof C12803g.y0)) {
                            m48814F("Tref reference '%s' not found", u0Var.f46809o);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            m48841G((C12803g.y0) n0VarM48765p, sb2);
                            if (sb2.length() > 0) {
                                jVar.mo48922b(sb2.toString());
                            }
                        }
                    }
                    m48864R0();
                    return;
                }
                return;
            }
            m48829y("TSpan render", new Object[0]);
            m48866S0();
            C12803g.v0 v0Var = (C12803g.v0) n0Var;
            m48873W0(this.f46835d, v0Var);
            if (m48830A()) {
                List<C12803g.p> list = v0Var.f46615o;
                boolean z10 = list != null && list.size() > 0;
                boolean z11 = jVar instanceof f;
                float fM48799i2 = 0.0f;
                if (z11) {
                    float fM48798f2 = !z10 ? ((f) jVar).f46864b : v0Var.f46615o.get(0).m48798f(this);
                    List<C12803g.p> list2 = v0Var.f46616p;
                    fM48799i = (list2 == null || list2.size() == 0) ? ((f) jVar).f46865c : v0Var.f46616p.get(0).m48799i(this);
                    List<C12803g.p> list3 = v0Var.f46617q;
                    fM48798f = (list3 == null || list3.size() == 0) ? 0.0f : v0Var.f46617q.get(0).m48798f(this);
                    List<C12803g.p> list4 = v0Var.f46618r;
                    if (list4 != null && list4.size() != 0) {
                        fM48799i2 = v0Var.f46618r.get(0).m48799i(this);
                    }
                    f10 = fM48799i2;
                    fM48799i2 = fM48798f2;
                } else {
                    f10 = 0.0f;
                    fM48799i = 0.0f;
                    fM48798f = 0.0f;
                }
                if (z10 && (fVarM48857O = m48857O()) != C12803g.e0.f.Start) {
                    float fM48896n = m48896n(v0Var);
                    if (fVarM48857O == C12803g.e0.f.Middle) {
                        fM48896n /= 2.0f;
                    }
                    fM48799i2 -= fM48896n;
                }
                m48904r((C12803g.k0) v0Var.mo48779d());
                if (z11) {
                    f fVar = (f) jVar;
                    fVar.f46864b = fM48799i2 + fM48798f;
                    fVar.f46865c = fM48799i + f10;
                }
                boolean zM48895m0 = m48895m0();
                m48838E(v0Var, jVar);
                if (zM48895m0) {
                    m48889j0(v0Var);
                }
            }
            m48864R0();
        }
    }

    /* JADX INFO: renamed from: m */
    public final C12803g.b m48894m(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new C12803g.b(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    /* JADX INFO: renamed from: m0 */
    public final boolean m48895m0() {
        C12803g.n0 n0VarM48765p;
        if (!m48854M0()) {
            return false;
        }
        this.f46832a.saveLayerAlpha(null, m48827w(this.f46835d.f46871a.f46675m.floatValue()), 31);
        this.f46836e.push(this.f46835d);
        h hVar = new h(this.f46835d);
        this.f46835d = hVar;
        String str = hVar.f46871a.f46656G;
        if (str != null && ((n0VarM48765p = this.f46834c.m48765p(str)) == null || !(n0VarM48765p instanceof C12803g.s))) {
            m48814F("Mask reference '%s' not found", this.f46835d.f46871a.f46656G);
            this.f46835d.f46871a.f46656G = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public final float m48896n(C12803g.y0 y0Var) {
        k kVar = new k(this, null);
        m48838E(y0Var, kVar);
        return kVar.f46885b;
    }

    /* JADX INFO: renamed from: n0 */
    public final c m48897n0(c cVar, c cVar2, c cVar3) {
        float fM48836D = m48836D(cVar2.f46854c, cVar2.f46855d, cVar2.f46852a - cVar.f46852a, cVar2.f46853b - cVar.f46853b);
        if (fM48836D == 0.0f) {
            fM48836D = m48836D(cVar2.f46854c, cVar2.f46855d, cVar3.f46852a - cVar2.f46852a, cVar3.f46853b - cVar2.f46853b);
        }
        if (fM48836D > 0.0f || (fM48836D == 0.0f && (cVar2.f46854c > 0.0f || cVar2.f46855d >= 0.0f))) {
            return cVar2;
        }
        cVar2.f46854c = -cVar2.f46854c;
        cVar2.f46855d = -cVar2.f46855d;
        return cVar2;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:36:0x008b  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0083, code lost:
    
        if (r12 != 8) goto L37;
     */
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Matrix m48898o(C12803g.b bVar, C12803g.b bVar2, C12801e c12801e) {
        int i10;
        float f10;
        float f11;
        Matrix matrix = new Matrix();
        if (c12801e != null && c12801e.m48740a() != null) {
            float f12 = bVar.f46621c / bVar2.f46621c;
            float f13 = bVar.f46622d / bVar2.f46622d;
            float f14 = -bVar2.f46619a;
            float f15 = -bVar2.f46620b;
            if (c12801e.equals(C12801e.f46577d)) {
                matrix.preTranslate(bVar.f46619a, bVar.f46620b);
                matrix.preScale(f12, f13);
                matrix.preTranslate(f14, f15);
                return matrix;
            }
            float fMax = c12801e.m48741b() == C12801e.b.slice ? Math.max(f12, f13) : Math.min(f12, f13);
            float f16 = bVar.f46621c / fMax;
            float f17 = bVar.f46622d / fMax;
            int[] iArr = a.f46840a;
            switch (iArr[c12801e.m48740a().ordinal()]) {
                case 1:
                case 2:
                case 3:
                    f11 = (bVar2.f46621c - f16) / 2.0f;
                    break;
                case 4:
                case 5:
                case 6:
                    f11 = bVar2.f46621c - f16;
                    break;
                default:
                    i10 = iArr[c12801e.m48740a().ordinal()];
                    if (i10 == 2) {
                        f10 = (bVar2.f46622d - f17) / 2.0f;
                        f15 -= f10;
                    } else {
                        if (i10 != 3) {
                            if (i10 != 5) {
                                if (i10 != 6) {
                                    if (i10 != 7) {
                                    }
                                }
                            }
                            f10 = (bVar2.f46622d - f17) / 2.0f;
                            f15 -= f10;
                        }
                        f10 = bVar2.f46622d - f17;
                        f15 -= f10;
                    }
                    matrix.preTranslate(bVar.f46619a, bVar.f46620b);
                    matrix.preScale(fMax, fMax);
                    matrix.preTranslate(f14, f15);
                    break;
            }
            f14 -= f11;
            i10 = iArr[c12801e.m48740a().ordinal()];
            if (i10 == 2) {
                f10 = (bVar2.f46622d - f17) / 2.0f;
                f15 -= f10;
            } else {
                if (i10 != 3) {
                    if (i10 != 5) {
                        if (i10 != 6) {
                            if (i10 != 7) {
                            }
                        }
                    }
                    f10 = (bVar2.f46622d - f17) / 2.0f;
                    f15 -= f10;
                }
                f10 = bVar2.f46622d - f17;
                f15 -= f10;
            }
            matrix.preTranslate(bVar.f46619a, bVar.f46620b);
            matrix.preScale(fMax, fMax);
            matrix.preTranslate(f14, f15);
        }
        return matrix;
    }

    /* JADX INFO: renamed from: o0 */
    public final void m48899o0(C12803g.d dVar) {
        m48829y("Circle render", new Object[0]);
        C12803g.p pVar = dVar.f46637q;
        if (pVar == null || pVar.m48801l()) {
            return;
        }
        m48873W0(this.f46835d, dVar);
        if (m48830A() && m48877Y0()) {
            Matrix matrix = dVar.f46763n;
            if (matrix != null) {
                this.f46832a.concat(matrix);
            }
            Path pathM48876Y = m48876Y(dVar);
            m48870U0(dVar);
            m48904r(dVar);
            m48900p(dVar);
            boolean zM48895m0 = m48895m0();
            if (this.f46835d.f46872b) {
                m48832B(dVar, pathM48876Y);
            }
            if (this.f46835d.f46873c) {
                m48834C(pathM48876Y);
            }
            if (zM48895m0) {
                m48889j0(dVar);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m48900p(C12803g.k0 k0Var) {
        m48902q(k0Var, k0Var.f46762h);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m48901p0(C12803g.i iVar) {
        m48829y("Ellipse render", new Object[0]);
        C12803g.p pVar = iVar.f46746q;
        if (pVar == null || iVar.f46747r == null || pVar.m48801l() || iVar.f46747r.m48801l()) {
            return;
        }
        m48873W0(this.f46835d, iVar);
        if (m48830A() && m48877Y0()) {
            Matrix matrix = iVar.f46763n;
            if (matrix != null) {
                this.f46832a.concat(matrix);
            }
            Path pathM48878Z = m48878Z(iVar);
            m48870U0(iVar);
            m48904r(iVar);
            m48900p(iVar);
            boolean zM48895m0 = m48895m0();
            if (this.f46835d.f46872b) {
                m48832B(iVar, pathM48878Z);
            }
            if (this.f46835d.f46873c) {
                m48834C(pathM48878Z);
            }
            if (zM48895m0) {
                m48889j0(iVar);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m48902q(C12803g.k0 k0Var, C12803g.b bVar) {
        Path pathM48888j;
        if (this.f46835d.f46871a.f46654E == null || (pathM48888j = m48888j(k0Var, bVar)) == null) {
            return;
        }
        this.f46832a.clipPath(pathM48888j);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m48903q0(C12803g.m mVar) {
        m48829y("Group render", new Object[0]);
        m48873W0(this.f46835d, mVar);
        if (m48830A()) {
            Matrix matrix = mVar.f46769o;
            if (matrix != null) {
                this.f46832a.concat(matrix);
            }
            m48900p(mVar);
            boolean zM48895m0 = m48895m0();
            m48840F0(mVar, true);
            if (zM48895m0) {
                m48889j0(mVar);
            }
            m48870U0(mVar);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m48904r(C12803g.k0 k0Var) {
        C12803g.o0 o0Var = this.f46835d.f46871a.f46664b;
        if (o0Var instanceof C12803g.u) {
            m48916z(true, k0Var.f46762h, (C12803g.u) o0Var);
        }
        C12803g.o0 o0Var2 = this.f46835d.f46871a.f46667e;
        if (o0Var2 instanceof C12803g.u) {
            m48916z(false, k0Var.f46762h, (C12803g.u) o0Var2);
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m48905r0(C12803g.o oVar) {
        C12803g.p pVar;
        String str;
        m48829y("Image render", new Object[0]);
        C12803g.p pVar2 = oVar.f46779s;
        if (pVar2 == null || pVar2.m48801l() || (pVar = oVar.f46780t) == null || pVar.m48801l() || (str = oVar.f46776p) == null) {
            return;
        }
        C12801e c12801e = oVar.f46784o;
        if (c12801e == null) {
            c12801e = C12801e.f46578e;
        }
        Bitmap bitmapM48906s = m48906s(str);
        if (bitmapM48906s == null) {
            C12803g.m48750k();
            return;
        }
        C12803g.b bVar = new C12803g.b(0.0f, 0.0f, bitmapM48906s.getWidth(), bitmapM48906s.getHeight());
        m48873W0(this.f46835d, oVar);
        if (m48830A() && m48877Y0()) {
            Matrix matrix = oVar.f46781u;
            if (matrix != null) {
                this.f46832a.concat(matrix);
            }
            C12803g.p pVar3 = oVar.f46777q;
            float fM48798f = pVar3 != null ? pVar3.m48798f(this) : 0.0f;
            C12803g.p pVar4 = oVar.f46778r;
            this.f46835d.f46876f = new C12803g.b(fM48798f, pVar4 != null ? pVar4.m48799i(this) : 0.0f, oVar.f46779s.m48798f(this), oVar.f46780t.m48798f(this));
            if (!this.f46835d.f46871a.f46684v.booleanValue()) {
                C12803g.b bVar2 = this.f46835d.f46876f;
                m48858O0(bVar2.f46619a, bVar2.f46620b, bVar2.f46621c, bVar2.f46622d);
            }
            oVar.f46762h = this.f46835d.f46876f;
            m48870U0(oVar);
            m48900p(oVar);
            boolean zM48895m0 = m48895m0();
            m48875X0();
            this.f46832a.save();
            this.f46832a.concat(m48898o(this.f46835d.f46876f, bVar, c12801e));
            this.f46832a.drawBitmap(bitmapM48906s, 0.0f, 0.0f, new Paint(this.f46835d.f46871a.f46662M != C12803g.e0.e.optimizeSpeed ? 2 : 0));
            this.f46832a.restore();
            if (zM48895m0) {
                m48889j0(oVar);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final Bitmap m48906s(String str) {
        int iIndexOf;
        if (!str.startsWith("data:") || str.length() < 14 || (iIndexOf = str.indexOf(44)) < 12 || !";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
            return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
        } catch (Exception e10) {
            Log.e("SVGAndroidRenderer", "Could not decode bad Data URL", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m48907s0(C12803g.q qVar) {
        m48829y("Line render", new Object[0]);
        m48873W0(this.f46835d, qVar);
        if (m48830A() && m48877Y0() && this.f46835d.f46873c) {
            Matrix matrix = qVar.f46763n;
            if (matrix != null) {
                this.f46832a.concat(matrix);
            }
            Path pathM48879a0 = m48879a0(qVar);
            m48870U0(qVar);
            m48904r(qVar);
            m48900p(qVar);
            boolean zM48895m0 = m48895m0();
            m48834C(pathM48879a0);
            m48846I0(qVar);
            if (zM48895m0) {
                m48889j0(qVar);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final Typeface m48908t(String str, Integer num, C12803g.e0.b bVar) {
        int i10;
        boolean z10 = bVar == C12803g.e0.b.Italic;
        if (num.intValue() > 500) {
            i10 = z10 ? 3 : 1;
        } else {
            i10 = z10 ? 2 : 0;
        }
        str.getClass();
        switch (str) {
            case "sans-serif":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "monospace":
                return Typeface.create(Typeface.MONOSPACE, i10);
            case "fantasy":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            case "serif":
                return Typeface.create(Typeface.SERIF, i10);
            case "cursive":
                return Typeface.create(Typeface.SANS_SERIF, i10);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m48909t0(C12803g.v vVar) {
        m48829y("Path render", new Object[0]);
        if (vVar.f46811o == null) {
            return;
        }
        m48873W0(this.f46835d, vVar);
        if (m48830A() && m48877Y0()) {
            h hVar = this.f46835d;
            if (hVar.f46873c || hVar.f46872b) {
                Matrix matrix = vVar.f46763n;
                if (matrix != null) {
                    this.f46832a.concat(matrix);
                }
                Path pathM48921f = new d(vVar.f46811o).m48921f();
                if (vVar.f46762h == null) {
                    vVar.f46762h = m48894m(pathM48921f);
                }
                m48870U0(vVar);
                m48904r(vVar);
                m48900p(vVar);
                boolean zM48895m0 = m48895m0();
                if (this.f46835d.f46872b) {
                    pathM48921f.setFillType(m48869U());
                    m48832B(vVar, pathM48921f);
                }
                if (this.f46835d.f46873c) {
                    m48834C(pathM48921f);
                }
                m48846I0(vVar);
                if (zM48895m0) {
                    m48889j0(vVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m48910u(C12803g.n0 n0Var) {
        Boolean bool;
        if ((n0Var instanceof C12803g.l0) && (bool = ((C12803g.l0) n0Var).f46765d) != null) {
            this.f46835d.f46878h = bool.booleanValue();
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m48911u0(C12803g.z zVar) {
        m48829y("PolyLine render", new Object[0]);
        m48873W0(this.f46835d, zVar);
        if (m48830A() && m48877Y0()) {
            h hVar = this.f46835d;
            if (hVar.f46873c || hVar.f46872b) {
                Matrix matrix = zVar.f46763n;
                if (matrix != null) {
                    this.f46832a.concat(matrix);
                }
                if (zVar.f46827o.length < 2) {
                    return;
                }
                Path pathM48880b0 = m48880b0(zVar);
                m48870U0(zVar);
                pathM48880b0.setFillType(m48869U());
                m48904r(zVar);
                m48900p(zVar);
                boolean zM48895m0 = m48895m0();
                if (this.f46835d.f46872b) {
                    m48832B(zVar, pathM48880b0);
                }
                if (this.f46835d.f46873c) {
                    m48834C(pathM48880b0);
                }
                m48846I0(zVar);
                if (zM48895m0) {
                    m48889j0(zVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final void m48912v0(C12803g.a0 a0Var) {
        m48829y("Polygon render", new Object[0]);
        m48873W0(this.f46835d, a0Var);
        if (m48830A() && m48877Y0()) {
            h hVar = this.f46835d;
            if (hVar.f46873c || hVar.f46872b) {
                Matrix matrix = a0Var.f46763n;
                if (matrix != null) {
                    this.f46832a.concat(matrix);
                }
                if (a0Var.f46827o.length < 2) {
                    return;
                }
                Path pathM48880b0 = m48880b0(a0Var);
                m48870U0(a0Var);
                m48904r(a0Var);
                m48900p(a0Var);
                boolean zM48895m0 = m48895m0();
                if (this.f46835d.f46872b) {
                    m48832B(a0Var, pathM48880b0);
                }
                if (this.f46835d.f46873c) {
                    m48834C(pathM48880b0);
                }
                m48846I0(a0Var);
                if (zM48895m0) {
                    m48889j0(a0Var);
                }
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m48913w0(C12803g.b0 b0Var) {
        m48829y("Rect render", new Object[0]);
        C12803g.p pVar = b0Var.f46625q;
        if (pVar == null || b0Var.f46626r == null || pVar.m48801l() || b0Var.f46626r.m48801l()) {
            return;
        }
        m48873W0(this.f46835d, b0Var);
        if (m48830A() && m48877Y0()) {
            Matrix matrix = b0Var.f46763n;
            if (matrix != null) {
                this.f46832a.concat(matrix);
            }
            Path pathM48881c0 = m48881c0(b0Var);
            m48870U0(b0Var);
            m48904r(b0Var);
            m48900p(b0Var);
            boolean zM48895m0 = m48895m0();
            if (this.f46835d.f46872b) {
                m48832B(b0Var, pathM48881c0);
            }
            if (this.f46835d.f46873c) {
                m48834C(pathM48881c0);
            }
            if (zM48895m0) {
                m48889j0(b0Var);
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m48914x0(C12803g.f0 f0Var) {
        m48917z0(f0Var, m48884f0(f0Var.f46732q, f0Var.f46733r, f0Var.f46734s, f0Var.f46735t), f0Var.f46800p, f0Var.f46784o);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m48915y0(C12803g.f0 f0Var, C12803g.b bVar) {
        m48917z0(f0Var, bVar, f0Var.f46800p, f0Var.f46784o);
    }

    /* JADX INFO: renamed from: z */
    public final void m48916z(boolean z10, C12803g.b bVar, C12803g.u uVar) {
        C12803g.n0 n0VarM48765p = this.f46834c.m48765p(uVar.f46807a);
        if (n0VarM48765p == null) {
            m48814F("%s reference '%s' not found", z10 ? "Fill" : "Stroke", uVar.f46807a);
            C12803g.o0 o0Var = uVar.f46808b;
            if (o0Var != null) {
                m48860P0(this.f46835d, z10, o0Var);
                return;
            } else if (z10) {
                this.f46835d.f46872b = false;
                return;
            } else {
                this.f46835d.f46873c = false;
                return;
            }
        }
        if (n0VarM48765p instanceof C12803g.m0) {
            m48874X(z10, bVar, (C12803g.m0) n0VarM48765p);
        } else if (n0VarM48765p instanceof C12803g.q0) {
            m48883e0(z10, bVar, (C12803g.q0) n0VarM48765p);
        } else if (n0VarM48765p instanceof C12803g.c0) {
            m48862Q0(z10, (C12803g.c0) n0VarM48765p);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m48917z0(C12803g.f0 f0Var, C12803g.b bVar, C12803g.b bVar2, C12801e c12801e) {
        m48829y("Svg render", new Object[0]);
        if (bVar.f46621c == 0.0f || bVar.f46622d == 0.0f) {
            return;
        }
        if (c12801e == null && (c12801e = f0Var.f46784o) == null) {
            c12801e = C12801e.f46578e;
        }
        m48873W0(this.f46835d, f0Var);
        if (m48830A()) {
            h hVar = this.f46835d;
            hVar.f46876f = bVar;
            if (!hVar.f46871a.f46684v.booleanValue()) {
                C12803g.b bVar3 = this.f46835d.f46876f;
                m48858O0(bVar3.f46619a, bVar3.f46620b, bVar3.f46621c, bVar3.f46622d);
            }
            m48902q(f0Var, this.f46835d.f46876f);
            if (bVar2 != null) {
                this.f46832a.concat(m48898o(this.f46835d.f46876f, bVar2, c12801e));
                this.f46835d.f46877g = f0Var.f46800p;
            } else {
                Canvas canvas = this.f46832a;
                C12803g.b bVar4 = this.f46835d.f46876f;
                canvas.translate(bVar4.f46619a, bVar4.f46620b);
            }
            boolean zM48895m0 = m48895m0();
            m48875X0();
            m48840F0(f0Var, true);
            if (zM48895m0) {
                m48889j0(f0Var);
            }
            m48870U0(f0Var);
        }
    }

    /* JADX INFO: renamed from: x7.h$k */
    public class k extends j {

        /* JADX INFO: renamed from: b */
        public float f46885b;

        public k() {
            super(C12804h.this, null);
            this.f46885b = 0.0f;
        }

        @Override // p553x7.C12804h.j
        /* JADX INFO: renamed from: b */
        public void mo48922b(String str) {
            this.f46885b += C12804h.this.f46835d.f46874d.measureText(str);
        }

        public /* synthetic */ k(C12804h c12804h, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: x7.h$h */
    public class h {

        /* JADX INFO: renamed from: a */
        public C12803g.e0 f46871a;

        /* JADX INFO: renamed from: b */
        public boolean f46872b;

        /* JADX INFO: renamed from: c */
        public boolean f46873c;

        /* JADX INFO: renamed from: d */
        public Paint f46874d;

        /* JADX INFO: renamed from: e */
        public Paint f46875e;

        /* JADX INFO: renamed from: f */
        public C12803g.b f46876f;

        /* JADX INFO: renamed from: g */
        public C12803g.b f46877g;

        /* JADX INFO: renamed from: h */
        public boolean f46878h;

        public h() {
            Paint paint = new Paint();
            this.f46874d = paint;
            paint.setFlags(193);
            this.f46874d.setHinting(0);
            this.f46874d.setStyle(Paint.Style.FILL);
            Paint paint2 = this.f46874d;
            Typeface typeface = Typeface.DEFAULT;
            paint2.setTypeface(typeface);
            Paint paint3 = new Paint();
            this.f46875e = paint3;
            paint3.setFlags(193);
            this.f46875e.setHinting(0);
            this.f46875e.setStyle(Paint.Style.STROKE);
            this.f46875e.setTypeface(typeface);
            this.f46871a = C12803g.e0.m48780a();
        }

        public h(h hVar) {
            this.f46872b = hVar.f46872b;
            this.f46873c = hVar.f46873c;
            this.f46874d = new Paint(hVar.f46874d);
            this.f46875e = new Paint(hVar.f46875e);
            C12803g.b bVar = hVar.f46876f;
            if (bVar != null) {
                this.f46876f = new C12803g.b(bVar);
            }
            C12803g.b bVar2 = hVar.f46877g;
            if (bVar2 != null) {
                this.f46877g = new C12803g.b(bVar2);
            }
            this.f46878h = hVar.f46878h;
            try {
                this.f46871a = (C12803g.e0) hVar.f46871a.clone();
            } catch (CloneNotSupportedException e10) {
                Log.e("SVGAndroidRenderer", "Unexpected clone error", e10);
                this.f46871a = C12803g.e0.m48780a();
            }
        }
    }
}
