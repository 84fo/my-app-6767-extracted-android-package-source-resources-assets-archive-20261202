package p590yd;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import p457tb.C11292k;

/* JADX INFO: renamed from: yd.g */
/* JADX INFO: loaded from: classes2.dex */
public final class ResultReceiverC13191g extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11292k f48353a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultReceiverC13191g(C13192h c13192h, Handler handler, C11292k c11292k) {
        super(handler);
        this.f48353a = c11292k;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i10, Bundle bundle) {
        this.f48353a.m44266e(null);
    }
}
