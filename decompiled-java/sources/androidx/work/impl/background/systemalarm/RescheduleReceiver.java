package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p583y5.AbstractC13134w;
import p613z5.C13677f1;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public static final String f3890a = AbstractC13134w.m50185i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC13134w.m50183e().mo50186a(f3890a, "Received intent " + intent);
        try {
            C13677f1.m52133p(context).m52146y(goAsync());
        } catch (IllegalStateException e10) {
            AbstractC13134w.m50183e().mo50189d(f3890a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }
}
