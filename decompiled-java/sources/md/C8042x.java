package md;

import android.annotation.SuppressLint;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0397n;
import androidx.core.view.C0400o0;
import bd.C1203r;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import p065d3.C3552i;
import p129fd.C5155c;
import p217jc.C6835d;
import p217jc.C6837f;
import p217jc.C6839h;
import p217jc.C6842k;
import p371q.C10154b1;
import p371q.C10156c0;
import p580y2.C13038p;

/* JADX INFO: renamed from: md.x */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
public class C8042x extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f30170a;

    /* JADX INFO: renamed from: b */
    public final TextView f30171b;

    /* JADX INFO: renamed from: c */
    public CharSequence f30172c;

    /* JADX INFO: renamed from: d */
    public final CheckableImageButton f30173d;

    /* JADX INFO: renamed from: e */
    public ColorStateList f30174e;

    /* JADX INFO: renamed from: f */
    public PorterDuff.Mode f30175f;

    /* JADX INFO: renamed from: g */
    public int f30176g;

    /* JADX INFO: renamed from: h */
    @NonNull
    public ImageView.ScaleType f30177h;

    /* JADX INFO: renamed from: i */
    public View.OnLongClickListener f30178i;

    /* JADX INFO: renamed from: j */
    public boolean f30179j;

    public C8042x(TextInputLayout textInputLayout, C10154b1 c10154b1) {
        super(textInputLayout.getContext());
        this.f30170a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(C6839h.f26480f, (ViewGroup) this, false);
        this.f30173d = checkableImageButton;
        C8037s.m32713e(checkableImageButton);
        C10156c0 c10156c0 = new C10156c0(getContext());
        this.f30171b = c10156c0;
        m32779j(c10154b1);
        m32778i(c10154b1);
        addView(checkableImageButton);
        addView(c10156c0);
    }

    /* JADX INFO: renamed from: A */
    public void m32767A(@NonNull C13038p c13038p) {
        if (this.f30171b.getVisibility() != 0) {
            c13038p.m49738L0(this.f30173d);
        } else {
            c13038p.m49798y0(this.f30171b);
            c13038p.m49738L0(this.f30171b);
        }
    }

    /* JADX INFO: renamed from: B */
    public void m32768B() {
        EditText editText = this.f30170a.f10657d;
        if (editText == null) {
            return;
        }
        C0400o0.m2224B0(this.f30171b, m32780k() ? 0 : C0400o0.m2229E(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(C6835d.f26356K), editText.getCompoundPaddingBottom());
    }

    /* JADX INFO: renamed from: C */
    public final void m32769C() {
        int i10 = (this.f30172c == null || this.f30179j) ? 8 : 0;
        setVisibility((this.f30173d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f30171b.setVisibility(i10);
        this.f30170a.m13513o0();
    }

    /* JADX INFO: renamed from: a */
    public CharSequence m32770a() {
        return this.f30172c;
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m32771b() {
        return this.f30171b.getTextColors();
    }

    /* JADX INFO: renamed from: c */
    public int m32772c() {
        return C0400o0.m2229E(this) + C0400o0.m2229E(this.f30171b) + (m32780k() ? this.f30173d.getMeasuredWidth() + C0397n.m2217a((ViewGroup.MarginLayoutParams) this.f30173d.getLayoutParams()) : 0);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public TextView m32773d() {
        return this.f30171b;
    }

    /* JADX INFO: renamed from: e */
    public CharSequence m32774e() {
        return this.f30173d.getContentDescription();
    }

    /* JADX INFO: renamed from: f */
    public Drawable m32775f() {
        return this.f30173d.getDrawable();
    }

    /* JADX INFO: renamed from: g */
    public int m32776g() {
        return this.f30176g;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public ImageView.ScaleType m32777h() {
        return this.f30177h;
    }

    /* JADX INFO: renamed from: i */
    public final void m32778i(C10154b1 c10154b1) {
        this.f30171b.setVisibility(8);
        this.f30171b.setId(C6837f.f26442T);
        this.f30171b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        C0400o0.m2287o0(this.f30171b, 1);
        m32784o(c10154b1.m40559n(C6842k.f26595E7, 0));
        if (c10154b1.m40564s(C6842k.f26604F7)) {
            m32785p(c10154b1.m40548c(C6842k.f26604F7));
        }
        m32783n(c10154b1.m40561p(C6842k.f26586D7));
    }

    /* JADX INFO: renamed from: j */
    public final void m32779j(C10154b1 c10154b1) {
        if (C5155c.m24061g(getContext())) {
            C0397n.m2219c((ViewGroup.MarginLayoutParams) this.f30173d.getLayoutParams(), 0);
        }
        m32790u(null);
        m32791v(null);
        if (c10154b1.m40564s(C6842k.f26658L7)) {
            this.f30174e = C5155c.m24056b(getContext(), c10154b1, C6842k.f26658L7);
        }
        if (c10154b1.m40564s(C6842k.f26667M7)) {
            this.f30175f = C1203r.m6602i(c10154b1.m40556k(C6842k.f26667M7, -1), null);
        }
        if (c10154b1.m40564s(C6842k.f26631I7)) {
            m32788s(c10154b1.m40552g(C6842k.f26631I7));
            if (c10154b1.m40564s(C6842k.f26622H7)) {
                m32787r(c10154b1.m40561p(C6842k.f26622H7));
            }
            m32786q(c10154b1.m40546a(C6842k.f26613G7, true));
        }
        m32789t(c10154b1.m40551f(C6842k.f26640J7, getResources().getDimensionPixelSize(C6835d.f26377c0)));
        if (c10154b1.m40564s(C6842k.f26649K7)) {
            m32792w(C8037s.m32710b(c10154b1.m40556k(C6842k.f26649K7, -1)));
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m32780k() {
        return this.f30173d.getVisibility() == 0;
    }

    /* JADX INFO: renamed from: l */
    public void m32781l(boolean z10) {
        this.f30179j = z10;
        m32769C();
    }

    /* JADX INFO: renamed from: m */
    public void m32782m() {
        C8037s.m32712d(this.f30170a, this.f30173d, this.f30174e);
    }

    /* JADX INFO: renamed from: n */
    public void m32783n(CharSequence charSequence) {
        this.f30172c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f30171b.setText(charSequence);
        m32769C();
    }

    /* JADX INFO: renamed from: o */
    public void m32784o(int i10) {
        C3552i.m18849s(this.f30171b, i10);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        m32768B();
    }

    /* JADX INFO: renamed from: p */
    public void m32785p(@NonNull ColorStateList colorStateList) {
        this.f30171b.setTextColor(colorStateList);
    }

    /* JADX INFO: renamed from: q */
    public void m32786q(boolean z10) {
        this.f30173d.setCheckable(z10);
    }

    /* JADX INFO: renamed from: r */
    public void m32787r(CharSequence charSequence) {
        if (m32774e() != charSequence) {
            this.f30173d.setContentDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m32788s(Drawable drawable) {
        this.f30173d.setImageDrawable(drawable);
        if (drawable != null) {
            C8037s.m32709a(this.f30170a, this.f30173d, this.f30174e, this.f30175f);
            m32795z(true);
            m32782m();
        } else {
            m32795z(false);
            m32790u(null);
            m32791v(null);
            m32787r(null);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m32789t(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.f30176g) {
            this.f30176g = i10;
            C8037s.m32715g(this.f30173d, i10);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m32790u(View.OnClickListener onClickListener) {
        C8037s.m32716h(this.f30173d, onClickListener, this.f30178i);
    }

    /* JADX INFO: renamed from: v */
    public void m32791v(View.OnLongClickListener onLongClickListener) {
        this.f30178i = onLongClickListener;
        C8037s.m32717i(this.f30173d, onLongClickListener);
    }

    /* JADX INFO: renamed from: w */
    public void m32792w(@NonNull ImageView.ScaleType scaleType) {
        this.f30177h = scaleType;
        C8037s.m32718j(this.f30173d, scaleType);
    }

    /* JADX INFO: renamed from: x */
    public void m32793x(ColorStateList colorStateList) {
        if (this.f30174e != colorStateList) {
            this.f30174e = colorStateList;
            C8037s.m32709a(this.f30170a, this.f30173d, colorStateList, this.f30175f);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m32794y(PorterDuff.Mode mode) {
        if (this.f30175f != mode) {
            this.f30175f = mode;
            C8037s.m32709a(this.f30170a, this.f30173d, this.f30174e, mode);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m32795z(boolean z10) {
        if (m32780k() != z10) {
            this.f30173d.setVisibility(z10 ? 0 : 8);
            m32768B();
            m32769C();
        }
    }
}
