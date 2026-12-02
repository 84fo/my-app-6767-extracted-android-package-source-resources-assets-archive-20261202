package com.google.firebase.messaging;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.google.firebase.messaging.u0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2893u0 {

    /* JADX INFO: renamed from: a */
    public final SharedPreferences f11396a;

    /* JADX INFO: renamed from: b */
    public final String f11397b;

    /* JADX INFO: renamed from: c */
    public final String f11398c;

    /* JADX INFO: renamed from: e */
    public final Executor f11400e;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque<String> f11399d = new ArrayDeque<>();

    /* JADX INFO: renamed from: f */
    public boolean f11401f = false;

    public C2893u0(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        this.f11396a = sharedPreferences;
        this.f11397b = str;
        this.f11398c = str2;
        this.f11400e = executor;
    }

    /* JADX INFO: renamed from: c */
    public static C2893u0 m15016c(SharedPreferences sharedPreferences, String str, String str2, Executor executor) {
        C2893u0 c2893u0 = new C2893u0(sharedPreferences, str, str2, executor);
        c2893u0.m15018d();
        return c2893u0;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m15017b(boolean z10) {
        if (z10 && !this.f11401f) {
            m15023i();
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public final void m15018d() {
        synchronized (this.f11399d) {
            try {
                this.f11399d.clear();
                String string = this.f11396a.getString(this.f11397b, BuildConfig.FLAVOR);
                if (!TextUtils.isEmpty(string) && string.contains(this.f11398c)) {
                    String[] strArrSplit = string.split(this.f11398c, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f11399d.add(str);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public String m15019e() {
        String strPeek;
        synchronized (this.f11399d) {
            strPeek = this.f11399d.peek();
        }
        return strPeek;
    }

    /* JADX INFO: renamed from: f */
    public boolean m15020f(Object obj) {
        boolean zM15017b;
        synchronized (this.f11399d) {
            zM15017b = m15017b(this.f11399d.remove(obj));
        }
        return zM15017b;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public String m15021g() {
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = this.f11399d.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(this.f11398c);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public final void m15022h() {
        synchronized (this.f11399d) {
            this.f11396a.edit().putString(this.f11397b, m15021g()).commit();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m15023i() {
        this.f11400e.execute(new Runnable() { // from class: com.google.firebase.messaging.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f11393a.m15022h();
            }
        });
    }
}
