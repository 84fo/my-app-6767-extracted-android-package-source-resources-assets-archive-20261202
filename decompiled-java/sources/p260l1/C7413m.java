package p260l1;

import android.util.Range;
import android.util.Rational;
import android.util.Size;
import androidx.camera.video.internal.compat.quirk.MediaCodecDefaultDataSpaceQuirk;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p118f1.AbstractC4781c2;
import p118f1.AbstractC4827s;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p144g0.C5572v2;
import p160h1.AbstractC6082i;
import p234k1.C6944c;
import p283m1.AbstractC7839p1;
import p283m1.AbstractC7842q1;
import p297n0.EnumC8444a4;
import p297n0.InterfaceC8442a2;
import p298n1.C8580b;
import p549x2.C12778g;

/* JADX INFO: renamed from: l1.m */
/* JADX INFO: loaded from: classes.dex */
public final class C7413m {

    /* JADX INFO: renamed from: a */
    public static final Map<String, Map<Integer, AbstractC7842q1>> f28515a;

    static {
        HashMap map = new HashMap();
        f28515a = map;
        HashMap map2 = new HashMap();
        AbstractC7842q1 abstractC7842q1 = AbstractC7842q1.f29727a;
        map2.put(1, abstractC7842q1);
        AbstractC7842q1 abstractC7842q2 = AbstractC7842q1.f29730d;
        map2.put(2, abstractC7842q2);
        Integer numValueOf = Integer.valueOf(Barcode.FORMAT_AZTEC);
        AbstractC7842q1 abstractC7842q3 = AbstractC7842q1.f29731e;
        map2.put(numValueOf, abstractC7842q3);
        map2.put(8192, abstractC7842q3);
        HashMap map3 = new HashMap();
        map3.put(1, abstractC7842q1);
        map3.put(2, abstractC7842q2);
        map3.put(numValueOf, abstractC7842q3);
        map3.put(8192, abstractC7842q3);
        HashMap map4 = new HashMap();
        map4.put(1, abstractC7842q1);
        map4.put(4, abstractC7842q2);
        map4.put(numValueOf, abstractC7842q3);
        map4.put(16384, abstractC7842q3);
        map4.put(2, abstractC7842q1);
        map4.put(8, abstractC7842q2);
        map4.put(8192, abstractC7842q3);
        map4.put(32768, abstractC7842q3);
        HashMap map5 = new HashMap();
        map5.put(Integer.valueOf(Barcode.FORMAT_QR_CODE), abstractC7842q2);
        map5.put(Integer.valueOf(Barcode.FORMAT_UPC_A), AbstractC7842q1.f29728b);
        map.put("video/hevc", map2);
        map.put("video/av01", map3);
        map.put("video/x-vnd.on2.vp9", map4);
        map.put("video/dolby-vision", map5);
    }

