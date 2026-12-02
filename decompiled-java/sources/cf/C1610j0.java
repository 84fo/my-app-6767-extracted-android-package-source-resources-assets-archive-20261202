package cf;

import com.google.crypto.tink.shaded.protobuf.AbstractC2764a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2788i;
import com.google.crypto.tink.shaded.protobuf.AbstractC2832y;
import com.google.crypto.tink.shaded.protobuf.C2765a0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2766a1;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: renamed from: cf.j0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1610j0 extends AbstractC2832y<C1610j0, b> implements InterfaceC2822t0 {
    private static final C1610j0 DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile InterfaceC2766a1<C1610j0> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private C2765a0.i<c> key_ = AbstractC2832y.m14664A();
    private int primaryKeyId_;

    /* JADX INFO: renamed from: cf.j0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6562a;

        static {
            int[] iArr = new int[AbstractC2832y.f.values().length];
            f6562a = iArr;
            try {
                iArr[AbstractC2832y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6562a[AbstractC2832y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6562a[AbstractC2832y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6562a[AbstractC2832y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6562a[AbstractC2832y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6562a[AbstractC2832y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6562a[AbstractC2832y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: cf.j0$b */
    public static final class b extends AbstractC2832y.a<C1610j0, b> implements InterfaceC2822t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: D */
        public b m8594D(c cVar) {
            m14702t();
            ((C1610j0) this.f11205b).m8587c0(cVar);
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m8595F(int i10) {
            m14702t();
            ((C1610j0) this.f11205b).m8593l0(i10);
            return this;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y.a, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        /* JADX INFO: renamed from: K */
        public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8362K(AbstractC2788i abstractC2788i, C2809p c2809p) {
            return super.mo8362K(abstractC2788i, c2809p);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2764a.a, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
        /* JADX INFO: renamed from: N */
        public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8363N(InterfaceC2819s0 interfaceC2819s0) {
            return super.mo8363N(interfaceC2819s0);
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
            super(C1610j0.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: cf.j0$c */
    public static final class c extends AbstractC2832y<c, a> implements InterfaceC2822t0 {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile InterfaceC2766a1<c> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private int bitField0_;
        private C1602f0 keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        /* JADX INFO: renamed from: cf.j0$c$a */
        public static final class a extends AbstractC2832y.a<c, a> implements InterfaceC2822t0 {
            public /* synthetic */ a(a aVar) {
                this();
            }

            /* JADX INFO: renamed from: D */
            public a m8611D(C1602f0.b bVar) {
                m14702t();
                ((c) this.f11205b).m8608k0(bVar.build());
                return this;
            }

            /* JADX INFO: renamed from: F */
            public a m8612F(C1602f0 c1602f0) {
                m14702t();
                ((c) this.f11205b).m8608k0(c1602f0);
                return this;
            }

            /* JADX INFO: renamed from: G */
            public a m8613G(int i10) {
                m14702t();
                ((c) this.f11205b).m8609l0(i10);
                return this;
            }

            /* JADX INFO: renamed from: H */
            public a m8614H(EnumC1622p0 enumC1622p0) {
                m14702t();
                ((c) this.f11205b).m8602m0(enumC1622p0);
                return this;
            }

            /* JADX INFO: renamed from: J */
            public a m8615J(EnumC1604g0 enumC1604g0) {
                m14702t();
                ((c) this.f11205b).m8610n0(enumC1604g0);
                return this;
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y.a, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
            /* JADX INFO: renamed from: K */
            public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8362K(AbstractC2788i abstractC2788i, C2809p c2809p) {
                return super.mo8362K(abstractC2788i, c2809p);
            }

            @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2764a.a, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0.a
            /* JADX INFO: renamed from: N */
            public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8363N(InterfaceC2819s0 interfaceC2819s0) {
                return super.mo8363N(interfaceC2819s0);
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

            public a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            AbstractC2832y.m14676W(c.class, cVar);
        }

        /* JADX INFO: renamed from: j0 */
        public static a m8601j0() {
            return DEFAULT_INSTANCE.m14693v();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m0 */
        public void m8602m0(EnumC1622p0 enumC1622p0) {
            this.outputPrefixType_ = enumC1622p0.getNumber();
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

        /* JADX INFO: renamed from: e0 */
        public C1602f0 m8603e0() {
            C1602f0 c1602f0 = this.keyData_;
            return c1602f0 == null ? C1602f0.m8506d0() : c1602f0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
        /* JADX INFO: renamed from: f */
        public /* bridge */ /* synthetic */ InterfaceC2819s0 mo8356f() {
            return super.mo8356f();
        }

        /* JADX INFO: renamed from: f0 */
        public int m8604f0() {
            return this.keyId_;
        }

        /* JADX INFO: renamed from: g0 */
        public EnumC1622p0 m8605g0() {
            EnumC1622p0 enumC1622p0M8727a = EnumC1622p0.m8727a(this.outputPrefixType_);
            return enumC1622p0M8727a == null ? EnumC1622p0.UNRECOGNIZED : enumC1622p0M8727a;
        }

        /* JADX INFO: renamed from: h0 */
        public EnumC1604g0 m8606h0() {
            EnumC1604g0 enumC1604g0M8530a = EnumC1604g0.m8530a(this.status_);
            return enumC1604g0M8530a == null ? EnumC1604g0.UNRECOGNIZED : enumC1604g0M8530a;
        }

        /* JADX INFO: renamed from: i0 */
        public boolean m8607i0() {
            return (this.bitField0_ & 1) != 0;
        }

        /* JADX INFO: renamed from: k0 */
        public final void m8608k0(C1602f0 c1602f0) {
            c1602f0.getClass();
            this.keyData_ = c1602f0;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: renamed from: l0 */
        public final void m8609l0(int i10) {
            this.keyId_ = i10;
        }

        /* JADX INFO: renamed from: n0 */
        public final void m8610n0(EnumC1604g0 enumC1604g0) {
            this.status_ = enumC1604g0.getNumber();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y
        /* JADX INFO: renamed from: z */
        public final Object mo8359z(AbstractC2832y.f fVar, Object obj, Object obj2) {
            InterfaceC2766a1 bVar;
            a aVar = null;
            switch (a.f6562a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return AbstractC2832y.m14669O(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003\u000b\u0004\f", new Object[]{"bitField0_", "keyData_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC2766a1<c> interfaceC2766a1 = PARSER;
                    if (interfaceC2766a1 != null) {
                        return interfaceC2766a1;
                    }
                    synchronized (c.class) {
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

    static {
        C1610j0 c1610j0 = new C1610j0();
        DEFAULT_INSTANCE = c1610j0;
        AbstractC2832y.m14676W(C1610j0.class, c1610j0);
    }

    /* JADX INFO: renamed from: i0 */
    public static b m8584i0() {
        return DEFAULT_INSTANCE.m14693v();
    }

    /* JADX INFO: renamed from: j0 */
    public static C1610j0 m8585j0(InputStream inputStream, C2809p c2809p) {
        return (C1610j0) AbstractC2832y.m14671R(DEFAULT_INSTANCE, inputStream, c2809p);
    }

    /* JADX INFO: renamed from: k0 */
    public static C1610j0 m8586k0(byte[] bArr, C2809p c2809p) {
        return (C1610j0) AbstractC2832y.m14672S(DEFAULT_INSTANCE, bArr, c2809p);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8351a() {
        return super.mo8351a();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m8587c0(c cVar) {
        cVar.getClass();
        m8588d0();
        this.key_.add(cVar);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m8588d0() {
        C2765a0.i<c> iVar = this.key_;
        if (iVar.mo13746o()) {
            return;
        }
        this.key_ = AbstractC2832y.m14668L(iVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8354e() {
        return super.mo8354e();
    }

    /* JADX INFO: renamed from: e0 */
    public c m8589e0(int i10) {
        return this.key_.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC2819s0 mo8356f() {
        return super.mo8356f();
    }

    /* JADX INFO: renamed from: f0 */
    public int m8590f0() {
        return this.key_.size();
    }

    /* JADX INFO: renamed from: g0 */
    public List<c> m8591g0() {
        return this.key_;
    }

    /* JADX INFO: renamed from: h0 */
    public int m8592h0() {
        return this.primaryKeyId_;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m8593l0(int i10) {
        this.primaryKeyId_ = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y
    /* JADX INFO: renamed from: z */
    public final Object mo8359z(AbstractC2832y.f fVar, Object obj, Object obj2) {
        InterfaceC2766a1 bVar;
        a aVar = null;
        switch (a.f6562a[fVar.ordinal()]) {
            case 1:
                return new C1610j0();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC2832y.m14669O(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC2766a1<C1610j0> interfaceC2766a1 = PARSER;
                if (interfaceC2766a1 != null) {
                    return interfaceC2766a1;
                }
                synchronized (C1610j0.class) {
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
