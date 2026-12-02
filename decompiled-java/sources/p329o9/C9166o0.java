package p329o9;

import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;
import p268l9.AbstractC7490k;
import p457tb.C11292k;

/* JADX INFO: renamed from: o9.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C9166o0 implements AbstractC7490k.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC7490k f34906a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C11292k f34907b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9174r.a f34908c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC9172q0 f34909d;

    public C9166o0(AbstractC7490k abstractC7490k, C11292k c11292k, C9174r.a aVar, InterfaceC9172q0 interfaceC9172q0) {
        this.f34906a = abstractC7490k;
        this.f34907b = c11292k;
        this.f34908c = aVar;
        this.f34909d = interfaceC9172q0;
    }

    @Override // p268l9.AbstractC7490k.a
    /* JADX INFO: renamed from: a */
    public final void mo31230a(Status status) {
        if (!status.m9749F3()) {
            this.f34907b.m44263b(C9126b.m37398a(status));
        } else {
            this.f34907b.m44264c(this.f34908c.mo19106a(this.f34906a.mo9754d(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
