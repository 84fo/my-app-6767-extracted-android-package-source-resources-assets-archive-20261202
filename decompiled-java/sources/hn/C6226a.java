package hn;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p225jn.C6898c;

/* JADX INFO: renamed from: hn.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6226a implements AbstractC6234h.e {

    /* JADX INFO: renamed from: a */
    public final List<f> f23699a;

    /* JADX INFO: renamed from: b */
    public final List<f> f23700b;

    /* JADX INFO: renamed from: hn.a$a */
    public class a extends AbstractC6234h<Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ f f23701a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC6234h f23702b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C6249w f23703c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ f f23704d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Set f23705e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Type f23706f;

        public a(f fVar, AbstractC6234h abstractC6234h, C6249w c6249w, f fVar2, Set set, Type type) {
            this.f23701a = fVar;
            this.f23702b = abstractC6234h;
            this.f23703c = c6249w;
            this.f23704d = fVar2;
            this.f23705e = set;
            this.f23706f = type;
        }

        @Override // hn.AbstractC6234h
        public Object fromJson(AbstractC6239m abstractC6239m) throws IOException {
            f fVar = this.f23704d;
            if (fVar == null) {
                return this.f23702b.fromJson(abstractC6239m);
            }
            if (!fVar.f23724g && abstractC6239m.mo26973w() == AbstractC6239m.c.NULL) {
                abstractC6239m.mo26970p();
                return null;
            }
            try {
                return this.f23704d.mo26919b(this.f23703c, abstractC6239m);
            } catch (InvocationTargetException e10) {
                Throwable cause = e10.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                throw new C6236j(cause + " at " + abstractC6239m.m26974x(), cause);
            }
        }

        @Override // hn.AbstractC6234h
        public void toJson(AbstractC6246t abstractC6246t, Object obj) throws IOException {
            f fVar = this.f23701a;
            if (fVar == null) {
                this.f23702b.toJson(abstractC6246t, obj);
                return;
            }
            if (!fVar.f23724g && obj == null) {
                abstractC6246t.mo27015p();
                return;
            }
            try {
                fVar.mo26917e(this.f23703c, abstractC6246t, obj);
            } catch (InvocationTargetException e10) {
                Throwable cause = e10.getCause();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                throw new C6236j(cause + " at " + abstractC6246t.m27041x(), cause);
            }
        }

        public String toString() {
            return "JsonAdapter" + this.f23705e + "(" + this.f23706f + ")";
        }
    }

    /* JADX INFO: renamed from: hn.a$b */
    public class b extends f {
        public b(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z10) {
            super(type, set, obj, method, i10, i11, z10);
        }

        @Override // hn.C6226a.f
        /* JADX INFO: renamed from: e */
        public void mo26917e(C6249w c6249w, AbstractC6246t abstractC6246t, Object obj) {
            m26921d(abstractC6246t, obj);
        }
    }

    /* JADX INFO: renamed from: hn.a$c */
    public class c extends f {

        /* JADX INFO: renamed from: h */
        public AbstractC6234h<Object> f23708h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Type[] f23709i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Type f23710j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Set f23711k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Set f23712l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z10, Type[] typeArr, Type type2, Set set2, Set set3) {
            super(type, set, obj, method, i10, i11, z10);
            this.f23709i = typeArr;
            this.f23710j = type2;
            this.f23711k = set2;
            this.f23712l = set3;
        }

        @Override // hn.C6226a.f
        /* JADX INFO: renamed from: a */
        public void mo26918a(C6249w c6249w, AbstractC6234h.e eVar) {
            super.mo26918a(c6249w, eVar);
            this.f23708h = (C6227a0.m26925d(this.f23709i[0], this.f23710j) && this.f23711k.equals(this.f23712l)) ? c6249w.m27076i(eVar, this.f23710j, this.f23712l) : c6249w.m27073e(this.f23710j, this.f23712l);
        }

        @Override // hn.C6226a.f
        /* JADX INFO: renamed from: e */
        public void mo26917e(C6249w c6249w, AbstractC6246t abstractC6246t, Object obj) {
            this.f23708h.toJson(abstractC6246t, m26920c(obj));
        }
    }

    /* JADX INFO: renamed from: hn.a$d */
    public class d extends f {
        public d(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z10) {
            super(type, set, obj, method, i10, i11, z10);
        }

        @Override // hn.C6226a.f
        /* JADX INFO: renamed from: b */
        public Object mo26919b(C6249w c6249w, AbstractC6239m abstractC6239m) {
            return m26920c(abstractC6239m);
        }
    }

    /* JADX INFO: renamed from: hn.a$e */
    public class e extends f {

        /* JADX INFO: renamed from: h */
        public AbstractC6234h<Object> f23713h;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Type[] f23714i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Type f23715j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Set f23716k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Set f23717l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Type type, Set set, Object obj, Method method, int i10, int i11, boolean z10, Type[] typeArr, Type type2, Set set2, Set set3) {
            super(type, set, obj, method, i10, i11, z10);
            this.f23714i = typeArr;
            this.f23715j = type2;
            this.f23716k = set2;
            this.f23717l = set3;
        }

        @Override // hn.C6226a.f
        /* JADX INFO: renamed from: a */
        public void mo26918a(C6249w c6249w, AbstractC6234h.e eVar) {
            super.mo26918a(c6249w, eVar);
            this.f23713h = (C6227a0.m26925d(this.f23714i[0], this.f23715j) && this.f23716k.equals(this.f23717l)) ? c6249w.m27076i(eVar, this.f23714i[0], this.f23716k) : c6249w.m27073e(this.f23714i[0], this.f23716k);
        }

        @Override // hn.C6226a.f
        /* JADX INFO: renamed from: b */
        public Object mo26919b(C6249w c6249w, AbstractC6239m abstractC6239m) {
            return m26920c(this.f23713h.fromJson(abstractC6239m));
        }
    }

    /* JADX INFO: renamed from: hn.a$f */
    public static abstract class f {

        /* JADX INFO: renamed from: a */
        public final Type f23718a;

        /* JADX INFO: renamed from: b */
        public final Set<? extends Annotation> f23719b;

        /* JADX INFO: renamed from: c */
        public final Object f23720c;

        /* JADX INFO: renamed from: d */
        public final Method f23721d;

        /* JADX INFO: renamed from: e */
        public final int f23722e;

        /* JADX INFO: renamed from: f */
        public final AbstractC6234h<?>[] f23723f;

        /* JADX INFO: renamed from: g */
        public final boolean f23724g;

        public f(Type type, Set<? extends Annotation> set, Object obj, Method method, int i10, int i11, boolean z10) {
            this.f23718a = C6898c.m28971a(type);
            this.f23719b = set;
            this.f23720c = obj;
            this.f23721d = method;
            this.f23722e = i11;
            this.f23723f = new AbstractC6234h[i10 - i11];
            this.f23724g = z10;
        }

        /* JADX INFO: renamed from: a */
        public void mo26918a(C6249w c6249w, AbstractC6234h.e eVar) {
            if (this.f23723f.length > 0) {
                Type[] genericParameterTypes = this.f23721d.getGenericParameterTypes();
                Annotation[][] parameterAnnotations = this.f23721d.getParameterAnnotations();
                int length = genericParameterTypes.length;
                for (int i10 = this.f23722e; i10 < length; i10++) {
                    Type type = ((ParameterizedType) genericParameterTypes[i10]).getActualTypeArguments()[0];
                    Set<? extends Annotation> setM28982l = C6898c.m28982l(parameterAnnotations[i10]);
                    this.f23723f[i10 - this.f23722e] = (C6227a0.m26925d(this.f23718a, type) && this.f23719b.equals(setM28982l)) ? c6249w.m27076i(eVar, type, setM28982l) : c6249w.m27073e(type, setM28982l);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public Object mo26919b(C6249w c6249w, AbstractC6239m abstractC6239m) {
            throw new AssertionError();
        }

        /* JADX INFO: renamed from: c */
        public Object m26920c(Object obj) {
            AbstractC6234h<?>[] abstractC6234hArr = this.f23723f;
            Object[] objArr = new Object[abstractC6234hArr.length + 1];
            objArr[0] = obj;
            System.arraycopy(abstractC6234hArr, 0, objArr, 1, abstractC6234hArr.length);
            try {
                return this.f23721d.invoke(this.f23720c, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        /* JADX INFO: renamed from: d */
        public Object m26921d(Object obj, Object obj2) {
            AbstractC6234h<?>[] abstractC6234hArr = this.f23723f;
            Object[] objArr = new Object[abstractC6234hArr.length + 2];
            objArr[0] = obj;
            objArr[1] = obj2;
            System.arraycopy(abstractC6234hArr, 0, objArr, 2, abstractC6234hArr.length);
            try {
                return this.f23721d.invoke(this.f23720c, objArr);
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        /* JADX INFO: renamed from: e */
        public void mo26917e(C6249w c6249w, AbstractC6246t abstractC6246t, Object obj) {
            throw new AssertionError();
        }
    }

    public C6226a(List<f> list, List<f> list2) {
        this.f23699a = list;
        this.f23700b = list2;
    }

    /* JADX INFO: renamed from: a */
    public static f m26912a(Object obj, Method method) {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Set<? extends Annotation> setM28981k = C6898c.m28981k(method);
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        int length = genericParameterTypes.length;
        Class cls = Void.TYPE;
        if (length >= 1 && genericParameterTypes[0] == AbstractC6239m.class && genericReturnType != cls && m26915d(1, genericParameterTypes)) {
            return new d(genericReturnType, setM28981k, obj, method, genericParameterTypes.length, 1, true);
        }
        if (genericParameterTypes.length == 1 && genericReturnType != cls) {
            return new e(genericReturnType, setM28981k, obj, method, genericParameterTypes.length, 1, C6898c.m28976f(parameterAnnotations[0]), genericParameterTypes, genericReturnType, C6898c.m28982l(parameterAnnotations[0]), setM28981k);
        }
        throw new IllegalArgumentException("Unexpected signature for " + method + ".\n@FromJson method signatures may have one of the following structures:\n    <any access modifier> R fromJson(JsonReader jsonReader) throws <any>;\n    <any access modifier> R fromJson(JsonReader jsonReader, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R fromJson(T value) throws <any>;\n");
    }

    /* JADX INFO: renamed from: b */
    public static f m26913b(List<f> list, Type type, Set<? extends Annotation> set) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            f fVar = list.get(i10);
            if (C6227a0.m26925d(fVar.f23718a, type) && fVar.f23719b.equals(set)) {
                return fVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static C6226a m26914c(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Method method : superclass.getDeclaredMethods()) {
                if (method.isAnnotationPresent(InterfaceC6252z.class)) {
                    f fVarM26916e = m26916e(obj, method);
                    f fVarM26913b = m26913b(arrayList, fVarM26916e.f23718a, fVarM26916e.f23719b);
                    if (fVarM26913b != null) {
                        throw new IllegalArgumentException("Conflicting @ToJson methods:\n    " + fVarM26913b.f23721d + "\n    " + fVarM26916e.f23721d);
                    }
                    arrayList.add(fVarM26916e);
                }
                if (method.isAnnotationPresent(InterfaceC6232f.class)) {
                    f fVarM26912a = m26912a(obj, method);
                    f fVarM26913b2 = m26913b(arrayList2, fVarM26912a.f23718a, fVarM26912a.f23719b);
                    if (fVarM26913b2 != null) {
                        throw new IllegalArgumentException("Conflicting @FromJson methods:\n    " + fVarM26913b2.f23721d + "\n    " + fVarM26912a.f23721d);
                    }
                    arrayList2.add(fVarM26912a);
                }
            }
        }
        if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
            return new C6226a(arrayList, arrayList2);
        }
        throw new IllegalArgumentException("Expected at least one @ToJson or @FromJson method on " + obj.getClass().getName());
    }

    /* JADX INFO: renamed from: d */
    public static boolean m26915d(int i10, Type[] typeArr) {
        int length = typeArr.length;
        while (i10 < length) {
            Type type = typeArr[i10];
            if (!(type instanceof ParameterizedType) || ((ParameterizedType) type).getRawType() != AbstractC6234h.class) {
                return false;
            }
            i10++;
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static f m26916e(Object obj, Method method) {
        method.setAccessible(true);
        Type genericReturnType = method.getGenericReturnType();
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        int length = genericParameterTypes.length;
        Class cls = Void.TYPE;
        if (length >= 2 && genericParameterTypes[0] == AbstractC6246t.class && genericReturnType == cls && m26915d(2, genericParameterTypes)) {
            return new b(genericParameterTypes[1], C6898c.m28982l(parameterAnnotations[1]), obj, method, genericParameterTypes.length, 2, true);
        }
        if (genericParameterTypes.length == 1 && genericReturnType != cls) {
            Set<? extends Annotation> setM28981k = C6898c.m28981k(method);
            Set<? extends Annotation> setM28982l = C6898c.m28982l(parameterAnnotations[0]);
            return new c(genericParameterTypes[0], setM28982l, obj, method, genericParameterTypes.length, 1, C6898c.m28976f(parameterAnnotations[0]), genericParameterTypes, genericReturnType, setM28982l, setM28981k);
        }
        throw new IllegalArgumentException("Unexpected signature for " + method + ".\n@ToJson method signatures may have one of the following structures:\n    <any access modifier> void toJson(JsonWriter writer, T value) throws <any>;\n    <any access modifier> void toJson(JsonWriter writer, T value, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R toJson(T value) throws <any>;\n");
    }

    @Override // hn.AbstractC6234h.e
    public AbstractC6234h<?> create(Type type, Set<? extends Annotation> set, C6249w c6249w) {
        f fVarM26913b = m26913b(this.f23699a, type, set);
        f fVarM26913b2 = m26913b(this.f23700b, type, set);
        AbstractC6234h abstractC6234hM27076i = null;
        if (fVarM26913b == null && fVarM26913b2 == null) {
            return null;
        }
        if (fVarM26913b == null || fVarM26913b2 == null) {
            try {
                abstractC6234hM27076i = c6249w.m27076i(this, type, set);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("No " + (fVarM26913b == null ? "@ToJson" : "@FromJson") + " adapter for " + C6898c.m28991u(type, set), e10);
            }
        }
        AbstractC6234h abstractC6234h = abstractC6234hM27076i;
        if (fVarM26913b != null) {
            fVarM26913b.mo26918a(c6249w, this);
        }
        if (fVarM26913b2 != null) {
            fVarM26913b2.mo26918a(c6249w, this);
        }
        return new a(fVarM26913b, abstractC6234h, c6249w, fVarM26913b2, set, type);
    }
}
