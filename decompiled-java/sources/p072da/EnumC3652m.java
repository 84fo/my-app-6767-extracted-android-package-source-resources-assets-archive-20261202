package p072da;

/* JADX INFO: renamed from: da.m */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3652m implements InterfaceC3611a {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ECDH_HKDF_256(-25),
    ES384(-35),
    ES512(-36);


    /* JADX INFO: renamed from: a */
    public final int f15687a;

    EnumC3652m(int i10) {
        this.f15687a = i10;
    }

    @Override // p072da.InterfaceC3611a
    /* JADX INFO: renamed from: a */
    public int mo19107a() {
        return this.f15687a;
    }
}
