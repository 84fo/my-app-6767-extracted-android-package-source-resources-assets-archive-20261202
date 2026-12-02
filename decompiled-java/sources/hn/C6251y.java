package hn;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p225jn.C6898c;

/* JADX INFO: renamed from: hn.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C6251y {

    /* JADX INFO: renamed from: a */
    public static final AbstractC6234h.e f23876a = new c();

    /* JADX INFO: renamed from: b */
    public static final AbstractC6234h<Boolean> f23877b = new d();

    /* JADX INFO: renamed from: c */
    public static final AbstractC6234h<Byte> f23878c = new e();

    /* JADX INFO: renamed from: d */
    public static final AbstractC6234h<Character> f23879d = new f();

    /* JADX INFO: renamed from: e */
    public static final AbstractC6234h<Double> f23880e = new g();

    /* JADX INFO: renamed from: f */
    public static final AbstractC6234h<Float> f23881f = new h();

    /* JADX INFO: renamed from: g */
    public static final AbstractC6234h<Integer> f23882g = new i();

    /* JADX INFO: renamed from: h */
    public static final AbstractC6234h<Long> f23883h = new j();

    /* JADX INFO: renamed from: i */
    public static final AbstractC6234h<Short> f23884i = new k();

    /* JADX INFO: renamed from: j */
    public static final AbstractC6234h<String> f23885j = new a();

    /* JADX INFO: renamed from: hn.y$a */
    public class a extends AbstractC6234h<String> {
        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String fromJson(AbstractC6239m abstractC6239m) {
            return abstractC6239m.mo26972s();
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, String str) {
            abstractC6246t.mo27001Q(str);
        }

        public String toString() {
            return "JsonAdapter(String)";
        }
    }

    /* JADX INFO: renamed from: hn.y$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23886a;

        static {
            int[] iArr = new int[AbstractC6239m.c.values().length];
            f23886a = iArr;
            try {
                iArr[AbstractC6239m.c.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23886a[AbstractC6239m.c.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23886a[AbstractC6239m.c.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23886a[AbstractC6239m.c.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23886a[AbstractC6239m.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23886a[AbstractC6239m.c.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: hn.y$c */
    public class c implements AbstractC6234h.e {
        @Override // hn.AbstractC6234h.e
        public AbstractC6234h<?> create(Type type, Set<? extends Annotation> set, C6249w c6249w) throws NoSuchMethodException {
            if (!set.isEmpty()) {
                return null;
            }
            if (type == Boolean.TYPE) {
                return C6251y.f23877b;
            }
            if (type == Byte.TYPE) {
                return C6251y.f23878c;
            }
            if (type == Character.TYPE) {
                return C6251y.f23879d;
            }
            if (type == Double.TYPE) {
                return C6251y.f23880e;
            }
            if (type == Float.TYPE) {
                return C6251y.f23881f;
            }
            if (type == Integer.TYPE) {
                return C6251y.f23882g;
            }
            if (type == Long.TYPE) {
                return C6251y.f23883h;
            }
            if (type == Short.TYPE) {
                return C6251y.f23884i;
            }
            if (type == Boolean.class) {
                return C6251y.f23877b.nullSafe();
            }
            if (type == Byte.class) {
                return C6251y.f23878c.nullSafe();
            }
            if (type == Character.class) {
                return C6251y.f23879d.nullSafe();
            }
            if (type == Double.class) {
                return C6251y.f23880e.nullSafe();
            }
            if (type == Float.class) {
                return C6251y.f23881f.nullSafe();
            }
            if (type == Integer.class) {
                return C6251y.f23882g.nullSafe();
            }
            if (type == Long.class) {
                return C6251y.f23883h.nullSafe();
            }
            if (type == Short.class) {
                return C6251y.f23884i.nullSafe();
            }
            if (type == String.class) {
                return C6251y.f23885j.nullSafe();
            }
            if (type == Object.class) {
                return new m(c6249w).nullSafe();
            }
            Class<?> clsM26928g = C6227a0.m26928g(type);
            AbstractC6234h<?> abstractC6234hM28974d = C6898c.m28974d(c6249w, type, clsM26928g);
            if (abstractC6234hM28974d != null) {
                return abstractC6234hM28974d;
            }
            if (clsM26928g.isEnum()) {
                return new l(clsM26928g).nullSafe();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: hn.y$d */
    public class d extends AbstractC6234h<Boolean> {
        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean fromJson(AbstractC6239m abstractC6239m) {
            return Boolean.valueOf(abstractC6239m.mo26965h());
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, Boolean bool) {
            abstractC6246t.mo27002T(bool.booleanValue());
        }

        public String toString() {
            return "JsonAdapter(Boolean)";
        }
    }

    /* JADX INFO: renamed from: hn.y$e */
    public class e extends AbstractC6234h<Byte> {
        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte fromJson(AbstractC6239m abstractC6239m) {
            return Byte.valueOf((byte) C6251y.m27085a(abstractC6239m, "a byte", -128, 255));
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, Byte b) {
            abstractC6246t.mo26998K(b.intValue() & 255);
        }

        public String toString() {
            return "JsonAdapter(Byte)";
        }
    }

    /* JADX INFO: renamed from: hn.y$f */
    public class f extends AbstractC6234h<Character> {
        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character fromJson(AbstractC6239m abstractC6239m) {
            String strMo26972s = abstractC6239m.mo26972s();
            if (strMo26972s.length() <= 1) {
                return Character.valueOf(strMo26972s.charAt(0));
            }
            throw new C6236j(String.format("Expected %s but was %s at path %s", "a char", '\"' + strMo26972s + '\"', abstractC6239m.m26974x()));
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, Character ch2) {
            abstractC6246t.mo27001Q(ch2.toString());
        }

        public String toString() {
            return "JsonAdapter(Character)";
        }
    }

    /* JADX INFO: renamed from: hn.y$g */
    public class g extends AbstractC6234h<Double> {
        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double fromJson(AbstractC6239m abstractC6239m) {
            return Double.valueOf(abstractC6239m.mo26966k());
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, Double d10) {
            abstractC6246t.mo26997I(d10.doubleValue());
        }

        public String toString() {
            return "JsonAdapter(Double)";
        }
    }

    /* JADX INFO: renamed from: hn.y$h */
    public class h extends AbstractC6234h<Float> {
        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float fromJson(AbstractC6239m abstractC6239m) {
            float fMo26966k = (float) abstractC6239m.mo26966k();
            if (abstractC6239m.m26964g() || !Float.isInfinite(fMo26966k)) {
                return Float.valueOf(fMo26966k);
            }
            throw new C6236j("JSON forbids NaN and infinities: " + fMo26966k + " at path " + abstractC6239m.m26974x());
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, Float f10) {
            f10.getClass();
            abstractC6246t.mo27000O(f10);
        }

        public String toString() {
            return "JsonAdapter(Float)";
        }
    }

    /* JADX INFO: renamed from: hn.y$i */
    public class i extends AbstractC6234h<Integer> {
        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer fromJson(AbstractC6239m abstractC6239m) {
            return Integer.valueOf(abstractC6239m.mo26967m());
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, Integer num) {
            abstractC6246t.mo26998K(num.intValue());
        }

        public String toString() {
            return "JsonAdapter(Integer)";
        }
    }

    /* JADX INFO: renamed from: hn.y$j */
    public class j extends AbstractC6234h<Long> {
        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long fromJson(AbstractC6239m abstractC6239m) {
            return Long.valueOf(abstractC6239m.mo26968n());
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, Long l10) {
            abstractC6246t.mo26998K(l10.longValue());
        }

        public String toString() {
            return "JsonAdapter(Long)";
        }
    }

    /* JADX INFO: renamed from: hn.y$k */
    public class k extends AbstractC6234h<Short> {
        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Short fromJson(AbstractC6239m abstractC6239m) {
            return Short.valueOf((short) C6251y.m27085a(abstractC6239m, "a short", -32768, 32767));
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, Short sh2) {
            abstractC6246t.mo26998K(sh2.intValue());
        }

        public String toString() {
            return "JsonAdapter(Short)";
        }
    }

    /* JADX INFO: renamed from: hn.y$l */
    public static final class l<T extends Enum<T>> extends AbstractC6234h<T> {

        /* JADX INFO: renamed from: a */
        public final Class<T> f23887a;

        /* JADX INFO: renamed from: b */
        public final String[] f23888b;

        /* JADX INFO: renamed from: c */
        public final T[] f23889c;

        /* JADX INFO: renamed from: d */
        public final AbstractC6239m.b f23890d;

        public l(Class<T> cls) {
            this.f23887a = cls;
            try {
                T[] enumConstants = cls.getEnumConstants();
                this.f23889c = enumConstants;
                this.f23888b = new String[enumConstants.length];
                int i10 = 0;
                while (true) {
                    T[] tArr = this.f23889c;
                    if (i10 >= tArr.length) {
                        this.f23890d = AbstractC6239m.b.m26977a(this.f23888b);
                        return;
                    } else {
                        String strName = tArr[i10].name();
                        this.f23888b[i10] = C6898c.m28984n(strName, cls.getField(strName));
                        i10++;
                    }
                }
            } catch (NoSuchFieldException e10) {
                throw new AssertionError("Missing field in " + cls.getName(), e10);
            }
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T fromJson(AbstractC6239m abstractC6239m) {
            int iMo26951K = abstractC6239m.mo26951K(this.f23890d);
            if (iMo26951K != -1) {
                return this.f23889c[iMo26951K];
            }
            String strM26974x = abstractC6239m.m26974x();
            throw new C6236j("Expected one of " + Arrays.asList(this.f23888b) + " but was " + abstractC6239m.mo26972s() + " at path " + strM26974x);
        }

        @Override // hn.AbstractC6234h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void toJson(AbstractC6246t abstractC6246t, T t8) {
            abstractC6246t.mo27001Q(this.f23888b[t8.ordinal()]);
        }

        public String toString() {
            return "JsonAdapter(" + this.f23887a.getName() + ")";
        }
    }

    /* JADX INFO: renamed from: hn.y$m */
    public static final class m extends AbstractC6234h<Object> {

        /* JADX INFO: renamed from: a */
        public final C6249w f23891a;

        /* JADX INFO: renamed from: b */
        public final AbstractC6234h<List> f23892b;

        /* JADX INFO: renamed from: c */
        public final AbstractC6234h<Map> f23893c;

        /* JADX INFO: renamed from: d */
        public final AbstractC6234h<String> f23894d;

        /* JADX INFO: renamed from: e */
        public final AbstractC6234h<Double> f23895e;

        /* JADX INFO: renamed from: f */
        public final AbstractC6234h<Boolean> f23896f;

        public m(C6249w c6249w) {
            this.f23891a = c6249w;
            this.f23892b = c6249w.m27071c(List.class);
            this.f23893c = c6249w.m27071c(Map.class);
            this.f23894d = c6249w.m27071c(String.class);
            this.f23895e = c6249w.m27071c(Double.class);
            this.f23896f = c6249w.m27071c(Boolean.class);
        }

        /* JADX INFO: renamed from: a */
        public final Class<?> m27106a(Class<?> cls) {
            if (Map.class.isAssignableFrom(cls)) {
                return Map.class;
            }
            return Collection.class.isAssignableFrom(cls) ? Collection.class : cls;
        }

        @Override // hn.AbstractC6234h
        public Object fromJson(AbstractC6239m abstractC6239m) {
            switch (b.f23886a[abstractC6239m.mo26973w().ordinal()]) {
                case 1:
                    return this.f23892b.fromJson(abstractC6239m);
                case 2:
                    return this.f23893c.fromJson(abstractC6239m);
                case 3:
                    return this.f23894d.fromJson(abstractC6239m);
                case 4:
                    return this.f23895e.fromJson(abstractC6239m);
                case 5:
                    return this.f23896f.fromJson(abstractC6239m);
                case 6:
                    return abstractC6239m.mo26970p();
                default:
                    throw new IllegalStateException("Expected a value but was " + abstractC6239m.mo26973w() + " at path " + abstractC6239m.m26974x());
            }
        }

        @Override // hn.AbstractC6234h
        public void toJson(AbstractC6246t abstractC6246t, Object obj) {
            Class<?> cls = obj.getClass();
            if (cls != Object.class) {
                this.f23891a.m27073e(m27106a(cls), C6898c.f27168a).toJson(abstractC6246t, obj);
            } else {
                abstractC6246t.mo27005c();
                abstractC6246t.mo27011g();
            }
        }

        public String toString() {
            return "JsonAdapter(Object)";
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m27085a(AbstractC6239m abstractC6239m, String str, int i10, int i11) {
        int iMo26967m = abstractC6239m.mo26967m();
        if (iMo26967m < i10 || iMo26967m > i11) {
            throw new C6236j(String.format("Expected %s but was %s at path %s", str, Integer.valueOf(iMo26967m), abstractC6239m.m26974x()));
        }
        return iMo26967m;
    }
}
