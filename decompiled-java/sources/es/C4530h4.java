package es;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.C0320c;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.C0412u0;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.p637lifecycle.AbstractC0704m;
import androidx.p637lifecycle.C0718t;
import as.C0933c;
import bs.C1400d;
import bs.InterfaceC1397a;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.divider.MaterialDivider;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputLayout;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.InputSelectBoxComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.CreatePersonaSheet;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.ESignature;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputAddress;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputFileUpload;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.InputNumber;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.InputTextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.TextBasedComponentStyle;
import com.withpersona.sdk2.inquiry.p056ui.network.C3427a;
import com.withpersona.sdk2.inquiry.p056ui.network.ComponentParam;
import com.withpersona.sdk2.inquiry.shared.p054ui.ButtonWithLoadingIndicator;
import com.withpersona.sdk2.inquiry.shared.p054ui.Pi2NavigationBar;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3386c;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3390g;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.ClickableStackComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.CreatePersonaSheetComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.ESignatureComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.GovernmentIdNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputAddressComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCheckboxComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCheckboxGroupComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputConfirmationCodeComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputCurrencyComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputDateComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputFileUploadComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputInternationalDbComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputMaskedTextComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputMultiSelectComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputNumberComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputPhoneNumberComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputRadioGroupComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputSelectComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputTextAreaComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputTextComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.JpMyNumberNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.MdocComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.network.Suggestion;
import com.withpersona.sdk2.inquiry.steps.p055ui.view.ShadowedNestedScrollView;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6663a;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kr.C7355g;
import lu.C7719i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p093e3.C4032k0;
import p093e3.C4034l0;
import p093e3.C4038n0;
import p093e3.InterfaceC4039o;
import p120f3.AbstractC4876n;
import p138fs.C5423a;
import p140fu.C5447c;
import p204j.ActivityC6690b;
import p226jq.C6910g;
import p227jr.C6915c;
import p313nn.C8791f;
import p313nn.C8792f0;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p346or.C9770f;
import p346or.C9774j;
import p346or.C9775k;
import p346or.C9786v;
import p346or.ComponentView;
import p346or.InterfaceC9767c;
import p346or.UiComponentScreen;
import p369pu.InterfaceC10126o;
import p397qr.ActionButtonComponent;
import p397qr.BrandingComponent;
import p397qr.C10368b2;
import p397qr.C10388d6;
import p397qr.C10398f0;
import p397qr.C10430j4;
import p397qr.C10484r2;
import p397qr.CancelButtonComponent;
import p397qr.CombinedStepButtonComponent;
import p397qr.CompleteButtonComponent;
import p397qr.FooterComponent;
import p397qr.ImagePreviewComponent;
import p397qr.InterfaceC10381d;
import p397qr.InterfaceC10405g0;
import p397qr.InterfaceC10410g5;
import p397qr.InterfaceC10412h0;
import p397qr.InterfaceC10418i;
import p397qr.InterfaceC10421i2;
import p397qr.InterfaceC10437k4;
import p397qr.InterfaceC10516w;
import p397qr.InterfaceC10529x5;
import p397qr.InterfaceC10536y5;
import p397qr.LinkButtonComponent;
import p397qr.LocalImageComponent;
import p397qr.Option;
import p397qr.PhoneNumberSnaComponent;
import p397qr.PrivacyPolicyComponent;
import p397qr.QRCodeComponent;
import p397qr.RemoteImageComponent;
import p397qr.SelectedFile;
import p397qr.SpacerComponent;
import p397qr.SubmitButtonComponent;
import p397qr.TextComponent;
import p397qr.TitleComponent;
import p429rr.C10815n;
import p449t2.C11169c;
import p487ur.C11881d;
import p487ur.C11883f;
import p487ur.C11886i;
import p487ur.C11887j;
import p487ur.C11888k;
import p487ur.C11890m;
import p487ur.C11891n;
import p487ur.C11894q;
import p487ur.C11900w;
import p512vr.C12349j;
import p542wr.InterfaceC12691a;
import p571xq.C12928g;
import p571xq.C12929g0;
import p571xq.C12957z;
import p572xr.C12960c;
import p575xu.InterfaceC12969c;
import p603yr.C13389p;
import p603yr.C13391r;
import p630zp.AbstractC13900o;
import p634zt.C13944l;
import p634zt.C13947o;
import p634zt.C13951s;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import p638kotlin.text.StringsKt;
import pr.C10104a;
import sr.C11098f;
import sr.C11100h;
import sr.GovernmentIdNfcData;
import tr.C11552a;

