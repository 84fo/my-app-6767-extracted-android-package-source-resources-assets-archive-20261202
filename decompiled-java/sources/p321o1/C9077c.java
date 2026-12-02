package p321o1;

import android.util.Size;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p118f1.C4842x;
import p283m1.InterfaceC7845r1;
import p297n0.InterfaceC8442a2;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8576z1;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7218o;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o1.c */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0004\u0018\u0000 ,2\u00020\u0001:\u0001\u000eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#Jm\u0010,\u001a\u00020\u00152\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u000b2\b\b\u0002\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010-JK\u00101\u001a\u00020 2\b\b\u0002\u0010$\u001a\u00020\u000b2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010.\u001a\u00020\u000b2\b\b\u0002\u0010/\u001a\u00020\u000b2\b\b\u0002\u00100\u001a\u00020\u000b2\b\b\u0002\u0010(\u001a\u00020\u000bH\u0002¢\u0006\u0004\b1\u00102J\u0013\u00103\u001a\u00020\u000b*\u00020\u0005H\u0002¢\u0006\u0004\b3\u00104J#\u00106\u001a\u0004\u0018\u000105*\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b6\u00107R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010:R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R=\u0010C\u001a$\u0012\f\u0012\n ?*\u0004\u0018\u00010>0> ?*\u0010\u0012\f\u0012\n ?*\u0004\u0018\u00010>0>0\u00040=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010@\u001a\u0004\bA\u0010BR\"\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00100D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006H"}, m29992d2 = {"Lo1/c;", "Ln0/z1;", "Ln0/o0;", "cameraInfo", BuildConfig.FLAVOR, "Lf1/x;", "targetQualities", "Lm1/r1$a;", "videoEncoderInfoFinder", "<init>", "(Ln0/o0;Ljava/util/List;Lm1/r1$a;)V", BuildConfig.FLAVOR, "quality", BuildConfig.FLAVOR, "a", "(I)Z", "Ln0/a2;", "b", "(I)Ln0/a2;", "m", "k", "Ln0/a2$c;", "l", "(I)Ln0/a2$c;", "width", "height", "bitrate", "p", "(III)Ln0/a2$c;", "defaultDurationSeconds", "recommendedFileFormat", "videoProfile", "Ln0/a2$a;", "audioProfile", "f", "(IILn0/a2$c;Ln0/a2$a;)Ln0/a2;", "codec", BuildConfig.FLAVOR, "mimeType", "frameRate", "profile", "bitDepth", "chromaSubsampling", "hdrFormat", "h", "(ILjava/lang/String;IIIIIIII)Ln0/a2$c;", "bitRate", "sampleRate", "channels", "d", "(ILjava/lang/String;IIII)Ln0/a2$a;", "o", "(Lf1/x;)I", "Lf1/x$b;", "j", "(Ljava/util/List;I)Lf1/x$b;", "c", "Ln0/o0;", "Ljava/util/List;", "e", "Lm1/r1$a;", BuildConfig.FLAVOR, "Landroid/util/Size;", "kotlin.jvm.PlatformType", "Lzt/h;", "n", "()Ljava/util/List;", "supportedSizes", BuildConfig.FLAVOR, "g", "Ljava/util/Map;", "encoderProfilesMap", "camera-video_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C9077c implements InterfaceC8576z1 {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8520o0 cameraInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<C4842x> targetQualities;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7845r1.a videoEncoderInfoFinder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h supportedSizes;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, InterfaceC8442a2> encoderProfilesMap;

    /* JADX WARN: Multi-variable type inference failed */
    public C9077c(@NotNull InterfaceC8520o0 cameraInfo, @NotNull List<? extends C4842x> targetQualities, @NotNull InterfaceC7845r1.a videoEncoderInfoFinder) {
        Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
        Intrinsics.checkNotNullParameter(targetQualities, "targetQualities");
        Intrinsics.checkNotNullParameter(videoEncoderInfoFinder, "videoEncoderInfoFinder");
        this.cameraInfo = cameraInfo;
        this.targetQualities = targetQualities;
        this.videoEncoderInfoFinder = videoEncoderInfoFinder;
        this.supportedSizes = C13941i.m52686a(new Function0() { // from class: o1.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9077c.m37105q(this.f34550a);
            }
        });
        this.encoderProfilesMap = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ InterfaceC8442a2.a m37102e(C9077c c9077c, int i10, String str, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = 3;
        }
        if ((i15 & 2) != 0) {
            str = "audio/mp4a-latm";
        }
        if ((i15 & 4) != 0) {
            i11 = 96000;
        }
        if ((i15 & 8) != 0) {
            i12 = 44100;
        }
        if ((i15 & 16) != 0) {
            i13 = 1;
        }
        if ((i15 & 32) != 0) {
            i14 = 2;
        }
        int i16 = i13;
        int i17 = i14;
        return c9077c.m37106d(i10, str, i11, i12, i16, i17);
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ InterfaceC8442a2 m37103g(C9077c c9077c, int i10, int i11, InterfaceC8442a2.c cVar, InterfaceC8442a2.a aVar, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 60;
        }
        if ((i12 & 2) != 0) {
            i11 = 2;
        }
        return c9077c.m37107f(i10, i11, cVar, aVar);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ InterfaceC8442a2.c m37104i(C9077c c9077c, int i10, String str, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, Object obj) {
        if ((i19 & 1) != 0) {
            i10 = 2;
        }
        if ((i19 & 2) != 0) {
            str = "video/avc";
        }
        if ((i19 & 32) != 0) {
            i14 = 30;
        }
        if ((i19 & 64) != 0) {
            i15 = -1;
        }
        if ((i19 & Barcode.FORMAT_ITF) != 0) {
            i16 = 8;
        }
        if ((i19 & Barcode.FORMAT_QR_CODE) != 0) {
            i17 = 0;
        }
        return c9077c.m37108h(i10, str, i11, i12, i13, i14, i15, i16, i17, (i19 & Barcode.FORMAT_UPC_A) != 0 ? 0 : i18);
    }

    /* JADX INFO: renamed from: q */
    public static final List m37105q(C9077c c9077c) {
        return c9077c.cameraInfo.mo34764m(34);
    }

    @Override // p297n0.InterfaceC8576z1
    /* JADX INFO: renamed from: a */
    public boolean mo26583a(int quality) {
        return m37112m(quality) != null;
    }

    @Override // p297n0.InterfaceC8576z1
    @Nullable
    /* JADX INFO: renamed from: b */
    public InterfaceC8442a2 mo26584b(int quality) {
        return m37112m(quality);
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC8442a2.a m37106d(int codec, String mimeType, int bitRate, int sampleRate, int channels, int profile) {
        InterfaceC8442a2.a aVarM34693a = InterfaceC8442a2.a.m34693a(codec, mimeType, bitRate, sampleRate, channels, profile);
        Intrinsics.checkNotNullExpressionValue(aVarM34693a, "create(...)");
        return aVarM34693a;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC8442a2 m37107f(int defaultDurationSeconds, int recommendedFileFormat, InterfaceC8442a2.c videoProfile, InterfaceC8442a2.a audioProfile) {
        InterfaceC8442a2.b bVarM34700h = InterfaceC8442a2.b.m34700h(defaultDurationSeconds, recommendedFileFormat, C7218o.m30201d(audioProfile), C7218o.m30201d(videoProfile));
        Intrinsics.checkNotNullExpressionValue(bVarM34700h, "create(...)");
        return bVarM34700h;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC8442a2.c m37108h(int codec, String mimeType, int width, int height, int bitrate, int frameRate, int profile, int bitDepth, int chromaSubsampling, int hdrFormat) {
        InterfaceC8442a2.c cVarM34701a = InterfaceC8442a2.c.m34701a(codec, mimeType, bitrate, frameRate, width, height, profile, bitDepth, chromaSubsampling, hdrFormat);
        Intrinsics.checkNotNullExpressionValue(cVarM34701a, "create(...)");
        return cVarM34701a;
    }

    /* JADX INFO: renamed from: j */
    public final C4842x.b m37109j(List<? extends C4842x> list, int i10) {
        Object next;
        C4842x c4842x;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            c4842x = (C4842x) next;
            Intrinsics.m30302d(c4842x, "null cannot be cast to non-null type androidx.camera.video.Quality.ConstantQuality");
        } while (((C4842x.b) c4842x).m22994e(1) != i10);
        if (next instanceof C4842x.b) {
            return (C4842x.b) next;
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC8442a2 m37110k(int quality) {
        InterfaceC8442a2.c cVarM37111l = m37111l(quality);
        if (cVarM37111l == null) {
            return null;
        }
        return m37103g(this, 0, 0, cVarM37111l, m37102e(this, 0, null, 0, 0, 0, 0, 63, null), 3, null);
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC8442a2.c m37111l(int quality) {
        InterfaceC8442a2.c cVarM37115p;
        C4842x.b bVarM37109j = m37109j(this.targetQualities, quality);
        if (bVarM37109j == null) {
            return null;
        }
        for (Size size : bVarM37109j.mo22724f()) {
            if (m37113n().contains(size) && (cVarM37115p = m37115p(size.getWidth(), size.getHeight(), m37114o(bVarM37109j))) != null) {
                return cVarM37115p;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC8442a2 m37112m(int quality) {
        if (this.encoderProfilesMap.containsKey(Integer.valueOf(quality))) {
            return this.encoderProfilesMap.get(Integer.valueOf(quality));
        }
        InterfaceC8442a2 interfaceC8442a2M37110k = m37110k(quality);
        this.encoderProfilesMap.put(Integer.valueOf(quality), interfaceC8442a2M37110k);
        return interfaceC8442a2M37110k;
    }

    /* JADX INFO: renamed from: n */
    public final List<Size> m37113n() {
        return (List) this.supportedSizes.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final int m37114o(C4842x c4842x) {
        if (Intrinsics.m30301c(c4842x, C4842x.f19462d)) {
            return 40000000;
        }
        if (Intrinsics.m30301c(c4842x, C4842x.f19461c)) {
            return 10000000;
        }
        if (Intrinsics.m30301c(c4842x, C4842x.f19460b)) {
            return 4000000;
        }
        if (Intrinsics.m30301c(c4842x, C4842x.f19459a)) {
            return 2000000;
        }
        throw new IllegalArgumentException("Undefined bitrate for quality: " + c4842x);
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC8442a2.c m37115p(int width, int height, int bitrate) {
        InterfaceC8442a2.c cVarM37104i = m37104i(this, 0, null, width, height, bitrate, 0, 0, 0, 0, 0, 995, null);
        InterfaceC7845r1 interfaceC7845r1Mo32300a = this.videoEncoderInfoFinder.mo32300a(cVarM37104i.mo34709i());
        if (interfaceC7845r1Mo32300a == null || !interfaceC7845r1Mo32300a.m32299e(width, height)) {
            return null;
        }
        Integer num = (Integer) interfaceC7845r1Mo32300a.mo32293g().clamp(Integer.valueOf(bitrate));
        if (num != null && num.intValue() == bitrate) {
            return cVarM37104i;
        }
        Intrinsics.checkNotNull(num);
        return m37104i(this, 0, null, width, height, num.intValue(), 0, 0, 0, 0, 0, 995, null);
    }
}
