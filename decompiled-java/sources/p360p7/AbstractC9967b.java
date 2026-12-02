package p360p7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import androidx.core.graphics.C0340d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p151g7.C5724e;
import p151g7.C5731h0;
import p151g7.C5732i;
import p166h7.C6138a;
import p191i7.InterfaceC6430c;
import p191i7.InterfaceC6432e;
import p212j7.AbstractC6735a;
import p212j7.C6738d;
import p212j7.C6742h;
import p212j7.C6750p;
import p289m7.C7894e;
import p289m7.InterfaceC7895f;
import p327o7.C9101a;
import p327o7.C9109i;
import p327o7.C9115o;
import p327o7.EnumC9108h;
import p411r7.C10612j;
import p454t7.C11193b;
import p454t7.C11196e;
import p454t7.C11204m;
import p472u7.C11672c;

/* JADX INFO: renamed from: p7.b */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9967b implements InterfaceC6432e, AbstractC6735a.b, InterfaceC7895f {

    /* JADX INFO: renamed from: A */
    public Paint f37490A;

    /* JADX INFO: renamed from: B */
    public float f37491B;

    /* JADX INFO: renamed from: C */
    public BlurMaskFilter f37492C;

    /* JADX INFO: renamed from: D */
    public C6138a f37493D;

    /* JADX INFO: renamed from: a */
    public final Path f37494a = new Path();

    /* JADX INFO: renamed from: b */
    public final Matrix f37495b = new Matrix();

    /* JADX INFO: renamed from: c */
    public final Matrix f37496c = new Matrix();

    /* JADX INFO: renamed from: d */
    public final Paint f37497d = new C6138a(1);

    /* JADX INFO: renamed from: e */
    public final Paint f37498e;

    /* JADX INFO: renamed from: f */
    public final Paint f37499f;

    /* JADX INFO: renamed from: g */
    public final Paint f37500g;

    /* JADX INFO: renamed from: h */
    public final Paint f37501h;

    /* JADX INFO: renamed from: i */
    public final RectF f37502i;

    /* JADX INFO: renamed from: j */
    public final RectF f37503j;

    /* JADX INFO: renamed from: k */
    public final RectF f37504k;

    /* JADX INFO: renamed from: l */
    public final RectF f37505l;

    /* JADX INFO: renamed from: m */
    public final RectF f37506m;

    /* JADX INFO: renamed from: n */
    public final String f37507n;

    /* JADX INFO: renamed from: o */
    public final Matrix f37508o;

    /* JADX INFO: renamed from: p */
    public final C5731h0 f37509p;

    /* JADX INFO: renamed from: q */
    public final C9970e f37510q;

    /* JADX INFO: renamed from: r */
    public C6742h f37511r;

    /* JADX INFO: renamed from: s */
    public C6738d f37512s;

    /* JADX INFO: renamed from: t */
    public AbstractC9967b f37513t;

    /* JADX INFO: renamed from: u */
    public AbstractC9967b f37514u;

    /* JADX INFO: renamed from: v */
    public List<AbstractC9967b> f37515v;

    /* JADX INFO: renamed from: w */
    public final List<AbstractC6735a<?, ?>> f37516w;

    /* JADX INFO: renamed from: x */
    public final C6750p f37517x;

    /* JADX INFO: renamed from: y */
    public boolean f37518y;

    /* JADX INFO: renamed from: z */
    public boolean f37519z;

    /* JADX INFO: renamed from: p7.b$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37520a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f37521b;

        static {
            int[] iArr = new int[C9109i.a.values().length];
            f37521b = iArr;
            try {
                iArr[C9109i.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37521b[C9109i.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37521b[C9109i.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37521b[C9109i.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[C9970e.a.values().length];
            f37520a = iArr2;
            try {
                iArr2[C9970e.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37520a[C9970e.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37520a[C9970e.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f37520a[C9970e.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f37520a[C9970e.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f37520a[C9970e.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f37520a[C9970e.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public AbstractC9967b(C5731h0 c5731h0, C9970e c9970e) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f37498e = new C6138a(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f37499f = new C6138a(1, mode2);
        C6138a c6138a = new C6138a(1);
        this.f37500g = c6138a;
        this.f37501h = new C6138a(PorterDuff.Mode.CLEAR);
        this.f37502i = new RectF();
        this.f37503j = new RectF();
        this.f37504k = new RectF();
        this.f37505l = new RectF();
        this.f37506m = new RectF();
        this.f37508o = new Matrix();
        this.f37516w = new ArrayList();
        this.f37518y = true;
        this.f37491B = 0.0f;
        this.f37509p = c5731h0;
        this.f37510q = c9970e;
        this.f37507n = c9970e.m39836j() + "#draw";
        if (c9970e.m39835i() == C9970e.b.INVERT) {
            c6138a.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c6138a.setXfermode(new PorterDuffXfermode(mode));
        }
        C6750p c6750pM35572b = c9970e.m39850x().m35572b();
        this.f37517x = c6750pM35572b;
        c6750pM35572b.m28660b(this);
        if (c9970e.m39834h() != null && !c9970e.m39834h().isEmpty()) {
            C6742h c6742h = new C6742h(c9970e.m39834h());
            this.f37511r = c6742h;
            Iterator<AbstractC6735a<C9115o, Path>> it = c6742h.m28641a().iterator();
            while (it.hasNext()) {
                it.next().m28603a(this);
            }
            for (AbstractC6735a<Integer, Integer> abstractC6735a : this.f37511r.m28643c()) {
                m39809j(abstractC6735a);
                abstractC6735a.m28603a(this);
            }
        }
        m39808P();
    }

    /* JADX INFO: renamed from: v */
    public static AbstractC9967b m39792v(C9968c c9968c, C9970e c9970e, C5731h0 c5731h0, C5732i c5732i) {
        switch (a.f37520a[c9970e.m39833g().ordinal()]) {
            case 1:
                return new C9972g(c5731h0, c9970e, c9968c, c5732i);
            case 2:
                return new C9968c(c5731h0, c9970e, c5732i.m25869o(c9970e.m39840n()), c5732i);
            case 3:
                return new C9973h(c5731h0, c9970e);
            case 4:
                return new C9969d(c5731h0, c9970e);
            case 5:
                return new C9971f(c5731h0, c9970e);
            case 6:
                return new C9974i(c5731h0, c9970e);
            default:
                C11196e.m44056c("Unknown layer type " + c9970e.m39833g());
                return null;
        }
    }

    /* JADX INFO: renamed from: A */
    public C10612j m39793A() {
        return this.f37510q.m39830d();
    }

    /* JADX INFO: renamed from: B */
    public C9970e m39794B() {
        return this.f37510q;
    }

    /* JADX INFO: renamed from: C */
    public boolean m39795C() {
        C6742h c6742h = this.f37511r;
        return (c6742h == null || c6742h.m28641a().isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    public boolean m39796D() {
        return this.f37513t != null;
    }

    /* JADX INFO: renamed from: E */
    public final void m39797E(RectF rectF, Matrix matrix) {
        this.f37504k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (m39795C()) {
            int size = this.f37511r.m28642b().size();
            for (int i10 = 0; i10 < size; i10++) {
                C9109i c9109i = this.f37511r.m28642b().get(i10);
                Path pathMo28610h = this.f37511r.m28641a().get(i10).mo28610h();
                if (pathMo28610h != null) {
                    this.f37494a.set(pathMo28610h);
                    this.f37494a.transform(matrix);
                    int i11 = a.f37521b[c9109i.m37318a().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        return;
                    }
                    if ((i11 == 3 || i11 == 4) && c9109i.m37321d()) {
                        return;
                    }
                    this.f37494a.computeBounds(this.f37506m, false);
                    if (i10 == 0) {
                        this.f37504k.set(this.f37506m);
                    } else {
                        RectF rectF2 = this.f37504k;
                        rectF2.set(Math.min(rectF2.left, this.f37506m.left), Math.min(this.f37504k.top, this.f37506m.top), Math.max(this.f37504k.right, this.f37506m.right), Math.max(this.f37504k.bottom, this.f37506m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.f37504k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m39798F(RectF rectF, Matrix matrix) {
        if (m39796D() && this.f37510q.m39835i() != C9970e.b.INVERT) {
            this.f37505l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.f37513t.mo27551g(this.f37505l, matrix, true);
            if (rectF.intersect(this.f37505l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m39799G() {
        this.f37509p.invalidateSelf();
    }

    /* JADX INFO: renamed from: H */
    public final void m39800H(float f10) {
        this.f37509p.m25786J().m25868n().m25943a(this.f37510q.m39836j(), f10);
    }

    /* JADX INFO: renamed from: I */
    public void m39801I(AbstractC6735a<?, ?> abstractC6735a) {
        this.f37516w.remove(abstractC6735a);
    }

    /* JADX INFO: renamed from: J */
    public void mo39802J(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2) {
    }

    /* JADX INFO: renamed from: K */
    public void m39803K(AbstractC9967b abstractC9967b) {
        this.f37513t = abstractC9967b;
    }

    /* JADX INFO: renamed from: L */
    public void mo39804L(boolean z10) {
        if (z10 && this.f37490A == null) {
            this.f37490A = new C6138a();
        }
        this.f37519z = z10;
    }

    /* JADX INFO: renamed from: M */
    public void m39805M(AbstractC9967b abstractC9967b) {
        this.f37514u = abstractC9967b;
    }

    /* JADX INFO: renamed from: N */
    public void mo39806N(float f10) {
        if (C5724e.m25749h()) {
            C5724e.m25743b("BaseLayer#setProgress");
            C5724e.m25743b("BaseLayer#setProgress.transform");
        }
        this.f37517x.m28668j(f10);
        if (C5724e.m25749h()) {
            C5724e.m25744c("BaseLayer#setProgress.transform");
        }
        if (this.f37511r != null) {
            if (C5724e.m25749h()) {
                C5724e.m25743b("BaseLayer#setProgress.mask");
            }
            for (int i10 = 0; i10 < this.f37511r.m28641a().size(); i10++) {
                this.f37511r.m28641a().get(i10).mo28616n(f10);
            }
            if (C5724e.m25749h()) {
                C5724e.m25744c("BaseLayer#setProgress.mask");
            }
        }
        if (this.f37512s != null) {
            if (C5724e.m25749h()) {
                C5724e.m25743b("BaseLayer#setProgress.inout");
            }
            this.f37512s.mo28616n(f10);
            if (C5724e.m25749h()) {
                C5724e.m25744c("BaseLayer#setProgress.inout");
            }
        }
        if (this.f37513t != null) {
            if (C5724e.m25749h()) {
                C5724e.m25743b("BaseLayer#setProgress.matte");
            }
            this.f37513t.mo39806N(f10);
            if (C5724e.m25749h()) {
                C5724e.m25744c("BaseLayer#setProgress.matte");
            }
        }
        if (C5724e.m25749h()) {
            C5724e.m25743b("BaseLayer#setProgress.animations." + this.f37516w.size());
        }
        for (int i11 = 0; i11 < this.f37516w.size(); i11++) {
            this.f37516w.get(i11).mo28616n(f10);
        }
        if (C5724e.m25749h()) {
            C5724e.m25744c("BaseLayer#setProgress.animations." + this.f37516w.size());
            C5724e.m25744c("BaseLayer#setProgress");
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m39807O(boolean z10) {
        if (z10 != this.f37518y) {
            this.f37518y = z10;
            m39799G();
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m39808P() {
        if (this.f37510q.m39832f().isEmpty()) {
            m39807O(true);
            return;
        }
        C6738d c6738d = new C6738d(this.f37510q.m39832f());
        this.f37512s = c6738d;
        c6738d.m28615m();
        this.f37512s.m28603a(new AbstractC6735a.b() { // from class: p7.a
            @Override // p212j7.AbstractC6735a.b
            /* JADX INFO: renamed from: a */
            public final void mo27546a() {
                AbstractC9967b abstractC9967b = this.f37489a;
                abstractC9967b.m39807O(abstractC9967b.f37512s.m28635r() == 1.0f);
            }
        });
        m39807O(this.f37512s.mo28610h().floatValue() == 1.0f);
        m39809j(this.f37512s);
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        m39799G();
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: c */
    public void mo27548c(C7894e c7894e, int i10, List<C7894e> list, C7894e c7894e2) {
        AbstractC9967b abstractC9967b = this.f37513t;
        if (abstractC9967b != null) {
            C7894e c7894eM32388a = c7894e2.m32388a(abstractC9967b.getName());
            if (c7894e.m32390c(this.f37513t.getName(), i10)) {
                list.add(c7894eM32388a.m32396i(this.f37513t));
            }
            if (c7894e.m32394g(this.f37513t.getName(), i10) && c7894e.m32395h(getName(), i10)) {
                this.f37513t.mo39802J(c7894e, c7894e.m32392e(this.f37513t.getName(), i10) + i10, list, c7894eM32388a);
            }
        }
        if (c7894e.m32394g(getName(), i10)) {
            if (!"__container".equals(getName())) {
                c7894e2 = c7894e2.m32388a(getName());
                if (c7894e.m32390c(getName(), i10)) {
                    list.add(c7894e2.m32396i(this));
                }
            }
            if (c7894e.m32395h(getName(), i10)) {
                mo39802J(c7894e, i10 + c7894e.m32392e(getName(), i10), list, c7894e2);
            }
        }
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: d */
    public void mo27549d(Canvas canvas, Matrix matrix, int i10, C11193b c11193b) {
        Paint paint;
        Integer numMo28610h;
        C5724e.m25743b(this.f37507n);
        if (!this.f37518y || this.f37510q.m39851y()) {
            C5724e.m25744c(this.f37507n);
            return;
        }
        m39818s();
        if (C5724e.m25749h()) {
            C5724e.m25743b("Layer#parentMatrix");
        }
        this.f37495b.reset();
        this.f37495b.set(matrix);
        for (int size = this.f37515v.size() - 1; size >= 0; size--) {
            this.f37495b.preConcat(this.f37515v.get(size).f37517x.m28664f());
        }
        if (C5724e.m25749h()) {
            C5724e.m25744c("Layer#parentMatrix");
        }
        AbstractC6735a<?, Integer> abstractC6735aM28666h = this.f37517x.m28666h();
        int iIntValue = (int) ((((i10 / 255.0f) * ((abstractC6735aM28666h == null || (numMo28610h = abstractC6735aM28666h.mo28610h()) == null) ? 100 : numMo28610h.intValue())) / 100.0f) * 255.0f);
        if (!m39796D() && !m39795C() && m39821w() == EnumC9108h.NORMAL) {
            this.f37495b.preConcat(this.f37517x.m28664f());
            if (C5724e.m25749h()) {
                C5724e.m25743b("Layer#drawLayer");
            }
            mo39820u(canvas, this.f37495b, iIntValue, c11193b);
            if (C5724e.m25749h()) {
                C5724e.m25744c("Layer#drawLayer");
            }
            m39800H(C5724e.m25744c(this.f37507n));
            return;
        }
        if (C5724e.m25749h()) {
            C5724e.m25743b("Layer#computeBounds");
        }
        mo27551g(this.f37502i, this.f37495b, false);
        m39798F(this.f37502i, matrix);
        this.f37495b.preConcat(this.f37517x.m28664f());
        m39797E(this.f37502i, this.f37495b);
        this.f37503j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.f37496c);
        if (!this.f37496c.isIdentity()) {
            Matrix matrix2 = this.f37496c;
            matrix2.invert(matrix2);
            this.f37496c.mapRect(this.f37503j);
        }
        if (!this.f37502i.intersect(this.f37503j)) {
            this.f37502i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if (C5724e.m25749h()) {
            C5724e.m25744c("Layer#computeBounds");
        }
        if (this.f37502i.width() >= 1.0f && this.f37502i.height() >= 1.0f) {
            if (C5724e.m25749h()) {
                C5724e.m25743b("Layer#saveLayer");
            }
            this.f37497d.setAlpha(255);
            C0340d.m1926b(this.f37497d, m39821w().m37317b());
            C11204m.m44128n(canvas, this.f37502i, this.f37497d);
            if (C5724e.m25749h()) {
                C5724e.m25744c("Layer#saveLayer");
            }
            if (m39821w() != EnumC9108h.MULTIPLY) {
                m39819t(canvas);
            } else {
                if (this.f37493D == null) {
                    C6138a c6138a = new C6138a();
                    this.f37493D = c6138a;
                    c6138a.setColor(-1);
                }
                RectF rectF = this.f37502i;
                canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f37493D);
            }
            if (C5724e.m25749h()) {
                C5724e.m25743b("Layer#drawLayer");
            }
            mo39820u(canvas, this.f37495b, iIntValue, c11193b);
            if (C5724e.m25749h()) {
                C5724e.m25744c("Layer#drawLayer");
            }
            if (m39795C()) {
                m39815p(canvas, this.f37495b);
            }
            if (m39796D()) {
                if (C5724e.m25749h()) {
                    C5724e.m25743b("Layer#drawMatte");
                    C5724e.m25743b("Layer#saveLayer");
                }
                C11204m.m44129o(canvas, this.f37502i, this.f37500g, 19);
                if (C5724e.m25749h()) {
                    C5724e.m25744c("Layer#saveLayer");
                }
                m39819t(canvas);
                this.f37513t.mo27549d(canvas, matrix, i10, null);
                if (C5724e.m25749h()) {
                    C5724e.m25743b("Layer#restoreLayer");
                }
                canvas.restore();
                if (C5724e.m25749h()) {
                    C5724e.m25744c("Layer#restoreLayer");
                    C5724e.m25744c("Layer#drawMatte");
                }
            }
            if (C5724e.m25749h()) {
                C5724e.m25743b("Layer#restoreLayer");
            }
            canvas.restore();
            if (C5724e.m25749h()) {
                C5724e.m25744c("Layer#restoreLayer");
            }
        }
        if (this.f37519z && (paint = this.f37490A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.f37490A.setColor(-251901);
            this.f37490A.setStrokeWidth(4.0f);
            canvas.drawRect(this.f37502i, this.f37490A);
            this.f37490A.setStyle(Paint.Style.FILL);
            this.f37490A.setColor(1357638635);
            canvas.drawRect(this.f37502i, this.f37490A);
        }
        m39800H(C5724e.m25744c(this.f37507n));
    }

    @Override // p289m7.InterfaceC7895f
    /* JADX INFO: renamed from: e */
    public <T> void mo27550e(T t8, C11672c<T> c11672c) {
        this.f37517x.m28661c(t8, c11672c);
    }

    @Override // p191i7.InterfaceC6432e
    /* JADX INFO: renamed from: g */
    public void mo27551g(RectF rectF, Matrix matrix, boolean z10) {
        this.f37502i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m39818s();
        this.f37508o.set(matrix);
        if (z10) {
            List<AbstractC9967b> list = this.f37515v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.f37508o.preConcat(this.f37515v.get(size).f37517x.m28664f());
                }
            } else {
                AbstractC9967b abstractC9967b = this.f37514u;
                if (abstractC9967b != null) {
                    this.f37508o.preConcat(abstractC9967b.f37517x.m28664f());
                }
            }
        }
        this.f37508o.preConcat(this.f37517x.m28664f());
    }

    @Override // p191i7.InterfaceC6430c
    public String getName() {
        return this.f37510q.m39836j();
    }

    /* JADX INFO: renamed from: j */
    public void m39809j(AbstractC6735a<?, ?> abstractC6735a) {
        if (abstractC6735a == null) {
            return;
        }
        this.f37516w.add(abstractC6735a);
    }

    /* JADX INFO: renamed from: k */
    public final void m39810k(Canvas canvas, Matrix matrix, AbstractC6735a<C9115o, Path> abstractC6735a, AbstractC6735a<Integer, Integer> abstractC6735a2) {
        this.f37494a.set(abstractC6735a.mo28610h());
        this.f37494a.transform(matrix);
        this.f37497d.setAlpha((int) (abstractC6735a2.mo28610h().intValue() * 2.55f));
        canvas.drawPath(this.f37494a, this.f37497d);
    }

    /* JADX INFO: renamed from: l */
    public final void m39811l(Canvas canvas, Matrix matrix, AbstractC6735a<C9115o, Path> abstractC6735a, AbstractC6735a<Integer, Integer> abstractC6735a2) {
        C11204m.m44128n(canvas, this.f37502i, this.f37498e);
        this.f37494a.set(abstractC6735a.mo28610h());
        this.f37494a.transform(matrix);
        this.f37497d.setAlpha((int) (abstractC6735a2.mo28610h().intValue() * 2.55f));
        canvas.drawPath(this.f37494a, this.f37497d);
        canvas.restore();
    }

    /* JADX INFO: renamed from: m */
    public final void m39812m(Canvas canvas, Matrix matrix, AbstractC6735a<C9115o, Path> abstractC6735a, AbstractC6735a<Integer, Integer> abstractC6735a2) {
        C11204m.m44128n(canvas, this.f37502i, this.f37497d);
        canvas.drawRect(this.f37502i, this.f37497d);
        this.f37494a.set(abstractC6735a.mo28610h());
        this.f37494a.transform(matrix);
        this.f37497d.setAlpha((int) (abstractC6735a2.mo28610h().intValue() * 2.55f));
        canvas.drawPath(this.f37494a, this.f37499f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: n */
    public final void m39813n(Canvas canvas, Matrix matrix, AbstractC6735a<C9115o, Path> abstractC6735a, AbstractC6735a<Integer, Integer> abstractC6735a2) {
        C11204m.m44128n(canvas, this.f37502i, this.f37498e);
        canvas.drawRect(this.f37502i, this.f37497d);
        this.f37499f.setAlpha((int) (abstractC6735a2.mo28610h().intValue() * 2.55f));
        this.f37494a.set(abstractC6735a.mo28610h());
        this.f37494a.transform(matrix);
        canvas.drawPath(this.f37494a, this.f37499f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: o */
    public final void m39814o(Canvas canvas, Matrix matrix, AbstractC6735a<C9115o, Path> abstractC6735a, AbstractC6735a<Integer, Integer> abstractC6735a2) {
        C11204m.m44128n(canvas, this.f37502i, this.f37499f);
        canvas.drawRect(this.f37502i, this.f37497d);
        this.f37499f.setAlpha((int) (abstractC6735a2.mo28610h().intValue() * 2.55f));
        this.f37494a.set(abstractC6735a.mo28610h());
        this.f37494a.transform(matrix);
        canvas.drawPath(this.f37494a, this.f37499f);
        canvas.restore();
    }

    /* JADX INFO: renamed from: p */
    public final void m39815p(Canvas canvas, Matrix matrix) {
        if (C5724e.m25749h()) {
            C5724e.m25743b("Layer#saveLayer");
        }
        C11204m.m44129o(canvas, this.f37502i, this.f37498e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            m39819t(canvas);
        }
        if (C5724e.m25749h()) {
            C5724e.m25744c("Layer#saveLayer");
        }
        for (int i10 = 0; i10 < this.f37511r.m28642b().size(); i10++) {
            C9109i c9109i = this.f37511r.m28642b().get(i10);
            AbstractC6735a<C9115o, Path> abstractC6735a = this.f37511r.m28641a().get(i10);
            AbstractC6735a<Integer, Integer> abstractC6735a2 = this.f37511r.m28643c().get(i10);
            int i11 = a.f37521b[c9109i.m37318a().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == 0) {
                        this.f37497d.setColor(-16777216);
                        this.f37497d.setAlpha(255);
                        canvas.drawRect(this.f37502i, this.f37497d);
                    }
                    if (c9109i.m37321d()) {
                        m39814o(canvas, matrix, abstractC6735a, abstractC6735a2);
                    } else {
                        m39816q(canvas, matrix, abstractC6735a);
                    }
                } else if (i11 != 3) {
                    if (i11 == 4) {
                        if (c9109i.m37321d()) {
                            m39812m(canvas, matrix, abstractC6735a, abstractC6735a2);
                        } else {
                            m39810k(canvas, matrix, abstractC6735a, abstractC6735a2);
                        }
                    }
                } else if (c9109i.m37321d()) {
                    m39813n(canvas, matrix, abstractC6735a, abstractC6735a2);
                } else {
                    m39811l(canvas, matrix, abstractC6735a, abstractC6735a2);
                }
            } else if (m39817r()) {
                this.f37497d.setAlpha(255);
                canvas.drawRect(this.f37502i, this.f37497d);
            }
        }
        if (C5724e.m25749h()) {
            C5724e.m25743b("Layer#restoreLayer");
        }
        canvas.restore();
        if (C5724e.m25749h()) {
            C5724e.m25744c("Layer#restoreLayer");
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m39816q(Canvas canvas, Matrix matrix, AbstractC6735a<C9115o, Path> abstractC6735a) {
        this.f37494a.set(abstractC6735a.mo28610h());
        this.f37494a.transform(matrix);
        canvas.drawPath(this.f37494a, this.f37499f);
    }

    /* JADX INFO: renamed from: r */
    public final boolean m39817r() {
        if (this.f37511r.m28641a().isEmpty()) {
            return false;
        }
        for (int i10 = 0; i10 < this.f37511r.m28642b().size(); i10++) {
            if (this.f37511r.m28642b().get(i10).m37318a() != C9109i.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    public final void m39818s() {
        if (this.f37515v != null) {
            return;
        }
        if (this.f37514u == null) {
            this.f37515v = Collections.EMPTY_LIST;
            return;
        }
        this.f37515v = new ArrayList();
        for (AbstractC9967b abstractC9967b = this.f37514u; abstractC9967b != null; abstractC9967b = abstractC9967b.f37514u) {
            this.f37515v.add(abstractC9967b);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m39819t(Canvas canvas) {
        if (C5724e.m25749h()) {
            C5724e.m25743b("Layer#clearLayer");
        }
        RectF rectF = this.f37502i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f37501h);
        if (C5724e.m25749h()) {
            C5724e.m25744c("Layer#clearLayer");
        }
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo39820u(Canvas canvas, Matrix matrix, int i10, C11193b c11193b);

    /* JADX INFO: renamed from: w */
    public EnumC9108h m39821w() {
        return this.f37510q.m39827a();
    }

    /* JADX INFO: renamed from: y */
    public C9101a mo39822y() {
        return this.f37510q.m39828b();
    }

    /* JADX INFO: renamed from: z */
    public BlurMaskFilter m39823z(float f10) {
        if (this.f37491B == f10) {
            return this.f37492C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f10 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.f37492C = blurMaskFilter;
        this.f37491B = f10;
        return blurMaskFilter;
    }
}