/* JADX INFO: renamed from: es.h4 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u0086\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0087\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJG\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JO\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019Jk\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u000e2\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001d0\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\"J9\u0010'\u001a\u00020\u000b2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0#2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J7\u0010)\u001a\u00020\u000b*\u00020\u001b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J/\u0010+\u001a\u00020\u000b*\u00020\u001b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0017\u001a\u00020\u001aH\u0002¢\u0006\u0004\b+\u0010,J7\u0010-\u001a\u00020\u000b*\u00020\u001b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0017\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b-\u0010*J%\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0#H\u0002¢\u0006\u0004\b0\u00101J'\u00106\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J'\u0010:\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u0002082\u0006\u0010\u001c\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J)\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020=0\u000e2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020<0#H\u0002¢\u0006\u0004\b>\u0010?JE\u0010D\u001a\u00020\u000b2\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020=0A2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020<0#H\u0002¢\u0006\u0004\bD\u0010EJ\u0013\u0010G\u001a\u00020F*\u00020\u000fH\u0002¢\u0006\u0004\bG\u0010HJ\u0013\u0010K\u001a\u00020J*\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u00020M*\b\u0012\u0004\u0012\u00020\u000f0#H\u0002¢\u0006\u0004\bN\u0010OJ+\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e*\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020=0\u000eH\u0002¢\u0006\u0004\bP\u0010QR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR \u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001d0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010Z\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010m\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u001c\u0010q\u001a\b\u0012\u0004\u0012\u00020\u000b0n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u001c\u0010s\u001a\b\u0012\u0004\u0012\u00020\u000b0n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010pR(\u0010w\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\"\u0010|\u001a\u000e\u0012\u0004\u0012\u00020y\u0012\u0004\u0012\u00020\u000b0x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\"\u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\u000b0x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010{R%\u0010\u0082\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0080\u0001\u0012\u0004\u0012\u00020\u000b0x8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010{R#\u0010\u0085\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0088\u0001"}, m29992d2 = {"Les/h4;", "Lnn/k;", "Les/s6$d$a;", "Lfs/a;", "binding", "initialRendering", "<init>", "(Lfs/a;Les/s6$d$a;)V", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "x0", "(Les/s6$d$a;Lnn/z;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "componentParams", "Les/g2;", "errors", "t0", "(Les/s6$d$a;Lnn/z;Ljava/util/Map;Ljava/util/Map;)V", "Lqr/g5;", "component", "o1", "(Les/s6$d$a;Lnn/z;Lqr/g5;Ljava/util/Map;Ljava/util/Map;)V", "Lqr/x5;", "Landroid/view/View;", "view", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "componentNameToConfig", "H0", "(Les/s6$d$a;Lqr/x5;Landroid/view/View;Ljava/util/Map;Ljava/util/Map;Lnn/z;Ljava/util/Map;)V", "q0", "(Les/s6$d$a;)V", BuildConfig.FLAVOR, "components", BuildConfig.FLAVOR, "isLoading", "f0", "(Ljava/util/List;Ljava/util/Map;Z)V", "c0", "(Landroid/view/View;Ljava/util/Map;Lqr/x5;Z)V", "e0", "(Landroid/view/View;Ljava/util/Map;Lqr/x5;)V", "d0", "Lor/j;", "result", "g0", "(Lor/j;Ljava/util/List;)V", BuildConfig.FLAVOR, "firstBelowTheFoldChildIndex", "Lqr/a0;", "footerComponent", "u0", "(Lor/j;ILqr/a0;)V", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/ClickableStackComponent;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "r0", "(Les/s6$d$a;Lcom/withpersona/sdk2/inquiry/steps/ui/components/ClickableStackComponent;Landroidx/constraintlayout/widget/ConstraintLayout;)V", "Lor/a;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "h0", "(Ljava/util/List;)Ljava/util/Map;", "initialComponentValues", BuildConfig.FLAVOR, "outMap", "componentViews", "p0", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;)V", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$d;", "E0", "(Ljava/lang/String;)Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$d;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$c;", "D0", "(Ljava/lang/Number;)Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$c;", "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$e;", "F0", "(Ljava/util/List;)Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam$e;", "G0", "(Ljava/util/Map;)Ljava/util/Map;", "b", "Lfs/a;", "c", "Ljava/util/Map;", "componentNameToView", "d", "e", "Ljava/lang/String;", "navBarTitle", "Lvr/j;", "f", "Lvr/j;", "inputSelectBottomSheetController", "Les/f2;", "g", "Les/f2;", "signatureBottomSheetController", "Les/v1;", "h", "Les/v1;", "nestedUiBottomSheetController", "Lrr/n;", "i", "Lrr/n;", "helpBottomSheetController", "j", "Z", "hasScrolledToBottom", "Lkotlin/Function0;", "k", "Lkotlin/jvm/functions/Function0;", "onComplete", "l", "onCancel", "Lkotlin/Function2;", "m", "Lkotlin/jvm/functions/Function2;", "onClick", "Lkotlin/Function1;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/GovernmentIdNfcScanComponent;", "n", "Lkotlin/jvm/functions/Function1;", "launchNfcScan", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;", "o", "launchJpMyNumberNfcScan", "Lqr/d6;", "p", "onVerifyPersonaClick", "i0", "()Ljava/util/Map;", "uiStateValues", "q", "a", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
@SuppressLint({"ResourceType"})
public final class C4530h4 implements InterfaceC8801k<C4620s6.d.a> {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C5423a binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Map<String, View> componentNameToView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, UiComponentConfig> componentNameToConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public final String navBarTitle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C12349j inputSelectBottomSheetController;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C4512f2 signatureBottomSheetController;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C4639v1 nestedUiBottomSheetController;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C10815n helpBottomSheetController;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean hasScrolledToBottom;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onComplete;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onCancel;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public Function2<? super InterfaceC10529x5, ? super Boolean, Unit> onClick;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public Function1<? super GovernmentIdNfcScanComponent, Unit> launchNfcScan;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public Function1<? super JpMyNumberNfcScanComponent, Unit> launchJpMyNumberNfcScan;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public Function1<? super C10388d6, Unit> onVerifyPersonaClick;

    /* JADX INFO: renamed from: es.h4$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J2\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0012\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00020\u000f8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Les/h4$a;", "Lnn/b0;", "Les/s6$d$a;", "<init>", "()V", "initialRendering", "Lnn/z;", "initialViewEnvironment", "Landroid/content/Context;", "contextForNewView", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "d", "(Les/s6$d$a;Lnn/z;Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;", "Lxu/c;", "getType", "()Lxu/c;", Payload.TYPE, "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion implements InterfaceC8784b0<C4620s6.d.a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C8791f<C4620s6.d.a> f18321a;

        /* JADX INFO: renamed from: es.h4$a$a, reason: collision with other inner class name */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class C14060a extends C7265k implements Function2<C4620s6.d.a, ViewEnvironment, Unit> {
            public C14060a(Object obj) {
                super(2, obj, C4530h4.class, "showRendering", "showRendering(Lcom/withpersona/sdk2/inquiry/ui/UiWorkflow$Screen$EntryScreen;Lcom/squareup/workflow1/ui/ViewEnvironment;)V", 0);
            }

            /* JADX INFO: renamed from: d */
            public final void m21800d(C4620s6.d.a p8, ViewEnvironment p10) {
                Intrinsics.checkNotNullParameter(p8, "p0");
                Intrinsics.checkNotNullParameter(p10, "p1");
                ((C4530h4) this.receiver).mo21782a(p8, p10);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(C4620s6.d.a aVar, ViewEnvironment viewEnvironment) {
                m21800d(aVar, viewEnvironment);
                return Unit.f28062a;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public static final View m21798c(C4620s6.d.a initialRendering, ViewEnvironment initialViewEnvironment, Context context, ViewGroup viewGroup) {
            Context context2;
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(context, "context");
            if (viewGroup == null || (context2 = viewGroup.getContext()) == null) {
                context2 = context;
            }
            C5423a c5423aM24803c = C5423a.m24803c(LayoutInflater.from(context2).cloneInContext(context));
            CoordinatorLayout coordinatorLayoutM24805b = c5423aM24803c.getRoot();
            Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM24805b, "getRoot(...)");
            Intrinsics.checkNotNull(c5423aM24803c);
            C8792f0.m36146a(coordinatorLayoutM24805b, initialRendering, initialViewEnvironment, new C14060a(new C4530h4(c5423aM24803c, initialRendering)));
            CoordinatorLayout coordinatorLayoutM24805b2 = c5423aM24803c.getRoot();
            Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM24805b2, "let(...)");
            return coordinatorLayoutM24805b2;
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public View mo16600a(@NotNull C4620s6.d.a initialRendering, @NotNull ViewEnvironment initialViewEnvironment, @NotNull Context contextForNewView, @Nullable ViewGroup container) {
            Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
            Intrinsics.checkNotNullParameter(initialViewEnvironment, "initialViewEnvironment");
            Intrinsics.checkNotNullParameter(contextForNewView, "contextForNewView");
            return this.f18321a.mo16600a(initialRendering, initialViewEnvironment, contextForNewView, container);
        }

        @Override // p313nn.InterfaceC8784b0
        @NotNull
        public InterfaceC12969c<? super C4620s6.d.a> getType() {
            return this.f18321a.getType();
        }

        public Companion() {
            this.f18321a = new C8791f<>(C7252d0.m30323b(C4620s6.d.a.class), new InterfaceC10126o() { // from class: es.g4
                @Override // p369pu.InterfaceC10126o
                /* JADX INFO: renamed from: e */
                public final Object mo16603e(Object obj, Object obj2, Object obj3, Object obj4) {
                    return C4530h4.Companion.m21798c((C4620s6.d.a) obj, (ViewEnvironment) obj2, (Context) obj3, (ViewGroup) obj4);
                }
            });
        }
    }

    /* JADX INFO: renamed from: es.h4$b */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"es/h4$b", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "Landroid/view/View;", "bottomSheet", BuildConfig.FLAVOR, "newState", BuildConfig.FLAVOR, "c", "(Landroid/view/View;I)V", BuildConfig.FLAVOR, "slideOffset", "b", "(Landroid/view/View;F)V", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends BottomSheetBehavior.AbstractC2623g {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ BottomSheetBehavior<NestedScrollView> f18323b;

        public b(BottomSheetBehavior<NestedScrollView> bottomSheetBehavior) {
            this.f18323b = bottomSheetBehavior;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: b */
        public void mo12541b(View bottomSheet, float slideOffset) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            C4530h4.this.binding.f21303j.setPadding(C4530h4.this.binding.f21303j.getPaddingLeft(), C4530h4.this.binding.f21303j.getPaddingTop(), C4530h4.this.binding.f21303j.getPaddingRight(), this.f18323b.m12532u0() + ((int) (slideOffset * (C4530h4.this.binding.f21301h.getHeight() - this.f18323b.m12532u0()))));
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: c */
        public void mo12542c(View bottomSheet, int newState) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    /* JADX INFO: renamed from: es.h4$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.UiScreenRunner$updateRendering$15$1$1", m26366f = "UiScreenRunner.kt", m26367l = {845}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18324t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC4039o f18325u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ View f18326v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ InterfaceC12691a f18327w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ InterfaceC10529x5 f18328x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC4039o interfaceC4039o, View view, InterfaceC12691a interfaceC12691a, InterfaceC10529x5 interfaceC10529x5, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18325u = interfaceC4039o;
            this.f18326v = view;
            this.f18327w = interfaceC12691a;
            this.f18328x = interfaceC10529x5;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f18325u, this.f18326v, this.f18327w, this.f18328x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18324t;
            try {
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    InterfaceC4039o interfaceC4039o = this.f18325u;
                    Context context = this.f18326v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C4032k0 c4032k0 = new C4032k0(C7218o.m30201d(new C4038n0(((InterfaceC12691a.GoogleWalletRequestMetadata) this.f18327w).getRequestJson())), null, false, null, false, 30, null);
                    this.f18324t = 1;
                    obj = interfaceC4039o.m20347c(context, c4032k0, this);
                    if (obj == objM24843e) {
                        return objM24843e;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                String strM22011a = C4607r1.m22011a(((C4034l0) obj).getCredential());
                if (strM22011a != null) {
                    ((MdocComponent) this.f18328x).getMdocDataController().mo36195c(strM22011a);
                } else {
                    ((MdocComponent) this.f18328x).getErrorTextController().mo36195c(((MdocComponent) this.f18328x).getErrorRetrievingMdocText());
                }
            } catch (AbstractC4876n unused) {
                ((MdocComponent) this.f18328x).getErrorTextController().mo36195c(((MdocComponent) this.f18328x).getErrorRetrievingMdocText());
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: es.h4$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d implements Function1<SubmitButtonComponent, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final d f18329a = new d();

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(SubmitButtonComponent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.TRUE;
        }
    }

    public C4530h4(@NotNull C5423a binding, @NotNull final C4620s6.d.a initialRendering) {
        Map<String, UiComponentConfig> mapM18109j;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        this.binding = binding;
        this.navBarTitle = initialRendering.getNavBarTitle();
        CoordinatorLayout coordinatorLayoutM24805b = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM24805b, "getRoot(...)");
        this.inputSelectBottomSheetController = new C12349j(coordinatorLayoutM24805b);
        CoordinatorLayout coordinatorLayoutM24805b2 = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM24805b2, "getRoot(...)");
        this.signatureBottomSheetController = new C4512f2(coordinatorLayoutM24805b2);
        CoordinatorLayout coordinatorLayoutM24805b3 = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM24805b3, "getRoot(...)");
        this.nestedUiBottomSheetController = new C4639v1(coordinatorLayoutM24805b3);
        CoordinatorLayout coordinatorLayoutM24805b4 = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM24805b4, "getRoot(...)");
        this.helpBottomSheetController = new C10815n(coordinatorLayoutM24805b4);
        this.onComplete = new Function0() { // from class: es.k2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4530h4.m21754n0();
            }
        };
        this.onCancel = new Function0() { // from class: es.v2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4530h4.m21748l0();
            }
        };
        this.onClick = new Function2() { // from class: es.g3
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C4530h4.m21751m0((InterfaceC10529x5) obj, ((Boolean) obj2).booleanValue());
            }
        };
        this.launchNfcScan = new Function1() { // from class: es.r3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21745k0((GovernmentIdNfcScanComponent) obj);
            }
        };
        this.launchJpMyNumberNfcScan = new Function1() { // from class: es.a4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21742j0((JpMyNumberNfcScanComponent) obj);
            }
        };
        this.onVerifyPersonaClick = new Function1() { // from class: es.b4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21757o0((C10388d6) obj);
            }
        };
        Context context = binding.getRoot().getContext();
        C9786v c9786v = C9786v.f36872a;
        Intrinsics.checkNotNull(context);
        List<InterfaceC10529x5> listM22176f = initialRendering.m22176f();
        List<UiComponentConfig> listM22174d = initialRendering.m22174d();
        final C9774j c9774jM39166h = C9786v.m39166h(c9786v, context, new UiComponentScreen(listM22176f, listM22174d == null ? C7220p.m30215k() : listM22174d, initialRendering.getStyles()), initialRendering.getIsLoading(), false, false, 16, null);
        Integer numM22173c = initialRendering.m22173c();
        if (numM22173c != null) {
            binding.f21304k.setBackgroundColor(numM22173c.intValue());
        }
        Drawable drawableM22171a = initialRendering.m22171a(context);
        if (drawableM22171a != null) {
            binding.f21304k.setBackground(drawableM22171a);
            binding.f21296c.setBackgroundColor(0);
        }
        Integer numM22178h = initialRendering.m22178h();
        if (numM22178h != null) {
            binding.f21302i.setControlsColor(numM22178h.intValue());
        }
        List<UiComponentConfig> listM22174d2 = initialRendering.m22174d();
        this.componentNameToConfig = (listM22174d2 == null || (mapM18109j = C3390g.m18109j(listM22174d2)) == null) ? C7211k0.m30117j() : mapM18109j;
        Set<Map.Entry<String, ComponentView>> setEntrySet = c9774jM39166h.getViewBindings().m39141a().entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pairM52708a = C13951s.m52708a(entry.getKey(), ((ComponentView) entry.getValue()).m39123d());
            linkedHashMap.put(pairM52708a.m30000c(), pairM52708a.m30001d());
        }
        this.componentNameToView = linkedHashMap;
        this.binding.f21305l.addView(c9774jM39166h.getContentView());
        if (initialRendering.m22195y() == StyleElements.PositionType.CENTER) {
            C0320c c0320c = new C0320c();
            c0320c.m1753f(this.binding.f21295b);
            c0320c.m1755h(this.binding.f21305l.getId(), 4, this.binding.f21295b.getId(), 4);
            c0320c.m1750c(this.binding.f21295b);
        }
        FrameLayout uiStepContainer = this.binding.f21305l;
        Intrinsics.checkNotNullExpressionValue(uiStepContainer, "uiStepContainer");
        C13389p.m51061b(uiStepContainer, initialRendering.getStyles(), false, false, 6, null);
        if (c9774jM39166h.getFooterView() != null) {
            m21787g0(c9774jM39166h, initialRendering.m22176f());
        }
        CoordinatorLayout coordinatorLayoutM24805b5 = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM24805b5, "getRoot(...)");
        C7355g.m30814g(coordinatorLayoutM24805b5, new Function1() { // from class: es.c4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21716X(c9774jM39166h, this, (WindowInsetsCompat) obj);
            }
        });
        this.binding.f21303j.setOnScrollChangeListener(new NestedScrollView.InterfaceC0427e() { // from class: es.d4
            @Override // androidx.core.widget.NestedScrollView.InterfaceC0427e
            /* JADX INFO: renamed from: a */
            public final void mo2529a(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
                C4530h4.m21718Y(this.f18232a, initialRendering, nestedScrollView, i10, i11, i12, i13);
            }
        });
        this.binding.f21303j.post(new Runnable() { // from class: es.e4
            @Override // java.lang.Runnable
            public final void run() {
                C4530h4.m21720Z(this.f18253a, initialRendering);
            }
        });
    }

    /* JADX INFO: renamed from: A0 */
    public static final Unit m21676A0(C4620s6.d.a aVar, C4530h4 c4530h4) {
        if (aVar.getHelpBottomSheetViewModel() != null) {
            c4530h4.helpBottomSheetController.m42523x(aVar.getStyles(), aVar.getHelpBottomSheetViewModel(), aVar.m22192v(), aVar.m22180j(), aVar.m22183m());
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B0 */
    public static final Unit m21678B0(C4620s6.d.a aVar, C4530h4 c4530h4, List list, InterfaceC10529x5 tappedComponent, boolean z10) {
        Intrinsics.checkNotNullParameter(tappedComponent, "tappedComponent");
        aVar.m22188r().invoke(tappedComponent, Boolean.valueOf(z10), c4530h4.m21788h0(list));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C0 */
    public static final Unit m21680C0(C4620s6.d.a aVar, C4530h4 c4530h4, List list, C10388d6 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aVar.m22194x().invoke(it, c4530h4.m21788h0(list));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I0 */
    public static final void m21687I0(C4530h4 c4530h4, View view) {
        c4530h4.onComplete.invoke();
    }

    /* JADX INFO: renamed from: J0 */
    public static final void m21689J0(C4530h4 c4530h4, InterfaceC10529x5 interfaceC10529x5, View view, View view2) {
        c4530h4.onClick.invoke(interfaceC10529x5, Boolean.valueOf(view.getVisibility() == 0));
    }

    /* JADX INFO: renamed from: K0 */
    public static final void m21691K0(C4530h4 c4530h4, InterfaceC10529x5 interfaceC10529x5, View view, View view2) {
        c4530h4.onClick.invoke(interfaceC10529x5, Boolean.valueOf(view.getVisibility() == 0));
    }

    /* JADX INFO: renamed from: L0 */
    public static final void m21693L0(InterfaceC10529x5 interfaceC10529x5, ButtonWithLoadingIndicator buttonWithLoadingIndicator, View view) {
        try {
            buttonWithLoadingIndicator.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((LinkButtonComponent) interfaceC10529x5).getLink())));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: M0 */
    public static final void m21695M0(C4530h4 c4530h4, View view) {
        c4530h4.onCancel.invoke();
    }

    /* JADX INFO: renamed from: N0 */
    public static final void m21697N0(C4530h4 c4530h4, InterfaceC10529x5 interfaceC10529x5, View view) {
        c4530h4.onVerifyPersonaClick.invoke(interfaceC10529x5);
    }

    /* JADX INFO: renamed from: O0 */
    public static final Unit m21699O0(View view, C4620s6.d.a aVar, C4530h4 c4530h4) {
        if (C11552a.f42320a.m44914b(view)) {
            SubmitButtonComponent c10473p5 = (SubmitButtonComponent) C11100h.m43712a(aVar.m22176f(), C7252d0.m30323b(SubmitButtonComponent.class), d.f18329a);
            if (c10473p5 != null) {
                c4530h4.onClick.invoke(c10473p5, Boolean.valueOf(view.getVisibility() == 0));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P0 */
    public static final void m21701P0(final MaterialAutoCompleteTextView materialAutoCompleteTextView, C10104a c10104a, final List<? extends TextInputLayout> list, final C11881d c11881d, final C4620s6.d.a aVar, final InterfaceC10529x5 interfaceC10529x5, final List<Suggestion> list2) {
        materialAutoCompleteTextView.setAdapter(c10104a);
        c10104a.notifyDataSetChanged();
        materialAutoCompleteTextView.setThreshold(1);
        materialAutoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: es.w3
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                C4530h4.m21703Q0(list, c11881d, materialAutoCompleteTextView, aVar, interfaceC10529x5, list2, adapterView, view, i10, j10);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q0 */
    public static final void m21703Q0(List list, C11881d c11881d, MaterialAutoCompleteTextView materialAutoCompleteTextView, C4620s6.d.a aVar, InterfaceC10529x5 interfaceC10529x5, List list2, AdapterView adapterView, View view, int i10, long j10) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((TextInputLayout) it.next()).setEnabled(false);
        }
        c11881d.f43557s.setVisibility(0);
        Context context = materialAutoCompleteTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C12928g.m49499d(context);
        aVar.m22193w().invoke(interfaceC10529x5, ((Suggestion) list2.get(i10)).getId());
    }

    /* JADX INFO: renamed from: R0 */
    public static final void m21705R0(C4530h4 c4530h4, TextInputLayout textInputLayout, InterfaceC10421i2 interfaceC10421i2, InterfaceC10437k4 interfaceC10437k4, View view) {
        m21752m1(c4530h4, textInputLayout, interfaceC10421i2, interfaceC10437k4);
    }

    /* JADX INFO: renamed from: S0 */
    public static final void m21707S0(C4530h4 c4530h4, TextInputLayout textInputLayout, InterfaceC10421i2 interfaceC10421i2, InterfaceC10437k4 interfaceC10437k4, View view) {
        m21752m1(c4530h4, textInputLayout, interfaceC10421i2, interfaceC10437k4);
    }

    /* JADX INFO: renamed from: T0 */
    public static final CharSequence m21709T0(Option it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    /* JADX INFO: renamed from: U0 */
    public static final void m21711U0(InterfaceC10529x5 interfaceC10529x5, View view, View view2) {
        AbstractC0704m abstractC0704mM3722a;
        InterfaceC12691a interfaceC12691aM18093n = ((MdocComponent) interfaceC10529x5).getMdocRequestMetadata();
        if (!(interfaceC12691aM18093n instanceof InterfaceC12691a.GoogleWalletRequestMetadata)) {
            throw new C13944l();
        }
        InterfaceC4039o.Companion aVar = InterfaceC4039o.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC4039o interfaceC4039oM20349a = aVar.m20349a(context);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ActivityC6690b activityC6690bM49496a = C12928g.m49496a(context2);
        if (activityC6690bM49496a == null || (abstractC0704mM3722a = C0718t.m3722a(activityC6690bM49496a)) == null) {
            return;
        }
        C0997k.m5804d(abstractC0704mM3722a, null, null, new c(interfaceC4039oM20349a, view, interfaceC12691aM18093n, interfaceC10529x5, null), 3, null);
    }

    /* JADX INFO: renamed from: V0 */
    public static final void m21713V0(C4530h4 c4530h4, InterfaceC10529x5 interfaceC10529x5, View view, View view2) {
        c4530h4.onClick.invoke(interfaceC10529x5, Boolean.valueOf(view.getVisibility() == 0));
    }

    /* JADX INFO: renamed from: W0 */
    public static final Unit m21715W0(final InterfaceC10529x5 interfaceC10529x5, C4530h4 c4530h4) {
        m21723a1(c4530h4, ((InputInternationalDbComponent) interfaceC10529x5).getCountrySelectComponent(), new Function1() { // from class: es.x3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21717X0(interfaceC10529x5, (List) obj);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X */
    public static final Unit m21716X(C9774j c9774j, C4530h4 c4530h4, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insetsIgnoringVisibility = insets.getInsetsIgnoringVisibility(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.ime());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        int i10 = insets2.bottom;
        int i11 = insetsIgnoringVisibility.top;
        int iMax = Integer.max(insetsIgnoringVisibility.bottom, i10);
        int i12 = insetsIgnoringVisibility.left;
        int i13 = insetsIgnoringVisibility.right;
        View footerView = c9774j.getFooterView();
        if (footerView == null) {
            c4530h4.binding.f21303j.setPadding(i12, i11, i13, iMax);
        } else {
            ShadowedNestedScrollView nestedScroll = c4530h4.binding.f21303j;
            Intrinsics.checkNotNullExpressionValue(nestedScroll, "nestedScroll");
            nestedScroll.setPadding(i12, i11, i13, nestedScroll.getPaddingBottom());
            footerView.setPadding(i12, footerView.getPaddingTop(), i13, iMax);
        }
        MaterialDivider footerDivider = c4530h4.binding.f21297d;
        Intrinsics.checkNotNullExpressionValue(footerDivider, "footerDivider");
        ViewGroup.LayoutParams layoutParams = footerDivider.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = insetsIgnoringVisibility.bottom;
        footerDivider.setLayoutParams(marginLayoutParams);
        CoordinatorLayout footerSheetCoordinatorLayout = c4530h4.binding.f21299f;
        Intrinsics.checkNotNullExpressionValue(footerSheetCoordinatorLayout, "footerSheetCoordinatorLayout");
        footerSheetCoordinatorLayout.setPadding(i12, footerSheetCoordinatorLayout.getPaddingTop(), i13, iMax);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X0 */
    public static final Unit m21717X0(InterfaceC10529x5 interfaceC10529x5, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InputInternationalDbComponent c3385b = (InputInternationalDbComponent) interfaceC10529x5;
        c3385b.getCountryOptionsController().m43740c(it);
        c3385b.getIdTypeOptionsController().m43740c(C7220p.m30215k());
        c3385b.getIdValueController().mo36195c(BuildConfig.FLAVOR);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y */
    public static final void m21718Y(C4530h4 c4530h4, C4620s6.d.a aVar, NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(nestedScrollView, "<unused var>");
        m21722a0(c4530h4, aVar);
    }

    /* JADX INFO: renamed from: Y0 */
    public static final Unit m21719Y0(final InterfaceC10529x5 interfaceC10529x5, C4530h4 c4530h4) {
        m21723a1(c4530h4, ((InputInternationalDbComponent) interfaceC10529x5).m18034t(), new Function1() { // from class: es.q3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21721Z0(interfaceC10529x5, (List) obj);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z */
    public static final void m21720Z(C4530h4 c4530h4, C4620s6.d.a aVar) {
        m21722a0(c4530h4, aVar);
    }

    /* JADX INFO: renamed from: Z0 */
    public static final Unit m21721Z0(InterfaceC10529x5 interfaceC10529x5, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InputInternationalDbComponent c3385b = (InputInternationalDbComponent) interfaceC10529x5;
        c3385b.getIdTypeOptionsController().m43740c(it);
        c3385b.getIdValueController().mo36195c(BuildConfig.FLAVOR);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m21722a0(C4530h4 c4530h4, C4620s6.d.a aVar) {
        if (c4530h4.hasScrolledToBottom || c4530h4.binding.f21303j.canScrollVertically(1)) {
            return;
        }
        c4530h4.hasScrolledToBottom = true;
        c4530h4.m21792q0(aVar);
    }

    /* JADX INFO: renamed from: a1 */
    public static final void m21723a1(final C4530h4 c4530h4, InterfaceC10421i2 interfaceC10421i2, final Function1<? super List<Option>, Unit> function1) {
        if (interfaceC10421i2 == null) {
            return;
        }
        c4530h4.binding.f21302i.getBackButton().setEnabled(false);
        c4530h4.binding.f21302i.setImportantForAccessibility(4);
        c4530h4.binding.f21305l.setImportantForAccessibility(4);
        c4530h4.inputSelectBottomSheetController.m47769t(interfaceC10421i2, new Function1() { // from class: es.z3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21726b1(this.f18872a, function1, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: b1 */
    public static final Unit m21726b1(C4530h4 c4530h4, Function1 function1, List selectedItems) {
        Intrinsics.checkNotNullParameter(selectedItems, "selectedItems");
        c4530h4.binding.f21302i.getBackButton().setEnabled(true);
        c4530h4.binding.f21302i.setImportantForAccessibility(1);
        c4530h4.binding.f21305l.setImportantForAccessibility(1);
        if (!selectedItems.isEmpty()) {
            function1.invoke(selectedItems);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c1 */
    public static final Unit m21728c1(final InterfaceC10529x5 interfaceC10529x5, C4530h4 c4530h4) {
        m21732e1(c4530h4, ((InputPhoneNumberComponent) interfaceC10529x5).getCountryCodeSelectComponent(), new Function1() { // from class: es.u3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21730d1(interfaceC10529x5, (List) obj);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d1 */
    public static final Unit m21730d1(InterfaceC10529x5 interfaceC10529x5, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((InputPhoneNumberComponent) interfaceC10529x5).getCountryCodeOptionsController().m43740c(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e1 */
    public static final void m21732e1(final C4530h4 c4530h4, InterfaceC10421i2 interfaceC10421i2, final Function1<? super List<Option>, Unit> function1) {
        if (interfaceC10421i2 == null) {
            return;
        }
        c4530h4.binding.f21302i.getBackButton().setEnabled(false);
        c4530h4.binding.f21302i.setImportantForAccessibility(4);
        c4530h4.binding.f21305l.setImportantForAccessibility(4);
        c4530h4.inputSelectBottomSheetController.m47769t(interfaceC10421i2, new Function1() { // from class: es.y3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21734f1(this.f18850a, function1, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: f1 */
    public static final Unit m21734f1(C4530h4 c4530h4, Function1 function1, List selectedItems) {
        Intrinsics.checkNotNullParameter(selectedItems, "selectedItems");
        c4530h4.binding.f21302i.getBackButton().setEnabled(true);
        c4530h4.binding.f21302i.setImportantForAccessibility(1);
        c4530h4.binding.f21305l.setImportantForAccessibility(1);
        if (!selectedItems.isEmpty()) {
            function1.invoke(selectedItems);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g1 */
    public static final void m21736g1(final C4530h4 c4530h4, final InterfaceC10529x5 interfaceC10529x5, ESignature eSignature, C4620s6.d.a aVar, ViewEnvironment viewEnvironment, View view) {
        c4530h4.binding.f21302i.getBackButton().setEnabled(false);
        c4530h4.binding.f21302i.setImportantForAccessibility(4);
        c4530h4.binding.f21305l.setImportantForAccessibility(4);
        c4530h4.signatureBottomSheetController.m21667p((ESignatureComponent) interfaceC10529x5, eSignature, aVar.getStyles(), viewEnvironment, new Function2() { // from class: es.s3
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C4530h4.m21738h1(this.f18589a, interfaceC10529x5, ((Boolean) obj).booleanValue(), (Bitmap) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: h1 */
    public static final Unit m21738h1(C4530h4 c4530h4, InterfaceC10529x5 interfaceC10529x5, boolean z10, Bitmap bitmap) {
        c4530h4.binding.f21302i.getBackButton().setEnabled(true);
        c4530h4.binding.f21302i.setImportantForAccessibility(1);
        c4530h4.binding.f21305l.setImportantForAccessibility(1);
        if (!z10) {
            ((ESignatureComponent) interfaceC10529x5).getBitmapController().m43684c(bitmap);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i1 */
    public static final void m21740i1(C4530h4 c4530h4, InterfaceC10529x5 interfaceC10529x5, View view) {
        c4530h4.launchNfcScan.invoke(interfaceC10529x5);
    }

    /* JADX INFO: renamed from: j0 */
    public static final Unit m21742j0(JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent) {
        Intrinsics.checkNotNullParameter(jpMyNumberNfcScanComponent, "<unused var>");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j1 */
    public static final void m21743j1(C4620s6.d.a aVar, C4530h4 c4530h4, View view) {
        if (aVar.getHelpBottomSheetViewModel() != null) {
            c4530h4.helpBottomSheetController.m42523x(aVar.getStyles(), aVar.getHelpBottomSheetViewModel(), aVar.m22192v(), aVar.m22180j(), aVar.m22183m());
        }
    }

    /* JADX INFO: renamed from: k0 */
    public static final Unit m21745k0(GovernmentIdNfcScanComponent governmentIdNfcScanComponent) {
        Intrinsics.checkNotNullParameter(governmentIdNfcScanComponent, "<unused var>");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k1 */
    public static final void m21746k1(C4530h4 c4530h4, InterfaceC10529x5 interfaceC10529x5, View view) {
        c4530h4.launchJpMyNumberNfcScan.invoke(interfaceC10529x5);
    }

    /* JADX INFO: renamed from: l0 */
    public static final Unit m21748l0() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l1 */
    public static final CharSequence m21749l1(SelectedFile it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getFileName();
    }

    /* JADX INFO: renamed from: m0 */
    public static final Unit m21751m0(InterfaceC10529x5 interfaceC10529x5, boolean z10) {
        Intrinsics.checkNotNullParameter(interfaceC10529x5, "<unused var>");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m1 */
    public static final void m21752m1(final C4530h4 c4530h4, final TextInputLayout textInputLayout, InterfaceC10421i2 interfaceC10421i2, final InterfaceC10437k4<?> interfaceC10437k4) {
        c4530h4.binding.f21302i.getBackButton().setEnabled(false);
        textInputLayout.setEnabled(false);
        c4530h4.binding.f21302i.setImportantForAccessibility(4);
        c4530h4.binding.f21305l.setImportantForAccessibility(4);
        c4530h4.inputSelectBottomSheetController.m47769t(interfaceC10421i2, new Function1() { // from class: es.t3
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21755n1(this.f18698a, textInputLayout, interfaceC10437k4, (List) obj);
            }
        });
    }

    /* JADX INFO: renamed from: n0 */
    public static final Unit m21754n0() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n1 */
    public static final Unit m21755n1(C4530h4 c4530h4, TextInputLayout textInputLayout, InterfaceC10437k4 interfaceC10437k4, List selectedItems) {
        Intrinsics.checkNotNullParameter(selectedItems, "selectedItems");
        c4530h4.binding.f21302i.getBackButton().setEnabled(true);
        textInputLayout.setEnabled(true);
        textInputLayout.requestLayout();
        c4530h4.binding.f21302i.setImportantForAccessibility(1);
        c4530h4.binding.f21305l.setImportantForAccessibility(1);
        interfaceC10437k4.getSelectedOptionsController().m43740c(selectedItems);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m21757o0(C10388d6 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f28062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p1 */
    public static final Unit m21759p1(C4620s6.d.a aVar, InterfaceC10410g5 interfaceC10410g5, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        aVar.m22190t().invoke(interfaceC10410g5, it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q1 */
    public static final Unit m21761q1(C4530h4 c4530h4, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c4530h4.nestedUiBottomSheetController.m22215f();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r1 */
    public static final void m21763r1(Function1 function1, ComponentView componentView, View view) {
        function1.invoke(componentView.m39122c());
    }

    /* JADX INFO: renamed from: s0 */
    public static final void m21765s0(ClickableStackComponent clickableStackComponent, C4530h4 c4530h4, ConstraintLayout constraintLayout, View view) {
        clickableStackComponent.m17821k(true);
        c4530h4.onClick.invoke(clickableStackComponent, Boolean.valueOf(constraintLayout.getVisibility() == 0));
    }

    /* JADX INFO: renamed from: v0 */
    public static final void m21769v0(C4530h4 c4530h4, View view, BottomSheetBehavior bottomSheetBehavior, View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int bottom = c4530h4.binding.f21298e.getBottom();
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        c4530h4.binding.f21301h.offsetDescendantRectToMyCoords(view, rect);
        int iM12532u0 = bottomSheetBehavior.m12532u0();
        bottomSheetBehavior.m12490S0(rect.top);
        if (iM12532u0 != bottomSheetBehavior.m12532u0()) {
            ShadowedNestedScrollView shadowedNestedScrollView = c4530h4.binding.f21303j;
            shadowedNestedScrollView.setPadding(shadowedNestedScrollView.getPaddingLeft(), c4530h4.binding.f21303j.getPaddingTop(), c4530h4.binding.f21303j.getPaddingRight(), bottomSheetBehavior.m12532u0());
        }
        bottomSheetBehavior.m12488Q0(bottom);
    }

    /* JADX INFO: renamed from: w0 */
    public static final void m21771w0(C4530h4 c4530h4, BottomSheetBehavior bottomSheetBehavior, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int bottom = c4530h4.binding.f21298e.getBottom();
        bottomSheetBehavior.m12490S0(bottom);
        bottomSheetBehavior.m12488Q0(bottom);
        ShadowedNestedScrollView shadowedNestedScrollView = c4530h4.binding.f21303j;
        shadowedNestedScrollView.setPadding(shadowedNestedScrollView.getPaddingLeft(), c4530h4.binding.f21303j.getPaddingTop(), c4530h4.binding.f21303j.getPaddingRight(), bottom);
    }

    /* JADX INFO: renamed from: y0 */
    public static final Unit m21774y0(C4530h4 c4530h4, C4620s6.d.a aVar) {
        if (!c4530h4.inputSelectBottomSheetController.m47764l() && !c4530h4.signatureBottomSheetController.m21664h() && !C10815n.m42510o(c4530h4.helpBottomSheetController, null, 1, null)) {
            if (aVar.getNavigationState().getShowBackButton()) {
                aVar.m22186p().invoke();
            } else {
                aVar.m22187q().invoke();
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z0 */
    public static final Unit m21776z0(C4620s6.d.a aVar) {
        aVar.m22187q().invoke();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D0 */
    public final ComponentParam.C3415c m21777D0(Number number) {
        return new ComponentParam.C3415c(number);
    }

    /* JADX INFO: renamed from: E0 */
    public final ComponentParam.C3416d m21778E0(String str) {
        return new ComponentParam.C3416d(str);
    }

    /* JADX INFO: renamed from: F0 */
    public final ComponentParam.C3417e m21779F0(List<String> list) {
        return new ComponentParam.C3417e(list);
    }

    /* JADX INFO: renamed from: G0 */
    public final Map<String, Object> m21780G0(Map<String, ? extends ComponentParam> map) {
        Set<Map.Entry<String, ? extends ComponentParam>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pairM52708a = C13951s.m52708a(entry.getKey(), C3427a.m18247a((ComponentParam) entry.getValue()));
            linkedHashMap.put(pairM52708a.m30000c(), pairM52708a.m30001d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m21781H0(final C4620s6.d.a rendering, final InterfaceC10529x5 component, final View view, Map<String, ? extends Object> componentParams, Map<String, C4520g2> errors, final ViewEnvironment viewEnvironment, Map<String, ? extends UiComponentConfig> componentNameToConfig) {
        ArrayList arrayList;
        InputFileUpload.Attributes attributes;
        List<InputFileUpload.PrefillItem> prefill;
        InputTextBasedComponentStyle documentNumberStyle;
        InputTextBasedComponentStyle cardAccessNumberStyle;
        String placeholder;
        InputTextBasedComponentStyle styles;
        Map<String, C4520g2> map;
        InputTextBasedComponentStyle inputTextStyle;
        InputTextBasedComponentStyle inputTextStyle2;
        Map<String, C4520g2> map2 = errors;
        if (component instanceof CompleteButtonComponent) {
            Intrinsics.m30302d(view, "null cannot be cast to non-null type android.widget.Button");
            ((Button) view).setOnClickListener(new View.OnClickListener() { // from class: es.s2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C4530h4.m21687I0(this.f18588a, view2);
                }
            });
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            return;
        }
        if (component instanceof SubmitButtonComponent) {
            Intrinsics.m30302d(view, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.shared.ui.ButtonWithLoadingIndicator");
            ButtonWithLoadingIndicator buttonWithLoadingIndicator = (ButtonWithLoadingIndicator) view;
            buttonWithLoadingIndicator.setOnClickListener(new View.OnClickListener() { // from class: es.e3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C4530h4.m21689J0(this.f18250a, component, view, view2);
                }
            });
            buttonWithLoadingIndicator.setIsLoading(rendering.getIsLoading() && ((SubmitButtonComponent) component).getWasTapped());
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            return;
        }
        if (component instanceof ActionButtonComponent) {
            Intrinsics.m30302d(view, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.shared.ui.ButtonWithLoadingIndicator");
            ButtonWithLoadingIndicator buttonWithLoadingIndicator2 = (ButtonWithLoadingIndicator) view;
            buttonWithLoadingIndicator2.setOnClickListener(new View.OnClickListener() { // from class: es.f3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C4530h4.m21691K0(this.f18272a, component, view, view2);
                }
            });
            buttonWithLoadingIndicator2.setIsLoading(rendering.getIsLoading() && ((ActionButtonComponent) component).getWasTapped());
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            return;
        }
        if (component instanceof LinkButtonComponent) {
            Intrinsics.m30302d(view, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.shared.ui.ButtonWithLoadingIndicator");
            final ButtonWithLoadingIndicator buttonWithLoadingIndicator3 = (ButtonWithLoadingIndicator) view;
            buttonWithLoadingIndicator3.setOnClickListener(new View.OnClickListener() { // from class: es.h3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C4530h4.m21693L0(component, buttonWithLoadingIndicator3, view2);
                }
            });
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            return;
        }
        if (component instanceof CancelButtonComponent) {
            Intrinsics.m30302d(view, "null cannot be cast to non-null type android.widget.Button");
            ((Button) view).setOnClickListener(new View.OnClickListener() { // from class: es.i3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C4530h4.m21695M0(this.f18342a, view2);
                }
            });
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            return;
        }
        if (component instanceof C10388d6) {
            view.setOnClickListener(new View.OnClickListener() { // from class: es.j3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    C4530h4.m21697N0(this.f18384a, component, view2);
                }
            });
            ButtonWithLoadingIndicator buttonWithLoadingIndicator4 = view instanceof ButtonWithLoadingIndicator ? (ButtonWithLoadingIndicator) view : null;
            if (buttonWithLoadingIndicator4 != null) {
                buttonWithLoadingIndicator4.setIsLoading(rendering.getIsLoading() && ((C10388d6) component).getWasTapped());
            }
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit = Unit.f28062a;
            return;
        }
        if (component instanceof InputTextComponent) {
            Intrinsics.m30302d(view, "null cannot be cast to non-null type com.google.android.material.textfield.TextInputLayout");
            TextInputLayout textInputLayout = (TextInputLayout) view;
            C4520g2 c4520g2 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a = c4520g2 != null ? c4520g2.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a instanceof UiComponentError.UiInputComponentError)) {
                uiComponentErrorM21668a = null;
            }
            UiComponentError.UiInputComponentError uiInputComponentError = (UiComponentError.UiInputComponentError) uiComponentErrorM21668a;
            C1400d.m7633d(textInputLayout, uiInputComponentError != null ? uiInputComponentError.getMessage() : null, ((InputTextComponent) component).getErrorTextStyle());
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit2 = Unit.f28062a;
            return;
        }
        if (component instanceof InputTextAreaComponent) {
            Intrinsics.m30302d(view, "null cannot be cast to non-null type com.google.android.material.textfield.TextInputLayout");
            TextInputLayout textInputLayout2 = (TextInputLayout) view;
            C4520g2 c4520g3 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a2 = c4520g3 != null ? c4520g3.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a2 instanceof UiComponentError.UiInputComponentError)) {
                uiComponentErrorM21668a2 = null;
            }
            UiComponentError.UiInputComponentError uiInputComponentError2 = (UiComponentError.UiInputComponentError) uiComponentErrorM21668a2;
            C1400d.m7633d(textInputLayout2, uiInputComponentError2 != null ? uiInputComponentError2.getMessage() : null, ((InputTextAreaComponent) component).getErrorTextStyle());
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit3 = Unit.f28062a;
            return;
        }
        if (component instanceof InputConfirmationCodeComponent) {
            ((InputConfirmationCodeComponent) component).getSubmitCodeHelper().m44918c(new Function0() { // from class: es.k3
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4530h4.m21699O0(view, rendering, this);
                }
            });
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit4 = Unit.f28062a;
            return;
        }
        if (component instanceof InputAddressComponent) {
            Object tag = view.getTag();
            Intrinsics.m30302d(tag, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiAddressFieldBinding");
            C11881d c11881d = (C11881d) tag;
            List<View> listM30218n = C7220p.m30218n(c11881d.f43544f, c11881d.f43552n, c11881d.f43540b, c11881d.f43551m, c11881d.f43550l);
            InputAddressComponent inputAddressComponent = (InputAddressComponent) component;
            UiComponentConfig uiComponentConfig = componentNameToConfig.get(inputAddressComponent.getName());
            Intrinsics.m30302d(uiComponentConfig, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.InputAddress");
            InputAddress inputAddress = (InputAddress) uiComponentConfig;
            C4520g2 c4520g4 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a3 = c4520g4 != null ? c4520g4.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a3 instanceof UiComponentError.UiInputAddressComponentError)) {
                uiComponentErrorM21668a3 = null;
            }
            UiComponentError.UiInputAddressComponentError uiInputAddressComponentError = (UiComponentError.UiInputAddressComponentError) uiComponentErrorM21668a3;
            List<Suggestion> listM17889z = inputAddressComponent.m17889z();
            if (listM17889z == null) {
                listM17889z = C7220p.m30215k();
            }
            List<Suggestion> list = listM17889z;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            List<Suggestion> list2 = list;
            ArrayList arrayList2 = new ArrayList(C7222q.m30228u(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Suggestion) it.next()).toString());
            }
            List listM0 = CollectionsKt.m30014M0(arrayList2);
            InputAddress.AddressComponentStyle styles2 = inputAddress.getStyles();
            C10104a c10104a = new C10104a(context, R.layout.simple_list_item_1, listM0, (styles2 == null || (inputTextStyle2 = styles2.getInputTextStyle()) == null) ? null : inputTextStyle2.getFocusedTextBasedStyle());
            MaterialAutoCompleteTextView addressFieldExpandedTextView = c11881d.f43545g;
            Intrinsics.checkNotNullExpressionValue(addressFieldExpandedTextView, "addressFieldExpandedTextView");
            m21701P0(addressFieldExpandedTextView, c10104a, listM30218n, c11881d, rendering, component, list);
            MaterialAutoCompleteTextView addressFieldCollapsedTextView = c11881d.f43543e;
            Intrinsics.checkNotNullExpressionValue(addressFieldCollapsedTextView, "addressFieldCollapsedTextView");
            m21701P0(addressFieldCollapsedTextView, c10104a, listM30218n, c11881d, rendering, component, list);
            if (Intrinsics.m30301c(inputAddressComponent.getIsAddressAutocompleteLoading(), Boolean.FALSE)) {
                Iterator it2 = listM30218n.iterator();
                while (it2.hasNext()) {
                    ((TextInputLayout) it2.next()).setEnabled(true);
                }
                c11881d.f43557s.setVisibility(8);
            }
            if (uiInputAddressComponentError != null) {
                inputAddressComponent.m17861J(Boolean.FALSE);
            }
            if (Intrinsics.m30301c(inputAddressComponent.getIsAddressComponentsCollapsed(), Boolean.FALSE)) {
                c11881d.f43547i.setVisibility(8);
                c11881d.f43548j.setVisibility(0);
                c11881d.f43549k.setLabelFor(c11881d.f43548j.getId());
            } else if (Intrinsics.m30301c(inputAddressComponent.getIsAddressComponentsCollapsed(), Boolean.TRUE) || inputAddressComponent.getIsAddressComponentsCollapsed() == null) {
                c11881d.f43547i.setVisibility(0);
                c11881d.f43548j.setVisibility(8);
                c11881d.f43549k.setLabelFor(c11881d.f43547i.getId());
            }
            m21785e0(view, componentParams, component);
            for (View view2 : listM30218n) {
                Intrinsics.checkNotNull(view2);
                m21784d0(view2, componentParams, component, rendering.getIsLoading());
            }
            InputAddress.AddressComponentStyle styles3 = inputAddress.getStyles();
            TextBasedComponentStyle errorTextStyle = (styles3 == null || (inputTextStyle = styles3.getInputTextStyle()) == null) ? null : inputTextStyle.getErrorTextStyle();
            TextInputLayout addressFieldCollapsed = c11881d.f43542d;
            Intrinsics.checkNotNullExpressionValue(addressFieldCollapsed, "addressFieldCollapsed");
            C1400d.m7633d(addressFieldCollapsed, uiInputAddressComponentError != null ? uiInputAddressComponentError.getMessage().get("street_1") : null, errorTextStyle);
            TextInputLayout addressFieldExpanded = c11881d.f43544f;
            Intrinsics.checkNotNullExpressionValue(addressFieldExpanded, "addressFieldExpanded");
            C1400d.m7633d(addressFieldExpanded, uiInputAddressComponentError != null ? uiInputAddressComponentError.getMessage().get("street_1") : null, errorTextStyle);
            TextInputLayout addressSuite = c11881d.f43552n;
            Intrinsics.checkNotNullExpressionValue(addressSuite, "addressSuite");
            C1400d.m7633d(addressSuite, uiInputAddressComponentError != null ? uiInputAddressComponentError.getMessage().get("street_2") : null, errorTextStyle);
            TextInputLayout addressCity = c11881d.f43540b;
            Intrinsics.checkNotNullExpressionValue(addressCity, "addressCity");
            C1400d.m7633d(addressCity, uiInputAddressComponentError != null ? uiInputAddressComponentError.getMessage().get("city") : null, errorTextStyle);
            TextInputLayout addressSubdivision = c11881d.f43551m;
            Intrinsics.checkNotNullExpressionValue(addressSubdivision, "addressSubdivision");
            C1400d.m7633d(addressSubdivision, uiInputAddressComponentError != null ? uiInputAddressComponentError.getMessage().get("subdivision") : null, errorTextStyle);
            TextInputLayout addressPostalCode = c11881d.f43550l;
            Intrinsics.checkNotNullExpressionValue(addressPostalCode, "addressPostalCode");
            C1400d.m7633d(addressPostalCode, uiInputAddressComponentError != null ? uiInputAddressComponentError.getMessage().get("postal_code") : null, errorTextStyle);
            Unit unit5 = Unit.f28062a;
            return;
        }
        if ((component instanceof InputSelectComponent) || (component instanceof InputMultiSelectComponent)) {
            Intrinsics.m30302d(view, "null cannot be cast to non-null type com.google.android.material.textfield.TextInputLayout");
            final TextInputLayout textInputLayout3 = (TextInputLayout) view;
            Intrinsics.m30302d(component, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.components.InputSelectBoxComponent");
            final InterfaceC10421i2 interfaceC10421i2 = (InterfaceC10421i2) component;
            final InterfaceC10437k4 interfaceC10437k4 = (InterfaceC10437k4) component;
            textInputLayout3.setOnClickListener(new View.OnClickListener() { // from class: es.l3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    C4530h4.m21705R0(this.f18446a, textInputLayout3, interfaceC10421i2, interfaceC10437k4, view3);
                }
            });
            EditText editText = textInputLayout3.getEditText();
            if (editText != null) {
                editText.setOnClickListener(new View.OnClickListener() { // from class: es.m3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        C4530h4.m21707S0(this.f18465a, textInputLayout3, interfaceC10421i2, interfaceC10437k4, view3);
                    }
                });
                Unit unit6 = Unit.f28062a;
            }
            EditText editText2 = textInputLayout3.getEditText();
            if (editText2 != null) {
                editText2.setText(CollectionsKt.m30042m0(interfaceC10437k4.getSelectedOptionsController().m43739b(), "\n", null, null, 0, null, new Function1() { // from class: es.n3
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4530h4.m21709T0((Option) obj);
                    }
                }, 30, null));
                Unit unit7 = Unit.f28062a;
            }
            Option option = (Option) CollectionsKt.firstOrNull(interfaceC10437k4.getSelectedOptionsController().m43739b());
            C0933c.m5441h(textInputLayout3, option != null ? option.getLeadingImageUrl() : null);
            C4520g2 c4520g5 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a4 = c4520g5 != null ? c4520g5.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a4 instanceof UiComponentError.UiInputComponentError)) {
                uiComponentErrorM21668a4 = null;
            }
            UiComponentError.UiInputComponentError uiInputComponentError3 = (UiComponentError.UiInputComponentError) uiComponentErrorM21668a4;
            String message = uiInputComponentError3 != null ? uiInputComponentError3.getMessage() : null;
            InputSelectBoxComponentStyle styles4 = interfaceC10421i2.getF46186a();
            C1400d.m7633d(textInputLayout3, message, styles4 != null ? styles4.getErrorTextStyle() : null);
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit8 = Unit.f28062a;
            return;
        }
        if (component instanceof InputRadioGroupComponent) {
            Object tag2 = view.getTag();
            Intrinsics.m30302d(tag2, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiInputRadioGroupBinding");
            C11891n c11891n = (C11891n) tag2;
            C4520g2 c4520g6 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a5 = c4520g6 != null ? c4520g6.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a5 instanceof UiComponentError.UiInputComponentError)) {
                uiComponentErrorM21668a5 = null;
            }
            UiComponentError.UiInputComponentError uiInputComponentError4 = (UiComponentError.UiInputComponentError) uiComponentErrorM21668a5;
            String message2 = uiInputComponentError4 != null ? uiInputComponentError4.getMessage() : null;
            TextView radioGroupError = c11891n.f43596c;
            Intrinsics.checkNotNullExpressionValue(radioGroupError, "radioGroupError");
            if (message2 == null || StringsKt.m30512p0(message2)) {
                radioGroupError.setVisibility(8);
                radioGroupError.setText(BuildConfig.FLAVOR);
            } else {
                radioGroupError.setVisibility(0);
                radioGroupError.setText(message2);
            }
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            View viewFindViewById = view.findViewById(C9770f.f36803u0);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            Iterator<View> it3 = C0412u0.m2441a((ViewGroup) viewFindViewById).iterator();
            while (it3.hasNext()) {
                m21784d0(it3.next(), componentParams, component, rendering.getIsLoading());
            }
            Unit unit9 = Unit.f28062a;
            return;
        }
        if (component instanceof InterfaceC10536y5) {
            for (InterfaceC10529x5 interfaceC10529x5 : ((InterfaceC10536y5) component).getChildren()) {
                View view3 = this.componentNameToView.get(interfaceC10529x5.getName());
                if (view3 != null) {
                    Map<String, C4520g2> map3 = map2;
                    m21781H0(rendering, interfaceC10529x5, view3, componentParams, map3, viewEnvironment, componentNameToConfig);
                    map = map3;
                } else {
                    map = map2;
                }
                map2 = map;
            }
            if ((component instanceof ClickableStackComponent) && (view instanceof ConstraintLayout)) {
                m21793r0(rendering, (ClickableStackComponent) component, (ConstraintLayout) view);
            }
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit10 = Unit.f28062a;
            return;
        }
        if (component instanceof MdocComponent) {
            Object tag3 = view.getTag();
            Intrinsics.m30302d(tag3, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.components.MdocComponentViewHolder");
            C10430j4 c10430j4 = (C10430j4) tag3;
            String strM18090j = ((MdocComponent) component).getErrorText();
            c10430j4.getLaunchButton().setOnClickListener(new View.OnClickListener() { // from class: es.t2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    C4530h4.m21711U0(component, view, view4);
                }
            });
            m21783c0(c10430j4.getLaunchButton(), componentParams, component, rendering.getIsLoading());
            C4520g2 c4520g7 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a6 = c4520g7 != null ? c4520g7.m21668a(component.getLastValueUpdateTs()) : null;
            UiComponentError.UiInputComponentError uiInputComponentError5 = (UiComponentError.UiInputComponentError) (!(uiComponentErrorM21668a6 instanceof UiComponentError.UiInputComponentError) ? null : uiComponentErrorM21668a6);
            if (uiInputComponentError5 != null) {
                strM18090j = uiInputComponentError5.getMessage();
            }
            if (strM18090j == null || StringsKt.m30512p0(strM18090j)) {
                c10430j4.getErrorLabel().setVisibility(8);
                Unit unit11 = Unit.f28062a;
                return;
            } else {
                TextView errorLabel = c10430j4.getErrorLabel();
                errorLabel.setText(strM18090j);
                errorLabel.setVisibility(0);
                return;
            }
        }
        if (component instanceof InterfaceC10418i) {
            view.setOnClickListener(new View.OnClickListener() { // from class: es.u2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    C4530h4.m21713V0(this.f18716a, component, view, view4);
                }
            });
            ButtonWithLoadingIndicator buttonWithLoadingIndicator5 = view instanceof ButtonWithLoadingIndicator ? (ButtonWithLoadingIndicator) view : null;
            if (buttonWithLoadingIndicator5 != null) {
                buttonWithLoadingIndicator5.setIsLoading(rendering.getIsLoading() && ((InterfaceC10418i) component).getWasTapped());
            }
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit12 = Unit.f28062a;
            return;
        }
        if (component instanceof InputDateComponent) {
            Object tag4 = view.getTag();
            Intrinsics.m30302d(tag4, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiDateFieldBinding");
            C11883f c11883f = (C11883f) tag4;
            C4520g2 c4520g8 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a7 = c4520g8 != null ? c4520g8.m21668a(component.getLastValueUpdateTs()) : null;
            UiComponentError.UiInputComponentError uiInputComponentError6 = (UiComponentError.UiInputComponentError) (!(uiComponentErrorM21668a7 instanceof UiComponentError.UiInputComponentError) ? null : uiComponentErrorM21668a7);
            if (uiInputComponentError6 != null) {
                c11883f.f43566f.setError(uiInputComponentError6.getMessage());
                c11883f.f43563c.setError(uiInputComponentError6.getMessage());
                c11883f.f43568h.setError(uiInputComponentError6.getMessage());
                c11883f.f43565e.setText(uiInputComponentError6.getMessage());
                c11883f.f43565e.setVisibility(0);
            } else {
                c11883f.f43566f.setError(BuildConfig.FLAVOR);
                c11883f.f43563c.setError(BuildConfig.FLAVOR);
                c11883f.f43568h.setError(BuildConfig.FLAVOR);
                c11883f.f43565e.setText(BuildConfig.FLAVOR);
                c11883f.f43565e.setVisibility(8);
            }
            m21785e0(view, componentParams, component);
            View month = c11883f.f43566f;
            Intrinsics.checkNotNullExpressionValue(month, "month");
            m21784d0(month, componentParams, component, rendering.getIsLoading());
            View day = c11883f.f43563c;
            Intrinsics.checkNotNullExpressionValue(day, "day");
            m21784d0(day, componentParams, component, rendering.getIsLoading());
            View year = c11883f.f43568h;
            Intrinsics.checkNotNullExpressionValue(year, "year");
            m21784d0(year, componentParams, component, rendering.getIsLoading());
            Unit unit13 = Unit.f28062a;
            return;
        }
        if (component instanceof InputInternationalDbComponent) {
            Object tag5 = view.getTag();
            Intrinsics.m30302d(tag5, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiInternationalDbFieldBinding");
            C11894q c11894q = (C11894q) tag5;
            C4520g2 c4520g9 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a8 = c4520g9 != null ? c4520g9.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a8 instanceof UiComponentError.UiInputInternationalDbComponentError)) {
                uiComponentErrorM21668a8 = null;
            }
            UiComponentError.UiInputInternationalDbComponentError uiInputInternationalDbComponentError = (UiComponentError.UiInputInternationalDbComponentError) uiComponentErrorM21668a8;
            Map<String, String> message3 = uiInputInternationalDbComponentError != null ? uiInputInternationalDbComponentError.getMessage() : null;
            C3386c.m18061n((InputInternationalDbComponent) component, c11894q, new Function0() { // from class: es.w2
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4530h4.m21715W0(component, this);
                }
            }, new Function0() { // from class: es.x2
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4530h4.m21719Y0(component, this);
                }
            }, message3 != null ? message3.get("idb_country") : null, message3 != null ? message3.get("idb_type") : null, message3 != null ? message3.get("idb_value") : null);
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit14 = Unit.f28062a;
            return;
        }
        if (component instanceof InputMaskedTextComponent) {
            C4520g2 c4520g10 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a9 = c4520g10 != null ? c4520g10.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a9 instanceof UiComponentError.UiInputComponentError)) {
                uiComponentErrorM21668a9 = null;
            }
            UiComponentError.UiInputComponentError uiInputComponentError7 = (UiComponentError.UiInputComponentError) uiComponentErrorM21668a9;
            Intrinsics.m30302d(view, "null cannot be cast to non-null type com.google.android.material.textfield.TextInputLayout");
            TextInputLayout textInputLayout4 = (TextInputLayout) view;
            String message4 = uiInputComponentError7 != null ? uiInputComponentError7.getMessage() : null;
            InputTextBasedComponentStyle inputTextBasedComponentStyleM17947k = ((InputMaskedTextComponent) component).getStyles();
            C1400d.m7633d(textInputLayout4, message4, inputTextBasedComponentStyleM17947k != null ? inputTextBasedComponentStyleM17947k.getErrorTextStyle() : null);
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit15 = Unit.f28062a;
            return;
        }
        if (component instanceof InputPhoneNumberComponent) {
            Object tag6 = view.getTag();
            Intrinsics.m30302d(tag6, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiInputPhoneNumberBinding");
            C11890m c11890m = (C11890m) tag6;
            C4520g2 c4520g11 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a10 = c4520g11 != null ? c4520g11.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a10 instanceof UiComponentError.UiInputComponentError)) {
                uiComponentErrorM21668a10 = null;
            }
            UiComponentError.UiInputComponentError uiInputComponentError8 = (UiComponentError.UiInputComponentError) uiComponentErrorM21668a10;
            TextInputLayout inputLayout = c11890m.f43593b;
            Intrinsics.checkNotNullExpressionValue(inputLayout, "inputLayout");
            String message5 = uiInputComponentError8 != null ? uiInputComponentError8.getMessage() : null;
            InputPhoneNumberComponent inputPhoneNumberComponent = (InputPhoneNumberComponent) component;
            C1400d.m7633d(inputLayout, message5, inputPhoneNumberComponent.getErrorTextStyle());
            C10368b2.m41410e(inputPhoneNumberComponent, c11890m, new Function0() { // from class: es.y2
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C4530h4.m21728c1(component, this);
                }
            });
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit16 = Unit.f28062a;
            return;
        }
        if (component instanceof InputNumberComponent) {
            C4520g2 c4520g12 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a11 = c4520g12 != null ? c4520g12.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a11 instanceof UiComponentError.UiInputComponentError)) {
                uiComponentErrorM21668a11 = null;
            }
            UiComponentError.UiInputComponentError uiInputComponentError9 = (UiComponentError.UiInputComponentError) uiComponentErrorM21668a11;
            Intrinsics.m30302d(view, "null cannot be cast to non-null type com.google.android.material.textfield.TextInputLayout");
            TextInputLayout textInputLayout5 = (TextInputLayout) view;
            String message6 = uiInputComponentError9 != null ? uiInputComponentError9.getMessage() : null;
            UiComponentConfig uiComponentConfig2 = componentNameToConfig.get(((InputNumberComponent) component).getName());
            InputNumber inputNumber = uiComponentConfig2 instanceof InputNumber ? (InputNumber) uiComponentConfig2 : null;
            C1400d.m7633d(textInputLayout5, message6, (inputNumber == null || (styles = inputNumber.getStyles()) == null) ? null : styles.getErrorTextStyle());
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit17 = Unit.f28062a;
            return;
        }
        if (component instanceof InputCurrencyComponent) {
            C4520g2 c4520g13 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a12 = c4520g13 != null ? c4520g13.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a12 instanceof UiComponentError.UiInputComponentError)) {
                uiComponentErrorM21668a12 = null;
            }
            UiComponentError.UiInputComponentError uiInputComponentError10 = (UiComponentError.UiInputComponentError) uiComponentErrorM21668a12;
            Intrinsics.m30302d(view, "null cannot be cast to non-null type com.google.android.material.textfield.TextInputLayout");
            C1400d.m7633d((TextInputLayout) view, uiInputComponentError10 != null ? uiInputComponentError10.getMessage() : null, ((InputCurrencyComponent) component).getErrorTextStyle());
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit18 = Unit.f28062a;
            return;
        }
        if (component instanceof InputCheckboxComponent) {
            Object tag7 = view.getTag();
            Intrinsics.m30302d(tag7, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiInputCheckboxBinding");
            C11886i c11886i = (C11886i) tag7;
            C4520g2 c4520g14 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a13 = c4520g14 != null ? c4520g14.m21668a(component.getLastValueUpdateTs()) : null;
            UiComponentError.UiInputComponentError uiInputComponentError11 = (UiComponentError.UiInputComponentError) (!(uiComponentErrorM21668a13 instanceof UiComponentError.UiInputComponentError) ? null : uiComponentErrorM21668a13);
            if (uiInputComponentError11 != null) {
                c11886i.f43578d.setText(uiInputComponentError11.getMessage());
                c11886i.f43578d.setVisibility(0);
            } else {
                c11886i.f43578d.setText(BuildConfig.FLAVOR);
                c11886i.f43578d.setVisibility(8);
            }
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit19 = Unit.f28062a;
            return;
        }
        if (component instanceof InputCheckboxGroupComponent) {
            Object tag8 = view.getTag();
            Intrinsics.m30302d(tag8, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiInputCheckboxGroupBinding");
            C11887j c11887j = (C11887j) tag8;
            C4520g2 c4520g15 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a14 = c4520g15 != null ? c4520g15.m21668a(component.getLastValueUpdateTs()) : null;
            UiComponentError.UiInputComponentError uiInputComponentError12 = (UiComponentError.UiInputComponentError) (!(uiComponentErrorM21668a14 instanceof UiComponentError.UiInputComponentError) ? null : uiComponentErrorM21668a14);
            if (uiInputComponentError12 != null) {
                c11887j.f43582c.setText(uiInputComponentError12.getMessage());
                c11887j.f43582c.setVisibility(0);
            } else {
                c11887j.f43582c.setText(BuildConfig.FLAVOR);
                c11887j.f43582c.setVisibility(8);
            }
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            View viewFindViewById2 = view.findViewById(C9770f.f36796r);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            Iterator<View> it4 = C0412u0.m2441a((ViewGroup) viewFindViewById2).iterator();
            while (it4.hasNext()) {
                m21784d0(it4.next(), componentParams, component, rendering.getIsLoading());
            }
            Unit unit20 = Unit.f28062a;
            return;
        }
        if (component instanceof ESignatureComponent) {
            Object tag9 = view.getTag();
            Intrinsics.m30302d(tag9, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSignatureFieldBinding");
            C11900w c11900w = (C11900w) tag9;
            ESignatureComponent eSignatureComponent = (ESignatureComponent) component;
            UiComponentConfig uiComponentConfig3 = componentNameToConfig.get(eSignatureComponent.getName());
            Intrinsics.m30302d(uiComponentConfig3, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.network.dto.ui.components.ESignature");
            final ESignature eSignature = (ESignature) uiComponentConfig3;
            C4520g2 c4520g16 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a15 = c4520g16 != null ? c4520g16.m21668a(component.getLastValueUpdateTs()) : null;
            if (!(uiComponentErrorM21668a15 instanceof UiComponentError.UiInputComponentError)) {
                uiComponentErrorM21668a15 = null;
            }
            UiComponentError.UiInputComponentError uiInputComponentError13 = (UiComponentError.UiInputComponentError) uiComponentErrorM21668a15;
            if (uiInputComponentError13 != null) {
                c11900w.f43629d.setText(uiInputComponentError13.getMessage());
                c11900w.f43629d.setVisibility(0);
            } else {
                c11900w.f43629d.setText(BuildConfig.FLAVOR);
                c11900w.f43629d.setVisibility(8);
            }
            ESignature.Attributes attributes2 = eSignature.getAttributes();
            if ((attributes2 != null ? attributes2.getLabel() : null) != null) {
                TextView textView = c11900w.f43630e;
                ESignature.Attributes attributes3 = eSignature.getAttributes();
                textView.setText(attributes3 != null ? attributes3.getLabel() : null);
                c11900w.f43630e.setVisibility(0);
            } else {
                c11900w.f43630e.setText(BuildConfig.FLAVOR);
                c11900w.f43630e.setVisibility(8);
            }
            Bitmap bitmapM43683b = eSignatureComponent.getBitmapController().m43683b();
            if (bitmapM43683b == null) {
                Object tag10 = view.getTag();
                Intrinsics.m30302d(tag10, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSignatureFieldBinding");
                ((C11900w) tag10).f43627b.setVisibility(0);
                Object tag11 = view.getTag();
                Intrinsics.m30302d(tag11, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSignatureFieldBinding");
                TextView textView2 = ((C11900w) tag11).f43627b;
                ESignature.Attributes attributes4 = eSignature.getAttributes();
                if (attributes4 == null || (placeholder = attributes4.getPlaceholder()) == null) {
                    placeholder = "+ Add signature";
                }
                textView2.setText(placeholder);
                Object tag12 = view.getTag();
                Intrinsics.m30302d(tag12, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSignatureFieldBinding");
                ((C11900w) tag12).f43632g.setVisibility(8);
                Object tag13 = view.getTag();
                Intrinsics.m30302d(tag13, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSignatureFieldBinding");
                ((C11900w) tag13).f43628c.setVisibility(8);
            } else {
                Object tag14 = view.getTag();
                Intrinsics.m30302d(tag14, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSignatureFieldBinding");
                ((C11900w) tag14).f43632g.setImageBitmap(bitmapM43683b);
                Object tag15 = view.getTag();
                Intrinsics.m30302d(tag15, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSignatureFieldBinding");
                ((C11900w) tag15).f43627b.setVisibility(8);
                Object tag16 = view.getTag();
                Intrinsics.m30302d(tag16, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSignatureFieldBinding");
                ((C11900w) tag16).f43632g.setVisibility(0);
                Object tag17 = view.getTag();
                Intrinsics.m30302d(tag17, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiSignatureFieldBinding");
                ((C11900w) tag17).f43628c.setVisibility(0);
            }
            c11900w.f43631f.setOnClickListener(new View.OnClickListener() { // from class: es.z2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    C4530h4.m21736g1(this.f18867a, component, eSignature, rendering, viewEnvironment, view4);
                }
            });
            m21785e0(view, componentParams, component);
            View signatureContainer = c11900w.f43631f;
            Intrinsics.checkNotNullExpressionValue(signatureContainer, "signatureContainer");
            m21784d0(signatureContainer, componentParams, component, rendering.getIsLoading());
            Unit unit21 = Unit.f28062a;
            return;
        }
        if (component instanceof GovernmentIdNfcScanComponent) {
            Object tag18 = view.getTag();
            Intrinsics.m30302d(tag18, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.components.GovernmentIdNfcScanViewHolder");
            C10398f0 c10398f0 = (C10398f0) tag18;
            ButtonWithLoadingIndicator buttonWithLoadingIndicatorM41545f = c10398f0.getLaunchButton();
            buttonWithLoadingIndicatorM41545f.setIsLoading(rendering.getIsLoading() && ((GovernmentIdNfcScanComponent) component).getWasTapped());
            m21783c0(buttonWithLoadingIndicatorM41545f, componentParams, component, rendering.getIsLoading());
            buttonWithLoadingIndicatorM41545f.setOnClickListener(new View.OnClickListener() { // from class: es.a3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    C4530h4.m21740i1(this.f18181a, component, view4);
                }
            });
            View viewM41546g = c10398f0.getTipsButton();
            if (viewM41546g != null) {
                viewM41546g.setOnClickListener(new View.OnClickListener() { // from class: es.b3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        C4530h4.m21743j1(rendering, this, view4);
                    }
                });
                Unit unit22 = Unit.f28062a;
            }
            C4520g2 c4520g17 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a16 = c4520g17 != null ? c4520g17.m21668a(component.getLastValueUpdateTs()) : null;
            if (uiComponentErrorM21668a16 == null) {
                uiComponentErrorM21668a16 = null;
            }
            if (uiComponentErrorM21668a16 instanceof UiComponentError.UiInputComponentError) {
                TextView textViewM41543d = c10398f0.getErrorLabel();
                textViewM41543d.setText(((UiComponentError.UiInputComponentError) uiComponentErrorM21668a16).getMessage());
                textViewM41543d.setVisibility(0);
                return;
            }
            if (!(uiComponentErrorM21668a16 instanceof UiComponentError.UiGovernmentIdNfcScanComponentError)) {
                c10398f0.getErrorLabel().setVisibility(8);
                Unit unit23 = Unit.f28062a;
                return;
            }
            TextInputLayout textInputLayoutM41540a = c10398f0.getCardAccessNumber();
            UiComponentError.UiGovernmentIdNfcScanComponentError uiGovernmentIdNfcScanComponentError = (UiComponentError.UiGovernmentIdNfcScanComponentError) uiComponentErrorM21668a16;
            String str = uiGovernmentIdNfcScanComponentError.getMessage().get(GovernmentIdNfcScan.cardAccessNumberName);
            GovernmentIdNfcScanComponent governmentIdNfcScanComponent = (GovernmentIdNfcScanComponent) component;
            GovernmentIdNfcScan.GovernmentIdNfcScanStyles styles5 = governmentIdNfcScanComponent.getConfig().getStyles();
            C1400d.m7633d(textInputLayoutM41540a, str, (styles5 == null || (cardAccessNumberStyle = styles5.getCardAccessNumberStyle()) == null) ? null : cardAccessNumberStyle.getErrorTextStyle());
            TextInputLayout textInputLayoutM41542c = c10398f0.getDocumentNumber();
            String str2 = uiGovernmentIdNfcScanComponentError.getMessage().get(GovernmentIdNfcScan.documentNumberName);
            GovernmentIdNfcScan.GovernmentIdNfcScanStyles styles6 = governmentIdNfcScanComponent.getConfig().getStyles();
            C1400d.m7633d(textInputLayoutM41542c, str2, (styles6 == null || (documentNumberStyle = styles6.getDocumentNumberStyle()) == null) ? null : documentNumberStyle.getErrorTextStyle());
            c10398f0.getDateOfBirthBinding().f43565e.setText(uiGovernmentIdNfcScanComponentError.getMessage().get(GovernmentIdNfcScan.dateOfBirthName));
            c10398f0.getDateOfBirthBinding().f43565e.setVisibility(0);
            c10398f0.getExpirationDateBinding().f43565e.setText(uiGovernmentIdNfcScanComponentError.getMessage().get(GovernmentIdNfcScan.expirationDateName));
            c10398f0.getExpirationDateBinding().f43565e.setVisibility(0);
            Unit unit24 = Unit.f28062a;
            return;
        }
        if (component instanceof JpMyNumberNfcScanComponent) {
            Object tag19 = view.getTag();
            Intrinsics.m30302d(tag19, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.components.JpMyNumberNfcScanViewHolder");
            C10484r2 c10484r2 = (C10484r2) tag19;
            ButtonWithLoadingIndicator buttonWithLoadingIndicatorM41673b = c10484r2.getScanButton();
            buttonWithLoadingIndicatorM41673b.setIsLoading(rendering.getIsLoading() && ((JpMyNumberNfcScanComponent) component).getWasTapped());
            m21783c0(buttonWithLoadingIndicatorM41673b, componentParams, component, rendering.getIsLoading());
            if (((JpMyNumberNfcScanComponent) component).getValidOperation() == null) {
                buttonWithLoadingIndicatorM41673b.setEnabled(false);
            } else {
                buttonWithLoadingIndicatorM41673b.setOnClickListener(new View.OnClickListener() { // from class: es.c3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view4) {
                        C4530h4.m21746k1(this.f18216a, component, view4);
                    }
                });
            }
            C4520g2 c4520g18 = map2.get(component.getName());
            UiComponentError uiComponentErrorM21668a17 = c4520g18 != null ? c4520g18.m21668a(component.getLastValueUpdateTs()) : null;
            UiComponentError uiComponentError = uiComponentErrorM21668a17 == null ? null : uiComponentErrorM21668a17;
            if (!(uiComponentError instanceof UiComponentError.UiInputComponentError)) {
                c10484r2.getErrorLabel().setVisibility(8);
                Unit unit25 = Unit.f28062a;
                return;
            } else {
                TextView textViewM41672a = c10484r2.getErrorLabel();
                textViewM41672a.setText(((UiComponentError.UiInputComponentError) uiComponentError).getMessage());
                textViewM41672a.setVisibility(0);
                return;
            }
        }
        if ((component instanceof CreatePersonaSheetComponent) || (component instanceof ImagePreviewComponent) || (component instanceof LocalImageComponent) || (component instanceof PrivacyPolicyComponent) || (component instanceof QRCodeComponent) || (component instanceof RemoteImageComponent) || (component instanceof SpacerComponent) || (component instanceof TextComponent) || (component instanceof TitleComponent) || (component instanceof BrandingComponent)) {
            m21783c0(view, componentParams, component, rendering.getIsLoading());
            Unit unit26 = Unit.f28062a;
            return;
        }
        if (!(component instanceof InputFileUploadComponent)) {
            if (component instanceof PhoneNumberSnaComponent) {
                Unit unit27 = Unit.f28062a;
                return;
            } else {
                if (!(component instanceof InterfaceC10405g0)) {
                    throw new C13944l();
                }
                Unit unit28 = Unit.f28062a;
                return;
            }
        }
        Object tag20 = view.getTag();
        Intrinsics.m30302d(tag20, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.steps.ui.databinding.Pi2UiInputFileUploadBinding");
        C11888k c11888k = (C11888k) tag20;
        InputFileUploadComponent inputFileUploadComponent = (InputFileUploadComponent) component;
        UiComponentConfig uiComponentConfig4 = componentNameToConfig.get(inputFileUploadComponent.getName());
        InputFileUpload inputFileUpload = uiComponentConfig4 instanceof InputFileUpload ? (InputFileUpload) uiComponentConfig4 : null;
        if (!inputFileUploadComponent.m17941k().isEmpty()) {
            c11888k.f43586c.setText(CollectionsKt.m30042m0(inputFileUploadComponent.m17941k(), ", ", null, null, 0, null, new Function1() { // from class: es.d3
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4530h4.m21749l1((SelectedFile) obj);
                }
            }, 30, null));
            c11888k.f43586c.setVisibility(0);
        } else if (inputFileUploadComponent.getHasPrefill()) {
            if (inputFileUpload == null || (attributes = inputFileUpload.getAttributes()) == null || (prefill = attributes.getPrefill()) == null) {
                arrayList = null;
            } else {
                List<InputFileUpload.PrefillItem> list3 = prefill;
                ArrayList arrayList3 = new ArrayList(C7222q.m30228u(list3, 10));
                Iterator<T> it5 = list3.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(((InputFileUpload.PrefillItem) it5.next()).getFilename());
                }
                arrayList = arrayList3;
            }
            if (arrayList == null || arrayList.isEmpty()) {
                c11888k.f43586c.setText(C6910g.f27273o);
                c11888k.f43586c.setVisibility(0);
            } else {
                c11888k.f43586c.setText(CollectionsKt.m30042m0(arrayList, ", ", null, null, 0, null, null, 62, null));
                c11888k.f43586c.setVisibility(0);
            }
        } else {
            c11888k.f43586c.setText(C6910g.f27273o);
            c11888k.f43586c.setVisibility(0);
        }
        C4520g2 c4520g19 = map2.get(component.getName());
        UiComponentError uiComponentErrorM21668a18 = c4520g19 != null ? c4520g19.m21668a(component.getLastValueUpdateTs()) : null;
        UiComponentError.UiInputComponentError uiInputComponentError14 = (UiComponentError.UiInputComponentError) (!(uiComponentErrorM21668a18 instanceof UiComponentError.UiInputComponentError) ? null : uiComponentErrorM21668a18);
        if (uiInputComponentError14 != null) {
            c11888k.f43587d.setText(uiInputComponentError14.getMessage());
            c11888k.f43587d.setVisibility(0);
        } else {
            c11888k.f43587d.setText(BuildConfig.FLAVOR);
            c11888k.f43587d.setVisibility(8);
        }
        m21783c0(view, componentParams, component, rendering.getIsLoading());
        Unit unit29 = Unit.f28062a;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m21783c0(View view, Map<String, ? extends Object> map, InterfaceC10529x5 interfaceC10529x5, boolean z10) {
        m21785e0(view, map, interfaceC10529x5);
        m21784d0(view, map, interfaceC10529x5, z10);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m21784d0(View view, Map<String, ? extends Object> map, InterfaceC10529x5 interfaceC10529x5, boolean z10) {
        Boolean value;
        if (interfaceC10529x5 instanceof InterfaceC10516w) {
            JsonLogicBoolean disabled = ((InterfaceC10516w) interfaceC10529x5).getDisabled();
            boolean z11 = false;
            boolean zBooleanValue = (disabled == null || (value = disabled.getValue(map, map.get(interfaceC10529x5.getName()), m21789i0())) == null) ? false : value.booleanValue();
            if (!z10 && !zBooleanValue) {
                z11 = true;
            }
            view.setEnabled(z11);
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final void m21785e0(View view, Map<String, ? extends Object> map, InterfaceC10529x5 interfaceC10529x5) {
        Boolean value;
        if (interfaceC10529x5 instanceof InterfaceC10412h0) {
            InterfaceC10412h0 interfaceC10412h0 = (InterfaceC10412h0) interfaceC10529x5;
            JsonLogicBoolean hidden = interfaceC10412h0.getHidden();
            boolean z10 = ((hidden == null || (value = hidden.getValue(map, map.get(interfaceC10529x5.getName()), m21789i0())) == null) ? false : value.booleanValue()) || ((interfaceC10529x5 instanceof TitleComponent) && ((TitleComponent) interfaceC10529x5).getIsTextBlank());
            view.setVisibility(z10 ? 8 : 0);
            Iterator<T> it = interfaceC10412h0.mo17819i().iterator();
            while (it.hasNext()) {
                ((InterfaceC1397a) it.next()).mo7629a(map, z10, m21789i0());
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m21786f0(List<? extends InterfaceC10529x5> components, Map<String, ? extends Object> componentParams, boolean isLoading) {
        for (InterfaceC10529x5 interfaceC10529x5 : components) {
            View view = this.componentNameToView.get(interfaceC10529x5.getName());
            if (view != null) {
                m21783c0(view, componentParams, interfaceC10529x5, isLoading);
                if (interfaceC10529x5 instanceof InterfaceC10536y5) {
                    m21786f0(((InterfaceC10536y5) interfaceC10529x5).getChildren(), componentParams, isLoading);
                }
            }
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m21787g0(C9774j result, List<? extends InterfaceC10529x5> components) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : components) {
            if (obj instanceof FooterComponent) {
                arrayList.add(obj);
            }
        }
        FooterComponent c10358a0 = (FooterComponent) CollectionsKt.firstOrNull(arrayList);
        if (c10358a0 == null) {
            return;
        }
        Integer numM41401g = c10358a0.getFirstBelowTheFoldChildIndex();
        if (numM41401g != null) {
            m21795u0(result, numM41401g.intValue(), c10358a0);
        } else {
            this.binding.f21296c.addView(result.getFooterView());
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final Map<String, ComponentParam> m21788h0(List<ComponentView> components) {
        LinkedHashMap linkedHashMap;
        Map<String, ? extends Object> mapM30117j = C7211k0.m30117j();
        int i10 = 0;
        while (true) {
            linkedHashMap = new LinkedHashMap();
            m21791p0(mapM30117j, linkedHashMap, components);
            Map<String, ? extends Object> mapM21780G0 = m21780G0(linkedHashMap);
            if (Intrinsics.m30301c(mapM30117j, mapM21780G0) || i10 >= 20) {
                break;
            }
            i10++;
            mapM30117j = mapM21780G0;
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: i0 */
    public final Map<String, Object> m21789i0() {
        return C7209j0.m30113g(C13951s.m52708a("scrolled_to_bottom_of_screen", Boolean.valueOf(this.hasScrolledToBottom)));
    }

    /* JADX INFO: renamed from: o1 */
    public final void m21790o1(final C4620s6.d.a rendering, ViewEnvironment viewEnvironment, final InterfaceC10410g5 component, Map<String, ? extends Object> componentParams, Map<String, C4520g2> errors) {
        C9775k viewBindings;
        Map<String, ComponentView> mapM39141a;
        if (!(component instanceof CreatePersonaSheetComponent)) {
            throw new C13944l();
        }
        CreatePersonaSheet.CardCtaPage.ComponentNameMapping componentNameMapping = ((CreatePersonaSheetComponent) component).getCtaCard().getComponentNameMapping();
        List<Pair<String, Function1<InterfaceC10529x5, Unit>>> listM39127b = new InterfaceC9767c.a().m39126a(componentNameMapping != null ? componentNameMapping.getStartButton() : null, new Function1() { // from class: es.p2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21759p1(rendering, component, (InterfaceC10529x5) obj);
            }
        }).m39126a(componentNameMapping != null ? componentNameMapping.getDismissButton() : null, new Function1() { // from class: es.q2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4530h4.m21761q1(this.f18556a, (InterfaceC10529x5) obj);
            }
        }).m39127b();
        C9774j c9774jM22214e = this.nestedUiBottomSheetController.m22214e();
        if (c9774jM22214e == null || (viewBindings = c9774jM22214e.getViewBindings()) == null || (mapM39141a = viewBindings.m39141a()) == null) {
            return;
        }
        for (Map.Entry<String, ComponentView> entry : mapM39141a.entrySet()) {
            m21781H0(rendering, entry.getValue().m39122c(), entry.getValue().m39123d(), componentParams, errors, viewEnvironment, this.componentNameToConfig);
        }
        for (Pair<String, Function1<InterfaceC10529x5, Unit>> pair : listM39127b) {
            String strM30000c = pair.m30000c();
            final Function1<InterfaceC10529x5, Unit> function1M30001d = pair.m30001d();
            final ComponentView componentView = mapM39141a.get(strM30000c);
            if (componentView != null) {
                componentView.m39123d().setOnClickListener(new View.OnClickListener() { // from class: es.r2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C4530h4.m21763r1(function1M30001d, componentView, view);
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p0 */
    public final void m21791p0(Map<String, ? extends Object> initialComponentValues, Map<String, ComponentParam> outMap, List<ComponentView> componentViews) {
        File fileM43963a;
        byte[] bArrM31869g;
        File fileM43963a2;
        byte[] bArrM31869g2;
        File fileM43963a3;
        byte[] bArrM31869g3;
        Map<String, String> mapM52570g;
        Boolean value;
        for (ComponentView componentView : componentViews) {
            InterfaceC10529x5 component = componentView.getComponent();
            componentView.getView();
            linkedHashMap = null;
            LinkedHashMap linkedHashMap = null;
            strEncodeToString = null;
            strEncodeToString = null;
            String strEncodeToString = null;
            InterfaceC10412h0 interfaceC10412h0 = component instanceof InterfaceC10412h0 ? (InterfaceC10412h0) component : null;
            JsonLogicBoolean hidden = interfaceC10412h0 != null ? interfaceC10412h0.getHidden() : null;
            if (!((hidden == null || (value = hidden.getValue(initialComponentValues, initialComponentValues.get(component.getName()), m21789i0())) == null) ? false : value.booleanValue())) {
                if (component instanceof InputTextComponent) {
                    InputTextComponent inputTextComponent = (InputTextComponent) component;
                    outMap.put(inputTextComponent.getName(), m21778E0(inputTextComponent.getTextController().mo36194b()));
                } else if (component instanceof InputTextAreaComponent) {
                    InputTextAreaComponent inputTextAreaComponent = (InputTextAreaComponent) component;
                    outMap.put(inputTextAreaComponent.getName(), m21778E0(inputTextAreaComponent.getTextController().mo36194b()));
                } else if (component instanceof InputPhoneNumberComponent) {
                    InputPhoneNumberComponent inputPhoneNumberComponent = (InputPhoneNumberComponent) component;
                    String strM43697h = C11098f.f41140a.m43697h((Option) CollectionsKt.m30033d0(inputPhoneNumberComponent.getCountryCodeOptionsController().m43739b()));
                    outMap.put(inputPhoneNumberComponent.getName(), m21778E0(strM43697h + " " + inputPhoneNumberComponent.getTextController().mo36194b()));
                } else if (component instanceof InputConfirmationCodeComponent) {
                    InputConfirmationCodeComponent inputConfirmationCodeComponent = (InputConfirmationCodeComponent) component;
                    outMap.put(inputConfirmationCodeComponent.getName(), m21778E0(inputConfirmationCodeComponent.getTextController().mo36194b()));
                } else if (component instanceof InputDateComponent) {
                    InputDateComponent inputDateComponent = (InputDateComponent) component;
                    outMap.put(inputDateComponent.getName(), m21778E0(inputDateComponent.getDateController().m43708f()));
                } else if (component instanceof InputInternationalDbComponent) {
                    InputInternationalDbComponent c3385b = (InputInternationalDbComponent) component;
                    outMap.put(c3385b.getName(), new ComponentParam.C3421i(c3385b.getSelectedCountry(), c3385b.getSelectedIdType(), c3385b.getIdValue()));
                } else if (component instanceof InputMaskedTextComponent) {
                    InputMaskedTextComponent inputMaskedTextComponent = (InputMaskedTextComponent) component;
                    outMap.put(inputMaskedTextComponent.getName(), m21778E0(inputMaskedTextComponent.getTextController().mo36194b()));
                } else if (component instanceof InputSelectComponent) {
                    InputSelectComponent c3388e = (InputSelectComponent) component;
                    if (!c3388e.mo17973l().isEmpty()) {
                        outMap.put(c3388e.getName(), m21778E0(((Option) CollectionsKt.m30033d0(c3388e.mo17973l())).getValue()));
                    }
                } else if (component instanceof InputMultiSelectComponent) {
                    InputMultiSelectComponent c3387d = (InputMultiSelectComponent) component;
                    if (!c3387d.mo17973l().isEmpty()) {
                        String name = c3387d.getName();
                        List<Option> listMo17973l = c3387d.mo17973l();
                        ArrayList arrayList = new ArrayList(C7222q.m30228u(listMo17973l, 10));
                        Iterator<T> it = listMo17973l.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((Option) it.next()).getValue());
                        }
                        outMap.put(name, m21779F0(arrayList));
                    }
                } else if (component instanceof InputAddressComponent) {
                    InputAddressComponent inputAddressComponent = (InputAddressComponent) component;
                    outMap.put(inputAddressComponent.getName(), new ComponentParam.C3413a(inputAddressComponent.getTextControllerForAddressStreet1().mo36194b(), inputAddressComponent.getTextControllerForAddressStreet2().mo36194b(), inputAddressComponent.getTextControllerForAddressCity().mo36194b(), inputAddressComponent.getTextControllerForAddressSubdivision().mo36194b(), inputAddressComponent.getTextControllerForAddressPostalCode().mo36194b()));
                } else if (component instanceof InterfaceC10536y5) {
                    List<InterfaceC10529x5> children = ((InterfaceC10536y5) component).getChildren();
                    ArrayList arrayList2 = new ArrayList();
                    for (InterfaceC10529x5 interfaceC10529x5 : children) {
                        View view = this.componentNameToView.get(interfaceC10529x5.getName());
                        ComponentView componentView2 = view == null ? null : new ComponentView(interfaceC10529x5, view);
                        if (componentView2 != null) {
                            arrayList2.add(componentView2);
                        }
                    }
                    m21791p0(initialComponentValues, outMap, arrayList2);
                } else if (component instanceof InputCheckboxComponent) {
                    InputCheckboxComponent inputCheckboxComponent = (InputCheckboxComponent) component;
                    outMap.put(inputCheckboxComponent.getName(), new ComponentParam.C3414b(inputCheckboxComponent.getTwoStateViewController().m43748b()));
                } else if (component instanceof InputCheckboxGroupComponent) {
                    InputCheckboxGroupComponent inputCheckboxGroupComponent = (InputCheckboxGroupComponent) component;
                    outMap.put(inputCheckboxGroupComponent.getName(), m21779F0(CollectionsKt.m30014M0(inputCheckboxGroupComponent.m17905k())));
                } else if (component instanceof InputRadioGroupComponent) {
                    InputRadioGroupComponent inputRadioGroupComponent = (InputRadioGroupComponent) component;
                    outMap.put(inputRadioGroupComponent.getName(), new ComponentParam.C3416d(inputRadioGroupComponent.getTextController().mo36194b()));
                } else if (component instanceof InputNumberComponent) {
                    InputNumberComponent inputNumberComponent = (InputNumberComponent) component;
                    Number numberM43734b = inputNumberComponent.getNumberController().m43734b();
                    if (numberM43734b != null) {
                        outMap.put(inputNumberComponent.getName(), m21777D0(numberM43734b));
                    }
                } else if (component instanceof InputCurrencyComponent) {
                    InputCurrencyComponent inputCurrencyComponent = (InputCurrencyComponent) component;
                    Number numberM43734b2 = inputCurrencyComponent.getNumberController().m43734b();
                    if (numberM43734b2 != null) {
                        outMap.put(inputCurrencyComponent.getName(), m21777D0(numberM43734b2));
                    }
                } else if (component instanceof ESignatureComponent) {
                    ESignatureComponent eSignatureComponent = (ESignatureComponent) component;
                    Bitmap bitmapM43683b = eSignatureComponent.getBitmapController().m43683b();
                    outMap.put(eSignatureComponent.getName(), new ComponentParam.C3418f(bitmapM43683b != null ? C11100h.m43718g(bitmapM43683b) : null));
                } else if (component instanceof GovernmentIdNfcScanComponent) {
                    GovernmentIdNfcScanComponent governmentIdNfcScanComponent = (GovernmentIdNfcScanComponent) component;
                    GovernmentIdNfcData governmentIdNfcDataM43728b = governmentIdNfcScanComponent.getNfcDataController().m43728b();
                    if (governmentIdNfcDataM43728b != null) {
                        Uri dg1Uri = governmentIdNfcDataM43728b.getDg1Uri();
                        String strEncodeToString2 = (dg1Uri == null || (fileM43963a3 = C11169c.m43963a(dg1Uri)) == null || (bArrM31869g3 = C7719i.m31869g(fileM43963a3)) == null) ? null : Base64.encodeToString(bArrM31869g3, 0);
                        Uri dg2Uri = governmentIdNfcDataM43728b.getDg2Uri();
                        String strEncodeToString3 = (dg2Uri == null || (fileM43963a2 = C11169c.m43963a(dg2Uri)) == null || (bArrM31869g2 = C7719i.m31869g(fileM43963a2)) == null) ? null : Base64.encodeToString(bArrM31869g2, 0);
                        Uri sodUri = governmentIdNfcDataM43728b.getSodUri();
                        if (sodUri != null && (fileM43963a = C11169c.m43963a(sodUri)) != null && (bArrM31869g = C7719i.m31869g(fileM43963a)) != null) {
                            strEncodeToString = Base64.encodeToString(bArrM31869g, 0);
                        }
                        outMap.put(governmentIdNfcScanComponent.getName(), new ComponentParam.C3420h(strEncodeToString2, strEncodeToString3, strEncodeToString, governmentIdNfcDataM43728b.getChipAuthenticationStatus()));
                    }
                } else if (component instanceof JpMyNumberNfcScanComponent) {
                    JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent = (JpMyNumberNfcScanComponent) component;
                    AbstractC13900o abstractC13900oM43731b = jpMyNumberNfcScanComponent.getScanResultController().m43731b();
                    if (abstractC13900oM43731b != null && (mapM52570g = abstractC13900oM43731b.m52570g()) != null) {
                        linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : mapM52570g.entrySet()) {
                            if ((entry.getValue().length() > 0) != false) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                    if (!(linkedHashMap == null || linkedHashMap.isEmpty())) {
                        outMap.put(jpMyNumberNfcScanComponent.getName(), new ComponentParam.C3422j(linkedHashMap));
                    }
                } else if (component instanceof MdocComponent) {
                    MdocComponent c3389f = (MdocComponent) component;
                    String strMo36194b = c3389f.getMdocDataController().mo36194b();
                    if (!StringsKt.m30512p0(strMo36194b)) {
                        outMap.put(c3389f.getName(), m21778E0(strMo36194b));
                    }
                } else if (component instanceof InputFileUploadComponent) {
                    InputFileUploadComponent inputFileUploadComponent = (InputFileUploadComponent) component;
                    String name2 = inputFileUploadComponent.getName();
                    List<SelectedFile> listM17941k = inputFileUploadComponent.m17941k();
                    ArrayList arrayList3 = new ArrayList(C7222q.m30228u(listM17941k, 10));
                    Iterator<T> it2 = listM17941k.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((SelectedFile) it2.next()).getUri());
                    }
                    outMap.put(name2, new ComponentParam.C3419g(arrayList3, inputFileUploadComponent.getHasPrefill()));
                } else if (!(component instanceof ActionButtonComponent) && !(component instanceof CancelButtonComponent) && !(component instanceof CombinedStepButtonComponent) && !(component instanceof CompleteButtonComponent) && !(component instanceof LinkButtonComponent) && !(component instanceof SubmitButtonComponent) && !(component instanceof ImagePreviewComponent) && !(component instanceof LocalImageComponent) && !(component instanceof PrivacyPolicyComponent) && !(component instanceof QRCodeComponent) && !(component instanceof RemoteImageComponent) && !(component instanceof SpacerComponent) && !(component instanceof TextComponent) && !(component instanceof TitleComponent) && !(component instanceof BrandingComponent) && !(component instanceof CreatePersonaSheetComponent) && !(component instanceof C10388d6) && !(component instanceof InterfaceC10405g0) && !(component instanceof PhoneNumberSnaComponent)) {
                    throw new C13944l();
                }
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m21792q0(C4620s6.d.a rendering) {
        List<InterfaceC10529x5> listM22176f = rendering.m22176f();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC10529x5 interfaceC10529x5 : listM22176f) {
            View view = this.componentNameToView.get(interfaceC10529x5.getName());
            ComponentView componentView = view == null ? null : new ComponentView(interfaceC10529x5, view);
            if (componentView != null) {
                arrayList.add(componentView);
            }
        }
        m21786f0(rendering.m22176f(), m21780G0(m21788h0(arrayList)), rendering.getIsLoading());
    }

    /* JADX INFO: renamed from: r0 */
    public final void m21793r0(C4620s6.d.a rendering, final ClickableStackComponent component, final ConstraintLayout view) {
        view.setOnClickListener(new View.OnClickListener() { // from class: es.v3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C4530h4.m21765s0(component, this, view, view2);
            }
        });
        if (component.getIsActive()) {
            C13391r.m51063a(view, component.getStyles());
        } else if (rendering.getIsLoading()) {
            C13391r.m51066d(view, component.getStyles());
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m21794t0(C4620s6.d.a rendering, ViewEnvironment viewEnvironment, Map<String, ? extends Object> componentParams, Map<String, C4520g2> errors) {
        Object obj;
        List<InterfaceC10529x5> listM22176f = rendering.m22176f();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listM22176f) {
            if (obj2 instanceof InterfaceC10410g5) {
                arrayList.add(obj2);
            }
        }
        InterfaceC10410g5 interfaceC10410g5M22213d = this.nestedUiBottomSheetController.getCurrentSheetComponent();
        int i10 = 0;
        if (interfaceC10410g5M22213d != null) {
            int size = arrayList.size();
            int i11 = 0;
            do {
                if (i11 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i11);
                    i11++;
                }
            } while (!Intrinsics.m30301c(((InterfaceC10410g5) obj).getName(), interfaceC10410g5M22213d.getName()));
            InterfaceC10410g5 interfaceC10410g5 = (InterfaceC10410g5) obj;
            if (interfaceC10410g5 != null && !interfaceC10410g5.getShowing()) {
                this.nestedUiBottomSheetController.m22215f();
            }
        }
        if (this.nestedUiBottomSheetController.getCurrentSheetComponent() == null) {
            int size2 = arrayList.size();
            while (i10 < size2) {
                Object obj3 = arrayList.get(i10);
                i10++;
                InterfaceC10410g5 interfaceC10410g6 = (InterfaceC10410g5) obj3;
                if (!interfaceC10410g6.getShown()) {
                    interfaceC10410g6.mo18016s2(true);
                    this.nestedUiBottomSheetController.m22216g(interfaceC10410g6, viewEnvironment);
                    break;
                }
            }
        }
        InterfaceC10410g5 interfaceC10410g5M22213d2 = this.nestedUiBottomSheetController.getCurrentSheetComponent();
        if (interfaceC10410g5M22213d2 != null) {
            m21790o1(rendering, viewEnvironment, interfaceC10410g5M22213d2, componentParams, errors);
        }
    }

    /* JADX INFO: renamed from: u0 */
    public final void m21795u0(C9774j result, int firstBelowTheFoldChildIndex, FooterComponent footerComponent) {
        this.binding.f21297d.setVisibility(0);
        this.binding.f21299f.setVisibility(0);
        View footerView = result.getFooterView();
        Drawable background = footerView != null ? footerView.getBackground() : null;
        ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
        int color = colorDrawable != null ? colorDrawable.getColor() : 0;
        Drawable background2 = this.binding.f21301h.getBackground();
        LayerDrawable layerDrawable = background2 instanceof LayerDrawable ? (LayerDrawable) background2 : null;
        Drawable drawableFindDrawableByLayerId = layerDrawable != null ? layerDrawable.findDrawableByLayerId(C4647w1.f18763k) : null;
        GradientDrawable gradientDrawable = drawableFindDrawableByLayerId instanceof GradientDrawable ? (GradientDrawable) drawableFindDrawableByLayerId : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(color);
        }
        this.binding.f21298e.addView(result.getFooterView());
        InterfaceC10529x5 interfaceC10529x5 = (InterfaceC10529x5) CollectionsKt.m30035f0(footerComponent.getChildren(), firstBelowTheFoldChildIndex);
        final View view = this.componentNameToView.get(interfaceC10529x5 != null ? interfaceC10529x5.getName() : null);
        final BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(this.binding.f21301h);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        this.binding.f21303j.setVerticalFadingEdgeEnabled(false);
        if (view != null) {
            this.binding.f21300g.setVisibility(0);
            this.binding.f21298e.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: es.o3
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                    C4530h4.m21769v0(this.f18520a, view, bottomSheetBehaviorM12472q0, view2, i10, i11, i12, i13, i14, i15, i16, i17);
                }
            });
        } else {
            this.binding.f21300g.setVisibility(4);
            this.binding.f21298e.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: es.p3
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                    C4530h4.m21771w0(this.f18541a, bottomSheetBehaviorM12472q0, view2, i10, i11, i12, i13, i14, i15, i16, i17);
                }
            });
        }
        bottomSheetBehaviorM12472q0.m12504c0(new b(bottomSheetBehaviorM12472q0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p313nn.InterfaceC8801k
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public void mo21782a(@NotNull final C4620s6.d.a rendering, @NotNull ViewEnvironment viewEnvironment) {
        int iM49557d;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        Context context = this.binding.getRoot().getContext();
        List<InterfaceC10529x5> listM22176f = rendering.m22176f();
        final ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM22176f.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC10529x5 interfaceC10529x5 = (InterfaceC10529x5) it.next();
            View view = this.componentNameToView.get(interfaceC10529x5.getName());
            Object componentView = view != null ? new ComponentView(interfaceC10529x5, view) : null;
            if (componentView != null) {
                arrayList.add(componentView);
            }
        }
        Map<String, ComponentParam> mapM21788h0 = m21788h0(arrayList);
        Map<String, Object> mapM21780G0 = m21780G0(mapM21788h0);
        List<C4520g2> listM22175e = rendering.m22175e();
        LinkedHashMap linkedHashMap = new LinkedHashMap(C7285d.m30408c(C7209j0.m30112f(C7222q.m30228u(listM22175e, 10)), 16));
        for (Object obj : listM22175e) {
            linkedHashMap.put(((C4520g2) obj).getName(), obj);
        }
        Integer numM22173c = rendering.m22173c();
        if (numM22173c == null || numM22173c.intValue() == 0) {
            Intrinsics.checkNotNull(context);
            iM49557d = C12957z.m49557d(context, R.attr.colorBackground, null, false, 6, null);
        } else {
            iM49557d = numM22173c.intValue();
        }
        Intrinsics.checkNotNull(context);
        C6915c.m29019b(viewEnvironment, context, iM49557d);
        this.launchNfcScan = rendering.m22182l();
        this.launchJpMyNumberNfcScan = rendering.m22181k();
        int size = arrayList.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ComponentView componentView2 = (ComponentView) arrayList.get(i10);
            m21781H0(rendering, componentView2.getComponent(), componentView2.getView(), mapM21780G0, linkedHashMap, viewEnvironment, this.componentNameToConfig);
        }
        C6663a c6663aM22185o = rendering.getNavigationState();
        Pi2NavigationBar navigationBar = this.binding.f21302i;
        Intrinsics.checkNotNullExpressionValue(navigationBar, "navigationBar");
        CoordinatorLayout coordinatorLayoutM24805b = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM24805b, "getRoot(...)");
        String str = this.navBarTitle;
        StepStyles.UiStepStyle uiStepStyleM22169A = rendering.getStyles();
        Rect rectM43719h = uiStepStyleM22169A != null ? C11100h.m43719h(uiStepStyleM22169A) : null;
        StepStyles.UiStepStyle uiStepStyleM22169A2 = rendering.getStyles();
        C12960c.m49564d(c6663aM22185o, new Function0() { // from class: es.f4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4530h4.m21774y0(this.f18275a, rendering);
            }
        }, new Function0() { // from class: es.l2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4530h4.m21776z0(rendering);
            }
        }, new Function0() { // from class: es.m2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4530h4.m21676A0(rendering, this);
            }
        }, navigationBar, coordinatorLayoutM24805b, rectM43719h, str, uiStepStyleM22169A2 != null ? uiStepStyleM22169A2.getNavBarTitleStyleValue() : null);
        CoordinatorLayout coordinatorLayoutM24805b2 = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(coordinatorLayoutM24805b2, "getRoot(...)");
        C12929g0.m49507b(coordinatorLayoutM24805b2, rendering.getError(), rendering.m22191u(), null, 0, 0, 56, null);
        this.onComplete = rendering.m22189s();
        this.onCancel = rendering.m22187q();
        this.onClick = new Function2() { // from class: es.n2
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return C4530h4.m21678B0(rendering, this, arrayList, (InterfaceC10529x5) obj2, ((Boolean) obj3).booleanValue());
            }
        };
        this.onVerifyPersonaClick = new Function1() { // from class: es.o2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C4530h4.m21680C0(rendering, this, arrayList, (C10388d6) obj2);
            }
        };
        C4620s6.d.a.AutoSubmit c14071aM22172b = rendering.getAutoSubmit();
        if (c14071aM22172b != null) {
            if (c14071aM22172b.getIsReadyToSubmit()) {
                InterfaceC10381d interfaceC10381dM22197a = c14071aM22172b.getComponent();
                if ((interfaceC10381dM22197a instanceof ActionButtonComponent) || (interfaceC10381dM22197a instanceof SubmitButtonComponent)) {
                    Function2<? super InterfaceC10529x5, ? super Boolean, Unit> function2 = this.onClick;
                    View view2 = this.componentNameToView.get(((InterfaceC10418i) interfaceC10381dM22197a).getName());
                    if (view2 != null && view2.getVisibility() == 0) {
                        z10 = true;
                    }
                    function2.invoke(interfaceC10381dM22197a, Boolean.valueOf(z10));
                } else if (interfaceC10381dM22197a instanceof CancelButtonComponent) {
                    this.onCancel.invoke();
                } else if (interfaceC10381dM22197a instanceof CompleteButtonComponent) {
                    this.onComplete.invoke();
                } else if (interfaceC10381dM22197a instanceof PhoneNumberSnaComponent) {
                    PhoneNumberSnaComponent c10451m4 = (PhoneNumberSnaComponent) interfaceC10381dM22197a;
                    rendering.m22188r().invoke(interfaceC10381dM22197a, Boolean.FALSE, C7209j0.m30113g(new Pair(c10451m4.getName(), new ComponentParam.C3423k(c10451m4.getCode(), c10451m4.getErrorName(), c10451m4.getErrorMessage()))));
                }
            } else if (c14071aM22172b.getCountdownText() != null) {
                View view3 = this.componentNameToView.get(c14071aM22172b.getComponent().getName());
                if (view3 instanceof ButtonWithLoadingIndicator) {
                    ((ButtonWithLoadingIndicator) view3).setText(c14071aM22172b.getCountdownText());
                } else if (view3 instanceof MaterialButton) {
                    ((MaterialButton) view3).setText(c14071aM22172b.getCountdownText());
                }
            }
        }
        m21794t0(rendering, viewEnvironment, mapM21788h0, linkedHashMap);
        if (!rendering.getShouldLaunchHelpBottomSheet() || rendering.getHelpBottomSheetViewModel() == null) {
            return;
        }
        this.helpBottomSheetController.m42523x(rendering.getStyles(), rendering.getHelpBottomSheetViewModel(), rendering.m22192v(), rendering.m22180j(), rendering.m22183m());
    }
}
