package la;

import android.content.Intent;
import com.google.android.gms.common.api.Status;
import java.util.Objects;
import p457tb.C11292k;

/* JADX INFO: renamed from: la.l */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC7517l extends BinderC7518m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC7517l(C7521p c7521p, C11292k c11292k) {
        super(c11292k);
        Objects.requireNonNull(c7521p);
    }

    @Override // la.BinderC7518m, la.InterfaceC7528w
    /* JADX INFO: renamed from: g */
    public final void mo31247g(Intent intent) {
        if (intent == null) {
            mo31248P0(new Status(17));
        } else {
            this.f28736a.m44266e(intent);
        }
    }
}
