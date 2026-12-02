package p046cb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import p261l2.C7418b;

/* JADX INFO: renamed from: cb.h */
/* JADX INFO: loaded from: classes.dex */
public final class C1528h extends C7418b {
    @ResultIgnorabilityUnspecified
    @Deprecated
    /* JADX INFO: renamed from: r */
    public static Intent m8248r(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (C1527g.m8247a()) {
            return context.registerReceiver(broadcastReceiver, intentFilter, true != C1527g.m8247a() ? 0 : 2);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
