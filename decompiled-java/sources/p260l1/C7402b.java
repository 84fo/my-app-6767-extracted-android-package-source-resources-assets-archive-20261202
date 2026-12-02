package p260l1;

import android.util.Range;
import android.util.Rational;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.Objects;
import p118f1.AbstractC4770a;
import p118f1.AbstractC4827s;
import p144g0.C5555r1;
import p160h1.AbstractC6082i;
import p185i1.AbstractC6378a;
import p185i1.C6396n;
import p283m1.AbstractC7792a;
import p297n0.EnumC8444a4;
import p297n0.InterfaceC8442a2;

/* JADX INFO: renamed from: l1.b */
/* JADX INFO: loaded from: classes.dex */
public final class C7402b {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m30938a(int i10, Integer num, Integer num2) {
        int iAbs = Math.abs(num.intValue() - i10) - Math.abs(num2.intValue() - i10);
        return (int) (iAbs == 0 ? Math.signum(num.intValue() - num2.intValue()) : Math.signum(iAbs));
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC7792a m30939b(AbstractC7405e abstractC7405e, EnumC8444a4 enumC8444a4, AbstractC6378a abstractC6378a, AbstractC4770a abstractC4770a) {
        InterfaceC8442a2.a aVarMo30950d = abstractC7405e.mo30950d();
        return (AbstractC7792a) (aVarMo30950d != null ? new C7403c(abstractC7405e.mo30955a(), abstractC7405e.mo30956b(), enumC8444a4, abstractC4770a, abstractC6378a, aVarMo30950d) : new C7404d(abstractC7405e.mo30955a(), abstractC7405e.mo30956b(), enumC8444a4, abstractC4770a, abstractC6378a)).get();
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC7405e m30940c(AbstractC4827s abstractC4827s, AbstractC6082i abstractC6082i) {
        InterfaceC8442a2.a aVarMo26573j;
        String strM22967e = AbstractC4827s.m22967e(abstractC4827s.mo22704c());
        int iM22968f = AbstractC4827s.m22968f(abstractC4827s.mo22704c());
        if (abstractC6082i == null || abstractC6082i.mo26573j() == null) {
            aVarMo26573j = null;
        } else {
            aVarMo26573j = abstractC6082i.mo26573j();
            String strMo34697e = aVarMo26573j.mo34697e();
            int iMo34698f = aVarMo26573j.mo34698f();
            if (Objects.equals(strMo34697e, "audio/none")) {
                C5555r1.m25289a("AudioConfigUtil", "EncoderProfiles contains undefined AUDIO mime type so cannot be used. May rely on fallback defaults to derive settings [chosen mime type: " + strM22967e + "(profile: " + iM22968f + ")]");
            } else if (abstractC4827s.mo22704c() == -1) {
                C5555r1.m25289a("AudioConfigUtil", "MediaSpec contains OUTPUT_FORMAT_AUTO. Using EncoderProfiles to derive AUDIO settings [mime type: " + strMo34697e + "(profile: " + iMo34698f + ")]");
                strM22967e = strMo34697e;
                iM22968f = iMo34698f;
            } else if (Objects.equals(strM22967e, strMo34697e) && iM22968f == iMo34698f) {
                C5555r1.m25289a("AudioConfigUtil", "MediaSpec audio mime/profile matches EncoderProfiles. Using EncoderProfiles to derive AUDIO settings [mime type: " + strMo34697e + "(profile: " + iM22968f + ")]");
                strM22967e = strMo34697e;
            } else {
                C5555r1.m25289a("AudioConfigUtil", "MediaSpec audio mime or profile does not match EncoderProfiles, so EncoderProfiles settings cannot be used. May rely on fallback defaults to derive AUDIO settings [EncoderProfiles mime type: " + strMo34697e + "(profile: " + iMo34698f + "), chosen mime type: " + strM22967e + "(profile: " + iM22968f + ")]");
            }
            aVarMo26573j = null;
        }
        AbstractC7405e.a aVarMo30957a = AbstractC7405e.m30949c(strM22967e).mo30957a(iM22968f);
        if (aVarMo26573j != null) {
            aVarMo30957a.mo30952c(aVarMo26573j);
        }
        return aVarMo30957a.mo30951b();
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC6378a m30941d(AbstractC7405e abstractC7405e, AbstractC4770a abstractC4770a, Rational rational) {
        InterfaceC8442a2.a aVarMo30950d = abstractC7405e.mo30950d();
        return (AbstractC6378a) (aVarMo30950d != null ? new C7406f(abstractC4770a, aVarMo30950d, rational) : new C7407g(abstractC4770a, rational)).get();
    }

    /* JADX INFO: renamed from: e */
    public static int m30942e(AbstractC4770a abstractC4770a) {
        int iMo22621e = abstractC4770a.mo22621e();
        if (iMo22621e == -1) {
            C5555r1.m25289a("AudioConfigUtil", "Using default AUDIO source: 5");
            return 5;
        }
        C5555r1.m25289a("AudioConfigUtil", "Using provided AUDIO source: " + iMo22621e);
        return iMo22621e;
    }

    /* JADX INFO: renamed from: f */
    public static int m30943f(AbstractC4770a abstractC4770a) {
        int iMo22622f = abstractC4770a.mo22622f();
        if (iMo22622f == -1) {
            C5555r1.m25289a("AudioConfigUtil", "Using default AUDIO source format: 2");
            return 2;
        }
        C5555r1.m25289a("AudioConfigUtil", "Using provided AUDIO source format: " + iMo22622f);
        return iMo22622f;
    }

    /* JADX INFO: renamed from: g */
    public static CaptureEncodeRates m30944g(Range<Integer> range, int i10, int i11, int i12, Rational rational) {
        int iM30946i;
        int iM30969c;
        if (rational == null) {
            iM30946i = m30946i(range, i11, i12, i10);
            iM30969c = iM30946i;
        } else {
            Range<Integer> rangeCreate = AbstractC4770a.f19118b;
            if (!range.equals(rangeCreate)) {
                rangeCreate = Range.create(Integer.valueOf(C7411k.m30968b(((Integer) range.getLower()).intValue(), rational)), Integer.valueOf(C7411k.m30968b(((Integer) range.getUpper()).intValue(), rational)));
            }
            iM30946i = m30946i(rangeCreate, i11, i12, C7411k.m30968b(i10, rational));
            iM30969c = C7411k.m30969c(iM30946i, rational);
        }
        C5555r1.m25289a("AudioConfigUtil", String.format(Locale.ENGLISH, "Resolved capture/encode sample rate %dHz/%dHz, [target sample rate range: %s, target sample rate: %d, channel count: %d, source format: %d, capture to encode sample rate ratio: %s]", Integer.valueOf(iM30946i), Integer.valueOf(iM30969c), range, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), rational));
        return new CaptureEncodeRates(iM30946i, iM30969c);
    }

    /* JADX INFO: renamed from: h */
    public static int m30945h(int i10, int i11, int i12, int i13, int i14, Range<Integer> range) {
        int iDoubleValue = (int) (((double) i10) * new Rational(i11, i12).doubleValue() * new Rational(i13, i14).doubleValue());
        String str = C5555r1.m25294f("AudioConfigUtil") ? String.format("Base Bitrate(%dbps) * Channel Count Ratio(%d / %d) * Sample Rate Ratio(%d / %d) = %d", Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(iDoubleValue)) : BuildConfig.FLAVOR;
        if (!AbstractC4770a.f19117a.equals(range)) {
            Integer num = (Integer) range.clamp(Integer.valueOf(iDoubleValue));
            iDoubleValue = num.intValue();
            if (C5555r1.m25294f("AudioConfigUtil")) {
                str = str + String.format("\nClamped to range %s -> %dbps", range, num);
            }
        }
        C5555r1.m25289a("AudioConfigUtil", str);
        return iDoubleValue;
    }

    /* JADX INFO: renamed from: i */
    public static int m30946i(Range<Integer> range, int i10, int i11, final int i12) {
        ArrayList arrayList = null;
        int i13 = 0;
        int iIntValue = i12;
        while (true) {
            if (!range.contains(Integer.valueOf(iIntValue))) {
                C5555r1.m25289a("AudioConfigUtil", "Sample rate " + iIntValue + "Hz is not in target range " + range);
            } else {
                if (C6396n.m27445o(iIntValue, i10, i11)) {
                    return iIntValue;
                }
                C5555r1.m25289a("AudioConfigUtil", "Sample rate " + iIntValue + "Hz is not supported by audio source with channel count " + i10 + " and source format " + i11);
            }
            if (arrayList == null) {
                C5555r1.m25289a("AudioConfigUtil", "Trying common sample rates in proximity order to target " + i12 + "Hz");
                arrayList = new ArrayList(AbstractC6378a.f24703a);
                Collections.sort(arrayList, new Comparator() { // from class: l1.a
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return C7402b.m30938a(i12, (Integer) obj, (Integer) obj2);
                    }
                });
            }
            if (i13 >= arrayList.size()) {
                C5555r1.m25289a("AudioConfigUtil", "No sample rate found in target range or supported by audio source. Falling back to default sample rate of 44100Hz");
                return 44100;
            }
            iIntValue = ((Integer) arrayList.get(i13)).intValue();
            i13++;
        }
    }
}
