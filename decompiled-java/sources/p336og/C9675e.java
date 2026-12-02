package p336og;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import mg.InterfaceC8060b;
import ng.C8711v;
import p272lg.AbstractC7542a0;
import p272lg.C7548f;
import p272lg.InterfaceC7544b0;
import p272lg.InterfaceC7553k;
import p272lg.InterfaceC7562t;
import sg.C10991a;

/* JADX INFO: renamed from: og.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C9675e implements InterfaceC7544b0 {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC7544b0 f36352c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC7544b0 f36353d;

    /* JADX INFO: renamed from: a */
    public final C8711v f36354a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentMap<Class<?>, InterfaceC7544b0> f36355b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: og.e$b */
    public static class b implements InterfaceC7544b0 {
        private b() {
        }

        @Override // p272lg.InterfaceC7544b0
        public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
            throw new AssertionError("Factory should not be used");
        }
    }

    static {
        f36352c = new b();
        f36353d = new b();
    }

    public C9675e(C8711v c8711v) {
        this.f36354a = c8711v;
    }

    /* JADX INFO: renamed from: a */
    public static Object m38727a(C8711v c8711v, Class<?> cls) {
        return c8711v.m35679w(C10991a.m43298a(cls), true).mo35613a();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC8060b m38728b(Class<?> cls) {
        return (InterfaceC8060b) cls.getAnnotation(InterfaceC8060b.class);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC7542a0<?> m38729c(C8711v c8711v, C7548f c7548f, C10991a<?> c10991a, InterfaceC8060b interfaceC8060b, boolean z10) {
        AbstractC7542a0<?> abstractC7542a0Create;
        Object objM38727a = m38727a(c8711v, interfaceC8060b.value());
        boolean zNullSafe = interfaceC8060b.nullSafe();
        if (objM38727a instanceof AbstractC7542a0) {
            abstractC7542a0Create = (AbstractC7542a0) objM38727a;
        } else if (objM38727a instanceof InterfaceC7544b0) {
            InterfaceC7544b0 interfaceC7544b0M38731e = (InterfaceC7544b0) objM38727a;
            if (z10) {
                interfaceC7544b0M38731e = m38731e(c10991a.m43302c(), interfaceC7544b0M38731e);
            }
            abstractC7542a0Create = interfaceC7544b0M38731e.create(c7548f, c10991a);
        } else {
            boolean z11 = objM38727a instanceof InterfaceC7562t;
            if (!z11 && !(objM38727a instanceof InterfaceC7553k)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objM38727a.getClass().getName() + " as a @JsonAdapter for " + c10991a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            C9684n c9684n = new C9684n(z11 ? (InterfaceC7562t) objM38727a : null, objM38727a instanceof InterfaceC7553k ? (InterfaceC7553k) objM38727a : null, c7548f, c10991a, z10 ? f36352c : f36353d, zNullSafe);
            zNullSafe = false;
            abstractC7542a0Create = c9684n;
        }
        return (abstractC7542a0Create == null || !zNullSafe) ? abstractC7542a0Create : abstractC7542a0Create.nullSafe();
    }

    @Override // p272lg.InterfaceC7544b0
    public <T> AbstractC7542a0<T> create(C7548f c7548f, C10991a<T> c10991a) {
        InterfaceC8060b interfaceC8060bM38728b = m38728b(c10991a.m43302c());
        if (interfaceC8060bM38728b == null) {
            return null;
        }
        return (AbstractC7542a0<T>) m38729c(this.f36354a, c7548f, c10991a, interfaceC8060bM38728b, true);
    }

    /* JADX INFO: renamed from: d */
    public boolean m38730d(C10991a<?> c10991a, InterfaceC7544b0 interfaceC7544b0) {
        Objects.requireNonNull(c10991a);
        Objects.requireNonNull(interfaceC7544b0);
        if (interfaceC7544b0 == f36352c) {
            return true;
        }
        Class<? super Object> clsM43302c = c10991a.m43302c();
        InterfaceC7544b0 interfaceC7544b1 = this.f36355b.get(clsM43302c);
        if (interfaceC7544b1 != null) {
            return interfaceC7544b1 == interfaceC7544b0;
        }
        InterfaceC8060b interfaceC8060bM38728b = m38728b(clsM43302c);
        if (interfaceC8060bM38728b == null) {
            return false;
        }
        Class<?> clsValue = interfaceC8060bM38728b.value();
        return InterfaceC7544b0.class.isAssignableFrom(clsValue) && m38731e(clsM43302c, (InterfaceC7544b0) m38727a(this.f36354a, clsValue)) == interfaceC7544b0;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC7544b0 m38731e(Class<?> cls, InterfaceC7544b0 interfaceC7544b0) {
        InterfaceC7544b0 interfaceC7544b0PutIfAbsent = this.f36355b.putIfAbsent(cls, interfaceC7544b0);
        return interfaceC7544b0PutIfAbsent != null ? interfaceC7544b0PutIfAbsent : interfaceC7544b0;
    }
}
