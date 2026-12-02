package tf;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: tf.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C11370d {

    /* JADX INFO: renamed from: a */
    public final String f41770a;

    /* JADX INFO: renamed from: b */
    public final Map<Class<?>, Object> f41771b;

    /* JADX INFO: renamed from: tf.d$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f41772a;

        /* JADX INFO: renamed from: b */
        public Map<Class<?>, Object> f41773b = null;

        public b(String str) {
            this.f41772a = str;
        }

        @NonNull
        /* JADX INFO: renamed from: a */
        public C11370d m44449a() {
            return new C11370d(this.f41772a, this.f41773b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f41773b)));
        }

        @NonNull
        /* JADX INFO: renamed from: b */
        public <T extends Annotation> b m44450b(@NonNull T t8) {
            if (this.f41773b == null) {
                this.f41773b = new HashMap();
            }
            this.f41773b.put(t8.annotationType(), t8);
            return this;
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static b m44445a(@NonNull String str) {
        return new b(str);
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public static C11370d m44446d(@NonNull String str) {
        return new C11370d(str, Collections.EMPTY_MAP);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public String m44447b() {
        return this.f41770a;
    }

    /* JADX INFO: renamed from: c */
    public <T extends Annotation> T m44448c(@NonNull Class<T> cls) {
        return (T) this.f41771b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11370d)) {
            return false;
        }
        C11370d c11370d = (C11370d) obj;
        return this.f41770a.equals(c11370d.f41770a) && this.f41771b.equals(c11370d.f41771b);
    }

    public int hashCode() {
        return (this.f41770a.hashCode() * 31) + this.f41771b.hashCode();
    }

    @NonNull
    public String toString() {
        return "FieldDescriptor{name=" + this.f41770a + ", properties=" + this.f41771b.values() + "}";
    }

    public C11370d(String str, Map<Class<?>, Object> map) {
        this.f41770a = str;
        this.f41771b = map;
    }
}
