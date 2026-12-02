package p501v9;

import android.os.StrictMode;

/* JADX INFO: renamed from: v9.t */
/* JADX INFO: loaded from: classes.dex */
public final class C12014t {
    /* JADX INFO: renamed from: a */
    public static StrictMode.VmPolicy m46575a() {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (C12007m.m46564k()) {
            StrictMode.setVmPolicy(C12013s.m46574a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
        }
        return vmPolicy;
    }
}
