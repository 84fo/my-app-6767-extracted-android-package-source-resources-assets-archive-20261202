package p099e9;

import com.google.android.gms.common.api.Status;
import p268l9.AbstractC7487h;
import p268l9.C7480a;
import p268l9.InterfaceC7495p;

/* JADX INFO: renamed from: e9.m */
/* JADX INFO: loaded from: classes.dex */
public final class C4112m extends AbstractC4113n {
    public C4112m(AbstractC7487h abstractC7487h) {
        super(abstractC7487h);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: e */
    public final /* bridge */ /* synthetic */ InterfaceC7495p mo9755e(Status status) {
        return status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.AbstractC1806a
    /* JADX INFO: renamed from: n */
    public final /* bridge */ /* synthetic */ void mo9765n(C7480a.b bVar) {
        C4108i c4108i = (C4108i) bVar;
        ((C4120u) c4108i.getService()).m20495t2(new BinderC4111l(this), c4108i.m20484g());
    }
}
