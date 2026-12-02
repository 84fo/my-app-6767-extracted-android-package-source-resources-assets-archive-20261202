package p335of;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: of.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9648e0<T> {

    /* JADX INFO: renamed from: a */
    public final Class<? extends Annotation> f36282a;

    /* JADX INFO: renamed from: b */
    public final Class<T> f36283b;

    /* JADX INFO: renamed from: of.e0$a */
    public @interface a {
    }

    public C9648e0(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f36282a = cls;
        this.f36283b = cls2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static <T> C9648e0<T> m38653a(Class<? extends Annotation> cls, Class<T> cls2) {
        return new C9648e0<>(cls, cls2);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static <T> C9648e0<T> m38654b(Class<T> cls) {
        return new C9648e0<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9648e0.class != obj.getClass()) {
            return false;
        }
        C9648e0 c9648e0 = (C9648e0) obj;
        if (this.f36283b.equals(c9648e0.f36283b)) {
            return this.f36282a.equals(c9648e0.f36282a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f36283b.hashCode() * 31) + this.f36282a.hashCode();
    }

    public String toString() {
        if (this.f36282a == a.class) {
            return this.f36283b.getName();
        }
        return "@" + this.f36282a.getName() + " " + this.f36283b.getName();
    }
}
