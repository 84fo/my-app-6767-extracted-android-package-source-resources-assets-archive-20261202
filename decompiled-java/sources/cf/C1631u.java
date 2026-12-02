package cf;

import com.google.crypto.tink.shaded.protobuf.AbstractC2764a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.AbstractC2788i;
import com.google.crypto.tink.shaded.protobuf.AbstractC2832y;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2766a1;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0;

/* JADX INFO: renamed from: cf.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C1631u extends AbstractC2832y<C1631u, b> implements InterfaceC2822t0 {
    private static final C1631u DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC2766a1<C1631u> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    public static final int X_FIELD_NUMBER = 3;
    public static final int Y_FIELD_NUMBER = 4;
    private int bitField0_;
    private C1627s params_;
    private int version_;

    /* JADX INFO: renamed from: x_ */
    private AbstractC2785h f6594x_;

    /* JADX INFO: renamed from: y_ */
    private AbstractC2785h f6595y_;

    /* JADX INFO: renamed from: cf.u$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6596a;

        static {
            int[] iArr = new int[AbstractC2832y.f.values().length];
            f6596a = iArr;
            try {
                iArr[AbstractC2832y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6596a[AbstractC2832y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6596a[AbstractC2832y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6596a[AbstractC2832y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6596a[AbstractC2832y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6596a[AbstractC2832y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6596a[AbstractC2832y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: cf.u$b */
    public static final class b extends AbstractC2832y.a<C1631u, b> implements InterfaceC2822t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: D */
        public b m8842D(C1627s c1627s) {
            m14702t();
            ((C1631u) this.f11205b).m8835l0(c1627s);
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m8843F(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1631u) this.f11205b).m8840m0(abstractC2785h);
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m8844G(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1631u) this.f11205b).m8841n0(abstractC2785h);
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
            super(C1631u.DEFAULT_INSTANCE);
        }
    }

    static {
        C1631u c1631u = new C1631u();
        DEFAULT_INSTANCE = c1631u;
        AbstractC2832y.m14676W(C1631u.class, c1631u);
    }

    public C1631u() {
        AbstractC2785h abstractC2785h = AbstractC2785h.f10925b;
        this.f6594x_ = abstractC2785h;
        this.f6595y_ = abstractC2785h;
    }

    /* JADX INFO: renamed from: d0 */
    public static C1631u m8831d0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: i0 */
    public static b m8832i0() {
        return DEFAULT_INSTANCE.m14693v();
    }

    /* JADX INFO: renamed from: j0 */
    public static C1631u m8833j0(AbstractC2785h abstractC2785h, C2809p c2809p) {
        return (C1631u) AbstractC2832y.m14670Q(DEFAULT_INSTANCE, abstractC2785h, c2809p);
    }

    /* JADX INFO: renamed from: k0 */
    public static InterfaceC2766a1<C1631u> m8834k0() {
        return DEFAULT_INSTANCE.mo14534i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public void m8835l0(C1627s c1627s) {
        c1627s.getClass();
        this.params_ = c1627s;
        this.bitField0_ |= 1;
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
    public C1627s m8836e0() {
        C1627s c1627s = this.params_;
        return c1627s == null ? C1627s.m8760e0() : c1627s;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC2819s0 mo8356f() {
        return super.mo8356f();
    }

    /* JADX INFO: renamed from: f0 */
    public int m8837f0() {
        return this.version_;
    }

    /* JADX INFO: renamed from: g0 */
    public AbstractC2785h m8838g0() {
        return this.f6594x_;
    }

    /* JADX INFO: renamed from: h0 */
    public AbstractC2785h m8839h0() {
        return this.f6595y_;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m8840m0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.f6594x_ = abstractC2785h;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m8841n0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.f6595y_ = abstractC2785h;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y
    /* JADX INFO: renamed from: z */
    public final Object mo8359z(AbstractC2832y.f fVar, Object obj, Object obj2) {
        InterfaceC2766a1 bVar;
        a aVar = null;
        switch (a.f6596a[fVar.ordinal()]) {
            case 1:
                return new C1631u();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC2832y.m14669O(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n\u0004\n", new Object[]{"bitField0_", "version_", "params_", "x_", "y_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC2766a1<C1631u> interfaceC2766a1 = PARSER;
                if (interfaceC2766a1 != null) {
                    return interfaceC2766a1;
                }
                synchronized (C1631u.class) {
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
