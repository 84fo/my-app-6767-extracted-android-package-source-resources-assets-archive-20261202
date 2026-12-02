package p105ei;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import bh.C1250b1;
import bh.C1267f2;
import bh.C1317w;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.model.C3126a;
import com.roblox.engine.jni.model.DeviceParams;
import com.roblox.engine.jni.model.DeviceStaticParams;
import com.roblox.engine.jni.model.PlatformParams;
import com.roblox.platform.util.DeviceUtils;
import java.util.Locale;
import p311nk.C8770c;
import p340ok.C9712h;
import p340ok.C9721q;
import p594yi.C13274b;
import uk.C11748c;

/* JADX INFO: renamed from: ei.p */
/* JADX INFO: loaded from: classes2.dex */
public class C4308p {

    /* JADX INFO: renamed from: a */
    public Context f17746a;

    public C4308p(Context context) {
        this.f17746a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C4288f.d m21193a(Context context) {
        return m21194b(context, null);
    }

    /* JADX INFO: renamed from: b */
    public static C4288f.d m21194b(Context context, Activity activity) {
        C4308p c4308p = new C4308p(context);
        C3126a c3126a = new C3126a(c4308p.m21198f());
        c3126a.f12690a = true;
        c3126a.f12691b = true;
        c3126a.f12692c = true;
        c3126a.f12693d = C1250b1.m6811r0();
        DeviceParams deviceParamsM21197d = c4308p.m21197d();
        C4288f.d dVar = new C4288f.d();
        dVar.f17662b = c3126a;
        dVar.f17663c = deviceParamsM21197d;
        dVar.f17664d = "rbxasset://places/Mobile.rbxl";
        dVar.f17665e = "LuaAppStarterScript";
        dVar.f17666f = C8770c.m36077c().m36086j();
        dVar.f17667g = C8770c.m36077c().m36090n();
        dVar.f17668h = C8770c.m36077c().m36087k();
        dVar.f17669i = C8770c.m36077c().m36080d();
        dVar.f17670j = C8770c.m36077c().m36085i();
        dVar.f17661a = activity;
        return dVar;
    }

    /* JADX INFO: renamed from: c */
    public static DeviceParams m21195c(Context context) {
        return new C4308p(context).m21197d();
    }

    /* JADX INFO: renamed from: e */
    public static DeviceStaticParams m21196e() {
        DeviceStaticParams deviceStaticParams = new DeviceStaticParams();
        int i10 = Build.VERSION.SDK_INT;
        deviceStaticParams.osVersion = Integer.toString(i10);
        deviceStaticParams.deviceName = C1317w.m6928b();
        deviceStaticParams.appVersion = C1250b1.m6785e1();
        deviceStaticParams.manufacturer = Build.MANUFACTURER;
        if (i10 >= 31) {
            deviceStaticParams.deviceSku = Build.SKU;
            deviceStaticParams.socModel = Build.SOC_MODEL;
        }
        deviceStaticParams.appBuildVariant = C9712h.m38927a();
        deviceStaticParams.cpu64Bit = Build.SUPPORTED_64_BIT_ABIS.length > 0;
        return deviceStaticParams;
    }

    /* JADX INFO: renamed from: d */
    public DeviceParams m21197d() {
        DeviceParams deviceParams = new DeviceParams();
        int i10 = Build.VERSION.SDK_INT;
        deviceParams.osVersion = Integer.toString(i10);
        deviceParams.deviceName = C1317w.m6928b();
        deviceParams.appVersion = C1250b1.m6785e1();
        Locale localeM50710e = C13274b.m50707f().m50710e();
        deviceParams.country = localeM50710e != null ? localeM50710e.getCountry() : BuildConfig.FLAVOR;
        deviceParams.manufacturer = Build.MANUFACTURER;
        deviceParams.deviceTotalMemoryMB = DeviceUtils.getDeviceTotalMegabytes(this.f17746a);
        Point screenSize = DeviceUtils.getScreenSize(this.f17746a);
        deviceParams.displayResolution = screenSize.x + "x" + screenSize.y;
        Point screenPhysicalSize = DeviceUtils.getScreenPhysicalSize(this.f17746a);
        deviceParams.displayPhysicalWidthPixels = screenPhysicalSize.x;
        deviceParams.displayPhysicalHeightPixels = screenPhysicalSize.y;
        deviceParams.networkType = C1267f2.m6847g(this.f17746a);
        C1267f2.m6842b(this.f17746a, deviceParams);
        C1267f2.m6843c(this.f17746a, deviceParams);
        deviceParams.isChrome = C1250b1.m6797k0();
        deviceParams.appBuildVariant = C9712h.m38927a();
        deviceParams.cpu64Bit = Build.SUPPORTED_64_BIT_ABIS.length > 0;
        if (i10 >= 31) {
            deviceParams.deviceSku = Build.SKU;
            deviceParams.socModel = Build.SOC_MODEL;
        }
        if (C1336h.m7066a().mo7258b2()) {
            deviceParams.testDeviceName = C1317w.m6929c(this.f17746a);
        }
        return deviceParams;
    }

    /* JADX INFO: renamed from: f */
    public PlatformParams m21198f() {
        String strM45483r = C11748c.m45475p().m45483r();
        C9721q.m38942b("DataModelParamsCreator", "getPlatformParams: assetFolderPath = " + strM45483r);
        PlatformParams platformParams = new PlatformParams();
        platformParams.assetFolderPath = strM45483r;
        platformParams.isTouchDevice = this.f17746a.getPackageManager().hasSystemFeature("android.hardware.touchscreen");
        platformParams.isMouseDevice = this.f17746a.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        platformParams.isKeyboardDevice = this.f17746a.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        platformParams.dpiScale = DeviceUtils.getScreenDensity(this.f17746a);
        Point screenPhysicalSizeInMillimeters = DeviceUtils.getScreenPhysicalSizeInMillimeters(this.f17746a);
        platformParams.viewportWidthMm = screenPhysicalSizeInMillimeters.x;
        platformParams.viewportHeightMm = screenPhysicalSizeInMillimeters.y;
        return platformParams;
    }
}
