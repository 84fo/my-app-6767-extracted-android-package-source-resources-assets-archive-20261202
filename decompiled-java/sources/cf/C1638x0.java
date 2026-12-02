package cf;

import com.google.crypto.tink.shaded.protobuf.AbstractC2764a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.AbstractC2788i;
import com.google.crypto.tink.shaded.protobuf.AbstractC2832y;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2766a1;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0;

/* JADX INFO: renamed from: cf.x0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1638x0 extends AbstractC2832y<C1638x0, b> implements InterfaceC2822t0 {
    public static final int CRT_FIELD_NUMBER = 8;
    private static final C1638x0 DEFAULT_INSTANCE;
    public static final int DP_FIELD_NUMBER = 6;
    public static final int DQ_FIELD_NUMBER = 7;
    public static final int D_FIELD_NUMBER = 3;
    private static volatile InterfaceC2766a1<C1638x0> PARSER = null;
    public static final int PUBLIC_KEY_FIELD_NUMBER = 2;
    public static final int P_FIELD_NUMBER = 4;
    public static final int Q_FIELD_NUMBER = 5;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int bitField0_;
    private AbstractC2785h crt_;

    /* JADX INFO: renamed from: d_ */
    private AbstractC2785h f6611d_;
    private AbstractC2785h dp_;
    private AbstractC2785h dq_;

    /* JADX INFO: renamed from: p_ */
    private AbstractC2785h f6612p_;
    private C1640y0 publicKey_;

    /* JADX INFO: renamed from: q_ */
    private AbstractC2785h f6613q_;
    private int version_;

    /* JADX INFO: renamed from: cf.x0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6614a;

        static {
            int[] iArr = new int[AbstractC2832y.f.values().length];
            f6614a = iArr;
            try {
                iArr[AbstractC2832y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6614a[AbstractC2832y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6614a[AbstractC2832y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6614a[AbstractC2832y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6614a[AbstractC2832y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6614a[AbstractC2832y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6614a[AbstractC2832y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: cf.x0$b */
    public static final class b extends AbstractC2832y.a<C1638x0, b> implements InterfaceC2822t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: D */
        public b m8940D(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1638x0) this.f11205b).m8925t0(abstractC2785h);
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m8941F(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1638x0) this.f11205b).m8926u0(abstractC2785h);
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m8942G(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1638x0) this.f11205b).m8927v0(abstractC2785h);
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m8943H(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1638x0) this.f11205b).m8928w0(abstractC2785h);
            return this;
        }

        /* JADX INFO: renamed from: J */
        public b m8944J(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1638x0) this.f11205b).m8929x0(abstractC2785h);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y.a, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        /* JADX INFO: renamed from: K */
        public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8362K(AbstractC2788i abstractC2788i, C2809p c2809p) {
            return super.mo8362K(abstractC2788i, c2809p);
        }

        /* JADX INFO: renamed from: M */
        public b m8945M(C1640y0 c1640y0) {
            m14702t();
            ((C1638x0) this.f11205b).m8939y0(c1640y0);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2764a.a, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        /* JADX INFO: renamed from: N */
        public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8363N(InterfaceC2819s0 interfaceC2819s0) {
            return super.mo8363N(interfaceC2819s0);
        }

        /* JADX INFO: renamed from: O */
        public b m8946O(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1638x0) this.f11205b).m8930z0(abstractC2785h);
            return this;
        }

        /* JADX INFO: renamed from: P */
        public b m8947P(int i10) {
            m14702t();
            ((C1638x0) this.f11205b).m8912A0(i10);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y.a, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        public /* bridge */ /* synthetic */ InterfaceC2819s0 build() {
            return super.build();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y.a
        public /* bridge */ /* synthetic */ Object clone() {
            return super.clone();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y.a, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        /* JADX INFO: renamed from: d */
        public /* bridge */ /* synthetic */ InterfaceC2819s0 mo8364d() {
            return super.mo8364d();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y.a, com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ InterfaceC2819s0 mo8356f() {
            return super.mo8356f();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y.a, com.google.crypto.tink.shaded.protobuf.AbstractC2764a.a
        /* JADX INFO: renamed from: l */
        public /* bridge */ /* synthetic */ AbstractC2764a.a mo8365l(AbstractC2764a abstractC2764a) {
            return super.mo8365l((AbstractC2832y) abstractC2764a);
        }

        public b() {
            super(C1638x0.DEFAULT_INSTANCE);
        }
    }

    static {
        C1638x0 c1638x0 = new C1638x0();
        DEFAULT_INSTANCE = c1638x0;
        AbstractC2832y.m14676W(C1638x0.class, c1638x0);
    }

    public C1638x0() {
        AbstractC2785h abstractC2785h = AbstractC2785h.f10925b;
        this.f6611d_ = abstractC2785h;
        this.f6612p_ = abstractC2785h;
        this.f6613q_ = abstractC2785h;
        this.dp_ = abstractC2785h;
        this.dq_ = abstractC2785h;
        this.crt_ = abstractC2785h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public void m8912A0(int i10) {
        this.version_ = i10;
    }

    /* JADX INFO: renamed from: q0 */
    public static b m8922q0() {
        return DEFAULT_INSTANCE.m14693v();
    }

    /* JADX INFO: renamed from: r0 */
    public static C1638x0 m8923r0(AbstractC2785h abstractC2785h, C2809p c2809p) {
        return (C1638x0) AbstractC2832y.m14670Q(DEFAULT_INSTANCE, abstractC2785h, c2809p);
    }

    /* JADX INFO: renamed from: s0 */
    public static InterfaceC2766a1<C1638x0> m8924s0() {
        return DEFAULT_INSTANCE.mo14534i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public void m8925t0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.crt_ = abstractC2785h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public void m8926u0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.f6611d_ = abstractC2785h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public void m8927v0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.dp_ = abstractC2785h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public void m8928w0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.dq_ = abstractC2785h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public void m8929x0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.f6612p_ = abstractC2785h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public void m8930z0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.f6613q_ = abstractC2785h;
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

    /* JADX INFO: renamed from: i0 */
    public AbstractC2785h m8931i0() {
        return this.crt_;
    }

    /* JADX INFO: renamed from: j0 */
    public AbstractC2785h m8932j0() {
        return this.f6611d_;
    }

    /* JADX INFO: renamed from: k0 */
    public AbstractC2785h m8933k0() {
        return this.dp_;
    }

    /* JADX INFO: renamed from: l0 */
    public AbstractC2785h m8934l0() {
        return this.dq_;
    }

    /* JADX INFO: renamed from: m0 */
    public AbstractC2785h m8935m0() {
        return this.f6612p_;
    }

    /* JADX INFO: renamed from: n0 */
    public C1640y0 m8936n0() {
        C1640y0 c1640y0 = this.publicKey_;
        return c1640y0 == null ? C1640y0.m8963e0() : c1640y0;
    }

    /* JADX INFO: renamed from: o0 */
    public AbstractC2785h m8937o0() {
        return this.f6613q_;
    }

    /* JADX INFO: renamed from: p0 */
    public int m8938p0() {
        return this.version_;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m8939y0(C1640y0 c1640y0) {
        c1640y0.getClass();
        this.publicKey_ = c1640y0;
        this.bitField0_ |= 1;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y
    /* JADX INFO: renamed from: z */
    public final Object mo8359z(AbstractC2832y.f fVar, Object obj, Object obj2) {
        InterfaceC2766a1 bVar;
        a aVar = null;
        switch (a.f6614a[fVar.ordinal()]) {
            case 1:
                return new C1638x0();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC2832y.m14669O(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n\u0005\n\u0006\n\u0007\n\b\n", new Object[]{"bitField0_", "version_", "publicKey_", "d_", "p_", "q_", "dp_", "dq_", "crt_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC2766a1<C1638x0> interfaceC2766a1 = PARSER;
                if (interfaceC2766a1 != null) {
                    return interfaceC2766a1;
                }
                synchronized (C1638x0.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC2832y.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
