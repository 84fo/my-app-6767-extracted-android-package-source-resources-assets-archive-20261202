package p332oc;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import bd.C1203r;
import com.google.android.material.button.MaterialButton;
import gd.C5872a;
import gd.C5873b;
import id.C6502g;
import id.C6506k;
import id.InterfaceC6509n;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6842k;
import p374q2.C10220a;
import vc.C12025a;

/* JADX INFO: renamed from: oc.a */
/* JADX INFO: loaded from: classes2.dex */
public class C9635a {

    /* JADX INFO: renamed from: u */
    public static final boolean f36237u = true;

    /* JADX INFO: renamed from: v */
    public static final boolean f36238v = false;

    /* JADX INFO: renamed from: a */
    public final MaterialButton f36239a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public C6506k f36240b;

    /* JADX INFO: renamed from: c */
    public int f36241c;

    /* JADX INFO: renamed from: d */
    public int f36242d;

    /* JADX INFO: renamed from: e */
    public int f36243e;

    /* JADX INFO: renamed from: f */
    public int f36244f;

    /* JADX INFO: renamed from: g */
    public int f36245g;

    /* JADX INFO: renamed from: h */
    public int f36246h;

    /* JADX INFO: renamed from: i */
    public PorterDuff.Mode f36247i;

    /* JADX INFO: renamed from: j */
    public ColorStateList f36248j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f36249k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f36250l;

    /* JADX INFO: renamed from: m */
    public Drawable f36251m;

    /* JADX INFO: renamed from: q */
    public boolean f36255q;

    /* JADX INFO: renamed from: s */
    public LayerDrawable f36257s;

    /* JADX INFO: renamed from: t */
    public int f36258t;

    /* JADX INFO: renamed from: n */
    public boolean f36252n = false;

    /* JADX INFO: renamed from: o */
    public boolean f36253o = false;

    /* JADX INFO: renamed from: p */
    public boolean f36254p = false;

    /* JADX INFO: renamed from: r */
    public boolean f36256r = true;

    public C9635a(MaterialButton materialButton, @NonNull C6506k c6506k) {
        this.f36239a = materialButton;
        this.f36240b = c6506k;
    }

    /* JADX INFO: renamed from: A */
    public void m38568A(boolean z10) {
        this.f36252n = z10;
        m38577J();
    }

    /* JADX INFO: renamed from: B */
    public void m38569B(ColorStateList colorStateList) {
        if (this.f36249k != colorStateList) {
            this.f36249k = colorStateList;
            m38577J();
        }
    }

    /* JADX INFO: renamed from: C */
    public void m38570C(int i10) {
        if (this.f36246h != i10) {
            this.f36246h = i10;
            m38577J();
        }
    }

