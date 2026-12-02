package p329o9;

import android.app.PendingIntent;
import android.os.Bundle;
import java.util.Objects;
import p242k9.C7038b;

/* JADX INFO: renamed from: o9.v0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9187v0 extends AbstractC9140f1 {

    /* JADX INFO: renamed from: d */
    public final int f34965d;

    /* JADX INFO: renamed from: e */
    public final Bundle f34966e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC9132d f34967f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC9187v0(AbstractC9132d abstractC9132d, int i10, Bundle bundle) {
        super(abstractC9132d, Boolean.TRUE);
        Objects.requireNonNull(abstractC9132d);
        this.f34967f = abstractC9132d;
        this.f34965d = i10;
        this.f34966e = bundle;
    }

    @Override // p329o9.AbstractC9140f1
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ void mo37430a(Object obj) {
        int i10 = this.f34965d;
        if (i10 != 0) {
            this.f34967f.zzd(1, null);
            Bundle bundle = this.f34966e;
            mo37451f(new C7038b(i10, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
        } else {
            if (mo37450e()) {
                return;
            }
            this.f34967f.zzd(1, null);
            mo37451f(new C7038b(8, null));
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract boolean mo37450e();

    /* JADX INFO: renamed from: f */
    public abstract void mo37451f(C7038b c7038b);
}
