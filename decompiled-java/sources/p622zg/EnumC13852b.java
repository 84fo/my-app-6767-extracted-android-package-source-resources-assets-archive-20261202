package p622zg;

/* JADX INFO: renamed from: zg.b */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC13852b {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);


    /* JADX INFO: renamed from: a */
    public final int[] f50335a;

    /* JADX INFO: renamed from: b */
    public final int f50336b;

    EnumC13852b(int[] iArr, int i10) {
        this.f50335a = iArr;
        this.f50336b = i10;
    }

    /* JADX INFO: renamed from: a */
    public int m52427a() {
        return this.f50336b;
    }

    /* JADX INFO: renamed from: b */
    public int m52428b(C13853c c13853c) {
        char c10;
        int iM52434f = c13853c.m52434f();
        if (iM52434f <= 9) {
            c10 = 0;
        } else {
            c10 = iM52434f <= 26 ? (char) 1 : (char) 2;
        }
        return this.f50335a[c10];
    }
}
