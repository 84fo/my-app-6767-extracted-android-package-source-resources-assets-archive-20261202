package androidx.camera.core;

import android.graphics.Bitmap;
import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0298d;
import java.nio.ByteBuffer;
import java.util.Locale;
import p144g0.C5520i2;
import p144g0.C5555r1;
import p297n0.InterfaceC8496j2;
import p447t0.C11161a;
import p549x2.C12778g;

/* JADX INFO: loaded from: classes.dex */
public final class ImageProcessingUtil {

    /* JADX INFO: renamed from: a */
    public static int f1459a;

    /* JADX INFO: renamed from: androidx.camera.core.ImageProcessingUtil$a */
    public static class C0292a extends AbstractC0296b {

        /* JADX INFO: renamed from: d */
        public final InterfaceC0298d.a[] f1460d;

        /* JADX INFO: renamed from: e */
        public final int f1461e;

        /* JADX INFO: renamed from: f */
        public final int f1462f;

        /* JADX INFO: renamed from: androidx.camera.core.ImageProcessingUtil$a$a */
        public class a implements InterfaceC0298d.a {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f1463a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ ByteBuffer f1464b;

            public a(int i10, ByteBuffer byteBuffer) {
                this.f1463a = i10;
                this.f1464b = byteBuffer;
            }

            @Override // androidx.camera.core.InterfaceC0298d.a
            /* JADX INFO: renamed from: l */
            public ByteBuffer mo1434l() {
                return this.f1464b;
            }

            @Override // androidx.camera.core.InterfaceC0298d.a
            /* JADX INFO: renamed from: m */
            public int mo1435m() {
                return this.f1463a;
            }

            @Override // androidx.camera.core.InterfaceC0298d.a
            /* JADX INFO: renamed from: n */
            public int mo1436n() {
                return 1;
            }
        }

        public C0292a(InterfaceC0298d interfaceC0298d, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11, int i12) {
            super(interfaceC0298d);
            this.f1460d = m1433c(byteBuffer, byteBuffer2, byteBuffer3, i10);
            this.f1461e = i10;
            this.f1462f = i11;
        }

