package np;

import hn.C6249w;
import p019av.InterfaceC1021p0;
import p033bq.C1383b;
import p485up.InterfaceC11868w;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: np.j */
/* JADX INFO: loaded from: classes3.dex */
public final class C8946j implements InterfaceC12697d<C8944i> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<InterfaceC11868w> f34145a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C6249w> f34146b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C1383b> f34147c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<InterfaceC1021p0> f34148d;

    public C8946j(InterfaceC12702i<InterfaceC11868w> interfaceC12702i, InterfaceC12702i<C6249w> interfaceC12702i2, InterfaceC12702i<C1383b> interfaceC12702i3, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i4) {
        this.f34145a = interfaceC12702i;
        this.f34146b = interfaceC12702i2;
        this.f34147c = interfaceC12702i3;
        this.f34148d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C8946j m36650a(InterfaceC12702i<InterfaceC11868w> interfaceC12702i, InterfaceC12702i<C6249w> interfaceC12702i2, InterfaceC12702i<C1383b> interfaceC12702i3, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i4) {
        return new C8946j(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C8944i m36651c(InterfaceC11868w interfaceC11868w, C6249w c6249w, C1383b c1383b, InterfaceC1021p0 interfaceC1021p0) {
        return new C8944i(interfaceC11868w, c6249w, c1383b, interfaceC1021p0);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8944i get() {
        return m36651c(this.f34145a.get(), this.f34146b.get(), this.f34147c.get(), this.f34148d.get());
    }
}
