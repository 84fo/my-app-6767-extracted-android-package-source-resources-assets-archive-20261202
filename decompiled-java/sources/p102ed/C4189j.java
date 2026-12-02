package p102ed;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.util.List;
import p102ed.AbstractC4181b;
import p217jc.C6836e;
import p374q2.C10220a;
import p377q5.AbstractC10229b;
import p377q5.C10233f;

/* JADX INFO: renamed from: ed.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4189j<S extends AbstractC4181b> extends AbstractC4186g {

    /* JADX INFO: renamed from: p */
    public AbstractC4187h<S> f17260p;

    /* JADX INFO: renamed from: q */
    public AbstractC4188i<ObjectAnimator> f17261q;

    /* JADX INFO: renamed from: r */
    public Drawable f17262r;

    public C4189j(@NonNull Context context, @NonNull AbstractC4181b abstractC4181b, @NonNull AbstractC4187h<S> abstractC4187h, @NonNull AbstractC4188i<ObjectAnimator> abstractC4188i) {
        super(context, abstractC4181b);
        m20658y(abstractC4187h);
        m20657x(abstractC4188i);
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public static C4189j<C4184e> m20653t(@NonNull Context context, @NonNull C4184e c4184e, @NonNull C4182c c4182c) {
        C4189j<C4184e> c4189j = new C4189j<>(context, c4184e, c4182c, new C4183d(c4184e));
        c4189j.m20659z(C10233f.m40991b(context.getResources(), C6836e.f26413d, null));
        return c4189j;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        int i10;
        Drawable drawable;
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            if (m20656w() && (drawable = this.f17262r) != null) {
                drawable.setBounds(getBounds());
                C10220a.m40951n(this.f17262r, this.f17238b.f17202c[0]);
                this.f17262r.draw(canvas);
                return;
            }
            canvas.save();
            this.f17260p.m20650g(canvas, getBounds(), m20643h(), mo20623k(), mo20622j());
            int i11 = this.f17238b.f17206g;
            int alpha = getAlpha();
            if (i11 == 0) {
                this.f17260p.mo20586d(canvas, this.f17249m, 0.0f, 1.0f, this.f17238b.f17203d, alpha, 0);
                i10 = i11;
            } else {
                AbstractC4187h.a aVar = this.f17261q.f17259b.get(0);
                List<AbstractC4187h.a> list = this.f17261q.f17259b;
                alpha = 0;
                i10 = i11;
                this.f17260p.mo20586d(canvas, this.f17249m, list.get(list.size() - 1).f17255b, 1.0f + aVar.f17254a, this.f17238b.f17203d, 0, i10);
            }
            for (int i12 = 0; i12 < this.f17261q.f17259b.size(); i12++) {
                AbstractC4187h.a aVar2 = this.f17261q.f17259b.get(i12);
                this.f17260p.mo20585c(canvas, this.f17249m, aVar2, getAlpha());
                if (i12 > 0 && i10 > 0) {
                    this.f17260p.mo20586d(canvas, this.f17249m, this.f17261q.f17259b.get(i12 - 1).f17255b, aVar2.f17254a, this.f17238b.f17203d, alpha, i10);
                }
            }
            canvas.restore();
        }
    }

    @Override // p102ed.AbstractC4186g, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f17260p.mo20587e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f17260p.mo20588f();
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

    @Override // p102ed.AbstractC4186g
    /* JADX INFO: renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo20625q(boolean z10, boolean z11, boolean z12) {
        return super.mo20625q(z10, z11, z12);
    }

    @Override // p102ed.AbstractC4186g
    /* JADX INFO: renamed from: r */
    public boolean mo20626r(boolean z10, boolean z11, boolean z12) {
        Drawable drawable;
        boolean zMo20626r = super.mo20626r(z10, z11, z12);
        if (m20656w() && (drawable = this.f17262r) != null) {
            return drawable.setVisible(z10, z11);
        }
        if (!isRunning()) {
            this.f17261q.mo20599a();
        }
        if (!z10 || !z12) {
            return zMo20626r;
        }
        this.f17261q.mo20603g();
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
    /* JADX INFO: renamed from: u */
    public AbstractC4188i<ObjectAnimator> m20654u() {
        return this.f17261q;
    }

    @NonNull
    /* JADX INFO: renamed from: v */
    public AbstractC4187h<S> m20655v() {
        return this.f17260p;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m20656w() {
        C4180a c4180a = this.f17239c;
        return c4180a != null && c4180a.m20577a(this.f17237a.getContentResolver()) == 0.0f;
    }

    /* JADX INFO: renamed from: x */
    public void m20657x(@NonNull AbstractC4188i<ObjectAnimator> abstractC4188i) {
        this.f17261q = abstractC4188i;
        abstractC4188i.m20652e(this);
    }

    /* JADX INFO: renamed from: y */
    public void m20658y(@NonNull AbstractC4187h<S> abstractC4187h) {
        this.f17260p = abstractC4187h;
    }

    /* JADX INFO: renamed from: z */
    public void m20659z(Drawable drawable) {
        this.f17262r = drawable;
    }
}
