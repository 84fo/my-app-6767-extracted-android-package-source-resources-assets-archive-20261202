package p311nk;

import bh.C1250b1;
import p294mi.AsyncTaskC8069d;
import p294mi.C8072g;
import p294mi.C8074i;
import p294mi.C8075j;
import p294mi.InterfaceC8078m;
import p364pi.C10053b;

/* JADX INFO: renamed from: nk.a */
/* JADX INFO: loaded from: classes2.dex */
public class C8768a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8078m f33466a;

    /* JADX INFO: renamed from: b */
    public boolean f33467b = true;

    /* JADX INFO: renamed from: nk.a$a */
    public class a extends C8074i {
        public a() {
        }

        @Override // p294mi.InterfaceC8077l
        /* JADX INFO: renamed from: b */
        public void mo15443b(C8075j c8075j) {
            if (C8768a.this.f33466a != null) {
                C8768a.this.f33466a.mo7044a(c8075j);
            }
        }
    }

    /* JADX INFO: renamed from: nk.a$b */
    public static class b extends C10053b {
        @Override // p364pi.C10053b, p364pi.InterfaceC10055d
        /* JADX INFO: renamed from: a */
        public boolean mo36076e(C8075j c8075j) {
            return (c8075j.m32885b() == 200 || c8075j.m32885b() == 401) ? false : true;
        }

        public b() {
        }
    }

    public C8768a(InterfaceC8078m interfaceC8078m) {
        this.f33466a = interfaceC8078m;
    }

    /* JADX INFO: renamed from: b */
    public void m36073b() {
        this.f33467b = false;
    }

    /* JADX INFO: renamed from: c */
    public void m36074c() {
        AsyncTaskC8069d asyncTaskC8069dMo32882b = C8072g.m32883a().mo32882b(C1250b1.m6776b1(), null, new a());
        if (this.f33467b) {
            asyncTaskC8069dMo32882b.m32864g(new b());
        }
        asyncTaskC8069dMo32882b.m32859b();
    }
}
