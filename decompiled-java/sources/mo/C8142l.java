package mo;

import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import p638kotlin.Metadata;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: mo.l */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m29992d2 = {BuildConfig.FLAVOR, "a", "()Z", "device_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8142l {
    /* JADX INFO: renamed from: a */
    public static final boolean m33097a() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = Build.BRAND;
        if (str7 == null || (str = Build.DEVICE) == null || (str2 = Build.FINGERPRINT) == null || (str3 = Build.HARDWARE) == null || (str4 = Build.MODEL) == null || (str5 = Build.MANUFACTURER) == null || (str6 = Build.PRODUCT) == null) {
            return true;
        }
        return (C7318x.m30637T(str7, "generic", false, 2, null) && C7318x.m30637T(str, "generic", false, 2, null)) || C7318x.m30637T(str2, "generic", false, 2, null) || C7318x.m30637T(str2, "unknown", false, 2, null) || StringsKt.m30482a0(str3, "goldfish", false, 2, null) || StringsKt.m30482a0(str3, "ranchu", false, 2, null) || StringsKt.m30482a0(str4, "google_sdk", false, 2, null) || StringsKt.m30482a0(str4, "Emulator", false, 2, null) || StringsKt.m30482a0(str4, "Android SDK built for x86", false, 2, null) || StringsKt.m30482a0(str5, "Genymotion", false, 2, null) || StringsKt.m30482a0(str6, "sdk_google", false, 2, null) || StringsKt.m30482a0(str6, "google_sdk", false, 2, null) || StringsKt.m30482a0(str6, "sdk", false, 2, null) || StringsKt.m30482a0(str6, "sdk_x86", false, 2, null) || StringsKt.m30482a0(str6, "sdk_gphone64_arm64", false, 2, null) || StringsKt.m30482a0(str6, "vbox86p", false, 2, null) || StringsKt.m30482a0(str6, "emulator", false, 2, null) || StringsKt.m30482a0(str6, "simulator", false, 2, null) || (new File("/storage/emulated/0/Android/data/com.android.ld.appstore/files").exists() || new File("/storage/emulated/0/Android/data/com.android.ld.appstore/cache").exists());
    }
}
