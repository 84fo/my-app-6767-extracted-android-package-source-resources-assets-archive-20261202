package p353p0;

import android.os.Build;
import android.util.Pair;
import androidx.camera.core.InterfaceC0298d;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p144g0.C5555r1;
import p297n0.EnumC8458d0;
import p549x2.C12778g;

/* JADX INFO: renamed from: p0.i */
/* JADX INFO: loaded from: classes.dex */
public class C9827i {

    /* JADX INFO: renamed from: c */
    public static final String[] f36991c = {BuildConfig.FLAVOR, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: d */
    public static final C9829k[] f36992d;

    /* JADX INFO: renamed from: e */
    public static final C9829k[] f36993e;

    /* JADX INFO: renamed from: f */
    public static final C9829k[] f36994f;

    /* JADX INFO: renamed from: g */
    public static final C9829k[] f36995g;

    /* JADX INFO: renamed from: h */
    public static final C9829k[] f36996h;

    /* JADX INFO: renamed from: i */
    public static final C9829k[][] f36997i;

    /* JADX INFO: renamed from: j */
    public static final HashSet<String> f36998j;

    /* JADX INFO: renamed from: k */
    public static final String f36999k;

    /* JADX INFO: renamed from: a */
    public final List<Map<String, C9826h>> f37000a;

    /* JADX INFO: renamed from: b */
    public final ByteOrder f37001b;

    /* JADX INFO: renamed from: p0.i$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37002a;

        static {
            int[] iArr = new int[EnumC8458d0.values().length];
            f37002a = iArr;
            try {
                iArr[EnumC8458d0.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37002a[EnumC8458d0.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37002a[EnumC8458d0.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: p0.i$b */
    public static final class b {

        /* JADX INFO: renamed from: c */
        public static final Pattern f37003c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: d */
        public static final Pattern f37004d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: e */
        public static final Pattern f37005e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: f */
        public static final List<HashMap<String, C9829k>> f37006f = Collections.list(new a());

        /* JADX INFO: renamed from: a */
        public final List<Map<String, C9826h>> f37007a = Collections.list(new C14202b());

        /* JADX INFO: renamed from: b */
        public final ByteOrder f37008b;

        /* JADX INFO: renamed from: p0.i$b$a */
        public class a implements Enumeration<HashMap<String, C9829k>> {

            /* JADX INFO: renamed from: a */
            public int f37009a = 0;

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, C9829k> nextElement() {
                HashMap<String, C9829k> map = new HashMap<>();
                for (C9829k c9829k : C9827i.f36997i[this.f37009a]) {
                    map.put(c9829k.f37025b, c9829k);
                }
                this.f37009a++;
                return map;
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f37009a < C9827i.f36997i.length;
            }
        }

        /* JADX INFO: renamed from: p0.i$b$b, reason: collision with other inner class name */
        public class C14202b implements Enumeration<Map<String, C9826h>> {

            /* JADX INFO: renamed from: a */
            public int f37010a = 0;

            public C14202b() {
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, C9826h> nextElement() {
                this.f37010a++;
                return new HashMap();
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f37010a < C9827i.f36997i.length;
            }
        }

        /* JADX INFO: renamed from: p0.i$b$c */
        public class c implements Enumeration<Map<String, C9826h>> {

            /* JADX INFO: renamed from: a */
            public final Enumeration<Map<String, C9826h>> f37012a;

            public c() {
                this.f37012a = Collections.enumeration(b.this.f37007a);
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, C9826h> nextElement() {
                return new HashMap(this.f37012a.nextElement());
            }

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f37012a.hasMoreElements();
            }
        }

        public b(ByteOrder byteOrder) {
            this.f37008b = byteOrder;
        }

        /* JADX INFO: renamed from: b */
        public static Pair<Integer, Integer> m39331b(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair<Integer, Integer> pairM39331b = m39331b(strArrSplit[0]);
                if (((Integer) pairM39331b.first).intValue() == 2) {
                    return pairM39331b;
                }
                for (int i10 = 1; i10 < strArrSplit.length; i10++) {
                    Pair<Integer, Integer> pairM39331b2 = m39331b(strArrSplit[i10]);
                    int iIntValue = (((Integer) pairM39331b2.first).equals(pairM39331b.first) || ((Integer) pairM39331b2.second).equals(pairM39331b.first)) ? ((Integer) pairM39331b.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairM39331b.second).intValue() == -1 || !(((Integer) pairM39331b2.first).equals(pairM39331b.second) || ((Integer) pairM39331b2.second).equals(pairM39331b.second))) ? -1 : ((Integer) pairM39331b.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairM39331b = new Pair<>(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairM39331b = new Pair<>(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairM39331b;
            }
            if (!str.contains("/")) {
                try {
                    try {
                        long j10 = Long.parseLong(str);
                        if (j10 < 0 || j10 > 65535) {
                            return j10 < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                        }
                        return new Pair<>(3, 4);
                    } catch (NumberFormatException unused) {
                        return new Pair<>(2, -1);
                    }
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            }
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j11 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j12 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j11 >= 0 && j12 >= 0) {
                        if (j11 <= 2147483647L && j12 <= 2147483647L) {
                            return new Pair<>(10, 5);
                        }
                        return new Pair<>(5, -1);
                    }
                    return new Pair<>(10, -1);
                } catch (NumberFormatException unused3) {
                }
            }
            return new Pair<>(2, -1);
        }

        /* JADX INFO: renamed from: a */
        public C9827i m39332a() {
            ArrayList list = Collections.list(new c());
            if (!list.get(1).isEmpty()) {
                m39334d("ExposureProgram", String.valueOf(0), list);
                m39334d("ExifVersion", "0230", list);
                m39334d("ComponentsConfiguration", C9827i.f36999k, list);
                m39334d("MeteringMode", String.valueOf(0), list);
                m39334d("LightSource", String.valueOf(0), list);
                m39334d("FlashpixVersion", "0100", list);
                m39334d("FocalPlaneResolutionUnit", String.valueOf(2), list);
                m39334d("FileSource", String.valueOf(3), list);
                m39334d("SceneType", String.valueOf(1), list);
                m39334d("CustomRendered", String.valueOf(0), list);
                m39334d("SceneCaptureType", String.valueOf(0), list);
                m39334d("Contrast", String.valueOf(0), list);
                m39334d("Saturation", String.valueOf(0), list);
                m39334d("Sharpness", String.valueOf(0), list);
            }
            if (!list.get(2).isEmpty()) {
                m39334d("GPSVersionID", "2300", list);
                m39334d("GPSSpeedRef", "K", list);
                m39334d("GPSTrackRef", "T", list);
                m39334d("GPSImgDirectionRef", "T", list);
                m39334d("GPSDestBearingRef", "T", list);
                m39334d("GPSDestDistanceRef", "K", list);
            }
            return new C9827i(this.f37008b, list);
        }

        /* JADX INFO: renamed from: c */
        public b m39333c(String str, String str2) {
            m39335e(str, str2, this.f37007a);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final void m39334d(String str, String str2, List<Map<String, C9826h>> list) {
            Iterator<Map<String, C9826h>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().containsKey(str)) {
                    return;
                }
            }
            m39335e(str, str2, list);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Switch 'out' block B:44:0x0146 for B:65:0x0195 already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: e */
        public final void m39335e(String str, String str2, List<Map<String, C9826h>> list) {
            int i10;
            int i11;
            b bVar = this;
            String str3 = str;
            String strReplaceAll = str2;
            if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
                boolean zFind = f37004d.matcher(strReplaceAll).find();
                boolean zFind2 = f37005e.matcher(strReplaceAll).find();
                if (strReplaceAll.length() != 19 || (!zFind && !zFind2)) {
                    C5555r1.m25300l("ExifData", "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                if (zFind2) {
                    strReplaceAll = strReplaceAll.replaceAll("-", ":");
                }
            }
            if ("ISOSpeedRatings".equals(str3)) {
                str3 = "PhotographicSensitivity";
            }
            String str4 = str3;
            int i12 = 2;
            int i13 = 1;
            if (strReplaceAll != null && C9827i.f36998j.contains(str4)) {
                if (str4.equals("GPSTimeStamp")) {
                    Matcher matcher = f37003c.matcher(strReplaceAll);
                    if (!matcher.find()) {
                        C5555r1.m25300l("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll);
                        return;
                    }
                    strReplaceAll = Integer.parseInt((String) C12778g.m48587g(matcher.group(1))) + "/1," + Integer.parseInt((String) C12778g.m48587g(matcher.group(2))) + "/1," + Integer.parseInt((String) C12778g.m48587g(matcher.group(3))) + "/1";
                } else {
                    try {
                        strReplaceAll = new C9832n(Double.parseDouble(strReplaceAll)).toString();
                    } catch (NumberFormatException e10) {
                        C5555r1.m25301m("ExifData", "Invalid value for " + str4 + " : " + strReplaceAll, e10);
                        return;
                    }
                }
            }
            int i14 = 0;
            while (i14 < C9827i.f36997i.length) {
                C9829k c9829k = f37006f.get(i14).get(str4);
                if (c9829k == null) {
                    i10 = i13;
                } else {
                    if (strReplaceAll != null) {
                        Pair<Integer, Integer> pairM39331b = m39331b(strReplaceAll);
                        int i15 = -1;
                        if (c9829k.f37026c == ((Integer) pairM39331b.first).intValue() || c9829k.f37026c == ((Integer) pairM39331b.second).intValue()) {
                            i11 = c9829k.f37026c;
                        } else {
                            int i16 = c9829k.f37027d;
                            if (i16 == -1 || !(i16 == ((Integer) pairM39331b.first).intValue() || c9829k.f37027d == ((Integer) pairM39331b.second).intValue())) {
                                i11 = c9829k.f37026c;
                                if (i11 == i13 || i11 == 7 || i11 == i12) {
                                }
                            } else {
                                i11 = c9829k.f37027d;
                            }
                        }
                        String str5 = "/";
                        switch (i11) {
                            case 1:
                                i10 = i13;
                                list.get(i14).put(str4, C9826h.m39316a(strReplaceAll));
                                continue;
                            case 2:
                            case 7:
                                i10 = i13;
                                list.get(i14).put(str4, C9826h.m39320e(strReplaceAll));
                                continue;
                            case 3:
                                i10 = i13;
                                String[] strArrSplit = strReplaceAll.split(",", -1);
                                int[] iArr = new int[strArrSplit.length];
                                for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                                    iArr[i17] = Integer.parseInt(strArrSplit[i17]);
                                }
                                list.get(i14).put(str4, C9826h.m39324i(iArr, bVar.f37008b));
                                continue;
                            case 4:
                                i10 = i13;
                                String[] strArrSplit2 = strReplaceAll.split(",", -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i18 = 0; i18 < strArrSplit2.length; i18++) {
                                    jArr[i18] = Long.parseLong(strArrSplit2[i18]);
                                }
                                list.get(i14).put(str4, C9826h.m39322g(jArr, bVar.f37008b));
                                continue;
                            case 5:
                                i10 = i13;
                                int i19 = -1;
                                String[] strArrSplit3 = strReplaceAll.split(",", -1);
                                C9832n[] c9832nArr = new C9832n[strArrSplit3.length];
                                int i20 = 0;
                                while (i20 < strArrSplit3.length) {
                                    String[] strArrSplit4 = strArrSplit3[i20].split("/", i19);
                                    c9832nArr[i20] = new C9832n((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[i10]));
                                    i20++;
                                    i19 = -1;
                                }
                                bVar = this;
                                list.get(i14).put(str4, C9826h.m39323h(c9832nArr, bVar.f37008b));
                                continue;
                            case 9:
                                i10 = i13;
                                String[] strArrSplit5 = strReplaceAll.split(",", -1);
                                int[] iArr2 = new int[strArrSplit5.length];
                                for (int i21 = 0; i21 < strArrSplit5.length; i21++) {
                                    iArr2[i21] = Integer.parseInt(strArrSplit5[i21]);
                                }
                                list.get(i14).put(str4, C9826h.m39318c(iArr2, bVar.f37008b));
                                continue;
                            case 10:
                                String[] strArrSplit6 = strReplaceAll.split(",", -1);
                                C9832n[] c9832nArr2 = new C9832n[strArrSplit6.length];
                                int i22 = 0;
                                while (i22 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i22].split(str5, i15);
                                    int i23 = i13;
                                    c9832nArr2[i22] = new C9832n((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i23]));
                                    i22++;
                                    i13 = i23;
                                    str5 = str5;
                                    i15 = -1;
                                }
                                i10 = i13;
                                list.get(i14).put(str4, C9826h.m39319d(c9832nArr2, bVar.f37008b));
                                continue;
                            case 12:
                                String[] strArrSplit8 = strReplaceAll.split(",", -1);
                                double[] dArr = new double[strArrSplit8.length];
                                for (int i24 = 0; i24 < strArrSplit8.length; i24++) {
                                    dArr[i24] = Double.parseDouble(strArrSplit8[i24]);
                                }
                                list.get(i14).put(str4, C9826h.m39317b(dArr, bVar.f37008b));
                                break;
                        }
                    } else {
                        list.get(i14).remove(str4);
                    }
                    i10 = i13;
                }
                i14++;
                i13 = i10;
                i12 = 2;
            }
        }

        /* JADX INFO: renamed from: f */
        public b m39336f(long j10) {
            return m39333c("ExposureTime", String.valueOf(j10 / TimeUnit.SECONDS.toNanos(1L)));
        }

        /* JADX INFO: renamed from: g */
        public b m39337g(EnumC8458d0 enumC8458d0) {
            int i10;
            if (enumC8458d0 == EnumC8458d0.UNKNOWN) {
                return this;
            }
            int i11 = a.f37002a[enumC8458d0.ordinal()];
            if (i11 == 1) {
                i10 = 0;
            } else if (i11 == 2) {
                i10 = 32;
            } else {
                if (i11 != 3) {
                    C5555r1.m25300l("ExifData", "Unknown flash state: " + enumC8458d0);
                    return this;
                }
                i10 = 1;
            }
            if ((i10 & 1) == 1) {
                m39333c("LightSource", String.valueOf(4));
            }
            return m39333c("Flash", String.valueOf(i10));
        }

        /* JADX INFO: renamed from: h */
        public b m39338h(float f10) {
            return m39333c("FocalLength", new C9832n((long) (f10 * 1000.0f), 1000L).toString());
        }

        /* JADX INFO: renamed from: i */
        public b m39339i(int i10) {
            return m39333c("ImageLength", String.valueOf(i10));
        }

        /* JADX INFO: renamed from: j */
        public b m39340j(int i10) {
            return m39333c("ImageWidth", String.valueOf(i10));
        }

        /* JADX INFO: renamed from: k */
        public b m39341k(int i10) {
            return m39333c("SensitivityType", String.valueOf(3)).m39333c("PhotographicSensitivity", String.valueOf(Math.min(65535, i10)));
        }

        /* JADX INFO: renamed from: l */
        public b m39342l(float f10) {
            return m39333c("FNumber", String.valueOf(f10));
        }

        /* JADX INFO: renamed from: m */
        public b m39343m(int i10) {
            int i11;
            if (i10 == 0) {
                i11 = 1;
            } else if (i10 == 90) {
                i11 = 6;
            } else if (i10 == 180) {
                i11 = 3;
            } else if (i10 != 270) {
                C5555r1.m25300l("ExifData", "Unexpected orientation value: " + i10 + ". Must be one of 0, 90, 180, 270.");
                i11 = 0;
            } else {
                i11 = 8;
            }
            return m39333c("Orientation", String.valueOf(i11));
        }

        /* JADX INFO: renamed from: n */
        public b m39344n(c cVar) {
            String strValueOf;
            int iOrdinal = cVar.ordinal();
            if (iOrdinal != 0) {
                strValueOf = iOrdinal != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            return m39333c("WhiteBalance", strValueOf);
        }
    }

    /* JADX INFO: renamed from: p0.i$c */
    public enum c {
        AUTO,
        MANUAL
    }

    static {
        C9829k[] c9829kArr = {new C9829k("ImageWidth", Barcode.FORMAT_QR_CODE, 3, 4), new C9829k("ImageLength", 257, 3, 4), new C9829k("Make", 271, 2), new C9829k("Model", 272, 2), new C9829k("Orientation", 274, 3), new C9829k("XResolution", 282, 5), new C9829k("YResolution", 283, 5), new C9829k("ResolutionUnit", 296, 3), new C9829k("Software", 305, 2), new C9829k("DateTime", 306, 2), new C9829k("YCbCrPositioning", 531, 3), new C9829k("SubIFDPointer", 330, 4), new C9829k("ExifIFDPointer", 34665, 4), new C9829k("GPSInfoIFDPointer", 34853, 4)};
        f36992d = c9829kArr;
        C9829k[] c9829kArr2 = {new C9829k("ExposureTime", 33434, 5), new C9829k("FNumber", 33437, 5), new C9829k("ExposureProgram", 34850, 3), new C9829k("PhotographicSensitivity", 34855, 3), new C9829k("SensitivityType", 34864, 3), new C9829k("ExifVersion", 36864, 2), new C9829k("DateTimeOriginal", 36867, 2), new C9829k("DateTimeDigitized", 36868, 2), new C9829k("ComponentsConfiguration", 37121, 7), new C9829k("ShutterSpeedValue", 37377, 10), new C9829k("ApertureValue", 37378, 5), new C9829k("BrightnessValue", 37379, 10), new C9829k("ExposureBiasValue", 37380, 10), new C9829k("MaxApertureValue", 37381, 5), new C9829k("MeteringMode", 37383, 3), new C9829k("LightSource", 37384, 3), new C9829k("Flash", 37385, 3), new C9829k("FocalLength", 37386, 5), new C9829k("SubSecTime", 37520, 2), new C9829k("SubSecTimeOriginal", 37521, 2), new C9829k("SubSecTimeDigitized", 37522, 2), new C9829k("FlashpixVersion", 40960, 7), new C9829k("ColorSpace", 40961, 3), new C9829k("PixelXDimension", 40962, 3, 4), new C9829k("PixelYDimension", 40963, 3, 4), new C9829k("InteroperabilityIFDPointer", 40965, 4), new C9829k("FocalPlaneResolutionUnit", 41488, 3), new C9829k("SensingMethod", 41495, 3), new C9829k("FileSource", 41728, 7), new C9829k("SceneType", 41729, 7), new C9829k("CustomRendered", 41985, 3), new C9829k("ExposureMode", 41986, 3), new C9829k("WhiteBalance", 41987, 3), new C9829k("SceneCaptureType", 41990, 3), new C9829k("Contrast", 41992, 3), new C9829k("Saturation", 41993, 3), new C9829k("Sharpness", 41994, 3)};
        f36993e = c9829kArr2;
        C9829k[] c9829kArr3 = {new C9829k("GPSVersionID", 0, 1), new C9829k("GPSLatitudeRef", 1, 2), new C9829k("GPSLatitude", 2, 5, 10), new C9829k("GPSLongitudeRef", 3, 2), new C9829k("GPSLongitude", 4, 5, 10), new C9829k("GPSAltitudeRef", 5, 1), new C9829k("GPSAltitude", 6, 5), new C9829k("GPSTimeStamp", 7, 5), new C9829k("GPSSpeedRef", 12, 2), new C9829k("GPSTrackRef", 14, 2), new C9829k("GPSImgDirectionRef", 16, 2), new C9829k("GPSDestBearingRef", 23, 2), new C9829k("GPSDestDistanceRef", 25, 2)};
        f36994f = c9829kArr3;
        f36995g = new C9829k[]{new C9829k("SubIFDPointer", 330, 4), new C9829k("ExifIFDPointer", 34665, 4), new C9829k("GPSInfoIFDPointer", 34853, 4), new C9829k("InteroperabilityIFDPointer", 40965, 4)};
        C9829k[] c9829kArr4 = {new C9829k("InteroperabilityIndex", 1, 2)};
        f36996h = c9829kArr4;
        f36997i = new C9829k[][]{c9829kArr, c9829kArr2, c9829kArr3, c9829kArr4};
        f36998j = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
        f36999k = new String(new byte[]{1, 2, 3, 0}, StandardCharsets.UTF_8);
    }

    public C9827i(ByteOrder byteOrder, List<Map<String, C9826h>> list) {
        C12778g.m48590j(list.size() == f36997i.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.f37001b = byteOrder;
        this.f37000a = list;
    }

    /* JADX INFO: renamed from: b */
    public static b m39327b() {
        return new b(ByteOrder.BIG_ENDIAN).m39333c("Orientation", String.valueOf(1)).m39333c("XResolution", "72/1").m39333c("YResolution", "72/1").m39333c("ResolutionUnit", String.valueOf(2)).m39333c("YCbCrPositioning", String.valueOf(1)).m39333c("Make", Build.MANUFACTURER).m39333c("Model", Build.MODEL);
    }

    /* JADX INFO: renamed from: c */
    public static C9827i m39328c(InterfaceC0298d interfaceC0298d, int i10) {
        b bVarM39327b = m39327b();
        if (interfaceC0298d.mo1438L2() != null) {
            interfaceC0298d.mo1438L2().mo25226a(bVarM39327b);
        }
        bVarM39327b.m39343m(i10);
        return bVarM39327b.m39340j(interfaceC0298d.getWidth()).m39339i(interfaceC0298d.getHeight()).m39332a();
    }

    /* JADX INFO: renamed from: d */
    public Map<String, C9826h> m39329d(int i10) {
        C12778g.m48583c(i10, 0, f36997i.length, "Invalid IFD index: " + i10 + ". Index should be between [0, EXIF_TAGS.length] ");
        return this.f37000a.get(i10);
    }

    /* JADX INFO: renamed from: e */
    public ByteOrder m39330e() {
        return this.f37001b;
    }
}
