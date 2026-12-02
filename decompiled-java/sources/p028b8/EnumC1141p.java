package p028b8;

import android.util.SparseArray;

/* JADX INFO: renamed from: b8.p */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC1141p {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: h */
    public static final SparseArray<EnumC1141p> f4807h;

    /* JADX INFO: renamed from: a */
    public final int f4809a;

    static {
        EnumC1141p enumC1141p = DEFAULT;
        EnumC1141p enumC1141p2 = UNMETERED_ONLY;
        EnumC1141p enumC1141p3 = UNMETERED_OR_DAILY;
        EnumC1141p enumC1141p4 = FAST_IF_RADIO_AWAKE;
        EnumC1141p enumC1141p5 = NEVER;
        EnumC1141p enumC1141p6 = UNRECOGNIZED;
        SparseArray<EnumC1141p> sparseArray = new SparseArray<>();
        f4807h = sparseArray;
        sparseArray.put(0, enumC1141p);
        sparseArray.put(1, enumC1141p2);
        sparseArray.put(2, enumC1141p3);
        sparseArray.put(3, enumC1141p4);
        sparseArray.put(4, enumC1141p5);
        sparseArray.put(-1, enumC1141p6);
    }

    EnumC1141p(int i10) {
        this.f4809a = i10;
    }
}
