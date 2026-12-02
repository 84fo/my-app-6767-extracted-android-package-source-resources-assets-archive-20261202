package md;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import java.util.ArrayList;
import java.util.List;
import p065d3.C3552i;
import p074dd.C3707h;
import p129fd.C5155c;
import p217jc.C6833b;
import p217jc.C6835d;
import p217jc.C6837f;
import p245kc.C7098a;
import p245kc.C7099b;
import p371q.C10156c0;

/* JADX INFO: renamed from: md.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C8038t {

    /* JADX INFO: renamed from: A */
    public ColorStateList f30132A;

    /* JADX INFO: renamed from: B */
    public Typeface f30133B;

    /* JADX INFO: renamed from: a */
    public final int f30134a;

    /* JADX INFO: renamed from: b */
    public final int f30135b;

    /* JADX INFO: renamed from: c */
    public final int f30136c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final TimeInterpolator f30137d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final TimeInterpolator f30138e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final TimeInterpolator f30139f;

    /* JADX INFO: renamed from: g */
    public final Context f30140g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public final TextInputLayout f30141h;

    /* JADX INFO: renamed from: i */
    public LinearLayout f30142i;

    /* JADX INFO: renamed from: j */
    public int f30143j;

    /* JADX INFO: renamed from: k */
    public FrameLayout f30144k;

    /* JADX INFO: renamed from: l */
    public Animator f30145l;

    /* JADX INFO: renamed from: m */
    public final float f30146m;

    /* JADX INFO: renamed from: n */
    public int f30147n;

    /* JADX INFO: renamed from: o */
    public int f30148o;

    /* JADX INFO: renamed from: p */
    public CharSequence f30149p;

    /* JADX INFO: renamed from: q */
    public boolean f30150q;

    /* JADX INFO: renamed from: r */
    public TextView f30151r;

    /* JADX INFO: renamed from: s */
    public CharSequence f30152s;

    /* JADX INFO: renamed from: t */
    public int f30153t;

    /* JADX INFO: renamed from: u */
    public int f30154u;

    /* JADX INFO: renamed from: v */
    public ColorStateList f30155v;

    /* JADX INFO: renamed from: w */
    public CharSequence f30156w;

    /* JADX INFO: renamed from: x */
    public boolean f30157x;

    /* JADX INFO: renamed from: y */
    public TextView f30158y;

    /* JADX INFO: renamed from: z */
    public int f30159z;

    /* JADX INFO: renamed from: md.t$a */
    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f30160a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TextView f30161b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f30162c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ TextView f30163d;

        public a(int i10, TextView textView, int i11, TextView textView2) {
            this.f30160a = i10;
            this.f30161b = textView;
            this.f30162c = i11;
            this.f30163d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C8038t.this.f30147n = this.f30160a;
            C8038t.this.f30145l = null;
            TextView textView = this.f30161b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f30162c == 1 && C8038t.this.f30151r != null) {
                    C8038t.this.f30151r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f30163d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f30163d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f30163d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f30163d.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: renamed from: md.t$b */
    public class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = C8038t.this.f30141h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public C8038t(@NonNull TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f30140g = context;
        this.f30141h = textInputLayout;
        this.f30146m = context.getResources().getDimensionPixelSize(C6835d.f26384g);
        this.f30134a = C3707h.m19257f(context, C6833b.f26287M, 217);
        this.f30135b = C3707h.m19257f(context, C6833b.f26283I, 167);
        this.f30136c = C3707h.m19257f(context, C6833b.f26287M, 167);
        this.f30137d = C3707h.m19258g(context, C6833b.f26289O, C7098a.f27840d);
        int i10 = C6833b.f26289O;
        TimeInterpolator timeInterpolator = C7098a.f27837a;
        this.f30138e = C3707h.m19258g(context, i10, timeInterpolator);
        this.f30139f = C3707h.m19258g(context, C6833b.f26291Q, timeInterpolator);
    }

    /* JADX INFO: renamed from: A */
    public boolean m32723A() {
        return this.f30150q;
    }

    /* JADX INFO: renamed from: B */
    public boolean m32724B() {
        return this.f30157x;
    }

    /* JADX INFO: renamed from: C */
    public void m32725C(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.f30142i == null) {
            return;
        }
        if (!m32763z(i10) || (frameLayout = this.f30144k) == null) {
            this.f30142i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.f30143j - 1;
        this.f30143j = i11;
        m32737O(this.f30142i, i11);
    }

    /* JADX INFO: renamed from: D */
    public final void m32726D(int i10, int i11) {
        TextView textViewM32750m;
        TextView textViewM32750m2;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewM32750m2 = m32750m(i11)) != null) {
            textViewM32750m2.setVisibility(0);
            textViewM32750m2.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewM32750m = m32750m(i10)) != null) {
            textViewM32750m.setVisibility(4);
            if (i10 == 1) {
                textViewM32750m.setText((CharSequence) null);
            }
        }
        this.f30147n = i11;
    }

    /* JADX INFO: renamed from: E */
    public void m32727E(int i10) {
        this.f30153t = i10;
        TextView textView = this.f30151r;
        if (textView != null) {
            C0400o0.m2287o0(textView, i10);
        }
    }

    /* JADX INFO: renamed from: F */
    public void m32728F(CharSequence charSequence) {
        this.f30152s = charSequence;
        TextView textView = this.f30151r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m32729G(boolean z10) {
        if (this.f30150q == z10) {
            return;
        }
        m32745h();
        if (z10) {
            C10156c0 c10156c0 = new C10156c0(this.f30140g);
            this.f30151r = c10156c0;
            c10156c0.setId(C6837f.f26439Q);
            this.f30151r.setTextAlignment(5);
            Typeface typeface = this.f30133B;
            if (typeface != null) {
                this.f30151r.setTypeface(typeface);
            }
            m32730H(this.f30154u);
            m32731I(this.f30155v);
            m32728F(this.f30152s);
            m32727E(this.f30153t);
            this.f30151r.setVisibility(4);
            m32742e(this.f30151r, 0);
        } else {
            m32760w();
            m32725C(this.f30151r, 0);
            this.f30151r = null;
            this.f30141h.m13515p0();
            this.f30141h.m13470A0();
        }
        this.f30150q = z10;
    }

    /* JADX INFO: renamed from: H */
    public void m32730H(int i10) {
        this.f30154u = i10;
        TextView textView = this.f30151r;
        if (textView != null) {
            this.f30141h.m13495c0(textView, i10);
        }
    }

    /* JADX INFO: renamed from: I */
    public void m32731I(ColorStateList colorStateList) {
        this.f30155v = colorStateList;
        TextView textView = this.f30151r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: J */
    public void m32732J(int i10) {
        this.f30159z = i10;
        TextView textView = this.f30158y;
        if (textView != null) {
            C3552i.m18849s(textView, i10);
        }
    }

    /* JADX INFO: renamed from: K */
    public void m32733K(boolean z10) {
        if (this.f30157x == z10) {
            return;
        }
        m32745h();
        if (z10) {
            C10156c0 c10156c0 = new C10156c0(this.f30140g);
            this.f30158y = c10156c0;
            c10156c0.setId(C6837f.f26440R);
            this.f30158y.setTextAlignment(5);
            Typeface typeface = this.f30133B;
            if (typeface != null) {
                this.f30158y.setTypeface(typeface);
            }
            this.f30158y.setVisibility(4);
            C0400o0.m2287o0(this.f30158y, 1);
            m32732J(this.f30159z);
            m32734L(this.f30132A);
            m32742e(this.f30158y, 1);
            this.f30158y.setAccessibilityDelegate(new b());
        } else {
            m32761x();
            m32725C(this.f30158y, 1);
            this.f30158y = null;
            this.f30141h.m13515p0();
            this.f30141h.m13470A0();
        }
        this.f30157x = z10;
    }

    /* JADX INFO: renamed from: L */
    public void m32734L(ColorStateList colorStateList) {
        this.f30132A = colorStateList;
        TextView textView = this.f30158y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: M */
    public final void m32735M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: renamed from: N */
    public void m32736N(Typeface typeface) {
        if (typeface != this.f30133B) {
            this.f30133B = typeface;
            m32735M(this.f30151r, typeface);
            m32735M(this.f30158y, typeface);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m32737O(@NonNull ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m32738P(TextView textView, @NonNull CharSequence charSequence) {
        if (C0400o0.m2249R(this.f30141h) && this.f30141h.isEnabled()) {
            return (this.f30148o == this.f30147n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* JADX INFO: renamed from: Q */
    public void m32739Q(CharSequence charSequence) {
        m32745h();
        this.f30149p = charSequence;
        this.f30151r.setText(charSequence);
        int i10 = this.f30147n;
        if (i10 != 1) {
            this.f30148o = 1;
        }
        m32741S(i10, this.f30148o, m32738P(this.f30151r, charSequence));
    }

    /* JADX INFO: renamed from: R */
    public void m32740R(CharSequence charSequence) {
        m32745h();
        this.f30156w = charSequence;
        this.f30158y.setText(charSequence);
        int i10 = this.f30147n;
        if (i10 != 2) {
            this.f30148o = 2;
        }
        m32741S(i10, this.f30148o, m32738P(this.f30158y, charSequence));
    }

    /* JADX INFO: renamed from: S */
    public final void m32741S(int i10, int i11, boolean z10) {
        C8038t c8038t;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f30145l = animatorSet;
            ArrayList arrayList = new ArrayList();
            c8038t = this;
            c8038t.m32746i(arrayList, this.f30157x, this.f30158y, 2, i10, i11);
            c8038t.m32746i(arrayList, c8038t.f30150q, c8038t.f30151r, 1, i10, i11);
            C7099b.m29608a(animatorSet, arrayList);
            animatorSet.addListener(c8038t.new a(i11, m32750m(i10), i10, m32750m(i11)));
            animatorSet.start();
        } else {
            c8038t = this;
            m32726D(i10, i11);
        }
        c8038t.f30141h.m13515p0();
        c8038t.f30141h.m13525u0(z10);
        c8038t.f30141h.m13470A0();
    }

    /* JADX INFO: renamed from: e */
    public void m32742e(TextView textView, int i10) {
        if (this.f30142i == null && this.f30144k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f30140g);
            this.f30142i = linearLayout;
            linearLayout.setOrientation(0);
            this.f30141h.addView(this.f30142i, -1, -2);
            this.f30144k = new FrameLayout(this.f30140g);
            this.f30142i.addView(this.f30144k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f30141h.getEditText() != null) {
                m32743f();
            }
        }
        if (m32763z(i10)) {
            this.f30144k.setVisibility(0);
            this.f30144k.addView(textView);
        } else {
            this.f30142i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f30142i.setVisibility(0);
        this.f30143j++;
    }

    /* JADX INFO: renamed from: f */
    public void m32743f() {
        if (m32744g()) {
            EditText editText = this.f30141h.getEditText();
            boolean zM24061g = C5155c.m24061g(this.f30140g);
            C0400o0.m2224B0(this.f30142i, m32759v(zM24061g, C6835d.f26354I, C0400o0.m2229E(editText)), m32759v(zM24061g, C6835d.f26355J, this.f30140g.getResources().getDimensionPixelSize(C6835d.f26353H)), m32759v(zM24061g, C6835d.f26354I, C0400o0.m2227D(editText)), 0);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m32744g() {
        return (this.f30142i == null || this.f30141h.getEditText() == null) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public void m32745h() {
        Animator animator = this.f30145l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m32746i(@NonNull List<Animator> list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorM32747j = m32747j(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorM32747j.setStartDelay(this.f30136c);
            }
            list.add(objectAnimatorM32747j);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorM32748k = m32748k(textView);
            objectAnimatorM32748k.setStartDelay(this.f30136c);
            list.add(objectAnimatorM32748k);
        }
    }

    /* JADX INFO: renamed from: j */
    public final ObjectAnimator m32747j(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.f30135b : this.f30136c);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.f30138e : this.f30139f);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: k */
    public final ObjectAnimator m32748k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f30146m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f30134a);
        objectAnimatorOfFloat.setInterpolator(this.f30137d);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: l */
    public boolean m32749l() {
        return m32762y(this.f30148o);
    }

    /* JADX INFO: renamed from: m */
    public final TextView m32750m(int i10) {
        if (i10 == 1) {
            return this.f30151r;
        }
        if (i10 != 2) {
            return null;
        }
        return this.f30158y;
    }

    /* JADX INFO: renamed from: n */
    public int m32751n() {
        return this.f30153t;
    }

    /* JADX INFO: renamed from: o */
    public CharSequence m32752o() {
        return this.f30152s;
    }

    /* JADX INFO: renamed from: p */
    public CharSequence m32753p() {
        return this.f30149p;
    }

    /* JADX INFO: renamed from: q */
    public int m32754q() {
        TextView textView = this.f30151r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public ColorStateList m32755r() {
        TextView textView = this.f30151r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m32756s() {
        return this.f30156w;
    }

    /* JADX INFO: renamed from: t */
    public View m32757t() {
        return this.f30158y;
    }

    /* JADX INFO: renamed from: u */
    public int m32758u() {
        TextView textView = this.f30158y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* JADX INFO: renamed from: v */
    public final int m32759v(boolean z10, int i10, int i11) {
        return z10 ? this.f30140g.getResources().getDimensionPixelSize(i10) : i11;
    }

    /* JADX INFO: renamed from: w */
    public void m32760w() {
        this.f30149p = null;
        m32745h();
        if (this.f30147n == 1) {
            if (!this.f30157x || TextUtils.isEmpty(this.f30156w)) {
                this.f30148o = 0;
            } else {
                this.f30148o = 2;
            }
        }
        m32741S(this.f30147n, this.f30148o, m32738P(this.f30151r, BuildConfig.FLAVOR));
    }

    /* JADX INFO: renamed from: x */
    public void m32761x() {
        m32745h();
        int i10 = this.f30147n;
        if (i10 == 2) {
            this.f30148o = 0;
        }
        m32741S(i10, this.f30148o, m32738P(this.f30158y, BuildConfig.FLAVOR));
    }

    /* JADX INFO: renamed from: y */
    public final boolean m32762y(int i10) {
        return (i10 != 1 || this.f30151r == null || TextUtils.isEmpty(this.f30149p)) ? false : true;
    }

    /* JADX INFO: renamed from: z */
    public boolean m32763z(int i10) {
        return i10 == 0 || i10 == 1;
    }
}
