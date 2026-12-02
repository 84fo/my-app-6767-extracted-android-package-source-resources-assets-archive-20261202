package p371q;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import p065d3.C3547d;
import p183i.C6375j;
import p232k.C6936a;
import p374q2.C10220a;

/* JADX INFO: renamed from: q.j */
/* JADX INFO: loaded from: classes.dex */
public class C10176j {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final CompoundButton f38250a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f38251b = null;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f38252c = null;

    /* JADX INFO: renamed from: d */
    public boolean f38253d = false;

    /* JADX INFO: renamed from: e */
    public boolean f38254e = false;

    /* JADX INFO: renamed from: f */
    public boolean f38255f;

    public C10176j(@NonNull CompoundButton compoundButton) {
        this.f38250a = compoundButton;
    }

    /* JADX INFO: renamed from: a */
    public void m40668a() {
        Drawable drawableM18800a = C3547d.m18800a(this.f38250a);
        if (drawableM18800a != null) {
            if (this.f38253d || this.f38254e) {
                Drawable drawableMutate = C10220a.m40955r(drawableM18800a).mutate();
                if (this.f38253d) {
                    C10220a.m40952o(drawableMutate, this.f38251b);
                }
                if (this.f38254e) {
                    C10220a.m40953p(drawableMutate, this.f38252c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f38250a.getDrawableState());
                }
                this.f38250a.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public ColorStateList m40669b() {
        return this.f38251b;
    }

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode m40670c() {
        return this.f38252c;
    }

    /* JADX INFO: renamed from: d */
    public void m40671d(AttributeSet attributeSet, int i10) {
        int iM40559n;
        int iM40559n2;
        C10154b1 c10154b1M40545v = C10154b1.m40545v(this.f38250a.getContext(), attributeSet, C6375j.f24550W0, i10, 0);
        CompoundButton compoundButton = this.f38250a;
        C0400o0.m2279k0(compoundButton, compoundButton.getContext(), C6375j.f24550W0, attributeSet, c10154b1M40545v.m40563r(), i10, 0);
        try {
            if (c10154b1M40545v.m40564s(C6375j.f24558Y0) && (iM40559n2 = c10154b1M40545v.m40559n(C6375j.f24558Y0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f38250a;
                    compoundButton2.setButtonDrawable(C6936a.m29095b(compoundButton2.getContext(), iM40559n2));
                } catch (Resources.NotFoundException unused) {
                    if (c10154b1M40545v.m40564s(C6375j.f24554X0)) {
                        CompoundButton compoundButton3 = this.f38250a;
                        compoundButton3.setButtonDrawable(C6936a.m29095b(compoundButton3.getContext(), iM40559n));
                    }
                }
            } else if (c10154b1M40545v.m40564s(C6375j.f24554X0) && (iM40559n = c10154b1M40545v.m40559n(C6375j.f24554X0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f38250a;
                compoundButton4.setButtonDrawable(C6936a.m29095b(compoundButton4.getContext(), iM40559n));
            }
            if (c10154b1M40545v.m40564s(C6375j.f24562Z0)) {
                C3547d.m18803d(this.f38250a, c10154b1M40545v.m40548c(C6375j.f24562Z0));
            }
            if (c10154b1M40545v.m40564s(C6375j.f24567a1)) {
                C3547d.m18804e(this.f38250a, C10181l0.m40708e(c10154b1M40545v.m40556k(C6375j.f24567a1, -1), null));
            }
        } finally {
            c10154b1M40545v.m40566x();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m40672e() {
        if (this.f38255f) {
            this.f38255f = false;
        } else {
            this.f38255f = true;
            m40668a();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m40673f(ColorStateList colorStateList) {
        this.f38251b = colorStateList;
        this.f38253d = true;
        m40668a();
    }

    /* JADX INFO: renamed from: g */
    public void m40674g(PorterDuff.Mode mode) {
        this.f38252c = mode;
        this.f38254e = true;
        m40668a();
    }
}
