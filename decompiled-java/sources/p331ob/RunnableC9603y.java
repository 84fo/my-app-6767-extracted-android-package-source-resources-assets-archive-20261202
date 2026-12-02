package p331ob;

import java.util.Objects;

/* JADX INFO: renamed from: ob.y */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9603y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC9483q8 f36160a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9619z f36161b;

    public RunnableC9603y(AbstractC9619z abstractC9619z, InterfaceC9483q8 interfaceC9483q8) {
        this.f36160a = interfaceC9483q8;
        Objects.requireNonNull(abstractC9619z);
        this.f36161b = abstractC9619z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC9483q8 interfaceC9483q8 = this.f36160a;
        interfaceC9483q8.mo38003c();
        if (C9288f.m37717a()) {
            interfaceC9483q8.mo38002b().m37951t(this);
            return;
        }
        AbstractC9619z abstractC9619z = this.f36161b;
        boolean zM38557c = abstractC9619z.m38557c();
        abstractC9619z.m38559e(0L);
        if (zM38557c) {
            abstractC9619z.mo37684a();
        }
    }
}
