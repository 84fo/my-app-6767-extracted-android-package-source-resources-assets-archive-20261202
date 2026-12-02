package p289m7;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: m7.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7890a {

    /* JADX INFO: renamed from: a */
    public final PointF f29843a;

    /* JADX INFO: renamed from: b */
    public final PointF f29844b;

    /* JADX INFO: renamed from: c */
    public final PointF f29845c;

    public C7890a() {
        this.f29843a = new PointF();
        this.f29844b = new PointF();
        this.f29845c = new PointF();
    }

    /* JADX INFO: renamed from: a */
    public PointF m32372a() {
        return this.f29843a;
    }

    /* JADX INFO: renamed from: b */
    public PointF m32373b() {
        return this.f29844b;
    }

    /* JADX INFO: renamed from: c */
    public PointF m32374c() {
        return this.f29845c;
    }

    /* JADX INFO: renamed from: d */
    public void m32375d(float f10, float f11) {
        this.f29843a.set(f10, f11);
    }

    /* JADX INFO: renamed from: e */
    public void m32376e(float f10, float f11) {
        this.f29844b.set(f10, f11);
    }

    /* JADX INFO: renamed from: f */
    public void m32377f(float f10, float f11) {
        this.f29845c.set(f10, f11);
    }

    @NonNull
    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f29845c.x), Float.valueOf(this.f29845c.y), Float.valueOf(this.f29843a.x), Float.valueOf(this.f29843a.y), Float.valueOf(this.f29844b.x), Float.valueOf(this.f29844b.y));
    }

    public C7890a(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f29843a = pointF;
        this.f29844b = pointF2;
        this.f29845c = pointF3;
    }
}
