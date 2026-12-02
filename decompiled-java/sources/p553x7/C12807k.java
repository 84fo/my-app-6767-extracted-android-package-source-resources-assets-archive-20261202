package p553x7;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.share.attribution.RequestError;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.roblox.client.pushnotification.p051v2.model.PayloadNotificationChannel;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: x7.k */
/* JADX INFO: loaded from: classes.dex */
public class C12807k {

    /* JADX INFO: renamed from: d */
    public int f46890d;

    /* JADX INFO: renamed from: a */
    public C12803g f46887a = null;

    /* JADX INFO: renamed from: b */
    public C12803g.j0 f46888b = null;

    /* JADX INFO: renamed from: c */
    public boolean f46889c = false;

    /* JADX INFO: renamed from: e */
    public boolean f46891e = false;

    /* JADX INFO: renamed from: f */
    public h f46892f = null;

    /* JADX INFO: renamed from: g */
    public StringBuilder f46893g = null;

    /* JADX INFO: renamed from: h */
    public boolean f46894h = false;

    /* JADX INFO: renamed from: i */
    public StringBuilder f46895i = null;

    /* JADX INFO: renamed from: x7.k$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46896a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f46897b;

        static {
            int[] iArr = new int[g.values().length];
            f46897b = iArr;
            try {
                iArr[g.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46897b[g.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46897b[g.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46897b[g.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46897b[g.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46897b[g.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46897b[g.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46897b[g.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46897b[g.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f46897b[g.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f46897b[g.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f46897b[g.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f46897b[g.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f46897b[g.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f46897b[g.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f46897b[g.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f46897b[g.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f46897b[g.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f46897b[g.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f46897b[g.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f46897b[g.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f46897b[g.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f46897b[g.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f46897b[g.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f46897b[g.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f46897b[g.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f46897b[g.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f46897b[g.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f46897b[g.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f46897b[g.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f46897b[g.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f46897b[g.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f46897b[g.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f46897b[g.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f46897b[g.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f46897b[g.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f46897b[g.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f46897b[g.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f46897b[g.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f46897b[g.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f46897b[g.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f46897b[g.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f46897b[g.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f46897b[g.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f46897b[g.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f46897b[g.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f46897b[g.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f46897b[g.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f46897b[g.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f46897b[g.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f46897b[g.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f46897b[g.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f46897b[g.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f46897b[g.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f46897b[g.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f46897b[g.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f46897b[g.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f46897b[g.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f46897b[g.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f46897b[g.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f46897b[g.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f46897b[g.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f46897b[g.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f46897b[g.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f46897b[g.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f46897b[g.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f46897b[g.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f46897b[g.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f46897b[g.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f46897b[g.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f46897b[g.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f46897b[g.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f46897b[g.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f46897b[g.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f46897b[g.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f46897b[g.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f46897b[g.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f46897b[g.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f46897b[g.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f46897b[g.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f46897b[g.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f46897b[g.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f46897b[g.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f46897b[g.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f46897b[g.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f46897b[g.image_rendering.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f46897b[g.viewBox.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f46897b[g.type.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                f46897b[g.media.ordinal()] = 89;
            } catch (NoSuchFieldError unused89) {
            }
            int[] iArr2 = new int[h.values().length];
            f46896a = iArr2;
            try {
                iArr2[h.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f46896a[h.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f46896a[h.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f46896a[h.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f46896a[h.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f46896a[h.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f46896a[h.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f46896a[h.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                f46896a[h.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f46896a[h.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                f46896a[h.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f46896a[h.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f46896a[h.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f46896a[h.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f46896a[h.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f46896a[h.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f46896a[h.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                f46896a[h.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f46896a[h.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                f46896a[h.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f46896a[h.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f46896a[h.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                f46896a[h.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f46896a[h.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f46896a[h.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f46896a[h.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f46896a[h.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f46896a[h.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                f46896a[h.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f46896a[h.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                f46896a[h.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused120) {
            }
        }
    }

    /* JADX INFO: renamed from: x7.k$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final Map<String, C12801e.a> f46898a;

        static {
            HashMap map = new HashMap(10);
            f46898a = map;
            map.put(PayloadNotificationChannel.SOUND_NONE, C12801e.a.none);
            map.put("xMinYMin", C12801e.a.xMinYMin);
            map.put("xMidYMin", C12801e.a.xMidYMin);
            map.put("xMaxYMin", C12801e.a.xMaxYMin);
            map.put("xMinYMid", C12801e.a.xMinYMid);
            map.put("xMidYMid", C12801e.a.xMidYMid);
            map.put("xMaxYMid", C12801e.a.xMaxYMid);
            map.put("xMinYMax", C12801e.a.xMinYMax);
            map.put("xMidYMax", C12801e.a.xMidYMax);
            map.put("xMaxYMax", C12801e.a.xMaxYMax);
        }

        /* JADX INFO: renamed from: a */
        public static C12801e.a m49039a(String str) {
            return f46898a.get(str);
        }
    }

    /* JADX INFO: renamed from: x7.k$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final Map<String, Integer> f46899a;

        static {
            HashMap map = new HashMap(47);
            f46899a = map;
            map.put("aliceblue", -984833);
            map.put("antiquewhite", -332841);
            map.put("aqua", -16711681);
            map.put("aquamarine", -8388652);
            map.put("azure", -983041);
            map.put("beige", -657956);
            map.put("bisque", -6972);
            map.put("black", -16777216);
            map.put("blanchedalmond", -5171);
            map.put("blue", -16776961);
            map.put("blueviolet", -7722014);
            map.put("brown", -5952982);
            map.put("burlywood", -2180985);
            map.put("cadetblue", -10510688);
            map.put("chartreuse", -8388864);
            map.put("chocolate", -2987746);
            map.put("coral", -32944);
            map.put("cornflowerblue", -10185235);
            map.put("cornsilk", -1828);
            map.put("crimson", -2354116);
            map.put("cyan", -16711681);
            map.put("darkblue", -16777077);
            map.put("darkcyan", -16741493);
            map.put("darkgoldenrod", -4684277);
            map.put("darkgray", -5658199);
            map.put("darkgreen", -16751616);
            map.put("darkgrey", -5658199);
            map.put("darkkhaki", -4343957);
            map.put("darkmagenta", -7667573);
            map.put("darkolivegreen", -11179217);
            map.put("darkorange", -29696);
            map.put("darkorchid", -6737204);
            map.put("darkred", -7667712);
            map.put("darksalmon", -1468806);
            map.put("darkseagreen", -7357297);
            map.put("darkslateblue", -12042869);
            map.put("darkslategray", -13676721);
            map.put("darkslategrey", -13676721);
            map.put("darkturquoise", -16724271);
            map.put("darkviolet", -7077677);
            map.put("deeppink", -60269);
            map.put("deepskyblue", -16728065);
            map.put("dimgray", -9868951);
            map.put("dimgrey", -9868951);
            map.put("dodgerblue", -14774017);
            map.put("firebrick", -5103070);
            map.put("floralwhite", -1296);
            map.put("forestgreen", -14513374);
            map.put("fuchsia", -65281);
            map.put("gainsboro", -2302756);
            map.put("ghostwhite", -460545);
            map.put("gold", -10496);
            map.put("goldenrod", -2448096);
            map.put("gray", -8355712);
            map.put("green", -16744448);
            map.put("greenyellow", -5374161);
            map.put("grey", -8355712);
            map.put("honeydew", -983056);
            map.put("hotpink", -38476);
            map.put("indianred", -3318692);
            map.put("indigo", -11861886);
            map.put("ivory", -16);
            map.put("khaki", -989556);
            map.put("lavender", -1644806);
            map.put("lavenderblush", -3851);
            map.put("lawngreen", -8586240);
            map.put("lemonchiffon", -1331);
            map.put("lightblue", -5383962);
            map.put("lightcoral", -1015680);
            map.put("lightcyan", -2031617);
            map.put("lightgoldenrodyellow", -329006);
            map.put("lightgray", -2894893);
            map.put("lightgreen", -7278960);
            map.put("lightgrey", -2894893);
            map.put("lightpink", -18751);
            map.put("lightsalmon", -24454);
            map.put("lightseagreen", -14634326);
            map.put("lightskyblue", -7876870);
            map.put("lightslategray", -8943463);
            map.put("lightslategrey", -8943463);
            map.put("lightsteelblue", -5192482);
            map.put("lightyellow", -32);
            map.put("lime", -16711936);
            map.put("limegreen", -13447886);
            map.put("linen", -331546);
            map.put("magenta", -65281);
            map.put("maroon", -8388608);
            map.put("mediumaquamarine", -10039894);
            map.put("mediumblue", -16777011);
            map.put("mediumorchid", -4565549);
            map.put("mediumpurple", -7114533);
            map.put("mediumseagreen", -12799119);
            map.put("mediumslateblue", -8689426);
            map.put("mediumspringgreen", -16713062);
            map.put("mediumturquoise", -12004916);
            map.put("mediumvioletred", -3730043);
            map.put("midnightblue", -15132304);
            map.put("mintcream", -655366);
            map.put("mistyrose", -6943);
            map.put("moccasin", -6987);
            map.put("navajowhite", -8531);
            map.put("navy", -16777088);
            map.put("oldlace", -133658);
            map.put("olive", -8355840);
            map.put("olivedrab", -9728477);
            map.put("orange", -23296);
            map.put("orangered", -47872);
            map.put("orchid", -2461482);
            map.put("palegoldenrod", -1120086);
            map.put("palegreen", -6751336);
            map.put("paleturquoise", -5247250);
            map.put("palevioletred", -2396013);
            map.put("papayawhip", -4139);
            map.put("peachpuff", -9543);
            map.put("peru", -3308225);
            map.put("pink", -16181);
            map.put("plum", -2252579);
            map.put("powderblue", -5185306);
            map.put("purple", -8388480);
            map.put("rebeccapurple", -10079335);
            map.put("red", -65536);
            map.put("rosybrown", -4419697);
            map.put("royalblue", -12490271);
            map.put("saddlebrown", -7650029);
            map.put("salmon", -360334);
            map.put("sandybrown", -744352);
            map.put("seagreen", -13726889);
            map.put("seashell", -2578);
            map.put("sienna", -6270419);
            map.put("silver", -4144960);
            map.put("skyblue", -7876885);
            map.put("slateblue", -9807155);
            map.put("slategray", -9404272);
            map.put("slategrey", -9404272);
            map.put("snow", -1286);
            map.put("springgreen", -16711809);
            map.put("steelblue", -12156236);
            map.put("tan", -2968436);
            map.put("teal", -16744320);
            map.put("thistle", -2572328);
            map.put("tomato", -40121);
            map.put("turquoise", -12525360);
            map.put("violet", -1146130);
            map.put("wheat", -663885);
            map.put("white", -1);
            map.put("whitesmoke", -657931);
            map.put("yellow", -256);
            map.put("yellowgreen", -6632142);
            map.put("transparent", 0);
        }

        /* JADX INFO: renamed from: a */
        public static Integer m49040a(String str) {
            return f46899a.get(str);
        }
    }

    /* JADX INFO: renamed from: x7.k$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        public static final Map<String, C12803g.p> f46900a;

        static {
            HashMap map = new HashMap(9);
            f46900a = map;
            C12803g.d1 d1Var = C12803g.d1.pt;
            map.put("xx-small", new C12803g.p(0.694f, d1Var));
            map.put("x-small", new C12803g.p(0.833f, d1Var));
            map.put("small", new C12803g.p(10.0f, d1Var));
            map.put("medium", new C12803g.p(12.0f, d1Var));
            map.put("large", new C12803g.p(14.4f, d1Var));
            map.put("x-large", new C12803g.p(17.3f, d1Var));
            map.put("xx-large", new C12803g.p(20.7f, d1Var));
            C12803g.d1 d1Var2 = C12803g.d1.percent;
            map.put("smaller", new C12803g.p(83.33f, d1Var2));
            map.put("larger", new C12803g.p(120.0f, d1Var2));
        }

        /* JADX INFO: renamed from: a */
        public static C12803g.p m49041a(String str) {
            return f46900a.get(str);
        }
    }

    /* JADX INFO: renamed from: x7.k$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public static final Map<String, Integer> f46901a;

        static {
            HashMap map = new HashMap(13);
            f46901a = map;
            map.put("normal", 400);
            map.put("bold", 700);
            map.put("bolder", 1);
            map.put("lighter", -1);
            map.put("100", 100);
            map.put("200", Integer.valueOf(MlKitException.CODE_SCANNER_UNAVAILABLE));
            map.put("300", Integer.valueOf(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE));
            map.put("400", 400);
            map.put("500", 500);
            map.put("600", 600);
            map.put("700", 700);
            map.put("800", 800);
            map.put("900", 900);
        }

        /* JADX INFO: renamed from: a */
        public static Integer m49042a(String str) {
            return f46901a.get(str);
        }
    }

    /* JADX INFO: renamed from: x7.k$f */
    public class f extends DefaultHandler2 {
        public f() {
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void characters(char[] cArr, int i10, int i11) {
            C12807k.this.m49012c1(new String(cArr, i10, i11));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endDocument() {
            C12807k.this.m49028o();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void endElement(String str, String str2, String str3) {
            C12807k.this.m49029p(str, str2, str3);
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void processingInstruction(String str, String str2) {
            C12807k.this.m49031r(str, C12807k.this.m49036x0(new i(str2)));
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startDocument() {
            C12807k.this.m49003W0();
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public void startElement(String str, String str2, String str3, Attributes attributes) throws C12806j {
            C12807k.this.m49005X0(str, str2, str3, attributes);
        }

        public /* synthetic */ f(C12807k c12807k, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: x7.k$g */
    public enum g {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;


        /* JADX INFO: renamed from: O0 */
        public static final Map<String, g> f46932O0 = new HashMap();

        static {
            for (g gVar : values()) {
                if (gVar == CLASS) {
                    f46932O0.put("class", gVar);
                } else if (gVar != UNSUPPORTED) {
                    f46932O0.put(gVar.name().replace('_', '-'), gVar);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static g m49043a(String str) {
            g gVar = f46932O0.get(str);
            return gVar != null ? gVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: renamed from: x7.k$h */
    public enum h {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;


        /* JADX INFO: renamed from: G */
        public static final Map<String, h> f47003G = new HashMap();

        static {
            for (h hVar : values()) {
                if (hVar == SWITCH) {
                    f47003G.put("switch", hVar);
                } else if (hVar != UNSUPPORTED) {
                    f47003G.put(hVar.name(), hVar);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public static h m49044a(String str) {
            h hVar = f47003G.get(str);
            return hVar != null ? hVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: renamed from: x7.k$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        public String f47031a;

        /* JADX INFO: renamed from: c */
        public int f47033c;

        /* JADX INFO: renamed from: b */
        public int f47032b = 0;

        /* JADX INFO: renamed from: d */
        public C12800d f47034d = new C12800d();

        public i(String str) {
            this.f47033c = 0;
            String strTrim = str.trim();
            this.f47031a = strTrim;
            this.f47033c = strTrim.length();
        }

        /* JADX INFO: renamed from: A */
        public void m49045A() {
            while (true) {
                int i10 = this.f47032b;
                if (i10 >= this.f47033c || !m49056k(this.f47031a.charAt(i10))) {
                    return;
                } else {
                    this.f47032b++;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public int m49046a() {
            int i10 = this.f47032b;
            int i11 = this.f47033c;
            if (i10 == i11) {
                return -1;
            }
            int i12 = i10 + 1;
            this.f47032b = i12;
            if (i12 < i11) {
                return this.f47031a.charAt(i12);
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public String m49047b() {
            int i10 = this.f47032b;
            while (!m49053h() && !m49056k(this.f47031a.charAt(this.f47032b))) {
                this.f47032b++;
            }
            String strSubstring = this.f47031a.substring(i10, this.f47032b);
            this.f47032b = i10;
            return strSubstring;
        }

        /* JADX INFO: renamed from: c */
        public Boolean m49048c(Object obj) {
            if (obj == null) {
                return null;
            }
            m49071z();
            return m49058m();
        }

        /* JADX INFO: renamed from: d */
        public float m49049d(float f10) {
            if (Float.isNaN(f10)) {
                return Float.NaN;
            }
            m49071z();
            return m49059n();
        }

        /* JADX INFO: renamed from: e */
        public float m49050e(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            m49071z();
            return m49059n();
        }

        /* JADX INFO: renamed from: f */
        public boolean m49051f(char c10) {
            int i10 = this.f47032b;
            boolean z10 = i10 < this.f47033c && this.f47031a.charAt(i10) == c10;
            if (z10) {
                this.f47032b++;
            }
            return z10;
        }

        /* JADX INFO: renamed from: g */
        public boolean m49052g(String str) {
            int length = str.length();
            int i10 = this.f47032b;
            boolean z10 = i10 <= this.f47033c - length && this.f47031a.substring(i10, i10 + length).equals(str);
            if (z10) {
                this.f47032b += length;
            }
            return z10;
        }

        /* JADX INFO: renamed from: h */
        public boolean m49053h() {
            return this.f47032b == this.f47033c;
        }

        /* JADX INFO: renamed from: i */
        public boolean m49054i() {
            int i10 = this.f47032b;
            if (i10 == this.f47033c) {
                return false;
            }
            char cCharAt = this.f47031a.charAt(i10);
            if (cCharAt < 'a' || cCharAt > 'z') {
                return cCharAt >= 'A' && cCharAt <= 'Z';
            }
            return true;
        }

        /* JADX INFO: renamed from: j */
        public boolean m49055j(int i10) {
            return i10 == 10 || i10 == 13;
        }

        /* JADX INFO: renamed from: k */
        public boolean m49056k(int i10) {
            return i10 == 32 || i10 == 10 || i10 == 13 || i10 == 9;
        }

        /* JADX INFO: renamed from: l */
        public Integer m49057l() {
            int i10 = this.f47032b;
            if (i10 == this.f47033c) {
                return null;
            }
            String str = this.f47031a;
            this.f47032b = i10 + 1;
            return Integer.valueOf(str.charAt(i10));
        }

        /* JADX INFO: renamed from: m */
        public Boolean m49058m() {
            int i10 = this.f47032b;
            if (i10 == this.f47033c) {
                return null;
            }
            char cCharAt = this.f47031a.charAt(i10);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.f47032b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        /* JADX INFO: renamed from: n */
        public float m49059n() {
            float fM48739b = this.f47034d.m48739b(this.f47031a, this.f47032b, this.f47033c);
            if (!Float.isNaN(fM48739b)) {
                this.f47032b = this.f47034d.m48738a();
            }
            return fM48739b;
        }

        /* JADX INFO: renamed from: o */
        public String m49060o() {
            if (m49053h()) {
                return null;
            }
            int i10 = this.f47032b;
            int iCharAt = this.f47031a.charAt(i10);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = m49046a();
            }
            int i11 = this.f47032b;
            while (m49056k(iCharAt)) {
                iCharAt = m49046a();
            }
            if (iCharAt == 40) {
                this.f47032b++;
                return this.f47031a.substring(i10, i11);
            }
            this.f47032b = i10;
            return null;
        }

        /* JADX INFO: renamed from: p */
        public C12803g.p m49061p() {
            float fM49059n = m49059n();
            if (Float.isNaN(fM49059n)) {
                return null;
            }
            C12803g.d1 d1VarM49067v = m49067v();
            return d1VarM49067v == null ? new C12803g.p(fM49059n, C12803g.d1.px) : new C12803g.p(fM49059n, d1VarM49067v);
        }

        /* JADX INFO: renamed from: q */
        public String m49062q() {
            if (m49053h()) {
                return null;
            }
            int i10 = this.f47032b;
            char cCharAt = this.f47031a.charAt(i10);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iM49046a = m49046a();
            while (iM49046a != -1 && iM49046a != cCharAt) {
                iM49046a = m49046a();
            }
            if (iM49046a == -1) {
                this.f47032b = i10;
                return null;
            }
            int i11 = this.f47032b;
            this.f47032b = i11 + 1;
            return this.f47031a.substring(i10 + 1, i11);
        }

        /* JADX INFO: renamed from: r */
        public String m49063r() {
            return m49065t(' ', false);
        }

        /* JADX INFO: renamed from: s */
        public String m49064s(char c10) {
            return m49065t(c10, false);
        }

        /* JADX INFO: renamed from: t */
        public String m49065t(char c10, boolean z10) {
            if (m49053h()) {
                return null;
            }
            char cCharAt = this.f47031a.charAt(this.f47032b);
            if ((!z10 && m49056k(cCharAt)) || cCharAt == c10) {
                return null;
            }
            int i10 = this.f47032b;
            int iM49046a = m49046a();
            while (iM49046a != -1 && iM49046a != c10 && (z10 || !m49056k(iM49046a))) {
                iM49046a = m49046a();
            }
            return this.f47031a.substring(i10, this.f47032b);
        }

        /* JADX INFO: renamed from: u */
        public String m49066u(char c10) {
            return m49065t(c10, true);
        }

        /* JADX INFO: renamed from: v */
        public C12803g.d1 m49067v() {
            if (m49053h()) {
                return null;
            }
            if (this.f47031a.charAt(this.f47032b) == '%') {
                this.f47032b++;
                return C12803g.d1.percent;
            }
            int i10 = this.f47032b;
            if (i10 > this.f47033c - 2) {
                return null;
            }
            try {
                C12803g.d1 d1VarValueOf = C12803g.d1.valueOf(this.f47031a.substring(i10, i10 + 2).toLowerCase(Locale.US));
                this.f47032b += 2;
                return d1VarValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: w */
        public String m49068w() {
            if (m49053h()) {
                return null;
            }
            int i10 = this.f47032b;
            char cCharAt = this.f47031a.charAt(i10);
            if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                this.f47032b = i10;
                return null;
            }
            int iM49046a = m49046a();
            while (true) {
                if ((iM49046a < 65 || iM49046a > 90) && (iM49046a < 97 || iM49046a > 122)) {
                    break;
                }
                iM49046a = m49046a();
            }
            return this.f47031a.substring(i10, this.f47032b);
        }

        /* JADX INFO: renamed from: x */
        public float m49069x() {
            m49071z();
            float fM48739b = this.f47034d.m48739b(this.f47031a, this.f47032b, this.f47033c);
            if (!Float.isNaN(fM48739b)) {
                this.f47032b = this.f47034d.m48738a();
            }
            return fM48739b;
        }

        /* JADX INFO: renamed from: y */
        public String m49070y() {
            if (m49053h()) {
                return null;
            }
            int i10 = this.f47032b;
            this.f47032b = this.f47033c;
            return this.f47031a.substring(i10);
        }

        /* JADX INFO: renamed from: z */
        public boolean m49071z() {
            m49045A();
            int i10 = this.f47032b;
            if (i10 == this.f47033c || this.f47031a.charAt(i10) != ',') {
                return false;
            }
            this.f47032b++;
            m49045A();
            return true;
        }
    }

    /* JADX INFO: renamed from: x7.k$j */
    public class j implements Attributes {

        /* JADX INFO: renamed from: a */
        public XmlPullParser f47035a;

        public j(XmlPullParser xmlPullParser) {
            this.f47035a = xmlPullParser;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getLength() {
            return this.f47035a.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i10) {
            return this.f47035a.getAttributeName(i10);
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i10) {
            String attributeName = this.f47035a.getAttributeName(i10);
            if (this.f47035a.getAttributePrefix(i10) == null) {
                return attributeName;
            }
            return this.f47035a.getAttributePrefix(i10) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public String getType(int i10) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i10) {
            return this.f47035a.getAttributeNamespace(i10);
        }

        @Override // org.xml.sax.Attributes
        public String getValue(int i10) {
            return this.f47035a.getAttributeValue(i10);
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str) {
            return null;
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static Set<String> m48924A0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.m49053h()) {
            hashSet.add(iVar.m49063r());
            iVar.m49045A();
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: B0 */
    public static C12803g.p[] m48925B0(String str) {
        C12803g.p pVarM49061p;
        i iVar = new i(str);
        iVar.m49045A();
        if (iVar.m49053h() || (pVarM49061p = iVar.m49061p()) == null || pVarM49061p.m48800k()) {
            return null;
        }
        float fM48794a = pVarM49061p.m48794a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(pVarM49061p);
        while (!iVar.m49053h()) {
            iVar.m49071z();
            C12803g.p pVarM49061p2 = iVar.m49061p();
            if (pVarM49061p2 == null || pVarM49061p2.m48800k()) {
                return null;
            }
            arrayList.add(pVarM49061p2);
            fM48794a += pVarM49061p2.m48794a();
        }
        if (fM48794a == 0.0f) {
            return null;
        }
        return (C12803g.p[]) arrayList.toArray(new C12803g.p[arrayList.size()]);
    }

    /* JADX INFO: renamed from: C0 */
    public static C12803g.e0.c m48926C0(String str) {
        if ("butt".equals(str)) {
            return C12803g.e0.c.Butt;
        }
        if ("round".equals(str)) {
            return C12803g.e0.c.Round;
        }
        if ("square".equals(str)) {
            return C12803g.e0.c.Square;
        }
        return null;
    }

    /* JADX INFO: renamed from: D0 */
    public static C12803g.e0.d m48927D0(String str) {
        if ("miter".equals(str)) {
            return C12803g.e0.d.Miter;
        }
        if ("round".equals(str)) {
            return C12803g.e0.d.Round;
        }
        if ("bevel".equals(str)) {
            return C12803g.e0.d.Bevel;
        }
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public static void m48928E0(C12803g.l0 l0Var, String str) {
        i iVar = new i(str.replaceAll("/\\*.*?\\*/", BuildConfig.FLAVOR));
        while (true) {
            String strM49064s = iVar.m49064s(':');
            iVar.m49045A();
            if (!iVar.m49051f(':')) {
                return;
            }
            iVar.m49045A();
            String strM49066u = iVar.m49066u(';');
            if (strM49066u == null) {
                return;
            }
            iVar.m49045A();
            if (iVar.m49053h() || iVar.m49051f(';')) {
                if (l0Var.f46767f == null) {
                    l0Var.f46767f = new C12803g.e0();
                }
                m48935S0(l0Var.f46767f, strM49064s, strM49066u);
                iVar.m49045A();
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public static Set<String> m48929F0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.m49053h()) {
            String strM49063r = iVar.m49063r();
            int iIndexOf = strM49063r.indexOf(45);
            if (iIndexOf != -1) {
                strM49063r = strM49063r.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strM49063r, BuildConfig.FLAVOR, BuildConfig.FLAVOR).getLanguage());
            iVar.m49045A();
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: G0 */
    public static C12803g.e0.f m48930G0(String str) {
        str.getClass();
        switch (str) {
            case "middle":
                return C12803g.e0.f.Middle;
            case "end":
                return C12803g.e0.f.End;
            case "start":
                return C12803g.e0.f.Start;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: H0 */
    public static C12803g.e0.g m48931H0(String str) {
        str.getClass();
        switch (str) {
            case "line-through":
                return C12803g.e0.g.LineThrough;
            case "underline":
                return C12803g.e0.g.Underline;
            case "none":
                return C12803g.e0.g.None;
            case "blink":
                return C12803g.e0.g.Blink;
            case "overline":
                return C12803g.e0.g.Overline;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: I0 */
    public static C12803g.e0.h m48932I0(String str) {
        str.getClass();
        if (str.equals("ltr")) {
            return C12803g.e0.h.LTR;
        }
        if (str.equals("rtl")) {
            return C12803g.e0.h.RTL;
        }
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    public static C12803g.e0.i m48933M0(String str) {
        str.getClass();
        if (str.equals(PayloadNotificationChannel.SOUND_NONE)) {
            return C12803g.e0.i.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return C12803g.e0.i.NonScalingStroke;
        }
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public static C12803g.b m48934N0(String str) throws C12806j {
        i iVar = new i(str);
        iVar.m49045A();
        float fM49059n = iVar.m49059n();
        iVar.m49071z();
        float fM49059n2 = iVar.m49059n();
        iVar.m49071z();
        float fM49059n3 = iVar.m49059n();
        iVar.m49071z();
        float fM49059n4 = iVar.m49059n();
        if (Float.isNaN(fM49059n) || Float.isNaN(fM49059n2) || Float.isNaN(fM49059n3) || Float.isNaN(fM49059n4)) {
            throw new C12806j("Invalid viewBox definition - should have four numbers");
        }
        if (fM49059n3 < 0.0f) {
            throw new C12806j("Invalid viewBox. width cannot be negative");
        }
        if (fM49059n4 >= 0.0f) {
            return new C12803g.b(fM49059n, fM49059n2, fM49059n3, fM49059n4);
        }
        throw new C12806j("Invalid viewBox. height cannot be negative");
    }

    /* JADX INFO: renamed from: S0 */
    public static void m48935S0(C12803g.e0 e0Var, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (a.f46897b[g.m49043a(str).ordinal()]) {
                case 47:
                    C12803g.o0 o0VarM48964t0 = m48964t0(str2);
                    e0Var.f46664b = o0VarM48964t0;
                    if (o0VarM48964t0 != null) {
                        e0Var.f46663a |= 1;
                    }
                    break;
                case 48:
                    C12803g.e0.a aVarM48945e0 = m48945e0(str2);
                    e0Var.f46665c = aVarM48945e0;
                    if (aVarM48945e0 != null) {
                        e0Var.f46663a |= 2;
                    }
                    break;
                case 49:
                    Float fM48960r0 = m48960r0(str2);
                    e0Var.f46666d = fM48960r0;
                    if (fM48960r0 != null) {
                        e0Var.f46663a |= 4;
                    }
                    break;
                case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                    C12803g.o0 o0VarM48964t1 = m48964t0(str2);
                    e0Var.f46667e = o0VarM48964t1;
                    if (o0VarM48964t1 != null) {
                        e0Var.f46663a |= 8;
                    }
                    break;
                case 51:
                    Float fM48960r1 = m48960r0(str2);
                    e0Var.f46668f = fM48960r1;
                    if (fM48960r1 != null) {
                        e0Var.f46663a |= 16;
                    }
                    break;
                case 52:
                    e0Var.f46669g = m48957o0(str2);
                    e0Var.f46663a |= 32;
                    break;
                case 53:
                    C12803g.e0.c cVarM48926C0 = m48926C0(str2);
                    e0Var.f46670h = cVarM48926C0;
                    if (cVarM48926C0 != null) {
                        e0Var.f46663a |= 64;
                    }
                    break;
                case 54:
                    C12803g.e0.d dVarM48927D0 = m48927D0(str2);
                    e0Var.f46671i = dVarM48927D0;
                    if (dVarM48927D0 != null) {
                        e0Var.f46663a |= 128;
                    }
                    break;
                case 55:
                    e0Var.f46672j = Float.valueOf(m48947f0(str2));
                    e0Var.f46663a |= 256;
                    break;
                case 56:
                    if (!PayloadNotificationChannel.SOUND_NONE.equals(str2)) {
                        C12803g.p[] pVarArrM48925B0 = m48925B0(str2);
                        e0Var.f46673k = pVarArrM48925B0;
                        if (pVarArrM48925B0 != null) {
                            e0Var.f46663a |= 512;
                        }
                    } else {
                        e0Var.f46673k = null;
                        e0Var.f46663a |= 512;
                    }
                    break;
                case 57:
                    e0Var.f46674l = m48957o0(str2);
                    e0Var.f46663a |= 1024;
                    break;
                case 58:
                    e0Var.f46675m = m48960r0(str2);
                    e0Var.f46663a |= 2048;
                    break;
                case 59:
                    e0Var.f46676n = m48939b0(str2);
                    e0Var.f46663a |= 4096;
                    break;
                case 60:
                    m48950h0(e0Var, str2);
                    break;
                case 61:
                    List<String> listM48951i0 = m48951i0(str2);
                    e0Var.f46677o = listM48951i0;
                    if (listM48951i0 != null) {
                        e0Var.f46663a |= 8192;
                    }
                    break;
                case 62:
                    C12803g.p pVarM48953j0 = m48953j0(str2);
                    e0Var.f46678p = pVarM48953j0;
                    if (pVarM48953j0 != null) {
                        e0Var.f46663a |= 16384;
                    }
                    break;
                case 63:
                    Integer numM48955l0 = m48955l0(str2);
                    e0Var.f46679q = numM48955l0;
                    if (numM48955l0 != null) {
                        e0Var.f46663a |= 32768;
                    }
                    break;
                case Barcode.FORMAT_EAN_8 /* 64 */:
                    C12803g.e0.b bVarM48954k0 = m48954k0(str2);
                    e0Var.f46680r = bVarM48954k0;
                    if (bVarM48954k0 != null) {
                        e0Var.f46663a |= 65536;
                    }
                    break;
                case 65:
                    C12803g.e0.g gVarM48931H0 = m48931H0(str2);
                    e0Var.f46681s = gVarM48931H0;
                    if (gVarM48931H0 != null) {
                        e0Var.f46663a |= 131072;
                    }
                    break;
                case 66:
                    C12803g.e0.h hVarM48932I0 = m48932I0(str2);
                    e0Var.f46682t = hVarM48932I0;
                    if (hVarM48932I0 != null) {
                        e0Var.f46663a |= 68719476736L;
                    }
                    break;
                case 67:
                    C12803g.e0.f fVarM48930G0 = m48930G0(str2);
                    e0Var.f46683u = fVarM48930G0;
                    if (fVarM48930G0 != null) {
                        e0Var.f46663a |= 262144;
                    }
                    break;
                case 68:
                    Boolean boolM48962s0 = m48962s0(str2);
                    e0Var.f46684v = boolM48962s0;
                    if (boolM48962s0 != null) {
                        e0Var.f46663a |= 524288;
                    }
                    break;
                case 69:
                    String strM48956m0 = m48956m0(str2, str);
                    e0Var.f46686x = strM48956m0;
                    e0Var.f46687y = strM48956m0;
                    e0Var.f46688z = strM48956m0;
                    e0Var.f46663a |= 14680064;
                    break;
                case 70:
                    e0Var.f46686x = m48956m0(str2, str);
                    e0Var.f46663a |= 2097152;
                    break;
                case 71:
                    e0Var.f46687y = m48956m0(str2, str);
                    e0Var.f46663a |= 4194304;
                    break;
                case 72:
                    e0Var.f46688z = m48956m0(str2, str);
                    e0Var.f46663a |= 8388608;
                    break;
                case 73:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                            e0Var.f46650A = Boolean.valueOf(!str2.equals(PayloadNotificationChannel.SOUND_NONE));
                            e0Var.f46663a |= 16777216;
                            break;
                        }
                    }
                    break;
                case 74:
                    if (str2.indexOf(124) < 0) {
                        if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                            e0Var.f46651B = Boolean.valueOf(str2.equals("visible"));
                            e0Var.f46663a |= 33554432;
                            break;
                        }
                    }
                    break;
                case 75:
                    if (str2.equals("currentColor")) {
                        e0Var.f46652C = C12803g.g.m48782a();
                    } else {
                        try {
                            e0Var.f46652C = m48939b0(str2);
                        } catch (C12806j e10) {
                            Log.w("SVGParser", e10.getMessage());
                            return;
                        }
                    }
                    e0Var.f46663a |= 67108864;
                    break;
                case 76:
                    e0Var.f46653D = m48960r0(str2);
                    e0Var.f46663a |= 134217728;
                    break;
                case 77:
                    C12803g.c cVarM48937a0 = m48937a0(str2);
                    e0Var.f46685w = cVarM48937a0;
                    if (cVarM48937a0 != null) {
                        e0Var.f46663a |= 1048576;
                    }
                    break;
                case 78:
                    e0Var.f46654E = m48956m0(str2, str);
                    e0Var.f46663a |= 268435456;
                    break;
                case 79:
                    e0Var.f46655F = m48945e0(str2);
                    e0Var.f46663a |= 536870912;
                    break;
                case 80:
                    e0Var.f46656G = m48956m0(str2, str);
                    e0Var.f46663a |= 1073741824;
                    break;
                case 81:
                    if (str2.equals("currentColor")) {
                        e0Var.f46657H = C12803g.g.m48782a();
                    } else {
                        try {
                            e0Var.f46657H = m48939b0(str2);
                        } catch (C12806j e11) {
                            Log.w("SVGParser", e11.getMessage());
                            return;
                        }
                    }
                    e0Var.f46663a |= 2147483648L;
                    break;
                case 82:
                    e0Var.f46658I = m48960r0(str2);
                    e0Var.f46663a |= 4294967296L;
                    break;
                case 83:
                    if (str2.equals("currentColor")) {
                        e0Var.f46659J = C12803g.g.m48782a();
                    } else {
                        try {
                            e0Var.f46659J = m48939b0(str2);
                        } catch (C12806j e12) {
                            Log.w("SVGParser", e12.getMessage());
                            return;
                        }
                    }
                    e0Var.f46663a |= 8589934592L;
                    break;
                case 84:
                    e0Var.f46660K = m48960r0(str2);
                    e0Var.f46663a |= 17179869184L;
                    break;
                case 85:
                    C12803g.e0.i iVarM48933M0 = m48933M0(str2);
                    e0Var.f46661L = iVarM48933M0;
                    if (iVarM48933M0 != null) {
                        e0Var.f46663a |= 34359738368L;
                    }
                    break;
                case 86:
                    C12803g.e0.e eVarM48968y0 = m48968y0(str2);
                    e0Var.f46662M = eVarM48968y0;
                    if (eVarM48968y0 != null) {
                        e0Var.f46663a |= 137438953472L;
                    }
                    break;
            }
        } catch (C12806j unused) {
        }
    }

    /* JADX INFO: renamed from: a0 */
    public static C12803g.c m48937a0(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        i iVar = new i(str.substring(5));
        iVar.m49045A();
        C12803g.p pVarM48959q0 = m48959q0(iVar);
        iVar.m49071z();
        C12803g.p pVarM48959q1 = m48959q0(iVar);
        iVar.m49071z();
        C12803g.p pVarM48959q2 = m48959q0(iVar);
        iVar.m49071z();
        C12803g.p pVarM48959q3 = m48959q0(iVar);
        iVar.m49045A();
        if (iVar.m49051f(')') || iVar.m49053h()) {
            return new C12803g.c(pVarM48959q0, pVarM48959q1, pVarM48959q2, pVarM48959q3);
        }
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    public static C12803g.f m48939b0(String str) throws C12806j {
        if (str.charAt(0) == '#') {
            C12799c c12799cM48734b = C12799c.m48734b(str, 1, str.length());
            if (c12799cM48734b == null) {
                throw new C12806j("Bad hex colour value: " + str);
            }
            int iM48736a = c12799cM48734b.m48736a();
            if (iM48736a == 4) {
                int iM48737d = c12799cM48734b.m48737d();
                int i10 = iM48737d & 3840;
                int i11 = iM48737d & 240;
                int i12 = iM48737d & 15;
                return new C12803g.f(i12 | (i10 << 8) | (-16777216) | (i10 << 12) | (i11 << 8) | (i11 << 4) | (i12 << 4));
            }
            if (iM48736a == 5) {
                int iM48737d2 = c12799cM48734b.m48737d();
                int i13 = 61440 & iM48737d2;
                int i14 = iM48737d2 & 3840;
                int i15 = iM48737d2 & 240;
                int i16 = iM48737d2 & 15;
                return new C12803g.f((i16 << 24) | (i16 << 28) | (i13 << 8) | (i13 << 4) | (i14 << 4) | i14 | i15 | (i15 >> 4));
            }
            if (iM48736a == 7) {
                return new C12803g.f(c12799cM48734b.m48737d() | (-16777216));
            }
            if (iM48736a == 9) {
                return new C12803g.f((c12799cM48734b.m48737d() >>> 8) | (c12799cM48734b.m48737d() << 24));
            }
            throw new C12806j("Bad hex colour value: " + str);
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (!zStartsWith && !lowerCase.startsWith("rgb(")) {
            boolean zStartsWith2 = lowerCase.startsWith("hsla(");
            if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
                return m48941c0(lowerCase);
            }
            i iVar = new i(str.substring(zStartsWith2 ? 5 : 4));
            iVar.m49045A();
            float fM49059n = iVar.m49059n();
            float fM49049d = iVar.m49049d(fM49059n);
            if (!Float.isNaN(fM49049d)) {
                iVar.m49051f('%');
            }
            float fM49049d2 = iVar.m49049d(fM49049d);
            if (!Float.isNaN(fM49049d2)) {
                iVar.m49051f('%');
            }
            if (!zStartsWith2) {
                iVar.m49045A();
                if (!Float.isNaN(fM49049d2) && iVar.m49051f(')')) {
                    return new C12803g.f(m48961s(fM49059n, fM49049d, fM49049d2) | (-16777216));
                }
                throw new C12806j("Bad hsl() colour value: " + str);
            }
            float fM49049d3 = iVar.m49049d(fM49049d2);
            iVar.m49045A();
            if (!Float.isNaN(fM49049d3) && iVar.m49051f(')')) {
                return new C12803g.f((m48952j(fM49049d3 * 256.0f) << 24) | m48961s(fM49059n, fM49049d, fM49049d2));
            }
            throw new C12806j("Bad hsla() colour value: " + str);
        }
        i iVar2 = new i(str.substring(zStartsWith ? 5 : 4));
        iVar2.m49045A();
        float fM49059n2 = iVar2.m49059n();
        if (!Float.isNaN(fM49059n2) && iVar2.m49051f('%')) {
            fM49059n2 = (fM49059n2 * 256.0f) / 100.0f;
        }
        float fM49049d4 = iVar2.m49049d(fM49059n2);
        if (!Float.isNaN(fM49049d4) && iVar2.m49051f('%')) {
            fM49049d4 = (fM49049d4 * 256.0f) / 100.0f;
        }
        float fM49049d5 = iVar2.m49049d(fM49049d4);
        if (!Float.isNaN(fM49049d5) && iVar2.m49051f('%')) {
            fM49049d5 = (fM49049d5 * 256.0f) / 100.0f;
        }
        if (!zStartsWith) {
            iVar2.m49045A();
            if (!Float.isNaN(fM49049d5) && iVar2.m49051f(')')) {
                return new C12803g.f((m48952j(fM49059n2) << 16) | (-16777216) | (m48952j(fM49049d4) << 8) | m48952j(fM49049d5));
            }
            throw new C12806j("Bad rgb() colour value: " + str);
        }
        float fM49049d6 = iVar2.m49049d(fM49049d5);
        iVar2.m49045A();
        if (!Float.isNaN(fM49049d6) && iVar2.m49051f(')')) {
            return new C12803g.f((m48952j(fM49049d6 * 256.0f) << 24) | (m48952j(fM49059n2) << 16) | (m48952j(fM49049d4) << 8) | m48952j(fM49049d5));
        }
        throw new C12806j("Bad rgba() colour value: " + str);
    }

    /* JADX INFO: renamed from: c0 */
    public static C12803g.f m48941c0(String str) throws C12806j {
        Integer numM49040a = c.m49040a(str);
        if (numM49040a != null) {
            return new C12803g.f(numM49040a.intValue());
        }
        throw new C12806j("Invalid colour keyword: " + str);
    }

    /* JADX INFO: renamed from: d0 */
    public static C12803g.o0 m48943d0(String str) {
        str.getClass();
        if (str.equals(PayloadNotificationChannel.SOUND_NONE)) {
            return C12803g.f.f46730c;
        }
        if (str.equals("currentColor")) {
            return C12803g.g.m48782a();
        }
        try {
            return m48939b0(str);
        } catch (C12806j unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e0 */
    public static C12803g.e0.a m48945e0(String str) {
        if ("nonzero".equals(str)) {
            return C12803g.e0.a.NonZero;
        }
        if ("evenodd".equals(str)) {
            return C12803g.e0.a.EvenOdd;
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public static float m48947f0(String str) throws C12806j {
        int length = str.length();
        if (length != 0) {
            return m48949g0(str, 0, length);
        }
        throw new C12806j("Invalid float value (empty string)");
    }

    /* JADX INFO: renamed from: g0 */
    public static float m48949g0(String str, int i10, int i11) throws C12806j {
        float fM48739b = new C12800d().m48739b(str, i10, i11);
        if (!Float.isNaN(fM48739b)) {
            return fM48739b;
        }
        throw new C12806j("Invalid float value: " + str);
    }

    /* JADX INFO: renamed from: h0 */
    public static void m48950h0(C12803g.e0 e0Var, String str) {
        String strM49064s;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains('|' + str + '|')) {
            i iVar = new i(str);
            Integer numM49042a = null;
            C12803g.e0.b bVarM48954k0 = null;
            String str2 = null;
            while (true) {
                strM49064s = iVar.m49064s('/');
                iVar.m49045A();
                if (strM49064s != null) {
                    if (numM49042a != null && bVarM48954k0 != null) {
                        break;
                    }
                    if (!strM49064s.equals("normal") && (numM49042a != null || (numM49042a = e.m49042a(strM49064s)) == null)) {
                        if (bVarM48954k0 != null || (bVarM48954k0 = m48954k0(strM49064s)) == null) {
                            if (str2 != null || !strM49064s.equals("small-caps")) {
                                break;
                            } else {
                                str2 = strM49064s;
                            }
                        }
                    }
                } else {
                    return;
                }
            }
            C12803g.p pVarM48953j0 = m48953j0(strM49064s);
            if (iVar.m49051f('/')) {
                iVar.m49045A();
                String strM49063r = iVar.m49063r();
                if (strM49063r != null) {
                    try {
                        m48957o0(strM49063r);
                    } catch (C12806j unused) {
                        return;
                    }
                }
                iVar.m49045A();
            }
            e0Var.f46677o = m48951i0(iVar.m49070y());
            e0Var.f46678p = pVarM48953j0;
            e0Var.f46679q = Integer.valueOf(numM49042a == null ? 400 : numM49042a.intValue());
            if (bVarM48954k0 == null) {
                bVarM48954k0 = C12803g.e0.b.Normal;
            }
            e0Var.f46680r = bVarM48954k0;
            e0Var.f46663a |= 122880;
        }
    }

    /* JADX INFO: renamed from: i0 */
    public static List<String> m48951i0(String str) {
        i iVar = new i(str);
        ArrayList arrayList = null;
        do {
            String strM49062q = iVar.m49062q();
            if (strM49062q == null) {
                strM49062q = iVar.m49066u(',');
            }
            if (strM49062q == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strM49062q);
            iVar.m49071z();
        } while (!iVar.m49053h());
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static int m48952j(float f10) {
        if (f10 < 0.0f) {
            return 0;
        }
        if (f10 > 255.0f) {
            return 255;
        }
        return Math.round(f10);
    }

    /* JADX INFO: renamed from: j0 */
    public static C12803g.p m48953j0(String str) {
        try {
            C12803g.p pVarM49041a = d.m49041a(str);
            return pVarM49041a == null ? m48957o0(str) : pVarM49041a;
        } catch (C12806j unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static C12803g.e0.b m48954k0(String str) {
        str.getClass();
        switch (str) {
            case "oblique":
                return C12803g.e0.b.Oblique;
            case "italic":
                return C12803g.e0.b.Italic;
            case "normal":
                return C12803g.e0.b.Normal;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: l0 */
    public static Integer m48955l0(String str) {
        return e.m49042a(str);
    }

    /* JADX INFO: renamed from: m0 */
    public static String m48956m0(String str, String str2) {
        if (!str.equals(PayloadNotificationChannel.SOUND_NONE) && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public static C12803g.p m48957o0(String str) throws C12806j {
        if (str.length() == 0) {
            throw new C12806j("Invalid length value (empty string)");
        }
        int length = str.length();
        C12803g.d1 d1VarValueOf = C12803g.d1.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            d1VarValueOf = C12803g.d1.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                d1VarValueOf = C12803g.d1.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new C12806j("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new C12803g.p(m48949g0(str, 0, length), d1VarValueOf);
        } catch (NumberFormatException e10) {
            throw new C12806j("Invalid length value: " + str, e10);
        }
    }

    /* JADX INFO: renamed from: p0 */
    public static List<C12803g.p> m48958p0(String str) throws C12806j {
        if (str.length() == 0) {
            throw new C12806j("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        i iVar = new i(str);
        iVar.m49045A();
        while (!iVar.m49053h()) {
            float fM49059n = iVar.m49059n();
            if (Float.isNaN(fM49059n)) {
                throw new C12806j("Invalid length list value: " + iVar.m49047b());
            }
            C12803g.d1 d1VarM49067v = iVar.m49067v();
            if (d1VarM49067v == null) {
                d1VarM49067v = C12803g.d1.px;
            }
            arrayList.add(new C12803g.p(fM49059n, d1VarM49067v));
            iVar.m49071z();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q0 */
    public static C12803g.p m48959q0(i iVar) {
        return iVar.m49052g("auto") ? new C12803g.p(0.0f) : iVar.m49061p();
    }

    /* JADX INFO: renamed from: r0 */
    public static Float m48960r0(String str) {
        try {
            float fM48947f0 = m48947f0(str);
            float f10 = 0.0f;
            if (fM48947f0 < 0.0f) {
                fM48947f0 = f10;
            } else {
                f10 = 1.0f;
                if (fM48947f0 > 1.0f) {
                    fM48947f0 = f10;
                }
            }
            return Float.valueOf(fM48947f0);
        } catch (C12806j unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static int m48961s(float f10, float f11, float f12) {
        float f13 = 0.0f;
        float f14 = f10 % 360.0f;
        if (f10 < 0.0f) {
            f14 += 360.0f;
        }
        float f15 = f14 / 60.0f;
        float f16 = f11 / 100.0f;
        float f17 = f12 / 100.0f;
        if (f16 < 0.0f) {
            f16 = 0.0f;
        } else if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        if (f17 >= 0.0f) {
            f13 = f17 > 1.0f ? 1.0f : f17;
        }
        float f18 = f13 <= 0.5f ? (f16 + 1.0f) * f13 : (f13 + f16) - (f16 * f13);
        float f19 = (f13 * 2.0f) - f18;
        return m48952j(m48963t(f19, f18, f15 - 2.0f) * 256.0f) | (m48952j(m48963t(f19, f18, f15 + 2.0f) * 256.0f) << 16) | (m48952j(m48963t(f19, f18, f15) * 256.0f) << 8);
    }

    /* JADX INFO: renamed from: s0 */
    public static Boolean m48962s0(String str) {
        str.getClass();
        switch (str) {
            case "hidden":
            case "scroll":
                return Boolean.FALSE;
            case "auto":
            case "visible":
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static float m48963t(float f10, float f11, float f12) {
        float f13;
        if (f12 < 0.0f) {
            f12 += 6.0f;
        }
        if (f12 >= 6.0f) {
            f12 -= 6.0f;
        }
        if (f12 < 1.0f) {
            f13 = (f11 - f10) * f12;
        } else {
            if (f12 < 3.0f) {
                return f11;
            }
            if (f12 >= 4.0f) {
                return f10;
            }
            f13 = (f11 - f10) * (4.0f - f12);
        }
        return f13 + f10;
    }

    /* JADX INFO: renamed from: t0 */
    public static C12803g.o0 m48964t0(String str) {
        if (!str.startsWith("url(")) {
            return m48943d0(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new C12803g.u(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new C12803g.u(strTrim, strTrim2.length() > 0 ? m48943d0(strTrim2) : null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0281  */
    /* JADX WARN: Code duplicated, block: B:102:0x0287  */
    /* JADX WARN: Code duplicated, block: B:118:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x028f A[SYNTHETIC] */
    /* JADX INFO: renamed from: u0 */
    public static C12803g.w m48965u0(String str) {
        float f10;
        float f11;
        float f12;
        i iVar = new i(str);
        C12803g.w wVar = new C12803g.w();
        if (!iVar.m49053h()) {
            int iIntValue = iVar.m49057l().intValue();
            int i10 = 109;
            if (iIntValue == 77 || iIntValue == 109) {
                int iIntValue2 = iIntValue;
                float f13 = 0.0f;
                float fM49059n = 0.0f;
                float f14 = 0.0f;
                float fM49049d = 0.0f;
                float f15 = 0.0f;
                float f16 = 0.0f;
                while (true) {
                    iVar.m49045A();
                    switch (iIntValue2) {
                        case 65:
                        case 97:
                            float f17 = f13;
                            float fM49059n2 = iVar.m49059n();
                            float fM49049d2 = iVar.m49049d(fM49059n2);
                            float f18 = f14;
                            float fM49049d3 = iVar.m49049d(fM49049d2);
                            Boolean boolM49048c = iVar.m49048c(Float.valueOf(fM49049d3));
                            Boolean boolM49048c2 = iVar.m49048c(boolM49048c);
                            float fM49050e = iVar.m49050e(boolM49048c2);
                            float fM49049d4 = iVar.m49049d(fM49050e);
                            if (!Float.isNaN(fM49049d4) && fM49059n2 >= 0.0f && fM49049d2 >= 0.0f) {
                                if (iIntValue2 == 97) {
                                    fM49050e += f17;
                                    fM49049d4 += f18;
                                }
                                float f19 = fM49049d4;
                                boolean zBooleanValue = boolM49048c.booleanValue();
                                boolean zBooleanValue2 = boolM49048c2.booleanValue();
                                float f20 = fM49050e;
                                wVar.mo48807d(fM49059n2, fM49049d2, fM49049d3, zBooleanValue, zBooleanValue2, f20, f19);
                                f13 = f20;
                                fM49059n = f13;
                                f14 = f19;
                                fM49049d = f14;
                                iVar.m49071z();
                                if (iVar.m49053h()) {
                                    if (iVar.m49054i()) {
                                        iIntValue2 = iVar.m49057l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 67:
                        case 99:
                            float fM49059n3 = iVar.m49059n();
                            float fM49049d5 = iVar.m49049d(fM49059n3);
                            float fM49049d6 = iVar.m49049d(fM49049d5);
                            float fM49049d7 = iVar.m49049d(fM49049d6);
                            float fM49049d8 = iVar.m49049d(fM49049d7);
                            float fM49049d9 = iVar.m49049d(fM49049d8);
                            if (!Float.isNaN(fM49049d9)) {
                                if (iIntValue2 == 99) {
                                    fM49049d8 += f13;
                                    fM49049d9 += f14;
                                    fM49059n3 += f13;
                                    fM49049d5 += f14;
                                    fM49049d6 += f13;
                                    fM49049d7 += f14;
                                }
                                float f21 = fM49059n3;
                                float f22 = fM49049d5;
                                f10 = fM49049d6;
                                fM49049d = fM49049d7;
                                f11 = fM49049d8;
                                f12 = fM49049d9;
                                wVar.mo48806c(f21, f22, f10, fM49049d, f11, f12);
                                fM49059n = f10;
                                f13 = f11;
                                f14 = f12;
                                iVar.m49071z();
                                if (iVar.m49053h()) {
                                    if (iVar.m49054i()) {
                                        iIntValue2 = iVar.m49057l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 72:
                        case 104:
                            float fM49059n4 = iVar.m49059n();
                            if (!Float.isNaN(fM49059n4)) {
                                if (iIntValue2 == 104) {
                                    fM49059n4 += f13;
                                }
                                f13 = fM49059n4;
                                wVar.mo48808e(f13, f14);
                                fM49059n = f13;
                                iVar.m49071z();
                                if (iVar.m49053h()) {
                                    if (iVar.m49054i()) {
                                        iIntValue2 = iVar.m49057l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 76:
                        case 108:
                            float fM49059n5 = iVar.m49059n();
                            float fM49049d10 = iVar.m49049d(fM49059n5);
                            if (!Float.isNaN(fM49049d10)) {
                                if (iIntValue2 == 108) {
                                    fM49059n5 += f13;
                                    fM49049d10 += f14;
                                }
                                f13 = fM49059n5;
                                f14 = fM49049d10;
                                wVar.mo48808e(f13, f14);
                                fM49059n = f13;
                                fM49049d = f14;
                                iVar.m49071z();
                                if (iVar.m49053h()) {
                                    if (iVar.m49054i()) {
                                        iIntValue2 = iVar.m49057l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 77:
                        case 109:
                            float fM49059n6 = iVar.m49059n();
                            float fM49049d11 = iVar.m49049d(fM49059n6);
                            if (!Float.isNaN(fM49049d11)) {
                                if (iIntValue2 == i10 && !wVar.m48812i()) {
                                    fM49059n6 += f13;
                                    fM49049d11 += f14;
                                }
                                f13 = fM49059n6;
                                f14 = fM49049d11;
                                wVar.mo48805b(f13, f14);
                                fM49059n = f13;
                                f15 = fM49059n;
                                fM49049d = f14;
                                f16 = fM49049d;
                                iIntValue2 = iIntValue2 != i10 ? 76 : 108;
                                iVar.m49071z();
                                if (iVar.m49053h()) {
                                    if (iVar.m49054i()) {
                                        iIntValue2 = iVar.m49057l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 81:
                        case 113:
                            fM49059n = iVar.m49059n();
                            fM49049d = iVar.m49049d(fM49059n);
                            float fM49049d12 = iVar.m49049d(fM49049d);
                            float fM49049d13 = iVar.m49049d(fM49049d12);
                            if (!Float.isNaN(fM49049d13)) {
                                if (iIntValue2 == 113) {
                                    fM49049d12 += f13;
                                    fM49049d13 += f14;
                                    fM49059n += f13;
                                    fM49049d += f14;
                                }
                                f13 = fM49049d12;
                                f14 = fM49049d13;
                                wVar.mo48804a(fM49059n, fM49049d, f13, f14);
                                iVar.m49071z();
                                if (iVar.m49053h()) {
                                    if (iVar.m49054i()) {
                                        iIntValue2 = iVar.m49057l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 83:
                        case 115:
                            float f23 = (f13 * 2.0f) - fM49059n;
                            float f24 = (2.0f * f14) - fM49049d;
                            float fM49059n7 = iVar.m49059n();
                            float fM49049d14 = iVar.m49049d(fM49059n7);
                            float fM49049d15 = iVar.m49049d(fM49049d14);
                            float fM49049d16 = iVar.m49049d(fM49049d15);
                            if (!Float.isNaN(fM49049d16)) {
                                if (iIntValue2 == 115) {
                                    fM49049d15 += f13;
                                    fM49049d16 += f14;
                                    fM49059n7 += f13;
                                    fM49049d14 += f14;
                                }
                                f10 = fM49059n7;
                                fM49049d = fM49049d14;
                                f11 = fM49049d15;
                                f12 = fM49049d16;
                                wVar.mo48806c(f23, f24, f10, fM49049d, f11, f12);
                                fM49059n = f10;
                                f13 = f11;
                                f14 = f12;
                                iVar.m49071z();
                                if (iVar.m49053h()) {
                                    if (iVar.m49054i()) {
                                        iIntValue2 = iVar.m49057l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 84:
                        case 116:
                            fM49059n = (f13 * 2.0f) - fM49059n;
                            fM49049d = (2.0f * f14) - fM49049d;
                            float fM49059n8 = iVar.m49059n();
                            float fM49049d17 = iVar.m49049d(fM49059n8);
                            if (!Float.isNaN(fM49049d17)) {
                                if (iIntValue2 == 116) {
                                    fM49059n8 += f13;
                                    fM49049d17 += f14;
                                }
                                f13 = fM49059n8;
                                f14 = fM49049d17;
                                wVar.mo48804a(fM49059n, fM49049d, f13, f14);
                                iVar.m49071z();
                                if (iVar.m49053h()) {
                                    if (iVar.m49054i()) {
                                        iIntValue2 = iVar.m49057l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 86:
                        case 118:
                            float fM49059n9 = iVar.m49059n();
                            if (!Float.isNaN(fM49059n9)) {
                                if (iIntValue2 == 118) {
                                    fM49059n9 += f14;
                                }
                                f14 = fM49059n9;
                                wVar.mo48808e(f13, f14);
                                fM49049d = f14;
                                iVar.m49071z();
                                if (iVar.m49053h()) {
                                    if (iVar.m49054i()) {
                                        iIntValue2 = iVar.m49057l().intValue();
                                    }
                                    i10 = 109;
                                }
                            } else {
                                Log.e("SVGParser", "Bad path coords for " + ((char) iIntValue2) + " path segment");
                            }
                            break;
                        case 90:
                        case 122:
                            wVar.close();
                            f13 = f15;
                            fM49059n = f13;
                            f14 = f16;
                            fM49049d = f14;
                            iVar.m49071z();
                            if (iVar.m49053h()) {
                                if (iVar.m49054i()) {
                                    iIntValue2 = iVar.m49057l().intValue();
                                }
                                i10 = 109;
                            }
                            break;
                        default:
                            break;
                    }
                    return wVar;
                }
            }
        }
        return wVar;
    }

    /* JADX INFO: renamed from: v0 */
    public static C12801e m48966v0(String str) throws C12806j {
        C12801e.b bVar;
        i iVar = new i(str);
        iVar.m49045A();
        String strM49063r = iVar.m49063r();
        if ("defer".equals(strM49063r)) {
            iVar.m49045A();
            strM49063r = iVar.m49063r();
        }
        C12801e.a aVarM49039a = b.m49039a(strM49063r);
        iVar.m49045A();
        if (iVar.m49053h()) {
            bVar = null;
        } else {
            String strM49063r2 = iVar.m49063r();
            strM49063r2.getClass();
            if (strM49063r2.equals("meet")) {
                bVar = C12801e.b.meet;
            } else {
                if (!strM49063r2.equals("slice")) {
                    throw new C12806j("Invalid preserveAspectRatio definition: " + str);
                }
                bVar = C12801e.b.slice;
            }
        }
        return new C12801e(aVarM49039a, bVar);
    }

    /* JADX INFO: renamed from: w0 */
    public static void m48967w0(C12803g.p0 p0Var, String str) {
        p0Var.f46784o = m48966v0(str);
    }

    /* JADX INFO: renamed from: y0 */
    public static C12803g.e0.e m48968y0(String str) {
        str.getClass();
        switch (str) {
            case "optimizeQuality":
                return C12803g.e0.e.optimizeQuality;
            case "auto":
                return C12803g.e0.e.auto;
            case "optimizeSpeed":
                return C12803g.e0.e.optimizeSpeed;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: z0 */
    public static Set<String> m48969z0(String str) {
        i iVar = new i(str);
        HashSet hashSet = new HashSet();
        while (!iVar.m49053h()) {
            String strM49063r = iVar.m49063r();
            if (strM49063r.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                hashSet.add(strM49063r.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            iVar.m49045A();
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: A */
    public final void m48970A(C12803g.d dVar, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()]) {
                case 12:
                    dVar.f46635o = m48957o0(strTrim);
                    break;
                case 13:
                    dVar.f46636p = m48957o0(strTrim);
                    break;
                case 14:
                    C12803g.p pVarM48957o0 = m48957o0(strTrim);
                    dVar.f46637q = pVarM48957o0;
                    if (pVarM48957o0.m48800k()) {
                        throw new C12806j("Invalid <circle> element. r cannot be negative");
                    }
                    break;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public final void m48971B(C12803g.e eVar, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    eVar.f46649p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new C12806j("Invalid value for attribute clipPathUnits");
                    }
                    eVar.f46649p = Boolean.TRUE;
                }
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m48972C(C12803g.g0 g0Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()]) {
                case 21:
                    g0Var.mo48786e(m48969z0(strTrim));
                    break;
                case 22:
                    g0Var.mo48790j(strTrim);
                    break;
                case 23:
                    g0Var.mo48788g(m48929F0(strTrim));
                    break;
                case 24:
                    g0Var.mo48789h(m48924A0(strTrim));
                    break;
                case 25:
                    List<String> listM48951i0 = m48951i0(strTrim);
                    g0Var.mo48785c(listM48951i0 != null ? new HashSet(listM48951i0) : new HashSet(0));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m48973D(C12803g.l0 l0Var, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String qName = attributes.getQName(i10);
            if (qName.equals("id") || qName.equals("xml:id")) {
                l0Var.f46764c = attributes.getValue(i10).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i10).trim();
                if ("default".equals(strTrim)) {
                    l0Var.f46765d = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(strTrim)) {
                        l0Var.f46765d = Boolean.TRUE;
                        return;
                    }
                    throw new C12806j("Invalid value for \"xml:space\" attribute: " + strTrim);
                }
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m48974E(C12803g.i iVar, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()]) {
                case 10:
                    C12803g.p pVarM48957o0 = m48957o0(strTrim);
                    iVar.f46746q = pVarM48957o0;
                    if (pVarM48957o0.m48800k()) {
                        throw new C12806j("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                    break;
                case 11:
                    C12803g.p pVarM48957o1 = m48957o0(strTrim);
                    iVar.f46747r = pVarM48957o1;
                    if (pVarM48957o1.m48800k()) {
                        throw new C12806j("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                    break;
                case 12:
                    iVar.f46744o = m48957o0(strTrim);
                    break;
                case 13:
                    iVar.f46745p = m48957o0(strTrim);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m48975F(C12803g.j jVar, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 != 6) {
                switch (i11) {
                    case Barcode.FORMAT_EAN_13 /* 32 */:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new C12806j("Invalid value for attribute gradientUnits");
                            }
                            jVar.f46754i = Boolean.TRUE;
                        } else {
                            jVar.f46754i = Boolean.FALSE;
                        }
                        break;
                    case 33:
                        jVar.f46755j = m48980J0(strTrim);
                        break;
                    case 34:
                        try {
                            jVar.f46756k = C12803g.k.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new C12806j("Invalid spreadMethod attribute. \"" + strTrim + "\" is not a valid value.");
                        }
                        break;
                }
            } else if (BuildConfig.FLAVOR.equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                jVar.f46757l = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m48976G(C12803g.o oVar, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                oVar.f46777q = m48957o0(strTrim);
            } else if (i11 == 2) {
                oVar.f46778r = m48957o0(strTrim);
            } else if (i11 == 3) {
                C12803g.p pVarM48957o0 = m48957o0(strTrim);
                oVar.f46779s = pVarM48957o0;
                if (pVarM48957o0.m48800k()) {
                    throw new C12806j("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                C12803g.p pVarM48957o1 = m48957o0(strTrim);
                oVar.f46780t = pVarM48957o1;
                if (pVarM48957o1.m48800k()) {
                    throw new C12806j("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                if (i11 == 7) {
                    m48967w0(oVar, strTrim);
                }
            } else if (BuildConfig.FLAVOR.equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                oVar.f46776p = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m48977H(C12803g.q qVar, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()]) {
                case 15:
                    qVar.f46785o = m48957o0(strTrim);
                    break;
                case 16:
                    qVar.f46786p = m48957o0(strTrim);
                    break;
                case 17:
                    qVar.f46787q = m48957o0(strTrim);
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    qVar.f46788r = m48957o0(strTrim);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m48978I(C12803g.m0 m0Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()]) {
                case 15:
                    m0Var.f46770m = m48957o0(strTrim);
                    break;
                case 16:
                    m0Var.f46771n = m48957o0(strTrim);
                    break;
                case 17:
                    m0Var.f46772o = m48957o0(strTrim);
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    m0Var.f46773p = m48957o0(strTrim);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m48979J(C12803g.r rVar, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            switch (a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()]) {
                case 26:
                    rVar.f46795r = m48957o0(strTrim);
                    break;
                case 27:
                    rVar.f46796s = m48957o0(strTrim);
                    break;
                case 28:
                    C12803g.p pVarM48957o0 = m48957o0(strTrim);
                    rVar.f46797t = pVarM48957o0;
                    if (pVarM48957o0.m48800k()) {
                        throw new C12806j("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                    break;
                case 29:
                    C12803g.p pVarM48957o1 = m48957o0(strTrim);
                    rVar.f46798u = pVarM48957o1;
                    if (pVarM48957o1.m48800k()) {
                        throw new C12806j("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new C12806j("Invalid value for attribute markerUnits");
                        }
                        rVar.f46794q = true;
                    } else {
                        rVar.f46794q = false;
                    }
                    break;
                case 31:
                    if ("auto".equals(strTrim)) {
                        rVar.f46799v = Float.valueOf(Float.NaN);
                    } else {
                        rVar.f46799v = Float.valueOf(m48947f0(strTrim));
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    public final Matrix m48980J0(String str) throws C12806j {
        Matrix matrix = new Matrix();
        i iVar = new i(str);
        iVar.m49045A();
        while (!iVar.m49053h()) {
            String strM49060o = iVar.m49060o();
            if (strM49060o == null) {
                throw new C12806j("Bad transform function encountered in transform list: " + str);
            }
            switch (strM49060o) {
                case "matrix":
                    iVar.m49045A();
                    float fM49059n = iVar.m49059n();
                    iVar.m49071z();
                    float fM49059n2 = iVar.m49059n();
                    iVar.m49071z();
                    float fM49059n3 = iVar.m49059n();
                    iVar.m49071z();
                    float fM49059n4 = iVar.m49059n();
                    iVar.m49071z();
                    float fM49059n5 = iVar.m49059n();
                    iVar.m49071z();
                    float fM49059n6 = iVar.m49059n();
                    iVar.m49045A();
                    if (Float.isNaN(fM49059n6) || !iVar.m49051f(')')) {
                        throw new C12806j("Invalid transform list: " + str);
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fM49059n, fM49059n3, fM49059n5, fM49059n2, fM49059n4, fM49059n6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    iVar.m49045A();
                    float fM49059n7 = iVar.m49059n();
                    float fM49069x = iVar.m49069x();
                    float fM49069x2 = iVar.m49069x();
                    iVar.m49045A();
                    if (Float.isNaN(fM49059n7) || !iVar.m49051f(')')) {
                        throw new C12806j("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(fM49069x)) {
                        matrix.preRotate(fM49059n7);
                    } else {
                        if (Float.isNaN(fM49069x2)) {
                            throw new C12806j("Invalid transform list: " + str);
                        }
                        matrix.preRotate(fM49059n7, fM49069x, fM49069x2);
                    }
                    break;
                    break;
                case "scale":
                    iVar.m49045A();
                    float fM49059n8 = iVar.m49059n();
                    float fM49069x3 = iVar.m49069x();
                    iVar.m49045A();
                    if (Float.isNaN(fM49059n8) || !iVar.m49051f(')')) {
                        throw new C12806j("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fM49069x3)) {
                        matrix.preScale(fM49059n8, fM49069x3);
                    } else {
                        matrix.preScale(fM49059n8, fM49059n8);
                    }
                    break;
                    break;
                case "skewX":
                    iVar.m49045A();
                    float fM49059n9 = iVar.m49059n();
                    iVar.m49045A();
                    if (Float.isNaN(fM49059n9) || !iVar.m49051f(')')) {
                        throw new C12806j("Invalid transform list: " + str);
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fM49059n9)), 0.0f);
                    break;
                    break;
                case "skewY":
                    iVar.m49045A();
                    float fM49059n10 = iVar.m49059n();
                    iVar.m49045A();
                    if (Float.isNaN(fM49059n10) || !iVar.m49051f(')')) {
                        throw new C12806j("Invalid transform list: " + str);
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fM49059n10)));
                    break;
                    break;
                case "translate":
                    iVar.m49045A();
                    float fM49059n11 = iVar.m49059n();
                    float fM49069x4 = iVar.m49069x();
                    iVar.m49045A();
                    if (Float.isNaN(fM49059n11) || !iVar.m49051f(')')) {
                        throw new C12806j("Invalid transform list: " + str);
                    }
                    if (!Float.isNaN(fM49069x4)) {
                        matrix.preTranslate(fM49059n11, fM49069x4);
                    } else {
                        matrix.preTranslate(fM49059n11, 0.0f);
                    }
                    break;
                    break;
                default:
                    throw new C12806j("Invalid transform list fn: " + strM49060o + ")");
            }
            if (iVar.m49053h()) {
                return matrix;
            }
            iVar.m49071z();
        }
        return matrix;
    }

    /* JADX INFO: renamed from: K */
    public final void m48981K(C12803g.s sVar, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                sVar.f46803q = m48957o0(strTrim);
            } else if (i11 == 2) {
                sVar.f46804r = m48957o0(strTrim);
            } else if (i11 == 3) {
                C12803g.p pVarM48957o0 = m48957o0(strTrim);
                sVar.f46805s = pVarM48957o0;
                if (pVarM48957o0.m48800k()) {
                    throw new C12806j("Invalid <mask> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                C12803g.p pVarM48957o1 = m48957o0(strTrim);
                sVar.f46806t = pVarM48957o1;
                if (pVarM48957o1.m48800k()) {
                    throw new C12806j("Invalid <mask> element. height cannot be negative");
                }
            } else if (i11 != 43) {
                if (i11 != 44) {
                    continue;
                } else if ("objectBoundingBox".equals(strTrim)) {
                    sVar.f46802p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new C12806j("Invalid value for attribute maskContentUnits");
                    }
                    sVar.f46802p = Boolean.TRUE;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                sVar.f46801o = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new C12806j("Invalid value for attribute maskUnits");
                }
                sVar.f46801o = Boolean.TRUE;
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    public final void m48982K0(InputStream inputStream) throws C12806j {
        Log.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            f fVar = new f(this, null);
            xMLReader.setContentHandler(fVar);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", fVar);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e10) {
            throw new C12806j("Stream error", e10);
        } catch (ParserConfigurationException e11) {
            throw new C12806j("XML parser problem", e11);
        } catch (SAXException e12) {
            throw new C12806j("SVG parse error", e12);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m48983L(C12803g.v vVar, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 8) {
                vVar.f46811o = m48965u0(strTrim);
            } else if (i11 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(m48947f0(strTrim));
                vVar.f46812p = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new C12806j("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    /* JADX INFO: renamed from: L0 */
    public final void m48984L0(InputStream inputStream, boolean z10) throws C12806j {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                j jVar = new j(xmlPullParserNewPullParser);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        m49003W0();
                    } else if (eventType == 8) {
                        Log.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        i iVar = new i(xmlPullParserNewPullParser.getText());
                        m49031r(iVar.m49063r(), m49036x0(iVar));
                    } else if (eventType == 10) {
                        if (z10 && this.f46887a.m48762m() == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                Log.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                m48982K0(inputStream);
                                return;
                            } catch (IOException unused) {
                                Log.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        m49005X0(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, jVar);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        m49029p(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        m49014e1(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        m49012c1(xmlPullParserNewPullParser.getText());
                    }
                }
                m49028o();
            } catch (IOException e10) {
                throw new C12806j("Stream error", e10);
            }
        } catch (XmlPullParserException e11) {
            throw new C12806j("XML parser problem", e11);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m48985M(C12803g.y yVar, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                yVar.f46822t = m48957o0(strTrim);
            } else if (i11 == 2) {
                yVar.f46823u = m48957o0(strTrim);
            } else if (i11 == 3) {
                C12803g.p pVarM48957o0 = m48957o0(strTrim);
                yVar.f46824v = pVarM48957o0;
                if (pVarM48957o0.m48800k()) {
                    throw new C12806j("Invalid <pattern> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                C12803g.p pVarM48957o1 = m48957o0(strTrim);
                yVar.f46825w = pVarM48957o1;
                if (pVarM48957o1.m48800k()) {
                    throw new C12806j("Invalid <pattern> element. height cannot be negative");
                }
            } else if (i11 != 6) {
                switch (i11) {
                    case RequestError.NETWORK_FAILURE /* 40 */:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new C12806j("Invalid value for attribute patternUnits");
                            }
                            yVar.f46819q = Boolean.TRUE;
                        } else {
                            yVar.f46819q = Boolean.FALSE;
                        }
                        break;
                    case RequestError.NO_DEV_KEY /* 41 */:
                        if (!"objectBoundingBox".equals(strTrim)) {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                throw new C12806j("Invalid value for attribute patternContentUnits");
                            }
                            yVar.f46820r = Boolean.TRUE;
                        } else {
                            yVar.f46820r = Boolean.FALSE;
                        }
                        break;
                    case 42:
                        yVar.f46821s = m48980J0(strTrim);
                        break;
                }
            } else if (BuildConfig.FLAVOR.equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                yVar.f46826x = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final void m48986N(C12803g.z zVar, Attributes attributes, String str) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            if (g.m49043a(attributes.getLocalName(i10)) == g.points) {
                i iVar = new i(attributes.getValue(i10));
                ArrayList arrayList = new ArrayList();
                iVar.m49045A();
                while (!iVar.m49053h()) {
                    float fM49059n = iVar.m49059n();
                    if (Float.isNaN(fM49059n)) {
                        throw new C12806j("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    iVar.m49071z();
                    float fM49059n2 = iVar.m49059n();
                    if (Float.isNaN(fM49059n2)) {
                        throw new C12806j("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    iVar.m49071z();
                    arrayList.add(Float.valueOf(fM49059n));
                    arrayList.add(Float.valueOf(fM49059n2));
                }
                zVar.f46827o = new float[arrayList.size()];
                int size = arrayList.size();
                int i11 = 0;
                int i12 = 0;
                while (i12 < size) {
                    Object obj = arrayList.get(i12);
                    i12++;
                    zVar.f46827o[i11] = ((Float) obj).floatValue();
                    i11++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m48987O(C12803g.q0 q0Var, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 35) {
                q0Var.f46792p = m48957o0(strTrim);
            } else if (i11 != 36) {
                switch (i11) {
                    case 12:
                        q0Var.f46789m = m48957o0(strTrim);
                        break;
                    case 13:
                        q0Var.f46790n = m48957o0(strTrim);
                        break;
                    case 14:
                        C12803g.p pVarM48957o0 = m48957o0(strTrim);
                        q0Var.f46791o = pVarM48957o0;
                        if (pVarM48957o0.m48800k()) {
                            throw new C12806j("Invalid <radialGradient> element. r cannot be negative");
                        }
                        break;
                        break;
                }
            } else {
                q0Var.f46793q = m48957o0(strTrim);
            }
        }
    }

    /* JADX INFO: renamed from: O0 */
    public final void m48988O0(Attributes attributes) throws C12806j {
        m49024l("<path>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.v vVar = new C12803g.v();
        vVar.f46774a = this.f46887a;
        vVar.f46775b = this.f46888b;
        m48973D(vVar, attributes);
        m48995S(vVar, attributes);
        m49002W(vVar, attributes);
        m48972C(vVar, attributes);
        m48983L(vVar, attributes);
        this.f46888b.mo48778i(vVar);
    }

    /* JADX INFO: renamed from: P */
    public final void m48989P(C12803g.b0 b0Var, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                b0Var.f46623o = m48957o0(strTrim);
            } else if (i11 == 2) {
                b0Var.f46624p = m48957o0(strTrim);
            } else if (i11 == 3) {
                C12803g.p pVarM48957o0 = m48957o0(strTrim);
                b0Var.f46625q = pVarM48957o0;
                if (pVarM48957o0.m48800k()) {
                    throw new C12806j("Invalid <rect> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                C12803g.p pVarM48957o1 = m48957o0(strTrim);
                b0Var.f46626r = pVarM48957o1;
                if (pVarM48957o1.m48800k()) {
                    throw new C12806j("Invalid <rect> element. height cannot be negative");
                }
            } else if (i11 == 10) {
                C12803g.p pVarM48957o2 = m48957o0(strTrim);
                b0Var.f46627s = pVarM48957o2;
                if (pVarM48957o2.m48800k()) {
                    throw new C12806j("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i11 != 11) {
                continue;
            } else {
                C12803g.p pVarM48957o3 = m48957o0(strTrim);
                b0Var.f46628t = pVarM48957o3;
                if (pVarM48957o3.m48800k()) {
                    throw new C12806j("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    /* JADX INFO: renamed from: P0 */
    public final void m48990P0(Attributes attributes) throws C12806j {
        m49024l("<pattern>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.y yVar = new C12803g.y();
        yVar.f46774a = this.f46887a;
        yVar.f46775b = this.f46888b;
        m48973D(yVar, attributes);
        m48995S(yVar, attributes);
        m48972C(yVar, attributes);
        m49006Y(yVar, attributes);
        m48985M(yVar, attributes);
        this.f46888b.mo48778i(yVar);
        this.f46888b = yVar;
    }

    /* JADX INFO: renamed from: Q */
    public final void m48991Q(C12803g.f0 f0Var, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                f0Var.f46732q = m48957o0(strTrim);
            } else if (i11 == 2) {
                f0Var.f46733r = m48957o0(strTrim);
            } else if (i11 == 3) {
                C12803g.p pVarM48957o0 = m48957o0(strTrim);
                f0Var.f46734s = pVarM48957o0;
                if (pVarM48957o0.m48800k()) {
                    throw new C12806j("Invalid <svg> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                C12803g.p pVarM48957o1 = m48957o0(strTrim);
                f0Var.f46735t = pVarM48957o1;
                if (pVarM48957o1.m48800k()) {
                    throw new C12806j("Invalid <svg> element. height cannot be negative");
                }
            } else if (i11 == 5) {
                f0Var.f46736u = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    public final void m48992Q0(Attributes attributes) throws C12806j {
        m49024l("<polygon>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.z a0Var = new C12803g.a0();
        a0Var.f46774a = this.f46887a;
        a0Var.f46775b = this.f46888b;
        m48973D(a0Var, attributes);
        m48995S(a0Var, attributes);
        m49002W(a0Var, attributes);
        m48972C(a0Var, attributes);
        m48986N(a0Var, attributes, "polygon");
        this.f46888b.mo48778i(a0Var);
    }

    /* JADX INFO: renamed from: R */
    public final void m48993R(C12803g.d0 d0Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()] == 37) {
                d0Var.f46638h = m49027n0(strTrim);
            }
        }
    }

    /* JADX INFO: renamed from: R0 */
    public final void m48994R0(Attributes attributes) throws C12806j {
        m49024l("<polyline>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.z zVar = new C12803g.z();
        zVar.f46774a = this.f46887a;
        zVar.f46775b = this.f46888b;
        m48973D(zVar, attributes);
        m48995S(zVar, attributes);
        m49002W(zVar, attributes);
        m48972C(zVar, attributes);
        m48986N(zVar, attributes, "polyline");
        this.f46888b.mo48778i(zVar);
    }

    /* JADX INFO: renamed from: S */
    public final void m48995S(C12803g.l0 l0Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (strTrim.length() != 0) {
                int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
                if (i11 == 45) {
                    m48928E0(l0Var, strTrim);
                } else if (i11 != 46) {
                    if (l0Var.f46766e == null) {
                        l0Var.f46766e = new C12803g.e0();
                    }
                    m48935S0(l0Var.f46766e, attributes.getLocalName(i10), attributes.getValue(i10).trim());
                } else {
                    l0Var.f46768g = C12798b.m48688f(strTrim);
                }
            }
        }
    }

    /* JADX INFO: renamed from: T */
    public final void m48996T(C12803g.u0 u0Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            if (a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()] == 6 && (BuildConfig.FLAVOR.equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10)))) {
                u0Var.f46809o = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final void m48997T0(Attributes attributes) throws C12806j {
        m49024l("<radialGradient>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.q0 q0Var = new C12803g.q0();
        q0Var.f46774a = this.f46887a;
        q0Var.f46775b = this.f46888b;
        m48973D(q0Var, attributes);
        m48995S(q0Var, attributes);
        m48975F(q0Var, attributes);
        m48987O(q0Var, attributes);
        this.f46888b.mo48778i(q0Var);
        this.f46888b = q0Var;
    }

    /* JADX INFO: renamed from: U */
    public final void m48998U(C12803g.z0 z0Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 != 6) {
                if (i11 == 39) {
                    z0Var.f46829p = m48957o0(strTrim);
                }
            } else if (BuildConfig.FLAVOR.equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10))) {
                z0Var.f46828o = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: U0 */
    public final void m48999U0(Attributes attributes) throws C12806j {
        m49024l("<rect>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.b0 b0Var = new C12803g.b0();
        b0Var.f46774a = this.f46887a;
        b0Var.f46775b = this.f46888b;
        m48973D(b0Var, attributes);
        m48995S(b0Var, attributes);
        m49002W(b0Var, attributes);
        m48972C(b0Var, attributes);
        m48989P(b0Var, attributes);
        this.f46888b.mo48778i(b0Var);
    }

    /* JADX INFO: renamed from: V */
    public final void m49000V(C12803g.a1 a1Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                a1Var.f46615o = m48958p0(strTrim);
            } else if (i11 == 2) {
                a1Var.f46616p = m48958p0(strTrim);
            } else if (i11 == 19) {
                a1Var.f46617q = m48958p0(strTrim);
            } else if (i11 == 20) {
                a1Var.f46618r = m48958p0(strTrim);
            }
        }
    }

    /* JADX INFO: renamed from: V0 */
    public final void m49001V0(Attributes attributes) throws C12806j {
        m49024l("<solidColor>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.c0 c0Var = new C12803g.c0();
        c0Var.f46774a = this.f46887a;
        c0Var.f46775b = this.f46888b;
        m48973D(c0Var, attributes);
        m48995S(c0Var, attributes);
        this.f46888b.mo48778i(c0Var);
        this.f46888b = c0Var;
    }

    /* JADX INFO: renamed from: W */
    public final void m49002W(C12803g.n nVar, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            if (g.m49043a(attributes.getLocalName(i10)) == g.transform) {
                nVar.mo48793k(m48980J0(attributes.getValue(i10)));
            }
        }
    }

    /* JADX INFO: renamed from: W0 */
    public final void m49003W0() {
        this.f46887a = new C12803g();
    }

    /* JADX INFO: renamed from: X */
    public final void m49004X(C12803g.e1 e1Var, Attributes attributes) throws C12806j {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 1) {
                e1Var.f46725q = m48957o0(strTrim);
            } else if (i11 == 2) {
                e1Var.f46726r = m48957o0(strTrim);
            } else if (i11 == 3) {
                C12803g.p pVarM48957o0 = m48957o0(strTrim);
                e1Var.f46727s = pVarM48957o0;
                if (pVarM48957o0.m48800k()) {
                    throw new C12806j("Invalid <use> element. width cannot be negative");
                }
            } else if (i11 == 4) {
                C12803g.p pVarM48957o1 = m48957o0(strTrim);
                e1Var.f46728t = pVarM48957o1;
                if (pVarM48957o1.m48800k()) {
                    throw new C12806j("Invalid <use> element. height cannot be negative");
                }
            } else if (i11 == 6 && (BuildConfig.FLAVOR.equals(attributes.getURI(i10)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i10)))) {
                e1Var.f46724p = strTrim;
            }
        }
    }

    /* JADX INFO: renamed from: X0 */
    public final void m49005X0(String str, String str2, String str3, Attributes attributes) throws C12806j {
        if (this.f46889c) {
            this.f46890d++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || BuildConfig.FLAVOR.equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            h hVarM49044a = h.m49044a(str2);
            switch (a.f46896a[hVarM49044a.ordinal()]) {
                case 1:
                    m49010a1(attributes);
                    break;
                case 2:
                case 3:
                    m49030q(attributes);
                    break;
                case 4:
                    m49025m(attributes);
                    break;
                case 5:
                    m49020i1(attributes);
                    break;
                case 6:
                    m48988O0(attributes);
                    break;
                case 7:
                    m48999U0(attributes);
                    break;
                case 8:
                    m49019i(attributes);
                    break;
                case 9:
                    m49026n(attributes);
                    break;
                case 10:
                    m49033v(attributes);
                    break;
                case 11:
                    m48994R0(attributes);
                    break;
                case 12:
                    m48992Q0(attributes);
                    break;
                case 13:
                    m49013d1(attributes);
                    break;
                case 14:
                    m49018h1(attributes);
                    break;
                case 15:
                    m49016g1(attributes);
                    break;
                case 16:
                    m49023k1(attributes);
                    break;
                case 17:
                    m49011b1(attributes);
                    break;
                case MlKitException.UNSUPPORTED /* 18 */:
                    m49035x(attributes);
                    break;
                case 19:
                    m49034w(attributes);
                    break;
                case 20:
                    m48997T0(attributes);
                    break;
                case 21:
                    m49007Y0(attributes);
                    break;
                case 22:
                case 23:
                    this.f46891e = true;
                    this.f46892f = hVarM49044a;
                    break;
                case 24:
                    m49022k(attributes);
                    break;
                case 25:
                    m49015f1(attributes);
                    break;
                case 26:
                    m48990P0(attributes);
                    break;
                case 27:
                    m49032u(attributes);
                    break;
                case 28:
                    m49021j1(attributes);
                    break;
                case 29:
                    m49037y(attributes);
                    break;
                case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                    m49009Z0(attributes);
                    break;
                case 31:
                    m49001V0(attributes);
                    break;
                default:
                    this.f46889c = true;
                    this.f46890d = 1;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m49006Y(C12803g.r0 r0Var, Attributes attributes) {
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 7) {
                m48967w0(r0Var, strTrim);
            } else if (i11 == 87) {
                r0Var.f46800p = m48934N0(strTrim);
            }
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m49007Y0(Attributes attributes) throws C12806j {
        m49024l("<stop>", new Object[0]);
        C12803g.j0 j0Var = this.f46888b;
        if (j0Var == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof C12803g.j)) {
            throw new C12806j("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        C12803g.d0 d0Var = new C12803g.d0();
        d0Var.f46774a = this.f46887a;
        d0Var.f46775b = this.f46888b;
        m48973D(d0Var, attributes);
        m48995S(d0Var, attributes);
        m48993R(d0Var, attributes);
        this.f46888b.mo48778i(d0Var);
        this.f46888b = d0Var;
    }

    /* JADX INFO: renamed from: Z */
    public final void m49008Z(String str) {
        this.f46887a.m48752a(new C12798b(C12798b.f.screen, C12798b.u.Document).m48695d(str));
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m49009Z0(Attributes attributes) throws C12806j {
        m49024l("<style>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        String str = "all";
        boolean zEquals = true;
        for (int i10 = 0; i10 < attributes.getLength(); i10++) {
            String strTrim = attributes.getValue(i10).trim();
            int i11 = a.f46897b[g.m49043a(attributes.getLocalName(i10)).ordinal()];
            if (i11 == 88) {
                zEquals = strTrim.equals("text/css");
            } else if (i11 == 89) {
                str = strTrim;
            }
        }
        if (zEquals && C12798b.m48686b(str, C12798b.f.screen)) {
            this.f46894h = true;
        } else {
            this.f46889c = true;
            this.f46890d = 1;
        }
    }

    /* JADX INFO: renamed from: a1 */
    public final void m49010a1(Attributes attributes) throws C12806j {
        m49024l("<svg>", new Object[0]);
        C12803g.f0 f0Var = new C12803g.f0();
        f0Var.f46774a = this.f46887a;
        f0Var.f46775b = this.f46888b;
        m48973D(f0Var, attributes);
        m48995S(f0Var, attributes);
        m48972C(f0Var, attributes);
        m49006Y(f0Var, attributes);
        m48991Q(f0Var, attributes);
        C12803g.j0 j0Var = this.f46888b;
        if (j0Var == null) {
            this.f46887a.m48770u(f0Var);
        } else {
            j0Var.mo48778i(f0Var);
        }
        this.f46888b = f0Var;
    }

    /* JADX INFO: renamed from: b1 */
    public final void m49011b1(Attributes attributes) throws C12806j {
        m49024l("<symbol>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.r0 t0Var = new C12803g.t0();
        t0Var.f46774a = this.f46887a;
        t0Var.f46775b = this.f46888b;
        m48973D(t0Var, attributes);
        m48995S(t0Var, attributes);
        m48972C(t0Var, attributes);
        m49006Y(t0Var, attributes);
        this.f46888b.mo48778i(t0Var);
        this.f46888b = t0Var;
    }

    /* JADX INFO: renamed from: c1 */
    public final void m49012c1(String str) {
        if (this.f46889c) {
            return;
        }
        if (this.f46891e) {
            if (this.f46893g == null) {
                this.f46893g = new StringBuilder(str.length());
            }
            this.f46893g.append(str);
        } else if (this.f46894h) {
            if (this.f46895i == null) {
                this.f46895i = new StringBuilder(str.length());
            }
            this.f46895i.append(str);
        } else if (this.f46888b instanceof C12803g.y0) {
            m49017h(str);
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m49013d1(Attributes attributes) throws C12806j {
        m49024l("<text>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.w0 w0Var = new C12803g.w0();
        w0Var.f46774a = this.f46887a;
        w0Var.f46775b = this.f46888b;
        m48973D(w0Var, attributes);
        m48995S(w0Var, attributes);
        m49002W(w0Var, attributes);
        m48972C(w0Var, attributes);
        m49000V(w0Var, attributes);
        this.f46888b.mo48778i(w0Var);
        this.f46888b = w0Var;
    }

    /* JADX INFO: renamed from: e1 */
    public final void m49014e1(char[] cArr, int i10, int i11) {
        if (this.f46889c) {
            return;
        }
        if (this.f46891e) {
            if (this.f46893g == null) {
                this.f46893g = new StringBuilder(i11);
            }
            this.f46893g.append(cArr, i10, i11);
        } else if (this.f46894h) {
            if (this.f46895i == null) {
                this.f46895i = new StringBuilder(i11);
            }
            this.f46895i.append(cArr, i10, i11);
        } else if (this.f46888b instanceof C12803g.y0) {
            m49017h(new String(cArr, i10, i11));
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m49015f1(Attributes attributes) throws C12806j {
        m49024l("<textPath>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.z0 z0Var = new C12803g.z0();
        z0Var.f46774a = this.f46887a;
        z0Var.f46775b = this.f46888b;
        m48973D(z0Var, attributes);
        m48995S(z0Var, attributes);
        m48972C(z0Var, attributes);
        m48998U(z0Var, attributes);
        this.f46888b.mo48778i(z0Var);
        this.f46888b = z0Var;
        C12803g.j0 j0Var = z0Var.f46775b;
        if (j0Var instanceof C12803g.b1) {
            z0Var.m48813o((C12803g.b1) j0Var);
        } else {
            z0Var.m48813o(((C12803g.x0) j0Var).mo48779d());
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final void m49016g1(Attributes attributes) throws C12806j {
        m49024l("<tref>", new Object[0]);
        C12803g.j0 j0Var = this.f46888b;
        if (j0Var == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof C12803g.y0)) {
            throw new C12806j("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        C12803g.u0 u0Var = new C12803g.u0();
        u0Var.f46774a = this.f46887a;
        u0Var.f46775b = this.f46888b;
        m48973D(u0Var, attributes);
        m48995S(u0Var, attributes);
        m48972C(u0Var, attributes);
        m48996T(u0Var, attributes);
        this.f46888b.mo48778i(u0Var);
        C12803g.j0 j0Var2 = u0Var.f46775b;
        if (j0Var2 instanceof C12803g.b1) {
            u0Var.m48802o((C12803g.b1) j0Var2);
        } else {
            u0Var.m48802o(((C12803g.x0) j0Var2).mo48779d());
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m49017h(String str) {
        C12803g.h0 h0Var = (C12803g.h0) this.f46888b;
        int size = h0Var.f46738i.size();
        C12803g.n0 n0Var = size == 0 ? null : h0Var.f46738i.get(size - 1);
        if (!(n0Var instanceof C12803g.c1)) {
            this.f46888b.mo48778i(new C12803g.c1(str));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        C12803g.c1 c1Var = (C12803g.c1) n0Var;
        sb2.append(c1Var.f46633c);
        sb2.append(str);
        c1Var.f46633c = sb2.toString();
    }

    /* JADX INFO: renamed from: h1 */
    public final void m49018h1(Attributes attributes) throws C12806j {
        m49024l("<tspan>", new Object[0]);
        C12803g.j0 j0Var = this.f46888b;
        if (j0Var == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        if (!(j0Var instanceof C12803g.y0)) {
            throw new C12806j("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        C12803g.v0 v0Var = new C12803g.v0();
        v0Var.f46774a = this.f46887a;
        v0Var.f46775b = this.f46888b;
        m48973D(v0Var, attributes);
        m48995S(v0Var, attributes);
        m48972C(v0Var, attributes);
        m49000V(v0Var, attributes);
        this.f46888b.mo48778i(v0Var);
        this.f46888b = v0Var;
        C12803g.j0 j0Var2 = v0Var.f46775b;
        if (j0Var2 instanceof C12803g.b1) {
            v0Var.m48803o((C12803g.b1) j0Var2);
        } else {
            v0Var.m48803o(((C12803g.x0) j0Var2).mo48779d());
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m49019i(Attributes attributes) throws C12806j {
        m49024l("<circle>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.d dVar = new C12803g.d();
        dVar.f46774a = this.f46887a;
        dVar.f46775b = this.f46888b;
        m48973D(dVar, attributes);
        m48995S(dVar, attributes);
        m49002W(dVar, attributes);
        m48972C(dVar, attributes);
        m48970A(dVar, attributes);
        this.f46888b.mo48778i(dVar);
    }

    /* JADX INFO: renamed from: i1 */
    public final void m49020i1(Attributes attributes) throws C12806j {
        m49024l("<use>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.e1 e1Var = new C12803g.e1();
        e1Var.f46774a = this.f46887a;
        e1Var.f46775b = this.f46888b;
        m48973D(e1Var, attributes);
        m48995S(e1Var, attributes);
        m49002W(e1Var, attributes);
        m48972C(e1Var, attributes);
        m49004X(e1Var, attributes);
        this.f46888b.mo48778i(e1Var);
        this.f46888b = e1Var;
    }

    /* JADX INFO: renamed from: j1 */
    public final void m49021j1(Attributes attributes) throws C12806j {
        m49024l("<view>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.r0 f1Var = new C12803g.f1();
        f1Var.f46774a = this.f46887a;
        f1Var.f46775b = this.f46888b;
        m48973D(f1Var, attributes);
        m48972C(f1Var, attributes);
        m49006Y(f1Var, attributes);
        this.f46888b.mo48778i(f1Var);
        this.f46888b = f1Var;
    }

    /* JADX INFO: renamed from: k */
    public final void m49022k(Attributes attributes) throws C12806j {
        m49024l("<clipPath>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.e eVar = new C12803g.e();
        eVar.f46774a = this.f46887a;
        eVar.f46775b = this.f46888b;
        m48973D(eVar, attributes);
        m48995S(eVar, attributes);
        m49002W(eVar, attributes);
        m48972C(eVar, attributes);
        m48971B(eVar, attributes);
        this.f46888b.mo48778i(eVar);
        this.f46888b = eVar;
    }

    /* JADX INFO: renamed from: k1 */
    public final void m49023k1(Attributes attributes) throws C12806j {
        m49024l("<switch>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.s0 s0Var = new C12803g.s0();
        s0Var.f46774a = this.f46887a;
        s0Var.f46775b = this.f46888b;
        m48973D(s0Var, attributes);
        m48995S(s0Var, attributes);
        m49002W(s0Var, attributes);
        m48972C(s0Var, attributes);
        this.f46888b.mo48778i(s0Var);
        this.f46888b = s0Var;
    }

    /* JADX INFO: renamed from: l */
    public final void m49024l(String str, Object... objArr) {
    }

    /* JADX INFO: renamed from: m */
    public final void m49025m(Attributes attributes) throws C12806j {
        m49024l("<defs>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.h hVar = new C12803g.h();
        hVar.f46774a = this.f46887a;
        hVar.f46775b = this.f46888b;
        m48973D(hVar, attributes);
        m48995S(hVar, attributes);
        m49002W(hVar, attributes);
        this.f46888b.mo48778i(hVar);
        this.f46888b = hVar;
    }

    /* JADX INFO: renamed from: n */
    public final void m49026n(Attributes attributes) throws C12806j {
        m49024l("<ellipse>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.i iVar = new C12803g.i();
        iVar.f46774a = this.f46887a;
        iVar.f46775b = this.f46888b;
        m48973D(iVar, attributes);
        m48995S(iVar, attributes);
        m49002W(iVar, attributes);
        m48972C(iVar, attributes);
        m48974E(iVar, attributes);
        this.f46888b.mo48778i(iVar);
    }

    /* JADX INFO: renamed from: n0 */
    public final Float m49027n0(String str) throws C12806j {
        if (str.length() == 0) {
            throw new C12806j("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z10 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z10 = false;
        }
        try {
            float fM48949g0 = m48949g0(str, 0, length);
            float f10 = 100.0f;
            if (z10) {
                fM48949g0 /= 100.0f;
            }
            if (fM48949g0 < 0.0f) {
                f10 = 0.0f;
            } else if (fM48949g0 <= 100.0f) {
                f10 = fM48949g0;
            }
            return Float.valueOf(f10);
        } catch (NumberFormatException e10) {
            throw new C12806j("Invalid offset value in <stop>: " + str, e10);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m49028o() {
    }

    /* JADX INFO: renamed from: p */
    public final void m49029p(String str, String str2, String str3) {
        if (this.f46889c) {
            int i10 = this.f46890d - 1;
            this.f46890d = i10;
            if (i10 == 0) {
                this.f46889c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || BuildConfig.FLAVOR.equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i11 = a.f46896a[h.m49044a(str2).ordinal()];
            if (i11 != 1 && i11 != 2 && i11 != 4 && i11 != 5 && i11 != 13 && i11 != 14) {
                switch (i11) {
                    case 22:
                    case 23:
                        this.f46891e = false;
                        StringBuilder sb2 = this.f46893g;
                        if (sb2 != null) {
                            h hVar = this.f46892f;
                            if (hVar == h.title) {
                                this.f46887a.m48771v(sb2.toString());
                            } else if (hVar == h.desc) {
                                this.f46887a.m48766q(sb2.toString());
                            }
                            this.f46893g.setLength(0);
                        }
                        break;
                    case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                        StringBuilder sb3 = this.f46895i;
                        if (sb3 != null) {
                            this.f46894h = false;
                            m49008Z(sb3.toString());
                            this.f46895i.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.f46888b = ((C12803g.n0) this.f46888b).f46775b;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m49030q(Attributes attributes) throws C12806j {
        m49024l("<g>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.m mVar = new C12803g.m();
        mVar.f46774a = this.f46887a;
        mVar.f46775b = this.f46888b;
        m48973D(mVar, attributes);
        m48995S(mVar, attributes);
        m49002W(mVar, attributes);
        m48972C(mVar, attributes);
        this.f46888b.mo48778i(mVar);
        this.f46888b = mVar;
    }

    /* JADX INFO: renamed from: r */
    public final void m49031r(String str, Map<String, String> map) {
        if (str.equals("xml-stylesheet")) {
            C12803g.m48750k();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m49032u(Attributes attributes) throws C12806j {
        m49024l("<image>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.o oVar = new C12803g.o();
        oVar.f46774a = this.f46887a;
        oVar.f46775b = this.f46888b;
        m48973D(oVar, attributes);
        m48995S(oVar, attributes);
        m49002W(oVar, attributes);
        m48972C(oVar, attributes);
        m48976G(oVar, attributes);
        this.f46888b.mo48778i(oVar);
        this.f46888b = oVar;
    }

    /* JADX INFO: renamed from: v */
    public final void m49033v(Attributes attributes) throws C12806j {
        m49024l("<line>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.q qVar = new C12803g.q();
        qVar.f46774a = this.f46887a;
        qVar.f46775b = this.f46888b;
        m48973D(qVar, attributes);
        m48995S(qVar, attributes);
        m49002W(qVar, attributes);
        m48972C(qVar, attributes);
        m48977H(qVar, attributes);
        this.f46888b.mo48778i(qVar);
    }

    /* JADX INFO: renamed from: w */
    public final void m49034w(Attributes attributes) throws C12806j {
        m49024l("<linearGradient>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.m0 m0Var = new C12803g.m0();
        m0Var.f46774a = this.f46887a;
        m0Var.f46775b = this.f46888b;
        m48973D(m0Var, attributes);
        m48995S(m0Var, attributes);
        m48975F(m0Var, attributes);
        m48978I(m0Var, attributes);
        this.f46888b.mo48778i(m0Var);
        this.f46888b = m0Var;
    }

    /* JADX INFO: renamed from: x */
    public final void m49035x(Attributes attributes) throws C12806j {
        m49024l("<marker>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.r rVar = new C12803g.r();
        rVar.f46774a = this.f46887a;
        rVar.f46775b = this.f46888b;
        m48973D(rVar, attributes);
        m48995S(rVar, attributes);
        m48972C(rVar, attributes);
        m49006Y(rVar, attributes);
        m48979J(rVar, attributes);
        this.f46888b.mo48778i(rVar);
        this.f46888b = rVar;
    }

    /* JADX INFO: renamed from: x0 */
    public final Map<String, String> m49036x0(i iVar) {
        HashMap map = new HashMap();
        iVar.m49045A();
        String strM49064s = iVar.m49064s('=');
        while (strM49064s != null) {
            iVar.m49051f('=');
            map.put(strM49064s, iVar.m49062q());
            iVar.m49045A();
            strM49064s = iVar.m49064s('=');
        }
        return map;
    }

    /* JADX INFO: renamed from: y */
    public final void m49037y(Attributes attributes) throws C12806j {
        m49024l("<mask>", new Object[0]);
        if (this.f46888b == null) {
            throw new C12806j("Invalid document. Root element must be <svg>");
        }
        C12803g.s sVar = new C12803g.s();
        sVar.f46774a = this.f46887a;
        sVar.f46775b = this.f46888b;
        m48973D(sVar, attributes);
        m48995S(sVar, attributes);
        m48972C(sVar, attributes);
        m48981K(sVar, attributes);
        this.f46888b.mo48778i(sVar);
        this.f46888b = sVar;
    }

    /* JADX INFO: renamed from: z */
    public C12803g m49038z(InputStream inputStream, boolean z10) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i10 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i10 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(Barcode.FORMAT_AZTEC);
            m48984L0(inputStream, z10);
            return this.f46887a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }
}
