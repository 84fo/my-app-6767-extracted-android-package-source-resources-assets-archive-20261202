package p340ok;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import bh.C1303r0;
import bh.C1312u0;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: ok.i */
/* JADX INFO: loaded from: classes2.dex */
public class C9713i {
    /* JADX INFO: renamed from: a */
    public static void m38928a(Context context, String str) {
        if (context == null) {
            return;
        }
        C1312u0.m6911x(BuildConfig.FLAVOR, str);
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse(str));
        if (C9724t.m38970a(context, intent)) {
            context.startActivity(intent);
        } else {
            Toast.makeText(context, C1303r0.f5423T, 0).show();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38929b(Context context) {
        m38928a(context, "mailto:info@roblox.com");
    }
}
