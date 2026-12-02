package sr;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.Base64;
import android.widget.TextView;
import androidx.core.graphics.C0339c;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.Text;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lt.AbstractC7694e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p226jq.C6905b;
import p226jq.C6909f;
import p261l2.C7418b;
import p348ot.C9801g;
import p397qr.InterfaceC10529x5;
import p397qr.InterfaceC10536y5;
import p429rr.HelpPagerItem;
import p571xq.C12934j;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sr.h */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001aE\u0010\r\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0006*\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0013\u001a\u00020\u0012*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0019\u0010\u0017\u001a\u00020\u0012*\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0011\u0010\u001a\u001a\u00020\u0010*\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010!\u001a\u00020 2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b!\u0010\"\u001a\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u0007*\b\u0012\u0004\u0012\u00020#0\u0007¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010(\u001a\u0004\u0018\u00010\u001c2\u0006\u0010'\u001a\u00020\u0010H\u0007¢\u0006\u0004\b(\u0010)\u001a\u0013\u0010,\u001a\u0004\u0018\u00010+*\u00020*¢\u0006\u0004\b,\u0010-\"\u0018\u0010/\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010.¨\u00060"}, m29992d2 = {"Landroid/content/Context;", "context", "Llt/e;", "d", "(Landroid/content/Context;)Llt/e;", "Lqr/x5;", "T", BuildConfig.FLAVOR, "Lxu/c;", Payload.TYPE, "Lkotlin/Function1;", BuildConfig.FLAVOR, "predicate", "a", "(Ljava/util/List;Lxu/c;Lkotlin/jvm/functions/Function1;)Lqr/x5;", "Landroid/widget/TextView;", BuildConfig.FLAVOR, Text.type, BuildConfig.FLAVOR, "e", "(Landroid/widget/TextView;Ljava/lang/String;)V", "Landroid/text/Spanned;", "spanned", "f", "(Landroid/widget/TextView;Landroid/text/Spanned;)V", "Landroid/graphics/Bitmap;", "g", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", BuildConfig.FLAVOR, "defaultColor", "textSizeWidth", "serverColor", "Landroid/graphics/drawable/Drawable;", "b", "(Landroid/content/Context;IILjava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/GovernmentIdNfcScan$ScanHint;", "Lrr/s;", "i", "(Ljava/util/List;)Ljava/util/List;", "hintType", "c", "(Ljava/lang/String;)Ljava/lang/Integer;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;", "Landroid/graphics/Rect;", "h", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;)Landroid/graphics/Rect;", "Llt/e;", "markwon", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11100h {

    /* JADX INFO: renamed from: a */
    @Nullable
    public static AbstractC7694e f41155a;

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final <T extends InterfaceC10529x5> T m43712a(@NotNull List<? extends InterfaceC10529x5> list, @NotNull InterfaceC12969c<T> type, @NotNull Function1<? super T, Boolean> predicate) {
        T t8;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<? extends InterfaceC10529x5> it = list.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (type.mo30346b(t10)) {
                Intrinsics.m30302d(t10, "null cannot be cast to non-null type T of com.withpersona.sdk2.inquiry.steps.ui.components.utils.ExtensionsKt.findFirstComponentOrNull");
                if (predicate.invoke(t10).booleanValue()) {
                    return t10;
                }
            } else if ((t10 instanceof InterfaceC10536y5) && (t8 = (T) m43712a(((InterfaceC10536y5) t10).getChildren(), type, predicate)) != null) {
                return t8;
            }
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Drawable m43713b(@NotNull Context context, int i10, int i11, @Nullable Integer num) {
        int iM30983c;
        Intrinsics.checkNotNullParameter(context, "context");
        if (num != null) {
            iM30983c = num.intValue();
        } else {
            int iM30983c2 = C7418b.m30983c(context, C6905b.f27204c);
            iM30983c = C7418b.m30983c(context, C6905b.f27205d);
            if (C0339c.m1916d(i10, iM30983c2) >= C0339c.m1916d(i10, iM30983c)) {
                iM30983c = iM30983c2;
            }
        }
        float fM49514a = (float) C12934j.m49514a(8.0d);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iM30983c);
        gradientDrawable.setCornerRadii(new float[]{fM49514a, fM49514a, fM49514a, fM49514a, fM49514a, fM49514a, fM49514a, fM49514a});
        gradientDrawable.setSize(i11 + ((int) C12934j.m49514a(24.0d)), gradientDrawable.getMinimumHeight());
        return new InsetDrawable((Drawable) gradientDrawable, (int) C12934j.m49514a(4.0d));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    /* JADX INFO: renamed from: c */
    public static final Integer m43714c(@NotNull String hintType) {
        Intrinsics.checkNotNullParameter(hintType, "hintType");
        switch (hintType.hashCode()) {
            case -1978532433:
                if (hintType.equals("horizontal_passport_scan")) {
                    return Integer.valueOf(C6909f.f27221e);
                }
                return null;
            case -1956118531:
                if (hintType.equals("isometric_id_under_scanner")) {
                    return Integer.valueOf(C6909f.f27223g);
                }
                return null;
            case -1505169936:
                if (hintType.equals("passport_front_back_outside")) {
                    return Integer.valueOf(C6909f.f27226j);
                }
                return null;
            case -892663386:
                if (hintType.equals("wallet_removal")) {
                    return Integer.valueOf(C6909f.f27229m);
                }
                return null;
            case -90829931:
                if (hintType.equals("isometric_passport_front_inside")) {
                    return Integer.valueOf(C6909f.f27225i);
                }
                return null;
            case 834032922:
                if (hintType.equals("isometric_id_top_of_scanner")) {
                    return Integer.valueOf(C6909f.f27222f);
                }
                return null;
            case 1158542641:
                if (hintType.equals("isometric_passport_back_inside")) {
                    return Integer.valueOf(C6909f.f27224h);
                }
                return null;
            case 1845234141:
                if (hintType.equals("case_removal")) {
                    return Integer.valueOf(C6909f.f27220d);
                }
                return null;
            case 1981666600:
                if (hintType.equals("passport_portrait")) {
                    return Integer.valueOf(C6909f.f27228l);
                }
                return null;
            default:
                return null;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final AbstractC7694e m43715d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC7694e abstractC7694e = f41155a;
        if (abstractC7694e != null) {
            return abstractC7694e;
        }
        AbstractC7694e abstractC7694eM31781b = AbstractC7694e.m31781b(context);
        f41155a = abstractC7694eM31781b;
        Intrinsics.checkNotNullExpressionValue(abstractC7694eM31781b, "also(...)");
        return abstractC7694eM31781b;
    }

    /* JADX INFO: renamed from: e */
    public static final void m43716e(@NotNull TextView textView, @NotNull String text) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Spanned spannedMo31784e = m43715d(context).mo31784e(text);
        Intrinsics.checkNotNullExpressionValue(spannedMo31784e, "toMarkdown(...)");
        m43717f(textView, spannedMo31784e);
    }

    /* JADX INFO: renamed from: f */
    public static final void m43717f(@NotNull TextView textView, @NotNull Spanned spanned) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(spanned, "spanned");
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        m43715d(context).mo31783d(textView, spanned);
        if (spanned.getSpans(0, spanned.length(), C9801g.class).length == 0 && spanned.getSpans(0, spanned.length(), URLSpan.class).length == 0) {
            textView.setMovementMethod(null);
        } else {
            textView.setTextIsSelectable(true);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public static final String m43718g(@NotNull Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 3);
        Intrinsics.checkNotNull(strEncodeToString);
        return strEncodeToString;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public static final Rect m43719h(@NotNull StepStyle stepStyle) {
        StepStyles.StepPaddingStyleContainer screen;
        StyleElements.SizeSet base;
        Double dp2;
        Double dp3;
        Double dp4;
        Double dp5;
        Intrinsics.checkNotNullParameter(stepStyle, "<this>");
        StepStyles.StepPaddingStyle padding = stepStyle.getPadding();
        if (padding == null || (screen = padding.getScreen()) == null || (base = screen.getBase()) == null) {
            return null;
        }
        StyleElements.Size left = base.getLeft();
        double dDoubleValue = 24.0d;
        int iM49514a = (int) ((left == null || (dp5 = left.getDp()) == null) ? C12934j.m49514a(24.0d) : C12934j.m49514a(dp5.doubleValue()));
        StyleElements.Size top = base.getTop();
        int iM49514a2 = (int) ((top == null || (dp4 = top.getDp()) == null) ? C12934j.m49514a(24.0d) : C12934j.m49514a(dp4.doubleValue()));
        StyleElements.Size right = base.getRight();
        int iM49514a3 = (int) ((right == null || (dp3 = right.getDp()) == null) ? C12934j.m49514a(24.0d) : C12934j.m49514a(dp3.doubleValue()));
        StyleElements.Size bottom = base.getBottom();
        if (bottom != null && (dp2 = bottom.getDp()) != null) {
            dDoubleValue = dp2.doubleValue();
        }
        return new Rect(iM49514a, iM49514a2, iM49514a3, (int) C12934j.m49514a(dDoubleValue));
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final List<HelpPagerItem> m43720i(@NotNull List<GovernmentIdNfcScan.ScanHint> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<GovernmentIdNfcScan.ScanHint> list2 = list;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list2, 10));
        for (GovernmentIdNfcScan.ScanHint scanHint : list2) {
            arrayList.add(new HelpPagerItem(m43714c(scanHint.getHintType()), scanHint.getHintText()));
        }
        return arrayList;
    }
}
