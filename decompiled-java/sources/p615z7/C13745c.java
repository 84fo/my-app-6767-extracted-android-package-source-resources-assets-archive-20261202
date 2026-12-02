package p615z7;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: z7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13745c {

    /* JADX INFO: renamed from: a */
    public final String f50147a;

    public C13745c(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f50147a = str;
    }

    /* JADX INFO: renamed from: b */
    public static C13745c m52282b(@NonNull String str) {
        return new C13745c(str);
    }

    /* JADX INFO: renamed from: a */
    public String m52283a() {
        return this.f50147a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13745c) {
            return this.f50147a.equals(((C13745c) obj).f50147a);
        }
        return false;
    }

    public int hashCode() {
        return this.f50147a.hashCode() ^ 1000003;
    }

    @NonNull
    public String toString() {
        return "Encoding{name=\"" + this.f50147a + "\"}";
    }
}
