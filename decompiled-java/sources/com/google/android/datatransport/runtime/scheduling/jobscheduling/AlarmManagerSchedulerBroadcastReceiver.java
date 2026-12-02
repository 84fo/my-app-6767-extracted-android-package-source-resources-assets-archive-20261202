package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import p044c8.AbstractC1509o;
import p044c8.C1514t;
import p305n8.C8650a;

/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m9691a() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i10 = intent.getExtras().getInt("attemptNumber");
        C1514t.m8230f(context);
        AbstractC1509o.a aVarMo8192d = AbstractC1509o.m8219a().mo8190b(queryParameter).mo8192d(C8650a.m35585b(iIntValue));
        if (queryParameter2 != null) {
            aVarMo8192d.mo8191c(Base64.decode(queryParameter2, 0));
        }
        C1514t.m8228c().m8232e().m28706m(aVarMo8192d.mo8189a(), i10, new Runnable() { // from class: j8.a
            @Override // java.lang.Runnable
            public final void run() {
                AlarmManagerSchedulerBroadcastReceiver.m9691a();
            }
        });
    }
}
