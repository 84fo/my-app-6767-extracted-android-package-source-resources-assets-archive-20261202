package p382qc;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import com.google.android.material.card.MaterialCardView;
import com.google.mlkit.common.MlKitException;
import gd.C5873b;
import id.C6499d;
import id.C6500e;
import id.C6502g;
import id.C6505j;
import id.C6506k;
import p074dd.C3707h;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6837f;
import p217jc.C6841j;
import p217jc.C6842k;
import p245kc.C7098a;
import p374q2.C10220a;
import vc.C12025a;

/* JADX INFO: renamed from: qc.b */
/* JADX INFO: loaded from: classes2.dex */
public class C10267b {

    /* JADX INFO: renamed from: A */
    public static final Drawable f38792A;

    /* JADX INFO: renamed from: z */
    public static final double f38793z = Math.cos(Math.toRadians(45.0d));

    /* JADX INFO: renamed from: a */
    @NonNull
    public final MaterialCardView f38794a;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final C6502g f38796c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final C6502g f38797d;

    /* JADX INFO: renamed from: e */
    public int f38798e;

    /* JADX INFO: renamed from: f */
    public int f38799f;

    /* JADX INFO: renamed from: g */
    public int f38800g;

    /* JADX INFO: renamed from: h */
    public int f38801h;

    /* JADX INFO: renamed from: i */
    public Drawable f38802i;

    /* JADX INFO: renamed from: j */
    public Drawable f38803j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f38804k;

    /* JADX INFO: renamed from: l */
    public ColorStateList f38805l;

    /* JADX INFO: renamed from: m */
    public C6506k f38806m;

    /* JADX INFO: renamed from: n */
    public ColorStateList f38807n;

    /* JADX INFO: renamed from: o */
    public Drawable f38808o;

    /* JADX INFO: renamed from: p */
    public LayerDrawable f38809p;

    /* JADX INFO: renamed from: q */
    public C6502g f38810q;

    /* JADX INFO: renamed from: r */
    public C6502g f38811r;

    /* JADX INFO: renamed from: t */
    public boolean f38813t;

    /* JADX INFO: renamed from: u */
    public ValueAnimator f38814u;

    /* JADX INFO: renamed from: v */
    public final TimeInterpolator f38815v;

    /* JADX INFO: renamed from: w */
    public final int f38816w;

    /* JADX INFO: renamed from: x */
    public final int f38817x;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Rect f38795b = new Rect();

    /* JADX INFO: renamed from: s */
    public boolean f38812s = false;

    /* JADX INFO: renamed from: y */
    public float f38818y = 0.0f;

    /* JADX INFO: renamed from: qc.b$a */
    public class a extends InsetDrawable {
        public a(Drawable drawable, int i10, int i11, int i12, int i13) {
            super(drawable, i10, i11, i12, i13);
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumHeight() {
            return -1;
        }

        @Override // android.graphics.drawable.Drawable
        public int getMinimumWidth() {
            return -1;
        }

        @Override // android.graphics.drawable.InsetDrawable, android.graphics.drawable.DrawableWrapper, android.graphics.drawable.Drawable
        public boolean getPadding(Rect rect) {
            return false;
        }
    }

