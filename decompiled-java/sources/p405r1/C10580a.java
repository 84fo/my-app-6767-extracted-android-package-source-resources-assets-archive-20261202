package p405r1;

import java.util.Objects;
import p144g0.C5507f1;

/* JADX INFO: renamed from: r1.a */
/* JADX INFO: loaded from: classes.dex */
public class C10580a {

    /* JADX INFO: renamed from: a */
    public final a f39534a;

    /* JADX INFO: renamed from: b */
    public final C5507f1.j f39535b;

    /* JADX INFO: renamed from: r1.a$a */
    public enum a {
        PREVIEW_VIEW,
        SCREEN_FLASH_VIEW
    }

    public C10580a(a aVar, C5507f1.j jVar) {
        this.f39534a = aVar;
        this.f39535b = jVar;
    }

    /* JADX INFO: renamed from: a */
    public a m41863a() {
        return this.f39534a;
    }

    /* JADX INFO: renamed from: b */
    public C5507f1.j m41864b() {
        return this.f39535b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10580a)) {
            return false;
        }
        C10580a c10580a = (C10580a) obj;
        return this.f39534a == c10580a.f39534a && Objects.equals(this.f39535b, c10580a.f39535b);
    }

    public int hashCode() {
        return Objects.hash(this.f39534a, this.f39535b);
    }
}
