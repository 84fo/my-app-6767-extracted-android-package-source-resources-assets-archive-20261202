package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0658x;
import androidx.datastore.preferences.protobuf.AbstractC0658x.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0658x<MessageType extends AbstractC0658x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC0592a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0658x<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C0636o1 unknownFields = C0636o1.m3155c();

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x$a */
    public static abstract class a<MessageType extends AbstractC0658x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC0592a.a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a */
        public final MessageType f2822a;

        /* JADX INFO: renamed from: b */
        public MessageType f2823b;

        public a(MessageType messagetype) {
            this.f2822a = messagetype;
            if (messagetype.m3424I()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f2823b = (MessageType) m3441F();
        }

        /* JADX INFO: renamed from: D */
        public static <MessageType> void m3440D(MessageType messagetype, MessageType messagetype2) {
            C0600c1.m2603a().m2606d(messagetype).mo2707a(messagetype, messagetype2);
        }

        /* JADX INFO: renamed from: F */
        private MessageType m3441F() {
            return (MessageType) this.f2822a.m3428O();
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public BuilderType mo3269E(AbstractC0613h abstractC0613h, C0634o c0634o) throws IOException {
            m3447v();
            try {
                C0600c1.m2603a().m2606d(this.f2823b).mo2714h(this.f2823b, C0616i.m2786Q(abstractC0613h), c0634o);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }

        /* JADX INFO: renamed from: C */
        public BuilderType m3443C(MessageType messagetype) {
            if (mo3296f().equals(messagetype)) {
                return this;
            }
            m3447v();
            m3440D(this.f2823b, messagetype);
            return this;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0647s0
        public final boolean isInitialized() {
            return AbstractC0658x.m3414H(this.f2823b, false);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0.a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) mo3270d();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw AbstractC0592a.a.m2574r(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public MessageType mo3270d() {
            if (!this.f2823b.m3424I()) {
                return this.f2823b;
            }
            this.f2823b.m3425J();
            return this.f2823b;
        }

        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) mo3296f().mo3266e();
            buildertype.f2823b = (MessageType) mo3270d();
            return buildertype;
        }

        /* JADX INFO: renamed from: v */
        public final void m3447v() {
            if (this.f2823b.m3424I()) {
                return;
            }
            m3448x();
        }

        /* JADX INFO: renamed from: x */
        public void m3448x() {
            MessageType messagetype = (MessageType) m3441F();
            m3440D(messagetype, this.f2823b);
            this.f2823b = messagetype;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0647s0
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public MessageType mo3296f() {
            return this.f2822a;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0592a.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public BuilderType mo2576p(MessageType messagetype) {
            return (BuilderType) m3443C(messagetype);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x$b */
    public static class b<T extends AbstractC0658x<T, ?>> extends AbstractC0595b<T> {

        /* JADX INFO: renamed from: b */
        public final T f2824b;

        public b(T t8) {
            this.f2824b = t8;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC0663z0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T mo3451b(AbstractC0613h abstractC0613h, C0634o c0634o) {
            return (T) AbstractC0658x.m3418Q(this.f2824b, abstractC0613h, c0634o);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x$c */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC0658x<MessageType, BuilderType> implements InterfaceC0647s0 {
        protected C0649t<d> extensions = C0649t.m3308h();

        /* JADX INFO: renamed from: U */
        public C0649t<d> m3453U() {
            if (this.extensions.m3322o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0658x, androidx.datastore.preferences.protobuf.InterfaceC0644r0
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ InterfaceC0644r0.a mo3264a() {
            return super.mo3264a();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0658x, androidx.datastore.preferences.protobuf.InterfaceC0644r0
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ InterfaceC0644r0.a mo3266e() {
            return super.mo3266e();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0658x, androidx.datastore.preferences.protobuf.InterfaceC0647s0
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ InterfaceC0644r0 mo3296f() {
            return super.mo3296f();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x$d */
    public static final class d implements C0649t.b<d> {

        /* JADX INFO: renamed from: a */
        public final int f2825a;

        /* JADX INFO: renamed from: b */
        public final C0648s1.b f2826b;

        /* JADX INFO: renamed from: c */
        public final boolean f2827c;

        /* JADX INFO: renamed from: d */
        public final boolean f2828d;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f2825a - dVar.f2825a;
        }

        /* JADX INFO: renamed from: b */
        public C0662z.b<?> m3455b() {
            return null;
        }

        @Override // androidx.datastore.preferences.protobuf.C0649t.b
        /* JADX INFO: renamed from: f */
        public boolean mo3330f() {
            return this.f2827c;
        }

        @Override // androidx.datastore.preferences.protobuf.C0649t.b
        /* JADX INFO: renamed from: g */
        public C0648s1.b mo3331g() {
            return this.f2826b;
        }

        @Override // androidx.datastore.preferences.protobuf.C0649t.b
        public int getNumber() {
            return this.f2825a;
        }

        @Override // androidx.datastore.preferences.protobuf.C0649t.b
        /* JADX INFO: renamed from: j */
        public C0648s1.c mo3332j() {
            return this.f2826b.m3300a();
        }

        @Override // androidx.datastore.preferences.protobuf.C0649t.b
        /* JADX INFO: renamed from: l */
        public boolean mo3333l() {
            return this.f2828d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.C0649t.b
        /* JADX INFO: renamed from: n */
        public InterfaceC0644r0.a mo3334n(InterfaceC0644r0.a aVar, InterfaceC0644r0 interfaceC0644r0) {
            return ((a) aVar).m3443C((AbstractC0658x) interfaceC0644r0);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x$e */
    public static class e<ContainingType extends InterfaceC0644r0, Type> extends AbstractC0628m<ContainingType, Type> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0644r0 f2829a;

        /* JADX INFO: renamed from: b */
        public final d f2830b;

        /* JADX INFO: renamed from: a */
        public C0648s1.b m3456a() {
            return this.f2830b.mo3331g();
        }

        /* JADX INFO: renamed from: b */
        public InterfaceC0644r0 m3457b() {
            return this.f2829a;
        }

        /* JADX INFO: renamed from: c */
        public int m3458c() {
            return this.f2830b.getNumber();
        }

        /* JADX INFO: renamed from: d */
        public boolean m3459d() {
            return this.f2830b.f2827c;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x$f */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: renamed from: A */
    public static <E> C0662z.f<E> m3411A() {
        return C0603d1.m2616c();
    }

    /* JADX INFO: renamed from: B */
    public static <T extends AbstractC0658x<?, ?>> T m3412B(Class<T> cls) {
        T t8 = (T) defaultInstanceMap.get(cls);
        if (t8 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t8 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t8 != null) {
            return t8;
        }
        T t10 = (T) ((AbstractC0658x) C0642q1.m3224i(cls)).mo3296f();
        if (t10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    /* JADX INFO: renamed from: G */
    public static Object m3413G(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: H */
    public static final <T extends AbstractC0658x<T, ?>> boolean m3414H(T t8, boolean z10) {
        byte bByteValue = ((Byte) t8.m3437x(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo2709c = C0600c1.m2603a().m2606d(t8).mo2709c(t8);
        if (z10) {
            t8.m3438y(f.SET_MEMOIZED_IS_INITIALIZED, zMo2709c ? t8 : null);
        }
        return zMo2709c;
    }

    /* JADX INFO: renamed from: L */
    public static <E> C0662z.f<E> m3415L(C0662z.f<E> fVar) {
        int size = fVar.size();
        return fVar.mo2620p(size == 0 ? 10 : size * 2);
    }

    /* JADX INFO: renamed from: N */
    public static Object m3416N(InterfaceC0644r0 interfaceC0644r0, String str, Object[] objArr) {
        return new C0606e1(interfaceC0644r0, str, objArr);
    }

    /* JADX INFO: renamed from: P */
    public static <T extends AbstractC0658x<T, ?>> T m3417P(T t8, InputStream inputStream) {
        return (T) m3420r(m3418Q(t8, AbstractC0613h.m2718g(inputStream), C0634o.m3150b()));
    }

    /* JADX INFO: renamed from: Q */
    public static <T extends AbstractC0658x<T, ?>> T m3418Q(T t8, AbstractC0613h abstractC0613h, C0634o c0634o) throws C0593a0 {
        T t10 = (T) t8.m3428O();
        try {
            InterfaceC0612g1 interfaceC0612g1M2606d = C0600c1.m2603a().m2606d(t10);
            interfaceC0612g1M2606d.mo2714h(t10, C0616i.m2786Q(abstractC0613h), c0634o);
            interfaceC0612g1M2606d.mo2708b(t10);
            return t10;
        } catch (C0593a0 e10) {
            e = e10;
            if (e.m2588a()) {
                e = new C0593a0(e);
            }
            throw e.m2590k(t10);
        } catch (C0630m1 e11) {
            throw e11.m3124a().m2590k(t10);
        } catch (IOException e12) {
            if (e12.getCause() instanceof C0593a0) {
                throw ((C0593a0) e12.getCause());
            }
            throw new C0593a0(e12).m2590k(t10);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C0593a0) {
                throw ((C0593a0) e13.getCause());
            }
            throw e13;
        }
    }

    /* JADX INFO: renamed from: R */
    public static <T extends AbstractC0658x<?, ?>> void m3419R(Class<T> cls, T t8) {
        t8.m3426K();
        defaultInstanceMap.put(cls, t8);
    }

    /* JADX INFO: renamed from: r */
    public static <T extends AbstractC0658x<T, ?>> T m3420r(T t8) throws C0593a0 {
        if (t8 == null || t8.isInitialized()) {
            return t8;
        }
        throw t8.m2569m().m3124a().m2590k(t8);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0647s0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final MessageType mo3296f() {
        return (MessageType) m3437x(f.GET_DEFAULT_INSTANCE);
    }

    /* JADX INFO: renamed from: D */
    public int m3422D() {
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: F */
    public boolean m3423F() {
        return m3422D() == 0;
    }

    /* JADX INFO: renamed from: I */
    public boolean m3424I() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: J */
    public void m3425J() {
        C0600c1.m2603a().m2606d(this).mo2708b(this);
        m3426K();
    }

    /* JADX INFO: renamed from: K */
    public void m3426K() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final BuilderType mo3266e() {
        return (BuilderType) m3437x(f.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: O */
    public MessageType m3428O() {
        return (MessageType) m3437x(f.NEW_MUTABLE_INSTANCE);
    }

    /* JADX INFO: renamed from: S */
    public void m3429S(int i10) {
        this.memoizedHashCode = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public final BuilderType mo3264a() {
        return (BuilderType) ((a) m3437x(f.NEW_BUILDER)).m3443C(this);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0
    /* JADX INFO: renamed from: c */
    public int mo3265c() {
        return mo2567j(null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C0600c1.m2603a().m2606d(this).mo2713g(this, (AbstractC0658x) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0592a
    /* JADX INFO: renamed from: h */
    public int mo2566h() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public int hashCode() {
        if (m3424I()) {
            return m3434u();
        }
        if (m3423F()) {
            m3429S(m3434u());
        }
        return m3422D();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0
    /* JADX INFO: renamed from: i */
    public final InterfaceC0663z0<MessageType> mo3267i() {
        return (InterfaceC0663z0) m3437x(f.GET_PARSER);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0647s0
    public final boolean isInitialized() {
        return m3414H(this, true);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0592a
    /* JADX INFO: renamed from: j */
    public int mo2567j(InterfaceC0612g1 interfaceC0612g1) {
        if (!m3424I()) {
            if (mo2566h() != Integer.MAX_VALUE) {
                return mo2566h();
            }
            int iM3435v = m3435v(interfaceC0612g1);
            mo2570o(iM3435v);
            return iM3435v;
        }
        int iM3435v2 = m3435v(interfaceC0612g1);
        if (iM3435v2 >= 0) {
            return iM3435v2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM3435v2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0644r0
    /* JADX INFO: renamed from: k */
    public void mo3268k(AbstractC0619j abstractC0619j) {
        C0600c1.m2603a().m2606d(this).mo2715i(this, C0622k.m3016P(abstractC0619j));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0592a
    /* JADX INFO: renamed from: o */
    public void mo2570o(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    /* JADX INFO: renamed from: q */
    public Object m3431q() {
        return m3437x(f.BUILD_MESSAGE_INFO);
    }

    /* JADX INFO: renamed from: s */
    public void m3432s() {
        this.memoizedHashCode = 0;
    }

    /* JADX INFO: renamed from: t */
    public void m3433t() {
        mo2570o(Integer.MAX_VALUE);
    }

    public String toString() {
        return C0650t0.m3340f(this, super.toString());
    }

    /* JADX INFO: renamed from: u */
    public int m3434u() {
        return C0600c1.m2603a().m2606d(this).mo2712f(this);
    }

    /* JADX INFO: renamed from: v */
    public final int m3435v(InterfaceC0612g1<?> interfaceC0612g1) {
        return interfaceC0612g1 == null ? C0600c1.m2603a().m2606d(this).mo2710d(this) : interfaceC0612g1.mo2710d(this);
    }

    /* JADX INFO: renamed from: w */
    public final <MessageType extends AbstractC0658x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m3436w() {
        return (BuilderType) m3437x(f.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: x */
    public Object m3437x(f fVar) {
        return mo3439z(fVar, null, null);
    }

    /* JADX INFO: renamed from: y */
    public Object m3438y(f fVar, Object obj) {
        return mo3439z(fVar, obj, null);
    }

    /* JADX INFO: renamed from: z */
    public abstract Object mo3439z(f fVar, Object obj, Object obj2);
}
