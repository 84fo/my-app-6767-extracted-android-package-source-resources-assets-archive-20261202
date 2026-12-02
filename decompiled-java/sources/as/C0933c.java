package as;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3390g;
import kr.C7349a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008a7.C0105g;
import p043c7.InterfaceC1493c;
import p265l6.C7454h;
import p265l6.C7471v;
import p265l6.InterfaceC7463n;
import p265l6.InterfaceC7468s;
import p346or.C9770f;
import p397qr.C10387d5;
import p397qr.C10543z5;
import p584y6.ImageRequest;
import p584y6.InterfaceC13145d;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: as.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0007*\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a#\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", BuildConfig.FLAVOR, "url", "i", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "Lcom/google/android/material/textfield/TextInputLayout;", "leadingImageUrl", BuildConfig.FLAVOR, "h", "(Lcom/google/android/material/textfield/TextInputLayout;Ljava/lang/String;)V", "c", "(Lcom/google/android/material/textfield/TextInputLayout;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "container", BuildConfig.FLAVOR, "centerVertical", "Landroid/view/View;", "e", "(Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;Landroidx/constraintlayout/widget/ConstraintLayout;Z)Landroid/view/View;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C0933c {

    /* JADX INFO: renamed from: as.c$a */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m29992d2 = {"as/c$a", "Lc7/c;", "Ll6/n;", "placeholder", BuildConfig.FLAVOR, "b", "(Ll6/n;)V", "error", "c", "result", "a", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC1493c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ TextInputLayout f4255a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f4256b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ TextInputLayout f4257c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f4258d;

        public a(TextInputLayout textInputLayout, String str, TextInputLayout textInputLayout2, String str2) {
            this.f4255a = textInputLayout;
            this.f4256b = str;
            this.f4257c = textInputLayout2;
            this.f4258d = str2;
        }

        @Override // p043c7.InterfaceC1493c
        /* JADX INFO: renamed from: a */
        public void mo5443a(InterfaceC7463n result) {
            if (Intrinsics.m30301c(this.f4257c.getTag(C9770f.f36795q0), this.f4258d)) {
                this.f4257c.setStartIconTintList(null);
                TextInputLayout textInputLayout = this.f4257c;
                Resources resources = textInputLayout.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                textInputLayout.setStartIconDrawable(C7471v.m31143a(result, resources));
                this.f4257c.setStartIconVisible(true);
            }
        }

        @Override // p043c7.InterfaceC1493c
        /* JADX INFO: renamed from: b */
        public void mo5444b(InterfaceC7463n placeholder) {
        }

        @Override // p043c7.InterfaceC1493c
        /* JADX INFO: renamed from: c */
        public void mo5445c(InterfaceC7463n error) {
            if (Intrinsics.m30301c(this.f4255a.getTag(C9770f.f36795q0), this.f4256b)) {
                this.f4255a.setTag(C9770f.f36795q0, null);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m5436c(final TextInputLayout textInputLayout) {
        if (textInputLayout.getTag(C9770f.f36793p0) != null) {
            return;
        }
        textInputLayout.setTag(C9770f.f36793p0, Boolean.TRUE);
        textInputLayout.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: as.b
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return C0933c.m5437d(textInputLayout);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m5437d(TextInputLayout textInputLayout) {
        if (textInputLayout.getStartIconDrawable() == null || textInputLayout.m13487T()) {
            return true;
        }
        textInputLayout.setStartIconVisible(true);
        return false;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final View m5438e(@NotNull RemoteImage remoteImage, @NotNull ConstraintLayout container, boolean z10) {
        Intrinsics.checkNotNullParameter(remoteImage, "<this>");
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C10543z5 c10543z5 = new C10543z5(context);
        View viewM41510n = C10387d5.m41510n(C3390g.m18110k(remoteImage), c10543z5, remoteImage);
        container.addView(viewM41510n);
        ViewGroup.LayoutParams layoutParams = viewM41510n.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.C0315b c0315b = (ConstraintLayout.C0315b) layoutParams;
        c0315b.f1694i = 0;
        c0315b.f1716t = 0;
        c0315b.f1720v = 0;
        if (z10) {
            c0315b.f1700l = 0;
        }
        viewM41510n.setLayoutParams(c0315b);
        C7349a0.m30798b(container, new Function0() { // from class: as.a
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0933c.m5440g(c10543z5);
            }
        });
        return viewM41510n;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ View m5439f(RemoteImage remoteImage, ConstraintLayout constraintLayout, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m5438e(remoteImage, constraintLayout, z10);
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m5440g(C10543z5 c10543z5) {
        c10543z5.m41739c();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public static final void m5441h(@NotNull TextInputLayout textInputLayout, @Nullable String str) {
        Intrinsics.checkNotNullParameter(textInputLayout, "<this>");
        if (str == null || StringsKt.m30512p0(str)) {
            str = null;
        }
        if (Intrinsics.m30301c(textInputLayout.getTag(C9770f.f36795q0), str)) {
            return;
        }
        textInputLayout.setTag(C9770f.f36795q0, str);
        Object tag = textInputLayout.getTag(C9770f.f36791o0);
        InterfaceC13145d interfaceC13145d = tag instanceof InterfaceC13145d ? (InterfaceC13145d) tag : null;
        if (interfaceC13145d != null) {
            interfaceC13145d.mo50231a();
        }
        textInputLayout.setTag(C9770f.f36791o0, null);
        textInputLayout.setStartIconVisible(false);
        textInputLayout.setStartIconDrawable((Drawable) null);
        if (str == null) {
            return;
        }
        m5436c(textInputLayout);
        Context context = textInputLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC7468s.a aVar = new InterfaceC7468s.a(context);
        C7454h.a aVar2 = new C7454h.a();
        aVar2.m31063g(new C0105g.b(false, false, false, 7, null));
        InterfaceC7468s interfaceC7468sM31133d = aVar.m31134h(aVar2.m31070p()).m31133d();
        Context context2 = textInputLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textInputLayout.setTag(C9770f.f36791o0, interfaceC7468sM31133d.mo31125d(new ImageRequest.a(context2).m50267c(str).m50285v(new a(textInputLayout, str, textInputLayout, str)).m50266b()));
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public static final RemoteImage m5442i(@NotNull RemoteImage remoteImage, @NotNull String url) {
        RemoteImage.ContentType contentType;
        Intrinsics.checkNotNullParameter(remoteImage, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        RemoteImage.Attributes attributes = remoteImage.getAttributes();
        String name = remoteImage.getName();
        String localAssetName = attributes != null ? attributes.getLocalAssetName() : null;
        RemoteImage.ContentType localAssetContentType = attributes != null ? attributes.getLocalAssetContentType() : null;
        String width = attributes != null ? attributes.getWidth() : null;
        String height = attributes != null ? attributes.getHeight() : null;
        if (attributes == null || (contentType = attributes.getContentType()) == null) {
            contentType = RemoteImage.ContentType.Image;
        }
        return new RemoteImage(name, new RemoteImage.Attributes(localAssetName, localAssetContentType, url, width, height, contentType, attributes != null ? attributes.getHidden() : null), remoteImage.getStyles());
    }
}
