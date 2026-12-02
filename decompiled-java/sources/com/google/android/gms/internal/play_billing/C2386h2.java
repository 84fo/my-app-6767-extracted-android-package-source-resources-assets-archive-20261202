package com.google.android.gms.internal.play_billing;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.h2 */
/* JADX INFO: loaded from: classes.dex */
public final class C2386h2 {

    /* JADX INFO: renamed from: a */
    public final C2340d0 f9198a = new C2340d0();

    /* JADX INFO: renamed from: b */
    public final String f9199b;

    /* JADX INFO: renamed from: c */
    public volatile Logger f9200c;

    public C2386h2(Class cls) {
        this.f9199b = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    public final Logger m11822a() {
        Logger logger = this.f9200c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f9198a) {
            try {
                Logger logger2 = this.f9200c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f9199b);
                this.f9200c = logger3;
                return logger3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
