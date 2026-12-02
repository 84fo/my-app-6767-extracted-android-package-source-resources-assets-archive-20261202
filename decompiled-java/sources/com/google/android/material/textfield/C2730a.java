package com.google.android.material.textfield;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0397n;
import androidx.core.view.C0400o0;
import bd.C1199n;
import bd.C1203r;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import md.AbstractC8036r;
import md.C8024f;
import md.C8025g;
import md.C8034p;
import md.C8037s;
import md.C8039u;
import md.C8041w;
import p065d3.C3552i;
import p129fd.C5155c;
import p217jc.C6835d;
import p217jc.C6837f;
import p217jc.C6839h;
import p217jc.C6840i;
import p217jc.C6842k;
import p232k.C6936a;
import p371q.C10154b1;
import p371q.C10156c0;
import p374q2.C10220a;
import p580y2.C13025c;

/* JADX INFO: renamed from: com.google.android.material.textfield.a */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class C2730a extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f10711a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f10712b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final CheckableImageButton f10713c;

    /* JADX INFO: renamed from: d */
    public ColorStateList f10714d;

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode f10715e;

    /* JADX INFO: renamed from: f */
    public View.OnLongClickListener f10716f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final CheckableImageButton f10717g;

    /* JADX INFO: renamed from: h */
    public final d f10718h;

    /* JADX INFO: renamed from: i */
    public int f10719i;

    /* JADX INFO: renamed from: j */
    public final LinkedHashSet<TextInputLayout.InterfaceC2728g> f10720j;

    /* JADX INFO: renamed from: k */
    public ColorStateList f10721k;

    /* JADX INFO: renamed from: l */
    public PorterDuff.Mode f10722l;

    /* JADX INFO: renamed from: m */
    public int f10723m;

    /* JADX INFO: renamed from: n */
    @NonNull
    public ImageView.ScaleType f10724n;

    /* JADX INFO: renamed from: o */
    public View.OnLongClickListener f10725o;

    /* JADX INFO: renamed from: p */
    public CharSequence f10726p;

    /* JADX INFO: renamed from: q */
    @NonNull
    public final TextView f10727q;

    /* JADX INFO: renamed from: r */
    public boolean f10728r;

    /* JADX INFO: renamed from: s */
    public EditText f10729s;

    /* JADX INFO: renamed from: t */
    public final AccessibilityManager f10730t;

    /* JADX INFO: renamed from: u */
    public C13025c.a f10731u;

    /* JADX INFO: renamed from: v */
    public final TextWatcher f10732v;

    /* JADX INFO: renamed from: w */
    public final TextInputLayout.InterfaceC2727f f10733w;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a */
    public class a extends C1199n {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C2730a.this.m13592m().mo32663a(editable);
        }

        @Override // bd.C1199n, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            C2730a.this.m13592m().mo32707b(charSequence, i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$b */
    public class b implements TextInputLayout.InterfaceC2727f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC2727f
        /* JADX INFO: renamed from: a */
        public void mo13537a(@NonNull TextInputLayout textInputLayout) {
            if (C2730a.this.f10729s == textInputLayout.getEditText()) {
                return;
            }
            if (C2730a.this.f10729s != null) {
                C2730a.this.f10729s.removeTextChangedListener(C2730a.this.f10732v);
                if (C2730a.this.f10729s.getOnFocusChangeListener() == C2730a.this.m13592m().mo32666e()) {
                    C2730a.this.f10729s.setOnFocusChangeListener(null);
                }
            }
            C2730a.this.f10729s = textInputLayout.getEditText();
            if (C2730a.this.f10729s != null) {
                C2730a.this.f10729s.addTextChangedListener(C2730a.this.f10732v);
            }
            C2730a.this.m13592m().mo32669n(C2730a.this.f10729s);
            C2730a c2730a = C2730a.this;
            c2730a.m13583h0(c2730a.m13592m());
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$c */
    public class c implements View.OnAttachStateChangeListener {
        public c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            C2730a.this.m13580g();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            C2730a.this.m13560M();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public final SparseArray<AbstractC8036r> f10737a = new SparseArray<>();

        /* JADX INFO: renamed from: b */
        public final C2730a f10738b;

        /* JADX INFO: renamed from: c */
        public final int f10739c;

        /* JADX INFO: renamed from: d */
        public final int f10740d;

        public d(C2730a c2730a, C10154b1 c10154b1) {
            this.f10738b = c2730a;
            this.f10739c = c10154b1.m40559n(C6842k.f26774Y6, 0);
            this.f10740d = c10154b1.m40559n(C6842k.f26994w7, 0);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC8036r m13620b(int i10) {
            if (i10 == -1) {
                return new C8025g(this.f10738b);
            }
            if (i10 == 0) {
                return new C8039u(this.f10738b);
            }
            if (i10 == 1) {
                return new C8041w(this.f10738b, this.f10740d);
            }
            if (i10 == 2) {
                return new C8024f(this.f10738b);
            }
            if (i10 == 3) {
                return new C8034p(this.f10738b);
            }
            throw new IllegalArgumentException("Invalid end icon mode: " + i10);
        }

        /* JADX INFO: renamed from: c */
        public AbstractC8036r m13621c(int i10) {
            AbstractC8036r abstractC8036r = this.f10737a.get(i10);
            if (abstractC8036r != null) {
                return abstractC8036r;
            }
            AbstractC8036r abstractC8036rM13620b = m13620b(i10);
            this.f10737a.append(i10, abstractC8036rM13620b);
            return abstractC8036rM13620b;
        }
    }

    public C2730a(TextInputLayout textInputLayout, C10154b1 c10154b1) {
        super(textInputLayout.getContext());
        this.f10719i = 0;
        this.f10720j = new LinkedHashSet<>();
        this.f10732v = new a();
        b bVar = new b();
        this.f10733w = bVar;
        this.f10730t = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f10711a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f10712b = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        CheckableImageButton checkableImageButtonM13584i = m13584i(this, layoutInflaterFrom, C6837f.f26437O);
        this.f10713c = checkableImageButtonM13584i;
        CheckableImageButton checkableImageButtonM13584i2 = m13584i(frameLayout, layoutInflaterFrom, C6837f.f26436N);
        this.f10717g = checkableImageButtonM13584i2;
        this.f10718h = new d(this, c10154b1);
        C10156c0 c10156c0 = new C10156c0(getContext());
        this.f10727q = c10156c0;
        m13550C(c10154b1);
        m13549B(c10154b1);
        m13551D(c10154b1);
        frameLayout.addView(checkableImageButtonM13584i2);
        addView(c10156c0);
        addView(frameLayout);
        addView(checkableImageButtonM13584i);
        textInputLayout.m13501i(bVar);
        addOnAttachStateChangeListener(new c());
    }

    /* JADX INFO: renamed from: A */
    public boolean m13548A() {
        return this.f10719i != 0;
    }

    /* JADX INFO: renamed from: B */
    public final void m13549B(C10154b1 c10154b1) {
        if (!c10154b1.m40564s(C6842k.f27003x7)) {
            if (c10154b1.m40564s(C6842k.f26813c7)) {
                this.f10721k = C5155c.m24056b(getContext(), c10154b1, C6842k.f26813c7);
            }
            if (c10154b1.m40564s(C6842k.f26823d7)) {
                this.f10722l = C1203r.m6602i(c10154b1.m40556k(C6842k.f26823d7, -1), null);
            }
        }
        if (c10154b1.m40564s(C6842k.f26793a7)) {
            m13568U(c10154b1.m40556k(C6842k.f26793a7, 0));
            if (c10154b1.m40564s(C6842k.f26765X6)) {
                m13564Q(c10154b1.m40561p(C6842k.f26765X6));
            }
            m13562O(c10154b1.m40546a(C6842k.f26756W6, true));
        } else if (c10154b1.m40564s(C6842k.f27003x7)) {
            if (c10154b1.m40564s(C6842k.f27012y7)) {
                this.f10721k = C5155c.m24056b(getContext(), c10154b1, C6842k.f27012y7);
            }
            if (c10154b1.m40564s(C6842k.f27021z7)) {
                this.f10722l = C1203r.m6602i(c10154b1.m40556k(C6842k.f27021z7, -1), null);
            }
            m13568U(c10154b1.m40546a(C6842k.f27003x7, false) ? 1 : 0);
            m13564Q(c10154b1.m40561p(C6842k.f26985v7));
        }
        m13567T(c10154b1.m40551f(C6842k.f26783Z6, getResources().getDimensionPixelSize(C6835d.f26377c0)));
        if (c10154b1.m40564s(C6842k.f26803b7)) {
            m13571X(C8037s.m32710b(c10154b1.m40556k(C6842k.f26803b7, -1)));
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m13550C(C10154b1 c10154b1) {
        if (c10154b1.m40564s(C6842k.f26868i7)) {
            this.f10714d = C5155c.m24056b(getContext(), c10154b1, C6842k.f26868i7);
        }
        if (c10154b1.m40564s(C6842k.f26877j7)) {
            this.f10715e = C1203r.m6602i(c10154b1.m40556k(C6842k.f26877j7, -1), null);
        }
        if (c10154b1.m40564s(C6842k.f26859h7)) {
            m13576c0(c10154b1.m40552g(C6842k.f26859h7));
        }
        this.f10713c.setContentDescription(getResources().getText(C6840i.f26503f));
        C0400o0.m2303w0(this.f10713c, 2);
        this.f10713c.setClickable(false);
        this.f10713c.setPressable(false);
        this.f10713c.setFocusable(false);
    }

    /* JADX INFO: renamed from: D */
    public final void m13551D(C10154b1 c10154b1) {
        this.f10727q.setVisibility(8);
        this.f10727q.setId(C6837f.f26443U);
        this.f10727q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 80.0f));
        C0400o0.m2287o0(this.f10727q, 1);
        m13601q0(c10154b1.m40559n(C6842k.f26685O7, 0));
        if (c10154b1.m40564s(C6842k.f26694P7)) {
            m13603r0(c10154b1.m40548c(C6842k.f26694P7));
        }
        m13599p0(c10154b1.m40561p(C6842k.f26676N7));
    }

    /* JADX INFO: renamed from: E */
    public boolean m13552E() {
        return m13548A() && this.f10717g.isChecked();
    }

    /* JADX INFO: renamed from: F */
    public boolean m13553F() {
        return this.f10712b.getVisibility() == 0 && this.f10717g.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: G */
    public boolean m13554G() {
        return this.f10713c.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: H */
    public void m13555H(boolean z10) {
        this.f10728r = z10;
        m13617y0();
    }

    /* JADX INFO: renamed from: I */
    public void m13556I() {
        m13613w0();
        m13558K();
        m13557J();
        if (m13592m().mo32705t()) {
            m13609u0(this.f10711a.m13496d0());
        }
    }

    /* JADX INFO: renamed from: J */
    public void m13557J() {
        C8037s.m32712d(this.f10711a, this.f10717g, this.f10721k);
    }

    /* JADX INFO: renamed from: K */
    public void m13558K() {
        C8037s.m32712d(this.f10711a, this.f10713c, this.f10714d);
    }

    /* JADX INFO: renamed from: L */
    public void m13559L(boolean z10) {
        boolean z11;
        boolean zIsActivated;
        boolean zIsChecked;
        AbstractC8036r abstractC8036rM13592m = m13592m();
        boolean z12 = true;
        if (!abstractC8036rM13592m.mo32701l() || (zIsChecked = this.f10717g.isChecked()) == abstractC8036rM13592m.mo32702m()) {
            z11 = false;
        } else {
            this.f10717g.setChecked(!zIsChecked);
            z11 = true;
        }
        if (!abstractC8036rM13592m.mo32699j() || (zIsActivated = this.f10717g.isActivated()) == abstractC8036rM13592m.mo32700k()) {
            z12 = z11;
        } else {
            m13561N(!zIsActivated);
        }
        if (z10 || z12) {
            m13557J();
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m13560M() {
        AccessibilityManager accessibilityManager;
        C13025c.a aVar = this.f10731u;
        if (aVar == null || (accessibilityManager = this.f10730t) == null) {
            return;
        }
        C13025c.m49695b(accessibilityManager, aVar);
    }

    /* JADX INFO: renamed from: N */
    public void m13561N(boolean z10) {
        this.f10717g.setActivated(z10);
    }

    /* JADX INFO: renamed from: O */
    public void m13562O(boolean z10) {
        this.f10717g.setCheckable(z10);
    }

    /* JADX INFO: renamed from: P */
    public void m13563P(int i10) {
        m13564Q(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: renamed from: Q */
    public void m13564Q(CharSequence charSequence) {
        if (m13590l() != charSequence) {
            this.f10717g.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: R */
    public void m13565R(int i10) {
        m13566S(i10 != 0 ? C6936a.m29095b(getContext(), i10) : null);
    }

    /* JADX INFO: renamed from: S */
    public void m13566S(Drawable drawable) {
        this.f10717g.setImageDrawable(drawable);
        if (drawable != null) {
            C8037s.m32709a(this.f10711a, this.f10717g, this.f10721k, this.f10722l);
            m13557J();
        }
    }

    /* JADX INFO: renamed from: T */
    public void m13567T(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i10 != this.f10723m) {
            this.f10723m = i10;
            C8037s.m32715g(this.f10717g, i10);
            C8037s.m32715g(this.f10713c, i10);
        }
    }

    /* JADX INFO: renamed from: U */
    public void m13568U(int i10) {
        if (this.f10719i == i10) {
            return;
        }
        m13607t0(m13592m());
        int i11 = this.f10719i;
        this.f10719i = i10;
        m13586j(i11);
        m13574a0(i10 != 0);
        AbstractC8036r abstractC8036rM13592m = m13592m();
        m13565R(m13606t(abstractC8036rM13592m));
        m13563P(abstractC8036rM13592m.mo32664c());
        m13562O(abstractC8036rM13592m.mo32701l());
        if (!abstractC8036rM13592m.mo32698i(this.f10711a.getBoxBackgroundMode())) {
            throw new IllegalStateException("The current box background mode " + this.f10711a.getBoxBackgroundMode() + " is not supported by the end icon mode " + i10);
        }
        m13605s0(abstractC8036rM13592m);
        m13569V(abstractC8036rM13592m.mo32667f());
        EditText editText = this.f10729s;
        if (editText != null) {
            abstractC8036rM13592m.mo32669n(editText);
            m13583h0(abstractC8036rM13592m);
        }
        C8037s.m32709a(this.f10711a, this.f10717g, this.f10721k, this.f10722l);
        m13559L(true);
    }

    /* JADX INFO: renamed from: V */
    public void m13569V(View.OnClickListener onClickListener) {
        C8037s.m32716h(this.f10717g, onClickListener, this.f10725o);
    }

    /* JADX INFO: renamed from: W */
    public void m13570W(View.OnLongClickListener onLongClickListener) {
        this.f10725o = onLongClickListener;
        C8037s.m32717i(this.f10717g, onLongClickListener);
    }

    /* JADX INFO: renamed from: X */
    public void m13571X(@NonNull ImageView.ScaleType scaleType) {
        this.f10724n = scaleType;
        C8037s.m32718j(this.f10717g, scaleType);
        C8037s.m32718j(this.f10713c, scaleType);
    }

    /* JADX INFO: renamed from: Y */
    public void m13572Y(ColorStateList colorStateList) {
        if (this.f10721k != colorStateList) {
            this.f10721k = colorStateList;
            C8037s.m32709a(this.f10711a, this.f10717g, colorStateList, this.f10722l);
        }
    }

    /* JADX INFO: renamed from: Z */
    public void m13573Z(PorterDuff.Mode mode) {
        if (this.f10722l != mode) {
            this.f10722l = mode;
            C8037s.m32709a(this.f10711a, this.f10717g, this.f10721k, mode);
        }
    }

    /* JADX INFO: renamed from: a0 */
    public void m13574a0(boolean z10) {
        if (m13553F() != z10) {
            this.f10717g.setVisibility(z10 ? 0 : 8);
            m13611v0();
            m13615x0();
            this.f10711a.m13513o0();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m13575b0(int i10) {
        m13576c0(i10 != 0 ? C6936a.m29095b(getContext(), i10) : null);
        m13558K();
    }

    /* JADX INFO: renamed from: c0 */
    public void m13576c0(Drawable drawable) {
        this.f10713c.setImageDrawable(drawable);
        m13613w0();
        C8037s.m32709a(this.f10711a, this.f10713c, this.f10714d, this.f10715e);
    }

    /* JADX INFO: renamed from: d0 */
    public void m13577d0(View.OnClickListener onClickListener) {
        C8037s.m32716h(this.f10713c, onClickListener, this.f10716f);
    }

    /* JADX INFO: renamed from: e0 */
    public void m13578e0(View.OnLongClickListener onLongClickListener) {
        this.f10716f = onLongClickListener;
        C8037s.m32717i(this.f10713c, onLongClickListener);
    }

    /* JADX INFO: renamed from: f0 */
    public void m13579f0(ColorStateList colorStateList) {
        if (this.f10714d != colorStateList) {
            this.f10714d = colorStateList;
            C8037s.m32709a(this.f10711a, this.f10713c, colorStateList, this.f10715e);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m13580g() {
        if (this.f10731u == null || this.f10730t == null || !C0400o0.m2248Q(this)) {
            return;
        }
        C13025c.m49694a(this.f10730t, this.f10731u);
    }

    /* JADX INFO: renamed from: g0 */
    public void m13581g0(PorterDuff.Mode mode) {
        if (this.f10715e != mode) {
            this.f10715e = mode;
            C8037s.m32709a(this.f10711a, this.f10713c, this.f10714d, mode);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m13582h() {
        this.f10717g.performClick();
        this.f10717g.jumpDrawablesToCurrentState();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m13583h0(AbstractC8036r abstractC8036r) {
        if (this.f10729s == null) {
            return;
        }
        if (abstractC8036r.mo32666e() != null) {
            this.f10729s.setOnFocusChangeListener(abstractC8036r.mo32666e());
        }
        if (abstractC8036r.mo32668g() != null) {
            this.f10717g.setOnFocusChangeListener(abstractC8036r.mo32668g());
        }
    }

    /* JADX INFO: renamed from: i */
    public final CheckableImageButton m13584i(ViewGroup viewGroup, LayoutInflater layoutInflater, int i10) {
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflater.inflate(C6839h.f26479e, viewGroup, false);
        checkableImageButton.setId(i10);
        C8037s.m32713e(checkableImageButton);
        if (C5155c.m24061g(getContext())) {
            C0397n.m2220d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), 0);
        }
        return checkableImageButton;
    }

    /* JADX INFO: renamed from: i0 */
    public void m13585i0(int i10) {
        m13587j0(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: renamed from: j */
    public final void m13586j(int i10) {
        Iterator<TextInputLayout.InterfaceC2728g> it = this.f10720j.iterator();
        while (it.hasNext()) {
            it.next().m13538a(this.f10711a, i10);
        }
    }

    /* JADX INFO: renamed from: j0 */
    public void m13587j0(CharSequence charSequence) {
        this.f10717g.setContentDescription(charSequence);
    }

    /* JADX INFO: renamed from: k */
    public CheckableImageButton m13588k() {
        if (m13554G()) {
            return this.f10713c;
        }
        if (m13548A() && m13553F()) {
            return this.f10717g;
        }
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public void m13589k0(int i10) {
        m13591l0(i10 != 0 ? C6936a.m29095b(getContext(), i10) : null);
    }

    /* JADX INFO: renamed from: l */
    public CharSequence m13590l() {
        return this.f10717g.getContentDescription();
    }

    /* JADX INFO: renamed from: l0 */
    public void m13591l0(Drawable drawable) {
        this.f10717g.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: m */
    public AbstractC8036r m13592m() {
        return this.f10718h.m13621c(this.f10719i);
    }

    /* JADX INFO: renamed from: m0 */
    public void m13593m0(boolean z10) {
        if (z10 && this.f10719i != 1) {
            m13568U(1);
        } else {
            if (z10) {
                return;
            }
            m13568U(0);
        }
    }

    /* JADX INFO: renamed from: n */
    public Drawable m13594n() {
        return this.f10717g.getDrawable();
    }

    /* JADX INFO: renamed from: n0 */
    public void m13595n0(ColorStateList colorStateList) {
        this.f10721k = colorStateList;
        C8037s.m32709a(this.f10711a, this.f10717g, colorStateList, this.f10722l);
    }

    /* JADX INFO: renamed from: o */
    public int m13596o() {
        return this.f10723m;
    }

    /* JADX INFO: renamed from: o0 */
    public void m13597o0(PorterDuff.Mode mode) {
        this.f10722l = mode;
        C8037s.m32709a(this.f10711a, this.f10717g, this.f10721k, mode);
    }

    /* JADX INFO: renamed from: p */
    public int m13598p() {
        return this.f10719i;
    }

    /* JADX INFO: renamed from: p0 */
    public void m13599p0(CharSequence charSequence) {
        this.f10726p = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f10727q.setText(charSequence);
        m13617y0();
    }

    @NonNull
    /* JADX INFO: renamed from: q */
    public ImageView.ScaleType m13600q() {
        return this.f10724n;
    }

    /* JADX INFO: renamed from: q0 */
    public void m13601q0(int i10) {
        C3552i.m18849s(this.f10727q, i10);
    }

    /* JADX INFO: renamed from: r */
    public CheckableImageButton m13602r() {
        return this.f10717g;
    }

    /* JADX INFO: renamed from: r0 */
    public void m13603r0(@NonNull ColorStateList colorStateList) {
        this.f10727q.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: s */
    public Drawable m13604s() {
        return this.f10713c.getDrawable();
    }

    /* JADX INFO: renamed from: s0 */
    public final void m13605s0(@NonNull AbstractC8036r abstractC8036r) {
        abstractC8036r.mo32671s();
        this.f10731u = abstractC8036r.mo32697h();
        m13580g();
    }

    /* JADX INFO: renamed from: t */
    public final int m13606t(AbstractC8036r abstractC8036r) {
        int i10 = this.f10718h.f10739c;
        return i10 == 0 ? abstractC8036r.mo32665d() : i10;
    }

    /* JADX INFO: renamed from: t0 */
    public final void m13607t0(@NonNull AbstractC8036r abstractC8036r) {
        m13560M();
        this.f10731u = null;
        abstractC8036r.mo32672u();
    }

    /* JADX INFO: renamed from: u */
    public CharSequence m13608u() {
        return this.f10717g.getContentDescription();
    }

    /* JADX INFO: renamed from: u0 */
    public final void m13609u0(boolean z10) {
        if (!z10 || m13594n() == null) {
            C8037s.m32709a(this.f10711a, this.f10717g, this.f10721k, this.f10722l);
            return;
        }
        Drawable drawableMutate = C10220a.m40955r(m13594n()).mutate();
        C10220a.m40951n(drawableMutate, this.f10711a.getErrorCurrentTextColors());
        this.f10717g.setImageDrawable(drawableMutate);
    }

    /* JADX INFO: renamed from: v */
    public Drawable m13610v() {
        return this.f10717g.getDrawable();
    }

    /* JADX INFO: renamed from: v0 */
    public final void m13611v0() {
        this.f10712b.setVisibility((this.f10717g.getVisibility() != 0 || m13554G()) ? 8 : 0);
        setVisibility((m13553F() || m13554G() || ((this.f10726p == null || this.f10728r) ? '\b' : (char) 0) == 0) ? 0 : 8);
    }

    /* JADX INFO: renamed from: w */
    public CharSequence m13612w() {
        return this.f10726p;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m13613w0() {
        this.f10713c.setVisibility(m13604s() != null && this.f10711a.m13481N() && this.f10711a.m13496d0() ? 0 : 8);
        m13611v0();
        m13615x0();
        if (m13548A()) {
            return;
        }
        this.f10711a.m13513o0();
    }

    /* JADX INFO: renamed from: x */
    public ColorStateList m13614x() {
        return this.f10727q.getTextColors();
    }

    /* JADX INFO: renamed from: x0 */
    public void m13615x0() {
        if (this.f10711a.f10657d == null) {
            return;
        }
        C0400o0.m2224B0(this.f10727q, getContext().getResources().getDimensionPixelSize(C6835d.f26356K), this.f10711a.f10657d.getPaddingTop(), (m13553F() || m13554G()) ? 0 : C0400o0.m2227D(this.f10711a.f10657d), this.f10711a.f10657d.getPaddingBottom());
    }

    /* JADX INFO: renamed from: y */
    public int m13616y() {
        return C0400o0.m2227D(this) + C0400o0.m2227D(this.f10727q) + ((m13553F() || m13554G()) ? this.f10717g.getMeasuredWidth() + C0397n.m2218b((ViewGroup.MarginLayoutParams) this.f10717g.getLayoutParams()) : 0);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m13617y0() {
        int visibility = this.f10727q.getVisibility();
        int i10 = (this.f10726p == null || this.f10728r) ? 8 : 0;
        if (visibility != i10) {
            m13592m().mo32670q(i10 == 0);
        }
        m13611v0();
        this.f10727q.setVisibility(i10);
        this.f10711a.m13513o0();
    }

    /* JADX INFO: renamed from: z */
    public TextView m13618z() {
        return this.f10727q;
    }
}
