package id;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.BitSet;
import p171hd.C6180a;
import p217jc.C6833b;
import p549x2.C12773b;
import p557xc.C12832c;
import p589yc.C13184a;
import vc.C12025a;

/* JADX INFO: renamed from: id.g */
/* JADX INFO: loaded from: classes2.dex */
public class C6502g extends Drawable implements InterfaceC6509n {

    /* JADX INFO: renamed from: x */
    public static final String f25144x = "g";

    /* JADX INFO: renamed from: y */
    public static final Paint f25145y;

    /* JADX INFO: renamed from: a */
    public c f25146a;

    /* JADX INFO: renamed from: b */
    public final C6508m.g[] f25147b;

    /* JADX INFO: renamed from: c */
    public final C6508m.g[] f25148c;

    /* JADX INFO: renamed from: d */
    public final BitSet f25149d;

    /* JADX INFO: renamed from: e */
    public boolean f25150e;

    /* JADX INFO: renamed from: f */
    public final Matrix f25151f;

    /* JADX INFO: renamed from: g */
    public final Path f25152g;

    /* JADX INFO: renamed from: h */
    public final Path f25153h;

    /* JADX INFO: renamed from: i */
    public final RectF f25154i;

    /* JADX INFO: renamed from: j */
    public final RectF f25155j;

    /* JADX INFO: renamed from: k */
    public final Region f25156k;

    /* JADX INFO: renamed from: l */
    public final Region f25157l;

    /* JADX INFO: renamed from: m */
    public C6506k f25158m;

    /* JADX INFO: renamed from: n */
    public final Paint f25159n;

    /* JADX INFO: renamed from: o */
    public final Paint f25160o;

    /* JADX INFO: renamed from: p */
    public final C6180a f25161p;

    /* JADX INFO: renamed from: q */
    @NonNull
    public final C6507l.b f25162q;

    /* JADX INFO: renamed from: r */
    public final C6507l f25163r;

    /* JADX INFO: renamed from: s */
    public PorterDuffColorFilter f25164s;

    /* JADX INFO: renamed from: t */
    public PorterDuffColorFilter f25165t;

    /* JADX INFO: renamed from: u */
    public int f25166u;

    /* JADX INFO: renamed from: v */
    @NonNull
    public final RectF f25167v;

    /* JADX INFO: renamed from: w */
    public boolean f25168w;

    /* JADX INFO: renamed from: id.g$a */
    public class a implements C6507l.b {
        public a() {
        }

        @Override // id.C6507l.b
        /* JADX INFO: renamed from: a */
        public void mo27727a(@NonNull C6508m c6508m, Matrix matrix, int i10) {
            C6502g.this.f25149d.set(i10 + 4, c6508m.m27812e());
            C6502g.this.f25148c[i10] = c6508m.m27813f(matrix);
        }

        @Override // id.C6507l.b
        /* JADX INFO: renamed from: b */
        public void mo27728b(@NonNull C6508m c6508m, Matrix matrix, int i10) {
            C6502g.this.f25149d.set(i10, c6508m.m27812e());
            C6502g.this.f25147b[i10] = c6508m.m27813f(matrix);
        }
    }

    /* JADX INFO: renamed from: id.g$b */
    public class b implements C6506k.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f25170a;

        public b(float f10) {
            this.f25170a = f10;
        }

