package p144g0;

import p549x2.C12774c;

/* JADX INFO: renamed from: g0.i0 */
/* JADX INFO: loaded from: classes.dex */
public class C5518i0 {

    /* JADX INFO: renamed from: d */
    public static final C5518i0 f21646d = new b().m25223b(1.0f).m25224c(0.0f, 0.0f).m25225d(1.0f, 1.0f).m25222a();

    /* JADX INFO: renamed from: a */
    public final float f21647a;

    /* JADX INFO: renamed from: b */
    public final C12774c<Float, Float> f21648b;

    /* JADX INFO: renamed from: c */
    public final C12774c<Float, Float> f21649c;

    /* JADX INFO: renamed from: g0.i0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public float f21650a;

        /* JADX INFO: renamed from: b */
        public C12774c<Float, Float> f21651b;

        /* JADX INFO: renamed from: c */
        public C12774c<Float, Float> f21652c;

        public b() {
            Float fValueOf = Float.valueOf(1.0f);
            this.f21650a = 1.0f;
            Float fValueOf2 = Float.valueOf(0.0f);
            this.f21651b = C12774c.m48577a(fValueOf2, fValueOf2);
            this.f21652c = C12774c.m48577a(fValueOf, fValueOf);
        }

        /* JADX INFO: renamed from: a */
        public C5518i0 m25222a() {
            return new C5518i0(this.f21650a, this.f21651b, this.f21652c);
        }

        /* JADX INFO: renamed from: b */
        public b m25223b(float f10) {
            this.f21650a = f10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m25224c(float f10, float f11) {
            this.f21651b = C12774c.m48577a(Float.valueOf(f10), Float.valueOf(f11));
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m25225d(float f10, float f11) {
            this.f21652c = C12774c.m48577a(Float.valueOf(f10), Float.valueOf(f11));
            return this;
        }
    }

    /* JADX INFO: renamed from: a */
    public float m25219a() {
        return this.f21647a;
    }

    /* JADX INFO: renamed from: b */
    public C12774c<Float, Float> m25220b() {
        return this.f21648b;
    }

    /* JADX INFO: renamed from: c */
    public C12774c<Float, Float> m25221c() {
        return this.f21649c;
    }

    public C5518i0(float f10, C12774c<Float, Float> c12774c, C12774c<Float, Float> c12774c2) {
        this.f21647a = f10;
        this.f21648b = c12774c;
        this.f21649c = c12774c2;
    }
}