    static {
        f38792A = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public C10267b(@NonNull MaterialCardView materialCardView, AttributeSet attributeSet, int i10, int i11) {
        this.f38794a = materialCardView;
        C6502g c6502g = new C6502g(materialCardView.getContext(), attributeSet, i10, i11);
        this.f38796c = c6502g;
        c6502g.m27685Q(materialCardView.getContext());
        c6502g.m27700f0(-12303292);
        C6506k.b bVarM27758v = c6502g.m27673E().m27758v();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, C6842k.f26870j0, i10, C6841j.f26525a);
        if (typedArrayObtainStyledAttributes.hasValue(C6842k.f26879k0)) {
            bVarM27758v.m27782o(typedArrayObtainStyledAttributes.getDimension(C6842k.f26879k0, 0.0f));
        }
        this.f38797d = new C6502g();
        m41103Y(bVarM27758v.m27781m());
        this.f38815v = C3707h.m19258g(materialCardView.getContext(), C6833b.f26291Q, C7098a.f27837a);
        this.f38816w = C3707h.m19257f(materialCardView.getContext(), C6833b.f26285K, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.f38817x = C3707h.m19257f(materialCardView.getContext(), C6833b.f26284J, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m41078a(C10267b c10267b, ValueAnimator valueAnimator) {
        c10267b.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        c10267b.f38803j.setAlpha((int) (255.0f * fFloatValue));
        c10267b.f38818y = fFloatValue;
    }

    /* JADX INFO: renamed from: A */
    public ColorStateList m41079A() {
        return this.f38807n;
    }

    /* JADX INFO: renamed from: B */
    public int m41080B() {
        return this.f38801h;
    }

    @NonNull
    /* JADX INFO: renamed from: C */
    public Rect m41081C() {
        return this.f38795b;
    }

    @NonNull
    /* JADX INFO: renamed from: D */
    public final Drawable m41082D(Drawable drawable) {
        int iCeil;
        int iCeil2;
        if (this.f38794a.getUseCompatPadding()) {
            iCeil2 = (int) Math.ceil(m41114f());
            iCeil = (int) Math.ceil(m41112e());
        } else {
            iCeil = 0;
            iCeil2 = 0;
        }
        return new a(drawable, iCeil, iCeil2, iCeil, iCeil2);
    }

    /* JADX INFO: renamed from: E */
    public boolean m41083E() {
        return this.f38812s;
    }

    /* JADX INFO: renamed from: F */
    public boolean m41084F() {
        return this.f38813t;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m41085G() {
        return (this.f38800g & 80) == 80;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m41086H() {
        return (this.f38800g & 8388613) == 8388613;
    }

    /* JADX INFO: renamed from: I */
    public void m41087I(@NonNull TypedArray typedArray) {
        ColorStateList colorStateListM24055a = C5155c.m24055a(this.f38794a.getContext(), typedArray, C6842k.f26636J3);
        this.f38807n = colorStateListM24055a;
        if (colorStateListM24055a == null) {
            this.f38807n = ColorStateList.valueOf(-1);
        }
        this.f38801h = typedArray.getDimensionPixelSize(C6842k.f26645K3, 0);
        boolean z10 = typedArray.getBoolean(C6842k.f26564B3, false);
        this.f38813t = z10;
        this.f38794a.setLongClickable(z10);
        this.f38805l = C5155c.m24055a(this.f38794a.getContext(), typedArray, C6842k.f26618H3);
        m41095Q(C5155c.m24058d(this.f38794a.getContext(), typedArray, C6842k.f26582D3));
        m41098T(typedArray.getDimensionPixelSize(C6842k.f26609G3, 0));
        m41097S(typedArray.getDimensionPixelSize(C6842k.f26600F3, 0));
        this.f38800g = typedArray.getInteger(C6842k.f26591E3, 8388661);
        ColorStateList colorStateListM24055a2 = C5155c.m24055a(this.f38794a.getContext(), typedArray, C6842k.f26627I3);
        this.f38804k = colorStateListM24055a2;
        if (colorStateListM24055a2 == null) {
            this.f38804k = ColorStateList.valueOf(C12025a.m46588d(this.f38794a, C6833b.f26315h));
        }
        m41091M(C5155c.m24055a(this.f38794a.getContext(), typedArray, C6842k.f26573C3));
        m41125k0();
        m41119h0();
        m41127l0();
        this.f38794a.setBackgroundInternal(m41082D(this.f38796c));
        Drawable drawableM41135t = m41113e0() ? m41135t() : this.f38797d;
        this.f38802i = drawableM41135t;
        this.f38794a.setForeground(m41082D(drawableM41135t));
    }

    /* JADX INFO: renamed from: J */
    public void m41088J(int i10, int i11) {
        int iCeil;
        int iCeil2;
        int i12;
        int i13;
        if (this.f38809p != null) {
            if (this.f38794a.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(m41114f() * 2.0f);
                iCeil2 = (int) Math.ceil(m41112e() * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i14 = m41086H() ? ((i10 - this.f38798e) - this.f38799f) - iCeil2 : this.f38798e;
            int i15 = m41085G() ? this.f38798e : ((i11 - this.f38798e) - this.f38799f) - iCeil;
            int i16 = m41086H() ? this.f38798e : ((i10 - this.f38798e) - this.f38799f) - iCeil2;
            int i17 = m41085G() ? ((i11 - this.f38798e) - this.f38799f) - iCeil : this.f38798e;
            if (C0400o0.m2308z(this.f38794a) == 1) {
                i13 = i16;
                i12 = i14;
            } else {
                i12 = i16;
                i13 = i14;
            }
            this.f38809p.setLayerInset(2, i13, i17, i12, i15);
        }
    }

    /* JADX INFO: renamed from: K */
    public void m41089K(boolean z10) {
        this.f38812s = z10;
    }

    /* JADX INFO: renamed from: L */
    public void m41090L(ColorStateList colorStateList) {
        this.f38796c.m27694a0(colorStateList);
    }

    /* JADX INFO: renamed from: M */
    public void m41091M(ColorStateList colorStateList) {
        C6502g c6502g = this.f38797d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c6502g.m27694a0(colorStateList);
    }

    /* JADX INFO: renamed from: N */
    public void m41092N(boolean z10) {
        this.f38813t = z10;
    }

    /* JADX INFO: renamed from: O */
    public void m41093O(boolean z10) {
        m41094P(z10, false);
    }

    /* JADX INFO: renamed from: P */
    public void m41094P(boolean z10, boolean z11) {
        Drawable drawable = this.f38803j;
        if (drawable != null) {
            if (z11) {
                m41106b(z10);
            } else {
                drawable.setAlpha(z10 ? 255 : 0);
                this.f38818y = z10 ? 1.0f : 0.0f;
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m41095Q(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = C10220a.m40955r(drawable).mutate();
            this.f38803j = drawableMutate;
            C10220a.m40952o(drawableMutate, this.f38805l);
            m41093O(this.f38794a.isChecked());
        } else {
            this.f38803j = f38792A;
        }
        LayerDrawable layerDrawable = this.f38809p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(C6837f.f26426D, this.f38803j);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m41096R(int i10) {
        this.f38800g = i10;
        m41088J(this.f38794a.getMeasuredWidth(), this.f38794a.getMeasuredHeight());
    }

    /* JADX INFO: renamed from: S */
    public void m41097S(int i10) {
        this.f38798e = i10;
    }

    /* JADX INFO: renamed from: T */
    public void m41098T(int i10) {
        this.f38799f = i10;
    }

    /* JADX INFO: renamed from: U */
    public void m41099U(ColorStateList colorStateList) {
        this.f38805l = colorStateList;
        Drawable drawable = this.f38803j;
        if (drawable != null) {
            C10220a.m40952o(drawable, colorStateList);
        }
    }

    /* JADX INFO: renamed from: V */
    public void m41100V(float f10) {
        m41103Y(this.f38806m.m27759w(f10));
        this.f38802i.invalidateSelf();
        if (m41111d0() || m41109c0()) {
            m41117g0();
        }
        if (m41111d0()) {
            m41123j0();
        }
    }

    /* JADX INFO: renamed from: W */
    public void m41101W(float f10) {
        this.f38796c.m27695b0(f10);
        C6502g c6502g = this.f38797d;
        if (c6502g != null) {
            c6502g.m27695b0(f10);
        }
        C6502g c6502g2 = this.f38811r;
        if (c6502g2 != null) {
            c6502g2.m27695b0(f10);
        }
    }

    /* JADX INFO: renamed from: X */
    public void m41102X(ColorStateList colorStateList) {
        this.f38804k = colorStateList;
        m41125k0();
    }

    /* JADX INFO: renamed from: Y */
    public void m41103Y(@NonNull C6506k c6506k) {
        this.f38806m = c6506k;
        this.f38796c.setShapeAppearanceModel(c6506k);
        C6502g c6502g = this.f38796c;
        c6502g.m27698e0(!c6502g.m27688T());
        C6502g c6502g2 = this.f38797d;
        if (c6502g2 != null) {
            c6502g2.setShapeAppearanceModel(c6506k);
        }
        C6502g c6502g3 = this.f38811r;
        if (c6502g3 != null) {
            c6502g3.setShapeAppearanceModel(c6506k);
        }
        C6502g c6502g4 = this.f38810q;
        if (c6502g4 != null) {
            c6502g4.setShapeAppearanceModel(c6506k);
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m41104Z(ColorStateList colorStateList) {
        if (this.f38807n == colorStateList) {
            return;
        }
        this.f38807n = colorStateList;
        m41127l0();
    }

    /* JADX INFO: renamed from: a0 */
    public void m41105a0(int i10) {
        if (i10 == this.f38801h) {
            return;
        }
        this.f38801h = i10;
        m41127l0();
    }

    /* JADX INFO: renamed from: b */
    public void m41106b(boolean z10) {
        float f10 = z10 ? 1.0f : 0.0f;
        float f11 = z10 ? 1.0f - this.f38818y : this.f38818y;
        ValueAnimator valueAnimator = this.f38814u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f38814u = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f38818y, f10);
        this.f38814u = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qc.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                C10267b.m41078a(this.f38791a, valueAnimator2);
            }
        });
        this.f38814u.setInterpolator(this.f38815v);
        this.f38814u.setDuration((long) ((z10 ? this.f38816w : this.f38817x) * f11));
        this.f38814u.start();
    }

    /* JADX INFO: renamed from: b0 */
    public void m41107b0(int i10, int i11, int i12, int i13) {
        this.f38795b.set(i10, i11, i12, i13);
        m41117g0();
    }

    /* JADX INFO: renamed from: c */
    public final float m41108c() {
        return Math.max(Math.max(m41110d(this.f38806m.m27753q(), this.f38796c.m27678J()), m41110d(this.f38806m.m27755s(), this.f38796c.m27679K())), Math.max(m41110d(this.f38806m.m27748k(), this.f38796c.m27720t()), m41110d(this.f38806m.m27746i(), this.f38796c.m27719s())));
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m41109c0() {
        return this.f38794a.getPreventCornerOverlap() && !m41116g();
    }

    /* JADX INFO: renamed from: d */
    public final float m41110d(C6499d c6499d, float f10) {
        if (c6499d instanceof C6505j) {
            return (float) ((1.0d - f38793z) * ((double) f10));
        }
        if (c6499d instanceof C6500e) {
            return f10 / 2.0f;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d0 */
    public final boolean m41111d0() {
        return this.f38794a.getPreventCornerOverlap() && m41116g() && this.f38794a.getUseCompatPadding();
    }

    /* JADX INFO: renamed from: e */
    public final float m41112e() {
        return this.f38794a.getMaxCardElevation() + (m41111d0() ? m41108c() : 0.0f);
    }

    /* JADX INFO: renamed from: e0 */
    public final boolean m41113e0() {
        if (this.f38794a.isClickable()) {
            return true;
        }
        View view = this.f38794a;
        while (view.isDuplicateParentStateEnabled() && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        return view.isClickable();
    }

    /* JADX INFO: renamed from: f */
    public final float m41114f() {
        return (this.f38794a.getMaxCardElevation() * 1.5f) + (m41111d0() ? m41108c() : 0.0f);
    }

    /* JADX INFO: renamed from: f0 */
    public void m41115f0() {
        Drawable drawable = this.f38802i;
        Drawable drawableM41135t = m41113e0() ? m41135t() : this.f38797d;
        this.f38802i = drawableM41135t;
        if (drawable != drawableM41135t) {
            m41121i0(drawableM41135t);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m41116g() {
        return this.f38796c.m27688T();
    }

    /* JADX INFO: renamed from: g0 */
    public void m41117g0() {
        int iM41108c = (int) (((m41109c0() || m41111d0()) ? m41108c() : 0.0f) - m41137v());
        MaterialCardView materialCardView = this.f38794a;
        Rect rect = this.f38795b;
        materialCardView.m12615i(rect.left + iM41108c, rect.top + iM41108c, rect.right + iM41108c, rect.bottom + iM41108c);
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public final Drawable m41118h() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        C6502g c6502gM41122j = m41122j();
        this.f38810q = c6502gM41122j;
        c6502gM41122j.m27694a0(this.f38804k);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, this.f38810q);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: h0 */
    public void m41119h0() {
        this.f38796c.m27693Z(this.f38794a.getCardElevation());
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public final Drawable m41120i() {
        if (!C5873b.f22947a) {
            return m41118h();
        }
        this.f38811r = m41122j();
        return new RippleDrawable(this.f38804k, null, this.f38811r);
    }

    /* JADX INFO: renamed from: i0 */
    public final void m41121i0(Drawable drawable) {
        if (this.f38794a.getForeground() instanceof InsetDrawable) {
            ((InsetDrawable) this.f38794a.getForeground()).setDrawable(drawable);
        } else {
            this.f38794a.setForeground(m41082D(drawable));
        }
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final C6502g m41122j() {
        return new C6502g(this.f38806m);
    }

    /* JADX INFO: renamed from: j0 */
    public void m41123j0() {
        if (!m41083E()) {
            this.f38794a.setBackgroundInternal(m41082D(this.f38796c));
        }
        this.f38794a.setForeground(m41082D(this.f38802i));
    }

    /* JADX INFO: renamed from: k */
    public void m41124k() {
        Drawable drawable = this.f38808o;
        if (drawable != null) {
            Rect bounds = drawable.getBounds();
            int i10 = bounds.bottom;
            this.f38808o.setBounds(bounds.left, bounds.top, bounds.right, i10 - 1);
            this.f38808o.setBounds(bounds.left, bounds.top, bounds.right, i10);
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m41125k0() {
        Drawable drawable;
        if (C5873b.f22947a && (drawable = this.f38808o) != null) {
            ((RippleDrawable) drawable).setColor(this.f38804k);
            return;
        }
        C6502g c6502g = this.f38810q;
        if (c6502g != null) {
            c6502g.m27694a0(this.f38804k);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: l */
    public C6502g m41126l() {
        return this.f38796c;
    }

    /* JADX INFO: renamed from: l0 */
    public void m41127l0() {
        this.f38797d.m27704h0(this.f38801h, this.f38807n);
    }

    /* JADX INFO: renamed from: m */
    public ColorStateList m41128m() {
        return this.f38796c.m27724x();
    }

    /* JADX INFO: renamed from: n */
    public ColorStateList m41129n() {
        return this.f38797d.m27724x();
    }

    /* JADX INFO: renamed from: o */
    public Drawable m41130o() {
        return this.f38803j;
    }

    /* JADX INFO: renamed from: p */
    public int m41131p() {
        return this.f38800g;
    }

    /* JADX INFO: renamed from: q */
    public int m41132q() {
        return this.f38798e;
    }

    /* JADX INFO: renamed from: r */
    public int m41133r() {
        return this.f38799f;
    }

    /* JADX INFO: renamed from: s */
    public ColorStateList m41134s() {
        return this.f38805l;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public final Drawable m41135t() {
        if (this.f38808o == null) {
            this.f38808o = m41120i();
        }
        if (this.f38809p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.f38808o, this.f38797d, this.f38803j});
            this.f38809p = layerDrawable;
            layerDrawable.setId(2, C6837f.f26426D);
        }
        return this.f38809p;
    }

    /* JADX INFO: renamed from: u */
    public float m41136u() {
        return this.f38796c.m27678J();
    }

    /* JADX INFO: renamed from: v */
    public final float m41137v() {
        if (this.f38794a.getPreventCornerOverlap() && this.f38794a.getUseCompatPadding()) {
            return (float) ((1.0d - f38793z) * ((double) this.f38794a.getCardViewRadius()));
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: w */
    public float m41138w() {
        return this.f38796c.m27725y();
    }

    /* JADX INFO: renamed from: x */
    public ColorStateList m41139x() {
        return this.f38804k;
    }

    /* JADX INFO: renamed from: y */
    public C6506k m41140y() {
        return this.f38806m;
    }

    /* JADX INFO: renamed from: z */
    public int m41141z() {
        ColorStateList colorStateList = this.f38807n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }
}
