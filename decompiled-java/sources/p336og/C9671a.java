package p336og;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import ng.C8713x;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.InterfaceC7544b0;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C9671a<E> extends AbstractC7542a0<Object> {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC7544b0 f36337c = new a();

    /* JADX INFO: renamed from: a */
    public final Class<E> f36338a;

    /* JADX INFO: renamed from: b */
    public final AbstractC7542a0<E> f36339b;

    /* JADX INFO: renamed from: og.a$a */
    public class a implements InterfaceC7544b0 {
        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            Type typeM43303d = c10991a.m43303d();
            if (!(typeM43303d instanceof GenericArrayType) && (!(typeM43303d instanceof Class) || !((Class) typeM43303d).isArray())) {
                return null;
            }
            Type typeM35694g = C8713x.m35694g(typeM43303d);
            return new C9671a(c7548f, c7548f.m31298m(C10991a.m43299b(typeM35694g)), C8713x.m35698k(typeM35694g));
        }
    }

    public C9671a(C7548f c7548f, AbstractC7542a0<E> abstractC7542a0, Class<E> cls) {
        this.f36339b = new C9685o(c7548f, abstractC7542a0, cls);
        this.f36338a = cls;
    }

    @Override // p272lg.AbstractC7542a0
    public Object read(C11375a c11375a) throws IOException {
        if (c11375a.mo38746Q() == EnumC11376b.NULL) {
            c11375a.mo38744K();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c11375a.mo38747b();
        while (c11375a.mo38754p()) {
            arrayList.add(this.f36339b.read(c11375a));
        }
        c11375a.mo38749g();
        int size = arrayList.size();
        if (!this.f36338a.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.f36338a, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.f36338a, size);
        for (int i10 = 0; i10 < size; i10++) {
            Array.set(objNewInstance, i10, arrayList.get(i10));
        }
        return objNewInstance;
    }

    @Override // p272lg.AbstractC7542a0
    public void write(C11377c c11377c, Object obj) throws IOException {
        if (obj == null) {
            c11377c.mo38775s();
            return;
        }
        c11377c.mo38767d();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f36339b.write(c11377c, (E) Array.get(obj, i10));
        }
        c11377c.mo38772g();
    }
}
