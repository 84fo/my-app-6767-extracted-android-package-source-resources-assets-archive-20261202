package je;

/* JADX INFO: renamed from: je.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C6855c {
    /* JADX INFO: renamed from: a */
    public static boolean m28827a(char c10) {
        return c10 >= 'a' && c10 <= 'z';
    }

    /* JADX INFO: renamed from: b */
    public static boolean m28828b(char c10) {
        return c10 >= 'A' && c10 <= 'Z';
    }

    /* JADX INFO: renamed from: c */
    public static char m28829c(char c10) {
        return m28828b(c10) ? (char) (c10 ^ ' ') : c10;
    }
}
