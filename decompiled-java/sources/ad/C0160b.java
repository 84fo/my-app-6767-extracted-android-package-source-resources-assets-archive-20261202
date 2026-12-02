package ad;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.floatingactionbutton.C2684a;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import gd.C5873b;
import id.C6502g;
import id.C6506k;
import java.util.ArrayList;
import p171hd.InterfaceC6181b;
import p217jc.C6834c;
import p261l2.C7418b;
import p549x2.C12778g;

/* JADX INFO: renamed from: ad.b */
/* JADX INFO: loaded from: classes2.dex */
public class C0160b extends C2684a {

    /* JADX INFO: renamed from: O */
    public StateListAnimator f502O;

    /* JADX INFO: renamed from: ad.b$a */
    public static class a extends C6502g {
        public a(C6506k c6506k) {
            super(c6506k);
        }

        @Override // id.C6502g, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public C0160b(FloatingActionButton floatingActionButton, InterfaceC6181b interfaceC6181b) {
        super(floatingActionButton, interfaceC6181b);
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: A */
    public void mo456A() {
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: C */
    public void mo457C() {
        m13181f0();
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: E */
    public void mo458E(int[] iArr) {
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: F */
    public void mo459F(float f10, float f11, float f12) {
        if (this.f10329w.getStateListAnimator() == this.f502O) {
            StateListAnimator stateListAnimatorM465j0 = m465j0(f10, f11, f12);
            this.f502O = stateListAnimatorM465j0;
            this.f10329w.setStateListAnimator(stateListAnimatorM465j0);
        }
        if (mo462Z()) {
            m13181f0();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: K */
    public boolean mo460K() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: V */
    public void mo461V(ColorStateList colorStateList) {
        Drawable drawable = this.f10309c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C5873b.m26069a(colorStateList));
        } else {
            super.mo461V(colorStateList);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: Z */
    public boolean mo462Z() {
        return this.f10330x.mo13149c() || !m13176b0();
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: d0 */
    public void mo463d0() {
    }

    @NonNull
    /* JADX INFO: renamed from: i0 */
    public C0159a m464i0(int i10, ColorStateList colorStateList) {
        Context context = this.f10329w.getContext();
        C0159a c0159a = new C0159a((C6506k) C12778g.m48587g(this.f10307a));
        c0159a.m454e(C7418b.m30983c(context, C6834c.f26340e), C7418b.m30983c(context, C6834c.f26339d), C7418b.m30983c(context, C6834c.f26337b), C7418b.m30983c(context, C6834c.f26338c));
        c0159a.m453d(i10);
        c0159a.m452c(colorStateList);
        return c0159a;
    }

    @NonNull
    /* JADX INFO: renamed from: j0 */
    public final StateListAnimator m465j0(float f10, float f11, float f12) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(C2684a.f10298I, m466k0(f10, f12));
        stateListAnimator.addState(C2684a.f10299J, m466k0(f10, f11));
        stateListAnimator.addState(C2684a.f10300K, m466k0(f10, f11));
        stateListAnimator.addState(C2684a.f10301L, m466k0(f10, f11));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.f10329w, "elevation", f10).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(this.f10329w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(C2684a.f10293D);
        stateListAnimator.addState(C2684a.f10302M, animatorSet);
        stateListAnimator.addState(C2684a.f10303N, m466k0(0.0f, 0.0f));
        return stateListAnimator;
    }

    @NonNull
    /* JADX INFO: renamed from: k0 */
    public final Animator m466k0(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.f10329w, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(this.f10329w, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(C2684a.f10293D);
        return animatorSet;
    }

    @NonNull
    /* JADX INFO: renamed from: l0 */
    public C6502g m467l0() {
        return new a((C6506k) C12778g.m48587g(this.f10307a));
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: m */
    public float mo468m() {
        return this.f10329w.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: r */
    public void mo469r(@NonNull Rect rect) {
        if (this.f10330x.mo13149c()) {
            super.mo469r(rect);
        } else if (m13176b0()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.f10317k - this.f10329w.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    @Override // com.google.android.material.floatingactionbutton.C2684a
    /* JADX INFO: renamed from: x */
    public void mo470x(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable layerDrawable;
        C6502g c6502gM467l0 = m467l0();
        this.f10308b = c6502gM467l0;
        c6502gM467l0.setTintList(colorStateList);
        if (mode != null) {
            this.f10308b.setTintMode(mode);
        }
        this.f10308b.m27685Q(this.f10329w.getContext());
        if (i10 > 0) {
            this.f10310d = m464i0(i10, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) C12778g.m48587g(this.f10310d), (Drawable) C12778g.m48587g(this.f10308b)});
        } else {
            this.f10310d = null;
            layerDrawable = this.f10308b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C5873b.m26069a(colorStateList2), layerDrawable, null);
        this.f10309c = rippleDrawable;
        this.f10311e = rippleDrawable;
    }
}