        @Override // id.C6506k.c
        @NonNull
        /* JADX INFO: renamed from: a */
        public InterfaceC6498c mo27729a(@NonNull InterfaceC6498c interfaceC6498c) {
            return interfaceC6498c instanceof C6504i ? interfaceC6498c : new C6497b(this.f25170a, interfaceC6498c);
        }
    }

    static {
        Paint paint = new Paint(1);
        f25145y = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public C6502g() {
        this(new C6506k());
    }

    /* JADX INFO: renamed from: V */
    public static int m27663V(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    @NonNull
    /* JADX INFO: renamed from: m */
    public static C6502g m27668m(@NonNull Context context, float f10, ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(C12025a.m46587c(context, C6833b.f26324o, C6502g.class.getSimpleName()));
        }
        C6502g c6502g = new C6502g();
        c6502g.m27685Q(context);
        c6502g.m27694a0(colorStateList);
        c6502g.m27693Z(f10);
        return c6502g;
    }

    /* JADX INFO: renamed from: A */
    public int m27669A() {
        return this.f25166u;
    }

    /* JADX INFO: renamed from: B */
    public int m27670B() {
        c cVar = this.f25146a;
        return (int) (((double) cVar.f25190s) * Math.sin(Math.toRadians(cVar.f25191t)));
    }

    /* JADX INFO: renamed from: C */
    public int m27671C() {
        c cVar = this.f25146a;
        return (int) (((double) cVar.f25190s) * Math.cos(Math.toRadians(cVar.f25191t)));
    }

    /* JADX INFO: renamed from: D */
    public int m27672D() {
        return this.f25146a.f25189r;
    }

    @NonNull
    /* JADX INFO: renamed from: E */
    public C6506k m27673E() {
        return this.f25146a.f25172a;
    }

    /* JADX INFO: renamed from: F */
    public ColorStateList m27674F() {
        return this.f25146a.f25176e;
    }

    /* JADX INFO: renamed from: G */
    public final float m27675G() {
        if (m27684P()) {
            return this.f25160o.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: H */
    public float m27676H() {
        return this.f25146a.f25183l;
    }

    /* JADX INFO: renamed from: I */
    public ColorStateList m27677I() {
        return this.f25146a.f25178g;
    }

    /* JADX INFO: renamed from: J */
    public float m27678J() {
        return this.f25146a.f25172a.m27754r().mo27658a(m27721u());
    }

    /* JADX INFO: renamed from: K */
    public float m27679K() {
        return this.f25146a.f25172a.m27756t().mo27658a(m27721u());
    }

    /* JADX INFO: renamed from: L */
    public float m27680L() {
        return this.f25146a.f25187p;
    }

    /* JADX INFO: renamed from: M */
    public float m27681M() {
        return m27723w() + m27680L();
    }

    /* JADX INFO: renamed from: N */
    public final boolean m27682N() {
        c cVar = this.f25146a;
        int i10 = cVar.f25188q;
        if (i10 == 1 || cVar.f25189r <= 0) {
            return false;
        }
        return i10 == 2 || m27691X();
    }

    /* JADX INFO: renamed from: O */
    public final boolean m27683O() {
        Paint.Style style = this.f25146a.f25193v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    /* JADX INFO: renamed from: P */
    public final boolean m27684P() {
        Paint.Style style = this.f25146a.f25193v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f25160o.getStrokeWidth() > 0.0f;
    }

    /* JADX INFO: renamed from: Q */
    public void m27685Q(Context context) {
        this.f25146a.f25173b = new C13184a(context);
        m27713m0();
    }

    /* JADX INFO: renamed from: R */
    public final void m27686R() {
        super.invalidateSelf();
    }

    /* JADX INFO: renamed from: S */
    public boolean m27687S() {
        C13184a c13184a = this.f25146a.f25173b;
        return c13184a != null && c13184a.m50384d();
    }

    /* JADX INFO: renamed from: T */
    public boolean m27688T() {
        return this.f25146a.f25172a.m27757u(m27721u());
    }

    /* JADX INFO: renamed from: U */
    public final void m27689U(@NonNull Canvas canvas) {
        if (m27682N()) {
            canvas.save();
            m27690W(canvas);
            if (!this.f25168w) {
                m27714n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.f25167v.width() - getBounds().width());
            int iHeight = (int) (this.f25167v.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.f25167v.width()) + (this.f25146a.f25189r * 2) + iWidth, ((int) this.f25167v.height()) + (this.f25146a.f25189r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f25146a.f25189r) - iWidth;
            float f11 = (getBounds().top - this.f25146a.f25189r) - iHeight;
            canvas2.translate(-f10, -f11);
            m27714n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m27690W(@NonNull Canvas canvas) {
        canvas.translate(m27670B(), m27671C());
    }

    /* JADX INFO: renamed from: X */
    public boolean m27691X() {
        return (m27688T() || this.f25152g.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    /* JADX INFO: renamed from: Y */
    public void m27692Y(@NonNull InterfaceC6498c interfaceC6498c) {
        setShapeAppearanceModel(this.f25146a.f25172a.m27760x(interfaceC6498c));
    }

    /* JADX INFO: renamed from: Z */
    public void m27693Z(float f10) {
        c cVar = this.f25146a;
        if (cVar.f25186o != f10) {
            cVar.f25186o = f10;
            m27713m0();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m27694a0(ColorStateList colorStateList) {
        c cVar = this.f25146a;
        if (cVar.f25175d != colorStateList) {
            cVar.f25175d = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m27695b0(float f10) {
        c cVar = this.f25146a;
        if (cVar.f25182k != f10) {
            cVar.f25182k = f10;
            this.f25150e = true;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m27696c0(int i10, int i11, int i12, int i13) {
        c cVar = this.f25146a;
        if (cVar.f25180i == null) {
            cVar.f25180i = new Rect();
        }
        this.f25146a.f25180i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: d0 */
    public void m27697d0(float f10) {
        c cVar = this.f25146a;
        if (cVar.f25185n != f10) {
            cVar.f25185n = f10;
            m27713m0();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        this.f25159n.setColorFilter(this.f25164s);
        int alpha = this.f25159n.getAlpha();
        this.f25159n.setAlpha(m27663V(alpha, this.f25146a.f25184m));
        this.f25160o.setColorFilter(this.f25165t);
        this.f25160o.setStrokeWidth(this.f25146a.f25183l);
        int alpha2 = this.f25160o.getAlpha();
        this.f25160o.setAlpha(m27663V(alpha2, this.f25146a.f25184m));
        if (this.f25150e) {
            m27705i();
            m27701g(m27721u(), this.f25152g);
            this.f25150e = false;
        }
        m27689U(canvas);
        if (m27683O()) {
            m27715o(canvas);
        }
        if (m27684P()) {
            mo27718r(canvas);
        }
        this.f25159n.setAlpha(alpha);
        this.f25160o.setAlpha(alpha2);
    }

    /* JADX INFO: renamed from: e0 */
    public void m27698e0(boolean z10) {
        this.f25168w = z10;
    }

    /* JADX INFO: renamed from: f */
    public final PorterDuffColorFilter m27699f(@NonNull Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iM27711l = m27711l(color);
        this.f25166u = iM27711l;
        if (iM27711l != color) {
            return new PorterDuffColorFilter(iM27711l, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public void m27700f0(int i10) {
        this.f25161p.m26797d(i10);
        this.f25146a.f25192u = false;
        m27686R();
    }

    /* JADX INFO: renamed from: g */
    public final void m27701g(@NonNull RectF rectF, @NonNull Path path) {
        m27703h(rectF, path);
        if (this.f25146a.f25181j != 1.0f) {
            this.f25151f.reset();
            Matrix matrix = this.f25151f;
            float f10 = this.f25146a.f25181j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f25151f);
        }
        path.computeBounds(this.f25167v, true);
    }

    /* JADX INFO: renamed from: g0 */
    public void m27702g0(float f10, int i10) {
        m27708j0(f10);
        m27706i0(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f25146a.f25184m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f25146a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f25146a.f25188q == 2) {
            return;
        }
        if (m27688T()) {
            outline.setRoundRect(getBounds(), m27678J() * this.f25146a.f25182k);
        } else {
            m27701g(m27721u(), this.f25152g);
            C12832c.m49122k(outline, this.f25152g);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@NonNull Rect rect) {
        Rect rect2 = this.f25146a.f25180i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f25156k.set(getBounds());
        m27701g(m27721u(), this.f25152g);
        this.f25157l.setPath(this.f25152g, this.f25156k);
        this.f25156k.op(this.f25157l, Region.Op.DIFFERENCE);
        return this.f25156k;
    }

    /* JADX INFO: renamed from: h */
    public final void m27703h(@NonNull RectF rectF, @NonNull Path path) {
        C6507l c6507l = this.f25163r;
        c cVar = this.f25146a;
        c6507l.m27799e(cVar.f25172a, cVar.f25182k, rectF, this.f25162q, path);
    }

    /* JADX INFO: renamed from: h0 */
    public void m27704h0(float f10, ColorStateList colorStateList) {
        m27708j0(f10);
        m27706i0(colorStateList);
    }

    /* JADX INFO: renamed from: i */
    public final void m27705i() {
        C6506k c6506kM27761y = m27673E().m27761y(new b(-m27675G()));
        this.f25158m = c6506kM27761y;
        this.f25163r.m27798d(c6506kM27761y, this.f25146a.f25182k, m27722v(), this.f25153h);
    }

    /* JADX INFO: renamed from: i0 */
    public void m27706i0(ColorStateList colorStateList) {
        c cVar = this.f25146a;
        if (cVar.f25176e != colorStateList) {
            cVar.f25176e = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f25150e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f25146a.f25178g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f25146a.f25177f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f25146a.f25176e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f25146a.f25175d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final PorterDuffColorFilter m27707j(@NonNull ColorStateList colorStateList, @NonNull PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = m27711l(colorForState);
        }
        this.f25166u = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    /* JADX INFO: renamed from: j0 */
    public void m27708j0(float f10) {
        this.f25146a.f25183l = f10;
        invalidateSelf();
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public final PorterDuffColorFilter m27709k(ColorStateList colorStateList, PorterDuff.Mode mode, @NonNull Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? m27699f(paint, z10) : m27707j(colorStateList, mode, z10);
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m27710k0(int[] iArr) {
        boolean z10;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.f25146a.f25175d == null || color2 == (colorForState2 = this.f25146a.f25175d.getColorForState(iArr, (color2 = this.f25159n.getColor())))) {
            z10 = false;
        } else {
            this.f25159n.setColor(colorForState2);
            z10 = true;
        }
        if (this.f25146a.f25176e == null || color == (colorForState = this.f25146a.f25176e.getColorForState(iArr, (color = this.f25160o.getColor())))) {
            return z10;
        }
        this.f25160o.setColor(colorForState);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public int m27711l(int i10) {
        float fM27681M = m27681M() + m27726z();
        C13184a c13184a = this.f25146a.f25173b;
        return c13184a != null ? c13184a.m50383c(i10, fM27681M) : i10;
    }

    /* JADX INFO: renamed from: l0 */
    public final boolean m27712l0() {
        PorterDuffColorFilter porterDuffColorFilter = this.f25164s;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f25165t;
        c cVar = this.f25146a;
        this.f25164s = m27709k(cVar.f25178g, cVar.f25179h, this.f25159n, true);
        c cVar2 = this.f25146a;
        this.f25165t = m27709k(cVar2.f25177f, cVar2.f25179h, this.f25160o, false);
        c cVar3 = this.f25146a;
        if (cVar3.f25192u) {
            this.f25161p.m26797d(cVar3.f25178g.getColorForState(getState(), 0));
        }
        return (C12773b.m48572a(porterDuffColorFilter, this.f25164s) && C12773b.m48572a(porterDuffColorFilter2, this.f25165t)) ? false : true;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m27713m0() {
        float fM27681M = m27681M();
        this.f25146a.f25189r = (int) Math.ceil(0.75f * fM27681M);
        this.f25146a.f25190s = (int) Math.ceil(fM27681M * 0.25f);
        m27712l0();
        m27686R();
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.f25146a = new c(this.f25146a);
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final void m27714n(@NonNull Canvas canvas) {
        if (this.f25149d.cardinality() > 0) {
            Log.w(f25144x, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f25146a.f25190s != 0) {
            canvas.drawPath(this.f25152g, this.f25161p.m26796c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f25147b[i10].m27856b(this.f25161p, this.f25146a.f25189r, canvas);
            this.f25148c[i10].m27856b(this.f25161p, this.f25146a.f25189r, canvas);
        }
        if (this.f25168w) {
            int iM27670B = m27670B();
            int iM27671C = m27671C();
            canvas.translate(-iM27670B, -iM27671C);
            canvas.drawPath(this.f25152g, f25145y);
            canvas.translate(iM27670B, iM27671C);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m27715o(@NonNull Canvas canvas) {
        m27717q(canvas, this.f25159n, this.f25152g, this.f25146a.f25172a, m27721u());
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f25150e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, bd.C1198m.b
    public boolean onStateChange(int[] iArr) {
        boolean z10 = m27710k0(iArr) || m27712l0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    /* JADX INFO: renamed from: p */
    public void m27716p(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull RectF rectF) {
        m27717q(canvas, paint, path, this.f25146a.f25172a, rectF);
    }

    /* JADX INFO: renamed from: q */
    public final void m27717q(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull Path path, @NonNull C6506k c6506k, @NonNull RectF rectF) {
        if (!c6506k.m27757u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fMo27658a = c6506k.m27756t().mo27658a(rectF) * this.f25146a.f25182k;
            canvas.drawRoundRect(rectF, fMo27658a, fMo27658a, paint);
        }
    }

    /* JADX INFO: renamed from: r */
    public void mo27718r(@NonNull Canvas canvas) {
        m27717q(canvas, this.f25160o, this.f25153h, this.f25158m, m27722v());
    }

    /* JADX INFO: renamed from: s */
    public float m27719s() {
        return this.f25146a.f25172a.m27747j().mo27658a(m27721u());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f25146a;
        if (cVar.f25184m != i10) {
            cVar.f25184m = i10;
            m27686R();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f25146a.f25174c = colorFilter;
        m27686R();
    }

    @Override // id.InterfaceC6509n
    public void setShapeAppearanceModel(@NonNull C6506k c6506k) {
        this.f25146a.f25172a = c6506k;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f25146a.f25178g = colorStateList;
        m27712l0();
        m27686R();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f25146a;
        if (cVar.f25179h != mode) {
            cVar.f25179h = mode;
            m27712l0();
            m27686R();
        }
    }

    /* JADX INFO: renamed from: t */
    public float m27720t() {
        return this.f25146a.f25172a.m27749l().mo27658a(m27721u());
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public RectF m27721u() {
        this.f25154i.set(getBounds());
        return this.f25154i;
    }

    @NonNull
    /* JADX INFO: renamed from: v */
    public final RectF m27722v() {
        this.f25155j.set(m27721u());
        float fM27675G = m27675G();
        this.f25155j.inset(fM27675G, fM27675G);
        return this.f25155j;
    }

    /* JADX INFO: renamed from: w */
    public float m27723w() {
        return this.f25146a.f25186o;
    }

    /* JADX INFO: renamed from: x */
    public ColorStateList m27724x() {
        return this.f25146a.f25175d;
    }

    /* JADX INFO: renamed from: y */
    public float m27725y() {
        return this.f25146a.f25182k;
    }

    /* JADX INFO: renamed from: z */
    public float m27726z() {
        return this.f25146a.f25185n;
    }

    public C6502g(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        this(C6506k.m27741e(context, attributeSet, i10, i11).m27781m());
    }

    public C6502g(@NonNull C6506k c6506k) {
        this(new c(c6506k, null));
    }

    public C6502g(@NonNull c cVar) {
        C6507l c6507l;
        this.f25147b = new C6508m.g[4];
        this.f25148c = new C6508m.g[4];
        this.f25149d = new BitSet(8);
        this.f25151f = new Matrix();
        this.f25152g = new Path();
        this.f25153h = new Path();
        this.f25154i = new RectF();
        this.f25155j = new RectF();
        this.f25156k = new Region();
        this.f25157l = new Region();
        Paint paint = new Paint(1);
        this.f25159n = paint;
        Paint paint2 = new Paint(1);
        this.f25160o = paint2;
        this.f25161p = new C6180a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            c6507l = C6507l.m27794k();
        } else {
            c6507l = new C6507l();
        }
        this.f25163r = c6507l;
        this.f25167v = new RectF();
        this.f25168w = true;
        this.f25146a = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        m27712l0();
        m27710k0(getState());
        this.f25162q = new a();
    }

    /* JADX INFO: renamed from: id.g$c */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a */
        @NonNull
        public C6506k f25172a;

        /* JADX INFO: renamed from: b */
        public C13184a f25173b;

        /* JADX INFO: renamed from: c */
        public ColorFilter f25174c;

        /* JADX INFO: renamed from: d */
        public ColorStateList f25175d;

        /* JADX INFO: renamed from: e */
        public ColorStateList f25176e;

        /* JADX INFO: renamed from: f */
        public ColorStateList f25177f;

        /* JADX INFO: renamed from: g */
        public ColorStateList f25178g;

        /* JADX INFO: renamed from: h */
        public PorterDuff.Mode f25179h;

        /* JADX INFO: renamed from: i */
        public Rect f25180i;

        /* JADX INFO: renamed from: j */
        public float f25181j;

        /* JADX INFO: renamed from: k */
        public float f25182k;

        /* JADX INFO: renamed from: l */
        public float f25183l;

        /* JADX INFO: renamed from: m */
        public int f25184m;

        /* JADX INFO: renamed from: n */
        public float f25185n;

        /* JADX INFO: renamed from: o */
        public float f25186o;

        /* JADX INFO: renamed from: p */
        public float f25187p;

        /* JADX INFO: renamed from: q */
        public int f25188q;

        /* JADX INFO: renamed from: r */
        public int f25189r;

        /* JADX INFO: renamed from: s */
        public int f25190s;

        /* JADX INFO: renamed from: t */
        public int f25191t;

        /* JADX INFO: renamed from: u */
        public boolean f25192u;

        /* JADX INFO: renamed from: v */
        public Paint.Style f25193v;

        public c(@NonNull C6506k c6506k, C13184a c13184a) {
            this.f25175d = null;
            this.f25176e = null;
            this.f25177f = null;
            this.f25178g = null;
            this.f25179h = PorterDuff.Mode.SRC_IN;
            this.f25180i = null;
            this.f25181j = 1.0f;
            this.f25182k = 1.0f;
            this.f25184m = 255;
            this.f25185n = 0.0f;
            this.f25186o = 0.0f;
            this.f25187p = 0.0f;
            this.f25188q = 0;
            this.f25189r = 0;
            this.f25190s = 0;
            this.f25191t = 0;
            this.f25192u = false;
            this.f25193v = Paint.Style.FILL_AND_STROKE;
            this.f25172a = c6506k;
            this.f25173b = c13184a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            C6502g c6502g = new C6502g(this);
            c6502g.f25150e = true;
            return c6502g;
        }

        public c(@NonNull c cVar) {
            this.f25175d = null;
            this.f25176e = null;
            this.f25177f = null;
            this.f25178g = null;
            this.f25179h = PorterDuff.Mode.SRC_IN;
            this.f25180i = null;
            this.f25181j = 1.0f;
            this.f25182k = 1.0f;
            this.f25184m = 255;
            this.f25185n = 0.0f;
            this.f25186o = 0.0f;
            this.f25187p = 0.0f;
            this.f25188q = 0;
            this.f25189r = 0;
            this.f25190s = 0;
            this.f25191t = 0;
            this.f25192u = false;
            this.f25193v = Paint.Style.FILL_AND_STROKE;
            this.f25172a = cVar.f25172a;
            this.f25173b = cVar.f25173b;
            this.f25183l = cVar.f25183l;
            this.f25174c = cVar.f25174c;
            this.f25175d = cVar.f25175d;
            this.f25176e = cVar.f25176e;
            this.f25179h = cVar.f25179h;
            this.f25178g = cVar.f25178g;
            this.f25184m = cVar.f25184m;
            this.f25181j = cVar.f25181j;
            this.f25190s = cVar.f25190s;
            this.f25188q = cVar.f25188q;
            this.f25192u = cVar.f25192u;
            this.f25182k = cVar.f25182k;
            this.f25185n = cVar.f25185n;
            this.f25186o = cVar.f25186o;
            this.f25187p = cVar.f25187p;
            this.f25189r = cVar.f25189r;
            this.f25191t = cVar.f25191t;
            this.f25177f = cVar.f25177f;
            this.f25193v = cVar.f25193v;
            if (cVar.f25180i != null) {
                this.f25180i = new Rect(cVar.f25180i);
            }
        }
    }
}
