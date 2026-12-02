package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;
import p173hf.C6187e;
import p501v9.C12007m;

/* JADX INFO: renamed from: com.google.firebase.messaging.g0 */
/* JADX INFO: loaded from: classes2.dex */
public class C2862g0 {

    /* JADX INFO: renamed from: a */
    public final Context f11344a;

    /* JADX INFO: renamed from: b */
    public String f11345b;

    /* JADX INFO: renamed from: c */
    public String f11346c;

    /* JADX INFO: renamed from: d */
    public int f11347d;

    /* JADX INFO: renamed from: e */
    public int f11348e = 0;

    public C2862g0(Context context) {
        this.f11344a = context;
    }

    /* JADX INFO: renamed from: c */
    public static String m14921c(C6187e c6187e) {
        String strM26841d = c6187e.m26825n().m26841d();
        if (strM26841d != null) {
            return strM26841d;
        }
        String strM26840c = c6187e.m26825n().m26840c();
        if (!strM26840c.startsWith("1:")) {
            return strM26840c;
        }
        String[] strArrSplit = strM26840c.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m14922a() {
        try {
            if (this.f11345b == null) {
                m14928h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f11345b;
    }

    /* JADX INFO: renamed from: b */
    public synchronized String m14923b() {
        try {
            if (this.f11346c == null) {
                m14928h();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f11346c;
    }

    /* JADX INFO: renamed from: d */
    public synchronized int m14924d() {
        PackageInfo packageInfoM14926f;
        try {
            if (this.f11347d == 0 && (packageInfoM14926f = m14926f("com.google.android.gms")) != null) {
                this.f11347d = packageInfoM14926f.versionCode;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f11347d;
    }

    /* JADX INFO: renamed from: e */
    public synchronized int m14925e() {
        int i10 = this.f11348e;
        if (i10 != 0) {
            return i10;
        }
        PackageManager packageManager = this.f11344a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!C12007m.m46560g()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f11348e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f11348e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (C12007m.m46560g()) {
            this.f11348e = 2;
        } else {
            this.f11348e = 1;
        }
        return this.f11348e;
    }

    /* JADX INFO: renamed from: f */
    public final PackageInfo m14926f(String str) {
        try {
            return this.f11344a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.w("FirebaseMessaging", "Failed to find package " + e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m14927g() {
        return m14925e() != 0;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m14928h() {
        PackageInfo packageInfoM14926f = m14926f(this.f11344a.getPackageName());
        if (packageInfoM14926f != null) {
            this.f11345b = Integer.toString(packageInfoM14926f.versionCode);
            this.f11346c = packageInfoM14926f.versionName;
        }
    }
}
