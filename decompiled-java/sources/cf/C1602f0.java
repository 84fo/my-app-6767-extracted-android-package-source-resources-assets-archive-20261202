package cf;

import com.github.luben.zstd.BuildConfig;
import com.google.crypto.tink.shaded.protobuf.AbstractC2764a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2785h;
import com.google.crypto.tink.shaded.protobuf.AbstractC2788i;
import com.google.crypto.tink.shaded.protobuf.AbstractC2832y;
import com.google.crypto.tink.shaded.protobuf.C2765a0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2766a1;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2819s0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0;

/* JADX INFO: renamed from: cf.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1602f0 extends AbstractC2832y<C1602f0, b> implements InterfaceC2822t0 {
    private static final C1602f0 DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC2766a1<C1602f0> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = BuildConfig.FLAVOR;
    private AbstractC2785h value_ = AbstractC2785h.f10925b;

    /* JADX INFO: renamed from: cf.f0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6538a;

        static {
            int[] iArr = new int[AbstractC2832y.f.values().length];
            f6538a = iArr;
            try {
                iArr[AbstractC2832y.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6538a[AbstractC2832y.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6538a[AbstractC2832y.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6538a[AbstractC2832y.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6538a[AbstractC2832y.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6538a[AbstractC2832y.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6538a[AbstractC2832y.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: cf.f0$b */
    public static final class b extends AbstractC2832y.a<C1602f0, b> implements InterfaceC2822t0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        /* JADX INFO: renamed from: D */
        public b m8514D(c cVar) {
            m14702t();
            ((C1602f0) this.f11205b).m8511i0(cVar);
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m8515F(String str) {
            m14702t();
            ((C1602f0) this.f11205b).m8512j0(str);
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m8516G(AbstractC2785h abstractC2785h) {
            m14702t();
            ((C1602f0) this.f11205b).m8513k0(abstractC2785h);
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
            super(C1602f0.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: cf.f0$c */
    public enum c implements C2765a0.c {
        UNKNOWN_KEYMATERIAL(0),
        SYMMETRIC(1),
        ASYMMETRIC_PRIVATE(2),
        ASYMMETRIC_PUBLIC(3),
        REMOTE(4),
        UNRECOGNIZED(-1);


        /* JADX INFO: renamed from: h */
        public static final C2765a0.d<c> f6545h = new a();

        /* JADX INFO: renamed from: a */
        public final int f6547a;

        /* JADX INFO: renamed from: cf.f0$c$a */
        public class a implements C2765a0.d<c> {
            @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo8399a(int i10) {
                return c.m8517a(i10);
            }
        }

        c(int i10) {
            this.f6547a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static c m8517a(int i10) {
            if (i10 == 0) {
                return UNKNOWN_KEYMATERIAL;
            }
            if (i10 == 1) {
                return SYMMETRIC;
            }
            if (i10 == 2) {
                return ASYMMETRIC_PRIVATE;
            }
            if (i10 == 3) {
                return ASYMMETRIC_PUBLIC;
            }
            if (i10 != 4) {
                return null;
            }
            return REMOTE;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C2765a0.c
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.f6547a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static {
        C1602f0 c1602f0 = new C1602f0();
        DEFAULT_INSTANCE = c1602f0;
        AbstractC2832y.m14676W(C1602f0.class, c1602f0);
    }

    /* JADX INFO: renamed from: d0 */
    public static C1602f0 m8506d0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: h0 */
    public static b m8507h0() {
        return DEFAULT_INSTANCE.m14693v();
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
    public c m8508e0() {
        c cVarM8517a = c.m8517a(this.keyMaterialType_);
        return cVarM8517a == null ? c.UNRECOGNIZED : cVarM8517a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y, com.google.crypto.tink.shaded.protobuf.InterfaceC2822t0
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC2819s0 mo8356f() {
        return super.mo8356f();
    }

    /* JADX INFO: renamed from: f0 */
    public String m8509f0() {
        return this.typeUrl_;
    }

    /* JADX INFO: renamed from: g0 */
    public AbstractC2785h m8510g0() {
        return this.value_;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m8511i0(c cVar) {
        this.keyMaterialType_ = cVar.getNumber();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m8512j0(String str) {
        str.getClass();
        this.typeUrl_ = str;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m8513k0(AbstractC2785h abstractC2785h) {
        abstractC2785h.getClass();
        this.value_ = abstractC2785h;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2832y
    /* JADX INFO: renamed from: z */
    public final Object mo8359z(AbstractC2832y.f fVar, Object obj, Object obj2) {
        InterfaceC2766a1 bVar;
        a aVar = null;
        switch (a.f6538a[fVar.ordinal()]) {
            case 1:
                return new C1602f0();
            case 2:
                return new b(aVar);
            case 3:
                return AbstractC2832y.m14669O(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC2766a1<C1602f0> interfaceC2766a1 = PARSER;
                if (interfaceC2766a1 != null) {
                    return interfaceC2766a1;
                }
                synchronized (C1602f0.class) {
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
