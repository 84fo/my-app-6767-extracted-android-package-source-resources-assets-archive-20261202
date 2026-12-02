package md;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import com.google.android.material.textfield.C2730a;
import p074dd.C3707h;
import p217jc.C6833b;
import p217jc.C6836e;
import p217jc.C6840i;
import p245kc.C7098a;
import p580y2.C13025c;
import p580y2.C13038p;

/* JADX INFO: renamed from: md.p */
/* JADX INFO: loaded from: classes2.dex */
public class C8034p extends AbstractC8036r {

    /* JADX INFO: renamed from: s */
    public static final boolean f30112s = true;

    /* JADX INFO: renamed from: e */
    public final int f30113e;

    /* JADX INFO: renamed from: f */
    public final int f30114f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final TimeInterpolator f30115g;

    /* JADX INFO: renamed from: h */
    public AutoCompleteTextView f30116h;

    /* JADX INFO: renamed from: i */
    public final View.OnClickListener f30117i;

    /* JADX INFO: renamed from: j */
    public final View.OnFocusChangeListener f30118j;

    /* JADX INFO: renamed from: k */
    public final C13025c.a f30119k;

    /* JADX INFO: renamed from: l */
    public boolean f30120l;

    /* JADX INFO: renamed from: m */
    public boolean f30121m;

    /* JADX INFO: renamed from: n */
    public boolean f30122n;

    /* JADX INFO: renamed from: o */
    public long f30123o;

    /* JADX INFO: renamed from: p */
    public AccessibilityManager f30124p;

    /* JADX INFO: renamed from: q */
    public ValueAnimator f30125q;

    /* JADX INFO: renamed from: r */
    public ValueAnimator f30126r;

