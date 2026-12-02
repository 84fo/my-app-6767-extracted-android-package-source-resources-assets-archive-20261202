package p111eo;

/* JADX INFO: renamed from: eo.h */
/* JADX INFO: loaded from: classes3.dex */
public class C4366h extends AbstractC4355a {

    /* JADX INFO: renamed from: g */
    public String f17833g;

    /* JADX INFO: renamed from: h */
    public Integer f17834h;

    /* JADX INFO: renamed from: i */
    public Integer f17835i;

    /* JADX INFO: renamed from: j */
    public int f17836j;

    /* JADX INFO: renamed from: k */
    public String f17837k;

    /* JADX INFO: renamed from: l */
    public String f17838l;

    /* JADX INFO: renamed from: p */
    public static void m21320p(Integer num, Integer num2) {
        if (num != null && num2 != null && num2.intValue() < num.intValue()) {
            throw new IllegalArgumentException("fence lengths required to be: closingFenceLength >= openingFenceLength");
        }
    }

    @Override // p111eo.AbstractC4377s
    /* JADX INFO: renamed from: a */
    public void mo21286a(InterfaceC4362d0 interfaceC4362d0) {
        interfaceC4362d0.mo21309p(this);
    }

    /* JADX INFO: renamed from: q */
    public int m21321q() {
        return this.f17836j;
    }

    /* JADX INFO: renamed from: r */
    public String m21322r() {
        return this.f17837k;
    }

    /* JADX INFO: renamed from: s */
    public String m21323s() {
        return this.f17838l;
    }

    /* JADX INFO: renamed from: t */
    public Integer m21324t() {
        return this.f17834h;
    }

    /* JADX INFO: renamed from: u */
    public void m21325u(Integer num) {
        if (num != null && num.intValue() < 3) {
            throw new IllegalArgumentException("closingFenceLength needs to be >= 3");
        }
        m21320p(this.f17834h, num);
        this.f17835i = num;
    }

    /* JADX INFO: renamed from: v */
    public void m21326v(String str) {
        this.f17833g = str;
    }

    /* JADX INFO: renamed from: w */
    public void m21327w(int i10) {
        this.f17836j = i10;
    }

    /* JADX INFO: renamed from: x */
    public void m21328x(String str) {
        this.f17837k = str;
    }

    /* JADX INFO: renamed from: y */
    public void m21329y(String str) {
        this.f17838l = str;
    }

    /* JADX INFO: renamed from: z */
    public void m21330z(Integer num) {
        if (num != null && num.intValue() < 3) {
            throw new IllegalArgumentException("openingFenceLength needs to be >= 3");
        }
        m21320p(num, this.f17835i);
        this.f17834h = num;
    }
}
