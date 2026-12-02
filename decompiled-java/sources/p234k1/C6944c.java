package p234k1;

import p144g0.C5555r1;
import p297n0.C8485h3;
import p297n0.C8491i3;
import p297n0.C8503k3;
import p297n0.InterfaceC8479g3;
import p372q0.C10212c;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: k1.c */
/* JADX INFO: loaded from: classes.dex */
public class C6944c {

    /* JADX INFO: renamed from: a */
    public static volatile C8503k3 f27391a;

    static {
        C8491i3.m34909b().m34911c(C10212c.m40915b(), new InterfaceC12772a() { // from class: k1.b
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C6944c.m29106a((C8485h3) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29106a(C8485h3 c8485h3) {
        f27391a = new C8503k3(C6945d.m29109a(c8485h3));
        C5555r1.m25289a("DeviceQuirks", "video DeviceQuirks = " + C8503k3.m34946d(f27391a));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC8479g3> T m29107b(Class<T> cls) {
        return (T) f27391a.m34948b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static C8503k3 m29108c() {
        return f27391a;
    }
}
