package p072da;

/* JADX INFO: renamed from: da.x */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC3685x implements InterfaceC3611a {
    RS256(-257),
    RS384(-258),
    RS512(-259),
    LEGACY_RS1(-262),
    PS256(-37),
    PS384(-38),
    PS512(-39),
    RS1(-65535);


    /* JADX INFO: renamed from: a */
    public final int f15781a;

    EnumC3685x(int i10) {
        this.f15781a = i10;
    }

    @Override // p072da.InterfaceC3611a
    /* JADX INFO: renamed from: a */
    public int mo19107a() {
        return this.f15781a;
    }
}
