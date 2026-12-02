package p064d2;

/* JADX INFO: renamed from: d2.g */
/* JADX INFO: loaded from: classes.dex */
public class C3534g extends C3533f {

    /* JADX INFO: renamed from: m */
    public int f15259m;

    public C3534g(AbstractC3543p abstractC3543p) {
        super(abstractC3543p);
        if (abstractC3543p instanceof C3539l) {
            this.f15242e = C3533f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f15242e = C3533f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // p064d2.C3533f
    /* JADX INFO: renamed from: d */
    public void mo18715d(int i10) {
        if (this.f15247j) {
            return;
        }
        this.f15247j = true;
        this.f15244g = i10;
        for (InterfaceC3531d interfaceC3531d : this.f15248k) {
            interfaceC3531d.mo18690a(interfaceC3531d);
        }
    }
}
