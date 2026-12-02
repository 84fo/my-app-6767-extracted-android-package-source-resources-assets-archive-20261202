package bo;

import io.InterfaceC6623a;
import io.InterfaceC6624b;
import p111eo.AbstractC4377s;
import p111eo.C4356a0;
import p111eo.C4358b0;
import p111eo.C4365g;
import p111eo.C4378t;
import p111eo.C4384z;

/* JADX INFO: renamed from: bo.h */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1374h implements InterfaceC6623a {

    /* JADX INFO: renamed from: a */
    public final char f5806a;

    public AbstractC1374h(char c10) {
        this.f5806a = c10;
    }

    @Override // io.InterfaceC6623a
    /* JADX INFO: renamed from: a */
    public int mo5150a(InterfaceC6624b interfaceC6624b, InterfaceC6624b interfaceC6624b2) {
        AbstractC4377s c4365g;
        if ((interfaceC6624b.mo5184c() || interfaceC6624b2.mo5188g()) && interfaceC6624b2.mo5187f() % 3 != 0 && (interfaceC6624b.mo5187f() + interfaceC6624b2.mo5187f()) % 3 == 0) {
            return 0;
        }
        int i10 = 2;
        if (interfaceC6624b.length() < 2 || interfaceC6624b2.length() < 2) {
            c4365g = new C4365g(String.valueOf(this.f5806a));
            i10 = 1;
        } else {
            c4365g = new C4356a0(String.valueOf(this.f5806a) + this.f5806a);
        }
        C4384z c4384zM21371c = C4384z.m21371c();
        c4384zM21371c.m21373b(interfaceC6624b.mo5182a(i10));
        C4358b0 c4358b0Mo5185d = interfaceC6624b.mo5185d();
        for (AbstractC4377s abstractC4377s : C4378t.m21356a(c4358b0Mo5185d, interfaceC6624b2.mo5183b())) {
            c4365g.mo21344c(abstractC4377s);
            c4384zM21371c.m21372a(abstractC4377s.m21351h());
        }
        c4384zM21371c.m21373b(interfaceC6624b2.mo5186e(i10));
        c4365g.m21354l(c4384zM21371c.m21374d());
        c4358b0Mo5185d.m21352i(c4365g);
        return i10;
    }

    @Override // io.InterfaceC6623a
    /* JADX INFO: renamed from: b */
    public char mo5151b() {
        return this.f5806a;
    }

    @Override // io.InterfaceC6623a
    /* JADX INFO: renamed from: c */
    public int mo5152c() {
        return 1;
    }

    @Override // io.InterfaceC6623a
    /* JADX INFO: renamed from: d */
    public char mo5153d() {
        return this.f5806a;
    }
}
