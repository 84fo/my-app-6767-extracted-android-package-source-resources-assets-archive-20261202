package p329o9;

import android.os.Bundle;
import java.util.Objects;
import p242k9.C7038b;

/* JADX INFO: renamed from: o9.j1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9152j1 extends AbstractC9187v0 {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC9132d f34893g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9152j1(AbstractC9132d abstractC9132d, int i10, Bundle bundle) {
        super(abstractC9132d, i10, bundle);
        Objects.requireNonNull(abstractC9132d);
        this.f34893g = abstractC9132d;
    }

    @Override // p329o9.AbstractC9187v0
    /* JADX INFO: renamed from: e */
    public final boolean mo37450e() {
        this.f34893g.zzc.mo32557c(C7038b.f27699k);
        return true;
    }

    @Override // p329o9.AbstractC9187v0
    /* JADX INFO: renamed from: f */
    public final void mo37451f(C7038b c7038b) {
        AbstractC9132d abstractC9132d = this.f34893g;
        if (abstractC9132d.enableLocalFallback() && abstractC9132d.zzg()) {
            abstractC9132d.zzf(16);
        } else {
            abstractC9132d.zzc.mo32557c(c7038b);
            abstractC9132d.onConnectionFailed(c7038b);
        }
    }
}
