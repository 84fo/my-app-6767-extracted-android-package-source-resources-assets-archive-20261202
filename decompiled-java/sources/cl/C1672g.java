package cl;

import android.content.Context;
import android.os.Build;
import com.roblox.platform.util.DeviceUtils;
import mv.C8393d0;
import p079dl.C3866c;
import p079dl.C3874k;
import p079dl.InterfaceC3864a;
import p079dl.InterfaceC3869f;

/* JADX INFO: renamed from: cl.g */
/* JADX INFO: loaded from: classes2.dex */
public class C1672g {

    /* JADX INFO: renamed from: a */
    public static String f7214a;

    /* JADX INFO: renamed from: b */
    public static C1667b f7215b;

    /* JADX INFO: renamed from: c */
    public static C8393d0 f7216c;

    /* JADX INFO: renamed from: d */
    public static InterfaceC3869f f7217d;

    /* JADX INFO: renamed from: e */
    public static InterfaceC1671f f7218e = new C1666a();

    /* JADX INFO: renamed from: f */
    public static InterfaceC1669d f7219f;

    /* JADX INFO: renamed from: a */
    public static String m9082a(Context context, String str, String str2, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        return new C1674i().m9106n(DeviceUtils.getDeviceTotalMegabytes(context)).m9108p(DeviceUtils.getScreenSize(context)).m9099g(DeviceUtils.getScreenDpi(context)).m9098f(DeviceUtils.getScreenDpSize(context)).m9096d(DeviceUtils.getDeviceName(z10)).m9093a(Build.VERSION.RELEASE).m9110r(str2).m9109q(str).m9097e(str3).m9094b(str4).m9105m(z10).m9102j(z11).m9101i(z12).m9104l(z13).m9103k(false).m9095c();
    }

    /* JADX INFO: renamed from: b */
    public static C8393d0 m9083b() {
        if (f7216c == null) {
            synchronized (C1672g.class) {
                try {
                    if (f7216c == null) {
                        if (f7217d == null) {
                            f7217d = new C3866c();
                        }
                        f7216c = f7217d.mo19752a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f7216c;
    }

    /* JADX INFO: renamed from: c */
    public static C1667b m9084c() {
        return f7215b;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC1669d m9085d() {
        if (f7219f == null) {
            synchronized (C1672g.class) {
                try {
                    if (f7219f == null) {
                        f7219f = f7218e.mo9071a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f7219f;
    }

    /* JADX INFO: renamed from: e */
    public static String m9086e() {
        return f7214a;
    }

    /* JADX INFO: renamed from: f */
    public static void m9087f(InterfaceC3864a interfaceC3864a) {
        C3874k.m19817b(interfaceC3864a);
    }

    /* JADX INFO: renamed from: g */
    public static void m9088g(C1667b c1667b) {
        f7215b = c1667b;
    }

    /* JADX INFO: renamed from: h */
    public static void m9089h(InterfaceC3869f interfaceC3869f) {
        f7217d = interfaceC3869f;
    }

    /* JADX INFO: renamed from: i */
    public static void m9090i(InterfaceC1671f interfaceC1671f) {
        f7218e = interfaceC1671f;
        synchronized (C1672g.class) {
            f7219f = null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m9091j(String str) {
        f7214a = str;
    }
}
