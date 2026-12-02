package p607z;

import androidx.camera.camera2.internal.compat.quirk.PreviewUnderExposureQuirk;
import p036c0.C1434e;
import p297n0.InterfaceC8498j4;

/* JADX INFO: renamed from: z.t5 */
/* JADX INFO: loaded from: classes.dex */
public class C13589t5 {

    /* JADX INFO: renamed from: z.t5$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f49508a;

        static {
            int[] iArr = new int[InterfaceC8498j4.b.values().length];
            f49508a = iArr;
            try {
                iArr[InterfaceC8498j4.b.IMAGE_CAPTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f49508a[InterfaceC8498j4.b.VIDEO_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f49508a[InterfaceC8498j4.b.STREAM_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f49508a[InterfaceC8498j4.b.PREVIEW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f49508a[InterfaceC8498j4.b.IMAGE_ANALYSIS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m51627a(InterfaceC8498j4.b bVar, int i10) {
        int i11 = a.f49508a[bVar.ordinal()];
        if (i11 != 1) {
            return (i11 == 2 && C1434e.m7711b(PreviewUnderExposureQuirk.class) == null) ? 3 : 1;
        }
        return i10 == 2 ? 5 : 2;
    }

    /* JADX INFO: renamed from: b */
    public static int m51628b(InterfaceC8498j4.b bVar, int i10) {
        int i11 = a.f49508a[bVar.ordinal()];
        if (i11 != 1) {
            return (i11 == 2 && C1434e.m7711b(PreviewUnderExposureQuirk.class) == null) ? 3 : 1;
        }
        return i10 == 2 ? 5 : 1;
    }
}
