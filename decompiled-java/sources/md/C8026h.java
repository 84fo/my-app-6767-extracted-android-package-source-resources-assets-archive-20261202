package md;

import android.annotation.TargetApi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import id.C6502g;
import id.C6506k;

/* JADX INFO: renamed from: md.h */
/* JADX INFO: loaded from: classes2.dex */
public class C8026h extends C6502g {

    /* JADX INFO: renamed from: z */
    @NonNull
    public b f30103z;

    /* JADX INFO: renamed from: md.h$c */
    @TargetApi(MlKitException.UNSUPPORTED)
    public static class c extends C8026h {
        public c(@NonNull b bVar) {
            super(bVar);
        }

        @Override // id.C6502g
        /* JADX INFO: renamed from: r */
        public void mo27718r(@NonNull Canvas canvas) {
            if (this.f30103z.f30104w.isEmpty()) {
                super.mo27718r(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.f30103z.f30104w);
            super.mo27718r(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: o0 */
    public static C8026h m32674o0(C6506k c6506k) {
        if (c6506k == null) {
            c6506k = new C6506k();
        }
        return m32675p0(new b(c6506k, new RectF()));
    }

    /* JADX INFO: renamed from: p0 */
    public static C8026h m32675p0(@NonNull b bVar) {
        return new c(bVar);
    }

    @Override // id.C6502g, android.graphics.drawable.Drawable
    @NonNull
    public Drawable mutate() {
        this.f30103z = new b(this.f30103z);
        return this;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m32676q0() {
        return !this.f30103z.f30104w.isEmpty();
    }

    /* JADX INFO: renamed from: r0 */
    public void m32677r0() {
        m32678s0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: s0 */
    public void m32678s0(float f10, float f11, float f12, float f13) {
        if (f10 == this.f30103z.f30104w.left && f11 == this.f30103z.f30104w.top && f12 == this.f30103z.f30104w.right && f13 == this.f30103z.f30104w.bottom) {
            return;
        }
        this.f30103z.f30104w.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: t0 */
    public void m32679t0(@NonNull RectF rectF) {
        m32678s0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: md.h$b */
    public static final class b extends C6502g.c {

        /* JADX INFO: renamed from: w */
        @NonNull
        public final RectF f30104w;

        @Override // id.C6502g.c, android.graphics.drawable.Drawable.ConstantState
        @NonNull
        public Drawable newDrawable() {
            C8026h c8026hM32675p0 = C8026h.m32675p0(this);
            c8026hM32675p0.invalidateSelf();
            return c8026hM32675p0;
        }

        public b(@NonNull C6506k c6506k, @NonNull RectF rectF) {
            super(c6506k, null);
            this.f30104w = rectF;
        }

        public b(@NonNull b bVar) {
            super(bVar);
            this.f30104w = bVar.f30104w;
        }
    }

    public C8026h(@NonNull b bVar) {
        super(bVar);
        this.f30103z = bVar;
    }
}