    /* JADX INFO: renamed from: md.p$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C8034p.this.m32708r();
            C8034p.this.f30126r.start();
        }
    }

    public C8034p(@NonNull C2730a c2730a) {
        super(c2730a);
        this.f30117i = new View.OnClickListener() { // from class: md.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f30108a.m32695J();
            }
        };
        this.f30118j = new View.OnFocusChangeListener() { // from class: md.m
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                C8034p.m32689y(this.f30109a, view, z10);
            }
        };
        this.f30119k = new C13025c.a() { // from class: md.n
            @Override // p580y2.C13025c.a
            public final void onTouchExplorationStateChanged(boolean z10) {
                C8034p.m32687w(this.f30110a, z10);
            }
        };
        this.f30123o = Long.MAX_VALUE;
        this.f30114f = C3707h.m19257f(c2730a.getContext(), C6833b.f26286L, 67);
        this.f30113e = C3707h.m19257f(c2730a.getContext(), C6833b.f26286L, 50);
        this.f30115g = C3707h.m19258g(c2730a.getContext(), C6833b.f26291Q, C7098a.f27837a);
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m32681A(C8034p c8034p) {
        c8034p.m32696K();
        c8034p.m32693H(false);
    }

    @NonNull
    /* JADX INFO: renamed from: D */
    public static AutoCompleteTextView m32684D(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    /* JADX INFO: renamed from: F */
    private void m32685F() {
        this.f30126r = m32691E(this.f30114f, 0.0f, 1.0f);
        ValueAnimator valueAnimatorM32691E = m32691E(this.f30113e, 1.0f, 0.0f);
        this.f30125q = valueAnimatorM32691E;
        valueAnimatorM32691E.addListener(new a());
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m32686v(C8034p c8034p) {
        boolean zIsPopupShowing = c8034p.f30116h.isPopupShowing();
        c8034p.m32693H(zIsPopupShowing);
        c8034p.f30121m = zIsPopupShowing;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m32687w(C8034p c8034p, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = c8034p.f30116h;
        if (autoCompleteTextView == null || C8035q.m32706a(autoCompleteTextView)) {
            return;
        }
        C0400o0.m2303w0(c8034p.f30131d, z10 ? 2 : 1);
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m32688x(C8034p c8034p, ValueAnimator valueAnimator) {
        c8034p.getClass();
        c8034p.f30131d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m32689y(C8034p c8034p, View view, boolean z10) {
        c8034p.f30120l = z10;
        c8034p.m32708r();
        if (z10) {
            return;
        }
        c8034p.m32693H(false);
        c8034p.f30121m = false;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ boolean m32690z(C8034p c8034p, View view, MotionEvent motionEvent) {
        c8034p.getClass();
        if (motionEvent.getAction() == 1) {
            if (c8034p.m32692G()) {
                c8034p.f30121m = false;
            }
            c8034p.m32695J();
            c8034p.m32696K();
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    public final ValueAnimator m32691E(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f30115g);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: md.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                C8034p.m32688x(this.f30105a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m32692G() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f30123o;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: renamed from: H */
    public final void m32693H(boolean z10) {
        if (this.f30122n != z10) {
            this.f30122n = z10;
            this.f30126r.cancel();
            this.f30125q.start();
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: I */
    public final void m32694I() {
        this.f30116h.setOnTouchListener(new View.OnTouchListener() { // from class: md.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C8034p.m32690z(this.f30106a, view, motionEvent);
            }
        });
        if (f30112s) {
            this.f30116h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: md.k
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    C8034p.m32681A(this.f30107a);
                }
            });
        }
        this.f30116h.setThreshold(0);
    }

    /* JADX INFO: renamed from: J */
    public final void m32695J() {
        if (this.f30116h == null) {
            return;
        }
        if (m32692G()) {
            this.f30121m = false;
        }
        if (this.f30121m) {
            this.f30121m = false;
            return;
        }
        if (f30112s) {
            m32693H(!this.f30122n);
        } else {
            this.f30122n = !this.f30122n;
            m32708r();
        }
        if (!this.f30122n) {
            this.f30116h.dismissDropDown();
        } else {
            this.f30116h.requestFocus();
            this.f30116h.showDropDown();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m32696K() {
        this.f30121m = true;
        this.f30123o = System.currentTimeMillis();
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: a */
    public void mo32663a(Editable editable) {
        if (this.f30124p.isTouchExplorationEnabled() && C8035q.m32706a(this.f30116h) && !this.f30131d.hasFocus()) {
            this.f30116h.dismissDropDown();
        }
        this.f30116h.post(new Runnable() { // from class: md.o
            @Override // java.lang.Runnable
            public final void run() {
                C8034p.m32686v(this.f30111a);
            }
        });
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: c */
    public int mo32664c() {
        return C6840i.f26504g;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: d */
    public int mo32665d() {
        return f30112s ? C6836e.f26419j : C6836e.f26420k;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: e */
    public View.OnFocusChangeListener mo32666e() {
        return this.f30118j;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo32667f() {
        return this.f30117i;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: h */
    public C13025c.a mo32697h() {
        return this.f30119k;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: i */
    public boolean mo32698i(int i10) {
        return i10 != 0;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: j */
    public boolean mo32699j() {
        return true;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: k */
    public boolean mo32700k() {
        return this.f30120l;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: l */
    public boolean mo32701l() {
        return true;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: m */
    public boolean mo32702m() {
        return this.f30122n;
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: n */
    public void mo32669n(EditText editText) {
        this.f30116h = m32684D(editText);
        m32694I();
        this.f30128a.setErrorIconDrawable((Drawable) null);
        if (!C8035q.m32706a(editText) && this.f30124p.isTouchExplorationEnabled()) {
            C0400o0.m2303w0(this.f30131d, 2);
        }
        this.f30128a.setEndIconVisible(true);
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: o */
    public void mo32703o(View view, @NonNull C13038p c13038p) {
        if (!C8035q.m32706a(this.f30116h)) {
            c13038p.m49774l0(Spinner.class.getName());
        }
        if (c13038p.m49750V()) {
            c13038p.m49796x0(null);
        }
    }

    @Override // md.AbstractC8036r
    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: p */
    public void mo32704p(View view, @NonNull AccessibilityEvent accessibilityEvent) {
        if (!this.f30124p.isEnabled() || C8035q.m32706a(this.f30116h)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.f30122n && !this.f30116h.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            m32695J();
            m32696K();
        }
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: s */
    public void mo32671s() {
        m32685F();
        this.f30124p = (AccessibilityManager) this.f30130c.getSystemService("accessibility");
    }

    @Override // md.AbstractC8036r
    /* JADX INFO: renamed from: t */
    public boolean mo32705t() {
        return true;
    }

    @Override // md.AbstractC8036r
    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: u */
    public void mo32672u() {
        AutoCompleteTextView autoCompleteTextView = this.f30116h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (f30112s) {
                this.f30116h.setOnDismissListener(null);
            }
        }
    }
}
