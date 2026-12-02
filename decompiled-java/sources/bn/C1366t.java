package bn;

import android.os.Build;
import com.github.luben.zstd.BuildConfig;

/* JADX INFO: renamed from: bn.t */
/* JADX INFO: loaded from: classes2.dex */
public class C1366t extends AbstractC1357k {

    /* JADX INFO: renamed from: bn.t$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5801a;

        static {
            int[] iArr = new int[EnumC1361o.values().length];
            f5801a = iArr;
            try {
                iArr[EnumC1361o.CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5801a[EnumC1361o.CONTACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5801a[EnumC1361o.RECORD_AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5801a[EnumC1361o.MODIFY_AUDIO_SETTINGS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5801a[EnumC1361o.WRITE_EXTERNAL_STORAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5801a[EnumC1361o.READ_EXTERNAL_STORAGE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5801a[EnumC1361o.POST_NOTIFICATIONS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: bn.t$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C1366t f5802a = new C1366t();
    }

    /* JADX INFO: renamed from: U */
    public static C1366t m7554U() {
        return b.f5802a;
    }

    @Override // bn.AbstractC1357k
    /* JADX INFO: renamed from: k */
    public String mo7510k(EnumC1361o enumC1361o) {
        switch (a.f5801a[enumC1361o.ordinal()]) {
            case 1:
                return "android.permission.CAMERA";
            case 2:
                return "android.permission.READ_CONTACTS";
            case 3:
                return "android.permission.RECORD_AUDIO";
            case 4:
                return "android.permission.MODIFY_AUDIO_SETTINGS";
            case 5:
                return "android.permission.WRITE_EXTERNAL_STORAGE";
            case 6:
                return "android.permission.READ_EXTERNAL_STORAGE";
            case 7:
                return Build.VERSION.SDK_INT >= 33 ? "android.permission.POST_NOTIFICATIONS" : BuildConfig.FLAVOR;
            default:
                return BuildConfig.FLAVOR;
        }
    }
}
