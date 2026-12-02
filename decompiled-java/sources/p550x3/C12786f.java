package p550x3;

import androidx.datastore.preferences.protobuf.AbstractC0658x;
import androidx.datastore.preferences.protobuf.C0623k0;
import androidx.datastore.preferences.protobuf.C0626l0;
import androidx.datastore.preferences.protobuf.C0648s1;
import androidx.datastore.preferences.protobuf.InterfaceC0647s0;
import androidx.datastore.preferences.protobuf.InterfaceC0663z0;
import com.github.luben.zstd.BuildConfig;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: x3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C12786f extends AbstractC0658x<C12786f, a> implements InterfaceC0647s0 {
    private static final C12786f DEFAULT_INSTANCE;
    private static volatile InterfaceC0663z0<C12786f> PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C0626l0<String, C12788h> preferences_ = C0626l0.m3104e();

    /* JADX INFO: renamed from: x3.f$a */
    public static final class a extends AbstractC0658x.a<C12786f, a> implements InterfaceC0647s0 {
        public /* synthetic */ a(C12785e c12785e) {
            this();
        }

        /* JADX INFO: renamed from: G */
        public a m48612G(String str, C12788h c12788h) {
            str.getClass();
            c12788h.getClass();
            m3447v();
            ((C12786f) this.f2823b).m48608W().put(str, c12788h);
            return this;
        }

        public a() {
            super(C12786f.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: x3.f$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C0623k0<String, C12788h> f46445a = C0623k0.m3093d(C0648s1.b.f2697k, BuildConfig.FLAVOR, C0648s1.b.f2699m, C12788h.m48630f0());
    }

    static {
        C12786f c12786f = new C12786f();
        DEFAULT_INSTANCE = c12786f;
        AbstractC0658x.m3419R(C12786f.class, c12786f);
    }

    /* JADX INFO: renamed from: a0 */
    public static a m48606a0() {
        return DEFAULT_INSTANCE.m3436w();
    }

    /* JADX INFO: renamed from: b0 */
    public static C12786f m48607b0(InputStream inputStream) {
        return (C12786f) AbstractC0658x.m3417P(DEFAULT_INSTANCE, inputStream);
    }

    /* JADX INFO: renamed from: W */
    public final Map<String, C12788h> m48608W() {
        return m48610Y();
    }

    /* JADX INFO: renamed from: X */
    public Map<String, C12788h> m48609X() {
        return Collections.unmodifiableMap(m48611Z());
    }

    /* JADX INFO: renamed from: Y */
    public final C0626l0<String, C12788h> m48610Y() {
        if (!this.preferences_.m3108l()) {
            this.preferences_ = this.preferences_.m3111r();
        }
        return this.preferences_;
    }

    /* JADX INFO: renamed from: Z */
    public final C0626l0<String, C12788h> m48611Z() {
        return this.preferences_;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0658x
    /* JADX INFO: renamed from: z */
    public final Object mo3439z(AbstractC0658x.f fVar, Object obj, Object obj2) {
        InterfaceC0663z0 bVar;
        C12785e c12785e = null;
        switch (C12785e.f46444a[fVar.ordinal()]) {
            case 1:
                return new C12786f();
            case 2:
                return new a(c12785e);
            case 3:
                return AbstractC0658x.m3416N(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f46445a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC0663z0<C12786f> interfaceC0663z0 = PARSER;
                if (interfaceC0663z0 != null) {
                    return interfaceC0663z0;
                }
                synchronized (C12786f.class) {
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
