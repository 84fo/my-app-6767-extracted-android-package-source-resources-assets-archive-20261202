package p289m7;

import android.graphics.PointF;

/* JADX INFO: renamed from: m7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7891b {

    /* JADX INFO: renamed from: a */
    public String f29846a;

    /* JADX INFO: renamed from: b */
    public String f29847b;

    /* JADX INFO: renamed from: c */
    public float f29848c;

    /* JADX INFO: renamed from: d */
    public a f29849d;

    /* JADX INFO: renamed from: e */
    public int f29850e;

    /* JADX INFO: renamed from: f */
    public float f29851f;

    /* JADX INFO: renamed from: g */
    public float f29852g;

    /* JADX INFO: renamed from: h */
    public int f29853h;

    /* JADX INFO: renamed from: i */
    public int f29854i;

    /* JADX INFO: renamed from: j */
    public float f29855j;

    /* JADX INFO: renamed from: k */
    public boolean f29856k;

    /* JADX INFO: renamed from: l */
    public PointF f29857l;

    /* JADX INFO: renamed from: m */
    public PointF f29858m;

    /* JADX INFO: renamed from: m7.b$a */
    public enum a {
        LEFT_ALIGN,
        RIGHT_ALIGN,
        CENTER
    }

    public C7891b(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        m32378a(str, str2, f10, aVar, i10, f11, f12, i11, i12, f13, z10, pointF, pointF2);
    }

    /* JADX INFO: renamed from: a */
    public void m32378a(String str, String str2, float f10, a aVar, int i10, float f11, float f12, int i11, int i12, float f13, boolean z10, PointF pointF, PointF pointF2) {
        this.f29846a = str;
        this.f29847b = str2;
        this.f29848c = f10;
        this.f29849d = aVar;
        this.f29850e = i10;
        this.f29851f = f11;
        this.f29852g = f12;
        this.f29853h = i11;
        this.f29854i = i12;
        this.f29855j = f13;
        this.f29856k = z10;
        this.f29857l = pointF;
        this.f29858m = pointF2;
    }

    public int hashCode() {
        int iHashCode = (((((int) ((((this.f29846a.hashCode() * 31) + this.f29847b.hashCode()) * 31) + this.f29848c)) * 31) + this.f29849d.ordinal()) * 31) + this.f29850e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f29851f);
        return (((iHashCode * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f29853h;
    }

    public C7891b() {
    }
}