        @Override // androidx.camera.core.AbstractC0296b, androidx.camera.core.InterfaceC0298d
        /* JADX INFO: renamed from: H1 */
        public InterfaceC0298d.a[] mo1432H1() {
            return this.f1460d;
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC0298d.a[] m1433c(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
            return new InterfaceC0298d.a[]{new a(i10, byteBuffer), new C0293b(byteBuffer2, i10), new C0293b(byteBuffer3, i10)};
        }

        @Override // androidx.camera.core.AbstractC0296b, androidx.camera.core.InterfaceC0298d
        public int getHeight() {
            return this.f1462f;
        }

        @Override // androidx.camera.core.AbstractC0296b, androidx.camera.core.InterfaceC0298d
        public int getWidth() {
            return this.f1461e;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageProcessingUtil$b */
    public static class C0293b implements InterfaceC0298d.a {

        /* JADX INFO: renamed from: a */
        public final ByteBuffer f1466a;

        /* JADX INFO: renamed from: b */
        public final int f1467b;

        public C0293b(ByteBuffer byteBuffer, int i10) {
            this.f1466a = byteBuffer;
            this.f1467b = i10;
        }

        @Override // androidx.camera.core.InterfaceC0298d.a
        /* JADX INFO: renamed from: l */
        public ByteBuffer mo1434l() {
            return this.f1466a;
        }

        @Override // androidx.camera.core.InterfaceC0298d.a
        /* JADX INFO: renamed from: m */
        public int mo1435m() {
            return this.f1467b;
        }

        @Override // androidx.camera.core.InterfaceC0298d.a
        /* JADX INFO: renamed from: n */
        public int mo1436n() {
            return 2;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.ImageProcessingUtil$c */
    public enum EnumC0294c {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m1415a(InterfaceC0298d interfaceC0298d, InterfaceC0298d interfaceC0298d2, InterfaceC0298d interfaceC0298d3) {
        if (interfaceC0298d == null || interfaceC0298d2 == null) {
            return;
        }
        interfaceC0298d2.close();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m1416b(InterfaceC0298d interfaceC0298d, InterfaceC0298d interfaceC0298d2, InterfaceC0298d interfaceC0298d3) {
        if (interfaceC0298d == null || interfaceC0298d2 == null) {
            return;
        }
        interfaceC0298d2.close();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m1417c(InterfaceC0298d interfaceC0298d) {
        if (!m1427m(interfaceC0298d)) {
            C5555r1.m25291c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return false;
        }
        if (m1418d(interfaceC0298d) != EnumC0294c.ERROR_CONVERSION) {
            return true;
        }
        C5555r1.m25291c("ImageProcessingUtil", "One pixel shift for YUV failure");
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static EnumC0294c m1418d(InterfaceC0298d interfaceC0298d) {
        int width = interfaceC0298d.getWidth();
        int height = interfaceC0298d.getHeight();
        int iMo1435m = interfaceC0298d.mo1432H1()[0].mo1435m();
        int iMo1435m2 = interfaceC0298d.mo1432H1()[1].mo1435m();
        int iMo1435m3 = interfaceC0298d.mo1432H1()[2].mo1435m();
        int iMo1436n = interfaceC0298d.mo1432H1()[0].mo1436n();
        int iMo1436n2 = interfaceC0298d.mo1432H1()[1].mo1436n();
        return nativeShiftPixel(interfaceC0298d.mo1432H1()[0].mo1434l(), iMo1435m, interfaceC0298d.mo1432H1()[1].mo1434l(), iMo1435m2, interfaceC0298d.mo1432H1()[2].mo1434l(), iMo1435m3, iMo1436n, iMo1436n2, width, height, iMo1436n, iMo1436n2, iMo1436n2) != 0 ? EnumC0294c.ERROR_CONVERSION : EnumC0294c.SUCCESS;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC0298d m1419e(InterfaceC8496j2 interfaceC8496j2, byte[] bArr) {
        C12778g.m48581a(interfaceC8496j2.mo1455c() == 256);
        C12778g.m48587g(bArr);
        Surface surface = interfaceC8496j2.getSurface();
        C12778g.m48587g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) != 0) {
            C5555r1.m25291c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
            return null;
        }
        InterfaceC0298d interfaceC0298dMo1454b = interfaceC8496j2.mo1454b();
        if (interfaceC0298dMo1454b == null) {
            C5555r1.m25291c("ImageProcessingUtil", "Failed to get acquire JPEG image.");
        }
        return interfaceC0298dMo1454b;
    }

    /* JADX INFO: renamed from: f */
    public static Bitmap m1420f(InterfaceC0298d interfaceC0298d) {
        if (interfaceC0298d.getFormat() != 35) {
            throw new IllegalArgumentException("Input image format must be YUV_420_888");
        }
        int width = interfaceC0298d.getWidth();
        int height = interfaceC0298d.getHeight();
        int iMo1435m = interfaceC0298d.mo1432H1()[0].mo1435m();
        int iMo1435m2 = interfaceC0298d.mo1432H1()[1].mo1435m();
        int iMo1435m3 = interfaceC0298d.mo1432H1()[2].mo1435m();
        int iMo1436n = interfaceC0298d.mo1432H1()[0].mo1436n();
        int iMo1436n2 = interfaceC0298d.mo1432H1()[1].mo1436n();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(interfaceC0298d.getWidth(), interfaceC0298d.getHeight(), Bitmap.Config.ARGB_8888);
        if (nativeConvertAndroid420ToBitmap(interfaceC0298d.mo1432H1()[0].mo1434l(), iMo1435m, interfaceC0298d.mo1432H1()[1].mo1434l(), iMo1435m2, interfaceC0298d.mo1432H1()[2].mo1434l(), iMo1435m3, iMo1436n, iMo1436n2, bitmapCreateBitmap, bitmapCreateBitmap.getRowBytes(), width, height) == 0) {
            return bitmapCreateBitmap;
        }
        throw new UnsupportedOperationException("YUV to RGB conversion failed");
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC0298d m1421g(final InterfaceC0298d interfaceC0298d, InterfaceC8496j2 interfaceC8496j2, ByteBuffer byteBuffer, int i10, boolean z10) {
        if (!m1427m(interfaceC0298d)) {
            C5555r1.m25291c("ImageProcessingUtil", "Unsupported format for YUV to RGB");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!m1426l(i10)) {
            C5555r1.m25291c("ImageProcessingUtil", "Unsupported rotation degrees for rotate RGB");
            return null;
        }
        if (m1422h(interfaceC0298d, interfaceC8496j2.getSurface(), byteBuffer, i10, z10) == EnumC0294c.ERROR_CONVERSION) {
            C5555r1.m25291c("ImageProcessingUtil", "YUV to RGB conversion failure");
            return null;
        }
        if (Log.isLoggable("MH", 3)) {
            C5555r1.m25289a("ImageProcessingUtil", String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(f1459a)));
            f1459a++;
        }
        final InterfaceC0298d interfaceC0298dMo1454b = interfaceC8496j2.mo1454b();
        if (interfaceC0298dMo1454b == null) {
            C5555r1.m25291c("ImageProcessingUtil", "YUV to RGB acquireLatestImage failure");
            return null;
        }
        C5520i2 c5520i2 = new C5520i2(interfaceC0298dMo1454b);
        c5520i2.m1441a(new AbstractC0296b.a() { // from class: g0.j1
            @Override // androidx.camera.core.AbstractC0296b.a
            /* JADX INFO: renamed from: a */
            public final void mo1443a(InterfaceC0298d interfaceC0298d2) {
                ImageProcessingUtil.m1416b(interfaceC0298dMo1454b, interfaceC0298d, interfaceC0298d2);
            }
        });
        return c5520i2;
    }

    /* JADX INFO: renamed from: h */
    public static EnumC0294c m1422h(InterfaceC0298d interfaceC0298d, Surface surface, ByteBuffer byteBuffer, int i10, boolean z10) {
        int width = interfaceC0298d.getWidth();
        int height = interfaceC0298d.getHeight();
        int iMo1435m = interfaceC0298d.mo1432H1()[0].mo1435m();
        int iMo1435m2 = interfaceC0298d.mo1432H1()[1].mo1435m();
        int iMo1435m3 = interfaceC0298d.mo1432H1()[2].mo1435m();
        int iMo1436n = interfaceC0298d.mo1432H1()[0].mo1436n();
        int iMo1436n2 = interfaceC0298d.mo1432H1()[1].mo1436n();
        return nativeConvertAndroid420ToABGR(interfaceC0298d.mo1432H1()[0].mo1434l(), iMo1435m, interfaceC0298d.mo1432H1()[1].mo1434l(), iMo1435m2, interfaceC0298d.mo1432H1()[2].mo1434l(), iMo1435m3, iMo1436n, iMo1436n2, surface, byteBuffer, width, height, z10 ? iMo1436n : 0, z10 ? iMo1436n2 : 0, z10 ? iMo1436n2 : 0, i10) != 0 ? EnumC0294c.ERROR_CONVERSION : EnumC0294c.SUCCESS;
    }

    /* JADX INFO: renamed from: i */
    public static void m1423i(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, bitmap.getRowBytes(), i10, bitmap.getWidth(), bitmap.getHeight(), false);
    }

    /* JADX INFO: renamed from: j */
    public static void m1424j(Bitmap bitmap, ByteBuffer byteBuffer, int i10) {
        nativeCopyBetweenByteBufferAndBitmap(bitmap, byteBuffer, i10, bitmap.getRowBytes(), bitmap.getWidth(), bitmap.getHeight(), true);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m1425k(InterfaceC0298d interfaceC0298d) {
        return interfaceC0298d.mo1432H1().length == 3 && interfaceC0298d.mo1432H1()[1].mo1436n() == 2 && nativeGetYUVImageVUOff(interfaceC0298d.mo1432H1()[2].mo1434l(), interfaceC0298d.mo1432H1()[1].mo1434l()) == -1;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m1426l(int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m1427m(InterfaceC0298d interfaceC0298d) {
        return interfaceC0298d.getFormat() == 35 && interfaceC0298d.mo1432H1().length == 3;
    }

    /* JADX INFO: renamed from: n */
    public static InterfaceC0298d m1428n(InterfaceC0298d interfaceC0298d, InterfaceC8496j2 interfaceC8496j2, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        final InterfaceC0298d interfaceC0298d2;
        EnumC0294c enumC0294cM1430p;
        if (!m1427m(interfaceC0298d)) {
            C5555r1.m25291c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!m1426l(i10)) {
            C5555r1.m25291c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        EnumC0294c enumC0294c = EnumC0294c.ERROR_CONVERSION;
        if (i10 > 0) {
            interfaceC0298d2 = interfaceC0298d;
            enumC0294cM1430p = m1430p(interfaceC0298d2, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10);
        } else {
            interfaceC0298d2 = interfaceC0298d;
            enumC0294cM1430p = enumC0294c;
        }
        if (enumC0294cM1430p == enumC0294c) {
            C5555r1.m25291c("ImageProcessingUtil", "rotate YUV failure");
            return null;
        }
        final InterfaceC0298d interfaceC0298dMo1454b = interfaceC8496j2.mo1454b();
        if (interfaceC0298dMo1454b == null) {
            C5555r1.m25291c("ImageProcessingUtil", "YUV rotation acquireLatestImage failure");
            return null;
        }
        C5520i2 c5520i2 = new C5520i2(interfaceC0298dMo1454b);
        c5520i2.m1441a(new AbstractC0296b.a() { // from class: g0.k1
            @Override // androidx.camera.core.AbstractC0296b.a
            /* JADX INFO: renamed from: a */
            public final void mo1443a(InterfaceC0298d interfaceC0298d3) {
                ImageProcessingUtil.m1415a(interfaceC0298dMo1454b, interfaceC0298d2, interfaceC0298d3);
            }
        });
        return c5520i2;
    }

    private static native int nativeConvertAndroid420ToABGR(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Surface surface, ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeConvertAndroid420ToBitmap(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, Bitmap bitmap, int i15, int i16, int i17);

    private static native int nativeCopyBetweenByteBufferAndBitmap(Bitmap bitmap, ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, boolean z10);

    public static native int nativeGetYUVImageVUOff(ByteBuffer byteBuffer, ByteBuffer byteBuffer2);

    public static native ByteBuffer nativeNewDirectByteBuffer(ByteBuffer byteBuffer, int i10, int i11);

    private static native int nativeRotateYUV(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, ByteBuffer byteBuffer4, int i14, int i15, ByteBuffer byteBuffer5, int i16, int i17, ByteBuffer byteBuffer6, int i18, int i19, ByteBuffer byteBuffer7, ByteBuffer byteBuffer8, ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(byte[] bArr, Surface surface);

    /* JADX INFO: renamed from: o */
    public static InterfaceC0298d m1429o(InterfaceC0298d interfaceC0298d, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, ByteBuffer byteBuffer4, ByteBuffer byteBuffer5, int i10) {
        if (!m1427m(interfaceC0298d)) {
            C5555r1.m25291c("ImageProcessingUtil", "Unsupported format for rotate YUV");
            return null;
        }
        if (!m1426l(i10)) {
            C5555r1.m25291c("ImageProcessingUtil", "Unsupported rotation degrees for rotate YUV");
            return null;
        }
        if (i10 == 0 && m1425k(interfaceC0298d)) {
            return null;
        }
        int i11 = i10 % 180;
        int width = i11 == 0 ? interfaceC0298d.getWidth() : interfaceC0298d.getHeight();
        int height = i11 == 0 ? interfaceC0298d.getHeight() : interfaceC0298d.getWidth();
        ByteBuffer byteBufferNativeNewDirectByteBuffer = nativeNewDirectByteBuffer(byteBuffer5, 1, byteBuffer5.capacity());
        int i12 = height;
        if (nativeRotateYUV(interfaceC0298d.mo1432H1()[0].mo1434l(), interfaceC0298d.mo1432H1()[0].mo1435m(), interfaceC0298d.mo1432H1()[1].mo1434l(), interfaceC0298d.mo1432H1()[1].mo1435m(), interfaceC0298d.mo1432H1()[2].mo1434l(), interfaceC0298d.mo1432H1()[2].mo1435m(), interfaceC0298d.mo1432H1()[2].mo1436n(), byteBuffer4, width, 1, byteBufferNativeNewDirectByteBuffer, width, 2, byteBuffer5, width, 2, byteBuffer, byteBuffer2, byteBuffer3, interfaceC0298d.getWidth(), interfaceC0298d.getHeight(), i10) == 0) {
            return new C5520i2(new C0292a(interfaceC0298d, byteBuffer4, byteBufferNativeNewDirectByteBuffer, byteBuffer5, width, i12, i10));
        }
        C5555r1.m25291c("ImageProcessingUtil", "rotate YUV failure");
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static EnumC0294c m1430p(InterfaceC0298d interfaceC0298d, ImageWriter imageWriter, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        int width = interfaceC0298d.getWidth();
        int height = interfaceC0298d.getHeight();
        int iMo1435m = interfaceC0298d.mo1432H1()[0].mo1435m();
        int iMo1435m2 = interfaceC0298d.mo1432H1()[1].mo1435m();
        int iMo1435m3 = interfaceC0298d.mo1432H1()[2].mo1435m();
        int iMo1436n = interfaceC0298d.mo1432H1()[1].mo1436n();
        Image imageM43949b = C11161a.m43949b(imageWriter);
        if (imageM43949b != null && nativeRotateYUV(interfaceC0298d.mo1432H1()[0].mo1434l(), iMo1435m, interfaceC0298d.mo1432H1()[1].mo1434l(), iMo1435m2, interfaceC0298d.mo1432H1()[2].mo1434l(), iMo1435m3, iMo1436n, imageM43949b.getPlanes()[0].getBuffer(), imageM43949b.getPlanes()[0].getRowStride(), imageM43949b.getPlanes()[0].getPixelStride(), imageM43949b.getPlanes()[1].getBuffer(), imageM43949b.getPlanes()[1].getRowStride(), imageM43949b.getPlanes()[1].getPixelStride(), imageM43949b.getPlanes()[2].getBuffer(), imageM43949b.getPlanes()[2].getRowStride(), imageM43949b.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) == 0) {
            C11161a.m43951d(imageWriter, imageM43949b);
            return EnumC0294c.SUCCESS;
        }
        return EnumC0294c.ERROR_CONVERSION;
    }

    /* JADX INFO: renamed from: q */
    public static boolean m1431q(Surface surface, byte[] bArr) {
        C12778g.m48587g(bArr);
        C12778g.m48587g(surface);
        if (nativeWriteJpegToSurface(bArr, surface) == 0) {
            return true;
        }
        C5555r1.m25291c("ImageProcessingUtil", "Failed to enqueue JPEG image.");
        return false;
    }
}
