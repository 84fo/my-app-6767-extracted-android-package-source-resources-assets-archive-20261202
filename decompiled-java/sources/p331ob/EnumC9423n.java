package p331ob;

/* JADX INFO: renamed from: ob.n */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC9423n {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');


    /* JADX INFO: renamed from: a */
    public final char f35698a;

    EnumC9423n(char c10) {
        this.f35698a = c10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC9423n m38063a(char c10) {
        for (EnumC9423n enumC9423n : values()) {
            if (enumC9423n.f35698a == c10) {
                return enumC9423n;
            }
        }
        return UNSET;
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ char m38064b() {
        return this.f35698a;
    }
}