    /* JADX INFO: renamed from: D */
    public void m38571D(ColorStateList colorStateList) {
        if (this.f36248j != colorStateList) {
            this.f36248j = colorStateList;
            if (m38584f() != null) {
                C10220a.m40952o(m38584f(), this.f36248j);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public void m38572E(PorterDuff.Mode mode) {
        if (this.f36247i != mode) {
            this.f36247i = mode;
            if (m38584f() == null || this.f36247i == null) {
                return;
            }
            C10220a.m40953p(m38584f(), this.f36247i);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m38573F(boolean z10) {
        this.f36256r = z10;
    }

    /* JADX INFO: renamed from: G */
    public final void m38574G(int i10, int i11) {
        int iM2229E = C0400o0.m2229E(this.f36239a);
        int paddingTop = this.f36239a.getPaddingTop();
        int iM2227D = C0400o0.m2227D(this.f36239a);
        int paddingBottom = this.f36239a.getPaddingBottom();
        int i12 = this.f36243e;
        int i13 = this.f36244f;
        this.f36244f = i11;
        this.f36243e = i10;
        if (!this.f36253o) {
            m38575H();
        }
        C0400o0.m2224B0(this.f36239a, iM2229E, (paddingTop + i10) - i12, iM2227D, (paddingBottom + i11) - i13);
    }

    /* JADX INFO: renamed from: H */
    public final void m38575H() {
        this.f36239a.setInternalBackground(m38579a());
        C6502g c6502gM38584f = m38584f();
        if (c6502gM38584f != null) {
            c6502gM38584f.m27693Z(this.f36258t);
            c6502gM38584f.setState(this.f36239a.getDrawableState());
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m38576I(@NonNull C6506k c6506k) {
        if (f36238v && !this.f36253o) {
            int iM2229E = C0400o0.m2229E(this.f36239a);
            int paddingTop = this.f36239a.getPaddingTop();
            int iM2227D = C0400o0.m2227D(this.f36239a);
            int paddingBottom = this.f36239a.getPaddingBottom();
            m38575H();
            C0400o0.m2224B0(this.f36239a, iM2229E, paddingTop, iM2227D, paddingBottom);
            return;
        }
        if (m38584f() != null) {
            m38584f().setShapeAppearanceModel(c6506k);
        }
        if (m38592n() != null) {
            m38592n().setShapeAppearanceModel(c6506k);
        }
        if (m38583e() != null) {
            m38583e().setShapeAppearanceModel(c6506k);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m38577J() {
        C6502g c6502gM38584f = m38584f();
        C6502g c6502gM38592n = m38592n();
        if (c6502gM38584f != null) {
            c6502gM38584f.m27704h0(this.f36246h, this.f36249k);
            if (c6502gM38592n != null) {
                c6502gM38592n.m27702g0(this.f36246h, this.f36252n ? C12025a.m46588d(this.f36239a, C6833b.f26324o) : 0);
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: K */
    public final InsetDrawable m38578K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f36241c, this.f36243e, this.f36242d, this.f36244f);
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m38579a() {
        C6502g c6502g = new C6502g(this.f36240b);
        c6502g.m27685Q(this.f36239a.getContext());
        C10220a.m40952o(c6502g, this.f36248j);
        PorterDuff.Mode mode = this.f36247i;
        if (mode != null) {
            C10220a.m40953p(c6502g, mode);
        }
        c6502g.m27704h0(this.f36246h, this.f36249k);
        C6502g c6502g2 = new C6502g(this.f36240b);
        c6502g2.setTint(0);
        c6502g2.m27702g0(this.f36246h, this.f36252n ? C12025a.m46588d(this.f36239a, C6833b.f26324o) : 0);
        if (f36237u) {
            C6502g c6502g3 = new C6502g(this.f36240b);
            this.f36251m = c6502g3;
            C10220a.m40951n(c6502g3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(C5873b.m26069a(this.f36250l), m38578K(new LayerDrawable(new Drawable[]{c6502g2, c6502g})), this.f36251m);
            this.f36257s = rippleDrawable;
            return rippleDrawable;
        }
        C5872a c5872a = new C5872a(this.f36240b);
        this.f36251m = c5872a;
        C10220a.m40952o(c5872a, C5873b.m26069a(this.f36250l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c6502g2, c6502g, this.f36251m});
        this.f36257s = layerDrawable;
        return m38578K(layerDrawable);
    }

    /* JADX INFO: renamed from: b */
    public int m38580b() {
        return this.f36245g;
    }

    /* JADX INFO: renamed from: c */
    public int m38581c() {
        return this.f36244f;
    }

    /* JADX INFO: renamed from: d */
    public int m38582d() {
        return this.f36243e;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC6509n m38583e() {
        LayerDrawable layerDrawable = this.f36257s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f36257s.getNumberOfLayers() > 2 ? (InterfaceC6509n) this.f36257s.getDrawable(2) : (InterfaceC6509n) this.f36257s.getDrawable(1);
    }

    /* JADX INFO: renamed from: f */
    public C6502g m38584f() {
        return m38585g(false);
    }

    /* JADX INFO: renamed from: g */
    public final C6502g m38585g(boolean z10) {
        LayerDrawable layerDrawable = this.f36257s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f36237u ? (C6502g) ((LayerDrawable) ((InsetDrawable) this.f36257s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0) : (C6502g) this.f36257s.getDrawable(!z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: h */
    public ColorStateList m38586h() {
        return this.f36250l;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public C6506k m38587i() {
        return this.f36240b;
    }

    /* JADX INFO: renamed from: j */
    public ColorStateList m38588j() {
        return this.f36249k;
    }

    /* JADX INFO: renamed from: k */
    public int m38589k() {
        return this.f36246h;
    }

    /* JADX INFO: renamed from: l */
    public ColorStateList m38590l() {
        return this.f36248j;
    }

    /* JADX INFO: renamed from: m */
    public PorterDuff.Mode m38591m() {
        return this.f36247i;
    }

    /* JADX INFO: renamed from: n */
    public final C6502g m38592n() {
        return m38585g(true);
    }

    /* JADX INFO: renamed from: o */
    public boolean m38593o() {
        return this.f36253o;
    }

    /* JADX INFO: renamed from: p */
    public boolean m38594p() {
        return this.f36255q;
    }

    /* JADX INFO: renamed from: q */
    public boolean m38595q() {
        return this.f36256r;
    }

    /* JADX INFO: renamed from: r */
    public void m38596r(@NonNull TypedArray typedArray) {
        this.f36241c = typedArray.getDimensionPixelOffset(C6842k.f26617H2, 0);
        this.f36242d = typedArray.getDimensionPixelOffset(C6842k.f26626I2, 0);
        this.f36243e = typedArray.getDimensionPixelOffset(C6842k.f26635J2, 0);
        this.f36244f = typedArray.getDimensionPixelOffset(C6842k.f26644K2, 0);
        if (typedArray.hasValue(C6842k.f26680O2)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(C6842k.f26680O2, -1);
            this.f36245g = dimensionPixelSize;
            m38604z(this.f36240b.m27759w(dimensionPixelSize));
            this.f36254p = true;
        }
        this.f36246h = typedArray.getDimensionPixelSize(C6842k.f26770Y2, 0);
        this.f36247i = C1203r.m6602i(typedArray.getInt(C6842k.f26671N2, -1), PorterDuff.Mode.SRC_IN);
        this.f36248j = C5155c.m24055a(this.f36239a.getContext(), typedArray, C6842k.f26662M2);
        this.f36249k = C5155c.m24055a(this.f36239a.getContext(), typedArray, C6842k.f26761X2);
        this.f36250l = C5155c.m24055a(this.f36239a.getContext(), typedArray, C6842k.f26752W2);
        this.f36255q = typedArray.getBoolean(C6842k.f26653L2, false);
        this.f36258t = typedArray.getDimensionPixelSize(C6842k.f26689P2, 0);
        this.f36256r = typedArray.getBoolean(C6842k.f26779Z2, true);
        int iM2229E = C0400o0.m2229E(this.f36239a);
        int paddingTop = this.f36239a.getPaddingTop();
        int iM2227D = C0400o0.m2227D(this.f36239a);
        int paddingBottom = this.f36239a.getPaddingBottom();
        if (typedArray.hasValue(C6842k.f26608G2)) {
            m38598t();
        } else {
            m38575H();
        }
        C0400o0.m2224B0(this.f36239a, iM2229E + this.f36241c, paddingTop + this.f36243e, iM2227D + this.f36242d, paddingBottom + this.f36244f);
    }

    /* JADX INFO: renamed from: s */
    public void m38597s(int i10) {
        if (m38584f() != null) {
            m38584f().setTint(i10);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m38598t() {
        this.f36253o = true;
        this.f36239a.setSupportBackgroundTintList(this.f36248j);
        this.f36239a.setSupportBackgroundTintMode(this.f36247i);
    }

    /* JADX INFO: renamed from: u */
    public void m38599u(boolean z10) {
        this.f36255q = z10;
    }

    /* JADX INFO: renamed from: v */
    public void m38600v(int i10) {
        if (this.f36254p && this.f36245g == i10) {
            return;
        }
        this.f36245g = i10;
        this.f36254p = true;
        m38604z(this.f36240b.m27759w(i10));
    }

    /* JADX INFO: renamed from: w */
    public void m38601w(int i10) {
        m38574G(this.f36243e, i10);
    }

    /* JADX INFO: renamed from: x */
    public void m38602x(int i10) {
        m38574G(i10, this.f36244f);
    }

    /* JADX INFO: renamed from: y */
    public void m38603y(ColorStateList colorStateList) {
        if (this.f36250l != colorStateList) {
            this.f36250l = colorStateList;
            boolean z10 = f36237u;
            if (z10 && (this.f36239a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f36239a.getBackground()).setColor(C5873b.m26069a(colorStateList));
            } else {
                if (z10 || !(this.f36239a.getBackground() instanceof C5872a)) {
                    return;
                }
                ((C5872a) this.f36239a.getBackground()).setTintList(C5873b.m26069a(colorStateList));
            }
        }
    }

    /* JADX INFO: renamed from: z */
    public void m38604z(@NonNull C6506k c6506k) {
        this.f36240b = c6506k;
        m38576I(c6506k);
    }
}
