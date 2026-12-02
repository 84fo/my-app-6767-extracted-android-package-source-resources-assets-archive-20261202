package p214j9;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;
import p501v9.C12007m;
import p555x9.C12811c;

/* JADX INFO: renamed from: j9.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6785e0 {

    /* JADX INFO: renamed from: a */
    public final Context f26201a;

    /* JADX INFO: renamed from: b */
    public int f26202b;

    /* JADX INFO: renamed from: c */
    public int f26203c = 0;

    public C6785e0(Context context) {
        this.f26201a = context;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m28746a() {
        PackageInfo packageInfoM49088e;
        if (this.f26202b == 0) {
            try {
                packageInfoM49088e = C12811c.m49091a(this.f26201a).m49088e("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.w("Metadata", "Failed to find package ".concat(e10.toString()));
                packageInfoM49088e = null;
            }
            if (packageInfoM49088e != null) {
                this.f26202b = packageInfoM49088e.versionCode;
            }
        }
        return this.f26202b;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[Catch: all -> 0x0026, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x001d, B:14:0x0028, B:16:0x002f, B:18:0x0041, B:26:0x0062, B:21:0x0048, B:23:0x005b, B:29:0x0066, B:33:0x0075), top: B:38:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0074  */
    /* JADX INFO: renamed from: b */
    public final synchronized int m28747b() {
        List<ResolveInfo> listQueryBroadcastReceivers;
        int i10 = this.f26203c;
        if (i10 != 0) {
            return i10;
        }
        Context context = this.f26201a;
        PackageManager packageManager = context.getPackageManager();
        if (C12811c.m49091a(context).m49085b("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i11 = 1;
        if (C12007m.m46560g()) {
            Intent intent = new Intent("com.google.iid.TOKEN_REQUEST");
            intent.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers != null) {
            }
            Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
            if (true != C12007m.m46560g()) {
                i11 = 2;
            }
            this.f26203c = i11;
            return i11;
        }
        Intent intent2 = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent2, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            Intent intent3 = new Intent("com.google.iid.TOKEN_REQUEST");
            intent3.setPackage("com.google.android.gms");
            listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent3, 0);
            if (listQueryBroadcastReceivers != null || listQueryBroadcastReceivers.isEmpty()) {
                Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
                if (true != C12007m.m46560g()) {
                    i11 = 2;
                }
                this.f26203c = i11;
                return i11;
            }
            i11 = 2;
        }
        this.f26203c = i11;
        return i11;
    }
}
