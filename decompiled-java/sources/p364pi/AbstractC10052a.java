package p364pi;

/* JADX INFO: renamed from: pi.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10052a<T> implements InterfaceC10055d<T> {

    /* JADX INFO: renamed from: a */
    public int f37813a;

    /* JADX INFO: renamed from: b */
    public int f37814b;

    /* JADX INFO: renamed from: c */
    public int f37815c;

    /* JADX INFO: renamed from: d */
    public final float f37816d;

    public AbstractC10052a(int i10, int i11, float f10) {
        this.f37813a = i10;
        this.f37815c = i11;
        this.f37816d = f10;
    }

    @Override // p364pi.InterfaceC10055d
    /* JADX INFO: renamed from: b */
    public void mo40138b() {
        this.f37814b++;
        this.f37813a = (int) (this.f37813a * this.f37816d);
    }

    @Override // p364pi.InterfaceC10055d
    /* JADX INFO: renamed from: c */
    public boolean mo40139c() {
        return this.f37814b < this.f37815c;
    }

    @Override // p364pi.InterfaceC10055d
    /* JADX INFO: renamed from: d */
    public int mo40140d() {
        return this.f37813a;
    }
}
