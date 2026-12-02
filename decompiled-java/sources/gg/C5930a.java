package gg;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.mlkit.vision.barcode.common.Barcode;
import p261l2.C7418b;
import p560xf.InterfaceC12841c;

/* JADX INFO: renamed from: gg.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5930a {

    /* JADX INFO: renamed from: a */
    public final Context f23014a;

    /* JADX INFO: renamed from: b */
    public final SharedPreferences f23015b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12841c f23016c;

    /* JADX INFO: renamed from: d */
    public boolean f23017d;

    public C5930a(Context context, String str, InterfaceC12841c interfaceC12841c) {
        Context contextM26162a = m26162a(context);
        this.f23014a = contextM26162a;
        this.f23015b = contextM26162a.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f23016c = interfaceC12841c;
        this.f23017d = m26164c();
    }

    /* JADX INFO: renamed from: a */
    public static Context m26162a(Context context) {
        return C7418b.m30982b(context);
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m26163b() {
        return this.f23017d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m26164c() {
        return this.f23015b.contains("firebase_data_collection_default_enabled") ? this.f23015b.getBoolean("firebase_data_collection_default_enabled", true) : m26165d();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m26165d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f23014a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f23014a.getPackageName(), Barcode.FORMAT_ITF)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }
}
