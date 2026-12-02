package com.google.firebase.messaging;

import java.util.Locale;

/* JADX INFO: renamed from: com.google.firebase.messaging.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2887r0 extends Exception {

    /* JADX INFO: renamed from: a */
    public final int f11385a;

    public C2887r0(String str) {
        super(str);
        this.f11385a = m15007a(str);
    }

    /* JADX INFO: renamed from: a */
    public final int m15007a(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        lowerCase.getClass();
        switch (lowerCase) {
            case "service_not_available":
                return 3;
            case "toomanymessages":
                return 4;
            case "invalid_parameters":
            case "missing_to":
                return 1;
            case "messagetoobig":
                return 2;
            default:
                return 0;
        }
    }
}