    /* JADX INFO: renamed from: a */
    public static String m30970a(C5526k0 c5526k0) {
        int iM25245b = c5526k0.m25245b();
        if (iM25245b == 1) {
            return "video/avc";
        }
        if (iM25245b == 3 || iM25245b == 4 || iM25245b == 5) {
            return "video/hevc";
        }
        if (iM25245b == 6) {
            return "video/dolby-vision";
        }
        throw new UnsupportedOperationException("Unsupported dynamic range: " + c5526k0 + "\nNo supported default mime type available.");
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC7842q1 m30971b(String str, int i10) {
        AbstractC7842q1 abstractC7842q1;
        Map<Integer, AbstractC7842q1> map = f28515a.get(str);
        if (map != null && (abstractC7842q1 = map.get(Integer.valueOf(i10))) != null) {
            return abstractC7842q1;
        }
        C5555r1.m25300l("VideoConfigUtil", String.format("Unsupported mime type %s or profile level %d. Data space is unspecified.", str, Integer.valueOf(i10)));
        return AbstractC7842q1.f29727a;
    }

    /* JADX INFO: renamed from: c */
    public static CaptureEncodeRates m30972c(AbstractC4781c2 abstractC4781c2, Range<Integer> range) {
        Range<Integer> range2 = C5572v2.f21770q;
        int iIntValue = range2.equals(range) ? 30 : ((Integer) range.getUpper()).intValue();
        int iMo22664d = abstractC4781c2.mo22664d() != 0 ? abstractC4781c2.mo22664d() : iIntValue;
        Locale locale = Locale.ENGLISH;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer numValueOf2 = Integer.valueOf(iMo22664d);
        boolean zEquals = range2.equals(range);
        Object obj = range;
        if (zEquals) {
            obj = "<UNSPECIFIED>";
        }
        C5555r1.m25289a("VideoConfigUtil", String.format(locale, "Resolved capture/encode frame rate %dfps/%dfps, [Expected operating range: %s]", numValueOf, numValueOf2, obj));
        return new CaptureEncodeRates(iIntValue, iMo22664d);
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC7839p1 m30973d(AbstractC7416p abstractC7416p, EnumC8444a4 enumC8444a4, AbstractC4781c2 abstractC4781c2, Size size, C5526k0 c5526k0, Range<Integer> range) {
        InterfaceC8442a2.c cVarMo30960d = abstractC7416p.mo30960d();
        return (AbstractC7839p1) (cVarMo30960d != null ? new C7415o(abstractC7416p.mo30955a(), enumC8444a4, abstractC4781c2, size, cVarMo30960d, c5526k0, range) : new C7414n(abstractC7416p.mo30955a(), enumC8444a4, abstractC4781c2, size, c5526k0, range)).get();
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC7416p m30974e(AbstractC4827s abstractC4827s, C5526k0 c5526k0, AbstractC6082i abstractC6082i) {
        InterfaceC8442a2.c next;
        C12778g.m48590j(c5526k0.m25247e(), "Dynamic range must be a fully specified dynamic range [provided dynamic range: " + c5526k0 + "]");
        String strM22970h = AbstractC4827s.m22970h(abstractC4827s.mo22704c());
        if (abstractC6082i != null) {
            Set<Integer> setM35285c = C8580b.m35285c(c5526k0);
            Set<Integer> setM35284b = C8580b.m35284b(c5526k0);
            Iterator<InterfaceC8442a2.c> it = abstractC6082i.mo26570b().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (setM35285c.contains(Integer.valueOf(next.mo34707g())) && setM35284b.contains(Integer.valueOf(next.mo34702b()))) {
                        String strMo34709i = next.mo34709i();
                        if (Objects.equals(strM22970h, strMo34709i)) {
                            C5555r1.m25289a("VideoConfigUtil", "MediaSpec video mime matches EncoderProfiles. Using EncoderProfiles to derive VIDEO settings [mime type: " + strM22970h + "]");
                        } else if (abstractC4827s.mo22704c() == -1) {
                            C5555r1.m25289a("VideoConfigUtil", "MediaSpec contains OUTPUT_FORMAT_AUTO. Using CamcorderProfile to derive VIDEO settings [mime type: " + strM22970h + ", dynamic range: " + c5526k0 + "]");
                        }
                        strM22970h = strMo34709i;
                    }
                } else {
                    next = null;
                }
            }
        } else {
            next = null;
        }
        if (next == null) {
            if (abstractC4827s.mo22704c() == -1) {
                strM22970h = m30970a(c5526k0);
            }
            if (abstractC6082i == null) {
                C5555r1.m25289a("VideoConfigUtil", "No EncoderProfiles present. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strM22970h + ", dynamic range: " + c5526k0 + "]");
            } else {
                C5555r1.m25289a("VideoConfigUtil", "No video EncoderProfile is compatible with requested output format and dynamic range. May rely on fallback defaults to derive VIDEO settings [chosen mime type: " + strM22970h + ", dynamic range: " + c5526k0 + "]");
            }
        }
        AbstractC7416p.a aVarM30979c = AbstractC7416p.m30979c(strM22970h);
        if (next != null) {
            aVarM30979c.mo30962c(next);
        }
        return aVarM30979c.mo30961b();
    }

    /* JADX INFO: renamed from: f */
    public static int m30975f(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, Range<Integer> range) {
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue() * new Rational(i13, i14).doubleValue() * new Rational(i15, i16).doubleValue() * new Rational(i17, i18).doubleValue());
        String str = C5555r1.m25294f("VideoConfigUtil") ? String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) * Frame Rate Ratio(%d / %d) * Width Ratio(%d / %d) * Height Ratio(%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(iDoubleValue)) : BuildConfig.FLAVOR;
        if (!AbstractC4781c2.f19152a.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            int iIntValue = num.intValue();
            if (C5555r1.m25294f("VideoConfigUtil")) {
                str = str + String.format("\nClamped to range %s -> %dbps", range, num);
            }
            iDoubleValue = iIntValue;
        }
        C5555r1.m25289a("VideoConfigUtil", str);
        return iDoubleValue;
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC7839p1 m30976g(AbstractC7839p1 abstractC7839p1, boolean z10) {
        if (abstractC7839p1.mo32145h() != AbstractC7842q1.f29727a) {
            return abstractC7839p1;
        }
        MediaCodecDefaultDataSpaceQuirk mediaCodecDefaultDataSpaceQuirk = (MediaCodecDefaultDataSpaceQuirk) C6944c.m29107b(MediaCodecDefaultDataSpaceQuirk.class);
        if (!z10 || mediaCodecDefaultDataSpaceQuirk == null) {
            return abstractC7839p1;
        }
        return abstractC7839p1.mo32150m().mo32155e(mediaCodecDefaultDataSpaceQuirk.m1546g()).mo32151a();
    }
}
