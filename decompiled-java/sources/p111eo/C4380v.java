package p111eo;

/* JADX INFO: renamed from: eo.v */
/* JADX INFO: loaded from: classes3.dex */
public class C4380v extends AbstractC4375q {

    /* JADX INFO: renamed from: h */
    public String f17863h;

    /* JADX INFO: renamed from: i */
    public Integer f17864i;

    @Override // p111eo.AbstractC4377s
    /* JADX INFO: renamed from: a */
    public void mo21286a(InterfaceC4362d0 interfaceC4362d0) {
        interfaceC4362d0.mo21315z(this);
    }

    /* JADX INFO: renamed from: r */
    public String m21358r() {
        return this.f17863h;
    }

    /* JADX INFO: renamed from: s */
    public Integer m21359s() {
        return this.f17864i;
    }

    @Deprecated
    /* JADX INFO: renamed from: t */
    public int m21360t() {
        Integer num = this.f17864i;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: u */
    public void m21361u(String str) {
        this.f17863h = str;
    }

    /* JADX INFO: renamed from: v */
    public void m21362v(Integer num) {
        this.f17864i = num;
    }

    @Deprecated
    /* JADX INFO: renamed from: w */
    public void m21363w(int i10) {
        this.f17864i = i10 != 0 ? Integer.valueOf(i10) : null;
    }
}
