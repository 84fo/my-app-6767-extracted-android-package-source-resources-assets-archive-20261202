package ng;

import java.lang.reflect.Type;

/* JADX INFO: renamed from: ng.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8691f0 {
    /* JADX INFO: renamed from: a */
    public static boolean m35636a(Type type) {
        return (type instanceof Class) && ((Class) type).isPrimitive();
    }

    /* JADX INFO: renamed from: b */
    public static <T> Class<T> m35637b(Class<T> cls) {
        if (cls == Integer.TYPE) {
            return Integer.class;
        }
        if (cls == Float.TYPE) {
            return Float.class;
        }
        if (cls == Byte.TYPE) {
            return Byte.class;
        }
        if (cls == Double.TYPE) {
            return Double.class;
        }
        if (cls == Long.TYPE) {
            return Long.class;
        }
        if (cls == Character.TYPE) {
            return Character.class;
        }
        if (cls == Boolean.TYPE) {
            return Boolean.class;
        }
        if (cls == Short.TYPE) {
            return Short.class;
        }
        return cls == Void.TYPE ? Void.class : cls;
    }
}
