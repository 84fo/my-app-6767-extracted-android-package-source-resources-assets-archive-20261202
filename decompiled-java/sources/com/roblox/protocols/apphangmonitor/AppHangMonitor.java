package com.roblox.protocols.apphangmonitor;

/* JADX INFO: loaded from: classes2.dex */
public class AppHangMonitor {

    /* JADX INFO: renamed from: a */
    public long f12706a = createAppHangMonitor();

    private native long createAppHangMonitor();

    private native void nativePause(long j10);

    private native void nativeResume(long j10);

    private native void nativeStartMonitoring(long j10);

    /* JADX INFO: renamed from: a */
    public void m16328a() {
        long j10 = this.f12706a;
        if (j10 != 0) {
            nativePause(j10);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m16329b() {
        long j10 = this.f12706a;
        if (j10 != 0) {
            nativeResume(j10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m16330c() {
        long j10 = this.f12706a;
        if (j10 != 0) {
            nativeStartMonitoring(j10);
        }
    }
}
