package sr;

import com.github.luben.zstd.BuildConfig;
import cu.C3457a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p397qr.Option;
import p634zt.C13941i;
import p634zt.C13951s;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7297c0;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: sr.f */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u00020\u0006*\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0011\u0010\n\u001a\u00020\u0006*\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012*\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u0004*\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\u0006\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0019R\u0017\u0010$\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001b\u0010!\u001a\u0004\b\"\u0010#R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010&R\u0014\u0010)\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(¨\u0006*"}, m29992d2 = {"Lsr/f;", BuildConfig.FLAVOR, "<init>", "()V", "Lqr/l4;", "option", BuildConfig.FLAVOR, "i", "(Lqr/l4;)Ljava/lang/String;", "e", "h", "countryCode", "g", "(Ljava/lang/String;)Lqr/l4;", "inputNumber", "Lsr/m;", "k", "(Ljava/lang/String;)Lsr/m;", BuildConfig.FLAVOR, "l", "(Lqr/l4;)Ljava/util/List;", "Lsr/d;", "m", "(Lsr/d;)Lqr/l4;", "d", "()Ljava/util/List;", "candidate", "c", "(Ljava/lang/String;)Ljava/util/List;", "b", "Lzt/h;", "f", "countryOptions", "Lsr/d;", "j", "()Lsr/d;", "usCountryCodeMetadata", BuildConfig.FLAVOR, "Ljava/util/Map;", "countryCodeToCountryMetadata", "Lqr/l4;", "DEFAULT_COUNTRY_OPTION", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11098f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11098f f41140a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC13940h countryOptions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final CountryCodeMetadata usCountryCodeMetadata;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Map<String, CountryCodeMetadata> countryCodeToCountryMetadata;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Option DEFAULT_COUNTRY_OPTION;

    /* JADX INFO: renamed from: sr.f$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a(((Option) t8).getText(), ((Option) t10).getText());
        }
    }

    static {
        C11098f c11098f = new C11098f();
        f41140a = c11098f;
        countryOptions = C13941i.m52686a(new Function0() { // from class: sr.e
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11098f.m43691b();
            }
        });
        CountryCodeMetadata countryCodeMetadata = new CountryCodeMetadata("+1", "US", "(###) ###-####", null, 8, null);
        usCountryCodeMetadata = countryCodeMetadata;
        countryCodeToCountryMetadata = C7211k0.m30120m(C13951s.m52708a("US", countryCodeMetadata), C13951s.m52708a("CA", new CountryCodeMetadata("+1", "CA", "(###) ###-####", null, 8, null)), C13951s.m52708a("AG", new CountryCodeMetadata("+1", "AG", "(###) ###-####", null, 8, null)), C13951s.m52708a("AS", new CountryCodeMetadata("+1", "AS", "(###) ###-####", null, 8, null)), C13951s.m52708a("AI", new CountryCodeMetadata("+1", "AI", "(###) ###-####", null, 8, null)), C13951s.m52708a("BB", new CountryCodeMetadata("+1", "BB", "(###) ###-####", null, 8, null)), C13951s.m52708a("BM", new CountryCodeMetadata("+1", "BM", "(###) ###-####", null, 8, null)), C13951s.m52708a("BS", new CountryCodeMetadata("+1", "BS", "(###) ###-####", null, 8, null)), C13951s.m52708a("DM", new CountryCodeMetadata("+1", "DM", "(###) ###-####", null, 8, null)), C13951s.m52708a("DO", new CountryCodeMetadata("+1", "DO", "(###) ###-####", null, 8, null)), C13951s.m52708a("GD", new CountryCodeMetadata("+1", "GD", "(###) ###-####", null, 8, null)), C13951s.m52708a("GU", new CountryCodeMetadata("+1", "GU", "(###) ###-####", null, 8, null)), C13951s.m52708a("JM", new CountryCodeMetadata("+1", "JM", "(###) ###-####", null, 8, null)), C13951s.m52708a("KN", new CountryCodeMetadata("+1", "KN", "(###) ###-####", null, 8, null)), C13951s.m52708a("KY", new CountryCodeMetadata("+1", "KY", "(###) ###-####", null, 8, null)), C13951s.m52708a("LC", new CountryCodeMetadata("+1", "LC", "(###) ###-####", null, 8, null)), C13951s.m52708a("MP", new CountryCodeMetadata("+1", "MP", "(###) ###-####", null, 8, null)), C13951s.m52708a("MS", new CountryCodeMetadata("+1", "MS", "(###) ###-####", null, 8, null)), C13951s.m52708a("PR", new CountryCodeMetadata("+1", "PR", "(###) ###-####", null, 8, null)), C13951s.m52708a("SX", new CountryCodeMetadata("+1", "SX", "(###) ###-####", null, 8, null)), C13951s.m52708a("TC", new CountryCodeMetadata("+1", "TC", "(###) ###-####", null, 8, null)), C13951s.m52708a("TT", new CountryCodeMetadata("+1", "TT", "(###) ###-####", null, 8, null)), C13951s.m52708a("VC", new CountryCodeMetadata("+1", "VC", "(###) ###-####", null, 8, null)), C13951s.m52708a("VG", new CountryCodeMetadata("+1", "VG", "(###) ###-####", null, 8, null)), C13951s.m52708a("VI", new CountryCodeMetadata("+1", "VI", "(###) ###-####", null, 8, null)), C13951s.m52708a("EG", new CountryCodeMetadata("+20", "EG", "### ### ####", null, 8, null)), C13951s.m52708a("SS", new CountryCodeMetadata("+211", "SS", "### ### ###", null, 8, null)), C13951s.m52708a("MA", new CountryCodeMetadata("+212", "MA", "###-######", null, 8, null)), C13951s.m52708a("EH", new CountryCodeMetadata("+212", "EH", "###-######", null, 8, null)), C13951s.m52708a("DZ", new CountryCodeMetadata("+213", "DZ", "### ## ## ##", null, 8, null)), C13951s.m52708a("TN", new CountryCodeMetadata("+216", "TN", "## ### ###", null, 8, null)), C13951s.m52708a("LY", new CountryCodeMetadata("+218", "LY", "##-#######", null, 8, null)), C13951s.m52708a("GM", new CountryCodeMetadata("+220", "GM", "### ####", null, 8, null)), C13951s.m52708a("SN", new CountryCodeMetadata("+221", "SN", "## ### ## ##", null, 8, null)), C13951s.m52708a("MR", new CountryCodeMetadata("+222", "MR", "## ## ## ##", null, 8, null)), C13951s.m52708a("ML", new CountryCodeMetadata("+223", "ML", "## ## ## ##", null, 8, null)), C13951s.m52708a("GN", new CountryCodeMetadata("+224", "GN", "### ## ## ##", null, 8, null)), C13951s.m52708a("CI", new CountryCodeMetadata("+225", "CI", "## ## ## ##", null, 8, null)), C13951s.m52708a("BF", new CountryCodeMetadata("+226", "BF", "## ## ## ##", null, 8, null)), C13951s.m52708a("NE", new CountryCodeMetadata("+227", "NE", "## ## ## ##", null, 8, null)), C13951s.m52708a("TG", new CountryCodeMetadata("+228", "TG", "## ## ## ##", null, 8, null)), C13951s.m52708a("BJ", new CountryCodeMetadata("+229", "BJ", "## ## ## ##", null, 8, null)), C13951s.m52708a("MU", new CountryCodeMetadata("+230", "MU", "#### ####", null, 8, null)), C13951s.m52708a("LR", new CountryCodeMetadata("+231", "LR", "### ### ###", null, 8, null)), C13951s.m52708a("SL", new CountryCodeMetadata("+232", "SL", "## ######", null, 8, null)), C13951s.m52708a("GH", new CountryCodeMetadata("+233", "GH", "## ### ####", null, 8, null)), C13951s.m52708a("NG", new CountryCodeMetadata("+234", "NG", "### ### ####", null, 8, null)), C13951s.m52708a("TD", new CountryCodeMetadata("+235", "TD", "## ## ## ##", null, 8, null)), C13951s.m52708a("CF", new CountryCodeMetadata("+236", "CF", "## ## ## ##", null, 8, null)), C13951s.m52708a("CM", new CountryCodeMetadata("+237", "CM", "## ## ## ##", null, 8, null)), C13951s.m52708a("CV", new CountryCodeMetadata("+238", "CV", "### ## ##", null, 8, null)), C13951s.m52708a("ST", new CountryCodeMetadata("+239", "ST", "### ####", null, 8, null)), C13951s.m52708a("GQ", new CountryCodeMetadata("+240", "GQ", "### ### ###", null, 8, null)), C13951s.m52708a("GA", new CountryCodeMetadata("+241", "GA", "## ## ## ##", null, 8, null)), C13951s.m52708a("CG", new CountryCodeMetadata("+242", "CG", "## ### ####", null, 8, null)), C13951s.m52708a("CD", new CountryCodeMetadata("+243", "CD", "### ### ###", null, 8, null)), C13951s.m52708a("AO", new CountryCodeMetadata("+244", "AO", "### ### ###", null, 8, null)), C13951s.m52708a("GW", new CountryCodeMetadata("+245", "GW", "### ####", null, 8, null)), C13951s.m52708a("IO", new CountryCodeMetadata("+246", "IO", "### ####", null, 8, null)), C13951s.m52708a("AC", new CountryCodeMetadata("+247", "AC", null, null, 12, null)), C13951s.m52708a("SC", new CountryCodeMetadata("+248", "SC", "# ### ###", null, 8, null)), C13951s.m52708a("RW", new CountryCodeMetadata("+250", "RW", "### ### ###", null, 8, null)), C13951s.m52708a("ET", new CountryCodeMetadata("+251", "ET", "## ### ####", null, 8, null)), C13951s.m52708a("SO", new CountryCodeMetadata("+252", "SO", "## #######", null, 8, null)), C13951s.m52708a("DJ", new CountryCodeMetadata("+253", "DJ", "## ## ## ##", null, 8, null)), C13951s.m52708a("KE", new CountryCodeMetadata("+254", "KE", "## #######", null, 8, null)), C13951s.m52708a("TZ", new CountryCodeMetadata("+255", "TZ", "### ### ###", null, 8, null)), C13951s.m52708a("UG", new CountryCodeMetadata("+256", "UG", "### ######", null, 8, null)), C13951s.m52708a("BI", new CountryCodeMetadata("+257", "BI", "## ## ## ##", null, 8, null)), C13951s.m52708a("MZ", new CountryCodeMetadata("+258", "MZ", "## ### ####", null, 8, null)), C13951s.m52708a("ZM", new CountryCodeMetadata("+260", "ZM", "## #######", null, 8, null)), C13951s.m52708a("MG", new CountryCodeMetadata("+261", "MG", "## ## ### ##", null, 8, null)), C13951s.m52708a("RE", new CountryCodeMetadata("+262", "RE", null, null, 12, null)), C13951s.m52708a("TF", new CountryCodeMetadata("+262", "TF", null, null, 12, null)), C13951s.m52708a("YT", new CountryCodeMetadata("+262", "YT", "### ## ## ##", null, 8, null)), C13951s.m52708a("ZW", new CountryCodeMetadata("+263", "ZW", "## ### ####", null, 8, null)), C13951s.m52708a("NA", new CountryCodeMetadata("+264", "NA", "## ### ####", null, 8, null)), C13951s.m52708a("MW", new CountryCodeMetadata("+265", "MW", "### ## ## ##", null, 8, null)), C13951s.m52708a("LS", new CountryCodeMetadata("+266", "LS", "#### ####", null, 8, null)), C13951s.m52708a("BW", new CountryCodeMetadata("+267", "BW", "## ### ###", null, 8, null)), C13951s.m52708a("SZ", new CountryCodeMetadata("+268", "SZ", "#### ####", null, 8, null)), C13951s.m52708a("KM", new CountryCodeMetadata("+269", "KM", "### ## ##", null, 8, null)), C13951s.m52708a("ZA", new CountryCodeMetadata("+27", "ZA", "## ### ####", null, 8, null)), C13951s.m52708a("SH", new CountryCodeMetadata("+290", "SH", null, null, 12, null)), C13951s.m52708a("TA", new CountryCodeMetadata("+290", "TA", null, null, 12, null)), C13951s.m52708a("ER", new CountryCodeMetadata("+291", "ER", "# ### ###", null, 8, null)), C13951s.m52708a("AW", new CountryCodeMetadata("+297", "AW", "### ####", null, 8, null)), C13951s.m52708a("FO", new CountryCodeMetadata("+298", "FO", "######", null, 8, null)), C13951s.m52708a("GL", new CountryCodeMetadata("+299", "GL", "## ## ##", null, 8, null)), C13951s.m52708a("GR", new CountryCodeMetadata("+30", "GR", "### ### ####", null, 8, null)), C13951s.m52708a("NL", new CountryCodeMetadata("+31", "NL", "# ########", null, 8, null)), C13951s.m52708a("BE", new CountryCodeMetadata("+32", "BE", "### ## ## ##", null, 8, null)), C13951s.m52708a("FR", new CountryCodeMetadata("+33", "FR", "# ## ## ## ##", null, 8, null)), C13951s.m52708a("ES", new CountryCodeMetadata("+34", "ES", "### ## ## ##", null, 8, null)), C13951s.m52708a("GI", new CountryCodeMetadata("+350", "GI", "### #####", null, 8, null)), C13951s.m52708a("PT", new CountryCodeMetadata("+351", "PT", "### ### ###", null, 8, null)), C13951s.m52708a("LU", new CountryCodeMetadata("+352", "LU", "## ## ## ###", null, 8, null)), C13951s.m52708a("IE", new CountryCodeMetadata("+353", "IE", "## ### ####", null, 8, null)), C13951s.m52708a("IS", new CountryCodeMetadata("+354", "IS", "### ####", null, 8, null)), C13951s.m52708a("AL", new CountryCodeMetadata("+355", "AL", "## ### ####", null, 8, null)), C13951s.m52708a("MT", new CountryCodeMetadata("+356", "MT", "#### ####", null, 8, null)), C13951s.m52708a("CY", new CountryCodeMetadata("+357", "CY", "## ######", null, 8, null)), C13951s.m52708a("FI", new CountryCodeMetadata("+358", "FI", "## ### ## ##", null, 8, null)), C13951s.m52708a("AX", new CountryCodeMetadata("+358", "AX", null, null, 12, null)), C13951s.m52708a("BG", new CountryCodeMetadata("+359", "BG", "### ### ##", null, 8, null)), C13951s.m52708a("HU", new CountryCodeMetadata("+36", "HU", "## ### ####", null, 8, null)), C13951s.m52708a("LT", new CountryCodeMetadata("+370", "LT", "### #####", null, 8, null)), C13951s.m52708a("LV", new CountryCodeMetadata("+371", "LV", "## ### ###", null, 8, null)), C13951s.m52708a("EE", new CountryCodeMetadata("+372", "EE", "#### ####", null, 8, null)), C13951s.m52708a("MD", new CountryCodeMetadata("+373", "MD", "### ## ###", null, 8, null)), C13951s.m52708a("AM", new CountryCodeMetadata("+374", "AM", "## ######", null, 8, null)), C13951s.m52708a("BY", new CountryCodeMetadata("+375", "BY", "## ###-##-##", null, 8, null)), C13951s.m52708a("AD", new CountryCodeMetadata("+376", "AD", "### ###", null, 8, null)), C13951s.m52708a("MC", new CountryCodeMetadata("+377", "MC", "# ## ## ## ##", null, 8, null)), C13951s.m52708a("SM", new CountryCodeMetadata("+378", "SM", "## ## ## ##", null, 8, null)), C13951s.m52708a("VA", new CountryCodeMetadata("+379", "VA", null, null, 12, null)), C13951s.m52708a("UA", new CountryCodeMetadata("+380", "UA", "## ### ####", null, 8, null)), C13951s.m52708a("RS", new CountryCodeMetadata("+381", "RS", "## #######", null, 8, null)), C13951s.m52708a("ME", new CountryCodeMetadata("+382", "ME", "## ### ###", null, 8, null)), C13951s.m52708a("XK", new CountryCodeMetadata("+383", "XK", "## ### ###", null, 8, null)), C13951s.m52708a("HR", new CountryCodeMetadata("+385", "HR", "## ### ####", null, 8, null)), C13951s.m52708a("SI", new CountryCodeMetadata("+386", "SI", "## ### ###", null, 8, null)), C13951s.m52708a("BA", new CountryCodeMetadata("+387", "BA", "## ###-###", null, 8, null)), C13951s.m52708a("MK", new CountryCodeMetadata("+389", "MK", "## ### ###", null, 8, null)), C13951s.m52708a("IT", new CountryCodeMetadata("+39", "IT", "## #### ####", null, 8, null)), C13951s.m52708a("RO", new CountryCodeMetadata("+40", "RO", "## ### ####", null, 8, null)), C13951s.m52708a("CH", new CountryCodeMetadata("+41", "CH", "## ### ## ##", null, 8, null)), C13951s.m52708a("CZ", new CountryCodeMetadata("+420", "CZ", "### ### ###", null, 8, null)), C13951s.m52708a("SK", new CountryCodeMetadata("+421", "SK", "### ### ###", null, 8, null)), C13951s.m52708a("LI", new CountryCodeMetadata("+423", "LI", "### ### ###", null, 8, null)), C13951s.m52708a("AT", new CountryCodeMetadata("+43", "AT", "### ######", null, 8, null)), C13951s.m52708a("GB", new CountryCodeMetadata("+44", "GB", "#### ######", null, 8, null)), C13951s.m52708a("GG", new CountryCodeMetadata("+44", "GG", "#### ######", null, 8, null)), C13951s.m52708a("JE", new CountryCodeMetadata("+44", "JE", "#### ######", null, 8, null)), C13951s.m52708a("IM", new CountryCodeMetadata("+44", "IM", "#### ######", null, 8, null)), C13951s.m52708a("DK", new CountryCodeMetadata("+45", "DK", "## ## ## ##", null, 8, null)), C13951s.m52708a("SE", new CountryCodeMetadata("+46", "SE", "##-### ## ##", null, 8, null)), C13951s.m52708a("NO", new CountryCodeMetadata("+47", "NO", "### ## ###", null, 8, null)), C13951s.m52708a("BV", new CountryCodeMetadata("+47", "BV", null, null, 12, null)), C13951s.m52708a("SJ", new CountryCodeMetadata("+47", "SJ", "## ## ## ##", null, 8, null)), C13951s.m52708a("PL", new CountryCodeMetadata("+48", "PL", "## ### ## ##", null, 8, null)), C13951s.m52708a("DE", new CountryCodeMetadata("+49", "DE", "### #######", null, 8, null)), C13951s.m52708a("FK", new CountryCodeMetadata("+500", "FK", null, null, 12, null)), C13951s.m52708a("GS", new CountryCodeMetadata("+500", "GS", null, null, 12, null)), C13951s.m52708a("BZ", new CountryCodeMetadata("+501", "BZ", "###-####", null, 8, null)), C13951s.m52708a("GT", new CountryCodeMetadata("+502", "GT", "#### ####", null, 8, null)), C13951s.m52708a("SV", new CountryCodeMetadata("+503", "SV", "#### ####", null, 8, null)), C13951s.m52708a("HN", new CountryCodeMetadata("+504", "HN", "####-####", null, 8, null)), C13951s.m52708a("NI", new CountryCodeMetadata("+505", "NI", "#### ####", null, 8, null)), C13951s.m52708a("CR", new CountryCodeMetadata("+506", "CR", "#### ####", null, 8, null)), C13951s.m52708a("PA", new CountryCodeMetadata("+507", "PA", "####-####", null, 8, null)), C13951s.m52708a("PM", new CountryCodeMetadata("+508", "PM", "## ## ##", null, 8, null)), C13951s.m52708a("HT", new CountryCodeMetadata("+509", "HT", "## ## ####", null, 8, null)), C13951s.m52708a("PE", new CountryCodeMetadata("+51", "PE", "### ### ###", null, 8, null)), C13951s.m52708a("MX", new CountryCodeMetadata("+52", "MX", "### ### ####", null, 8, null)), C13951s.m52708a("AR", new CountryCodeMetadata("+54", "AR", "## ##-####-####", null, 8, null)), C13951s.m52708a("BR", new CountryCodeMetadata("+55", "BR", "## #####-####", null, 8, null)), C13951s.m52708a("CL", new CountryCodeMetadata("+56", "CL", "# #### ####", null, 8, null)), C13951s.m52708a("CO", new CountryCodeMetadata("+57", "CO", "### #######", null, 8, null)), C13951s.m52708a("VE", new CountryCodeMetadata("+58", "VE", "###-#######", null, 8, null)), C13951s.m52708a("BL", new CountryCodeMetadata("+590", "BL", "### ## ## ##", null, 8, null)), C13951s.m52708a("MF", new CountryCodeMetadata("+590", "MF", null, null, 12, null)), C13951s.m52708a("GP", new CountryCodeMetadata("+590", "GP", "### ## ## ##", null, 8, null)), C13951s.m52708a("BO", new CountryCodeMetadata("+591", "BO", "########", null, 8, null)), C13951s.m52708a("GY", new CountryCodeMetadata("+592", "GY", "### ####", null, 8, null)), C13951s.m52708a("EC", new CountryCodeMetadata("+593", "EC", "## ### ####", null, 8, null)), C13951s.m52708a("GF", new CountryCodeMetadata("+594", "GF", "### ## ## ##", null, 8, null)), C13951s.m52708a("PY", new CountryCodeMetadata("+595", "PY", "## #######", null, 8, null)), C13951s.m52708a("MQ", new CountryCodeMetadata("+596", "MQ", "### ## ## ##", null, 8, null)), C13951s.m52708a("SR", new CountryCodeMetadata("+597", "SR", "###-####", null, 8, null)), C13951s.m52708a("UY", new CountryCodeMetadata("+598", "UY", "#### ####", null, 8, null)), C13951s.m52708a("CW", new CountryCodeMetadata("+599", "CW", "# ### ####", null, 8, null)), C13951s.m52708a("BQ", new CountryCodeMetadata("+599", "BQ", "### ####", null, 8, null)), C13951s.m52708a("MY", new CountryCodeMetadata("+60", "MY", "##-### ####", null, 8, null)), C13951s.m52708a("AU", new CountryCodeMetadata("+61", "AU", "### ### ###", null, 8, null)), C13951s.m52708a("ID", new CountryCodeMetadata("+62", "ID", "###-###-###", null, 8, null)), C13951s.m52708a("PH", new CountryCodeMetadata("+63", "PH", "#### ######", null, 8, null)), C13951s.m52708a("NZ", new CountryCodeMetadata("+64", "NZ", "## ### ####", null, 8, null)), C13951s.m52708a("SG", new CountryCodeMetadata("+65", "SG", "#### ####", null, 8, null)), C13951s.m52708a("TH", new CountryCodeMetadata("+66", "TH", "## ### ####", null, 8, null)), C13951s.m52708a("TL", new CountryCodeMetadata("+670", "TL", "#### ####", null, 8, null)), C13951s.m52708a("AQ", new CountryCodeMetadata("+672", "AQ", "## ####", null, 8, null)), C13951s.m52708a("BN", new CountryCodeMetadata("+673", "BN", "### ####", null, 8, null)), C13951s.m52708a("NR", new CountryCodeMetadata("+674", "NR", "### ####", null, 8, null)), C13951s.m52708a("PG", new CountryCodeMetadata("+675", "PG", "### ####", null, 8, null)), C13951s.m52708a("TO", new CountryCodeMetadata("+676", "TO", "### ####", null, 8, null)), C13951s.m52708a("SB", new CountryCodeMetadata("+677", "SB", "### ####", null, 8, null)), C13951s.m52708a("VU", new CountryCodeMetadata("+678", "VU", "### ####", null, 8, null)), C13951s.m52708a("FJ", new CountryCodeMetadata("+679", "FJ", "### ####", null, 8, null)), C13951s.m52708a("WF", new CountryCodeMetadata("+681", "WF", "## ## ##", null, 8, null)), C13951s.m52708a("CK", new CountryCodeMetadata("+682", "CK", "## ###", null, 8, null)), C13951s.m52708a("NU", new CountryCodeMetadata("+683", "NU", null, null, 12, null)), C13951s.m52708a("WS", new CountryCodeMetadata("+685", "WS", null, null, 12, null)), C13951s.m52708a("KI", new CountryCodeMetadata("+686", "KI", null, null, 12, null)), C13951s.m52708a("NC", new CountryCodeMetadata("+687", "NC", "########", null, 8, null)), C13951s.m52708a("TV", new CountryCodeMetadata("+688", "TV", null, null, 12, null)), C13951s.m52708a("PF", new CountryCodeMetadata("+689", "PF", "## ## ##", null, 8, null)), C13951s.m52708a("TK", new CountryCodeMetadata("+690", "TK", null, null, 12, null)), C13951s.m52708a("RU", new CountryCodeMetadata("+7", "RU", "### ###-##-##", null, 8, null)), C13951s.m52708a("KZ", new CountryCodeMetadata("+7", "KZ", null, null, 12, null)), C13951s.m52708a("JP", new CountryCodeMetadata("+81", "JP", "##-####-####", null, 8, null)), C13951s.m52708a("KR", new CountryCodeMetadata("+82", "KR", "##-####-####", null, 8, null)), C13951s.m52708a("VN", new CountryCodeMetadata("+84", "VN", "## ### ## ##", null, 8, null)), C13951s.m52708a("HK", new CountryCodeMetadata("+852", "HK", "#### ####", null, 8, null)), C13951s.m52708a("MO", new CountryCodeMetadata("+853", "MO", "#### ####", null, 8, null)), C13951s.m52708a("KH", new CountryCodeMetadata("+855", "KH", "## ### ###", null, 8, null)), C13951s.m52708a("LA", new CountryCodeMetadata("+856", "LA", "## ## ### ###", null, 8, null)), C13951s.m52708a("CN", new CountryCodeMetadata("+86", "CN", "### #### ####", null, 8, null)), C13951s.m52708a("PN", new CountryCodeMetadata("+872", "PN", null, null, 12, null)), C13951s.m52708a("BD", new CountryCodeMetadata("+880", "BD", "####-######", null, 8, null)), C13951s.m52708a("TW", new CountryCodeMetadata("+886", "TW", "### ### ###", null, 8, null)), C13951s.m52708a("TR", new CountryCodeMetadata("+90", "TR", "### ### ####", null, 8, null)), C13951s.m52708a("IN", new CountryCodeMetadata("+91", "IN", "## ## ######", null, 8, null)), C13951s.m52708a("PK", new CountryCodeMetadata("+92", "PK", "### #######", null, 8, null)), C13951s.m52708a("AF", new CountryCodeMetadata("+93", "AF", "## ### ####", null, 8, null)), C13951s.m52708a("LK", new CountryCodeMetadata("+94", "LK", "## # ######", null, 8, null)), C13951s.m52708a("MM", new CountryCodeMetadata("+95", "MM", "# ### ####", null, 8, null)), C13951s.m52708a("MV", new CountryCodeMetadata("+960", "MV", "###-####", null, 8, null)), C13951s.m52708a("LB", new CountryCodeMetadata("+961", "LB", "## ### ###", null, 8, null)), C13951s.m52708a("JO", new CountryCodeMetadata("+962", "JO", "# #### ####", null, 8, null)), C13951s.m52708a("IQ", new CountryCodeMetadata("+964", "IQ", "### ### ####", null, 8, null)), C13951s.m52708a("KW", new CountryCodeMetadata("+965", "KW", "### #####", null, 8, null)), C13951s.m52708a("SA", new CountryCodeMetadata("+966", "SA", "## ### ####", null, 8, null)), C13951s.m52708a("YE", new CountryCodeMetadata("+967", "YE", "### ### ###", null, 8, null)), C13951s.m52708a("OM", new CountryCodeMetadata("+968", "OM", "#### ####", null, 8, null)), C13951s.m52708a("PS", new CountryCodeMetadata("+970", "PS", "### ### ###", null, 8, null)), C13951s.m52708a("AE", new CountryCodeMetadata("+971", "AE", "## ### ####", null, 8, null)), C13951s.m52708a("IL", new CountryCodeMetadata("+972", "IL", "##-###-####", null, 8, null)), C13951s.m52708a("BH", new CountryCodeMetadata("+973", "BH", "#### ####", null, 8, null)), C13951s.m52708a("QA", new CountryCodeMetadata("+974", "QA", "#### ####", null, 8, null)), C13951s.m52708a("BT", new CountryCodeMetadata("+975", "BT", "## ## ## ##", null, 8, null)), C13951s.m52708a("MN", new CountryCodeMetadata("+976", "MN", "#### ####", null, 8, null)), C13951s.m52708a("NP", new CountryCodeMetadata("+977", "NP", "###-#######", null, 8, null)), C13951s.m52708a("TJ", new CountryCodeMetadata("+992", "TJ", "### ## ####", null, 8, null)), C13951s.m52708a("TM", new CountryCodeMetadata("+993", "TM", "## ##-##-##", null, 8, null)), C13951s.m52708a("AZ", new CountryCodeMetadata("+994", "AZ", "## ### ## ##", null, 8, null)), C13951s.m52708a("GE", new CountryCodeMetadata("+995", "GE", "### ## ## ##", null, 8, null)), C13951s.m52708a("KG", new CountryCodeMetadata("+996", "KG", "### ### ###", null, 8, null)), C13951s.m52708a("UZ", new CountryCodeMetadata("+998", "UZ", "## ### ## ##", null, 8, null)));
        DEFAULT_COUNTRY_OPTION = c11098f.m43702m(countryCodeMetadata);
    }

    /* JADX INFO: renamed from: b */
    public static final List m43691b() {
        return f41140a.m43693d();
    }

    /* JADX INFO: renamed from: c */
    public final List<CountryCodeMetadata> m43692c(String candidate) {
        Collection<CountryCodeMetadata> collectionValues = countryCodeToCountryMetadata.values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (Intrinsics.m30301c(((CountryCodeMetadata) obj).getPrefix(), candidate)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final List<Option> m43693d() {
        Option optionM43702m = m43702m(usCountryCodeMetadata);
        Map<String, CountryCodeMetadata> map = countryCodeToCountryMetadata;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, CountryCodeMetadata> entry : map.entrySet()) {
            if (!Intrinsics.m30301c(entry.getKey(), optionM43702m.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(f41140a.m43702m((CountryCodeMetadata) ((Map.Entry) it.next()).getValue()));
        }
        return CollectionsKt.m30052w0(C7218o.m30201d(optionM43702m), CollectionsKt.m30007F0(arrayList, new a()));
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m43694e(@NotNull Option option) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        String upperCase = StringsKt.m30509n1((String) CollectionsKt.m30033d0(m43701l(option))).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final List<Option> m43695f() {
        return (List) countryOptions.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final Option m43696g(@Nullable String countryCode) {
        Option optionM43702m;
        if (countryCode == null || countryCode.length() != 2) {
            return DEFAULT_COUNTRY_OPTION;
        }
        String upperCase = countryCode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        CountryCodeMetadata countryCodeMetadata = countryCodeToCountryMetadata.get(upperCase);
        return (countryCodeMetadata == null || (optionM43702m = m43702m(countryCodeMetadata)) == null) ? DEFAULT_COUNTRY_OPTION : optionM43702m;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final String m43697h(@NotNull Option option) {
        Intrinsics.checkNotNullParameter(option, "<this>");
        return StringsKt.m30509n1((String) CollectionsKt.m30044o0(m43701l(option))).toString();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    @NotNull
    /* JADX INFO: renamed from: i */
    public final String m43698i(@NotNull Option option) {
        Intrinsics.checkNotNullParameter(option, "option");
        List listSplit$default = StringsKt.split$default(option.getText(), new String[]{" "}, false, 0, 6, null);
        String text = (String) CollectionsKt.m30035f0(listSplit$default, 0);
        if (text == null) {
            text = DEFAULT_COUNTRY_OPTION.getText();
        }
        String str = (String) CollectionsKt.m30045p0(listSplit$default);
        if (str == null) {
            str = BuildConfig.FLAVOR;
        } else {
            if (!C7318x.m30637T(str, "+", false, 2, null)) {
                str = null;
            }
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
        }
        return StringsKt.m30509n1(text + " " + str).toString();
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    public final CountryCodeMetadata m43699j() {
        return usCountryCodeMetadata;
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final PhoneNumberInfo m43700k(@NotNull String inputNumber) {
        Object next;
        String countryCode;
        String country;
        Intrinsics.checkNotNullParameter(inputNumber, "inputNumber");
        String string = StringsKt.m30509n1(inputNumber).toString();
        if (!C7318x.m30637T(string, "+", false, 2, null)) {
            string = "+" + string;
        }
        String countryCode2 = usCountryCodeMetadata.getCountryCode();
        for (int i10 = 4; 1 < i10; i10--) {
            if (string.length() >= i10) {
                String strSubstring = string.substring(0, i10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                List<CountryCodeMetadata> listM43692c = m43692c(strSubstring);
                if (!listM43692c.isEmpty()) {
                    if (listM43692c.size() != 1) {
                        Iterator<T> it = listM43692c.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            countryCode = ((CountryCodeMetadata) next).getCountryCode();
                            country = Locale.getDefault().getCountry();
                            Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
                        } while (!countryCode.contentEquals(country));
                        CountryCodeMetadata countryCodeMetadata = (CountryCodeMetadata) next;
                        if (countryCodeMetadata != null && (countryCode2 = countryCodeMetadata.getCountryCode()) != null) {
                            break;
                        }
                        countryCode2 = ((CountryCodeMetadata) CollectionsKt.m30033d0(listM43692c)).getCountryCode();
                        break;
                    }
                    countryCode2 = listM43692c.get(0).getCountryCode();
                    break;
                }
            }
        }
        CountryCodeMetadata countryCodeMetadata2 = countryCodeToCountryMetadata.get(countryCode2);
        String prefix = countryCodeMetadata2 != null ? countryCodeMetadata2.getPrefix() : null;
        return (prefix == null || prefix.length() == 0) ? new PhoneNumberInfo(countryCode2, StringsKt.m30509n1(C7297c0.m30538s1(string, 1)).toString()) : new PhoneNumberInfo(countryCode2, StringsKt.m30509n1(C7297c0.m30538s1(string, prefix.length())).toString());
    }

    /* JADX INFO: renamed from: l */
    public final List<String> m43701l(Option option) {
        return StringsKt.split$default(StringsKt.m30509n1(option.getValue()).toString(), new String[]{" "}, false, 0, 6, null);
    }

    /* JADX INFO: renamed from: m */
    public final Option m43702m(CountryCodeMetadata countryCodeMetadata) {
        String strM43688d = countryCodeMetadata.m43688d();
        String upperCase = countryCodeMetadata.getCountryCode().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return new Option(strM43688d, upperCase + " " + countryCodeMetadata.getPrefix(), null, 4, null);
    }
}
