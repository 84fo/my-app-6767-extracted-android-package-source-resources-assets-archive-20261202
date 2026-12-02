package com.google.android.gms.common.internal;

import androidx.annotation.NonNull;
import p361p9.AbstractC9975a;

/* JADX INFO: loaded from: classes.dex */
public abstract class DowngradeableSafeParcel extends AbstractC9975a implements ReflectedParcelable {

    /* JADX INFO: renamed from: g */
    public static final Object f8023g = new Object();

    /* JADX INFO: renamed from: f */
    public boolean f8024f = false;

    /* JADX INFO: renamed from: A3 */
    public static Integer m9782A3() {
        synchronized (f8023g) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m9783a(@NonNull String str) {
        synchronized (f8023g) {
        }
        return true;
    }

    /* JADX INFO: renamed from: B3 */
    public boolean m9784B3() {
        return this.f8024f;
    }
}
