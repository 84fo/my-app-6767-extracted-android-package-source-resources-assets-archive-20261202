package p036c0;

import p144g0.C5555r1;
import p297n0.C8485h3;
import p297n0.C8491i3;
import p297n0.C8503k3;
import p297n0.InterfaceC8479g3;
import p372q0.C10212c;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: c0.e */
/* JADX INFO: loaded from: classes.dex */
public class C1434e {

    /* JADX INFO: renamed from: a */
    public static volatile C8503k3 f5936a;

    static {
        C8491i3.m34909b().m34911c(C10212c.m40915b(), new InterfaceC12772a() { // from class: c0.d
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C1434e.m7710a((C8485h3) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7710a(C8485h3 c8485h3) {
        f5936a = new C8503k3(C1435f.m7713a(c8485h3));
        C5555r1.m25289a("DeviceQuirks", "camera2 DeviceQuirks = " + C8503k3.m34946d(f5936a));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC8479g3> T m7711b(Class<T> cls) {
        return (T) f5936a.m34948b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static C8503k3 m7712c() {
        return f5936a;
    }
}
