package p336og;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ng.C8683b0;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.EnumC7567y;
import p272lg.InterfaceC7544b0;
import p272lg.InterfaceC7568z;
import sg.C10991a;
import tg.C11375a;
import tg.C11377c;
import tg.EnumC11376b;

/* JADX INFO: renamed from: og.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C9681k extends AbstractC7542a0<Object> {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC7544b0 f36380c = m38785b(EnumC7567y.f28875a);

    /* JADX INFO: renamed from: a */
    public final C7548f f36381a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7568z f36382b;

    /* JADX INFO: renamed from: og.k$a */
    public class a implements InterfaceC7544b0 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC7568z f36383a;

        public a(InterfaceC7568z interfaceC7568z) {
            this.f36383a = interfaceC7568z;
        }

        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            a aVar = null;
            if (c10991a.m43302c() == Object.class) {
                return new C9681k(c7548f, this.f36383a, aVar);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: og.k$b */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36384a;

        static {
            int[] iArr = new int[EnumC11376b.values().length];
            f36384a = iArr;
            try {
                iArr[EnumC11376b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36384a[EnumC11376b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36384a[EnumC11376b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36384a[EnumC11376b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f36384a[EnumC11376b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36384a[EnumC11376b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public /* synthetic */ C9681k(C7548f c7548f, InterfaceC7568z interfaceC7568z, a aVar) {
        this(c7548f, interfaceC7568z);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7544b0 m38784a(InterfaceC7568z interfaceC7568z) {
        return interfaceC7568z == EnumC7567y.f28875a ? f36380c : m38785b(interfaceC7568z);
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC7544b0 m38785b(InterfaceC7568z interfaceC7568z) {
        return new a(interfaceC7568z);
    }

    /* JADX INFO: renamed from: c */
    public final Object m38786c(C11375a c11375a, EnumC11376b enumC11376b) throws IOException {
        int i10 = b.f36384a[enumC11376b.ordinal()];
        if (i10 == 3) {
            return c11375a.mo38745N();
        }
        if (i10 == 4) {
            return this.f36382b.mo31384a(c11375a);
        }
        if (i10 == 5) {
            return Boolean.valueOf(c11375a.mo38755w());
        }
        if (i10 == 6) {
            c11375a.mo38744K();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + enumC11376b);
    }

    /* JADX INFO: renamed from: d */
    public final Object m38787d(C11375a c11375a, EnumC11376b enumC11376b) throws IOException {
        int i10 = b.f36384a[enumC11376b.ordinal()];
        if (i10 == 1) {
            c11375a.mo38747b();
            return new ArrayList();
        }
        if (i10 != 2) {
            return null;
        }
        c11375a.mo38748c();
        return new C8683b0();
    }

    @Override // p272lg.AbstractC7542a0
    public Object read(C11375a c11375a) throws IOException {
        EnumC11376b enumC11376bMo38746Q = c11375a.mo38746Q();
        Object objM38787d = m38787d(c11375a, enumC11376bMo38746Q);
        if (objM38787d == null) {
            return m38786c(c11375a, enumC11376bMo38746Q);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c11375a.mo38754p()) {
                String strMo38739E = objM38787d instanceof Map ? c11375a.mo38739E() : null;
                EnumC11376b enumC11376bMo38746Q2 = c11375a.mo38746Q();
                Object objM38787d2 = m38787d(c11375a, enumC11376bMo38746Q2);
                boolean z10 = objM38787d2 != null;
                if (objM38787d2 == null) {
                    objM38787d2 = m38786c(c11375a, enumC11376bMo38746Q2);
                }
                if (objM38787d instanceof List) {
                    ((List) objM38787d).add(objM38787d2);
                } else {
                    ((Map) objM38787d).put(strMo38739E, objM38787d2);
                }
                if (z10) {
                    arrayDeque.addLast(objM38787d);
                    objM38787d = objM38787d2;
                }
            } else {
                if (objM38787d instanceof List) {
                    c11375a.mo38749g();
                } else {
                    c11375a.mo38750h();
                }
                if (arrayDeque.isEmpty()) {
                    return objM38787d;
                }
                objM38787d = arrayDeque.removeLast();
            }
        }
    }

    @Override // p272lg.AbstractC7542a0
    public void write(C11377c c11377c, Object obj) throws IOException {
        if (obj == null) {
            c11377c.mo38775s();
            return;
        }
        AbstractC7542a0 abstractC7542a0M31297l = this.f36381a.m31297l(obj.getClass());
        if (!(abstractC7542a0M31297l instanceof C9681k)) {
            abstractC7542a0M31297l.write(c11377c, obj);
        } else {
            c11377c.mo38769e();
            c11377c.mo38773h();
        }
    }

    public C9681k(C7548f c7548f, InterfaceC7568z interfaceC7568z) {
        this.f36381a = c7548f;
        this.f36382b = interfaceC7568z;
    }
}
