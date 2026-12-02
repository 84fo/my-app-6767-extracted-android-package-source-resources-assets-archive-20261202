package de;

import android.os.Build;

/* JADX INFO: renamed from: de.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C3753p {
    /* JADX INFO: renamed from: a */
    public static InterfaceC3750o m19359a() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 != 26) {
            return (i10 == 27 && Build.VERSION.PREVIEW_SDK_INT == 0) ? new C3709a0() : new C3715c0();
        }
        return new C3780z();
    }
}
