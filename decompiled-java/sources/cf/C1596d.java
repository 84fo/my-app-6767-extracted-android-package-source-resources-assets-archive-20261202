package cf;

import com.google.crypto.tink.shaded.protobuf.AbstractC2764a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.AbstractC2788i;
import com.google.crypto.tink.shaded.protobuf.AbstractC2832y;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2766a1;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0;

/* JADX INFO: renamed from: cf.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C1596d extends AbstractC2832y<C1596d, b> implements InterfaceC2822t0 {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C1596d DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile InterfaceC2766a1<C1596d> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C1601f aesCtrKey_;
    private int bitField0_;
    private C1594c0 hmacKey_;
    private int version_;

    /* JADX INFO: renamed from: cf.d$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6532a;

        static {
            int[] iArr = new int[AbstractC2832y.f.values().length];
            f6532a = iArr;
            try {
                iArr[AbstractC2832y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6532a[AbstractC2832y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6532a[AbstractC2832y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6532a[AbstractC2832y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6532a[AbstractC2832y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6532a[AbstractC2832y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6532a[AbstractC2832y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: cf.d$b */
    public static final class b extends AbstractC2832y.a<C1596d, b> implements InterfaceC2822t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: D */
        public b m8449D(C1601f c1601f) {
            m14702t();
            ((C1596d) this.f11205b).m8447i0(c1601f);
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m8450F(C1594c0 c1594c0) {
            m14702t();
            ((C1596d) this.f11205b).m8448j0(c1594c0);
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
            super(C1596d.DEFAULT_INSTANCE);
        }
    }

    static {
        C1596d c1596d = new C1596d();
        DEFAULT_INSTANCE = c1596d;
        AbstractC2832y.m14676W(C1596d.class, c1596d);
    }

    /* JADX INFO: renamed from: f0 */
    public static b m8441f0() {
        return DEFAULT_INSTANCE.m14693v();
    }

    /* JADX INFO: renamed from: g0 */
    public static C1596d m8442g0(AbstractC2785h abstractC2785h, C2809p c2809p) {
        return (C1596d) AbstractC2832y.m14670Q(DEFAULT_INSTANCE, abstractC2785h, c2809p);
    }

    /* JADX INFO: renamed from: h0 */
    public static InterfaceC2766a1<C1596d> m8443h0() {
        return DEFAULT_INSTANCE.mo14534i();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8351a() {
        return super.mo8351a();
    }

    /* JADX INFO: renamed from: c0 */
    public C1601f m8444c0() {
        C1601f c1601f = this.aesCtrKey_;
        return c1601f == null ? C1601f.m8493c0() : c1601f;
    }

    /* JADX INFO: renamed from: d0 */
    public C1594c0 m8445d0() {
        C1594c0 c1594c0 = this.hmacKey_;
        return c1594c0 == null ? C1594c0.m8418c0() : c1594c0;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8354e() {
        return super.mo8354e();
    }

    /* JADX INFO: renamed from: e0 */
    public int m8446e0() {
        return this.version_;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC2819s0 mo8356f() {
        return super.mo8356f();
    }

    /* JADX INFO: renamed from: i0 */
    public final void m8447i0(C1601f c1601f) {
        c1601f.getClass();
        this.aesCtrKey_ = c1601f;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m8448j0(C1594c0 c1594c0) {
        c1594c0.getClass();
        this.hmacKey_ = c1594c0;
        this.bitField0_ |= 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y
    /* JADX INFO: renamed from: z */
    public final Object mo8359z(AbstractC2832y.f fVar, Object obj, Object obj2) {
        InterfaceC2766a1 bVar;
        a aVar = null;
        switch (a.f6532a[fVar.ordinal()]) {
            case 1:
                return new C1596d();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC2832y.m14669O(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"bitField0_", "version_", "aesCtrKey_", "hmacKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC2766a1<C1596d> interfaceC2766a1 = PARSER;
                if (interfaceC2766a1 != null) {
                    return interfaceC2766a1;
                }
                synchronized (C1596d.class) {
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
