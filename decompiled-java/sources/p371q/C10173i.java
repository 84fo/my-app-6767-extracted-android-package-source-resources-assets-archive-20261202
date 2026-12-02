package p371q;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import p065d3.C3546c;
import p183i.C6375j;
import p232k.C6936a;
import p374q2.C10220a;

/* JADX INFO: renamed from: q.i */
/* JADX INFO: loaded from: classes.dex */
public class C10173i {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CheckedTextView f38244a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f38245b = null;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f38246c = null;

    /* JADX INFO: renamed from: d */
    public boolean f38247d = false;

    /* JADX INFO: renamed from: e */
    public boolean f38248e = false;

    /* JADX INFO: renamed from: f */
    public boolean f38249f;

    public C10173i(@NonNull CheckedTextView checkedTextView) {
        this.f38244a = checkedTextView;
    }

    /* JADX INFO: renamed from: a */
    public void m40659a() {
        Drawable drawableM18795a = C3546c.m18795a(this.f38244a);
        if (drawableM18795a != null) {
            if (this.f38247d || this.f38248e) {
                Drawable drawableMutate = C10220a.m40955r(drawableM18795a).mutate();
                if (this.f38247d) {
                    C10220a.m40952o(drawableMutate, this.f38245b);
                }
                if (this.f38248e) {
                    C10220a.m40953p(drawableMutate, this.f38246c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f38244a.getDrawableState());
                }
                this.f38244a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m40660b() {
        return this.f38245b;
    }

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode m40661c() {
        return this.f38246c;
    }

    /* JADX INFO: renamed from: d */
    public void m40662d(AttributeSet attributeSet, int i10) {
        int iM40559n;
        int iM40559n2;
        C10154b1 c10154b1M40545v = C10154b1.m40545v(this.f38244a.getContext(), attributeSet, C6375j.f24527R0, i10, 0);
        CheckedTextView checkedTextView = this.f38244a;
        C0400o0.m2279k0(checkedTextView, checkedTextView.getContext(), C6375j.f24527R0, attributeSet, c10154b1M40545v.m40563r(), i10, 0);
        try {
            if (c10154b1M40545v.m40564s(C6375j.f24537T0) && (iM40559n2 = c10154b1M40545v.m40559n(C6375j.f24537T0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f38244a;
                    checkedTextView2.setCheckMarkDrawable(C6936a.m29095b(checkedTextView2.getContext(), iM40559n2));
                } catch (Resources.NotFoundException unused) {
                    if (c10154b1M40545v.m40564s(C6375j.f24532S0)) {
                        CheckedTextView checkedTextView3 = this.f38244a;
                        checkedTextView3.setCheckMarkDrawable(C6936a.m29095b(checkedTextView3.getContext(), iM40559n));
                    }
                }
            } else if (c10154b1M40545v.m40564s(C6375j.f24532S0) && (iM40559n = c10154b1M40545v.m40559n(C6375j.f24532S0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f38244a;
                checkedTextView4.setCheckMarkDrawable(C6936a.m29095b(checkedTextView4.getContext(), iM40559n));
            }
            if (c10154b1M40545v.m40564s(C6375j.f24542U0)) {
                C3546c.m18796b(this.f38244a, c10154b1M40545v.m40548c(C6375j.f24542U0));
            }
            if (c10154b1M40545v.m40564s(C6375j.f24546V0)) {
                C3546c.m18797c(this.f38244a, C10181l0.m40708e(c10154b1M40545v.m40556k(C6375j.f24546V0, -1), null));
            }
        } finally {
            c10154b1M40545v.m40566x();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m40663e() {
        if (this.f38249f) {
            this.f38249f = false;
        } else {
            this.f38249f = true;
            m40659a();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m40664f(ColorStateList colorStateList) {
        this.f38245b = colorStateList;
        this.f38247d = true;
        m40659a();
    }

    /* JADX INFO: renamed from: g */
    public void m40665g(PorterDuff.Mode mode) {
        this.f38246c = mode;
        this.f38248e = true;
        m40659a();
    }
}
