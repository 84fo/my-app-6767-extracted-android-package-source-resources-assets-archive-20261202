package p465u0;

import p144g0.C5555r1;
import p297n0.C8485h3;
import p297n0.C8491i3;
import p297n0.C8503k3;
import p297n0.InterfaceC8479g3;
import p372q0.C10212c;
import p549x2.InterfaceC12772a;

/* JADX INFO: renamed from: u0.b */
/* JADX INFO: loaded from: classes.dex */
public class C11572b {

    /* JADX INFO: renamed from: a */
    public static volatile C8503k3 f42370a;

    static {
        C8491i3.m34909b().m34911c(C10212c.m40915b(), new InterfaceC12772a() { // from class: u0.a
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C11572b.m44966a((C8485h3) obj);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m44966a(C8485h3 c8485h3) {
        f42370a = new C8503k3(C11573c.m44969a(c8485h3));
        C5555r1.m25289a("DeviceQuirks", "core DeviceQuirks = " + C8503k3.m34946d(f42370a));
    }

    /* JADX INFO: renamed from: b */
    public static <T extends InterfaceC8479g3> T m44967b(Class<T> cls) {
        return (T) f42370a.m34948b(cls);
    }

    /* JADX INFO: renamed from: c */
    public static C8503k3 m44968c() {
        return f42370a;
    }
}
