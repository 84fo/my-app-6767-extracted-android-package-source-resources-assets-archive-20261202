package p436s3;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.core.view.C0359a;
import androidx.core.view.C0400o0;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import java.util.List;
import p519w1.C12406k;
import p580y2.C13038p;
import p580y2.C13039q;
import p580y2.C13040r;

/* JADX INFO: renamed from: s3.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10876a extends C0359a {

    /* JADX INFO: renamed from: n */
    public static final Rect f40283n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o */
    public static final C10877b.a<C13038p> f40284o = new a();

    /* JADX INFO: renamed from: p */
    public static final C10877b.b<C12406k<C13038p>, C13038p> f40285p = new b();

    /* JADX INFO: renamed from: h */
    public final AccessibilityManager f40290h;

    /* JADX INFO: renamed from: i */
    public final View f40291i;

    /* JADX INFO: renamed from: j */
    public c f40292j;

    /* JADX INFO: renamed from: d */
    public final Rect f40286d = new Rect();

    /* JADX INFO: renamed from: e */
    public final Rect f40287e = new Rect();

    /* JADX INFO: renamed from: f */
    public final Rect f40288f = new Rect();

    /* JADX INFO: renamed from: g */
    public final int[] f40289g = new int[2];

    /* JADX INFO: renamed from: k */
    public int f40293k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l */
    public int f40294l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m */
    public int f40295m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: s3.a$a */
    public class a implements C10877b.a<C13038p> {
        @Override // p436s3.C10877b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo42927a(C13038p c13038p, Rect rect) {
            c13038p.m49769j(rect);
        }
    }

    /* JADX INFO: renamed from: s3.a$b */
    public class b implements C10877b.b<C12406k<C13038p>, C13038p> {
        @Override // p436s3.C10877b.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C13038p mo42929a(C12406k<C13038p> c12406k, int i10) {
            return c12406k.m47917o(i10);
        }

        @Override // p436s3.C10877b.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int mo42930b(C12406k<C13038p> c12406k) {
            return c12406k.m47916l();
        }
    }

    /* JADX INFO: renamed from: s3.a$c */
    public class c extends C13039q {
        public c() {
        }

        @Override // p580y2.C13039q
        /* JADX INFO: renamed from: b */
        public C13038p mo42933b(int i10) {
            return C13038p.m49711a0(AbstractC10876a.this.m42903H(i10));
        }

        @Override // p580y2.C13039q
        /* JADX INFO: renamed from: d */
        public C13038p mo42934d(int i10) {
            int i11 = i10 == 2 ? AbstractC10876a.this.f40293k : AbstractC10876a.this.f40294l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return mo42933b(i11);
        }

        @Override // p580y2.C13039q
        /* JADX INFO: renamed from: f */
        public boolean mo42935f(int i10, int i11, Bundle bundle) {
            return AbstractC10876a.this.m42907P(i10, i11, bundle);
        }
    }

    public AbstractC10876a(@NonNull View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f40291i = view;
        this.f40290h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (C0400o0.m2304x(view) == 0) {
            C0400o0.m2303w0(view, 1);
        }
    }

    /* JADX INFO: renamed from: D */
    public static Rect m42898D(@NonNull View view, int i10, @NonNull Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i10 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i10 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    /* JADX INFO: renamed from: F */
    public static int m42899F(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    /* JADX INFO: renamed from: A */
    public final int m42900A() {
        return this.f40294l;
    }

    /* JADX INFO: renamed from: B */
    public abstract int mo12783B(float f10, float f11);

    /* JADX INFO: renamed from: C */
    public abstract void mo12784C(List<Integer> list);

    /* JADX INFO: renamed from: E */
    public final boolean m42901E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f40291i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f40291i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* JADX INFO: renamed from: G */
    public final boolean m42902G(int i10, Rect rect) {
        C13038p c13038p;
        C12406k<C13038p> c12406kM42925y = m42925y();
        int i11 = this.f40294l;
        C13038p c13038pM47912e = i11 == Integer.MIN_VALUE ? null : c12406kM42925y.m47912e(i11);
        if (i10 == 1 || i10 == 2) {
            c13038p = (C13038p) C10877b.m42939d(c12406kM42925y, f40285p, f40284o, c13038pM47912e, i10, C0400o0.m2308z(this.f40291i) == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i12 = this.f40294l;
            if (i12 != Integer.MIN_VALUE) {
                m42926z(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m42898D(this.f40291i, i10, rect2);
            }
            c13038p = (C13038p) C10877b.m42938c(c12406kM42925y, f40285p, f40284o, c13038pM47912e, rect2, i10);
        }
        return m42911T(c13038p != null ? c12406kM42925y.m47914i(c12406kM42925y.m47913f(c13038p)) : Integer.MIN_VALUE);
    }

    @NonNull
    /* JADX INFO: renamed from: H */
    public C13038p m42903H(int i10) {
        return i10 == -1 ? m42921u() : m42920t(i10);
    }

    /* JADX INFO: renamed from: I */
    public final void m42904I(boolean z10, int i10, Rect rect) {
        int i11 = this.f40294l;
        if (i11 != Integer.MIN_VALUE) {
            m42915o(i11);
        }
        if (z10) {
            m42902G(i10, rect);
        }
    }

    /* JADX INFO: renamed from: J */
    public abstract boolean mo12785J(int i10, int i11, Bundle bundle);

    /* JADX INFO: renamed from: K */
    public void m42905K(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: L */
    public void m42906L(int i10, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: M */
    public abstract void mo12786M(@NonNull C13038p c13038p);

    /* JADX INFO: renamed from: N */
    public abstract void mo12787N(int i10, @NonNull C13038p c13038p);

    /* JADX INFO: renamed from: O */
    public abstract void mo12788O(int i10, boolean z10);

    /* JADX INFO: renamed from: P */
    public boolean m42907P(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? m42908Q(i10, i11, bundle) : m42909R(i11, bundle);
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m42908Q(int i10, int i11, Bundle bundle) {
        if (i11 == 1) {
            return m42911T(i10);
        }
        if (i11 == 2) {
            return m42915o(i10);
        }
        if (i11 != 64) {
            return i11 != 128 ? mo12785J(i10, i11, bundle) : m42914n(i10);
        }
        return m42910S(i10);
    }

    /* JADX INFO: renamed from: R */
    public final boolean m42909R(int i10, Bundle bundle) {
        return C0400o0.m2261b0(this.f40291i, i10, bundle);
    }

    /* JADX INFO: renamed from: S */
    public final boolean m42910S(int i10) {
        int i11;
        if (!this.f40290h.isEnabled() || !this.f40290h.isTouchExplorationEnabled() || (i11 = this.f40293k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            m42914n(i11);
        }
        this.f40293k = i10;
        this.f40291i.invalidate();
        m42912U(i10, 32768);
        return true;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m42911T(int i10) {
        int i11;
        if ((!this.f40291i.isFocused() && !this.f40291i.requestFocus()) || (i11 = this.f40294l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            m42915o(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f40294l = i10;
        mo12788O(i10, true);
        m42912U(i10, 8);
        return true;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m42912U(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f40290h.isEnabled() || (parent = this.f40291i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f40291i, m42917q(i10, i11));
    }

    /* JADX INFO: renamed from: V */
    public final void m42913V(int i10) {
        int i11 = this.f40295m;
        if (i11 == i10) {
            return;
        }
        this.f40295m = i10;
        m42912U(i10, Barcode.FORMAT_ITF);
        m42912U(i11, Barcode.FORMAT_QR_CODE);
    }

    @Override // androidx.core.view.C0359a
    /* JADX INFO: renamed from: b */
    public C13039q mo2037b(View view) {
        if (this.f40292j == null) {
            this.f40292j = new c();
        }
        return this.f40292j;
    }

    @Override // androidx.core.view.C0359a
    /* JADX INFO: renamed from: f */
    public void mo2040f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo2040f(view, accessibilityEvent);
        m42905K(accessibilityEvent);
    }

    @Override // androidx.core.view.C0359a
    /* JADX INFO: renamed from: g */
    public void mo2041g(View view, C13038p c13038p) {
        super.mo2041g(view, c13038p);
        mo12786M(c13038p);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m42914n(int i10) {
        if (this.f40293k != i10) {
            return false;
        }
        this.f40293k = Integer.MIN_VALUE;
        this.f40291i.invalidate();
        m42912U(i10, 65536);
        return true;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m42915o(int i10) {
        if (this.f40294l != i10) {
            return false;
        }
        this.f40294l = Integer.MIN_VALUE;
        mo12788O(i10, false);
        m42912U(i10, 8);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m42916p() {
        int i10 = this.f40294l;
        return i10 != Integer.MIN_VALUE && mo12785J(i10, 16, null);
    }

    /* JADX INFO: renamed from: q */
    public final AccessibilityEvent m42917q(int i10, int i11) {
        return i10 != -1 ? m42918r(i10, i11) : m42919s(i11);
    }

    /* JADX INFO: renamed from: r */
    public final AccessibilityEvent m42918r(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        C13038p c13038pM42903H = m42903H(i10);
        accessibilityEventObtain.getText().add(c13038pM42903H.m49717B());
        accessibilityEventObtain.setContentDescription(c13038pM42903H.m49786s());
        accessibilityEventObtain.setScrollable(c13038pM42903H.m49748T());
        accessibilityEventObtain.setPassword(c13038pM42903H.m49747S());
        accessibilityEventObtain.setEnabled(c13038pM42903H.m49737L());
        accessibilityEventObtain.setChecked(c13038pM42903H.m49731I());
        m42906L(i10, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(c13038pM42903H.m49781p());
        C13040r.m49827c(accessibilityEventObtain, this.f40291i, i10);
        accessibilityEventObtain.setPackageName(this.f40291i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: s */
    public final AccessibilityEvent m42919s(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.f40291i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public final C13038p m42920t(int i10) {
        C13038p c13038pM49709Y = C13038p.m49709Y();
        c13038pM49709Y.m49785r0(true);
        c13038pM49709Y.m49789t0(true);
        c13038pM49709Y.m49774l0("android.view.View");
        Rect rect = f40283n;
        c13038pM49709Y.m49764g0(rect);
        c13038pM49709Y.m49766h0(rect);
        c13038pM49709Y.m49720C0(this.f40291i);
        mo12787N(i10, c13038pM49709Y);
        if (c13038pM49709Y.m49717B() == null && c13038pM49709Y.m49786s() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        c13038pM49709Y.m49769j(this.f40287e);
        if (this.f40287e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iM49765h = c13038pM49709Y.m49765h();
        if ((iM49765h & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iM49765h & Barcode.FORMAT_ITF) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        c13038pM49709Y.m49716A0(this.f40291i.getContext().getPackageName());
        c13038pM49709Y.m49732I0(this.f40291i, i10);
        if (this.f40293k == i10) {
            c13038pM49709Y.m49761e0(true);
            c13038pM49709Y.m49753a(Barcode.FORMAT_ITF);
        } else {
            c13038pM49709Y.m49761e0(false);
            c13038pM49709Y.m49753a(64);
        }
        boolean z10 = this.f40294l == i10;
        if (z10) {
            c13038pM49709Y.m49753a(2);
        } else if (c13038pM49709Y.m49741N()) {
            c13038pM49709Y.m49753a(1);
        }
        c13038pM49709Y.m49791u0(z10);
        this.f40291i.getLocationOnScreen(this.f40289g);
        c13038pM49709Y.m49771k(this.f40286d);
        if (this.f40286d.equals(rect)) {
            c13038pM49709Y.m49769j(this.f40286d);
            if (c13038pM49709Y.f47730b != -1) {
                C13038p c13038pM49709Y2 = C13038p.m49709Y();
                for (int i11 = c13038pM49709Y.f47730b; i11 != -1; i11 = c13038pM49709Y2.f47730b) {
                    c13038pM49709Y2.m49722D0(this.f40291i, -1);
                    c13038pM49709Y2.m49764g0(f40283n);
                    mo12787N(i11, c13038pM49709Y2);
                    c13038pM49709Y2.m49769j(this.f40287e);
                    Rect rect2 = this.f40286d;
                    Rect rect3 = this.f40287e;
                    rect2.offset(rect3.left, rect3.top);
                }
                c13038pM49709Y2.m49757c0();
            }
            this.f40286d.offset(this.f40289g[0] - this.f40291i.getScrollX(), this.f40289g[1] - this.f40291i.getScrollY());
        }
        if (this.f40291i.getLocalVisibleRect(this.f40288f)) {
            this.f40288f.offset(this.f40289g[0] - this.f40291i.getScrollX(), this.f40289g[1] - this.f40291i.getScrollY());
            if (this.f40286d.intersect(this.f40288f)) {
                c13038pM49709Y.m49766h0(this.f40286d);
                if (m42901E(this.f40286d)) {
                    c13038pM49709Y.m49740M0(true);
                }
            }
        }
        return c13038pM49709Y;
    }

    @NonNull
    /* JADX INFO: renamed from: u */
    public final C13038p m42921u() {
        C13038p c13038pM49710Z = C13038p.m49710Z(this.f40291i);
        C0400o0.m2257Z(this.f40291i, c13038pM49710Z);
        ArrayList arrayList = new ArrayList();
        mo12784C(arrayList);
        if (c13038pM49710Z.m49779o() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            c13038pM49710Z.m49756c(this.f40291i, ((Integer) arrayList.get(i10)).intValue());
        }
        return c13038pM49710Z;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m42922v(@NonNull MotionEvent motionEvent) {
        if (this.f40290h.isEnabled() && this.f40290h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f40295m == Integer.MIN_VALUE) {
                    return false;
                }
                m42913V(Integer.MIN_VALUE);
                return true;
            }
            int iMo12783B = mo12783B(motionEvent.getX(), motionEvent.getY());
            m42913V(iMo12783B);
            if (iMo12783B != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX INFO: renamed from: w */
    public final boolean m42923w(@NonNull KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iM42899F = m42899F(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && m42902G(iM42899F, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                m42916p();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    m42916p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return m42902G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m42902G(1, null);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final int m42924x() {
        return this.f40293k;
    }

    /* JADX INFO: renamed from: y */
    public final C12406k<C13038p> m42925y() {
        ArrayList arrayList = new ArrayList();
        mo12784C(arrayList);
        C12406k<C13038p> c12406k = new C12406k<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            c12406k.m47915k(arrayList.get(i10).intValue(), m42920t(arrayList.get(i10).intValue()));
        }
        return c12406k;
    }

    /* JADX INFO: renamed from: z */
    public final void m42926z(int i10, Rect rect) {
        m42903H(i10).m49769j(rect);
    }
}
