package ma;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.ResultReceiver;
import com.google.android.gms.tasks.Task;
import gb.HandlerC5864x0;
import p457tb.C11292k;

/* JADX INFO: renamed from: ma.a */
/* JADX INFO: loaded from: classes.dex */
public final class ResultReceiverC7984a extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    public final C11292k f30053a;

    public ResultReceiverC7984a() {
        super(new HandlerC5864x0(Looper.getMainLooper()));
        this.f30053a = new C11292k();
    }

    /* JADX INFO: renamed from: a */
    public final Task m32628a() {
        return this.f30053a.m44262a();
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        Intent intent;
        super.onReceiveResult(i10, bundle);
        boolean z10 = i10 == -1;
        if (bundle == null || (intent = (Intent) bundle.getParcelable("resultData")) == null) {
            intent = new Intent();
        }
        this.f30053a.m44266e(z10 ? C7986c.m32631a(intent) : C7986c.m32632b(intent));
    }
}
