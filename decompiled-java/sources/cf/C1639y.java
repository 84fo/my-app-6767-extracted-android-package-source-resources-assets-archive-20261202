package cf;

import com.google.crypto.tink.shaded.protobuf.AbstractC2764a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.AbstractC2788i;
import com.google.crypto.tink.shaded.protobuf.AbstractC2832y;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2766a1;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0;

/* JADX INFO: renamed from: cf.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C1639y extends AbstractC2832y<C1639y, b> implements InterfaceC2822t0 {
    private static final C1639y DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    private static volatile InterfaceC2766a1<C1639y> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC2785h keyValue_ = AbstractC2785h.f10925b;
    private int version_;

    /* JADX INFO: renamed from: cf.y$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6615a;

        static {
            int[] iArr = new int[AbstractC2832y.f.values().length];
            f6615a = iArr;
            try {
                iArr[AbstractC2832y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6615a[AbstractC2832y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6615a[AbstractC2832y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6615a[AbstractC2832y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6615a[AbstractC2832y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6615a[AbstractC2832y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6615a[AbstractC2832y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: cf.y$b */
    public static final class b extends AbstractC2832y.a<C1639y, b> implements InterfaceC2822t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: D */
        public b m8957D(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1639y) this.f11205b).m8954h0(abstractC2785h);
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
            super(C1639y.DEFAULT_INSTANCE);
        }
    }

    static {
        C1639y c1639y = new C1639y();
        DEFAULT_INSTANCE = c1639y;
        AbstractC2832y.m14676W(C1639y.class, c1639y);
    }

    /* JADX INFO: renamed from: b0 */
    public static C1639y m8950b0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: e0 */
    public static b m8951e0() {
        return DEFAULT_INSTANCE.m14693v();
    }

    /* JADX INFO: renamed from: f0 */
    public static C1639y m8952f0(AbstractC2785h abstractC2785h, C2809p c2809p) {
        return (C1639y) AbstractC2832y.m14670Q(DEFAULT_INSTANCE, abstractC2785h, c2809p);
    }

    /* JADX INFO: renamed from: g0 */
    public static InterfaceC2766a1<C1639y> m8953g0() {
        return DEFAULT_INSTANCE.mo14534i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public void m8954h0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.keyValue_ = abstractC2785h;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ InterfaceC2819s0.a mo8351a() {
        return super.mo8351a();
    }

    /* JADX INFO: renamed from: c0 */
    public AbstractC2785h m8955c0() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: d0 */
    public int m8956d0() {
        return this.version_;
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

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y
    /* JADX INFO: renamed from: z */
    public final Object mo8359z(AbstractC2832y.f fVar, Object obj, Object obj2) {
        InterfaceC2766a1 bVar;
        a aVar = null;
        switch (a.f6615a[fVar.ordinal()]) {
            case 1:
                return new C1639y();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC2832y.m14669O(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\n", new Object[]{"version_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC2766a1<C1639y> interfaceC2766a1 = PARSER;
                if (interfaceC2766a1 != null) {
                    return interfaceC2766a1;
                }
                synchronized (C1639y.class) {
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
