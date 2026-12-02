package p144g0;

/* JADX INFO: renamed from: g0.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5526k0 {

    /* JADX INFO: renamed from: c */
    public static final C5526k0 f21668c = new C5526k0(0, 0);

    /* JADX INFO: renamed from: d */
    public static final C5526k0 f21669d = new C5526k0(1, 8);

    /* JADX INFO: renamed from: e */
    public static final C5526k0 f21670e = new C5526k0(2, 10);

    /* JADX INFO: renamed from: f */
    public static final C5526k0 f21671f = new C5526k0(3, 10);

    /* JADX INFO: renamed from: g */
    public static final C5526k0 f21672g = new C5526k0(4, 10);

    /* JADX INFO: renamed from: h */
    public static final C5526k0 f21673h = new C5526k0(5, 10);

    /* JADX INFO: renamed from: i */
    public static final C5526k0 f21674i = new C5526k0(6, 10);

    /* JADX INFO: renamed from: j */
    public static final C5526k0 f21675j = new C5526k0(6, 8);

    /* JADX INFO: renamed from: a */
    public final int f21676a;

    /* JADX INFO: renamed from: b */
    public final int f21677b;

    public C5526k0(int i10, int i11) {
        this.f21676a = i10;
        this.f21677b = i11;
    }

    /* JADX INFO: renamed from: c */
    public static String m25243c(int i10) {
        switch (i10) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    /* JADX INFO: renamed from: a */
    public int m25244a() {
        return this.f21677b;
    }

    /* JADX INFO: renamed from: b */
    public int m25245b() {
        return this.f21676a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m25246d() {
        return m25247e() && m25245b() != 1 && m25244a() == 10;
    }

    /* JADX INFO: renamed from: e */
    public boolean m25247e() {
        return (m25245b() == 0 || m25245b() == 2 || m25244a() == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5526k0) {
            C5526k0 c5526k0 = (C5526k0) obj;
            if (this.f21676a == c5526k0.m25245b() && this.f21677b == c5526k0.m25244a()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f21676a ^ 1000003) * 1000003) ^ this.f21677b;
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + m25243c(this.f21676a) + ", bitDepth=" + this.f21677b + "}";
    }
}
