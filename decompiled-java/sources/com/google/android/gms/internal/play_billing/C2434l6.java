package com.google.android.gms.internal.play_billing;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p579y1.C13017b;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.l6 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2434l6 {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m11920a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Object obj, Object obj2, Object obj3) {
        while (!C13017b.m49676a(atomicReferenceFieldUpdater, obj, obj2, obj3)) {
            if (atomicReferenceFieldUpdater.get(obj) != obj2) {
                return false;
            }
        }
        return true;
    }
}
