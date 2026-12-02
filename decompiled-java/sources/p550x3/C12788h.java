package p550x3;

import androidx.datastore.preferences.protobuf.AbstractC0610g;
import androidx.datastore.preferences.protobuf.AbstractC0658x;
import androidx.datastore.preferences.protobuf.InterfaceC0647s0;
import androidx.datastore.preferences.protobuf.InterfaceC0663z0;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: x3.h */
/* JADX INFO: loaded from: classes.dex */
public final class C12788h extends AbstractC0658x<C12788h, a> implements InterfaceC0647s0 {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C12788h DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC0663z0<C12788h> PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    /* JADX INFO: renamed from: x3.h$a */
    public static final class a extends AbstractC0658x.a<C12788h, a> implements InterfaceC0647s0 {
        public /* synthetic */ a(C12785e c12785e) {
            this();
        }

        /* JADX INFO: renamed from: G */
        public a m48649G(boolean z10) {
            m3447v();
            ((C12788h) this.f2823b).m48641o0(z10);
            return this;
        }

        /* JADX INFO: renamed from: H */
        public a m48650H(AbstractC0610g abstractC0610g) {
            m3447v();
            ((C12788h) this.f2823b).m48642p0(abstractC0610g);
            return this;
        }

        /* JADX INFO: renamed from: J */
        public a m48651J(double d10) {
            m3447v();
            ((C12788h) this.f2823b).m48643q0(d10);
            return this;
        }

        /* JADX INFO: renamed from: M */
        public a m48652M(float f10) {
            m3447v();
            ((C12788h) this.f2823b).m48644r0(f10);
            return this;
        }

        /* JADX INFO: renamed from: O */
        public a m48653O(int i10) {
            m3447v();
            ((C12788h) this.f2823b).m48645s0(i10);
            return this;
        }

        /* JADX INFO: renamed from: P */
        public a m48654P(long j10) {
            m3447v();
            ((C12788h) this.f2823b).m48646t0(j10);
            return this;
        }

        /* JADX INFO: renamed from: R */
        public a m48655R(String str) {
            m3447v();
            ((C12788h) this.f2823b).m48647u0(str);
            return this;
        }

        /* JADX INFO: renamed from: S */
        public a m48656S(C12787g.a aVar) {
            m3447v();
            ((C12788h) this.f2823b).m48648v0(aVar.build());
            return this;
        }

        public a() {
            super(C12788h.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: x3.h$b */
    public enum b {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);


        /* JADX INFO: renamed from: a */
        public final int f46456a;

        b(int i10) {
            this.f46456a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static b m48658b(int i10) {
            switch (i10) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                case 8:
                    return BYTES;
                default:
                    return null;
            }
        }
    }

    static {
        C12788h c12788h = new C12788h();
        DEFAULT_INSTANCE = c12788h;
        AbstractC0658x.m3419R(C12788h.class, c12788h);
    }

    /* JADX INFO: renamed from: f0 */
    public static C12788h m48630f0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: n0 */
    public static a m48631n0() {
        return DEFAULT_INSTANCE.m3436w();
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m48632d0() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: e0 */
    public AbstractC0610g m48633e0() {
        return this.valueCase_ == 8 ? (AbstractC0610g) this.value_ : AbstractC0610g.f2541b;
    }

    /* JADX INFO: renamed from: g0 */
    public double m48634g0() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    /* JADX INFO: renamed from: h0 */
    public float m48635h0() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: i0 */
    public int m48636i0() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: j0 */
    public long m48637j0() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: k0 */
    public String m48638k0() {
        return this.valueCase_ == 5 ? (String) this.value_ : BuildConfig.FLAVOR;
    }

    /* JADX INFO: renamed from: l0 */
    public C12787g m48639l0() {
        return this.valueCase_ == 6 ? (C12787g) this.value_ : C12787g.m48615Y();
    }

    /* JADX INFO: renamed from: m0 */
    public b m48640m0() {
        return b.m48658b(this.valueCase_);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m48641o0(boolean z10) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m48642p0(AbstractC0610g abstractC0610g) {
        abstractC0610g.getClass();
        this.valueCase_ = 8;
        this.value_ = abstractC0610g;
    }

    /* JADX INFO: renamed from: q0 */
    public final void m48643q0(double d10) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d10);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m48644r0(float f10) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f10);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m48645s0(int i10) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i10);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m48646t0(long j10) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j10);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m48647u0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m48648v0(C12787g c12787g) {
        c12787g.getClass();
        this.value_ = c12787g;
        this.valueCase_ = 6;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0658x
    /* JADX INFO: renamed from: z */
    public final Object mo3439z(AbstractC0658x.f fVar, Object obj, Object obj2) {
        InterfaceC0663z0 bVar;
        C12785e c12785e = null;
        switch (C12785e.f46444a[fVar.ordinal()]) {
            case 1:
                return new C12788h();
            case 2:
                return new a(c12785e);
            case 3:
                return AbstractC0658x.m3416N(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C12787g.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC0663z0<C12788h> interfaceC0663z0 = PARSER;
                if (interfaceC0663z0 != null) {
                    return interfaceC0663z0;
                }
                synchronized (C12788h.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC0658x.b(DEFAULT_INSTANCE);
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
