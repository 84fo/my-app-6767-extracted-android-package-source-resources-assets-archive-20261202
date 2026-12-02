package p527wa;

import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.util.VisibleForTesting;
import p268l9.C7480a;
import p291m9.AbstractC7966u;
import p291m9.InterfaceC7915d;
import p329o9.C9177s;
import p457tb.C11292k;

/* JADX INFO: renamed from: wa.b */
/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public abstract class AbstractC12523b extends AbstractC7966u implements InterfaceC7915d {

    /* JADX INFO: renamed from: d */
    public C11292k f45864d;

    public AbstractC12523b() {
        super(null, false, 28902);
    }

    @Override // p291m9.InterfaceC7915d
    /* JADX INFO: renamed from: b */
    public final void mo9764b(Status status) {
        C9177s.m37497b(!status.m9749F3(), "Failed result must not be success.");
        String strM9747D3 = status.m9747D3();
        if (strM9747D3 == null) {
            strM9747D3 = BuildConfig.FLAVOR;
        }
        this.f45864d.m44263b(C12527d.m48094a(status, strM9747D3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p291m9.AbstractC7966u
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ void mo32482d(C7480a.b bVar, C11292k c11292k) {
        C12522a0 c12522a0 = (C12522a0) ((C12530e0) bVar).getService();
        this.f45864d = c11292k;
        mo48089h(c12522a0);
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo48089h(C12522a0 c12522a0);

    @Override // p291m9.InterfaceC7915d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final void mo9763a(Status status) {
        if (status.m9749F3()) {
            this.f45864d.m44264c(null);
        } else {
            this.f45864d.m44263b(C12527d.m48094a(status, "User Action indexing error, please try again."));
        }
    }
}
