package ye;

import java.lang.Enum;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: ye.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C13213h<E extends Enum<E>, O> {

    /* JADX INFO: renamed from: a */
    public final Map<E, O> f48414a;

    /* JADX INFO: renamed from: b */
    public final Map<O, E> f48415b;

    /* JADX INFO: renamed from: ye.h$b */
    public static final class b<E extends Enum<E>, O> {

        /* JADX INFO: renamed from: a */
        public Map<E, O> f48416a;

        /* JADX INFO: renamed from: b */
        public Map<O, E> f48417b;

        /* JADX INFO: renamed from: a */
        public b<E, O> m50496a(E e10, O o10) {
            this.f48416a.put(e10, o10);
            this.f48417b.put(o10, e10);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C13213h<E, O> m50497b() {
            return new C13213h<>(Collections.unmodifiableMap(this.f48416a), Collections.unmodifiableMap(this.f48417b));
        }

        public b() {
            this.f48416a = new HashMap();
            this.f48417b = new HashMap();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <E extends Enum<E>, O> b<E, O> m50493a() {
        return new b<>();
    }

    /* JADX INFO: renamed from: b */
    public O m50494b(E e10) throws GeneralSecurityException {
        O o10 = this.f48414a.get(e10);
        if (o10 != null) {
            return o10;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: " + e10);
    }

    /* JADX INFO: renamed from: c */
    public E m50495c(O o10) throws GeneralSecurityException {
        E e10 = this.f48415b.get(o10);
        if (e10 != null) {
            return e10;
        }
        throw new GeneralSecurityException("Unable to convert object enum: " + o10);
    }

    public C13213h(Map<E, O> map, Map<O, E> map2) {
        this.f48414a = map;
        this.f48415b = map2;
    }
}
