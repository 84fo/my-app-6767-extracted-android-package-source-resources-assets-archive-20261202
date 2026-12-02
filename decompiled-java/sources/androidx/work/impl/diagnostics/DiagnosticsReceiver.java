package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import p583y5.AbstractC13121p0;
import p583y5.AbstractC13134w;
import p583y5.C13140z;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final String f3896a = AbstractC13134w.m50185i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        AbstractC13134w.m50183e().mo50186a(f3896a, "Requesting diagnostics");
        try {
            AbstractC13121p0.m50134h(context).m50139d(C13140z.m50197e(DiagnosticsWorker.class));
        } catch (IllegalStateException e10) {
            AbstractC13134w.m50183e().mo50189d(f3896a, "WorkManager is not initialized", e10);
        }
    }
}
