package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC2832y;
import com.google.crypto.tink.shaded.protobuf.AbstractC2832y.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2832y<MessageType extends AbstractC2832y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2764a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC2832y<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C2808o1 unknownFields = C2808o1.m14374c();

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$a */
    public static abstract class a<MessageType extends AbstractC2832y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2764a.a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a */
        public final MessageType f11204a;

        /* JADX INFO: renamed from: b */
        public MessageType f11205b;

        public a(MessageType messagetype) {
            this.f11204a = messagetype;
            if (messagetype.m14681H()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f11205b = (MessageType) m14698C();
        }

        /* JADX INFO: renamed from: B */
        public static <MessageType> void m14697B(MessageType messagetype, MessageType messagetype2) {
            C2772c1.m13769a().m13772d(messagetype).mo13897a(messagetype, messagetype2);
        }

        /* JADX INFO: renamed from: C */
        private MessageType m14698C() {
            return (MessageType) this.f11204a.m14685P();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
        public final boolean isInitialized() {
            return AbstractC2832y.m14667G(this.f11205b, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) mo8364d();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw AbstractC2764a.a.m13734p(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public MessageType mo8364d() {
            if (!this.f11205b.m14681H()) {
                return this.f11205b;
            }
            this.f11205b.m14682I();
            return this.f11205b;
        }

        @Override // 
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) mo8356f().mo8354e();
            buildertype.f11205b = (MessageType) mo8364d();
            return buildertype;
        }

        /* JADX INFO: renamed from: t */
        public final void m14702t() {
            if (this.f11205b.m14681H()) {
                return;
            }
            m14703u();
        }

        /* JADX INFO: renamed from: u */
        public void m14703u() {
            MessageType messagetype = (MessageType) m14698C();
            m14697B(messagetype, this.f11205b);
            this.f11205b = messagetype;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public MessageType mo8356f() {
            return this.f11204a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2764a.a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public BuilderType mo8365l(MessageType messagetype) {
            return (BuilderType) m14707z(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public BuilderType mo8362K(AbstractC2788i abstractC2788i, C2809p c2809p) throws IOException {
            m14702t();
            try {
                C2772c1.m13769a().m13772d(this.f11205b).mo13905i(this.f11205b, C2791j.m14063Q(abstractC2788i), c2809p);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }

        /* JADX INFO: renamed from: z */
        public BuilderType m14707z(MessageType messagetype) {
            if (mo8356f().equals(messagetype)) {
                return this;
            }
            m14702t();
            m14697B(this.f11205b, messagetype);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$b */
    public static class b<T extends AbstractC2832y<T, ?>> extends AbstractC2767b<T> {

        /* JADX INFO: renamed from: b */
        public final T f11206b;

        public b(T t8) {
            this.f11206b = t8;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2766a1
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T mo13748a(AbstractC2788i abstractC2788i, C2809p c2809p) {
            return (T) AbstractC2832y.m14674U(this.f11206b, abstractC2788i, c2809p);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$c */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC2832y<MessageType, BuilderType> implements InterfaceC2822t0 {
        protected C2824u<d> extensions = C2824u.m14544h();

        /* JADX INFO: renamed from: Z */
        public C2824u<d> m14709Z() {
            if (this.extensions.m14557n()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8351a() {
            return super.mo8351a();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
        /* JADX INFO: renamed from: e */
        public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8354e() {
            return super.mo8354e();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ InterfaceC2819s0 mo8356f() {
            return super.mo8356f();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$d */
    public static final class d implements C2824u.b<d> {

        /* JADX INFO: renamed from: a */
        public final C2765a0.d<?> f11207a;

        /* JADX INFO: renamed from: b */
        public final int f11208b;

        /* JADX INFO: renamed from: c */
        public final C2820s1.b f11209c;

        /* JADX INFO: renamed from: d */
        public final boolean f11210d;

        /* JADX INFO: renamed from: e */
        public final boolean f11211e;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f11208b - dVar.f11208b;
        }

        /* JADX INFO: renamed from: b */
        public C2765a0.d<?> m14711b() {
            return this.f11207a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2824u.b
        /* JADX INFO: renamed from: f */
        public boolean mo14565f() {
            return this.f11210d;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2824u.b
        /* JADX INFO: renamed from: g */
        public C2820s1.b mo14566g() {
            return this.f11209c;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2824u.b
        public int getNumber() {
            return this.f11208b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.C2824u.b
        /* JADX INFO: renamed from: i */
        public InterfaceC2819s0.a mo14567i(InterfaceC2819s0.a aVar, InterfaceC2819s0 interfaceC2819s0) {
            return ((a) aVar).m14707z((AbstractC2832y) interfaceC2819s0);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2824u.b
        /* JADX INFO: renamed from: j */
        public C2820s1.c mo14568j() {
            return this.f11209c.m14539a();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2824u.b
        /* JADX INFO: renamed from: l */
        public boolean mo14569l() {
            return this.f11211e;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$e */
    public static class e<ContainingType extends InterfaceC2819s0, Type> extends AbstractC2803n<ContainingType, Type> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC2819s0 f11212a;

        /* JADX INFO: renamed from: b */
        public final d f11213b;

        /* JADX INFO: renamed from: a */
        public C2820s1.b m14712a() {
            return this.f11213b.mo14566g();
        }

        /* JADX INFO: renamed from: b */
        public InterfaceC2819s0 m14713b() {
            return this.f11212a;
        }

        /* JADX INFO: renamed from: c */
        public int m14714c() {
            return this.f11213b.getNumber();
        }

        /* JADX INFO: renamed from: d */
        public boolean m14715d() {
            return this.f11213b.f11210d;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.y$f */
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
    public static <E> C2765a0.i<E> m14664A() {
        return C2775d1.m13780c();
    }

    /* JADX INFO: renamed from: B */
    public static <T extends AbstractC2832y<?, ?>> T m14665B(Class<T> cls) {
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
        T t10 = (T) ((AbstractC2832y) C2814q1.m14453k(cls)).mo8356f();
        if (t10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    /* JADX INFO: renamed from: F */
    public static Object m14666F(Method method, Object obj, Object... objArr) {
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

    /* JADX INFO: renamed from: G */
    public static final <T extends AbstractC2832y<T, ?>> boolean m14667G(T t8, boolean z10) {
        byte bByteValue = ((Byte) t8.m14695x(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo13899c = C2772c1.m13769a().m13772d(t8).mo13899c(t8);
        if (z10) {
            t8.m14696y(f.SET_MEMOIZED_IS_INITIALIZED, zMo13899c ? t8 : null);
        }
        return zMo13899c;
    }

    /* JADX INFO: renamed from: L */
    public static <E> C2765a0.i<E> m14668L(C2765a0.i<E> iVar) {
        int size = iVar.size();
        return iVar.mo13747p(size == 0 ? 10 : size * 2);
    }

    /* JADX INFO: renamed from: O */
    public static Object m14669O(InterfaceC2819s0 interfaceC2819s0, String str, Object[] objArr) {
        return new C2778e1(interfaceC2819s0, str, objArr);
    }

    /* JADX INFO: renamed from: Q */
    public static <T extends AbstractC2832y<T, ?>> T m14670Q(T t8, AbstractC2785h abstractC2785h, C2809p c2809p) {
        return (T) m14677q(m14673T(t8, abstractC2785h, c2809p));
    }

    /* JADX INFO: renamed from: R */
    public static <T extends AbstractC2832y<T, ?>> T m14671R(T t8, InputStream inputStream, C2809p c2809p) {
        return (T) m14677q(m14674U(t8, AbstractC2788i.m13940g(inputStream), c2809p));
    }

    /* JADX INFO: renamed from: S */
    public static <T extends AbstractC2832y<T, ?>> T m14672S(T t8, byte[] bArr, C2809p c2809p) {
        return (T) m14677q(m14675V(t8, bArr, 0, bArr.length, c2809p));
    }

    /* JADX INFO: renamed from: T */
    public static <T extends AbstractC2832y<T, ?>> T m14673T(T t8, AbstractC2785h abstractC2785h, C2809p c2809p) throws C2768b0 {
        AbstractC2788i abstractC2788iMo13922m = abstractC2785h.mo13922m();
        T t10 = (T) m14674U(t8, abstractC2788iMo13922m, c2809p);
        try {
            abstractC2788iMo13922m.mo13952a(0);
            return t10;
        } catch (C2768b0 e10) {
            throw e10.m13766k(t10);
        }
    }

    /* JADX INFO: renamed from: U */
    public static <T extends AbstractC2832y<T, ?>> T m14674U(T t8, AbstractC2788i abstractC2788i, C2809p c2809p) throws C2768b0 {
        T t10 = (T) t8.m14685P();
        try {
            InterfaceC2784g1 interfaceC2784g1M13772d = C2772c1.m13769a().m13772d(t10);
            interfaceC2784g1M13772d.mo13905i(t10, C2791j.m14063Q(abstractC2788i), c2809p);
            interfaceC2784g1M13772d.mo13898b(t10);
            return t10;
        } catch (C2768b0 e10) {
            e = e10;
            if (e.m13764a()) {
                e = new C2768b0(e);
            }
            throw e.m13766k(t10);
        } catch (C2802m1 e11) {
            throw e11.m14340a().m13766k(t10);
        } catch (IOException e12) {
            if (e12.getCause() instanceof C2768b0) {
                throw ((C2768b0) e12.getCause());
            }
            throw new C2768b0(e12).m13766k(t10);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof C2768b0) {
                throw ((C2768b0) e13.getCause());
            }
            throw e13;
        }
    }

    /* JADX INFO: renamed from: V */
    public static <T extends AbstractC2832y<T, ?>> T m14675V(T t8, byte[] bArr, int i10, int i11, C2809p c2809p) throws C2768b0 {
        if (i11 == 0) {
            return t8;
        }
        T t10 = (T) t8.m14685P();
        try {
            InterfaceC2784g1 interfaceC2784g1M13772d = C2772c1.m13769a().m13772d(t10);
            interfaceC2784g1M13772d.mo13904h(t10, bArr, i10, i10 + i11, new C2776e.b(c2809p));
            interfaceC2784g1M13772d.mo13898b(t10);
            return t10;
        } catch (C2768b0 e10) {
            C2768b0 c2768b0 = e10;
            if (c2768b0.m13764a()) {
                c2768b0 = new C2768b0(c2768b0);
            }
            throw c2768b0.m13766k(t10);
        } catch (C2802m1 e11) {
            throw e11.m14340a().m13766k(t10);
        } catch (IOException e12) {
            if (e12.getCause() instanceof C2768b0) {
                throw ((C2768b0) e12.getCause());
            }
            throw new C2768b0(e12).m13766k(t10);
        } catch (IndexOutOfBoundsException unused) {
            throw C2768b0.m13763m().m13766k(t10);
        }
    }

    /* JADX INFO: renamed from: W */
    public static <T extends AbstractC2832y<?, ?>> void m14676W(Class<T> cls, T t8) {
        t8.m14683J();
        defaultInstanceMap.put(cls, t8);
    }

    /* JADX INFO: renamed from: q */
    public static <T extends AbstractC2832y<T, ?>> T m14677q(T t8) throws C2768b0 {
        if (t8 == null || t8.isInitialized()) {
            return t8;
        }
        throw t8.m13730l().m14340a().m13766k(t8);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final MessageType mo8356f() {
        return (MessageType) m14695x(f.GET_DEFAULT_INSTANCE);
    }

    /* JADX INFO: renamed from: D */
    public int m14679D() {
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: E */
    public boolean m14680E() {
        return m14679D() == 0;
    }

    /* JADX INFO: renamed from: H */
    public boolean m14681H() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: I */
    public void m14682I() {
        C2772c1.m13769a().m13772d(this).mo13898b(this);
        m14683J();
    }

    /* JADX INFO: renamed from: J */
    public void m14683J() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final BuilderType mo8354e() {
        return (BuilderType) m14695x(f.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: P */
    public MessageType m14685P() {
        return (MessageType) m14695x(f.NEW_MUTABLE_INSTANCE);
    }

    /* JADX INFO: renamed from: X */
    public void m14686X(int i10) {
        this.memoizedHashCode = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public final BuilderType mo8351a() {
        return (BuilderType) ((a) m14695x(f.NEW_BUILDER)).m14707z(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: c */
    public int mo14533c() {
        return mo13728h(null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C2772c1.m13769a().m13772d(this).mo13903g(this, (AbstractC2832y) obj);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2764a
    /* JADX INFO: renamed from: g */
    public int mo13727g() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2764a
    /* JADX INFO: renamed from: h */
    public int mo13728h(InterfaceC2784g1 interfaceC2784g1) {
        if (!m14681H()) {
            if (mo13727g() != Integer.MAX_VALUE) {
                return mo13727g();
            }
            int iM14692u = m14692u(interfaceC2784g1);
            mo13731m(iM14692u);
            return iM14692u;
        }
        int iM14692u2 = m14692u(interfaceC2784g1);
        if (iM14692u2 >= 0) {
            return iM14692u2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM14692u2);
    }

    public int hashCode() {
        if (m14681H()) {
            return m14691t();
        }
        if (m14680E()) {
            m14686X(m14691t());
        }
        return m14679D();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: i */
    public final InterfaceC2766a1<MessageType> mo14534i() {
        return (InterfaceC2766a1) m14695x(f.GET_PARSER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
    public final boolean isInitialized() {
        return m14667G(this, true);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: k */
    public void mo14535k(AbstractC2794k abstractC2794k) {
        C2772c1.m13769a().m13772d(this).mo13906j(this, C2797l.m14237P(abstractC2794k));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2764a
    /* JADX INFO: renamed from: m */
    public void mo13731m(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    /* JADX INFO: renamed from: p */
    public Object m14688p() {
        return m14695x(f.BUILD_MESSAGE_INFO);
    }

    /* JADX INFO: renamed from: r */
    public void m14689r() {
        this.memoizedHashCode = 0;
    }

    /* JADX INFO: renamed from: s */
    public void m14690s() {
        mo13731m(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: t */
    public int m14691t() {
        return C2772c1.m13769a().m13772d(this).mo13902f(this);
    }

    public String toString() {
        return C2825u0.m14575f(this, super.toString());
    }

    /* JADX INFO: renamed from: u */
    public final int m14692u(InterfaceC2784g1<?> interfaceC2784g1) {
        return interfaceC2784g1 == null ? C2772c1.m13769a().m13772d(this).mo13900d(this) : interfaceC2784g1.mo13900d(this);
    }

    /* JADX INFO: renamed from: v */
    public final <MessageType extends AbstractC2832y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m14693v() {
        return (BuilderType) m14695x(f.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: w */
    public final <MessageType extends AbstractC2832y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m14694w(MessageType messagetype) {
        return (BuilderType) m14693v().m14707z(messagetype);
    }

    /* JADX INFO: renamed from: x */
    public Object m14695x(f fVar) {
        return mo8359z(fVar, null, null);
    }

    /* JADX INFO: renamed from: y */
    public Object m14696y(f fVar, Object obj) {
        return mo8359z(fVar, obj, null);
    }

    /* JADX INFO: renamed from: z */
    public abstract Object mo8359z(f fVar, Object obj, Object obj2);
}
