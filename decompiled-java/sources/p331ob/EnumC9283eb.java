package p331ob;

/* JADX INFO: renamed from: ob.eb */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC9283eb {
    GOOGLE_ANALYTICS(0),
    GOOGLE_SIGNAL(1),
    SGTM(2),
    SGTM_CLIENT(3),
    GOOGLE_SIGNAL_PENDING(4),
    UNKNOWN(99);


    /* JADX INFO: renamed from: a */
    public final int f35304a;

    EnumC9283eb(int i10) {
        this.f35304a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC9283eb m37715a(int i10) {
        for (EnumC9283eb enumC9283eb : values()) {
            if (enumC9283eb.f35304a == i10) {
                return enumC9283eb;
            }
        }
        return UNKNOWN;
    }

    public final int zza() {
        return this.f35304a;
    }
}
