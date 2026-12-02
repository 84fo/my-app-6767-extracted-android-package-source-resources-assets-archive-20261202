package bd;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.C0389k;
import androidx.core.view.C0400o0;
import p129fd.C5153a;
import p129fd.C5156d;
import p129fd.C5160h;
import p245kc.C7098a;
import p435s2.C10875a;
import p520w2.C12414g;
import p549x2.C12778g;
import vc.C12025a;

/* JADX INFO: renamed from: bd.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C1186a {

    /* JADX INFO: renamed from: t0 */
    public static final boolean f4900t0 = false;

    /* JADX INFO: renamed from: u0 */
    @NonNull
    public static final Paint f4901u0 = null;

    /* JADX INFO: renamed from: A */
    public Typeface f4902A;

    /* JADX INFO: renamed from: B */
    public Typeface f4903B;

    /* JADX INFO: renamed from: C */
    public Typeface f4904C;

    /* JADX INFO: renamed from: D */
    public C5153a f4905D;

    /* JADX INFO: renamed from: E */
    public C5153a f4906E;

    /* JADX INFO: renamed from: G */
    public CharSequence f4908G;

    /* JADX INFO: renamed from: H */
    public CharSequence f4909H;

    /* JADX INFO: renamed from: I */
    public boolean f4910I;

    /* JADX INFO: renamed from: K */
    public boolean f4912K;

    /* JADX INFO: renamed from: L */
    public Bitmap f4913L;

    /* JADX INFO: renamed from: M */
    public Paint f4914M;

    /* JADX INFO: renamed from: N */
    public float f4915N;

    /* JADX INFO: renamed from: O */
    public float f4916O;

    /* JADX INFO: renamed from: P */
    public float f4917P;

    /* JADX INFO: renamed from: Q */
    public float f4918Q;

    /* JADX INFO: renamed from: R */
    public float f4919R;

    /* JADX INFO: renamed from: S */
    public int f4920S;

    /* JADX INFO: renamed from: T */
    public int[] f4921T;

    /* JADX INFO: renamed from: U */
    public boolean f4922U;

    /* JADX INFO: renamed from: V */
    @NonNull
    public final TextPaint f4923V;

    /* JADX INFO: renamed from: W */
    @NonNull
    public final TextPaint f4924W;

    /* JADX INFO: renamed from: X */
    public TimeInterpolator f4925X;

    /* JADX INFO: renamed from: Y */
    public TimeInterpolator f4926Y;

    /* JADX INFO: renamed from: Z */
    public float f4927Z;

    /* JADX INFO: renamed from: a */
    public final View f4928a;

    /* JADX INFO: renamed from: a0 */
    public float f4929a0;

    /* JADX INFO: renamed from: b */
    public float f4930b;

    /* JADX INFO: renamed from: b0 */
    public float f4931b0;

    /* JADX INFO: renamed from: c */
    public boolean f4932c;

    /* JADX INFO: renamed from: c0 */
    public ColorStateList f4933c0;

    /* JADX INFO: renamed from: d */
    public float f4934d;

    /* JADX INFO: renamed from: d0 */
    public float f4935d0;

    /* JADX INFO: renamed from: e */
    public float f4936e;

    /* JADX INFO: renamed from: e0 */
    public float f4937e0;

    /* JADX INFO: renamed from: f */
    public int f4938f;

    /* JADX INFO: renamed from: f0 */
    public float f4939f0;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final Rect f4940g;

    /* JADX INFO: renamed from: g0 */
    public ColorStateList f4941g0;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final Rect f4942h;

    /* JADX INFO: renamed from: h0 */
    public float f4943h0;

    /* JADX INFO: renamed from: i */
    @NonNull
    public final RectF f4944i;

    /* JADX INFO: renamed from: i0 */
    public float f4945i0;

    /* JADX INFO: renamed from: j0 */
    public float f4947j0;

    /* JADX INFO: renamed from: k0 */
    public StaticLayout f4949k0;

    /* JADX INFO: renamed from: l0 */
    public float f4951l0;

    /* JADX INFO: renamed from: m0 */
    public float f4953m0;

    /* JADX INFO: renamed from: n */
    public ColorStateList f4954n;

    /* JADX INFO: renamed from: n0 */
    public float f4955n0;

    /* JADX INFO: renamed from: o */
    public ColorStateList f4956o;

    /* JADX INFO: renamed from: o0 */
    public CharSequence f4957o0;

    /* JADX INFO: renamed from: p */
    public int f4958p;

    /* JADX INFO: renamed from: q */
    public float f4960q;

    /* JADX INFO: renamed from: r */
    public float f4962r;

    /* JADX INFO: renamed from: s */
    public float f4964s;

    /* JADX INFO: renamed from: t */
    public float f4966t;

    /* JADX INFO: renamed from: u */
    public float f4967u;

    /* JADX INFO: renamed from: v */
    public float f4968v;

    /* JADX INFO: renamed from: w */
    public Typeface f4969w;

    /* JADX INFO: renamed from: x */
    public Typeface f4970x;

    /* JADX INFO: renamed from: y */
    public Typeface f4971y;

    /* JADX INFO: renamed from: z */
    public Typeface f4972z;

    /* JADX INFO: renamed from: j */
    public int f4946j = 16;

    /* JADX INFO: renamed from: k */
    public int f4948k = 16;

    /* JADX INFO: renamed from: l */
    public float f4950l = 15.0f;

    /* JADX INFO: renamed from: m */
    public float f4952m = 15.0f;

    /* JADX INFO: renamed from: F */
    public TextUtils.TruncateAt f4907F = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: J */
    public boolean f4911J = true;

    /* JADX INFO: renamed from: p0 */
    public int f4959p0 = 1;

    /* JADX INFO: renamed from: q0 */
    public float f4961q0 = 0.0f;

    /* JADX INFO: renamed from: r0 */
    public float f4963r0 = 1.0f;

    /* JADX INFO: renamed from: s0 */
    public int f4965s0 = C1196k.f4993n;

    /* JADX INFO: renamed from: bd.a$a */
    public class a implements C5153a.a {
        public a() {
        }

        @Override // p129fd.C5153a.a
        /* JADX INFO: renamed from: a */
        public void mo6533a(Typeface typeface) {
            C1186a.this.m6491T(typeface);
        }
    }

    public C1186a(View view) {
        this.f4928a = view;
        TextPaint textPaint = new TextPaint(129);
        this.f4923V = textPaint;
        this.f4924W = new TextPaint(textPaint);
        this.f4942h = new Rect();
        this.f4940g = new Rect();
        this.f4944i = new RectF();
        this.f4936e = m6505e();
        m6480H(view.getContext().getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: C */
    public static boolean m6471C(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: G */
    public static float m6472G(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return C7098a.m29605a(f10, f11, f12);
    }

    /* JADX INFO: renamed from: L */
    public static boolean m6473L(@NonNull Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    /* JADX INFO: renamed from: a */
    public static int m6474a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    /* JADX INFO: renamed from: A */
    public final void m6475A(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f4950l);
        textPaint.setTypeface(this.f4972z);
        textPaint.setLetterSpacing(this.f4945i0);
    }

    /* JADX INFO: renamed from: B */
    public final void m6476B(float f10) {
        if (this.f4932c) {
            this.f4944i.set(f10 < this.f4936e ? this.f4940g : this.f4942h);
            return;
        }
        this.f4944i.left = m6472G(this.f4940g.left, this.f4942h.left, f10, this.f4925X);
        this.f4944i.top = m6472G(this.f4960q, this.f4962r, f10, this.f4925X);
        this.f4944i.right = m6472G(this.f4940g.right, this.f4942h.right, f10, this.f4925X);
        this.f4944i.bottom = m6472G(this.f4940g.bottom, this.f4942h.bottom, f10, this.f4925X);
    }

    /* JADX INFO: renamed from: D */
    public final boolean m6477D() {
        return C0400o0.m2308z(this.f4928a) == 1;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m6478E() {
        ColorStateList colorStateList = this.f4956o;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f4954n;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    /* JADX INFO: renamed from: F */
    public final boolean m6479F(@NonNull CharSequence charSequence, boolean z10) {
        return (z10 ? C12414g.f45660d : C12414g.f45659c).isRtl(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: H */
    public void m6480H(@NonNull Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f4971y;
            if (typeface != null) {
                this.f4970x = C5160h.m24084b(configuration, typeface);
            }
            Typeface typeface2 = this.f4903B;
            if (typeface2 != null) {
                this.f4902A = C5160h.m24084b(configuration, typeface2);
            }
            Typeface typeface3 = this.f4970x;
            if (typeface3 == null) {
                typeface3 = this.f4971y;
            }
            this.f4969w = typeface3;
            Typeface typeface4 = this.f4902A;
            if (typeface4 == null) {
                typeface4 = this.f4903B;
            }
            this.f4972z = typeface4;
            m6483K(true);
        }
    }

    /* JADX INFO: renamed from: I */
    public final float m6481I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: J */
    public void m6482J() {
        m6483K(false);
    }

    /* JADX INFO: renamed from: K */
    public void m6483K(boolean z10) {
        if ((this.f4928a.getHeight() <= 0 || this.f4928a.getWidth() <= 0) && !z10) {
            return;
        }
        m6499b(z10);
        m6501c();
    }

    /* JADX INFO: renamed from: M */
    public void m6484M(ColorStateList colorStateList) {
        if (this.f4956o == colorStateList && this.f4954n == colorStateList) {
            return;
        }
        this.f4956o = colorStateList;
        this.f4954n = colorStateList;
        m6482J();
    }

    /* JADX INFO: renamed from: N */
    public void m6485N(int i10, int i11, int i12, int i13) {
        if (m6473L(this.f4942h, i10, i11, i12, i13)) {
            return;
        }
        this.f4942h.set(i10, i11, i12, i13);
        this.f4922U = true;
    }

    /* JADX INFO: renamed from: O */
    public void m6486O(@NonNull Rect rect) {
        m6485N(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: P */
    public void m6487P(int i10) {
        C5156d c5156d = new C5156d(this.f4928a.getContext(), i10);
        if (c5156d.m24071i() != null) {
            this.f4956o = c5156d.m24071i();
        }
        if (c5156d.m24072j() != 0.0f) {
            this.f4952m = c5156d.m24072j();
        }
        ColorStateList colorStateList = c5156d.f20455c;
        if (colorStateList != null) {
            this.f4933c0 = colorStateList;
        }
        this.f4929a0 = c5156d.f20460h;
        this.f4931b0 = c5156d.f20461i;
        this.f4927Z = c5156d.f20462j;
        this.f4943h0 = c5156d.f20464l;
        C5153a c5153a = this.f4906E;
        if (c5153a != null) {
            c5153a.m24047c();
        }
        this.f4906E = new C5153a(new a(), c5156d.m24067e());
        c5156d.m24070h(this.f4928a.getContext(), this.f4906E);
        m6482J();
    }

    /* JADX INFO: renamed from: Q */
    public final void m6488Q(float f10) {
        this.f4953m0 = f10;
        C0400o0.m2265d0(this.f4928a);
    }

    /* JADX INFO: renamed from: R */
    public void m6489R(ColorStateList colorStateList) {
        if (this.f4956o != colorStateList) {
            this.f4956o = colorStateList;
            m6482J();
        }
    }

    /* JADX INFO: renamed from: S */
    public void m6490S(int i10) {
        if (this.f4948k != i10) {
            this.f4948k = i10;
            m6482J();
        }
    }

    /* JADX INFO: renamed from: T */
    public void m6491T(Typeface typeface) {
        if (m6492U(typeface)) {
            m6482J();
        }
    }

    /* JADX INFO: renamed from: U */
    public final boolean m6492U(Typeface typeface) {
        C5153a c5153a = this.f4906E;
        if (c5153a != null) {
            c5153a.m24047c();
        }
        if (this.f4971y == typeface) {
            return false;
        }
        this.f4971y = typeface;
        Typeface typefaceM24084b = C5160h.m24084b(this.f4928a.getContext().getResources().getConfiguration(), typeface);
        this.f4970x = typefaceM24084b;
        if (typefaceM24084b == null) {
            typefaceM24084b = this.f4971y;
        }
        this.f4969w = typefaceM24084b;
        return true;
    }

    /* JADX INFO: renamed from: V */
    public void m6493V(int i10, int i11, int i12, int i13) {
        if (m6473L(this.f4940g, i10, i11, i12, i13)) {
            return;
        }
        this.f4940g.set(i10, i11, i12, i13);
        this.f4922U = true;
    }

    /* JADX INFO: renamed from: W */
    public void m6494W(@NonNull Rect rect) {
        m6493V(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: X */
    public void m6495X(float f10) {
        if (this.f4945i0 != f10) {
            this.f4945i0 = f10;
            m6482J();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m6496Y(float f10) {
        this.f4955n0 = f10;
        C0400o0.m2265d0(this.f4928a);
    }

    /* JADX INFO: renamed from: Z */
    public void m6497Z(int i10) {
        if (this.f4946j != i10) {
            this.f4946j = i10;
            m6482J();
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m6498a0(float f10) {
        if (this.f4950l != f10) {
            this.f4950l = f10;
            m6482J();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6499b(boolean z10) {
        StaticLayout staticLayout;
        m6513i(1.0f, z10);
        CharSequence charSequence = this.f4909H;
        if (charSequence != null && (staticLayout = this.f4949k0) != null) {
            this.f4957o0 = TextUtils.ellipsize(charSequence, this.f4923V, staticLayout.getWidth(), this.f4907F);
        }
        CharSequence charSequence2 = this.f4957o0;
        float fM6481I = 0.0f;
        if (charSequence2 != null) {
            this.f4951l0 = m6481I(this.f4923V, charSequence2);
        } else {
            this.f4951l0 = 0.0f;
        }
        int iM2173b = C0389k.m2173b(this.f4948k, this.f4910I ? 1 : 0);
        int i10 = iM2173b & 112;
        if (i10 == 48) {
            this.f4962r = this.f4942h.top;
        } else if (i10 != 80) {
            this.f4962r = this.f4942h.centerY() - ((this.f4923V.descent() - this.f4923V.ascent()) / 2.0f);
        } else {
            this.f4962r = this.f4942h.bottom + this.f4923V.ascent();
        }
        int i11 = iM2173b & 8388615;
        if (i11 == 1) {
            this.f4966t = this.f4942h.centerX() - (this.f4951l0 / 2.0f);
        } else if (i11 != 5) {
            this.f4966t = this.f4942h.left;
        } else {
            this.f4966t = this.f4942h.right - this.f4951l0;
        }
        m6513i(0.0f, z10);
        StaticLayout staticLayout2 = this.f4949k0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f4949k0;
        if (staticLayout3 == null || this.f4959p0 <= 1) {
            CharSequence charSequence3 = this.f4909H;
            if (charSequence3 != null) {
                fM6481I = m6481I(this.f4923V, charSequence3);
            }
        } else {
            fM6481I = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f4949k0;
        this.f4958p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int iM2173b2 = C0389k.m2173b(this.f4946j, this.f4910I ? 1 : 0);
        int i12 = iM2173b2 & 112;
        if (i12 == 48) {
            this.f4960q = this.f4940g.top;
        } else if (i12 != 80) {
            this.f4960q = this.f4940g.centerY() - (height / 2.0f);
        } else {
            this.f4960q = (this.f4940g.bottom - height) + this.f4923V.descent();
        }
        int i13 = iM2173b2 & 8388615;
        if (i13 == 1) {
            this.f4964s = this.f4940g.centerX() - (fM6481I / 2.0f);
        } else if (i13 != 5) {
            this.f4964s = this.f4940g.left;
        } else {
            this.f4964s = this.f4940g.right - fM6481I;
        }
        m6515j();
        m6504d0(this.f4930b);
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m6500b0(Typeface typeface) {
        C5153a c5153a = this.f4905D;
        if (c5153a != null) {
            c5153a.m24047c();
        }
        if (this.f4903B == typeface) {
            return false;
        }
        this.f4903B = typeface;
        Typeface typefaceM24084b = C5160h.m24084b(this.f4928a.getContext().getResources().getConfiguration(), typeface);
        this.f4902A = typefaceM24084b;
        if (typefaceM24084b == null) {
            typefaceM24084b = this.f4903B;
        }
        this.f4972z = typefaceM24084b;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m6501c() {
        m6509g(this.f4930b);
    }

    /* JADX INFO: renamed from: c0 */
    public void m6502c0(float f10) {
        float fM42896b = C10875a.m42896b(f10, 0.0f, 1.0f);
        if (fM42896b != this.f4930b) {
            this.f4930b = fM42896b;
            m6501c();
        }
    }

    /* JADX INFO: renamed from: d */
    public final float m6503d(float f10) {
        float f11 = this.f4936e;
        return f10 <= f11 ? C7098a.m29606b(1.0f, 0.0f, this.f4934d, f11, f10) : C7098a.m29606b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m6504d0(float f10) {
        m6511h(f10);
        boolean z10 = f4900t0 && this.f4915N != 1.0f;
        this.f4912K = z10;
        if (z10) {
            m6520n();
        }
        C0400o0.m2265d0(this.f4928a);
    }

    /* JADX INFO: renamed from: e */
    public final float m6505e() {
        float f10 = this.f4934d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    /* JADX INFO: renamed from: e0 */
    public void m6506e0(TimeInterpolator timeInterpolator) {
        this.f4925X = timeInterpolator;
        m6482J();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6507f(@NonNull CharSequence charSequence) {
        boolean zM6477D = m6477D();
        return this.f4911J ? m6479F(charSequence, zM6477D) : zM6477D;
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m6508f0(int[] iArr) {
        this.f4921T = iArr;
        if (!m6478E()) {
            return false;
        }
        m6482J();
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m6509g(float f10) {
        float f11;
        m6476B(f10);
        if (!this.f4932c) {
            this.f4967u = m6472G(this.f4964s, this.f4966t, f10, this.f4925X);
            this.f4968v = m6472G(this.f4960q, this.f4962r, f10, this.f4925X);
            m6504d0(f10);
            f11 = f10;
        } else if (f10 < this.f4936e) {
            this.f4967u = this.f4964s;
            this.f4968v = this.f4960q;
            m6504d0(0.0f);
            f11 = 0.0f;
        } else {
            this.f4967u = this.f4966t;
            this.f4968v = this.f4962r - Math.max(0, this.f4938f);
            m6504d0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = C7098a.f27838b;
        m6488Q(1.0f - m6472G(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        m6496Y(m6472G(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f4956o != this.f4954n) {
            this.f4923V.setColor(m6474a(m6528v(), m6526t(), f11));
        } else {
            this.f4923V.setColor(m6526t());
        }
        int i10 = Build.VERSION.SDK_INT;
        float f12 = this.f4943h0;
        float f13 = this.f4945i0;
        if (f12 != f13) {
            this.f4923V.setLetterSpacing(m6472G(f13, f12, f10, timeInterpolator));
        } else {
            this.f4923V.setLetterSpacing(f12);
        }
        this.f4917P = m6472G(this.f4935d0, this.f4927Z, f10, null);
        this.f4918Q = m6472G(this.f4937e0, this.f4929a0, f10, null);
        this.f4919R = m6472G(this.f4939f0, this.f4931b0, f10, null);
        int iM6474a = m6474a(m6527u(this.f4941g0), m6527u(this.f4933c0), f10);
        this.f4920S = iM6474a;
        this.f4923V.setShadowLayer(this.f4917P, this.f4918Q, this.f4919R, iM6474a);
        if (this.f4932c) {
            this.f4923V.setAlpha((int) (m6503d(f10) * this.f4923V.getAlpha()));
            if (i10 >= 31) {
                TextPaint textPaint = this.f4923V;
                textPaint.setShadowLayer(this.f4917P, this.f4918Q, this.f4919R, C12025a.m46585a(this.f4920S, textPaint.getAlpha()));
            }
        }
        C0400o0.m2265d0(this.f4928a);
    }

    /* JADX INFO: renamed from: g0 */
    public void m6510g0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f4908G, charSequence)) {
            this.f4908G = charSequence;
            this.f4909H = null;
            m6515j();
            m6482J();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m6511h(float f10) {
        m6513i(f10, false);
    }

    /* JADX INFO: renamed from: h0 */
    public void m6512h0(TimeInterpolator timeInterpolator) {
        this.f4926Y = timeInterpolator;
        m6482J();
    }

    /* JADX INFO: renamed from: i */
    public final void m6513i(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        if (this.f4908G == null) {
            return;
        }
        float fWidth = this.f4942h.width();
        float fWidth2 = this.f4940g.width();
        if (m6471C(f10, 1.0f)) {
            f11 = this.f4952m;
            f12 = this.f4943h0;
            this.f4915N = 1.0f;
            typeface = this.f4969w;
        } else {
            float f13 = this.f4950l;
            float f14 = this.f4945i0;
            Typeface typeface2 = this.f4972z;
            if (m6471C(f10, 0.0f)) {
                this.f4915N = 1.0f;
            } else {
                this.f4915N = m6472G(this.f4950l, this.f4952m, f10, this.f4926Y) / this.f4950l;
            }
            float f15 = this.f4952m / this.f4950l;
            fWidth = (z10 || this.f4932c || fWidth2 * f15 <= fWidth) ? fWidth2 : Math.min(fWidth / f15, fWidth2);
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        boolean z11 = false;
        if (fWidth > 0.0f) {
            boolean z12 = this.f4916O != f11;
            boolean z13 = this.f4947j0 != f12;
            boolean z14 = this.f4904C != typeface;
            StaticLayout staticLayout = this.f4949k0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.f4922U;
            this.f4916O = f11;
            this.f4947j0 = f12;
            this.f4904C = typeface;
            this.f4922U = false;
            this.f4923V.setLinearText(this.f4915N != 1.0f);
            z11 = z15;
        }
        if (this.f4909H == null || z11) {
            this.f4923V.setTextSize(this.f4916O);
            this.f4923V.setTypeface(this.f4904C);
            this.f4923V.setLetterSpacing(this.f4947j0);
            this.f4910I = m6507f(this.f4908G);
            StaticLayout staticLayoutM6517k = m6517k(m6516j0() ? this.f4959p0 : 1, fWidth, this.f4910I);
            this.f4949k0 = staticLayoutM6517k;
            this.f4909H = staticLayoutM6517k.getText();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public void m6514i0(Typeface typeface) {
        boolean zM6492U = m6492U(typeface);
        boolean zM6500b0 = m6500b0(typeface);
        if (zM6492U || zM6500b0) {
            m6482J();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m6515j() {
        Bitmap bitmap = this.f4913L;
        if (bitmap != null) {
            bitmap.recycle();
            this.f4913L = null;
        }
    }

    /* JADX INFO: renamed from: j0 */
    public final boolean m6516j0() {
        if (this.f4959p0 > 1) {
            return (!this.f4910I || this.f4932c) && !this.f4912K;
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final StaticLayout m6517k(int i10, float f10, boolean z10) {
        return (StaticLayout) C12778g.m48587g(C1196k.m6551b(this.f4908G, this.f4923V, (int) f10).m6554d(this.f4907F).m6557g(z10).m6553c(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : m6531y()).m6556f(false).m6559i(i10).m6558h(this.f4961q0, this.f4963r0).m6555e(this.f4965s0).m6560j(null).m6552a());
    }

    /* JADX INFO: renamed from: l */
    public void m6518l(@NonNull Canvas canvas) {
        int iSave = canvas.save();
        if (this.f4909H == null || this.f4944i.width() <= 0.0f || this.f4944i.height() <= 0.0f) {
            return;
        }
        this.f4923V.setTextSize(this.f4916O);
        float f10 = this.f4967u;
        float f11 = this.f4968v;
        boolean z10 = this.f4912K && this.f4913L != null;
        float f12 = this.f4915N;
        if (f12 != 1.0f && !this.f4932c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (z10) {
            canvas.drawBitmap(this.f4913L, f10, f11, this.f4914M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!m6516j0() || (this.f4932c && this.f4930b <= this.f4936e)) {
            canvas.translate(f10, f11);
            this.f4949k0.draw(canvas);
        } else {
            m6519m(canvas, this.f4967u - this.f4949k0.getLineStart(0), f11);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: m */
    public final void m6519m(@NonNull Canvas canvas, float f10, float f11) {
        int alpha = this.f4923V.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f4932c) {
            this.f4923V.setAlpha((int) (this.f4955n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f4923V;
                textPaint.setShadowLayer(this.f4917P, this.f4918Q, this.f4919R, C12025a.m46585a(this.f4920S, textPaint.getAlpha()));
            }
            this.f4949k0.draw(canvas);
        }
        if (!this.f4932c) {
            this.f4923V.setAlpha((int) (this.f4953m0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.f4923V;
            textPaint2.setShadowLayer(this.f4917P, this.f4918Q, this.f4919R, C12025a.m46585a(this.f4920S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f4949k0.getLineBaseline(0);
        CharSequence charSequence = this.f4957o0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.f4923V);
        if (i10 >= 31) {
            this.f4923V.setShadowLayer(this.f4917P, this.f4918Q, this.f4919R, this.f4920S);
        }
        if (this.f4932c) {
            return;
        }
        String strTrim = this.f4957o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f4923V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f4949k0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.f4923V);
    }

    /* JADX INFO: renamed from: n */
    public final void m6520n() {
        if (this.f4913L != null || this.f4940g.isEmpty() || TextUtils.isEmpty(this.f4909H)) {
            return;
        }
        m6509g(0.0f);
        int width = this.f4949k0.getWidth();
        int height = this.f4949k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.f4913L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f4949k0.draw(new Canvas(this.f4913L));
        if (this.f4914M == null) {
            this.f4914M = new Paint(3);
        }
    }

    /* JADX INFO: renamed from: o */
    public void m6521o(@NonNull RectF rectF, int i10, int i11) {
        this.f4910I = m6507f(this.f4908G);
        rectF.left = Math.max(m6524r(i10, i11), this.f4942h.left);
        rectF.top = this.f4942h.top;
        rectF.right = Math.min(m6525s(rectF, i10, i11), this.f4942h.right);
        rectF.bottom = this.f4942h.top + m6523q();
    }

    /* JADX INFO: renamed from: p */
    public ColorStateList m6522p() {
        return this.f4956o;
    }

    /* JADX INFO: renamed from: q */
    public float m6523q() {
        m6532z(this.f4924W);
        return -this.f4924W.ascent();
    }

    /* JADX INFO: renamed from: r */
    public final float m6524r(int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) - (this.f4951l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.f4910I ? this.f4942h.left : this.f4942h.right - this.f4951l0;
        }
        return this.f4910I ? this.f4942h.right - this.f4951l0 : this.f4942h.left;
    }

    /* JADX INFO: renamed from: s */
    public final float m6525s(@NonNull RectF rectF, int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) + (this.f4951l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.f4910I ? rectF.left + this.f4951l0 : this.f4942h.right;
        }
        return this.f4910I ? this.f4942h.right : rectF.left + this.f4951l0;
    }

    /* JADX INFO: renamed from: t */
    public int m6526t() {
        return m6527u(this.f4956o);
    }

    /* JADX INFO: renamed from: u */
    public final int m6527u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f4921T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: v */
    public final int m6528v() {
        return m6527u(this.f4954n);
    }

    /* JADX INFO: renamed from: w */
    public float m6529w() {
        m6475A(this.f4924W);
        return -this.f4924W.ascent();
    }

    /* JADX INFO: renamed from: x */
    public float m6530x() {
        return this.f4930b;
    }

    /* JADX INFO: renamed from: y */
    public final Layout.Alignment m6531y() {
        int iM2173b = C0389k.m2173b(this.f4946j, this.f4910I ? 1 : 0) & 7;
        if (iM2173b == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (iM2173b != 5) {
            return this.f4910I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.f4910I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    /* JADX INFO: renamed from: z */
    public final void m6532z(@NonNull TextPaint textPaint) {
        textPaint.setTextSize(this.f4952m);
        textPaint.setTypeface(this.f4969w);
        textPaint.setLetterSpacing(this.f4943h0);
    }
}
