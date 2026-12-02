package sr;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0359a;
import bs.C1400d;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import cu.C3457a;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kr.C7349a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p348ot.C9796b;
import p571xq.C12934j;
import p580y2.C13038p;
import p603yr.C13381h0;
import p603yr.EnumC13375e0;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7214m;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7221p0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: sr.a */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a3\u0010\r\u001a\u00020\u0005*\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0012\u001a\u00020\u0000*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0018\u001a\u00020\u0017*\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m29992d2 = {"Landroid/widget/LinearLayout;", BuildConfig.FLAVOR, "markdown", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;", "style", BuildConfig.FLAVOR, "e", "(Landroid/widget/LinearLayout;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;)V", BuildConfig.FLAVOR, "Lsr/p;", "textBlocks", BuildConfig.FLAVOR, "isInList", "a", "(Landroid/widget/LinearLayout;Ljava/util/List;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;Z)V", "Lsr/p$a;", "Landroid/content/Context;", "context", "b", "(Lsr/p$a;Landroid/content/Context;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;)Landroid/widget/LinearLayout;", "Lsr/p$b;", BuildConfig.FLAVOR, "listIndex", "Landroid/widget/TextView;", "c", "(Lsr/p$b;Landroid/content/Context;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/TextBasedComponentStyle;Ljava/lang/Integer;)Landroid/widget/TextView;", "d", "(Landroid/content/Context;Ljava/lang/String;)Ljava/util/List;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11093a {

    /* JADX INFO: renamed from: sr.a$a */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"sr/a$a", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Ly2/p;", "info", BuildConfig.FLAVOR, "g", "(Landroid/view/View;Ly2/p;)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a extends C0359a {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC11108p.ListTextBlock f41127d;

        public a(InterfaceC11108p.ListTextBlock listTextBlock) {
            this.f41127d = listTextBlock;
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View host, C13038p info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.mo2041g(host, info);
            info.m49778n0(C13038p.f.m49818a(this.f41127d.m43745b().size(), 1, false));
        }
    }

    /* JADX INFO: renamed from: sr.a$b */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"sr/a$b", "Landroidx/core/view/a;", "Landroid/view/View;", "host", "Ly2/p;", "info", BuildConfig.FLAVOR, "g", "(Landroid/view/View;Ly2/p;)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends C0359a {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Integer f41128d;

        public b(Integer num) {
            this.f41128d = num;
        }

        @Override // androidx.core.view.C0359a
        /* JADX INFO: renamed from: g */
        public void mo2041g(View host, C13038p info) {
            Intrinsics.checkNotNullParameter(host, "host");
            Intrinsics.checkNotNullParameter(info, "info");
            super.mo2041g(host, info);
            info.m49780o0(C13038p.g.m49820a(this.f41128d.intValue(), 1, 0, 1, false));
        }
    }

    /* JADX INFO: renamed from: sr.a$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c<T> implements Comparator {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Spanned f41129a;

        public c(Spanned spanned) {
            this.f41129a = spanned;
        }

        @Override // java.util.Comparator
        public final int compare(T t8, T t10) {
            return C3457a.m18316a(Integer.valueOf(this.f41129a.getSpanStart(t8)), Integer.valueOf(this.f41129a.getSpanStart(t10)));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m43676a(LinearLayout linearLayout, List<? extends InterfaceC11108p> list, TextBasedComponentStyle textBasedComponentStyle, boolean z10) {
        View viewM43678c;
        int i10 = 0;
        for (InterfaceC11108p interfaceC11108p : list) {
            int i11 = i10 + 1;
            if (interfaceC11108p instanceof InterfaceC11108p.ListTextBlock) {
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                viewM43678c = m43677b((InterfaceC11108p.ListTextBlock) interfaceC11108p, context, textBasedComponentStyle);
            } else {
                if (!(interfaceC11108p instanceof InterfaceC11108p.b)) {
                    throw new C13944l();
                }
                InterfaceC11108p.b bVar = (InterfaceC11108p.b) interfaceC11108p;
                Context context2 = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                viewM43678c = m43678c(bVar, context2, textBasedComponentStyle, z10 ? Integer.valueOf(i10) : null);
            }
            if (i10 != C7220p.m30217m(list)) {
                ViewGroup.LayoutParams layoutParams = viewM43678c.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                }
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.bottomMargin = (int) C12934j.m49514a(8.0d);
                viewM43678c.setLayoutParams(layoutParams2);
            }
            linearLayout.addView(viewM43678c);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final LinearLayout m43677b(InterfaceC11108p.ListTextBlock listTextBlock, Context context, TextBasedComponentStyle textBasedComponentStyle) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        m43676a(linearLayout, listTextBlock.m43745b(), textBasedComponentStyle, true);
        C7349a0.m30801e(linearLayout, new a(listTextBlock));
        return linearLayout;
    }

    /* JADX INFO: renamed from: c */
    public static final TextView m43678c(InterfaceC11108p.b bVar, Context context, TextBasedComponentStyle textBasedComponentStyle, Integer num) {
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        C11100h.m43717f(textView, bVar.getSpanned());
        if (num != null) {
            C7349a0.m30801e(textView, new b(num));
        }
        if (textBasedComponentStyle != null) {
            C13381h0.m51042k(textView, textBasedComponentStyle, C7221p0.m30227c(EnumC13375e0.Margin));
        }
        return textView;
    }

    /* JADX INFO: renamed from: d */
    public static final List<InterfaceC11108p> m43679d(Context context, String str) {
        Spanned spannedMo31784e = C11100h.m43715d(context).mo31784e(str);
        Intrinsics.checkNotNullExpressionValue(spannedMo31784e, "toMarkdown(...)");
        int i10 = 0;
        Object[] spans = spannedMo31784e.getSpans(0, spannedMo31784e.length(), Object.class);
        Intrinsics.checkNotNullExpressionValue(spans, "getSpans(...)");
        List listM30186f0 = C7214m.m30186f0(spans, new c(spannedMo31784e));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM30186f0) {
            if (obj instanceof C9796b) {
                int spanStart = spannedMo31784e.getSpanStart(obj);
                int spanEnd = spannedMo31784e.getSpanEnd(obj);
                if (i10 > spanStart) {
                    return C7218o.m30201d(new InterfaceC11108p.b(spannedMo31784e));
                }
                if (spanStart != i10) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) spannedMo31784e, i10, spanStart);
                    if (!StringsKt.m30512p0(spannableStringBuilder)) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                        spannableStringBuilder2.append((CharSequence) spannedMo31784e, i10, spanStart);
                        arrayList.add(new InterfaceC11108p.b(spannableStringBuilder2));
                    }
                }
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                spannableStringBuilder3.append((CharSequence) spannedMo31784e, spanStart, spanEnd);
                InterfaceC11108p.b bVar = new InterfaceC11108p.b(spannableStringBuilder3);
                InterfaceC11108p interfaceC11108p = (InterfaceC11108p) CollectionsKt.m30045p0(arrayList);
                if (interfaceC11108p instanceof InterfaceC11108p.ListTextBlock) {
                    InterfaceC11108p.ListTextBlock listTextBlock = (InterfaceC11108p.ListTextBlock) interfaceC11108p;
                    arrayList.set(C7220p.m30217m(arrayList), listTextBlock.m43744a(CollectionsKt.m30053x0(listTextBlock.m43745b(), bVar)));
                } else {
                    arrayList.add(new InterfaceC11108p.ListTextBlock(C7218o.m30201d(bVar)));
                }
                i10 = spanEnd;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final void m43680e(@NotNull LinearLayout linearLayout, @NotNull String markdown, @Nullable TextBasedComponentStyle textBasedComponentStyle) {
        StyleElements.SizeSet marginValue;
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Context context = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<InterfaceC11108p> listM43679d = m43679d(context, markdown);
        linearLayout.removeAllViews();
        m43676a(linearLayout, listM43679d, textBasedComponentStyle, false);
        if (textBasedComponentStyle == null || (marginValue = textBasedComponentStyle.getMarginValue()) == null) {
            return;
        }
        C1400d.m7632c(linearLayout, marginValue);
    }
}
