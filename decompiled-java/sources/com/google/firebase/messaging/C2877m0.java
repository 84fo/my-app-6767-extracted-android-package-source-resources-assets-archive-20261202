package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import p093e3.ExecutorC4037n;
import p457tb.InterfaceC11284g;
import p501v9.C12007m;

/* JADX INFO: renamed from: com.google.firebase.messaging.m0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2877m0 {
    /* JADX INFO: renamed from: b */
    public static SharedPreferences m14984b(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m14985c(Context context) {
        return m14984b(context).getBoolean("proxy_notification_initialized", false);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m14986d(SharedPreferences sharedPreferences, boolean z10) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z10;
    }

    /* JADX INFO: renamed from: e */
    public static void m14987e(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = m14984b(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z10);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: f */
    public static void m14988f(final Context context, C2847b0 c2847b0, final boolean z10) {
        if (C12007m.m46562i() && !m14986d(m14984b(context), z10)) {
            c2847b0.m14836j(z10).mo12262f(new ExecutorC4037n(), new InterfaceC11284g() { // from class: com.google.firebase.messaging.l0
                @Override // p457tb.InterfaceC11284g
                public final void onSuccess(Object obj) {
                    C2877m0.m14989g(context, z10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m14989g(Context context, boolean z10) {
        SharedPreferences.Editor editorEdit = m14984b(context).edit();
        editorEdit.putBoolean("proxy_retention", z10);
        editorEdit.apply();
    }
}
