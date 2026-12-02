package p144g0;

import android.util.Rational;
import p549x2.C12778g;

/* JADX INFO: renamed from: g0.y2 */
/* JADX INFO: loaded from: classes.dex */
public final class C5584y2 {

    /* JADX INFO: renamed from: a */
    public int f21871a;

    /* JADX INFO: renamed from: b */
    public Rational f21872b;

    /* JADX INFO: renamed from: c */
    public int f21873c;

    /* JADX INFO: renamed from: d */
    public int f21874d;

    /* JADX INFO: renamed from: g0.y2$a */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public final Rational f21876b;

        /* JADX INFO: renamed from: c */
        public final int f21877c;

        /* JADX INFO: renamed from: a */
        public int f21875a = 1;

        /* JADX INFO: renamed from: d */
        public int f21878d = 0;

        public a(Rational rational, int i10) {
            this.f21876b = rational;
            this.f21877c = i10;
        }

        /* JADX INFO: renamed from: a */
        public C5584y2 m25483a() {
            C12778g.m48588h(this.f21876b, "The crop aspect ratio must be set.");
            return new C5584y2(this.f21875a, this.f21876b, this.f21877c, this.f21878d);
        }

        /* JADX INFO: renamed from: b */
        public a m25484b(int i10) {
            this.f21878d = i10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m25485c(int i10) {
            this.f21875a = i10;
            return this;
        }
    }

    public C5584y2(int i10, Rational rational, int i11, int i12) {
        this.f21871a = i10;
        this.f21872b = rational;
        this.f21873c = i11;
        this.f21874d = i12;
    }

    /* JADX INFO: renamed from: a */
    public Rational m25479a() {
        return this.f21872b;
    }

    /* JADX INFO: renamed from: b */
    public int m25480b() {
        return this.f21874d;
    }

    /* JADX INFO: renamed from: c */
    public int m25481c() {
        return this.f21873c;
    }

    /* JADX INFO: renamed from: d */
    public int m25482d() {
        return this.f21871a;
    }
}
