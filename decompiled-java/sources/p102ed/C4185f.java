package p102ed;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import p102ed.AbstractC4181b;
import p377q5.AbstractC10229b;
import p435s2.C10875a;
import p611z3.AbstractC13652c;
import p611z3.C13654e;
import p611z3.C13655f;

/* JADX INFO: renamed from: ed.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4185f<S extends AbstractC4181b> extends AbstractC4186g {

    /* JADX INFO: renamed from: u */
    public static final AbstractC13652c<C4185f<?>> f17230u = new a("indicatorLevel");

    /* JADX INFO: renamed from: p */
    public AbstractC4187h<S> f17231p;

    /* JADX INFO: renamed from: q */
    public final C13655f f17232q;

    /* JADX INFO: renamed from: r */
    public final C13654e f17233r;

    /* JADX INFO: renamed from: s */
    public final AbstractC4187h.a f17234s;

    /* JADX INFO: renamed from: t */
    public boolean f17235t;

    /* JADX INFO: renamed from: ed.f$a */
    public class a extends AbstractC13652c<C4185f<?>> {
        public a(String str) {
            super(str);
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo20632a(C4185f<?> c4185f) {
            return c4185f.m20629x() * 10000.0f;
        }

        @Override // p611z3.AbstractC13652c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo20633b(C4185f<?> c4185f, float f10) {
            c4185f.m20631z(f10 / 10000.0f);
        }
    }

    public C4185f(@NonNull Context context, @NonNull AbstractC4181b abstractC4181b, @NonNull AbstractC4187h<S> abstractC4187h) {
        super(context, abstractC4181b);
        this.f17235t = false;
        m20630y(abstractC4187h);
        this.f17234s = new AbstractC4187h.a();
        C13655f c13655f = new C13655f();
        this.f17232q = c13655f;
        c13655f.m52082d(1.0f);
        c13655f.m52084f(50.0f);
        C13654e c13654e = new C13654e(this, f17230u);
        this.f17233r = c13654e;
        c13654e.m52077w(c13655f);
        m20645n(1.0f);
    }

    @NonNull
    /* JADX INFO: renamed from: v */
    public static C4185f<C4184e> m20619v(@NonNull Context context, @NonNull C4184e c4184e, @NonNull C4182c c4182c) {
        return new C4185f<>(context, c4184e, c4182c);
    }

    /* JADX INFO: renamed from: A */
    public void m20620A(float f10) {
        setLevel((int) (f10 * 10000.0f));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f17231p.m20650g(canvas, getBounds(), m20643h(), mo20623k(), mo20622j());
            this.f17249m.setStyle(Paint.Style.FILL);
            this.f17249m.setAntiAlias(true);
            AbstractC4187h.a aVar = this.f17234s;
            AbstractC4181b abstractC4181b = this.f17238b;
            aVar.f17256c = abstractC4181b.f17202c[0];
            int i10 = abstractC4181b.f17206g;
            if (i10 > 0) {
                this.f17231p.mo20586d(canvas, this.f17249m, m20629x(), 1.0f, this.f17238b.f17203d, getAlpha(), (int) ((i10 * C10875a.m42896b(m20629x(), 0.0f, 0.01f)) / 0.01f));
            } else {
                this.f17231p.mo20586d(canvas, this.f17249m, 0.0f, 1.0f, abstractC4181b.f17203d, getAlpha(), 0);
            }
            this.f17231p.mo20585c(canvas, this.f17249m, this.f17234s, getAlpha());
            this.f17231p.mo20584b(canvas, this.f17249m, this.f17238b.f17202c[0], getAlpha());
            canvas.restore();
        }
    }

    @Override // p102ed.AbstractC4186g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f17231p.mo20587e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f17231p.mo20588f();
    }

    @Override // p102ed.AbstractC4186g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // p102ed.AbstractC4186g
    /* JADX INFO: renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo20621i() {
        return super.mo20621i();
    }

    @Override // p102ed.AbstractC4186g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // p102ed.AbstractC4186g
    /* JADX INFO: renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo20622j() {
        return super.mo20622j();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f17233r.m52078x();
        m20631z(getLevel() / 10000.0f);
    }

    @Override // p102ed.AbstractC4186g
    /* JADX INFO: renamed from: k */
    public /* bridge */ /* synthetic */ boolean mo20623k() {
        return super.mo20623k();
    }

    @Override // p102ed.AbstractC4186g
    /* JADX INFO: renamed from: m */
    public /* bridge */ /* synthetic */ void mo20624m(@NonNull AbstractC10229b abstractC10229b) {
        super.mo20624m(abstractC10229b);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i10) {
        if (this.f17235t) {
            this.f17233r.m52078x();
            m20631z(i10 / 10000.0f);
            return true;
        }
        this.f17233r.m52037m(m20629x() * 10000.0f);
        this.f17233r.m52073s(i10);
        return true;
    }

    @Override // p102ed.AbstractC4186g
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo20625q(boolean z10, boolean z11, boolean z12) {
        return super.mo20625q(z10, z11, z12);
    }

    @Override // p102ed.AbstractC4186g
    /* JADX INFO: renamed from: r */
    public boolean mo20626r(boolean z10, boolean z11, boolean z12) {
        boolean zMo20626r = super.mo20626r(z10, z11, z12);
        float fM20577a = this.f17239c.m20577a(this.f17237a.getContentResolver());
        if (fM20577a == 0.0f) {
            this.f17235t = true;
            return zMo20626r;
        }
        this.f17235t = false;
        this.f17232q.m52084f(50.0f / fM20577a);
        return zMo20626r;
    }

    @Override // p102ed.AbstractC4186g
    /* JADX INFO: renamed from: s */
    public /* bridge */ /* synthetic */ boolean mo20627s(@NonNull AbstractC10229b abstractC10229b) {
        return super.mo20627s(abstractC10229b);
    }

    @Override // p102ed.AbstractC4186g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i10) {
        super.setAlpha(i10);
    }

    @Override // p102ed.AbstractC4186g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    @Override // p102ed.AbstractC4186g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11);
    }

    @Override // p102ed.AbstractC4186g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // p102ed.AbstractC4186g, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }

    @NonNull
    /* JADX INFO: renamed from: w */
    public AbstractC4187h<S> m20628w() {
        return this.f17231p;
    }

    /* JADX INFO: renamed from: x */
    public final float m20629x() {
        return this.f17234s.f17255b;
    }

    /* JADX INFO: renamed from: y */
    public void m20630y(@NonNull AbstractC4187h<S> abstractC4187h) {
        this.f17231p = abstractC4187h;
    }

    /* JADX INFO: renamed from: z */
    public final void m20631z(float f10) {
        this.f17234s.f17255b = f10;
        invalidateSelf();
    }
}
