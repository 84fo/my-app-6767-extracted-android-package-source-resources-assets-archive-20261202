package p434s1;

import p144g0.C5555r1;
import p297n0.C8485h3;
import p297n0.C8491i3;
import p297n0.C8503k3;
import p297n0.InterfaceC8479g3;
import p372q0.C10212c;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: s1.b */
/* JADX INFO: loaded from: classes.dex */
public class C10873b {

    /* JADX INFO: renamed from: a */
    public static volatile C8503k3 f40282a;

    static {
        C8491i3.m34909b().m34911c(C10212c.m40915b(), new InterfaceC12772a() { // from class: s1.a
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C10873b.m42892a((C8485h3) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m42892a(C8485h3 c8485h3) {
        f40282a = new C8503k3(C10874c.m42894a(c8485h3));
        C5555r1.m25289a("DeviceQuirks", "view DeviceQuirks = " + C8503k3.m34946d(f40282a));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC8479g3> T m42893b(Class<T> cls) {
        return (T) f40282a.m34948b(cls);
    }
}
