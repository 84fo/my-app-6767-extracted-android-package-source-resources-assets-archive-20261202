package p030bk;

/* JADX INFO: renamed from: bk.c */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1341c {
    HOME("HOME_TAG"),
    GAMES("GAMES_TAG"),
    AVATAR("AVATAR_EDITOR_TAG"),
    MORE("MORE_TAG"),
    GAME_DETAILS("GAME_DETAILS_TAG", new String[]{"gameId"}),
    PROFILE("PROFILE_TAG", new String[]{"userId"}),
    CATALOG("CATALOG_TAG"),
    FRIENDS("FRIENDS_TAG"),
    UNKNOWN("unknown");


    /* JADX INFO: renamed from: a */
    public final String f5750a;

    /* JADX INFO: renamed from: b */
    public final String[] f5751b;

    EnumC1341c(String str, String[] strArr) {
        this.f5750a = str;
        this.f5751b = strArr;
    }

    /* JADX INFO: renamed from: b */
    public String m7469b() {
        return this.f5750a;
    }

    /* JADX INFO: renamed from: c */
    public int m7470c() {
        return this.f5751b.length;
    }

    /* JADX INFO: renamed from: d */
    public String[] m7471d() {
        return this.f5751b;
    }

    EnumC1341c(String str) {
        this(str, new String[0]);
    }
}
