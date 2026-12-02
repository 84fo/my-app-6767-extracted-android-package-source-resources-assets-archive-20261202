package p603yr;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import bs.C1400d;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextViewStyle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p065d3.C3552i;
import p397qr.C10380c6;
import p571xq.C12934j;
import p632zr.InterfaceC13915a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7223q0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yr.h0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a)\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u0010\u001a\u00020\u0006*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a9\u0010\u0012\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011\u001a#\u0010\u0014\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0019\u0010\u001b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m29992d2 = {"Landroid/widget/TextView;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextViewStyle;", "styles", BuildConfig.FLAVOR, "Lyr/e0;", "excludedStyleElements", BuildConfig.FLAVOR, "k", "(Landroid/widget/TextView;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextViewStyle;Ljava/util/Set;)V", BuildConfig.FLAVOR, "fontName", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$FontWeight;", "fontWeight", "Lkotlin/Function1;", "Landroid/graphics/Typeface;", "onRemoteFontDownloaded", "h", "(Landroid/widget/TextView;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$FontWeight;Lkotlin/jvm/functions/Function1;)V", "e", "newTypeface", "g", "(Landroid/widget/TextView;Landroid/graphics/Typeface;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$FontWeight;)V", BuildConfig.FLAVOR, "c", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$FontWeight;)I", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$PositionType;", "justification", "d", "(Landroid/widget/TextView;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$PositionType;)V", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13381h0 {

    /* JADX INFO: renamed from: yr.h0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48898a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f48899b;

        static {
            int[] iArr = new int[StyleElements.FontWeight.values().length];
            try {
                iArr[StyleElements.FontWeight.THIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StyleElements.FontWeight.EXTRA_LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StyleElements.FontWeight.LIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StyleElements.FontWeight.NORMAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StyleElements.FontWeight.MEDIUM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StyleElements.FontWeight.SEMI_BOLD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StyleElements.FontWeight.BOLD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StyleElements.FontWeight.EXTRA_BOLD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[StyleElements.FontWeight.HEAVY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[StyleElements.FontWeight.EXTRA_BLACK.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f48898a = iArr;
            int[] iArr2 = new int[StyleElements.PositionType.values().length];
            try {
                iArr2[StyleElements.PositionType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[StyleElements.PositionType.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[StyleElements.PositionType.END.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            f48899b = iArr2;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m51034c(StyleElements.FontWeight fontWeight) {
        switch (a.f48898a[fontWeight.ordinal()]) {
            case 1:
                return 100;
            case 2:
                return MlKitException.CODE_SCANNER_UNAVAILABLE;
            case 3:
                return MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
            case 4:
                return 400;
            case 5:
                return 500;
            case 6:
                return 600;
            case 7:
                return 700;
            case 8:
                return 800;
            case 9:
                return 900;
            case 10:
                return 950;
            default:
                throw new C13944l();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m51035d(@NotNull TextView textView, @NotNull StyleElements.PositionType justification) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(justification, "justification");
        int gravity = textView.getGravity() & 112;
        int i10 = a.f48899b[justification.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 8388611;
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new C13944l();
            }
            i11 = 8388613;
        }
        textView.setGravity(i11);
        textView.setGravity((textView.getGravity() & (-113)) | gravity);
    }

    /* JADX INFO: renamed from: e */
    public static final void m51036e(final TextView textView, String str, final StyleElements.FontWeight fontWeight, final Function1<? super Typeface, Unit> function1) {
        String str2;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Typeface typefaceM41412a = C10380c6.m41412a(context, str);
        if (typefaceM41412a == null) {
            typefaceM41412a = textView.getTypeface();
        }
        Intrinsics.checkNotNull(typefaceM41412a);
        m51038g(textView, typefaceM41412a, fontWeight);
        InterfaceC13915a interfaceC13915aM52627a = InterfaceC13915a.INSTANCE.m52627a();
        Map<String, Map<StyleElements.FontWeight, String>> mapMo52625d = interfaceC13915aM52627a.mo52625d();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Map<StyleElements.FontWeight, String>> entry : mapMo52625d.entrySet()) {
            if (Intrinsics.m30301c(entry.getKey(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Map map = (Map) CollectionsKt.m30034e0(linkedHashMap.values());
        if (map == null || (str2 = (String) map.get(fontWeight)) == null) {
            str2 = map != null ? (String) map.get(StyleElements.FontWeight.NORMAL) : null;
        }
        if (str2 != null) {
            interfaceC13915aM52627a.mo52622a(str2, new Function1() { // from class: yr.g0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C13381h0.m51037f(textView, fontWeight, function1, (Typeface) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public static final Unit m51037f(TextView textView, StyleElements.FontWeight fontWeight, Function1 function1, Typeface downloadedTypeface) {
        Intrinsics.checkNotNullParameter(downloadedTypeface, "downloadedTypeface");
        m51038g(textView, downloadedTypeface, fontWeight);
        Typeface typeface = textView.getTypeface();
        Intrinsics.checkNotNullExpressionValue(typeface, "getTypeface(...)");
        function1.invoke(typeface);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g */
    public static final void m51038g(TextView textView, Typeface typeface, StyleElements.FontWeight fontWeight) {
        if (Build.VERSION.SDK_INT >= 29) {
            textView.setTypeface(Typeface.create(typeface, m51034c(fontWeight), false));
        } else {
            textView.setTypeface(typeface);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m51039h(@NotNull TextView textView, @Nullable String str, @Nullable StyleElements.FontWeight fontWeight, @NotNull Function1<? super Typeface, Unit> onRemoteFontDownloaded) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(onRemoteFontDownloaded, "onRemoteFontDownloaded");
        if (str != null) {
            if (fontWeight == null) {
                fontWeight = StyleElements.FontWeight.NORMAL;
            }
            m51036e(textView, str, fontWeight, onRemoteFontDownloaded);
        } else if (fontWeight != null) {
            Typeface typeface = textView.getTypeface();
            Intrinsics.checkNotNullExpressionValue(typeface, "getTypeface(...)");
            m51038g(textView, typeface, fontWeight);
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m51040i(TextView textView, String str, StyleElements.FontWeight fontWeight, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            function1 = new Function1() { // from class: yr.f0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C13381h0.m51041j((Typeface) obj2);
                }
            };
        }
        m51039h(textView, str, fontWeight, function1);
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m51041j(Typeface it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k */
    public static final void m51042k(@NotNull TextView textView, @NotNull TextViewStyle styles, @NotNull Set<? extends EnumC13375e0> excludedStyleElements) {
        StyleElements.SizeSet marginValue;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(styles, "styles");
        Intrinsics.checkNotNullParameter(excludedStyleElements, "excludedStyleElements");
        if (!excludedStyleElements.contains(EnumC13375e0.Margin) && (marginValue = styles.getMarginValue()) != null) {
            C1400d.m7632c(textView, marginValue);
        }
        Integer textColorValue = styles.getTextColorValue();
        if (textColorValue != null) {
            textView.setTextColor(textColorValue.intValue());
        }
        Integer textColorHighlightValue = styles.getTextColorHighlightValue();
        if (textColorHighlightValue != null) {
            textView.setLinkTextColor(textColorHighlightValue.intValue());
        }
        Double fontSizeValue = styles.getFontSizeValue();
        if (fontSizeValue != null) {
            double dDoubleValue = fontSizeValue.doubleValue();
            textView.setTextSize((float) dDoubleValue);
            if (C3552i.m18833c(textView) == 1) {
                int iM18831a = C3552i.m18831a(textView);
                int iM18832b = C3552i.m18832b(textView);
                int iM49517d = (int) C12934j.m49517d(dDoubleValue);
                if (iM18831a <= 0) {
                    iM18831a = (int) C12934j.m49517d(12.0d);
                }
                int i10 = iM18832b > 0 ? iM18832b : 1;
                if (iM18831a > iM49517d) {
                    iM18831a = iM49517d;
                }
                C3552i.m18840j(textView, iM18831a, iM49517d, i10, 0);
            }
            Double lineHeightValue = styles.getLineHeightValue();
            if (lineHeightValue != null) {
                if (excludedStyleElements.contains(EnumC13375e0.LineHeight)) {
                    lineHeightValue = null;
                }
                if (lineHeightValue != null) {
                    double dDoubleValue2 = lineHeightValue.doubleValue();
                    if (Build.VERSION.SDK_INT >= 28) {
                        textView.setLineSpacing((float) (C12934j.m49514a(dDoubleValue2) - C12934j.m49514a(dDoubleValue)), 1.0f);
                    }
                }
            }
        }
        Double letterSpacingValue = styles.getLetterSpacingValue();
        if (letterSpacingValue != null) {
            textView.setLetterSpacing((float) (letterSpacingValue.doubleValue() / ((double) textView.getTextSize())));
        }
        String fontNameValue = styles.getFontNameValue();
        StyleElements.FontWeight fontWeightValue = styles.getFontWeightValue();
        if (fontWeightValue == null) {
            fontWeightValue = StyleElements.FontWeight.NORMAL;
        }
        m51040i(textView, fontNameValue, fontWeightValue, null, 4, null);
        StyleElements.PositionType justificationValue = styles.getJustificationValue();
        if (justificationValue != null) {
            StyleElements.PositionType positionType = excludedStyleElements.contains(EnumC13375e0.Justification) ? null : justificationValue;
            if (positionType != null) {
                m51035d(textView, positionType);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ void m51043l(TextView textView, TextViewStyle textViewStyle, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            set = C7223q0.m30231d();
        }
        m51042k(textView, textViewStyle, set);
    }
}
