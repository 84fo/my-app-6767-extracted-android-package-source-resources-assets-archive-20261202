package p550x3;

import androidx.datastore.preferences.protobuf.AbstractC0592a;
import androidx.datastore.preferences.protobuf.AbstractC0658x;
import androidx.datastore.preferences.protobuf.C0662z;
import androidx.datastore.preferences.protobuf.InterfaceC0647s0;
import androidx.datastore.preferences.protobuf.InterfaceC0663z0;
import java.util.List;

/* JADX INFO: renamed from: x3.g */
/* JADX INFO: loaded from: classes.dex */
public final class C12787g extends AbstractC0658x<C12787g, a> implements InterfaceC0647s0 {
    private static final C12787g DEFAULT_INSTANCE;
    private static volatile InterfaceC0663z0<C12787g> PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C0662z.f<String> strings_ = AbstractC0658x.m3411A();

    /* JADX INFO: renamed from: x3.g$a */
    public static final class a extends AbstractC0658x.a<C12787g, a> implements InterfaceC0647s0 {
        public /* synthetic */ a(C12785e c12785e) {
            this();
        }

        /* JADX INFO: renamed from: G */
        public a m48620G(Iterable<String> iterable) {
            m3447v();
            ((C12787g) this.f2823b).m48617W(iterable);
            return this;
        }

        public a() {
            super(C12787g.DEFAULT_INSTANCE);
        }
    }

    static {
        C12787g c12787g = new C12787g();
        DEFAULT_INSTANCE = c12787g;
        AbstractC0658x.m3419R(C12787g.class, c12787g);
    }

    /* JADX INFO: renamed from: Y */
    public static C12787g m48615Y() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: a0 */
    public static a m48616a0() {
        return DEFAULT_INSTANCE.m3436w();
    }

    /* JADX INFO: renamed from: W */
    public final void m48617W(Iterable<String> iterable) {
        m48618X();
        AbstractC0592a.m2564g(iterable, this.strings_);
    }

    /* JADX INFO: renamed from: X */
    public final void m48618X() {
        C0662z.f<String> fVar = this.strings_;
        if (fVar.mo2599o()) {
            return;
        }
        this.strings_ = AbstractC0658x.m3415L(fVar);
    }

    /* JADX INFO: renamed from: Z */
    public List<String> m48619Z() {
        return this.strings_;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0658x
    /* JADX INFO: renamed from: z */
    public final Object mo3439z(AbstractC0658x.f fVar, Object obj, Object obj2) {
        InterfaceC0663z0 bVar;
        C12785e c12785e = null;
        switch (C12785e.f46444a[fVar.ordinal()]) {
            case 1:
                return new C12787g();
            case 2:
                return new a(c12785e);
            case 3:
                return AbstractC0658x.m3416N(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC0663z0<C12787g> interfaceC0663z0 = PARSER;
                if (interfaceC0663z0 != null) {
                    return interfaceC0663z0;
                }
                synchronized (C12787g.class) {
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
