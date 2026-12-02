package com.google.android.material.chip;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0339c;
import bd.C1198m;
import bd.C1200o;
import bd.C1203r;
import com.github.luben.zstd.BuildConfig;
import gd.C5873b;
import id.C6502g;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p129fd.C5155c;
import p129fd.C5156d;
import p217jc.C6842k;
import p232k.C6936a;
import p245kc.C7105h;
import p362pc.C9983a;
import p374q2.C10220a;
import p520w2.C12408a;
import p557xc.C12832c;
import vc.C12025a;

/* JADX INFO: renamed from: com.google.android.material.chip.a */
/* JADX INFO: loaded from: classes2.dex */
public class C2651a extends C6502g implements Drawable.Callback, C1198m.b {

    /* JADX INFO: renamed from: J0 */
    public static final int[] f10029J0 = {R.attr.state_enabled};

    /* JADX INFO: renamed from: K0 */
    public static final ShapeDrawable f10030K0 = new ShapeDrawable(new OvalShape());

    /* JADX INFO: renamed from: A */
    public ColorStateList f10031A;

    /* JADX INFO: renamed from: A0 */
    public PorterDuff.Mode f10032A0;

    /* JADX INFO: renamed from: B */
    public float f10033B;

    /* JADX INFO: renamed from: B0 */
    public int[] f10034B0;

    /* JADX INFO: renamed from: C */
    public float f10035C;

    /* JADX INFO: renamed from: C0 */
    public boolean f10036C0;

    /* JADX INFO: renamed from: D */
    public ColorStateList f10037D;

    /* JADX INFO: renamed from: D0 */
    public ColorStateList f10038D0;

    /* JADX INFO: renamed from: E */
    public float f10039E;

    /* JADX INFO: renamed from: E0 */
    @NonNull
    public WeakReference<a> f10040E0;

    /* JADX INFO: renamed from: F */
    public ColorStateList f10041F;

    /* JADX INFO: renamed from: F0 */
    public TextUtils.TruncateAt f10042F0;

    /* JADX INFO: renamed from: G */
    public CharSequence f10043G;

    /* JADX INFO: renamed from: G0 */
    public boolean f10044G0;

    /* JADX INFO: renamed from: H */
    public boolean f10045H;

    /* JADX INFO: renamed from: H0 */
    public int f10046H0;

    /* JADX INFO: renamed from: I */
    public Drawable f10047I;

    /* JADX INFO: renamed from: I0 */
    public boolean f10048I0;

    /* JADX INFO: renamed from: J */
    public ColorStateList f10049J;

    /* JADX INFO: renamed from: K */
    public float f10050K;

    /* JADX INFO: renamed from: L */
    public boolean f10051L;

    /* JADX INFO: renamed from: M */
    public boolean f10052M;

    /* JADX INFO: renamed from: N */
    public Drawable f10053N;

    /* JADX INFO: renamed from: O */
    public Drawable f10054O;

    /* JADX INFO: renamed from: P */
    public ColorStateList f10055P;

    /* JADX INFO: renamed from: Q */
    public float f10056Q;

    /* JADX INFO: renamed from: R */
    public CharSequence f10057R;

    /* JADX INFO: renamed from: S */
    public boolean f10058S;

    /* JADX INFO: renamed from: T */
    public boolean f10059T;

    /* JADX INFO: renamed from: U */
    public Drawable f10060U;

    /* JADX INFO: renamed from: V */
    public ColorStateList f10061V;

    /* JADX INFO: renamed from: W */
    public C7105h f10062W;

    /* JADX INFO: renamed from: X */
    public C7105h f10063X;

    /* JADX INFO: renamed from: Y */
    public float f10064Y;

    /* JADX INFO: renamed from: Z */
    public float f10065Z;

    /* JADX INFO: renamed from: a0 */
    public float f10066a0;

    /* JADX INFO: renamed from: b0 */
    public float f10067b0;

    /* JADX INFO: renamed from: c0 */
    public float f10068c0;

    /* JADX INFO: renamed from: d0 */
    public float f10069d0;

    /* JADX INFO: renamed from: e0 */
    public float f10070e0;

    /* JADX INFO: renamed from: f0 */
    public float f10071f0;

    /* JADX INFO: renamed from: g0 */
    @NonNull
    public final Context f10072g0;

    /* JADX INFO: renamed from: h0 */
    public final Paint f10073h0;

    /* JADX INFO: renamed from: i0 */
    public final Paint f10074i0;

    /* JADX INFO: renamed from: j0 */
    public final Paint.FontMetrics f10075j0;

    /* JADX INFO: renamed from: k0 */
    public final RectF f10076k0;

    /* JADX INFO: renamed from: l0 */
    public final PointF f10077l0;

    /* JADX INFO: renamed from: m0 */
    public final Path f10078m0;

    /* JADX INFO: renamed from: n0 */
    @NonNull
    public final C1198m f10079n0;

    /* JADX INFO: renamed from: o0 */
    public int f10080o0;

    /* JADX INFO: renamed from: p0 */
    public int f10081p0;

    /* JADX INFO: renamed from: q0 */
    public int f10082q0;

    /* JADX INFO: renamed from: r0 */
    public int f10083r0;

    /* JADX INFO: renamed from: s0 */
    public int f10084s0;

    /* JADX INFO: renamed from: t0 */
    public int f10085t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f10086u0;

    /* JADX INFO: renamed from: v0 */
    public int f10087v0;

    /* JADX INFO: renamed from: w0 */
    public int f10088w0;

    /* JADX INFO: renamed from: x0 */
    public ColorFilter f10089x0;

    /* JADX INFO: renamed from: y0 */
    public PorterDuffColorFilter f10090y0;

    /* JADX INFO: renamed from: z */
    public ColorStateList f10091z;

