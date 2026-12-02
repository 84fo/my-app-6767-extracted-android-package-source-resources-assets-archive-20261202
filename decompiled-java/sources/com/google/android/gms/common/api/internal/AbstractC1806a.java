package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import p268l9.AbstractC7487h;
import p268l9.C7480a;
import p268l9.C7480a.b;
import p268l9.InterfaceC7495p;
import p291m9.InterfaceC7915d;
import p329o9.C9177s;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1806a<R extends InterfaceC7495p, A extends C7480a.b> extends BasePendingResult<R> implements InterfaceC7915d<R> {

    /* JADX INFO: renamed from: o */
    public final C7480a.c<A> f8000o;

    /* JADX INFO: renamed from: p */
    public final C7480a<?> f8001p;

    public AbstractC1806a(@NonNull C7480a<?> c7480a, @NonNull AbstractC7487h abstractC7487h) {
        super((AbstractC7487h) C9177s.m37508m(abstractC7487h, "GoogleApiClient must not be null"));
        C9177s.m37508m(c7480a, "Api must not be null");
        this.f8000o = c7480a.m31183b();
        this.f8001p = c7480a;
    }

    @Override // p291m9.InterfaceC7915d
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo9763a(@NonNull Object obj) {
        super.m9758h((InterfaceC7495p) obj);
    }

    @Override // p291m9.InterfaceC7915d
    /* JADX INFO: renamed from: b */
    public final void mo9764b(@NonNull Status status) {
        C9177s.m37497b(!status.m9749F3(), "Failed result must not be success");
        R rMo9755e = mo9755e(status);
        m9758h(rMo9755e);
        m9766o(rMo9755e);
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo9765n(@NonNull A a10);

    /* JADX INFO: renamed from: o */
    public void m9766o(@NonNull R r10) {
    }

    /* JADX INFO: renamed from: p */
    public final void m9767p(@NonNull A a10) throws DeadObjectException {
        try {
            mo9765n(a10);
        } catch (DeadObjectException e10) {
            m9768q(e10);
            throw e10;
        } catch (RemoteException e11) {
            m9768q(e11);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m9768q(@NonNull RemoteException remoteException) {
        mo9764b(new Status(8, remoteException.getLocalizedMessage(), (PendingIntent) null));
    }
}
