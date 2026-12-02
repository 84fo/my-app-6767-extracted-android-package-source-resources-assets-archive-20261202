package com.appsflyer.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public interface AFc1kSDK {
    boolean AFKeystoreWrapper(String str);

    int AFLogger(String str, int i10);

    void AFLogger(String str);

    void AFLogger(String str, long j10);

    /* JADX INFO: renamed from: d */
    String mo9482d(String str);

    /* JADX INFO: renamed from: d */
    void mo9483d(String str, int i10);

    /* JADX INFO: renamed from: d */
    void mo9484d(String str, String str2);

    /* JADX INFO: renamed from: p_ */
    SharedPreferences mo9485p_();

    void registerClient(String str, boolean z10);

    boolean registerClient(String str);

    long unregisterClient(String str, long j10);
}
