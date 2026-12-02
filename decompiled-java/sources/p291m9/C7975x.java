package p291m9;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import p268l9.AbstractC7490k;

/* JADX INFO: renamed from: m9.x */
/* JADX INFO: loaded from: classes.dex */
public final class C7975x implements AbstractC7490k.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BasePendingResult f30036a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7981z f30037b;

    public C7975x(C7981z c7981z, BasePendingResult basePendingResult) {
        this.f30037b = c7981z;
        this.f30036a = basePendingResult;
    }

    @Override // p268l9.AbstractC7490k.a
    /* JADX INFO: renamed from: a */
    public final void mo31230a(Status status) {
        this.f30037b.f30047a.remove(this.f30036a);
    }
}
