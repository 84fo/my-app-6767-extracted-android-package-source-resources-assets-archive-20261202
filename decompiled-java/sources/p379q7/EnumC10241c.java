package p379q7;

/* JADX INFO: renamed from: q7.c */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC10241c {
    JSON(".json"),
    ZIP(".zip"),
    GZIP(".gz");


    /* JADX INFO: renamed from: a */
    public final String f38763a;

    EnumC10241c(String str) {
        this.f38763a = str;
    }

    /* JADX INFO: renamed from: b */
    public String m41060b() {
        return ".temp" + this.f38763a;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f38763a;
    }
}
