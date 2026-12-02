package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.firebase.messaging.C2859f0;
import com.google.firebase.messaging.C2876m;
import java.util.concurrent.ExecutionException;
import p214j9.AbstractC6778b;
import p214j9.C6776a;
import p457tb.C11296m;

/* JADX INFO: loaded from: classes2.dex */
public final class FirebaseInstanceIdReceiver extends AbstractC6778b {
    /* JADX INFO: renamed from: f */
    public static Intent m14764f(@NonNull Context context, @NonNull String str, @NonNull Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // p214j9.AbstractC6778b
    /* JADX INFO: renamed from: b */
    public int mo14765b(@NonNull Context context, @NonNull C6776a c6776a) {
        try {
            return ((Integer) C11296m.m44267a(new C2876m(context).m14981g(c6776a.m28716A3()))).intValue();
        } catch (InterruptedException | ExecutionException e10) {
            Log.e("FirebaseMessaging", "Failed to send message to service.", e10);
            return 500;
        }
    }

    @Override // p214j9.AbstractC6778b
    /* JADX INFO: renamed from: c */
    public void mo14766c(@NonNull Context context, @NonNull Bundle bundle) {
        Intent intentM14764f = m14764f(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (C2859f0.m14890D(intentM14764f)) {
            C2859f0.m14913v(intentM14764f);
        }
    }
}
