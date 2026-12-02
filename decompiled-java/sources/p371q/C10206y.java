package p371q;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.C0400o0;
import p183i.C6375j;
import p374q2.C10220a;

/* JADX INFO: renamed from: q.y */
/* JADX INFO: loaded from: classes.dex */
public class C10206y extends C10196t {

    /* JADX INFO: renamed from: d */
    public final SeekBar f38434d;

    /* JADX INFO: renamed from: e */
    public Drawable f38435e;

    /* JADX INFO: renamed from: f */
    public ColorStateList f38436f;

    /* JADX INFO: renamed from: g */
    public PorterDuff.Mode f38437g;

    /* JADX INFO: renamed from: h */
    public boolean f38438h;

    /* JADX INFO: renamed from: i */
    public boolean f38439i;

    public C10206y(SeekBar seekBar) {
        super(seekBar);
        this.f38436f = null;
        this.f38437g = null;
        this.f38438h = false;
        this.f38439i = false;
        this.f38434d = seekBar;
    }

    @Override // p371q.C10196t
    /* JADX INFO: renamed from: c */
    public void mo40843c(AttributeSet attributeSet, int i10) {
        super.mo40843c(attributeSet, i10);
        C10154b1 c10154b1M40545v = C10154b1.m40545v(this.f38434d.getContext(), attributeSet, C6375j.f24545V, i10, 0);
        SeekBar seekBar = this.f38434d;
        C0400o0.m2279k0(seekBar, seekBar.getContext(), C6375j.f24545V, attributeSet, c10154b1M40545v.m40563r(), i10, 0);
        Drawable drawableM40553h = c10154b1M40545v.m40553h(C6375j.f24549W);
        if (drawableM40553h != null) {
            this.f38434d.setThumb(drawableM40553h);
        }
        m40888j(c10154b1M40545v.m40552g(C6375j.f24553X));
        if (c10154b1M40545v.m40564s(C6375j.f24561Z)) {
            this.f38437g = C10181l0.m40708e(c10154b1M40545v.m40556k(C6375j.f24561Z, -1), this.f38437g);
            this.f38439i = true;
        }
        if (c10154b1M40545v.m40564s(C6375j.f24557Y)) {
            this.f38436f = c10154b1M40545v.m40548c(C6375j.f24557Y);
            this.f38438h = true;
        }
        c10154b1M40545v.m40566x();
        m40884f();
    }

    /* JADX INFO: renamed from: f */
    public final void m40884f() {
        Drawable drawable = this.f38435e;
        if (drawable != null) {
            if (this.f38438h || this.f38439i) {
                Drawable drawableM40955r = C10220a.m40955r(drawable.mutate());
                this.f38435e = drawableM40955r;
                if (this.f38438h) {
                    C10220a.m40952o(drawableM40955r, this.f38436f);
                }
                if (this.f38439i) {
                    C10220a.m40953p(this.f38435e, this.f38437g);
                }
                if (this.f38435e.isStateful()) {
                    this.f38435e.setState(this.f38434d.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m40885g(Canvas canvas) {
        if (this.f38435e != null) {
            int max = this.f38434d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f38435e.getIntrinsicWidth();
                int intrinsicHeight = this.f38435e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f38435e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f38434d.getWidth() - this.f38434d.getPaddingLeft()) - this.f38434d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f38434d.getPaddingLeft(), this.f38434d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f38435e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m40886h() {
        Drawable drawable = this.f38435e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f38434d.getDrawableState())) {
            this.f38434d.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m40887i() {
        Drawable drawable = this.f38435e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m40888j(Drawable drawable) {
        Drawable drawable2 = this.f38435e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f38435e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f38434d);
            C10220a.m40950m(drawable, this.f38434d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f38434d.getDrawableState());
            }
            m40884f();
        }
        this.f38434d.invalidate();
    }
}
