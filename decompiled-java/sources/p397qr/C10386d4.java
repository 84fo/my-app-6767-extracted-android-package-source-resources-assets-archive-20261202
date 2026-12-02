package p397qr;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import backtraceio.library.services.BacktraceMetrics;
import br.C1395g;
import br.C1396h;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.LocalImage;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p151g7.C5732i;
import p151g7.InterfaceC5743n0;
import p226jq.C6906c;
import p226jq.C6909f;
import p346or.C9769e;
import p438s5.InterfaceC10880a;
import p571xq.C12934j;
import p571xq.C12950s;
import p571xq.C12953v;
import p603yr.C13378g;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.d4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001aQ\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lqr/v2;", "Lqr/z5;", "uiComponentHelper", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/LocalImage;", "config", "Landroid/view/View;", "K", "(Lqr/v2;Lqr/z5;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/LocalImage;)Landroid/view/View;", BuildConfig.FLAVOR, "lottieRes", "drawableRes", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "originalStrokeColors", "originalFillColors", "Ls5/a;", "H", "(Lqr/v2;Lqr/z5;II[Ljava/lang/String;[Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/LocalImage;)Ls5/a;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10386d4 {

    /* JADX INFO: renamed from: qr.d4$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39147a;

        static {
            int[] iArr = new int[LocalImage.Image.values().length];
            try {
                iArr[LocalImage.Image.START_HERO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocalImage.Image.DOCUMENT_START_HERO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LocalImage.Image.ANIMATED_CHECK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LocalImage.Image.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LocalImage.Image.ID_FRONT_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LocalImage.Image.ID_BACK_FAILED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[LocalImage.Image.FAILURE_DEFAULT_ICON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[LocalImage.Image.SELFIE_FAILED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[LocalImage.Image.DOCUMENT_FAILED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[LocalImage.Image.PASSPORT_NFC_START_HERO.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[LocalImage.Image.PASSPORT_NFC_SCAN_HERO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[LocalImage.Image.PASSPORT_NFC_SCAN_READY_HERO.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[LocalImage.Image.PASSPORT_NFC_CHECK.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[LocalImage.Image.GOVERNMENT_ID_NFC_SCAN_BACK_CLOSED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[LocalImage.Image.GOVERNMENT_ID_NFC_SCAN_FRONT_CLOSED.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[LocalImage.Image.GOVERNMENT_ID_NFC_SCAN_FRONT_OPENED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[LocalImage.Image.GOVERNMENT_ID_NFC_SCAN_BACK_OPENED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[LocalImage.Image.GOVERNMENT_ID_NFC_SCAN_PHOTO_PAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[LocalImage.Image.GOVERNMENT_ID_NFC_SCAN_ID_CARD.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[LocalImage.Image.GOVERNMENT_ID_NFC_SCAN_BACK_THEN_FRONT.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[LocalImage.Image.CREATE_PERSONA_CTA_CARD_ICON.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[LocalImage.Image.OPTION_CHECK_ICON.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[LocalImage.Image.OPTION_CHEVRON_ICON.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[LocalImage.Image.OPTION_FLAG_ICON.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[LocalImage.Image.OPTION_GLOBE_ICON.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[LocalImage.Image.OPTION_HOME_ICON.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[LocalImage.Image.OPTION_ID_DOCUMENT_ICON.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[LocalImage.Image.OPTION_ID_ICON.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[LocalImage.Image.OPTION_PHONE_ICON.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[LocalImage.Image.OPTION_USER_ICON.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[LocalImage.Image.REUSABLE_PERSONA_LOGO.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            f39147a = iArr;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: H */
    public static final InterfaceC10880a m41436H(@NotNull LocalImageComponent localImageComponent, @NotNull C10543z5 uiComponentHelper, int i10, int i11, @NotNull final String[] originalStrokeColors, @NotNull final String[] originalFillColors, @NotNull final LocalImage config) {
        Intrinsics.checkNotNullParameter(localImageComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(originalStrokeColors, "originalStrokeColors");
        Intrinsics.checkNotNullParameter(originalFillColors, "originalFillColors");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getStyles() != null) {
            final C1395g c1395gM7622c = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
            c1395gM7622c.f5904b.setAnimation(i10);
            uiComponentHelper.m41740d(new Function0() { // from class: qr.u3
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10386d4.m41437I(c1395gM7622c, config, originalStrokeColors, originalFillColors);
                }
            });
            Intrinsics.checkNotNull(c1395gM7622c);
            return c1395gM7622c;
        }
        final int dimension = (int) uiComponentHelper.getContext().getResources().getDimension(C6906c.f27212f);
        final C1396h c1396hM7626c = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
        c1396hM7626c.f5906b.setImageResource(i11);
        uiComponentHelper.m41740d(new Function0() { // from class: qr.v3
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C10386d4.m41438J(c1396hM7626c, dimension);
            }
        });
        Intrinsics.checkNotNull(c1396hM7626c);
        return c1396hM7626c;
    }

    /* JADX INFO: renamed from: I */
    public static final Unit m41437I(C1395g c1395g, LocalImage localImage, String[] strArr, String[] strArr2) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), strArr, strArr2, null, new String[0], 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J */
    public static final Unit m41438J(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0619  */
    /* JADX WARN: Code duplicated, block: B:81:0x061e A[RETURN] */
    @Nullable
    /* JADX INFO: renamed from: K */
    public static final View m41439K(@NotNull LocalImageComponent localImageComponent, @NotNull C10543z5 uiComponentHelper, @NotNull final LocalImage config) {
        InterfaceC10880a interfaceC10880aM41436H;
        final C1396h c1396hM7626c;
        Intrinsics.checkNotNullParameter(localImageComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = uiComponentHelper.getContext();
        final int dimension = (int) context.getResources().getDimension(C6906c.f27208b);
        final int dimension2 = (int) context.getResources().getDimension(C6906c.f27211e);
        LocalImage.Attributes attributes = config.getAttributes();
        LocalImage.Image imageKey = attributes != null ? attributes.getImageKey() : null;
        switch (imageKey == null ? -1 : a.f39147a[imageKey.ordinal()]) {
            case -1:
                interfaceC10880aM41436H = null;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 0:
            default:
                throw new C13944l();
            case 1:
                if (config.getStyles() != null) {
                    final C1395g c1395gM7622c = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                    c1395gM7622c.f5904b.setAnimation(C12953v.f47561n);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.w2
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41440L(c1395gM7622c, config);
                        }
                    });
                    Intrinsics.checkNotNull(c1395gM7622c);
                    interfaceC10880aM41436H = c1395gM7622c;
                } else {
                    final C1396h c1396hM7626c2 = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
                    c1396hM7626c2.f5906b.setImageResource(C12950s.f47505q);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.y2
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41453Y(c1396hM7626c2, dimension);
                        }
                    });
                    Intrinsics.checkNotNull(c1396hM7626c2);
                    interfaceC10880aM41436H = c1396hM7626c2;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 2:
                if (config.getStyles() != null) {
                    final C1395g c1395gM7622c2 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                    c1395gM7622c2.f5904b.setAnimation(C12953v.f47550c);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.k3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41470h0(c1395gM7622c2, config);
                        }
                    });
                    Intrinsics.checkNotNull(c1395gM7622c2);
                    interfaceC10880aM41436H = c1395gM7622c2;
                } else {
                    final C1396h c1396hM7626c3 = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
                    c1396hM7626c3.f5906b.setImageResource(C12950s.f47500l);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.m3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41486p0(c1396hM7626c3, dimension);
                        }
                    });
                    Intrinsics.checkNotNull(c1396hM7626c3);
                    interfaceC10880aM41436H = c1396hM7626c3;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 3:
                final C1395g c1395gM7622c3 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c3.f5904b.setAnimation(C12953v.f47562o);
                uiComponentHelper.m41740d(new Function0() { // from class: qr.n3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41441M(c1395gM7622c3);
                    }
                });
                c1395gM7622c3.f5904b.m9142j(new InterfaceC5743n0() { // from class: qr.o3
                    @Override // p151g7.InterfaceC5743n0
                    /* JADX INFO: renamed from: a */
                    public final void mo25891a(C5732i c5732i) {
                        C10386d4.m41442N(c1395gM7622c3, c5732i);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c3;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 4:
                if (config.getStyles() != null) {
                    final C1395g c1395gM7622c4 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                    c1395gM7622c4.f5904b.setAnimation(C12953v.f47560m);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.p3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41443O(c1395gM7622c4, config);
                        }
                    });
                    Intrinsics.checkNotNull(c1395gM7622c4);
                    interfaceC10880aM41436H = c1395gM7622c4;
                } else {
                    c1396hM7626c = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
                    c1396hM7626c.f5906b.setImageResource(C12950s.f47504p);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.q3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41444P(c1396hM7626c, dimension2);
                        }
                    });
                    Intrinsics.checkNotNull(c1396hM7626c);
                    interfaceC10880aM41436H = c1396hM7626c;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 5:
                if (config.getStyles() != null) {
                    final C1395g c1395gM7622c5 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                    c1395gM7622c5.f5904b.setAnimation(C12953v.f47559l);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.r3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41445Q(c1395gM7622c5, config);
                        }
                    });
                    Intrinsics.checkNotNull(c1395gM7622c5);
                    interfaceC10880aM41436H = c1395gM7622c5;
                } else {
                    c1396hM7626c = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
                    c1396hM7626c.f5906b.setImageResource(C12950s.f47503o);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.t3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41446R(c1396hM7626c, dimension2);
                        }
                    });
                    Intrinsics.checkNotNull(c1396hM7626c);
                    interfaceC10880aM41436H = c1396hM7626c;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 6:
                if (config.getStyles() != null) {
                    final C1395g c1395gM7622c6 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                    c1395gM7622c6.f5904b.setAnimation(C12953v.f47558k);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.h3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41447S(c1395gM7622c6, config);
                        }
                    });
                    Intrinsics.checkNotNull(c1395gM7622c6);
                    interfaceC10880aM41436H = c1395gM7622c6;
                } else {
                    c1396hM7626c = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
                    c1396hM7626c.f5906b.setImageResource(C12950s.f47502n);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.s3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41448T(c1396hM7626c, dimension2);
                        }
                    });
                    Intrinsics.checkNotNull(c1396hM7626c);
                    interfaceC10880aM41436H = c1396hM7626c;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 7:
                if (config.getStyles() != null) {
                    final C1395g c1395gM7622c7 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                    c1395gM7622c7.f5904b.setAnimation(C12953v.f47548a);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.w3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41449U(c1395gM7622c7, config);
                        }
                    });
                    Intrinsics.checkNotNull(c1395gM7622c7);
                    interfaceC10880aM41436H = c1395gM7622c7;
                } else {
                    c1396hM7626c = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
                    c1396hM7626c.f5906b.setImageResource(C12950s.f47498j);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.x3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41450V(c1396hM7626c, dimension2);
                        }
                    });
                    Intrinsics.checkNotNull(c1396hM7626c);
                    interfaceC10880aM41436H = c1396hM7626c;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 8:
                if (config.getStyles() != null) {
                    final C1395g c1395gM7622c8 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                    c1395gM7622c8.f5904b.setAnimation(C12953v.f47547B);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.y3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41451W(c1395gM7622c8, config);
                        }
                    });
                    Intrinsics.checkNotNull(c1395gM7622c8);
                    interfaceC10880aM41436H = c1395gM7622c8;
                } else {
                    c1396hM7626c = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
                    c1396hM7626c.f5906b.setImageResource(C12950s.f47507s);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.z3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41452X(c1396hM7626c, dimension2);
                        }
                    });
                    Intrinsics.checkNotNull(c1396hM7626c);
                    interfaceC10880aM41436H = c1396hM7626c;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 9:
                if (config.getStyles() != null) {
                    final C1395g c1395gM7622c9 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                    c1395gM7622c9.f5904b.setAnimation(C12953v.f47549b);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.a4
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41454Z(c1395gM7622c9, config);
                        }
                    });
                    Intrinsics.checkNotNull(c1395gM7622c9);
                    interfaceC10880aM41436H = c1395gM7622c9;
                } else {
                    final C1396h c1396hM7626c4 = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
                    c1396hM7626c4.f5906b.setImageResource(C12950s.f47499k);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.b4
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41456a0(c1396hM7626c4, dimension);
                        }
                    });
                    Intrinsics.checkNotNull(c1396hM7626c4);
                    interfaceC10880aM41436H = c1396hM7626c4;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 10:
                if (config.getStyles() != null) {
                    final C1395g c1395gM7622c10 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                    c1395gM7622c10.f5904b.setAnimation(C12953v.f47546A);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.c4
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41458b0(c1395gM7622c10, config);
                        }
                    });
                    Intrinsics.checkNotNull(c1395gM7622c10);
                    interfaceC10880aM41436H = c1395gM7622c10;
                } else {
                    final C1396h c1396hM7626c5 = C1396h.m7626c(uiComponentHelper.getLayoutInflater());
                    c1396hM7626c5.f5906b.setImageResource(C12950s.f47506r);
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.x2
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41460c0(c1396hM7626c5, dimension);
                        }
                    });
                    Intrinsics.checkNotNull(c1396hM7626c5);
                    interfaceC10880aM41436H = c1396hM7626c5;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 11:
                final C1395g c1395gM7622c11 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c11.f5904b.setAnimation(C12953v.f47572y);
                ThemeableLottieAnimationView lottieView = c1395gM7622c11.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
                C13378g.m51028j(lottieView, config.getStyles(), new String[]{"#190052"}, new String[]{"#F1EBFF", "#8552FF"}, null, new String[]{"#FFFFFF"}, 8, null);
                uiComponentHelper.m41740d(new Function0() { // from class: qr.z2
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41462d0(c1395gM7622c11);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c11;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 12:
                final C1395g c1395gM7622c12 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c12.f5904b.setAnimation(C12953v.f47573z);
                ThemeableLottieAnimationView lottieView2 = c1395gM7622c12.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView2, "lottieView");
                C13378g.m51028j(lottieView2, config.getStyles(), new String[]{"#02214F", "#190051"}, new String[]{"#E5E5EA"}, null, new String[0], 8, null);
                uiComponentHelper.m41740d(new Function0() { // from class: qr.a3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41464e0(c1395gM7622c12);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c12;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 13:
                final C1395g c1395gM7622c13 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c13.f5904b.setAnimation(C6909f.f27227k);
                ThemeableLottieAnimationView lottieView3 = c1395gM7622c13.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView3, "lottieView");
                C13378g.m51028j(lottieView3, config.getStyles(), new String[]{"#280087"}, new String[0], null, new String[0], 8, null);
                uiComponentHelper.m41740d(new Function0() { // from class: qr.b3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41466f0(c1395gM7622c13);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c13;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 14:
                final C1395g c1395gM7622c14 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c14.f5904b.setAnimation(C12953v.f47551d);
                ThemeableLottieAnimationView lottieView4 = c1395gM7622c14.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView4, "lottieView");
                C13378g.m51027i(lottieView4, config.getStyles(), new String[]{"#02089B", "#02099C"}, new String[]{"#7379FC"}, new String[]{"#D2D4FF"}, new String[]{"#FFFFFF"});
                uiComponentHelper.m41740d(new Function0() { // from class: qr.c3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41468g0(c1395gM7622c14);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c14;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 15:
                final C1395g c1395gM7622c15 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c15.f5904b.setAnimation(C12953v.f47554g);
                ThemeableLottieAnimationView lottieView5 = c1395gM7622c15.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView5, "lottieView");
                C13378g.m51027i(lottieView5, config.getStyles(), new String[]{"#02089B", "#02099C"}, new String[]{"#7379FC"}, new String[]{"#D2D4FF"}, new String[]{"#FFFFFF"});
                uiComponentHelper.m41740d(new Function0() { // from class: qr.d3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41472i0(c1395gM7622c15);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c15;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 16:
                final C1395g c1395gM7622c16 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c16.f5904b.setAnimation(C12953v.f47555h);
                ThemeableLottieAnimationView lottieView6 = c1395gM7622c16.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView6, "lottieView");
                C13378g.m51027i(lottieView6, config.getStyles(), new String[]{"#02089B", "#02099C"}, new String[]{"#7379FC"}, new String[]{"#D2D4FF"}, new String[]{"#FFFFFF"});
                uiComponentHelper.m41740d(new Function0() { // from class: qr.e3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41474j0(c1395gM7622c16);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c16;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 17:
                final C1395g c1395gM7622c17 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c17.f5904b.setAnimation(C12953v.f47552e);
                ThemeableLottieAnimationView lottieView7 = c1395gM7622c17.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView7, "lottieView");
                C13378g.m51027i(lottieView7, config.getStyles(), new String[]{"#02089B", "#02099C"}, new String[]{"#7379FC", "#7379FD"}, new String[]{"#D2D4FF"}, new String[]{"#FFFFFF"});
                uiComponentHelper.m41740d(new Function0() { // from class: qr.f3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41476k0(c1395gM7622c17);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c17;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case MlKitException.UNSUPPORTED /* 18 */:
                final C1395g c1395gM7622c18 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c18.f5904b.setAnimation(C12953v.f47557j);
                ThemeableLottieAnimationView lottieView8 = c1395gM7622c18.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView8, "lottieView");
                C13378g.m51027i(lottieView8, config.getStyles(), new String[]{"#02089B", "#02099C"}, new String[]{"#7379FC"}, new String[]{"#D2D4FF"}, new String[]{"#FFFFFF"});
                uiComponentHelper.m41740d(new Function0() { // from class: qr.g3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41478l0(c1395gM7622c18);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c18;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 19:
                final C1395g c1395gM7622c19 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c19.f5904b.setAnimation(C12953v.f47556i);
                ThemeableLottieAnimationView lottieView9 = c1395gM7622c19.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView9, "lottieView");
                C13378g.m51027i(lottieView9, config.getStyles(), new String[]{"#02089B", "#02099C"}, new String[]{"#7379FC"}, new String[]{"#D2D4FF"}, new String[]{"#FFFFFF"});
                uiComponentHelper.m41740d(new Function0() { // from class: qr.i3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41480m0(c1395gM7622c19);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c19;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 20:
                final C1395g c1395gM7622c20 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c20.f5904b.setAnimation(C12953v.f47553f);
                ThemeableLottieAnimationView lottieView10 = c1395gM7622c20.f5904b;
                Intrinsics.checkNotNullExpressionValue(lottieView10, "lottieView");
                C13378g.m51027i(lottieView10, config.getStyles(), new String[]{"#02089B", "#02099C"}, new String[]{"#7379FC"}, new String[]{"#D2D4FF"}, new String[]{"#FFFFFF"});
                uiComponentHelper.m41740d(new Function0() { // from class: qr.j3
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C10386d4.m41482n0(c1395gM7622c20);
                    }
                });
                interfaceC10880aM41436H = c1395gM7622c20;
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 21:
                final C1395g c1395gM7622c21 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c21.f5904b.setImageResource(C9769e.f36717a);
                if (config.getStyles() != null) {
                    ThemeableLottieAnimationView lottieView11 = c1395gM7622c21.f5904b;
                    Intrinsics.checkNotNullExpressionValue(lottieView11, "lottieView");
                    C13378g.m51023e(lottieView11, config.getStyles(), new String[0], new String[0], null, new String[0], 8, null);
                    interfaceC10880aM41436H = c1395gM7622c21;
                } else {
                    uiComponentHelper.m41740d(new Function0() { // from class: qr.l3
                        @Override // p638kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C10386d4.m41484o0(c1395gM7622c21);
                        }
                    });
                    interfaceC10880aM41436H = c1395gM7622c21;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 22:
                interfaceC10880aM41436H = m41436H(localImageComponent, uiComponentHelper, C12953v.f47563p, C12950s.f47489a, new String[0], new String[0], config);
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 23:
                interfaceC10880aM41436H = m41436H(localImageComponent, uiComponentHelper, C12953v.f47564q, C12950s.f47490b, new String[]{"#000000"}, new String[0], config);
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 24:
                interfaceC10880aM41436H = m41436H(localImageComponent, uiComponentHelper, C12953v.f47565r, C12950s.f47491c, new String[]{"#FFFFFF"}, new String[]{"#000000"}, config);
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 25:
                interfaceC10880aM41436H = m41436H(localImageComponent, uiComponentHelper, C12953v.f47566s, C12950s.f47492d, new String[]{"#FFFFFF"}, new String[]{"#000000"}, config);
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 26:
                interfaceC10880aM41436H = m41436H(localImageComponent, uiComponentHelper, C12953v.f47567t, C12950s.f47493e, new String[]{"#FFFFFF"}, new String[]{"#000000"}, config);
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 27:
                interfaceC10880aM41436H = m41436H(localImageComponent, uiComponentHelper, C12953v.f47568u, C12950s.f47494f, new String[]{"#FFFFFF"}, new String[]{"#000000"}, config);
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 28:
                interfaceC10880aM41436H = m41436H(localImageComponent, uiComponentHelper, C12953v.f47569v, C12950s.f47495g, new String[]{"#FFFFFF"}, new String[]{"#000000"}, config);
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 29:
                interfaceC10880aM41436H = m41436H(localImageComponent, uiComponentHelper, C12953v.f47570w, C12950s.f47496h, new String[]{"#FFFFFF"}, new String[]{"#000000"}, config);
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                interfaceC10880aM41436H = m41436H(localImageComponent, uiComponentHelper, C12953v.f47571x, C12950s.f47497i, new String[]{"#FFFFFF"}, new String[]{"#000000"}, config);
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
            case 31:
                C1395g c1395gM7622c22 = C1395g.m7622c(uiComponentHelper.getLayoutInflater());
                c1395gM7622c22.f5904b.setImageResource(C9769e.f36720d);
                interfaceC10880aM41436H = c1395gM7622c22;
                if (config.getStyles() != null) {
                    ThemeableLottieAnimationView lottieView12 = c1395gM7622c22.f5904b;
                    Intrinsics.checkNotNullExpressionValue(lottieView12, "lottieView");
                    C13378g.m51023e(lottieView12, config.getStyles(), new String[0], new String[0], null, new String[0], 8, null);
                    interfaceC10880aM41436H = c1395gM7622c22;
                }
                if (interfaceC10880aM41436H != null) {
                    return interfaceC10880aM41436H.getRoot();
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: L */
    public static final Unit m41440L(C1395g c1395g, LocalImage localImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), new String[]{"#02214F"}, new String[]{"#AA84FF", "#F2EAFF"}, null, new String[]{"#FFFFFF"}, 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M */
    public static final Unit m41441M(C1395g c1395g) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        ViewGroup.LayoutParams layoutParams = lottieView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        if (layoutParams instanceof ConstraintLayout.C0315b) {
            ((ConstraintLayout.C0315b) layoutParams).f1673V = 0.5f;
        }
        lottieView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N */
    public static final void m41442N(C1395g c1395g, C5732i c5732i) {
        c1395g.f5904b.m9154v();
    }

    /* JADX INFO: renamed from: O */
    public static final Unit m41443O(C1395g c1395g, LocalImage localImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), new String[]{"#02214F"}, new String[]{"#AA84FF"}, null, new String[0], 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P */
    public static final Unit m41444P(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q */
    public static final Unit m41445Q(C1395g c1395g, LocalImage localImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), new String[]{"#190051"}, new String[]{"#AA84FF"}, null, new String[0], 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R */
    public static final Unit m41446R(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S */
    public static final Unit m41447S(C1395g c1395g, LocalImage localImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), new String[]{"#190051"}, new String[]{"#AA84FF"}, null, new String[0], 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T */
    public static final Unit m41448T(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U */
    public static final Unit m41449U(C1395g c1395g, LocalImage localImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), new String[]{"#180052"}, new String[0], null, new String[]{"#FFFFFF"}, 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V */
    public static final Unit m41450V(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W */
    public static final Unit m41451W(C1395g c1395g, LocalImage localImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), new String[]{"#190051"}, new String[]{"#AA84FF"}, null, new String[0], 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X */
    public static final Unit m41452X(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y */
    public static final Unit m41453Y(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z */
    public static final Unit m41454Z(C1395g c1395g, LocalImage localImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), new String[]{"#4C4293"}, new String[]{"#B5B5CC"}, null, new String[0], 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a0 */
    public static final Unit m41456a0(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b0 */
    public static final Unit m41458b0(C1395g c1395g, LocalImage localImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), new String[]{"#190051", "#02214F"}, new String[]{"#AA84FF"}, null, new String[]{"#AA84FF"}, 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c0 */
    public static final Unit m41460c0(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d0 */
    public static final Unit m41462d0(C1395g c1395g) {
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e0 */
    public static final Unit m41464e0(C1395g c1395g) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        ViewGroup.LayoutParams layoutParams = lottieView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        if (layoutParams instanceof ConstraintLayout.C0315b) {
            ((ConstraintLayout.C0315b) layoutParams).f1673V = 0.5f;
        }
        lottieView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f0 */
    public static final Unit m41466f0(C1395g c1395g) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        ViewGroup.LayoutParams layoutParams = lottieView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        if (layoutParams instanceof ConstraintLayout.C0315b) {
            ((ConstraintLayout.C0315b) layoutParams).f1673V = 0.5f;
        }
        lottieView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g0 */
    public static final Unit m41468g0(C1395g c1395g) {
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h0 */
    public static final Unit m41470h0(C1395g c1395g, LocalImage localImage) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        C13378g.m51023e(lottieView, localImage.getStyles(), new String[]{"#190051"}, new String[]{"#AA84FF", "#F2EAFF"}, null, new String[]{"#FFFFFF"}, 8, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Unit m41472i0(C1395g c1395g) {
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j0 */
    public static final Unit m41474j0(C1395g c1395g) {
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k0 */
    public static final Unit m41476k0(C1395g c1395g) {
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l0 */
    public static final Unit m41478l0(C1395g c1395g) {
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m0 */
    public static final Unit m41480m0(C1395g c1395g) {
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n0 */
    public static final Unit m41482n0(C1395g c1395g) {
        c1395g.f5904b.setRepeatMode(1);
        c1395g.f5904b.setRepeatCount(-1);
        c1395g.f5904b.m9154v();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m41484o0(C1395g c1395g) {
        ThemeableLottieAnimationView lottieView = c1395g.f5904b;
        Intrinsics.checkNotNullExpressionValue(lottieView, "lottieView");
        ViewGroup.LayoutParams layoutParams = lottieView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = (int) C12934j.m49514a(44.0d);
        lottieView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p0 */
    public static final Unit m41486p0(C1396h c1396h, int i10) {
        ImageView imageView = c1396h.f5906b;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.height = i10;
        imageView.setLayoutParams(layoutParams);
        return Unit.f28062a;
    }
}
