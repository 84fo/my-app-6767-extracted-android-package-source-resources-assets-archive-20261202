package p268l9;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import p268l9.InterfaceC7495p;

/* JADX INFO: renamed from: l9.u */
/* JADX INFO: loaded from: classes.dex */
public final class C7500u<R extends InterfaceC7495p> extends BasePendingResult<R> {

    /* JADX INFO: renamed from: o */
    public final InterfaceC7495p f28720o;

    public C7500u(AbstractC7487h abstractC7487h, InterfaceC7495p interfaceC7495p) {
        super(abstractC7487h);
        this.f28720o = interfaceC7495p;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* JADX INFO: renamed from: e */
    public final R mo9755e(Status status) {
        return (R) this.f28720o;
    }
}
