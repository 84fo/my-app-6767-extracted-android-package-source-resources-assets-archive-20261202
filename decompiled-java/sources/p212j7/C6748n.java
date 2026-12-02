package p212j7;

import android.graphics.PointF;
import java.util.Collections;
import p472u7.C11670a;
import p472u7.C11672c;

/* JADX INFO: renamed from: j7.n */
/* JADX INFO: loaded from: classes3.dex */
public class C6748n extends AbstractC6735a<PointF, PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f26079i;

    /* JADX INFO: renamed from: j */
    public final PointF f26080j;

    /* JADX INFO: renamed from: k */
    public final AbstractC6735a<Float, Float> f26081k;

    /* JADX INFO: renamed from: l */
    public final AbstractC6735a<Float, Float> f26082l;

    /* JADX INFO: renamed from: m */
    public C11672c<Float> f26083m;

    /* JADX INFO: renamed from: n */
    public C11672c<Float> f26084n;

    public C6748n(AbstractC6735a<Float, Float> abstractC6735a, AbstractC6735a<Float, Float> abstractC6735a2) {
        super(Collections.EMPTY_LIST);
        this.f26079i = new PointF();
        this.f26080j = new PointF();
        this.f26081k = abstractC6735a;
        this.f26082l = abstractC6735a2;
        mo28616n(m28608f());
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: n */
    public void mo28616n(float f10) {
        this.f26081k.mo28616n(f10);
        this.f26082l.mo28616n(f10);
        this.f26079i.set(this.f26081k.mo28610h().floatValue(), this.f26082l.mo28610h().floatValue());
        for (int i10 = 0; i10 < this.f26037a.size(); i10++) {
            this.f26037a.get(i10).mo27546a();
        }
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo28610h() {
        return mo28611i(null, 0.0f);
    }

    @Override // p212j7.AbstractC6735a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo28611i(C11670a<PointF> c11670a, float f10) {
        Float fM45248b;
        C11670a<Float> c11670aM28604b;
        C11670a<Float> c11670aM28604b2;
        Float fM45248b2 = null;
        if (this.f26083m == null || (c11670aM28604b2 = this.f26081k.m28604b()) == null) {
            fM45248b = null;
        } else {
            Float f11 = c11670aM28604b2.f42782h;
            C11672c<Float> c11672c = this.f26083m;
            float f12 = c11670aM28604b2.f42781g;
            fM45248b = c11672c.m45248b(f12, f11 == null ? f12 : f11.floatValue(), c11670aM28604b2.f42776b, c11670aM28604b2.f42777c, this.f26081k.m28606d(), this.f26081k.m28607e(), this.f26081k.m28608f());
        }
        if (this.f26084n != null && (c11670aM28604b = this.f26082l.m28604b()) != null) {
            Float f13 = c11670aM28604b.f42782h;
            C11672c<Float> c11672c2 = this.f26084n;
            float f14 = c11670aM28604b.f42781g;
            fM45248b2 = c11672c2.m45248b(f14, f13 == null ? f14 : f13.floatValue(), c11670aM28604b.f42776b, c11670aM28604b.f42777c, this.f26082l.m28606d(), this.f26082l.m28607e(), this.f26082l.m28608f());
        }
        if (fM45248b == null) {
            this.f26080j.set(this.f26079i.x, 0.0f);
        } else {
            this.f26080j.set(fM45248b.floatValue(), 0.0f);
        }
        if (fM45248b2 == null) {
            PointF pointF = this.f26080j;
            pointF.set(pointF.x, this.f26079i.y);
        } else {
            PointF pointF2 = this.f26080j;
            pointF2.set(pointF2.x, fM45248b2.floatValue());
        }
        return this.f26080j;
    }

    /* JADX INFO: renamed from: t */
    public void m28654t(C11672c<Float> c11672c) {
        C11672c<Float> c11672c2 = this.f26083m;
        if (c11672c2 != null) {
            c11672c2.m45249c(null);
        }
        this.f26083m = c11672c;
        if (c11672c != null) {
            c11672c.m45249c(this);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m28655u(C11672c<Float> c11672c) {
        C11672c<Float> c11672c2 = this.f26084n;
        if (c11672c2 != null) {
            c11672c2.m45249c(null);
        }
        this.f26084n = c11672c;
        if (c11672c != null) {
            c11672c.m45249c(this);
        }
    }
}
