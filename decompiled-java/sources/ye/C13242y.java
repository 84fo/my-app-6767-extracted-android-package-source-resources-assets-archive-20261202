package ye;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ye.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C13242y {

    /* JADX INFO: renamed from: b */
    public static final C13242y f48513b = new C13242y();

    /* JADX INFO: renamed from: c */
    public static final b f48514c = new b();

    /* JADX INFO: renamed from: a */
    public final AtomicReference<InterfaceC13235s> f48515a = new AtomicReference<>();

    /* JADX INFO: renamed from: ye.y$b */
    public static class b implements InterfaceC13235s {
        public b() {
        }

        @Override // ye.InterfaceC13235s
        /* JADX INFO: renamed from: a */
        public InterfaceC13235s.a mo50623a(C13237t c13237t, String str, String str2) {
            return C13238u.f48506a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C13242y m50653b() {
        return f48513b;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC13235s m50654a() {
        InterfaceC13235s interfaceC13235s = this.f48515a.get();
        return interfaceC13235s == null ? f48514c : interfaceC13235s;
    }
}
