package com.google.android.gms.internal.measurement;

import android.os.Binder;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x8 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2258x8 {
    /* JADX INFO: renamed from: a */
    static Object m11429a(InterfaceC2240w8 interfaceC2240w8) {
        try {
            return interfaceC2240w8.zza();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return interfaceC2240w8.zza();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    Object mo10000b(String str);
}
