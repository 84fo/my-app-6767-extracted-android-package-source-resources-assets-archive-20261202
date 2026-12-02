package com.google.firebase.messaging;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;
import p519w1.C12396a;

/* JADX INFO: renamed from: com.google.firebase.messaging.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C2852d {

    /* JADX INFO: renamed from: a */
    public static final long f11327a = TimeUnit.MINUTES.toMillis(3);

    /* JADX INFO: renamed from: com.google.firebase.messaging.d$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static C12396a<String, String> m14868a(Bundle bundle) {
            C12396a<String, String> c12396a = new C12396a<>();
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        c12396a.put(str, str2);
                    }
                }
            }
            return c12396a;
        }
    }
}
