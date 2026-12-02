package com.google.android.play.core.integrity;

import android.content.Context;
import androidx.annotation.NonNull;
import p502vd.C12082s1;
import p502vd.C12091x;
import p502vd.InterfaceC12032c;

/* JADX INFO: loaded from: classes2.dex */
public class IntegrityManagerFactory {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static InterfaceC12032c m13707a(Context context) {
        return C12091x.m46647a(context).mo46641a();
    }

    @NonNull
    public static IntegrityManager create(Context context) {
        return C12082s1.m46643a(context).m46623a();
    }
}
