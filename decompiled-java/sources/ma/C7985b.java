package ma;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import com.google.android.gms.games.internal.p049v2.resolution.GamesResolutionActivity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: ma.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7985b {
    /* JADX INFO: renamed from: a */
    public static C7985b m32629a() {
        return new C7985b();
    }

    /* JADX INFO: renamed from: b */
    public static final Task m32630b(Activity activity, PendingIntent pendingIntent) {
        ResultReceiverC7984a resultReceiverC7984a = new ResultReceiverC7984a();
        Intent intent = new Intent(activity, (Class<?>) GamesResolutionActivity.class);
        intent.putExtra("pendingIntent", pendingIntent);
        intent.putExtra("resultReceiver", resultReceiverC7984a);
        activity.startActivity(intent);
        return resultReceiverC7984a.m32628a();
    }
}
