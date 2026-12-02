package p397qr;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import bs.C1400d;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ESignature;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.ESignatureComponent;
import org.jetbrains.annotations.NotNull;
import p043c7.InterfaceC1493c;
import p265l6.InterfaceC7463n;
import p265l6.InterfaceC7468s;
import p487ur.C11900w;
import p571xq.C12934j;
import p584y6.C13150i;
import p584y6.C13151j;
import p584y6.ImageRequest;
import p603yr.C13381h0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.y */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\f\u001a\u00020\u000b*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/ESignatureComponent;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ESignature;", "config", "Landroidx/constraintlayout/widget/ConstraintLayout;", "c", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/ESignatureComponent;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ESignature;)Landroidx/constraintlayout/widget/ConstraintLayout;", "Lur/w;", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ESignature$ESignatureComponentStyle;", "styles", BuildConfig.FLAVOR, "b", "(Lur/w;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/ESignature$ESignatureComponentStyle;)V", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10530y {

    /* JADX INFO: renamed from: qr.y$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m29992d2 = {"qr/y$a", "Lc7/c;", "Ll6/n;", "placeholder", BuildConfig.FLAVOR, "b", "(Ll6/n;)V", "error", "c", "result", "a", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC1493c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C11900w f39413a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C11900w f39414b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ESignatureComponent f39415c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C11900w f39416d;

        public a(C11900w c11900w, C11900w c11900w2, ESignatureComponent eSignatureComponent, C11900w c11900w3) {
            this.f39413a = c11900w;
            this.f39414b = c11900w2;
            this.f39415c = eSignatureComponent;
            this.f39416d = c11900w3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p043c7.InterfaceC1493c
        /* JADX INFO: renamed from: a */
        public void mo5443a(InterfaceC7463n result) {
            Bitmap bitmap;
            BitmapDrawable bitmapDrawable = result instanceof BitmapDrawable ? (BitmapDrawable) result : null;
            if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                return;
            }
            this.f39415c.getBitmapController().m43684c(bitmap);
            this.f39416d.f43632g.setVisibility(0);
            this.f39416d.f43628c.setVisibility(0);
        }

        @Override // p043c7.InterfaceC1493c
        /* JADX INFO: renamed from: b */
        public void mo5444b(InterfaceC7463n placeholder) {
            this.f39413a.f43627b.setVisibility(8);
            this.f39413a.f43628c.setVisibility(8);
            this.f39413a.f43632g.setVisibility(8);
        }

        @Override // p043c7.InterfaceC1493c
        /* JADX INFO: renamed from: c */
        public void mo5445c(InterfaceC7463n error) {
            this.f39414b.f43627b.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m41728b(C11900w c11900w, ESignature.ESignatureComponentStyle eSignatureComponentStyle) {
        Drawable drawableMutate;
        TextView addSignatureLabel = c11900w.f43627b;
        Intrinsics.checkNotNullExpressionValue(addSignatureLabel, "addSignatureLabel");
        C13381h0.m51043l(addSignatureLabel, eSignatureComponentStyle.getInputTextStyle().getPlaceholderTextBasedStyle(), null, 2, null);
        Integer signaturePreviewBackgroundColor = eSignatureComponentStyle.getSignaturePreviewBackgroundColor();
        if (signaturePreviewBackgroundColor != null) {
            c11900w.f43631f.setCardBackgroundColor(signaturePreviewBackgroundColor.intValue());
        }
        Integer fillColorValue = eSignatureComponentStyle.getFillColorValue();
        if (fillColorValue != null) {
            int iIntValue = fillColorValue.intValue();
            Drawable drawable = c11900w.f43628c.getDrawable();
            if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                drawableMutate.setTint(iIntValue);
            }
        }
        TextView errorLabel = c11900w.f43629d;
        Intrinsics.checkNotNullExpressionValue(errorLabel, "errorLabel");
        C13381h0.m51043l(errorLabel, eSignatureComponentStyle.getInputTextStyle().getErrorTextStyle(), null, 2, null);
        TextView label = c11900w.f43630e;
        Intrinsics.checkNotNullExpressionValue(label, "label");
        C13381h0.m51043l(label, eSignatureComponentStyle.getInputTextStyle().getLabelTextBasedStyle(), null, 2, null);
        StyleElements.SizeSet margins = eSignatureComponentStyle.getMargins();
        if (margins != null) {
            ConstraintLayout root = c11900w.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            C1400d.m7632c(root, margins);
        }
        Integer baseBorderColorValue = eSignatureComponentStyle.getInputTextStyle().getBaseBorderColorValue();
        if (baseBorderColorValue != null) {
            c11900w.f43631f.setStrokeColor(baseBorderColorValue.intValue());
        }
        Double borderWidthValue = eSignatureComponentStyle.getInputTextStyle().getBorderWidthValue();
        if (borderWidthValue != null) {
            c11900w.f43631f.setStrokeWidth((int) Math.ceil(C12934j.m49514a(borderWidthValue.doubleValue())));
        }
        Double borderRadiusValue = eSignatureComponentStyle.getInputTextStyle().getBorderRadiusValue();
        if (borderRadiusValue != null) {
            c11900w.f43631f.setRadius((float) C12934j.m49514a(borderRadiusValue.doubleValue()));
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final ConstraintLayout m41729c(@NotNull final ESignatureComponent eSignatureComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final ESignature config) {
        Intrinsics.checkNotNullParameter(eSignatureComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        final C11900w c11900wM46058c = C11900w.m46058c(uiComponentHelper.getLayoutInflater());
        uiComponentHelper.m41740d(new Function0() { // from class: qr.x
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10530y.m41730d(config, c11900wM46058c, eSignatureComponent);
            }
        });
        c11900wM46058c.getRoot().setTag(c11900wM46058c);
        ConstraintLayout root = c11900wM46058c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: d */
    public static final Unit m41730d(ESignature eSignature, C11900w c11900w, ESignatureComponent eSignatureComponent) {
        String prefill;
        ESignature.Attributes attributes = eSignature.getAttributes();
        if (attributes != null && (prefill = attributes.getPrefill()) != null) {
            Context context = c11900w.f43632g.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InterfaceC7468s interfaceC7468sM31133d = C13151j.m50328c(C13150i.m50316b(new InterfaceC7468s.a(context), true), 100).m31133d();
            Context context2 = c11900w.f43632g.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            interfaceC7468sM31133d.mo31125d(new ImageRequest.a(context2).m50267c(prefill).m50285v(new a(c11900w, c11900w, eSignatureComponent, c11900w)).m50266b());
        }
        ESignature.ESignatureComponentStyle styles = eSignature.getStyles();
        if (styles != null) {
            Intrinsics.checkNotNull(c11900w);
            m41728b(c11900w, styles);
        }
        return Unit.f28062a;
    }
}
