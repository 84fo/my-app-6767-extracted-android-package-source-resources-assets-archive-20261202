package hn;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: renamed from: hn.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C6228b extends AbstractC6234h<Object> {

    /* JADX INFO: renamed from: c */
    public static final AbstractC6234h.e f23725c = new a();

    /* JADX INFO: renamed from: a */
    public final Class<?> f23726a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6234h<Object> f23727b;

    /* JADX INFO: renamed from: hn.b$a */
    public class a implements AbstractC6234h.e {
        @Override // hn.AbstractC6234h.e
        public AbstractC6234h<?> create(Type type, Set<? extends Annotation> set, C6249w c6249w) {
            Type typeM26922a = C6227a0.m26922a(type);
            if (typeM26922a != null && set.isEmpty()) {
                return new C6228b(C6227a0.m26928g(typeM26922a), c6249w.m27072d(typeM26922a)).nullSafe();
            }
            return null;
        }
    }

    public C6228b(Class<?> cls, AbstractC6234h<Object> abstractC6234h) {
        this.f23726a = cls;
        this.f23727b = abstractC6234h;
    }

    @Override // hn.AbstractC6234h
    public Object fromJson(AbstractC6239m abstractC6239m) {
        ArrayList arrayList = new ArrayList();
        abstractC6239m.mo26958a();
        while (abstractC6239m.mo26963f()) {
            arrayList.add(this.f23727b.fromJson(abstractC6239m));
        }
        abstractC6239m.mo26960c();
        Object objNewInstance = Array.newInstance(this.f23726a, arrayList.size());
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Array.set(objNewInstance, i10, arrayList.get(i10));
        }
        return objNewInstance;
    }

    @Override // hn.AbstractC6234h
    public void toJson(AbstractC6246t abstractC6246t, Object obj) {
        abstractC6246t.mo27004a();
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f23727b.toJson(abstractC6246t, Array.get(obj, i10));
        }
        abstractC6246t.mo27008e();
    }

    public String toString() {
        return this.f23727b + ".array()";
    }
}
