package p518w0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.InterfaceC0298d;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import p144g0.C5555r1;
import p353p0.C9827i;
import p353p0.C9828j;
import p549x2.C12778g;

/* JADX INFO: renamed from: w0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C12391b {

    /* JADX INFO: renamed from: w0.b$a */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: a */
        public final EnumC14269a f45571a;

        /* JADX INFO: renamed from: w0.b$a$a, reason: collision with other inner class name */
        public enum EnumC14269a {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        public a(String str, EnumC14269a enumC14269a) {
            super(str);
            this.f45571a = enumC14269a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Rect m47832a(Size size, Rational rational) {
        int i10;
        if (!m47840i(rational)) {
            C5555r1.m25300l("ImageUtil", "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f10 = width;
        float f11 = height;
        float f12 = f10 / f11;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i11 = 0;
        if (rational.floatValue() > f12) {
            int iRound = Math.round((f10 / numerator) * denominator);
            i10 = (height - iRound) / 2;
            height = iRound;
        } else {
            int iRound2 = Math.round((f11 / denominator) * numerator);
            int i12 = (width - iRound2) / 2;
            width = iRound2;
            i10 = 0;
            i11 = i12;
        }
        return new Rect(i11, i10, width + i11, height + i10);
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m47833b(InterfaceC0298d interfaceC0298d) {
        int format = interfaceC0298d.getFormat();
        if (format == 1) {
            return m47836e(interfaceC0298d);
        }
        if (format == 35) {
            return ImageProcessingUtil.m1420f(interfaceC0298d);
        }
        if (format == 256 || format == 4101) {
            return m47834c(interfaceC0298d);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC0298d.getFormat() + ", only ImageFormat.YUV_420_888 and PixelFormat.RGBA_8888 are supported");
    }

    /* JADX INFO: renamed from: c */
    public static Bitmap m47834c(InterfaceC0298d interfaceC0298d) {
        byte[] bArrM47843l = m47843l(interfaceC0298d);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM47843l, 0, bArrM47843l.length, null);
        if (bitmapDecodeByteArray != null) {
            return bitmapDecodeByteArray;
        }
        throw new UnsupportedOperationException("Decode jpeg byte array failed");
    }

    /* JADX INFO: renamed from: d */
    public static Bitmap m47835d(InterfaceC0298d.a[] aVarArr, int i10, int i11) {
        C12778g.m48582b(aVarArr.length == 1, "Expect a single plane");
        C12778g.m48582b(aVarArr[0].mo1436n() == 4, "Expect pixelStride=4");
        C12778g.m48582b(aVarArr[0].mo1435m() == i10 * 4, "Expect rowStride=width*4");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        aVarArr[0].mo1434l().rewind();
        ImageProcessingUtil.m1424j(bitmapCreateBitmap, aVarArr[0].mo1434l(), aVarArr[0].mo1435m());
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m47836e(InterfaceC0298d interfaceC0298d) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(interfaceC0298d.getWidth(), interfaceC0298d.getHeight(), Bitmap.Config.ARGB_8888);
        interfaceC0298d.mo1432H1()[0].mo1434l().rewind();
        ImageProcessingUtil.m1424j(bitmapCreateBitmap, interfaceC0298d.mo1432H1()[0].mo1434l(), interfaceC0298d.mo1432H1()[0].mo1435m());
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: f */
    public static ByteBuffer m47837f(Bitmap bitmap) {
        C12778g.m48582b(bitmap.getConfig() == Bitmap.Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        ImageProcessingUtil.m1423i(bitmap, byteBufferAllocateDirect, bitmap.getRowBytes());
        byteBufferAllocateDirect.rewind();
        return byteBufferAllocateDirect;
    }

    /* JADX INFO: renamed from: g */
    public static Rational m47838g(int i10, Rational rational) {
        return (i10 == 90 || i10 == 270) ? m47839h(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    /* JADX INFO: renamed from: h */
    public static Rational m47839h(Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    /* JADX INFO: renamed from: i */
    public static boolean m47840i(Rational rational) {
        return (rational == null || rational.floatValue() <= 0.0f || rational.isNaN()) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m47841j(int i10) {
        return i10 == 256 || i10 == 4101;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m47842k(int i10) {
        return i10 == 32;
    }

    /* JADX INFO: renamed from: l */
    public static byte[] m47843l(InterfaceC0298d interfaceC0298d) {
        if (!m47841j(interfaceC0298d.getFormat())) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC0298d.getFormat());
        }
        ByteBuffer byteBufferMo1434l = interfaceC0298d.mo1432H1()[0].mo1434l();
        byte[] bArr = new byte[byteBufferMo1434l.capacity()];
        byteBufferMo1434l.rewind();
        byteBufferMo1434l.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: m */
    public static Bitmap m47844m(Bitmap bitmap, int i10) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i10);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* JADX INFO: renamed from: n */
    public static byte[] m47845n(InterfaceC0298d interfaceC0298d, Rect rect, int i10, int i11) throws a {
        if (interfaceC0298d.getFormat() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC0298d.getFormat());
        }
        YuvImage yuvImage = new YuvImage(m47846o(interfaceC0298d), 17, interfaceC0298d.getWidth(), interfaceC0298d.getHeight(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C9828j c9828j = new C9828j(byteArrayOutputStream, C9827i.m39328c(interfaceC0298d, i11));
        if (rect == null) {
            rect = new Rect(0, 0, interfaceC0298d.getWidth(), interfaceC0298d.getHeight());
        }
        if (yuvImage.compressToJpeg(rect, i10, c9828j)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new a("YuvImage failed to encode jpeg.", a.EnumC14269a.ENCODE_FAILED);
    }

    /* JADX INFO: renamed from: o */
    public static byte[] m47846o(InterfaceC0298d interfaceC0298d) {
        InterfaceC0298d.a aVar = interfaceC0298d.mo1432H1()[0];
        InterfaceC0298d.a aVar2 = interfaceC0298d.mo1432H1()[1];
        InterfaceC0298d.a aVar3 = interfaceC0298d.mo1432H1()[2];
        ByteBuffer byteBufferMo1434l = aVar.mo1434l();
        ByteBuffer byteBufferMo1434l2 = aVar2.mo1434l();
        ByteBuffer byteBufferMo1434l3 = aVar3.mo1434l();
        byteBufferMo1434l.rewind();
        byteBufferMo1434l2.rewind();
        byteBufferMo1434l3.rewind();
        int iRemaining = byteBufferMo1434l.remaining();
        byte[] bArr = new byte[((interfaceC0298d.getWidth() * interfaceC0298d.getHeight()) / 2) + iRemaining];
        int width = 0;
        for (int i10 = 0; i10 < interfaceC0298d.getHeight(); i10++) {
            byteBufferMo1434l.get(bArr, width, interfaceC0298d.getWidth());
            width += interfaceC0298d.getWidth();
            byteBufferMo1434l.position(Math.min(iRemaining, (byteBufferMo1434l.position() - interfaceC0298d.getWidth()) + aVar.mo1435m()));
        }
        int height = interfaceC0298d.getHeight() / 2;
        int width2 = interfaceC0298d.getWidth() / 2;
        int iMo1435m = aVar3.mo1435m();
        int iMo1435m2 = aVar2.mo1435m();
        int iMo1436n = aVar3.mo1436n();
        int iMo1436n2 = aVar2.mo1436n();
        byte[] bArr2 = new byte[iMo1435m];
        byte[] bArr3 = new byte[iMo1435m2];
        for (int i11 = 0; i11 < height; i11++) {
            byteBufferMo1434l3.get(bArr2, 0, Math.min(iMo1435m, byteBufferMo1434l3.remaining()));
            byteBufferMo1434l2.get(bArr3, 0, Math.min(iMo1435m2, byteBufferMo1434l2.remaining()));
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < width2; i14++) {
                int i15 = width + 1;
                bArr[width] = bArr2[i12];
                width += 2;
                bArr[i15] = bArr3[i13];
                i12 += iMo1436n;
                i13 += iMo1436n2;
            }
        }
        return bArr;
    }
}
