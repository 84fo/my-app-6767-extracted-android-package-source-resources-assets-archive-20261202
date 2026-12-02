package p454t7;

/* JADX INFO: renamed from: t7.i */
/* JADX INFO: loaded from: classes3.dex */
public class C11200i {

    /* JADX INFO: renamed from: a */
    public float f41501a;

    /* JADX INFO: renamed from: b */
    public int f41502b;

    /* JADX INFO: renamed from: a */
    public void m44085a(float f10) {
        float f11 = this.f41501a + f10;
        this.f41501a = f11;
        int i10 = this.f41502b + 1;
        this.f41502b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f41501a = f11 / 2.0f;
            this.f41502b = i10 / 2;
        }
    }
}
