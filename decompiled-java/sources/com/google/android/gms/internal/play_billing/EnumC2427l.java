package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2427l {
    RESPONSE_CODE_UNSPECIFIED(-999),
    SERVICE_TIMEOUT(-3),
    FEATURE_NOT_SUPPORTED(-2),
    SERVICE_DISCONNECTED(-1),
    OK(0),
    USER_CANCELED(1),
    SERVICE_UNAVAILABLE(2),
    BILLING_UNAVAILABLE(3),
    ITEM_UNAVAILABLE(4),
    DEVELOPER_ERROR(5),
    ERROR(6),
    ITEM_ALREADY_OWNED(7),
    ITEM_NOT_OWNED(8),
    EXPIRED_OFFER_TOKEN(11),
    NETWORK_ERROR(12);


    /* JADX INFO: renamed from: q */
    public static final AbstractC2483q0 f9259q;

    /* JADX INFO: renamed from: a */
    public final int f9261a;

    static {
        C2472p0 c2472p0 = new C2472p0();
        for (EnumC2427l enumC2427l : values()) {
            c2472p0.m12017a(Integer.valueOf(enumC2427l.f9261a), enumC2427l);
        }
        f9259q = c2472p0.m12018b();
    }

    EnumC2427l(int i10) {
        this.f9261a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC2427l m11912a(int i10) {
        AbstractC2483q0 abstractC2483q0 = f9259q;
        Integer numValueOf = Integer.valueOf(i10);
        return !abstractC2483q0.containsKey(numValueOf) ? RESPONSE_CODE_UNSPECIFIED : (EnumC2427l) abstractC2483q0.get(numValueOf);
    }
}
