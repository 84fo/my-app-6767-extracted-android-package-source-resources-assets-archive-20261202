package p329o9;

import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: o9.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC9143g1 extends AbstractBinderC9200z1 {

    /* JADX INFO: renamed from: a */
    public AbstractC9132d f34859a;

    /* JADX INFO: renamed from: b */
    public final int f34860b;

    public BinderC9143g1(@NonNull AbstractC9132d abstractC9132d, int i10) {
        this.f34859a = abstractC9132d;
        this.f34860b = i10;
    }

    @Override // p329o9.InterfaceC9159m
    /* JADX INFO: renamed from: T1 */
    public final void mo37441T1(int i10, @NonNull IBinder iBinder, @NonNull C9158l1 c9158l1) {
        AbstractC9132d abstractC9132d = this.f34859a;
        C9177s.m37508m(abstractC9132d, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
        C9177s.m37507l(c9158l1);
        abstractC9132d.zzc(c9158l1);
        mo37442Z(i10, iBinder, c9158l1.f34899f);
    }

    @Override // p329o9.InterfaceC9159m
    /* JADX INFO: renamed from: Z */
    public final void mo37442Z(int i10, @NonNull IBinder iBinder, Bundle bundle) {
        C9177s.m37508m(this.f34859a, "onPostInitComplete can be called only once per call to getRemoteService");
        this.f34859a.onPostInitHandler(i10, iBinder, bundle, this.f34860b);
        this.f34859a = null;
    }

    @Override // p329o9.InterfaceC9159m
    /* JADX INFO: renamed from: i */
    public final void mo37443i(int i10, Bundle bundle) {
        Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
    }
}
