package p371q;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import p183i.C6375j;

/* JADX INFO: renamed from: q.e */
/* JADX INFO: loaded from: classes.dex */
public class C10161e {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final View f38218a;

    /* JADX INFO: renamed from: d */
    public C10209z0 f38221d;

    /* JADX INFO: renamed from: e */
    public C10209z0 f38222e;

    /* JADX INFO: renamed from: f */
    public C10209z0 f38223f;

    /* JADX INFO: renamed from: c */
    public int f38220c = -1;

    /* JADX INFO: renamed from: b */
    public final C10178k f38219b = C10178k.m40677b();

    public C10161e(@NonNull View view) {
        this.f38218a = view;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m40639a(@NonNull Drawable drawable) {
        if (this.f38223f == null) {
            this.f38223f = new C10209z0();
        }
        C10209z0 c10209z0 = this.f38223f;
        c10209z0.m40911a();
        ColorStateList colorStateListM2292r = C0400o0.m2292r(this.f38218a);
        if (colorStateListM2292r != null) {
            c10209z0.f38476d = true;
            c10209z0.f38473a = colorStateListM2292r;
        }
        PorterDuff.Mode modeM2294s = C0400o0.m2294s(this.f38218a);
        if (modeM2294s != null) {
            c10209z0.f38475c = true;
            c10209z0.f38474b = modeM2294s;
        }
        if (!c10209z0.f38476d && !c10209z0.f38475c) {
            return false;
        }
        C10178k.m40680i(drawable, c10209z0, this.f38218a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m40640b() {
        Drawable background = this.f38218a.getBackground();
        if (background != null) {
            if (m40649k() && m40639a(background)) {
                return;
            }
            C10209z0 c10209z0 = this.f38222e;
            if (c10209z0 != null) {
                C10178k.m40680i(background, c10209z0, this.f38218a.getDrawableState());
                return;
            }
            C10209z0 c10209z1 = this.f38221d;
            if (c10209z1 != null) {
                C10178k.m40680i(background, c10209z1, this.f38218a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public ColorStateList m40641c() {
        C10209z0 c10209z0 = this.f38222e;
        if (c10209z0 != null) {
            return c10209z0.f38473a;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public PorterDuff.Mode m40642d() {
        C10209z0 c10209z0 = this.f38222e;
        if (c10209z0 != null) {
            return c10209z0.f38474b;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public void m40643e(AttributeSet attributeSet, int i10) {
        C10154b1 c10154b1M40545v = C10154b1.m40545v(this.f38218a.getContext(), attributeSet, C6375j.f24505M3, i10, 0);
        View view = this.f38218a;
        C0400o0.m2279k0(view, view.getContext(), C6375j.f24505M3, attributeSet, c10154b1M40545v.m40563r(), i10, 0);
        try {
            if (c10154b1M40545v.m40564s(C6375j.f24510N3)) {
                this.f38220c = c10154b1M40545v.m40559n(C6375j.f24510N3, -1);
                ColorStateList colorStateListM40683f = this.f38219b.m40683f(this.f38218a.getContext(), this.f38220c);
                if (colorStateListM40683f != null) {
                    m40646h(colorStateListM40683f);
                }
            }
            if (c10154b1M40545v.m40564s(C6375j.f24515O3)) {
                C0400o0.m2293r0(this.f38218a, c10154b1M40545v.m40548c(C6375j.f24515O3));
            }
            if (c10154b1M40545v.m40564s(C6375j.f24520P3)) {
                C0400o0.m2295s0(this.f38218a, C10181l0.m40708e(c10154b1M40545v.m40556k(C6375j.f24520P3, -1), null));
            }
        } finally {
            c10154b1M40545v.m40566x();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m40644f(Drawable drawable) {
        this.f38220c = -1;
        m40646h(null);
        m40640b();
    }

    /* JADX INFO: renamed from: g */
    public void m40645g(int i10) {
        this.f38220c = i10;
        C10178k c10178k = this.f38219b;
        m40646h(c10178k != null ? c10178k.m40683f(this.f38218a.getContext(), i10) : null);
        m40640b();
    }

    /* JADX INFO: renamed from: h */
    public void m40646h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f38221d == null) {
                this.f38221d = new C10209z0();
            }
            C10209z0 c10209z0 = this.f38221d;
            c10209z0.f38473a = colorStateList;
            c10209z0.f38476d = true;
        } else {
            this.f38221d = null;
        }
        m40640b();
    }

    /* JADX INFO: renamed from: i */
    public void m40647i(ColorStateList colorStateList) {
        if (this.f38222e == null) {
            this.f38222e = new C10209z0();
        }
        C10209z0 c10209z0 = this.f38222e;
        c10209z0.f38473a = colorStateList;
        c10209z0.f38476d = true;
        m40640b();
    }

    /* JADX INFO: renamed from: j */
    public void m40648j(PorterDuff.Mode mode) {
        if (this.f38222e == null) {
            this.f38222e = new C10209z0();
        }
        C10209z0 c10209z0 = this.f38222e;
        c10209z0.f38474b = mode;
        c10209z0.f38475c = true;
        m40640b();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m40649k() {
        return this.f38221d != null;
    }
}
