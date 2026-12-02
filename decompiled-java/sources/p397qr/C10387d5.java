package p397qr;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import br.C1395g;
import br.C1396h;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;
import p008a7.C0105g;
import p115ew.C4722e;
import p265l6.C7454h;
import p265l6.InterfaceC7468s;
import p303n6.C8627t;
import p303n6.InterfaceC8616i;
import p359p6.SourceFetchResult;
import p438s5.InterfaceC10880a;
import p571xq.C12934j;
import p571xq.C12957z;
import p571xq.EnumC12917a0;
import p584y6.C13150i;
import p584y6.C13151j;
import p584y6.ImageRequest;
import p584y6.Options;
import p603yr.C13378g;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7279y;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.Charsets;

/* JADX INFO: renamed from: qr.d5 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\t\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\u0007\u001a#\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0007\u001a!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u001c\u001a\u00020\r*\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m29992d2 = {"Lqr/t4;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "config", "Landroid/view/View;", "n", "(Lqr/t4;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;)Landroid/view/View;", "q", "o", "v", "Landroid/widget/ImageView;", "imageView", BuildConfig.FLAVOR, "uri", BuildConfig.FLAVOR, "k", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage$RemoteImageComponentStyle;", "styles", "l", "(Landroid/widget/ImageView;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage$RemoteImageComponentStyle;)V", "originalSvg", "j", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage$RemoteImageComponentStyle;)Ljava/lang/String;", "originalHex", "newHex", "fallbackColor", "z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10387d5 {

    /* JADX INFO: renamed from: qr.d5$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39148a;

        static {
            int[] iArr = new int[RemoteImage.ContentType.values().length];
            try {
                iArr[RemoteImage.ContentType.JSON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RemoteImage.ContentType.Image.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RemoteImage.ContentType.SVG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f39148a = iArr;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final String m41506j(String str, RemoteImage.RemoteImageComponentStyle remoteImageComponentStyle) {
        String strM30631N;
        Integer originalStrokeColorValue;
        String strM49520g;
        Integer originalBackgroundColorValue;
        String strM49520g2;
        Integer originalHighlightColorValue;
        String strM49520g3;
        Integer originalFillColorValue;
        String strM49520g4;
        Integer originalStrokeColorValue2;
        Integer originalBackgroundColorValue2;
        Integer originalHighlightColorValue2;
        Integer originalFillColorValue2;
        if (remoteImageComponentStyle == null || (originalFillColorValue2 = remoteImageComponentStyle.getOriginalFillColorValue()) == null) {
            strM30631N = str;
        } else {
            int iIntValue = originalFillColorValue2.intValue();
            Integer newFillColorValue = remoteImageComponentStyle.getNewFillColorValue();
            strM30631N = (newFillColorValue == null || C12934j.m49520g(newFillColorValue.intValue()) == null) ? str : C7318x.m30631N(str, C12934j.m49520g(iIntValue), "{{ fill_color }}", false, 4, null);
        }
        if (remoteImageComponentStyle != null && (originalHighlightColorValue2 = remoteImageComponentStyle.getOriginalHighlightColorValue()) != null) {
            int iIntValue2 = originalHighlightColorValue2.intValue();
            Integer newHighlightColorValue = remoteImageComponentStyle.getNewHighlightColorValue();
            if (newHighlightColorValue != null && C12934j.m49520g(newHighlightColorValue.intValue()) != null) {
                strM30631N = C7318x.m30631N(strM30631N, C12934j.m49520g(iIntValue2), "{{ highlight_color }}", false, 4, null);
            }
        }
        String strM30631N2 = strM30631N;
        if (remoteImageComponentStyle != null && (originalBackgroundColorValue2 = remoteImageComponentStyle.getOriginalBackgroundColorValue()) != null) {
            int iIntValue3 = originalBackgroundColorValue2.intValue();
            Integer newBackgroundColorValue = remoteImageComponentStyle.getNewBackgroundColorValue();
            if (newBackgroundColorValue != null && C12934j.m49520g(newBackgroundColorValue.intValue()) != null) {
                strM30631N2 = C7318x.m30631N(strM30631N2, C12934j.m49520g(iIntValue3), "{{ background_color }}", false, 4, null);
            }
        }
        String strM41522z = strM30631N2;
        if (remoteImageComponentStyle != null && (originalStrokeColorValue2 = remoteImageComponentStyle.getOriginalStrokeColorValue()) != null) {
            int iIntValue4 = originalStrokeColorValue2.intValue();
            Integer newStrokeColorValue = remoteImageComponentStyle.getNewStrokeColorValue();
            if (newStrokeColorValue != null && C12934j.m49520g(newStrokeColorValue.intValue()) != null) {
                strM41522z = C7318x.m30631N(strM41522z, C12934j.m49520g(iIntValue4), "{{ stroke_color }}", false, 4, null);
            }
        }
        if (remoteImageComponentStyle != null && (originalFillColorValue = remoteImageComponentStyle.getOriginalFillColorValue()) != null) {
            int iIntValue5 = originalFillColorValue.intValue();
            Integer newFillColorValue2 = remoteImageComponentStyle.getNewFillColorValue();
            if (newFillColorValue2 != null && (strM49520g4 = C12934j.m49520g(newFillColorValue2.intValue())) != null) {
                strM41522z = m41522z(strM41522z, "{{ fill_color }}", strM49520g4, C12934j.m49520g(iIntValue5));
            }
        }
        if (remoteImageComponentStyle != null && (originalHighlightColorValue = remoteImageComponentStyle.getOriginalHighlightColorValue()) != null) {
            int iIntValue6 = originalHighlightColorValue.intValue();
            Integer newHighlightColorValue2 = remoteImageComponentStyle.getNewHighlightColorValue();
            if (newHighlightColorValue2 != null && (strM49520g3 = C12934j.m49520g(newHighlightColorValue2.intValue())) != null) {
                strM41522z = m41522z(strM41522z, "{{ highlight_color }}", strM49520g3, C12934j.m49520g(iIntValue6));
            }
        }
        if (remoteImageComponentStyle != null && (originalBackgroundColorValue = remoteImageComponentStyle.getOriginalBackgroundColorValue()) != null) {
            int iIntValue7 = originalBackgroundColorValue.intValue();
            Integer newBackgroundColorValue2 = remoteImageComponentStyle.getNewBackgroundColorValue();
            if (newBackgroundColorValue2 != null && (strM49520g2 = C12934j.m49520g(newBackgroundColorValue2.intValue())) != null) {
                strM41522z = m41522z(strM41522z, "{{ background_color }}", strM49520g2, C12934j.m49520g(iIntValue7));
            }
        }
        if (remoteImageComponentStyle != null && (originalStrokeColorValue = remoteImageComponentStyle.getOriginalStrokeColorValue()) != null) {
            int iIntValue8 = originalStrokeColorValue.intValue();
            Integer newStrokeColorValue2 = remoteImageComponentStyle.getNewStrokeColorValue();
            if (newStrokeColorValue2 != null && (strM49520g = C12934j.m49520g(newStrokeColorValue2.intValue())) != null) {
                return m41522z(strM41522z, "{{ stroke_color }}", strM49520g, C12934j.m49520g(iIntValue8));
            }
        }
        return strM41522z;
    }

    /* JADX INFO: renamed from: k */
    public static final void m41507k(ImageView imageView, String str) {
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC7468s.a aVar = new InterfaceC7468s.a(context);
        C7454h.a aVar2 = new C7454h.a();
        aVar2.m31063g(new C0105g.b(false, false, false, 7, null));
        C13151j.m50328c(C13150i.m50316b(aVar.m31134h(aVar2.m31070p()), true), 500).m31133d().mo31125d(C13151j.m50342q(new ImageRequest.a(imageView.getContext()).m50267c(str), imageView).m50266b());
    }

    /* JADX INFO: renamed from: l */
    public static final void m41508l(ImageView imageView, String str, final RemoteImage.RemoteImageComponentStyle remoteImageComponentStyle) {
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC7468s interfaceC7468sM31133d = C13151j.m50328c(C13150i.m50316b(new InterfaceC7468s.a(context), true), 500).m31133d();
        ImageRequest.a aVarM50342q = C13151j.m50342q(new ImageRequest.a(imageView.getContext()).m50267c(str), imageView);
        aVarM50342q.m50268d(new InterfaceC8616i.a() { // from class: qr.b5
            @Override // p303n6.InterfaceC8616i.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC8616i mo307a(SourceFetchResult sourceFetchResult, Options options, InterfaceC7468s interfaceC7468s) {
                return C10387d5.m41509m(remoteImageComponentStyle, sourceFetchResult, options, interfaceC7468s);
            }
        });
        interfaceC7468sM31133d.mo31125d(aVarM50342q.m50266b());
    }

    /* JADX INFO: renamed from: m */
    public static final InterfaceC8616i m41509m(RemoteImage.RemoteImageComponentStyle remoteImageComponentStyle, SourceFetchResult result, Options options, InterfaceC7468s interfaceC7468s) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(interfaceC7468s, "<unused var>");
        byte[] bArrMo22386a2 = result.getSource().mo35545l3().mo22386a2();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = m41506j(new String(bArrMo22386a2, charset), remoteImageComponentStyle).getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new C0105g(C8627t.m35548c(new C4722e().write(bytes), options.getFileSystem(), null, 4, null), options, false, false, false, 28, null);
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public static final View m41510n(@NotNull RemoteImageComponent remoteImageComponent, @NotNull C10543z5 uiComponentHelper, @NotNull RemoteImage config) {
        Intrinsics.checkNotNullParameter(remoteImageComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        View viewM41513q = m41513q(remoteImageComponent, uiComponentHelper, config);
        return (viewM41513q == null && (viewM41513q = m41511o(remoteImageComponent, uiComponentHelper, config)) == null) ? m41518v(remoteImageComponent, uiComponentHelper, config) : viewM41513q;
    }

    /* JADX INFO: renamed from: o */
    public static final View m41511o(RemoteImageComponent remoteImageComponent, C10543z5 c10543z5, final RemoteImage remoteImage) {
        String localAssetName;
        RemoteImage.ContentType localAssetContentType;
        String str;
        final C1395g c1395gM7622c;
        RemoteImage.Attributes attributes = remoteImage.getAttributes();
        if (attributes == null || (localAssetName = attributes.getLocalAssetName()) == null || (localAssetContentType = attributes.getLocalAssetContentType()) == null) {
            return null;
        }
        Context context = c10543z5.getContext();
        int[] iArr = a.f39148a;
        int i10 = iArr[localAssetContentType.ordinal()];
        if (i10 == 1) {
            str = "json";
        } else if (i10 == 2) {
            str = "png";
        } else {
            if (i10 != 3) {
                throw new C13944l();
            }
            str = "svg";
        }
        String str2 = localAssetName + "." + str;
        try {
            context.getAssets().open(str2).close();
            if (iArr[localAssetContentType.ordinal()] == 1) {
                c1395gM7622c = C1395g.m7622c(c10543z5.getLayoutInflater());
                c10543z5.m41740d(new Function0() { // from class: qr.x4
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10387d5.m41512p(c1395gM7622c, remoteImage);
                    }
                });
                c1395gM7622c.f5904b.setAnimation(str2);
            } else {
                c1395gM7622c = null;
            }
            if (c1395gM7622c != null) {
                return c1395gM7622c.getRoot();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public static final Unit m41512p(C1395g c1395g, RemoteImage remoteImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51029k(lottieView, remoteImage);
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q */
    public static final View m41513q(RemoteImageComponent remoteImageComponent, C10543z5 c10543z5, final RemoteImage remoteImage) {
        Integer numM49560g;
        InterfaceC10880a interfaceC10880a;
        RemoteImage.Attributes attributes = remoteImage.getAttributes();
        String localAssetName = attributes != null ? attributes.getLocalAssetName() : null;
        RemoteImage.ContentType localAssetContentType = attributes != null ? attributes.getLocalAssetContentType() : null;
        Context context = c10543z5.getContext();
        if (localAssetName != null && localAssetContentType != null) {
            final C7279y c7279y = new C7279y();
            int[] iArr = a.f39148a;
            int i10 = iArr[localAssetContentType.ordinal()];
            if (i10 == 1) {
                numM49560g = C12957z.m49560g(context, localAssetName, EnumC12917a0.Raw);
            } else if (i10 == 2) {
                numM49560g = C12957z.m49560g(context, localAssetName, EnumC12917a0.Drawable);
            } else {
                if (i10 != 3) {
                    throw new C13944l();
                }
                numM49560g = C12957z.m49560g(context, localAssetName, EnumC12917a0.Raw);
                if (numM49560g != null) {
                    c7279y.f28176a = true;
                } else {
                    numM49560g = C12957z.m49560g(context, localAssetName, EnumC12917a0.Drawable);
                }
            }
            if (numM49560g != null) {
                final int iIntValue = numM49560g.intValue();
                int i11 = iArr[localAssetContentType.ordinal()];
                if (i11 == 1) {
                    final C1395g c1395gM7622c = C1395g.m7622c(c10543z5.getLayoutInflater());
                    c10543z5.m41740d(new Function0() { // from class: qr.y4
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10387d5.m41514r(c1395gM7622c, remoteImage);
                        }
                    });
                    c1395gM7622c.f5904b.setAnimation(iIntValue);
                    interfaceC10880a = c1395gM7622c;
                } else if (i11 == 2) {
                    final C1396h c1396hM7626c = C1396h.m7626c(c10543z5.getLayoutInflater());
                    c10543z5.m41740d(new Function0() { // from class: qr.z4
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10387d5.m41515s(c1396hM7626c, remoteImage, iIntValue);
                        }
                    });
                    interfaceC10880a = c1396hM7626c;
                } else {
                    if (i11 != 3) {
                        throw new C13944l();
                    }
                    final C1396h c1396hM7626c2 = C1396h.m7626c(c10543z5.getLayoutInflater());
                    c10543z5.m41740d(new Function0() { // from class: qr.a5
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10387d5.m41516t(c1396hM7626c2, remoteImage, c7279y, iIntValue);
                        }
                    });
                    interfaceC10880a = c1396hM7626c2;
                }
                return interfaceC10880a.getRoot();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static final Unit m41514r(C1395g c1395g, RemoteImage remoteImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51029k(lottieView, remoteImage);
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s */
    public static final Unit m41515s(C1396h c1396h, RemoteImage remoteImage, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        C13378g.m51029k(imageView, remoteImage);
        c1396h.f5906b.setImageResource(i10);
        c1396h.f5906b.setScaleType(ImageView.ScaleType.FIT_XY);
        c1396h.f5906b.setAdjustViewBounds(true);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t */
    public static final Unit m41516t(C1396h c1396h, final RemoteImage remoteImage, C7279y c7279y, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        C13378g.m51029k(imageView, remoteImage);
        if (c7279y.f28176a) {
            Context context = c1396h.f5906b.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            InterfaceC7468s interfaceC7468sM31133d = new InterfaceC7468s.a(context).m31133d();
            ImageView imageView2 = c1396h.f5906b;
            Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
            ImageRequest.a aVarM50342q = C13151j.m50342q(new ImageRequest.a(imageView2.getContext()).m50267c(Integer.valueOf(i10)), imageView2);
            aVarM50342q.m50268d(new InterfaceC8616i.a() { // from class: qr.c5
                @Override // p303n6.InterfaceC8616i.a
                /* JADX INFO: renamed from: a */
                public final InterfaceC8616i mo307a(SourceFetchResult sourceFetchResult, Options options, InterfaceC7468s interfaceC7468s) {
                    return C10387d5.m41517u(remoteImage, sourceFetchResult, options, interfaceC7468s);
                }
            });
            interfaceC7468sM31133d.mo31125d(aVarM50342q.m50266b());
        } else {
            c1396h.f5906b.setImageResource(i10);
        }
        c1396h.f5906b.setScaleType(ImageView.ScaleType.FIT_XY);
        c1396h.f5906b.setAdjustViewBounds(true);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u */
    public static final InterfaceC8616i m41517u(RemoteImage remoteImage, SourceFetchResult result, Options options, InterfaceC7468s interfaceC7468s) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(interfaceC7468s, "<unused var>");
        byte[] bArrMo22386a2 = result.getSource().mo35545l3().mo22386a2();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = m41506j(new String(bArrMo22386a2, charset), remoteImage.getStyles()).getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new C0105g(C8627t.m35548c(new C4722e().write(bytes), options.getFileSystem(), null, 4, null), options, false, false, false, 28, null);
    }

    /* JADX INFO: renamed from: v */
    public static final View m41518v(RemoteImageComponent remoteImageComponent, C10543z5 c10543z5, final RemoteImage remoteImage) {
        InterfaceC10880a interfaceC10880a;
        final RemoteImage.Attributes attributes = remoteImage.getAttributes();
        RemoteImage.ContentType contentType = attributes != null ? attributes.getContentType() : null;
        int i10 = contentType == null ? -1 : a.f39148a[contentType.ordinal()];
        if (i10 == 1) {
            final C1395g c1395gM7622c = C1395g.m7622c(c10543z5.getLayoutInflater());
            c10543z5.m41740d(new Function0() { // from class: qr.v4
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10387d5.m41520x(c1395gM7622c, remoteImage);
                }
            });
            c1395gM7622c.f5904b.m17774G(attributes.getUrl());
            interfaceC10880a = c1395gM7622c;
        } else if (i10 != 3) {
            final C1396h c1396hM7626c = C1396h.m7626c(c10543z5.getLayoutInflater());
            c10543z5.m41740d(new Function0() { // from class: qr.w4
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10387d5.m41521y(c1396hM7626c, remoteImage, attributes);
                }
            });
            interfaceC10880a = c1396hM7626c;
        } else {
            final C1396h c1396hM7626c2 = C1396h.m7626c(c10543z5.getLayoutInflater());
            c10543z5.m41740d(new Function0() { // from class: qr.u4
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10387d5.m41519w(c1396hM7626c2, remoteImage, attributes);
                }
            });
            interfaceC10880a = c1396hM7626c2;
        }
        View root = interfaceC10880a.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m41519w(C1396h c1396h, RemoteImage remoteImage, RemoteImage.Attributes attributes) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        C13378g.m51029k(imageView, remoteImage);
        ImageView imageView2 = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
        m41508l(imageView2, attributes.getUrl(), remoteImage.getStyles());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x */
    public static final Unit m41520x(C1395g c1395g, RemoteImage remoteImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51029k(lottieView, remoteImage);
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y */
    public static final Unit m41521y(C1396h c1396h, RemoteImage remoteImage, RemoteImage.Attributes attributes) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        C13378g.m51029k(imageView, remoteImage);
        String url = attributes != null ? attributes.getUrl() : null;
        ImageView imageView2 = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
        m41507k(imageView2, url);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z */
    public static final String m41522z(String str, String str2, String str3, String str4) {
        String str5;
        String str6;
        try {
            Color.parseColor(str3);
            str5 = str;
            str6 = str2;
            try {
                return C7318x.m30631N(str5, str6, str3, false, 4, null);
            } catch (IllegalArgumentException unused) {
                return C7318x.m30631N(str5, str6, str4, false, 4, null);
            }
        } catch (IllegalArgumentException unused2) {
            str5 = str;
            str6 = str2;
        }
    }
}
