package p353p0;

import android.location.Location;
import androidx.camera.core.InterfaceC0298d;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p066d4.C3555a;
import p144g0.C5555r1;

/* JADX INFO: renamed from: p0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C9825g {

    /* JADX INFO: renamed from: c */
    public static final String f36974c = "g";

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<SimpleDateFormat> f36975d = new a();

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<SimpleDateFormat> f36976e = new b();

    /* JADX INFO: renamed from: f */
    public static final ThreadLocal<SimpleDateFormat> f36977f = new c();

    /* JADX INFO: renamed from: g */
    public static final List<String> f36978g = m39290n();

    /* JADX INFO: renamed from: h */
    public static final List<String> f36979h = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");

    /* JADX INFO: renamed from: a */
    public final C3555a f36980a;

    /* JADX INFO: renamed from: b */
    public boolean f36981b = false;

    /* JADX INFO: renamed from: p0.g$a */
    public class a extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    }

    /* JADX INFO: renamed from: p0.g$b */
    public class b extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: renamed from: p0.g$c */
    public class c extends ThreadLocal<SimpleDateFormat> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    }

    /* JADX INFO: renamed from: p0.g$d */
    public static final class d {

        /* JADX INFO: renamed from: p0.g$d$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public final double f36982a;

            public a(double d10) {
                this.f36982a = d10;
            }

            /* JADX INFO: renamed from: a */
            public double m39315a() {
                return this.f36982a / 2.23694d;
            }
        }

        /* JADX INFO: renamed from: a */
        public static a m39312a(double d10) {
            return new a(d10 * 0.621371d);
        }

        /* JADX INFO: renamed from: b */
        public static a m39313b(double d10) {
            return new a(d10 * 1.15078d);
        }

        /* JADX INFO: renamed from: c */
        public static a m39314c(double d10) {
            return new a(d10);
        }
    }

    public C9825g(C3555a c3555a) {
        this.f36980a = c3555a;
    }

    /* JADX INFO: renamed from: c */
    public static Date m39282c(String str) {
        return f36975d.get().parse(str);
    }

    /* JADX INFO: renamed from: d */
    public static Date m39283d(String str) {
        return f36977f.get().parse(str);
    }

    /* JADX INFO: renamed from: e */
    public static Date m39284e(String str) {
        return f36976e.get().parse(str);
    }

    /* JADX INFO: renamed from: f */
    public static String m39285f(long j10) {
        return f36977f.get().format(new Date(j10));
    }

    /* JADX INFO: renamed from: h */
    public static C9825g m39286h(File file) {
        return m39287i(file.toString());
    }

    /* JADX INFO: renamed from: i */
    public static C9825g m39287i(String str) {
        return new C9825g(new C3555a(str));
    }

    /* JADX INFO: renamed from: j */
    public static C9825g m39288j(InterfaceC0298d interfaceC0298d) {
        ByteBuffer byteBufferMo1434l = interfaceC0298d.mo1432H1()[0].mo1434l();
        byteBufferMo1434l.rewind();
        byte[] bArr = new byte[byteBufferMo1434l.capacity()];
        byteBufferMo1434l.get(bArr);
        return m39289k(new ByteArrayInputStream(bArr));
    }

    /* JADX INFO: renamed from: k */
    public static C9825g m39289k(InputStream inputStream) {
        return new C9825g(new C3555a(inputStream));
    }

    /* JADX INFO: renamed from: n */
    public static List<String> m39290n() {
        return Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    }

    /* JADX INFO: renamed from: A */
    public void m39291A() throws Throwable {
        if (!this.f36981b) {
            m39292a();
        }
        this.f36980a.m18913c0();
    }

    /* JADX INFO: renamed from: a */
    public final void m39292a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strM39285f = m39285f(jCurrentTimeMillis);
        this.f36980a.m18921h0("DateTime", strM39285f);
        try {
            this.f36980a.m18921h0("SubSecTime", Long.toString(jCurrentTimeMillis - m39283d(strM39285f).getTime()));
        } catch (ParseException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public void m39293b(Location location) {
        this.f36980a.m18923i0(location);
    }

    /* JADX INFO: renamed from: g */
    public void m39294g(C9825g c9825g) {
        ArrayList arrayList = new ArrayList(f36978g);
        arrayList.removeAll(f36979h);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str = (String) obj;
            String strM18926k = this.f36980a.m18926k(str);
            String strM18926k2 = c9825g.f36980a.m18926k(str);
            if (strM18926k != null && !strM18926k.equals(strM18926k2)) {
                c9825g.f36980a.m18921h0(str, strM18926k);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public void m39295l() {
        int i10;
        switch (m39300r()) {
            case 2:
                i10 = 1;
                break;
            case 3:
                i10 = 4;
                break;
            case 4:
                i10 = 3;
                break;
            case 5:
                i10 = 6;
                break;
            case 6:
                i10 = 5;
                break;
            case 7:
                i10 = 8;
                break;
            case 8:
                i10 = 7;
                break;
            default:
                i10 = 2;
                break;
        }
        this.f36980a.m18921h0("Orientation", String.valueOf(i10));
    }

    /* JADX INFO: renamed from: m */
    public void m39296m() {
        int i10;
        switch (m39300r()) {
            case 2:
                i10 = 3;
                break;
            case 3:
                i10 = 2;
                break;
            case 4:
                i10 = 1;
                break;
            case 5:
                i10 = 8;
                break;
            case 6:
                i10 = 7;
                break;
            case 7:
                i10 = 6;
                break;
            case 8:
                i10 = 5;
                break;
            default:
                i10 = 4;
                break;
        }
        this.f36980a.m18921h0("Orientation", String.valueOf(i10));
    }

    /* JADX INFO: renamed from: o */
    public String m39297o() {
        return this.f36980a.m18926k("ImageDescription");
    }

    /* JADX INFO: renamed from: p */
    public int m39298p() {
        return this.f36980a.m18929m("ImageLength", 0);
    }

    /* JADX INFO: renamed from: q */
    public Location m39299q() {
        double dM39315a;
        String strM18926k = this.f36980a.m18926k("GPSProcessingMethod");
        double[] dArrM18936q = this.f36980a.m18936q();
        double dM18924j = this.f36980a.m18924j(0.0d);
        double dM18928l = this.f36980a.m18928l("GPSSpeed", 0.0d);
        String strM18926k2 = this.f36980a.m18926k("GPSSpeedRef");
        if (strM18926k2 == null) {
            strM18926k2 = "K";
        }
        long jM39307y = m39307y(this.f36980a.m18926k("GPSDateStamp"), this.f36980a.m18926k("GPSTimeStamp"));
        if (dArrM18936q == null) {
            return null;
        }
        if (strM18926k == null) {
            strM18926k = f36974c;
        }
        Location location = new Location(strM18926k);
        location.setLatitude(dArrM18936q[0]);
        location.setLongitude(dArrM18936q[1]);
        if (dM18924j != 0.0d) {
            location.setAltitude(dM18924j);
        }
        if (dM18928l != 0.0d) {
            int iHashCode = strM18926k2.hashCode();
            if (iHashCode != 75) {
                if (iHashCode != 77) {
                    if (iHashCode == 78 && strM18926k2.equals("N")) {
                        dM39315a = d.m39313b(dM18928l).m39315a();
                    }
                } else if (strM18926k2.equals("M")) {
                    dM39315a = d.m39314c(dM18928l).m39315a();
                }
                location.setSpeed((float) dM39315a);
            } else {
                strM18926k2.equals("K");
            }
            dM39315a = d.m39312a(dM18928l).m39315a();
            location.setSpeed((float) dM39315a);
        }
        if (jM39307y != -1) {
            location.setTime(jM39307y);
        }
        return location;
    }

    /* JADX INFO: renamed from: r */
    public int m39300r() {
        return this.f36980a.m18929m("Orientation", 0);
    }

    /* JADX INFO: renamed from: s */
    public int m39301s() {
        switch (m39300r()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    public long m39302t() {
        long jM39306x = m39306x(this.f36980a.m18926k("DateTimeOriginal"));
        if (jM39306x == -1) {
            return -1L;
        }
        String strM18926k = this.f36980a.m18926k("SubSecTimeOriginal");
        if (strM18926k == null) {
            return jM39306x;
        }
        try {
            long j10 = Long.parseLong(strM18926k);
            while (j10 > 1000) {
                j10 /= 10;
            }
            return jM39306x + j10;
        } catch (NumberFormatException unused) {
            return jM39306x;
        }
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(m39303u()), Integer.valueOf(m39298p()), Integer.valueOf(m39301s()), Boolean.valueOf(m39305w()), Boolean.valueOf(m39304v()), m39299q(), Long.valueOf(m39302t()), m39297o());
    }

    /* JADX INFO: renamed from: u */
    public int m39303u() {
        return this.f36980a.m18929m("ImageWidth", 0);
    }

    /* JADX INFO: renamed from: v */
    public boolean m39304v() {
        return m39300r() == 2;
    }

    /* JADX INFO: renamed from: w */
    public boolean m39305w() {
        int iM39300r = m39300r();
        return iM39300r == 4 || iM39300r == 5 || iM39300r == 7;
    }

    /* JADX INFO: renamed from: x */
    public final long m39306x(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return m39283d(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: y */
    public final long m39307y(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return m39282c(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return m39284e(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return m39306x(str + " " + str2);
    }

    /* JADX INFO: renamed from: z */
    public void m39308z(int i10) {
        if (i10 % 90 != 0) {
            C5555r1.m25300l(f36974c, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i10)));
            this.f36980a.m18921h0("Orientation", String.valueOf(0));
            return;
        }
        int i11 = i10 % 360;
        int iM39300r = m39300r();
        while (i11 < 0) {
            i11 += 90;
            switch (iM39300r) {
                case 2:
                    iM39300r = 5;
                    break;
                case 3:
                case 8:
                    iM39300r = 6;
                    break;
                case 4:
                    iM39300r = 7;
                    break;
                case 5:
                    iM39300r = 4;
                    break;
                case 6:
                    iM39300r = 1;
                    break;
                case 7:
                    iM39300r = 2;
                    break;
                default:
                    iM39300r = 8;
                    break;
            }
        }
        while (i11 > 0) {
            i11 -= 90;
            switch (iM39300r) {
                case 2:
                    iM39300r = 7;
                    break;
                case 3:
                    iM39300r = 8;
                    break;
                case 4:
                    iM39300r = 5;
                    break;
                case 5:
                    iM39300r = 2;
                    break;
                case 6:
                    iM39300r = 3;
                    break;
                case 7:
                    iM39300r = 4;
                    break;
                case 8:
                    iM39300r = 1;
                    break;
                default:
                    iM39300r = 6;
                    break;
            }
        }
        this.f36980a.m18921h0("Orientation", String.valueOf(iM39300r));
    }
}
