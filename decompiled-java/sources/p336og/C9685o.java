package p336og;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;

/* JADX INFO: renamed from: og.o */
/* JADX INFO: loaded from: classes2.dex */
public final class C9685o<T> extends AbstractC7542a0<T> {

    /* JADX INFO: renamed from: a */
    public final C7548f f36424a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7542a0<T> f36425b;

    /* JADX INFO: renamed from: c */
    public final Type f36426c;

    public C9685o(C7548f c7548f, AbstractC7542a0<T> abstractC7542a0, Type type) {
        this.f36424a = c7548f;
        this.f36425b = abstractC7542a0;
        this.f36426c = type;
    }

    /* JADX INFO: renamed from: a */
    public static Type m38807a(Type type, Object obj) {
        if (obj != null) {
            return ((type instanceof Class) || (type instanceof TypeVariable)) ? obj.getClass() : type;
        }
        return type;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m38808b(AbstractC7542a0<?> abstractC7542a0) {
        AbstractC7542a0<?> abstractC7542a0Mo31322a;
        while ((abstractC7542a0 instanceof AbstractC9683m) && (abstractC7542a0Mo31322a = ((AbstractC9683m) abstractC7542a0).mo31322a()) != abstractC7542a0) {
            abstractC7542a0 = abstractC7542a0Mo31322a;
        }
        return abstractC7542a0 instanceof C9682l.c;
    }

    @Override // p272lg.AbstractC7542a0
    public T read(C11375a c11375a) {
        return this.f36425b.read(c11375a);
    }

    @Override // p272lg.AbstractC7542a0
    public void write(C11377c c11377c, T t8) {
        AbstractC7542a0<T> abstractC7542a0M31298m = this.f36425b;
        Type typeM38807a = m38807a(this.f36426c, t8);
        if (typeM38807a != this.f36426c) {
            abstractC7542a0M31298m = this.f36424a.m31298m(C10991a.m43299b(typeM38807a));
            if ((abstractC7542a0M31298m instanceof C9682l.c) && !m38808b(this.f36425b)) {
                abstractC7542a0M31298m = this.f36425b;
            }
        }
        abstractC7542a0M31298m.write(c11377c, t8);
    }
}
