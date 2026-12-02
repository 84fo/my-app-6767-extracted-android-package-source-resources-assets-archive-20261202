package lt;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: lt.p */
/* JADX INFO: loaded from: classes3.dex */
public class C7705p<T> {

    /* JADX INFO: renamed from: a */
    public final String f29337a;

    public C7705p(@NonNull String str) {
        this.f29337a = str;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static <T> C7705p<T> m31825b(@NonNull String str) {
        return new C7705p<>(str);
    }

    /* JADX INFO: renamed from: a */
    public T m31826a(@NonNull InterfaceC7707r interfaceC7707r) {
        return (T) interfaceC7707r.mo31831a(this);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public T m31827c(@NonNull InterfaceC7707r interfaceC7707r) {
        T tM31826a = m31826a(interfaceC7707r);
        if (tM31826a != null) {
            return tM31826a;
        }
        throw new NullPointerException(this.f29337a);
    }

    /* JADX INFO: renamed from: d */
    public void m31828d(@NonNull InterfaceC7707r interfaceC7707r, T t8) {
        interfaceC7707r.mo31832b(this, t8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f29337a.equals(((C7705p) obj).f29337a);
    }

    public int hashCode() {
        return this.f29337a.hashCode();
    }

    public String toString() {
        return "Prop{name='" + this.f29337a + "'}";
    }
}