    /* JADX INFO: renamed from: z0 */
    public ColorStateList f10092z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo12765a();
    }

    public C2651a(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f10035C = -1.0f;
        this.f10073h0 = new Paint(1);
        this.f10075j0 = new Paint.FontMetrics();
        this.f10076k0 = new RectF();
        this.f10077l0 = new PointF();
        this.f10078m0 = new Path();
        this.f10088w0 = 255;
        this.f10032A0 = PorterDuff.Mode.SRC_IN;
        this.f10040E0 = new WeakReference<>(null);
        m27685Q(context);
        this.f10072g0 = context;
        C1198m c1198m = new C1198m(this);
        this.f10079n0 = c1198m;
        this.f10043G = BuildConfig.FLAVOR;
        c1198m.m6566f().density = context.getResources().getDisplayMetrics().density;
        this.f10074i0 = null;
        int[] iArr = f10029J0;
        setState(iArr);
        m12899o2(iArr);
        this.f10044G0 = true;
        if (C5873b.f22947a) {
            f10030K0.setTint(-1);
        }
    }

    /* JADX INFO: renamed from: q1 */
    public static boolean m12789q1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: u1 */
    public static boolean m12790u1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX INFO: renamed from: v1 */
    public static boolean m12791v1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX INFO: renamed from: w1 */
    public static boolean m12792w1(C5156d c5156d) {
        return (c5156d == null || c5156d.m24071i() == null || !c5156d.m24071i().isStateful()) ? false : true;
    }

    @NonNull
    /* JADX INFO: renamed from: y0 */
    public static C2651a m12793y0(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        C2651a c2651a = new C2651a(context, attributeSet, i10, i11);
        c2651a.m12921x1(attributeSet, i10, i11);
        return c2651a;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m12794A0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f10048I0) {
            return;
        }
        this.f10073h0.setColor(this.f10081p0);
        this.f10073h0.setStyle(Paint.Style.FILL);
        this.f10073h0.setColorFilter(m12898o1());
        this.f10076k0.set(rect);
        canvas.drawRoundRect(this.f10076k0, m12827L0(), m12827L0(), this.f10073h0);
    }

    /* JADX INFO: renamed from: A1 */
    public void m12795A1(boolean z10) {
        if (this.f10058S != z10) {
            this.f10058S = z10;
            float fM12900p0 = m12900p0();
            if (!z10 && this.f10086u0) {
                this.f10086u0 = false;
            }
            float fM12900p1 = m12900p0();
            invalidateSelf();
            if (fM12900p0 != fM12900p1) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: A2 */
    public void m12796A2(int i10) {
        this.f10046H0 = i10;
    }

    /* JADX INFO: renamed from: B0 */
    public final void m12797B0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (m12847R2()) {
            m12897o0(rect, this.f10076k0);
            RectF rectF = this.f10076k0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f10047I.setBounds(0, 0, (int) this.f10076k0.width(), (int) this.f10076k0.height());
            this.f10047I.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX INFO: renamed from: B1 */
    public void m12798B1(int i10) {
        m12795A1(this.f10072g0.getResources().getBoolean(i10));
    }

    /* JADX INFO: renamed from: B2 */
    public void m12799B2(ColorStateList colorStateList) {
        if (this.f10041F != colorStateList) {
            this.f10041F = colorStateList;
            m12856U2();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m12800C0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f10039E <= 0.0f || this.f10048I0) {
            return;
        }
        this.f10073h0.setColor(this.f10083r0);
        this.f10073h0.setStyle(Paint.Style.STROKE);
        if (!this.f10048I0) {
            this.f10073h0.setColorFilter(m12898o1());
        }
        RectF rectF = this.f10076k0;
        float f10 = rect.left;
        float f11 = this.f10039E;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.f10035C - (this.f10039E / 2.0f);
        canvas.drawRoundRect(this.f10076k0, f12, f12, this.f10073h0);
    }

    /* JADX INFO: renamed from: C1 */
    public void m12801C1(Drawable drawable) {
        if (this.f10060U != drawable) {
            float fM12900p0 = m12900p0();
            this.f10060U = drawable;
            float fM12900p1 = m12900p0();
            m12853T2(this.f10060U);
            m12894n0(this.f10060U);
            invalidateSelf();
            if (fM12900p0 != fM12900p1) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: C2 */
    public void m12802C2(int i10) {
        m12799B2(C6936a.m29094a(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: D0 */
    public final void m12803D0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f10048I0) {
            return;
        }
        this.f10073h0.setColor(this.f10080o0);
        this.f10073h0.setStyle(Paint.Style.FILL);
        this.f10076k0.set(rect);
        canvas.drawRoundRect(this.f10076k0, m12827L0(), m12827L0(), this.f10073h0);
    }

    /* JADX INFO: renamed from: D1 */
    public void m12804D1(int i10) {
        m12801C1(C6936a.m29095b(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: D2 */
    public void m12805D2(boolean z10) {
        this.f10044G0 = z10;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m12806E0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (m12850S2()) {
            m12905r0(rect, this.f10076k0);
            RectF rectF = this.f10076k0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f10053N.setBounds(0, 0, (int) this.f10076k0.width(), (int) this.f10076k0.height());
            if (C5873b.f22947a) {
                this.f10054O.setBounds(this.f10053N.getBounds());
                this.f10054O.jumpToCurrentState();
                this.f10054O.draw(canvas);
            } else {
                this.f10053N.draw(canvas);
            }
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX INFO: renamed from: E1 */
    public void m12807E1(ColorStateList colorStateList) {
        if (this.f10061V != colorStateList) {
            this.f10061V = colorStateList;
            if (m12920x0()) {
                C10220a.m40952o(this.f10060U, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: E2 */
    public void m12808E2(C7105h c7105h) {
        this.f10062W = c7105h;
    }

    /* JADX INFO: renamed from: F0 */
    public final void m12809F0(@NonNull Canvas canvas, @NonNull Rect rect) {
        this.f10073h0.setColor(this.f10084s0);
        this.f10073h0.setStyle(Paint.Style.FILL);
        this.f10076k0.set(rect);
        if (!this.f10048I0) {
            canvas.drawRoundRect(this.f10076k0, m12827L0(), m12827L0(), this.f10073h0);
        } else {
            m27703h(new RectF(rect), this.f10078m0);
            super.m27716p(canvas, this.f10073h0, this.f10078m0, m27721u());
        }
    }

    /* JADX INFO: renamed from: F1 */
    public void m12810F1(int i10) {
        m12807E1(C6936a.m29094a(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: F2 */
    public void m12811F2(int i10) {
        m12808E2(C7105h.m29619c(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: G0 */
    public final void m12812G0(@NonNull Canvas canvas, @NonNull Rect rect) {
        Canvas canvas2;
        Paint paint = this.f10074i0;
        if (paint != null) {
            paint.setColor(C0339c.m1924l(-16777216, 127));
            canvas.drawRect(rect, this.f10074i0);
            if (m12847R2() || m12844Q2()) {
                m12897o0(rect, this.f10076k0);
                canvas.drawRect(this.f10076k0, this.f10074i0);
            }
            if (this.f10043G != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f10074i0);
            } else {
                canvas2 = canvas;
            }
            if (m12850S2()) {
                m12905r0(rect, this.f10076k0);
                canvas2.drawRect(this.f10076k0, this.f10074i0);
            }
            this.f10074i0.setColor(C0339c.m1924l(-65536, 127));
            m12903q0(rect, this.f10076k0);
            canvas2.drawRect(this.f10076k0, this.f10074i0);
            this.f10074i0.setColor(C0339c.m1924l(-16711936, 127));
            m12908s0(rect, this.f10076k0);
            canvas2.drawRect(this.f10076k0, this.f10074i0);
        }
    }

    /* JADX INFO: renamed from: G1 */
    public void m12813G1(int i10) {
        m12816H1(this.f10072g0.getResources().getBoolean(i10));
    }

    /* JADX INFO: renamed from: G2 */
    public void m12814G2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = BuildConfig.FLAVOR;
        }
        if (TextUtils.equals(this.f10043G, charSequence)) {
            return;
        }
        this.f10043G = charSequence;
        this.f10079n0.m6571k(true);
        invalidateSelf();
        m12923y1();
    }

    /* JADX INFO: renamed from: H0 */
    public final void m12815H0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.f10043G != null) {
            Paint.Align alignM12918w0 = m12918w0(rect, this.f10077l0);
            m12914u0(rect, this.f10076k0);
            if (this.f10079n0.m6565e() != null) {
                this.f10079n0.m6566f().drawableState = getState();
                this.f10079n0.m6572l(this.f10072g0);
            }
            this.f10079n0.m6566f().setTextAlign(alignM12918w0);
            int iSave = 0;
            boolean z10 = Math.round(this.f10079n0.m6567g(m12888k1().toString())) > Math.round(this.f10076k0.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f10076k0);
            }
            CharSequence charSequenceEllipsize = this.f10043G;
            if (z10 && this.f10042F0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f10079n0.m6566f(), this.f10076k0.width(), this.f10042F0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.f10077l0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.f10079n0.m6566f());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: H1 */
    public void m12816H1(boolean z10) {
        if (this.f10059T != z10) {
            boolean zM12844Q2 = m12844Q2();
            this.f10059T = z10;
            boolean zM12844Q3 = m12844Q2();
            if (zM12844Q2 != zM12844Q3) {
                if (zM12844Q3) {
                    m12894n0(this.f10060U);
                } else {
                    m12853T2(this.f10060U);
                }
                invalidateSelf();
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: H2 */
    public void m12817H2(C5156d c5156d) {
        this.f10079n0.m6570j(c5156d, this.f10072g0);
    }

    /* JADX INFO: renamed from: I0 */
    public Drawable m12818I0() {
        return this.f10060U;
    }

    /* JADX INFO: renamed from: I1 */
    public void m12819I1(ColorStateList colorStateList) {
        if (this.f10031A != colorStateList) {
            this.f10031A = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: I2 */
    public void m12820I2(int i10) {
        m12817H2(new C5156d(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: J0 */
    public ColorStateList m12821J0() {
        return this.f10061V;
    }

    /* JADX INFO: renamed from: J1 */
    public void m12822J1(int i10) {
        m12819I1(C6936a.m29094a(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: J2 */
    public void m12823J2(float f10) {
        if (this.f10068c0 != f10) {
            this.f10068c0 = f10;
            invalidateSelf();
            m12923y1();
        }
    }

    /* JADX INFO: renamed from: K0 */
    public ColorStateList m12824K0() {
        return this.f10031A;
    }

    @Deprecated
    /* JADX INFO: renamed from: K1 */
    public void m12825K1(float f10) {
        if (this.f10035C != f10) {
            this.f10035C = f10;
            setShapeAppearanceModel(m27673E().m27759w(f10));
        }
    }

    /* JADX INFO: renamed from: K2 */
    public void m12826K2(int i10) {
        m12823J2(this.f10072g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: L0 */
    public float m12827L0() {
        return this.f10048I0 ? m27678J() : this.f10035C;
    }

    @Deprecated
    /* JADX INFO: renamed from: L1 */
    public void m12828L1(int i10) {
        m12825K1(this.f10072g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: L2 */
    public void m12829L2(float f10) {
        C5156d c5156dM12890l1 = m12890l1();
        if (c5156dM12890l1 != null) {
            c5156dM12890l1.m24074l(f10);
            this.f10079n0.m6566f().setTextSize(f10);
            mo6575a();
        }
    }

    /* JADX INFO: renamed from: M0 */
    public float m12830M0() {
        return this.f10071f0;
    }

    /* JADX INFO: renamed from: M1 */
    public void m12831M1(float f10) {
        if (this.f10071f0 != f10) {
            this.f10071f0 = f10;
            invalidateSelf();
            m12923y1();
        }
    }

    /* JADX INFO: renamed from: M2 */
    public void m12832M2(float f10) {
        if (this.f10067b0 != f10) {
            this.f10067b0 = f10;
            invalidateSelf();
            m12923y1();
        }
    }

    /* JADX INFO: renamed from: N0 */
    public Drawable m12833N0() {
        Drawable drawable = this.f10047I;
        if (drawable != null) {
            return C10220a.m40954q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: N1 */
    public void m12834N1(int i10) {
        m12831M1(this.f10072g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: N2 */
    public void m12835N2(int i10) {
        m12832M2(this.f10072g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: O0 */
    public float m12836O0() {
        return this.f10050K;
    }

    /* JADX INFO: renamed from: O1 */
    public void m12837O1(Drawable drawable) {
        Drawable drawableM12833N0 = m12833N0();
        if (drawableM12833N0 != drawable) {
            float fM12900p0 = m12900p0();
            this.f10047I = drawable != null ? C10220a.m40955r(drawable).mutate() : null;
            float fM12900p1 = m12900p0();
            m12853T2(drawableM12833N0);
            if (m12847R2()) {
                m12894n0(this.f10047I);
            }
            invalidateSelf();
            if (fM12900p0 != fM12900p1) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: O2 */
    public void m12838O2(boolean z10) {
        if (this.f10036C0 != z10) {
            this.f10036C0 = z10;
            m12856U2();
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: P0 */
    public ColorStateList m12839P0() {
        return this.f10049J;
    }

    /* JADX INFO: renamed from: P1 */
    public void m12840P1(int i10) {
        m12837O1(C6936a.m29095b(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: P2 */
    public boolean m12841P2() {
        return this.f10044G0;
    }

    /* JADX INFO: renamed from: Q0 */
    public float m12842Q0() {
        return this.f10033B;
    }

    /* JADX INFO: renamed from: Q1 */
    public void m12843Q1(float f10) {
        if (this.f10050K != f10) {
            float fM12900p0 = m12900p0();
            this.f10050K = f10;
            float fM12900p1 = m12900p0();
            invalidateSelf();
            if (fM12900p0 != fM12900p1) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: Q2 */
    public final boolean m12844Q2() {
        return this.f10059T && this.f10060U != null && this.f10086u0;
    }

    /* JADX INFO: renamed from: R0 */
    public float m12845R0() {
        return this.f10064Y;
    }

    /* JADX INFO: renamed from: R1 */
    public void m12846R1(int i10) {
        m12843Q1(this.f10072g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: R2 */
    public final boolean m12847R2() {
        return this.f10045H && this.f10047I != null;
    }

    /* JADX INFO: renamed from: S0 */
    public ColorStateList m12848S0() {
        return this.f10037D;
    }

    /* JADX INFO: renamed from: S1 */
    public void m12849S1(ColorStateList colorStateList) {
        this.f10051L = true;
        if (this.f10049J != colorStateList) {
            this.f10049J = colorStateList;
            if (m12847R2()) {
                C10220a.m40952o(this.f10047I, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: S2 */
    public final boolean m12850S2() {
        return this.f10052M && this.f10053N != null;
    }

    /* JADX INFO: renamed from: T0 */
    public float m12851T0() {
        return this.f10039E;
    }

    /* JADX INFO: renamed from: T1 */
    public void m12852T1(int i10) {
        m12849S1(C6936a.m29094a(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: T2 */
    public final void m12853T2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX INFO: renamed from: U0 */
    public Drawable m12854U0() {
        Drawable drawable = this.f10053N;
        if (drawable != null) {
            return C10220a.m40954q(drawable);
        }
        return null;
    }

    /* JADX INFO: renamed from: U1 */
    public void m12855U1(int i10) {
        m12858V1(this.f10072g0.getResources().getBoolean(i10));
    }

    /* JADX INFO: renamed from: U2 */
    public final void m12856U2() {
        this.f10038D0 = this.f10036C0 ? C5873b.m26069a(this.f10041F) : null;
    }

    /* JADX INFO: renamed from: V0 */
    public CharSequence m12857V0() {
        return this.f10057R;
    }

    /* JADX INFO: renamed from: V1 */
    public void m12858V1(boolean z10) {
        if (this.f10045H != z10) {
            boolean zM12847R2 = m12847R2();
            this.f10045H = z10;
            boolean zM12847R3 = m12847R2();
            if (zM12847R2 != zM12847R3) {
                if (zM12847R3) {
                    m12894n0(this.f10047I);
                } else {
                    m12853T2(this.f10047I);
                }
                invalidateSelf();
                m12923y1();
            }
        }
    }

    @TargetApi(21)
    /* JADX INFO: renamed from: V2 */
    public final void m12859V2() {
        this.f10054O = new RippleDrawable(C5873b.m26069a(m12884i1()), this.f10053N, f10030K0);
    }

    /* JADX INFO: renamed from: W0 */
    public float m12860W0() {
        return this.f10070e0;
    }

    /* JADX INFO: renamed from: W1 */
    public void m12861W1(float f10) {
        if (this.f10033B != f10) {
            this.f10033B = f10;
            invalidateSelf();
            m12923y1();
        }
    }

    /* JADX INFO: renamed from: X0 */
    public float m12862X0() {
        return this.f10056Q;
    }

    /* JADX INFO: renamed from: X1 */
    public void m12863X1(int i10) {
        m12861W1(this.f10072g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: Y0 */
    public float m12864Y0() {
        return this.f10069d0;
    }

    /* JADX INFO: renamed from: Y1 */
    public void m12865Y1(float f10) {
        if (this.f10064Y != f10) {
            this.f10064Y = f10;
            invalidateSelf();
            m12923y1();
        }
    }

    @NonNull
    /* JADX INFO: renamed from: Z0 */
    public int[] m12866Z0() {
        return this.f10034B0;
    }

    /* JADX INFO: renamed from: Z1 */
    public void m12867Z1(int i10) {
        m12865Y1(this.f10072g0.getResources().getDimension(i10));
    }

    @Override // bd.C1198m.b
    /* JADX INFO: renamed from: a */
    public void mo6575a() {
        m12923y1();
        invalidateSelf();
    }

    /* JADX INFO: renamed from: a1 */
    public ColorStateList m12868a1() {
        return this.f10055P;
    }

    /* JADX INFO: renamed from: a2 */
    public void m12869a2(ColorStateList colorStateList) {
        if (this.f10037D != colorStateList) {
            this.f10037D = colorStateList;
            if (this.f10048I0) {
                m27706i0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: b1 */
    public void m12870b1(@NonNull RectF rectF) {
        m12908s0(getBounds(), rectF);
    }

    /* JADX INFO: renamed from: b2 */
    public void m12871b2(int i10) {
        m12869a2(C6936a.m29094a(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: c1 */
    public final float m12872c1() {
        Drawable drawable = this.f10086u0 ? this.f10060U : this.f10047I;
        float fCeil = this.f10050K;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(C1203r.m6597d(this.f10072g0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    /* JADX INFO: renamed from: c2 */
    public void m12873c2(float f10) {
        if (this.f10039E != f10) {
            this.f10039E = f10;
            this.f10073h0.setStrokeWidth(f10);
            if (this.f10048I0) {
                super.m27708j0(f10);
            }
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final float m12874d1() {
        Drawable drawable = this.f10086u0 ? this.f10060U : this.f10047I;
        float f10 = this.f10050K;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    /* JADX INFO: renamed from: d2 */
    public void m12875d2(int i10) {
        m12873c2(this.f10072g0.getResources().getDimension(i10));
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Canvas canvas2;
        int iM39941a;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.f10088w0;
        if (i10 < 255) {
            canvas2 = canvas;
            iM39941a = C9983a.m39941a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iM39941a = 0;
        }
        m12803D0(canvas2, bounds);
        m12794A0(canvas2, bounds);
        if (this.f10048I0) {
            super.draw(canvas2);
        }
        m12800C0(canvas2, bounds);
        m12809F0(canvas2, bounds);
        m12797B0(canvas2, bounds);
        m12925z0(canvas2, bounds);
        if (this.f10044G0) {
            m12815H0(canvas2, bounds);
        }
        m12806E0(canvas2, bounds);
        m12812G0(canvas2, bounds);
        if (this.f10088w0 < 255) {
            canvas2.restoreToCount(iM39941a);
        }
    }

    /* JADX INFO: renamed from: e1 */
    public TextUtils.TruncateAt m12876e1() {
        return this.f10042F0;
    }

    /* JADX INFO: renamed from: e2 */
    public final void m12877e2(ColorStateList colorStateList) {
        if (this.f10091z != colorStateList) {
            this.f10091z = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: f1 */
    public C7105h m12878f1() {
        return this.f10063X;
    }

    /* JADX INFO: renamed from: f2 */
    public void m12879f2(Drawable drawable) {
        Drawable drawableM12854U0 = m12854U0();
        if (drawableM12854U0 != drawable) {
            float fM12911t0 = m12911t0();
            this.f10053N = drawable != null ? C10220a.m40955r(drawable).mutate() : null;
            if (C5873b.f22947a) {
                m12859V2();
            }
            float fM12911t1 = m12911t0();
            m12853T2(drawableM12854U0);
            if (m12850S2()) {
                m12894n0(this.f10053N);
            }
            invalidateSelf();
            if (fM12911t0 != fM12911t1) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: g1 */
    public float m12880g1() {
        return this.f10066a0;
    }

    /* JADX INFO: renamed from: g2 */
    public void m12881g2(CharSequence charSequence) {
        if (this.f10057R != charSequence) {
            this.f10057R = C12408a.m47924c().m47929h(charSequence);
            invalidateSelf();
        }
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10088w0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f10089x0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.f10033B;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f10064Y + m12900p0() + this.f10067b0 + this.f10079n0.m6567g(m12888k1().toString()) + this.f10068c0 + m12911t0() + this.f10071f0), this.f10046H0);
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        Outline outline2;
        if (this.f10048I0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.f10035C);
        } else {
            outline.setRoundRect(bounds, this.f10035C);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    /* JADX INFO: renamed from: h1 */
    public float m12882h1() {
        return this.f10065Z;
    }

    /* JADX INFO: renamed from: h2 */
    public void m12883h2(float f10) {
        if (this.f10070e0 != f10) {
            this.f10070e0 = f10;
            invalidateSelf();
            if (m12850S2()) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: i1 */
    public ColorStateList m12884i1() {
        return this.f10041F;
    }

    /* JADX INFO: renamed from: i2 */
    public void m12885i2(int i10) {
        m12883h2(this.f10072g0.getResources().getDimension(i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (m12790u1(this.f10091z) || m12790u1(this.f10031A) || m12790u1(this.f10037D)) {
            return true;
        }
        return (this.f10036C0 && m12790u1(this.f10038D0)) || m12792w1(this.f10079n0.m6565e()) || m12920x0() || m12791v1(this.f10047I) || m12791v1(this.f10060U) || m12790u1(this.f10092z0);
    }

    /* JADX INFO: renamed from: j1 */
    public C7105h m12886j1() {
        return this.f10062W;
    }

    /* JADX INFO: renamed from: j2 */
    public void m12887j2(int i10) {
        m12879f2(C6936a.m29095b(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: k1 */
    public CharSequence m12888k1() {
        return this.f10043G;
    }

    /* JADX INFO: renamed from: k2 */
    public void m12889k2(float f10) {
        if (this.f10056Q != f10) {
            this.f10056Q = f10;
            invalidateSelf();
            if (m12850S2()) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: l1 */
    public C5156d m12890l1() {
        return this.f10079n0.m6565e();
    }

    /* JADX INFO: renamed from: l2 */
    public void m12891l2(int i10) {
        m12889k2(this.f10072g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: m1 */
    public float m12892m1() {
        return this.f10068c0;
    }

    /* JADX INFO: renamed from: m2 */
    public void m12893m2(float f10) {
        if (this.f10069d0 != f10) {
            this.f10069d0 = f10;
            invalidateSelf();
            if (m12850S2()) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m12894n0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        C10220a.m40950m(drawable, C10220a.m40943f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f10053N) {
            if (drawable.isStateful()) {
                drawable.setState(m12866Z0());
            }
            C10220a.m40952o(drawable, this.f10055P);
            return;
        }
        Drawable drawable2 = this.f10047I;
        if (drawable == drawable2 && this.f10051L) {
            C10220a.m40952o(drawable2, this.f10049J);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX INFO: renamed from: n1 */
    public float m12895n1() {
        return this.f10067b0;
    }

    /* JADX INFO: renamed from: n2 */
    public void m12896n2(int i10) {
        m12893m2(this.f10072g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: o0 */
    public final void m12897o0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (m12847R2() || m12844Q2()) {
            float f10 = this.f10064Y + this.f10065Z;
            float fM12874d1 = m12874d1();
            if (C10220a.m40943f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fM12874d1;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fM12874d1;
            }
            float fM12872c1 = m12872c1();
            float fExactCenterY = rect.exactCenterY() - (fM12872c1 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fM12872c1;
        }
    }

    /* JADX INFO: renamed from: o1 */
    public final ColorFilter m12898o1() {
        ColorFilter colorFilter = this.f10089x0;
        return colorFilter != null ? colorFilter : this.f10090y0;
    }

    /* JADX INFO: renamed from: o2 */
    public boolean m12899o2(@NonNull int[] iArr) {
        if (Arrays.equals(this.f10034B0, iArr)) {
            return false;
        }
        this.f10034B0 = iArr;
        if (m12850S2()) {
            return m12926z1(getState(), iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (m12847R2()) {
            zOnLayoutDirectionChanged |= C10220a.m40950m(this.f10047I, i10);
        }
        if (m12844Q2()) {
            zOnLayoutDirectionChanged |= C10220a.m40950m(this.f10060U, i10);
        }
        if (m12850S2()) {
            zOnLayoutDirectionChanged |= C10220a.m40950m(this.f10053N, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (m12847R2()) {
            zOnLevelChange |= this.f10047I.setLevel(i10);
        }
        if (m12844Q2()) {
            zOnLevelChange |= this.f10060U.setLevel(i10);
        }
        if (m12850S2()) {
            zOnLevelChange |= this.f10053N.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable, bd.C1198m.b
    public boolean onStateChange(@NonNull int[] iArr) {
        if (this.f10048I0) {
            super.onStateChange(iArr);
        }
        return m12926z1(iArr, m12866Z0());
    }

    /* JADX INFO: renamed from: p0 */
    public float m12900p0() {
        if (m12847R2() || m12844Q2()) {
            return this.f10065Z + m12874d1() + this.f10066a0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: p1 */
    public boolean m12901p1() {
        return this.f10036C0;
    }

    /* JADX INFO: renamed from: p2 */
    public void m12902p2(ColorStateList colorStateList) {
        if (this.f10055P != colorStateList) {
            this.f10055P = colorStateList;
            if (m12850S2()) {
                C10220a.m40952o(this.f10053N, colorStateList);
            }
            onStateChange(getState());
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m12903q0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.set(rect);
        if (m12850S2()) {
            float f10 = this.f10071f0 + this.f10070e0 + this.f10056Q + this.f10069d0 + this.f10068c0;
            if (C10220a.m40943f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    /* JADX INFO: renamed from: q2 */
    public void m12904q2(int i10) {
        m12902p2(C6936a.m29094a(this.f10072g0, i10));
    }

    /* JADX INFO: renamed from: r0 */
    public final void m12905r0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (m12850S2()) {
            float f10 = this.f10071f0 + this.f10070e0;
            if (C10220a.m40943f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f10056Q;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f10056Q;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.f10056Q;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    /* JADX INFO: renamed from: r1 */
    public boolean m12906r1() {
        return this.f10058S;
    }

    /* JADX INFO: renamed from: r2 */
    public void m12907r2(boolean z10) {
        if (this.f10052M != z10) {
            boolean zM12850S2 = m12850S2();
            this.f10052M = z10;
            boolean zM12850S3 = m12850S2();
            if (zM12850S2 != zM12850S3) {
                if (zM12850S3) {
                    m12894n0(this.f10053N);
                } else {
                    m12853T2(this.f10053N);
                }
                invalidateSelf();
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m12908s0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (m12850S2()) {
            float f10 = this.f10071f0 + this.f10070e0 + this.f10056Q + this.f10069d0 + this.f10068c0;
            if (C10220a.m40943f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: s1 */
    public boolean m12909s1() {
        return m12791v1(this.f10053N);
    }

    /* JADX INFO: renamed from: s2 */
    public void m12910s2(a aVar) {
        this.f10040E0 = new WeakReference<>(aVar);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f10088w0 != i10) {
            this.f10088w0 = i10;
            invalidateSelf();
        }
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f10089x0 != colorFilter) {
            this.f10089x0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.f10092z0 != colorStateList) {
            this.f10092z0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f10032A0 != mode) {
            this.f10032A0 = mode;
            this.f10090y0 = C12832c.m49123l(this, this.f10092z0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (m12847R2()) {
            visible |= this.f10047I.setVisible(z10, z11);
        }
        if (m12844Q2()) {
            visible |= this.f10060U.setVisible(z10, z11);
        }
        if (m12850S2()) {
            visible |= this.f10053N.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* JADX INFO: renamed from: t0 */
    public float m12911t0() {
        if (m12850S2()) {
            return this.f10069d0 + this.f10056Q + this.f10070e0;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: t1 */
    public boolean m12912t1() {
        return this.f10052M;
    }

    /* JADX INFO: renamed from: t2 */
    public void m12913t2(TextUtils.TruncateAt truncateAt) {
        this.f10042F0 = truncateAt;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m12914u0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (this.f10043G != null) {
            float fM12900p0 = this.f10064Y + m12900p0() + this.f10067b0;
            float fM12911t0 = this.f10071f0 + m12911t0() + this.f10068c0;
            if (C10220a.m40943f(this) == 0) {
                rectF.left = rect.left + fM12900p0;
                rectF.right = rect.right - fM12911t0;
            } else {
                rectF.left = rect.left + fM12911t0;
                rectF.right = rect.right - fM12900p0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    /* JADX INFO: renamed from: u2 */
    public void m12915u2(C7105h c7105h) {
        this.f10063X = c7105h;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final float m12916v0() {
        this.f10079n0.m6566f().getFontMetrics(this.f10075j0);
        Paint.FontMetrics fontMetrics = this.f10075j0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    /* JADX INFO: renamed from: v2 */
    public void m12917v2(int i10) {
        m12915u2(C7105h.m29619c(this.f10072g0, i10));
    }

    @NonNull
    /* JADX INFO: renamed from: w0 */
    public Paint.Align m12918w0(@NonNull Rect rect, @NonNull PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.f10043G != null) {
            float fM12900p0 = this.f10064Y + m12900p0() + this.f10067b0;
            if (C10220a.m40943f(this) == 0) {
                pointF.x = rect.left + fM12900p0;
            } else {
                pointF.x = rect.right - fM12900p0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - m12916v0();
        }
        return align;
    }

    /* JADX INFO: renamed from: w2 */
    public void m12919w2(float f10) {
        if (this.f10066a0 != f10) {
            float fM12900p0 = m12900p0();
            this.f10066a0 = f10;
            float fM12900p1 = m12900p0();
            invalidateSelf();
            if (fM12900p0 != fM12900p1) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final boolean m12920x0() {
        return this.f10059T && this.f10060U != null && this.f10058S;
    }

    /* JADX INFO: renamed from: x1 */
    public final void m12921x1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayM6584i = C1200o.m6584i(this.f10072g0, attributeSet, C6842k.f26915o0, i10, i11, new int[0]);
        this.f10048I0 = typedArrayM6584i.hasValue(C6842k.f26777Z0);
        m12877e2(C5155c.m24055a(this.f10072g0, typedArrayM6584i, C6842k.f26660M0));
        m12819I1(C5155c.m24055a(this.f10072g0, typedArrayM6584i, C6842k.f27014z0));
        m12861W1(typedArrayM6584i.getDimension(C6842k.f26615H0, 0.0f));
        if (typedArrayM6584i.hasValue(C6842k.f26552A0)) {
            m12825K1(typedArrayM6584i.getDimension(C6842k.f26552A0, 0.0f));
        }
        m12869a2(C5155c.m24055a(this.f10072g0, typedArrayM6584i, C6842k.f26642K0));
        m12873c2(typedArrayM6584i.getDimension(C6842k.f26651L0, 0.0f));
        m12799B2(C5155c.m24055a(this.f10072g0, typedArrayM6584i, C6842k.f26768Y0));
        m12814G2(typedArrayM6584i.getText(C6842k.f26960t0));
        C5156d c5156dM24060f = C5155c.m24060f(this.f10072g0, typedArrayM6584i, C6842k.f26924p0);
        c5156dM24060f.m24074l(typedArrayM6584i.getDimension(C6842k.f26933q0, c5156dM24060f.m24072j()));
        m12817H2(c5156dM24060f);
        int i12 = typedArrayM6584i.getInt(C6842k.f26942r0, 0);
        if (i12 == 1) {
            m12913t2(TextUtils.TruncateAt.START);
        } else if (i12 == 2) {
            m12913t2(TextUtils.TruncateAt.MIDDLE);
        } else if (i12 == 3) {
            m12913t2(TextUtils.TruncateAt.END);
        }
        m12858V1(typedArrayM6584i.getBoolean(C6842k.f26606G0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            m12858V1(typedArrayM6584i.getBoolean(C6842k.f26579D0, false));
        }
        m12837O1(C5155c.m24058d(this.f10072g0, typedArrayM6584i, C6842k.f26570C0));
        if (typedArrayM6584i.hasValue(C6842k.f26597F0)) {
            m12849S1(C5155c.m24055a(this.f10072g0, typedArrayM6584i, C6842k.f26597F0));
        }
        m12843Q1(typedArrayM6584i.getDimension(C6842k.f26588E0, -1.0f));
        m12907r2(typedArrayM6584i.getBoolean(C6842k.f26723T0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            m12907r2(typedArrayM6584i.getBoolean(C6842k.f26678O0, false));
        }
        m12879f2(C5155c.m24058d(this.f10072g0, typedArrayM6584i, C6842k.f26669N0));
        m12902p2(C5155c.m24055a(this.f10072g0, typedArrayM6584i, C6842k.f26714S0));
        m12889k2(typedArrayM6584i.getDimension(C6842k.f26696Q0, 0.0f));
        m12795A1(typedArrayM6584i.getBoolean(C6842k.f26969u0, false));
        m12816H1(typedArrayM6584i.getBoolean(C6842k.f27005y0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            m12816H1(typedArrayM6584i.getBoolean(C6842k.f26987w0, false));
        }
        m12801C1(C5155c.m24058d(this.f10072g0, typedArrayM6584i, C6842k.f26978v0));
        if (typedArrayM6584i.hasValue(C6842k.f26996x0)) {
            m12807E1(C5155c.m24055a(this.f10072g0, typedArrayM6584i, C6842k.f26996x0));
        }
        m12808E2(C7105h.m29618b(this.f10072g0, typedArrayM6584i, C6842k.f26787a1));
        m12915u2(C7105h.m29618b(this.f10072g0, typedArrayM6584i, C6842k.f26741V0));
        m12865Y1(typedArrayM6584i.getDimension(C6842k.f26633J0, 0.0f));
        m12924y2(typedArrayM6584i.getDimension(C6842k.f26759X0, 0.0f));
        m12919w2(typedArrayM6584i.getDimension(C6842k.f26750W0, 0.0f));
        m12832M2(typedArrayM6584i.getDimension(C6842k.f26807c1, 0.0f));
        m12823J2(typedArrayM6584i.getDimension(C6842k.f26797b1, 0.0f));
        m12893m2(typedArrayM6584i.getDimension(C6842k.f26705R0, 0.0f));
        m12883h2(typedArrayM6584i.getDimension(C6842k.f26687P0, 0.0f));
        m12831M1(typedArrayM6584i.getDimension(C6842k.f26561B0, 0.0f));
        m12796A2(typedArrayM6584i.getDimensionPixelSize(C6842k.f26951s0, Integer.MAX_VALUE));
        typedArrayM6584i.recycle();
    }

    /* JADX INFO: renamed from: x2 */
    public void m12922x2(int i10) {
        m12919w2(this.f10072g0.getResources().getDimension(i10));
    }

    /* JADX INFO: renamed from: y1 */
    public void m12923y1() {
        a aVar = this.f10040E0.get();
        if (aVar != null) {
            aVar.mo12765a();
        }
    }

    /* JADX INFO: renamed from: y2 */
    public void m12924y2(float f10) {
        if (this.f10065Z != f10) {
            float fM12900p0 = m12900p0();
            this.f10065Z = f10;
            float fM12900p1 = m12900p0();
            invalidateSelf();
            if (fM12900p0 != fM12900p1) {
                m12923y1();
            }
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m12925z0(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (m12844Q2()) {
            m12897o0(rect, this.f10076k0);
            RectF rectF = this.f10076k0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f10060U.setBounds(0, 0, (int) this.f10076k0.width(), (int) this.f10076k0.height());
            this.f10060U.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    /* JADX INFO: renamed from: z1 */
    public final boolean m12926z1(@NonNull int[] iArr, @NonNull int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f10091z;
        int iM27711l = m27711l(colorStateList != null ? colorStateList.getColorForState(iArr, this.f10080o0) : 0);
        boolean state = true;
        if (this.f10080o0 != iM27711l) {
            this.f10080o0 = iM27711l;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f10031A;
        int iM27711l2 = m27711l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f10081p0) : 0);
        if (this.f10081p0 != iM27711l2) {
            this.f10081p0 = iM27711l2;
            zOnStateChange = true;
        }
        int iM46593i = C12025a.m46593i(iM27711l, iM27711l2);
        if ((this.f10082q0 != iM46593i) | (m27724x() == null)) {
            this.f10082q0 = iM46593i;
            m27694a0(ColorStateList.valueOf(iM46593i));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.f10037D;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f10083r0) : 0;
        if (this.f10083r0 != colorForState) {
            this.f10083r0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.f10038D0 == null || !C5873b.m26070b(iArr)) ? 0 : this.f10038D0.getColorForState(iArr, this.f10084s0);
        if (this.f10084s0 != colorForState2) {
            this.f10084s0 = colorForState2;
            if (this.f10036C0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.f10079n0.m6565e() == null || this.f10079n0.m6565e().m24071i() == null) ? 0 : this.f10079n0.m6565e().m24071i().getColorForState(iArr, this.f10085t0);
        if (this.f10085t0 != colorForState3) {
            this.f10085t0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = m12789q1(getState(), R.attr.state_checked) && this.f10058S;
        if (this.f10086u0 == z11 || this.f10060U == null) {
            z10 = false;
        } else {
            float fM12900p0 = m12900p0();
            this.f10086u0 = z11;
            if (fM12900p0 != m12900p0()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f10092z0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f10087v0) : 0;
        if (this.f10087v0 != colorForState4) {
            this.f10087v0 = colorForState4;
            this.f10090y0 = C12832c.m49123l(this, this.f10092z0, this.f10032A0);
        } else {
            state = zOnStateChange;
        }
        if (m12791v1(this.f10047I)) {
            state |= this.f10047I.setState(iArr);
        }
        if (m12791v1(this.f10060U)) {
            state |= this.f10060U.setState(iArr);
        }
        if (m12791v1(this.f10053N)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f10053N.setState(iArr3);
        }
        if (C5873b.f22947a && m12791v1(this.f10054O)) {
            state |= this.f10054O.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            m12923y1();
        }
        return state;
    }

    /* JADX INFO: renamed from: z2 */
    public void m12927z2(int i10) {
        m12924y2(this.f10072g0.getResources().getDimension(i10));
    }
}
