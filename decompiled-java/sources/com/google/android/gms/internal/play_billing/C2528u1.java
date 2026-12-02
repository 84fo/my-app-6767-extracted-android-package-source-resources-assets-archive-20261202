package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.mlkit_vision_barcode.C2303a;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.u1 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2528u1 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m12143a(Unsafe unsafe, Object obj, long j10, Object obj2, Object obj3) {
        while (!C2303a.m11541a(unsafe, obj, j10, obj2, obj3)) {
            if (unsafe.getObject(obj, j10) != obj2) {
                return false;
            }
        }
        return true;
    }
}
