package p137fq;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fq.x1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lfq/n0;", BuildConfig.FLAVOR, "c", "(Lfq/n0;)Ljava/lang/String;", "Lfq/s1;", "b", "(Lfq/s1;)Ljava/lang/String;", "Lfq/z;", "a", "(Lfq/n0;)Lfq/z;", "permissions_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5412x1 {

    /* JADX INFO: renamed from: fq.x1$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21266a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f21267b;

        static {
            int[] iArr = new int[EnumC5381n0.values().length];
            try {
                iArr[EnumC5381n0.Camera.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5381n0.RecordAudio.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5381n0.RoughLocation.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC5381n0.PreciseLocation.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21266a = iArr;
            int[] iArr2 = new int[EnumC5397s1.values().length];
            try {
                iArr2[EnumC5397s1.PermissionGranted.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC5397s1.PermissionRejected.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC5397s1.SettingsLaunched.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f21267b = iArr2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final EnumC5416z m24781a(@NotNull EnumC5381n0 enumC5381n0) {
        Intrinsics.checkNotNullParameter(enumC5381n0, "<this>");
        int i10 = a.f21266a[enumC5381n0.ordinal()];
        if (i10 == 1) {
            return EnumC5416z.Camera;
        }
        if (i10 == 2) {
            return EnumC5416z.RecordAudio;
        }
        if (i10 == 3) {
            return EnumC5416z.RoughLocation;
        }
        if (i10 == 4) {
            return EnumC5416z.PreciseLocation;
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final String m24782b(@NotNull EnumC5397s1 enumC5397s1) {
        Intrinsics.checkNotNullParameter(enumC5397s1, "<this>");
        int i10 = a.f21267b[enumC5397s1.ordinal()];
        if (i10 == 1) {
            return "granted";
        }
        if (i10 == 2) {
            return "denied";
        }
        if (i10 == 3) {
            return "settings_opened";
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final String m24783c(@NotNull EnumC5381n0 enumC5381n0) {
        Intrinsics.checkNotNullParameter(enumC5381n0, "<this>");
        int i10 = a.f21266a[enumC5381n0.ordinal()];
        if (i10 == 1) {
            return "android.permission.CAMERA";
        }
        if (i10 == 2) {
            return "android.permission.RECORD_AUDIO";
        }
        if (i10 == 3) {
            return "android.permission.ACCESS_COARSE_LOCATION";
        }
        if (i10 == 4) {
            return "android.permission.ACCESS_FINE_LOCATION";
        }
        throw new C13944l();
    }
}
