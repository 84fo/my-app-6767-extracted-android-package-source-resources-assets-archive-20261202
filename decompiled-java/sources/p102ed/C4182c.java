package p102ed;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import cd.C1532a;
import vc.C12025a;

/* JADX INFO: renamed from: ed.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4182c extends AbstractC4187h<C4184e> {

    /* JADX INFO: renamed from: b */
    public float f17207b;

    /* JADX INFO: renamed from: c */
    public float f17208c;

    /* JADX INFO: renamed from: d */
    public float f17209d;

    /* JADX INFO: renamed from: e */
    public boolean f17210e;

    /* JADX INFO: renamed from: f */
    public float f17211f;

    public C4182c(@NonNull C4184e c4184e) {
        super(c4184e);
    }

    @Override // p102ed.AbstractC4187h
    /* JADX INFO: renamed from: a */
    public void mo20583a(@NonNull Canvas canvas, @NonNull Rect rect, float f10, boolean z10, boolean z11) {
        float fWidth = rect.width() / mo20588f();
        float fHeight = rect.height() / mo20587e();
        S s8 = this.f17253a;
        float f11 = (((C4184e) s8).f17227h / 2.0f) + ((C4184e) s8).f17228i;
        canvas.translate((f11 * fWidth) + rect.left, (f11 * fHeight) + rect.top);
        canvas.rotate(-90.0f);
        canvas.scale(fWidth, fHeight);
        if (((C4184e) this.f17253a).f17229j != 0) {
            canvas.scale(1.0f, -1.0f);
        }
        float f12 = -f11;
        canvas.clipRect(f12, f12, f11, f11);
        S s10 = this.f17253a;
        this.f17210e = ((C4184e) s10).f17200a / 2 <= ((C4184e) s10).f17201b;
        this.f17207b = ((C4184e) s10).f17200a * f10;
        this.f17208c = Math.min(((C4184e) s10).f17200a / 2, ((C4184e) s10).f17201b) * f10;
        S s11 = this.f17253a;
        float f13 = (((C4184e) s11).f17227h - ((C4184e) s11).f17200a) / 2.0f;
        this.f17209d = f13;
        if (z10 || z11) {
            if ((z10 && ((C4184e) s11).f17204e == 2) || (z11 && ((C4184e) s11).f17205f == 1)) {
                this.f17209d = f13 + (((1.0f - f10) * ((C4184e) s11).f17200a) / 2.0f);
            } else if ((z10 && ((C4184e) s11).f17204e == 1) || (z11 && ((C4184e) s11).f17205f == 2)) {
                this.f17209d = f13 - (((1.0f - f10) * ((C4184e) s11).f17200a) / 2.0f);
            }
        }
        if (z11 && ((C4184e) s11).f17205f == 3) {
            this.f17211f = f10;
        } else {
            this.f17211f = 1.0f;
        }
    }

    @Override // p102ed.AbstractC4187h
    /* JADX INFO: renamed from: b */
    public void mo20584b(@NonNull Canvas canvas, @NonNull Paint paint, int i10, int i11) {
    }

    @Override // p102ed.AbstractC4187h
    /* JADX INFO: renamed from: c */
    public void mo20585c(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull AbstractC4187h.a aVar, int i10) {
        int iM46585a = C12025a.m46585a(aVar.f17256c, i10);
        float f10 = aVar.f17254a;
        float f11 = aVar.f17255b;
        int i11 = aVar.f17257d;
        m20589h(canvas, paint, f10, f11, iM46585a, i11, i11);
    }

    @Override // p102ed.AbstractC4187h
    /* JADX INFO: renamed from: d */
    public void mo20586d(@NonNull Canvas canvas, @NonNull Paint paint, float f10, float f11, int i10, int i11, int i12) {
        m20589h(canvas, paint, f10, f11, C12025a.m46585a(i10, i11), i12, i12);
    }

    @Override // p102ed.AbstractC4187h
    /* JADX INFO: renamed from: e */
    public int mo20587e() {
        return m20592k();
    }

    @Override // p102ed.AbstractC4187h
    /* JADX INFO: renamed from: f */
    public int mo20588f() {
        return m20592k();
    }

    /* JADX INFO: renamed from: h */
    public final void m20589h(@NonNull Canvas canvas, @NonNull Paint paint, float f10, float f11, int i10, int i11, int i12) {
        float f12 = f11 >= f10 ? f11 - f10 : (f11 + 1.0f) - f10;
        float f13 = f10 % 1.0f;
        if (this.f17211f < 1.0f) {
            float f14 = f13 + f12;
            if (f14 > 1.0f) {
                m20589h(canvas, paint, f13, 1.0f, i10, i11, 0);
                m20589h(canvas, paint, 1.0f, f14, i10, 0, i12);
                return;
            }
        }
        float degrees = (float) Math.toDegrees(this.f17208c / this.f17209d);
        if (f13 == 0.0f && f12 >= 0.99f) {
            f12 += ((f12 - 0.99f) * ((degrees * 2.0f) / 360.0f)) / 0.01f;
        }
        float fM8251c = C1532a.m8251c(1.0f - this.f17211f, 1.0f, f13);
        float fM8251c2 = C1532a.m8251c(0.0f, this.f17211f, f12);
        float degrees2 = (float) Math.toDegrees(i11 / this.f17209d);
        float degrees3 = ((fM8251c2 * 360.0f) - degrees2) - ((float) Math.toDegrees(i12 / this.f17209d));
        float f15 = (fM8251c * 360.0f) + degrees2;
        if (degrees3 <= 0.0f) {
            return;
        }
        paint.setAntiAlias(true);
        paint.setColor(i10);
        paint.setStrokeWidth(this.f17207b);
        float f16 = degrees * 2.0f;
        if (degrees3 < f16) {
            float f17 = degrees3 / f16;
            paint.setStyle(Paint.Style.FILL);
            m20591j(canvas, paint, f15 + (degrees * f17), this.f17208c * 2.0f, this.f17207b, f17);
            return;
        }
        float f18 = this.f17209d;
        RectF rectF = new RectF(-f18, -f18, f18, f18);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(this.f17210e ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        float f19 = f15 + degrees;
        canvas.drawArc(rectF, f19, degrees3 - f16, false, paint);
        if (this.f17210e || this.f17208c <= 0.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        m20590i(canvas, paint, f19, this.f17208c * 2.0f, this.f17207b);
        m20590i(canvas, paint, (f15 + degrees3) - degrees, this.f17208c * 2.0f, this.f17207b);
    }

    /* JADX INFO: renamed from: i */
    public final void m20590i(@NonNull Canvas canvas, @NonNull Paint paint, float f10, float f11, float f12) {
        m20591j(canvas, paint, f10, f11, f12, 1.0f);
    }

    /* JADX INFO: renamed from: j */
    public final void m20591j(@NonNull Canvas canvas, @NonNull Paint paint, float f10, float f11, float f12, float f13) {
        float fMin = (int) Math.min(f12, this.f17207b);
        float f14 = f11 / 2.0f;
        float fMin2 = Math.min(f14, (this.f17208c * fMin) / this.f17207b);
        RectF rectF = new RectF((-fMin) / 2.0f, (-f11) / 2.0f, fMin / 2.0f, f14);
        canvas.save();
        double d10 = f10;
        canvas.translate((float) (((double) this.f17209d) * Math.cos(Math.toRadians(d10))), (float) (((double) this.f17209d) * Math.sin(Math.toRadians(d10))));
        canvas.rotate(f10);
        canvas.scale(f13, f13);
        canvas.drawRoundRect(rectF, fMin2, fMin2, paint);
        canvas.restore();
    }

    /* JADX INFO: renamed from: k */
    public final int m20592k() {
        S s8 = this.f17253a;
        return ((C4184e) s8).f17227h + (((C4184e) s8).f17228i * 2);
    }
}
