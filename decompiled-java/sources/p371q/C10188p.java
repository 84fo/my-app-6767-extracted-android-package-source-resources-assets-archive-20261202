package p371q;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.core.view.C0400o0;
import p065d3.C3549f;
import p183i.C6375j;
import p232k.C6936a;

/* JADX INFO: renamed from: q.p */
/* JADX INFO: loaded from: classes.dex */
public class C10188p {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final ImageView f38316a;

    /* JADX INFO: renamed from: b */
    public C10209z0 f38317b;

    /* JADX INFO: renamed from: c */
    public C10209z0 f38318c;

    /* JADX INFO: renamed from: d */
    public C10209z0 f38319d;

    /* JADX INFO: renamed from: e */
    public int f38320e = 0;

    public C10188p(@NonNull ImageView imageView) {
        this.f38316a = imageView;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m40754a(@NonNull Drawable drawable) {
        if (this.f38319d == null) {
            this.f38319d = new C10209z0();
        }
        C10209z0 c10209z0 = this.f38319d;
        c10209z0.m40911a();
        ColorStateList colorStateListM18818a = C3549f.m18818a(this.f38316a);
        if (colorStateListM18818a != null) {
            c10209z0.f38476d = true;
            c10209z0.f38473a = colorStateListM18818a;
        }
        PorterDuff.Mode modeM18819b = C3549f.m18819b(this.f38316a);
        if (modeM18819b != null) {
            c10209z0.f38475c = true;
            c10209z0.f38474b = modeM18819b;
        }
        if (!c10209z0.f38476d && !c10209z0.f38475c) {
            return false;
        }
        C10178k.m40680i(drawable, c10209z0, this.f38316a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m40755b() {
        if (this.f38316a.getDrawable() != null) {
            this.f38316a.getDrawable().setLevel(this.f38320e);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m40756c() {
        Drawable drawable = this.f38316a.getDrawable();
        if (drawable != null) {
            C10181l0.m40705b(drawable);
        }
        if (drawable != null) {
            if (m40765l() && m40754a(drawable)) {
                return;
            }
            C10209z0 c10209z0 = this.f38318c;
            if (c10209z0 != null) {
                C10178k.m40680i(drawable, c10209z0, this.f38316a.getDrawableState());
                return;
            }
            C10209z0 c10209z1 = this.f38317b;
            if (c10209z1 != null) {
                C10178k.m40680i(drawable, c10209z1, this.f38316a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public ColorStateList m40757d() {
        C10209z0 c10209z0 = this.f38318c;
        if (c10209z0 != null) {
            return c10209z0.f38473a;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public PorterDuff.Mode m40758e() {
        C10209z0 c10209z0 = this.f38318c;
        if (c10209z0 != null) {
            return c10209z0.f38474b;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m40759f() {
        return !(this.f38316a.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: renamed from: g */
    public void m40760g(AttributeSet attributeSet, int i10) {
        int iM40559n;
        C10154b1 c10154b1M40545v = C10154b1.m40545v(this.f38316a.getContext(), attributeSet, C6375j.f24526R, i10, 0);
        ImageView imageView = this.f38316a;
        C0400o0.m2279k0(imageView, imageView.getContext(), C6375j.f24526R, attributeSet, c10154b1M40545v.m40563r(), i10, 0);
        try {
            Drawable drawable = this.f38316a.getDrawable();
            if (drawable == null && (iM40559n = c10154b1M40545v.m40559n(C6375j.f24531S, -1)) != -1 && (drawable = C6936a.m29095b(this.f38316a.getContext(), iM40559n)) != null) {
                this.f38316a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C10181l0.m40705b(drawable);
            }
            if (c10154b1M40545v.m40564s(C6375j.f24536T)) {
                C3549f.m18820c(this.f38316a, c10154b1M40545v.m40548c(C6375j.f24536T));
            }
            if (c10154b1M40545v.m40564s(C6375j.f24541U)) {
                C3549f.m18821d(this.f38316a, C10181l0.m40708e(c10154b1M40545v.m40556k(C6375j.f24541U, -1), null));
            }
        } finally {
            c10154b1M40545v.m40566x();
        }
    }

    /* JADX INFO: renamed from: h */
    public void m40761h(@NonNull Drawable drawable) {
        this.f38320e = drawable.getLevel();
    }

    /* JADX INFO: renamed from: i */
    public void m40762i(int i10) {
        if (i10 != 0) {
            Drawable drawableM29095b = C6936a.m29095b(this.f38316a.getContext(), i10);
            if (drawableM29095b != null) {
                C10181l0.m40705b(drawableM29095b);
            }
            this.f38316a.setImageDrawable(drawableM29095b);
        } else {
            this.f38316a.setImageDrawable(null);
        }
        m40756c();
    }

    /* JADX INFO: renamed from: j */
    public void m40763j(ColorStateList colorStateList) {
        if (this.f38318c == null) {
            this.f38318c = new C10209z0();
        }
        C10209z0 c10209z0 = this.f38318c;
        c10209z0.f38473a = colorStateList;
        c10209z0.f38476d = true;
        m40756c();
    }

    /* JADX INFO: renamed from: k */
    public void m40764k(PorterDuff.Mode mode) {
        if (this.f38318c == null) {
            this.f38318c = new C10209z0();
        }
        C10209z0 c10209z0 = this.f38318c;
        c10209z0.f38474b = mode;
        c10209z0.f38475c = true;
        m40756c();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m40765l() {
        return this.f38317b != null;
    }
}
