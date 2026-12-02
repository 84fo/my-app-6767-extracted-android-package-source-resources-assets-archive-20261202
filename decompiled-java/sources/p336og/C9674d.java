package p336og;

import java.io.IOException;
import java.lang.Enum;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import mg.InterfaceC8061c;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.InterfaceC7544b0;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.d */
/* JADX INFO: loaded from: classes2.dex */
public class C9674d<T extends Enum<T>> extends AbstractC7542a0<T> {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC7544b0 f36348d = new a();

    /* JADX INFO: renamed from: a */
    public final Map<String, T> f36349a;

    /* JADX INFO: renamed from: b */
    public final Map<String, T> f36350b;

    /* JADX INFO: renamed from: c */
    public final Map<T, String> f36351c;

    /* JADX INFO: renamed from: og.d$a */
    public class a implements InterfaceC7544b0 {
        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            Class<? super T> clsM43302c = c10991a.m43302c();
            a aVar = null;
            if (!Enum.class.isAssignableFrom(clsM43302c) || clsM43302c == Enum.class) {
                return null;
            }
            if (!clsM43302c.isEnum()) {
                clsM43302c = clsM43302c.getSuperclass();
            }
            return new C9674d(clsM43302c, aVar);
        }
    }

    public /* synthetic */ C9674d(Class cls, a aVar) {
        this(cls);
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public T read(C11375a c11375a) throws IOException {
        if (c11375a.mo38746Q() == EnumC11376b.NULL) {
            c11375a.mo38744K();
            return null;
        }
        String strMo38745N = c11375a.mo38745N();
        T t8 = this.f36349a.get(strMo38745N);
        return t8 == null ? this.f36350b.get(strMo38745N) : t8;
    }

    @Override // p272lg.AbstractC7542a0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void write(C11377c c11377c, T t8) throws IOException {
        c11377c.mo38765Y(t8 == null ? null : this.f36351c.get(t8));
    }

    public C9674d(Class<T> cls) {
        this.f36349a = new HashMap();
        this.f36350b = new HashMap();
        this.f36351c = new HashMap();
        try {
            Field[] declaredFields = cls.getDeclaredFields();
            int i10 = 0;
            for (Field field : declaredFields) {
                if (field.isEnumConstant()) {
                    declaredFields[i10] = field;
                    i10++;
                }
            }
            Field[] fieldArr = (Field[]) Arrays.copyOf(declaredFields, i10);
            AccessibleObject.setAccessible(fieldArr, true);
            for (Field field2 : fieldArr) {
                Enum r10 = (Enum) field2.get(null);
                String strName = r10.name();
                String string = r10.toString();
                InterfaceC8061c interfaceC8061c = (InterfaceC8061c) field2.getAnnotation(InterfaceC8061c.class);
                if (interfaceC8061c != null) {
                    strName = interfaceC8061c.value();
                    for (String str : interfaceC8061c.alternate()) {
                        this.f36349a.put(str, (T) r10);
                    }
                }
                this.f36349a.put(strName, (T) r10);
                this.f36350b.put(string, (T) r10);
                this.f36351c.put((T) r10, strName);
            }
        } catch (IllegalAccessException e10) {
            throw new AssertionError(e10);
        }
    }
}
