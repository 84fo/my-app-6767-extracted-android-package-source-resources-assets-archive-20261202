package es;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import as.C0934d;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.GovernmentIdNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.JpMyNumberNfcScan;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.AttributeStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StyleElements;
import com.withpersona.sdk2.inquiry.p056ui.network.ComponentParam;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3390g;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.CreatePersonaSheetComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.GovernmentIdNfcScanComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.InputAddressComponent;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.JpMyNumberNfcScanComponent;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.model.UiStepButtonType;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import hr.EnumC6292a;
import hr.EnumC6296e;
import hr.InquirySessionConfig;
import ir.C6663a;
import ir.C6664b;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p083dr.AbstractC3894i;
import p083dr.C3888c;
import p113eq.AbstractC4459l;
import p113eq.C4463p;
import p113eq.EnumC4450c;
import p113eq.MrzKey;
import p113eq.PassportNfcStrings;
import p115ew.C4728h;
import p137fq.C5382n1;
import p137fq.C5415y1;
import p137fq.EnumC5381n0;
import p137fq.EnumC5397s1;
import p140fu.C5447c;
import p226jq.C6910g;
import p253kq.C7334c;
import p277ln.AbstractC7629k;
import p277ln.AbstractC7636r;
import p277ln.C7641w;
import p277ln.C7644z;
import p277ln.InterfaceC7626h;
import p277ln.Snapshot;
import p313nn.C8809r;
import p369pu.InterfaceC10125n;
import p397qr.C10388d6;
import p397qr.C10481r;
import p397qr.InterfaceC10381d;
import p397qr.InterfaceC10405g0;
import p397qr.InterfaceC10418i;
import p397qr.InterfaceC10505u2;
import p397qr.InterfaceC10529x5;
import p397qr.InterfaceC10536y5;
import p429rr.HelpBottomSheetViewModel;
import p571xq.C12928g;
import p630zp.AbstractC13894i;
import p630zp.C13902q;
import p630zp.C13905t;
import p630zp.C13906u;
import p630zp.JpMyNumberNfcStrings;
import p630zp.JpMyNumberNfcValidOperation;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;
import sr.C11100h;
import sr.C11103k;
import sr.GovernmentIdNfcData;
import to.C11430e;
import to.C11445t;

/* JADX INFO: renamed from: es.s6 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 p2\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001:\u0004TVXZBi\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ1\u0010%\u001a\u00020$*\u00180 R\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040!2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0003H\u0002¢\u0006\u0004\b(\u0010)JK\u0010.\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\"\u0010+\u001a\u001e0*R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/JC\u00100\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\"\u0010+\u001a\u001e0*R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b0\u00101J-\u00106\u001a\u00020$*\b\u0012\u0004\u0012\u000203022\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020$04H\u0002¢\u0006\u0004\b6\u00107J'\u0010;\u001a\u00020$2\u0006\u00108\u001a\u0002032\u0006\u0010:\u001a\u0002092\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b;\u0010<JC\u0010?\u001a\u00020$2\u0006\u0010>\u001a\u00020=2\u0006\u0010#\u001a\u00020\"2\"\u0010+\u001a\u001e0*R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\b?\u0010@JC\u0010B\u001a\u00020$2\u0006\u0010>\u001a\u00020A2\u0006\u0010#\u001a\u00020\"2\"\u0010+\u001a\u001e0*R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u0002092\u0006\u0010>\u001a\u00020AH\u0002¢\u0006\u0004\bD\u0010EJK\u0010H\u001a\u00020$2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\"\u0010+\u001a\u001e0*R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00012\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ!\u0010M\u001a\u00020\u00032\u0006\u0010J\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010KH\u0016¢\u0006\u0004\bM\u0010NJC\u0010O\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00032\"\u0010+\u001a\u001e0*R\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001H\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020K2\u0006\u0010Q\u001a\u00020\u0003H\u0016¢\u0006\u0004\bR\u0010SR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010n¨\u0006q"}, m29992d2 = {"Les/s6;", "Lln/k;", "Les/s6$b;", "Les/i4;", "Les/s6$c;", BuildConfig.FLAVOR, "Landroid/content/Context;", "applicationContext", "Leq/p$a;", "nfcScanWorkerFactory", "Lzp/u$a;", "scanJpMyNumberNfcWorkerFactory", "Lkq/c;", "sandboxFlags", "Les/o1$a;", "createReusablePersonaWorkerFactory", "Les/x6$a;", "verifyReusablePersonaWorkerFactory", "Lir/b;", "navigationStateManager", "Lfq/n1;", "permissionRequestWorkflow", "Les/k1;", "componentWorkHelper", "Ldr/c;", "externalEventLogger", "Lto/e;", "featureFlagManager", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "<init>", "(Landroid/content/Context;Leq/p$a;Lzp/u$a;Lkq/c;Les/o1$a;Les/x6$a;Lir/b;Lfq/n1;Les/k1;Ldr/c;Lto/e;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "Lln/r$c;", "Lln/r;", "Les/i4$a;", "renderState", BuildConfig.FLAVOR, "D0", "(Lln/r$c;Les/i4$a;)V", "renderProps", "C0", "(Les/s6$b;Les/i4;)V", "Lln/k$a;", "context", "Les/i4$a$d;", "nfcScan", "n1", "(Les/s6$b;Les/i4$a;Lln/k$a;Les/i4$a$d;)V", "s0", "(Les/s6$b;Les/i4$a;Lln/k$a;)V", BuildConfig.FLAVOR, "Lqr/x5;", "Lkotlin/Function1;", "action", "E0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "tappedUiComponent", BuildConfig.FLAVOR, "isTappedComponentVisible", "C1", "(Lqr/x5;ZLes/i4$a;)V", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/GovernmentIdNfcScanComponent;", "component", "q0", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/GovernmentIdNfcScanComponent;Les/i4$a;Lln/k$a;)V", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;", "n0", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;Les/i4$a;Lln/k$a;)V", "B0", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;)Z", "Les/i4$a$c;", "jpMyNumberNfcScan", "v1", "(Les/s6$b;Les/i4$a;Lln/k$a;Les/i4$a$c;)V", "props", "Lln/i;", "snapshot", "A0", "(Les/s6$b;Lln/i;)Les/i4;", "G0", "(Les/s6$b;Les/i4;Lln/k$a;)Ljava/lang/Object;", "state", "E1", "(Les/i4;)Lln/i;", "a", "Landroid/content/Context;", "b", "Leq/p$a;", "c", "Lzp/u$a;", "d", "Lkq/c;", "e", "Les/o1$a;", "f", "Les/x6$a;", "g", "Lir/b;", "h", "Lfq/n1;", "i", "Les/k1;", "j", "Ldr/c;", "k", "Lto/e;", "l", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", BuildConfig.FLAVOR, "m", "Ljava/lang/String;", "lastLoggedPage", "n", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4620s6 extends AbstractC7629k<Input, AbstractC4538i4, c, Object> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4463p.a nfcScanWorkerFactory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C13906u.a scanJpMyNumberNfcWorkerFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C7334c sandboxFlags;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C4583o1.a createReusablePersonaWorkerFactory;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C4660x6.a verifyReusablePersonaWorkerFactory;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C5382n1 permissionRequestWorkflow;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C4551k1 componentWorkHelper;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String lastLoggedPage;

    /* JADX INFO: renamed from: es.s6$b, reason: from toString */
    @Metadata(m29991d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b*\b\u0087\b\u0018\u00002\u00020\u0001BÕ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0005\u0012\u0006\u0010\u001a\u001a\u00020\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0006\u0010\u001d\u001a\u00020\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020!¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020!HÖ\u0001¢\u0006\u0004\b,\u0010#J\u001a\u0010/\u001a\u00020\t2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010+R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u00102\u001a\u0004\b5\u0010+R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u00102\u001a\u0004\b;\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b1\u0010>R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b?\u0010=\u001a\u0004\b?\u0010>R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b@\u0010=\u001a\u0004\b@\u0010>R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bE\u00102\u001a\u0004\bF\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bG\u00102\u001a\u0004\bH\u0010+R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bI\u00102\u001a\u0004\bJ\u0010+R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bK\u00102\u001a\u0004\bK\u0010+R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bL\u00102\u001a\u0004\bI\u0010+R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u00102\u001a\u0004\bG\u0010+R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u00102\u001a\u0004\bE\u0010+R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b5\u0010M\u001a\u0004\bN\u0010OR\u001f\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bC\u00107\u001a\u0004\bP\u00109R\u0017\u0010\u001a\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bQ\u0010=\u001a\u0004\bR\u0010>R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bP\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\u001d\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b;\u0010=\u001a\u0004\bV\u0010>R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bT\u00102\u001a\u0004\bQ\u0010+¨\u0006W"}, m29992d2 = {"Les/s6$b;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "sessionToken", "inquiryId", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "components", "stepName", BuildConfig.FLAVOR, "backStepEnabled", "cancelButtonEnabled", "finalStep", "Lhr/g;", "inquirySessionConfig", "gpsPermissionsTitle", "gpsPermissionsRationale", "gpsPermissionsModalPositiveButton", "gpsPermissionsModalNegativeButton", "gpsFeatureTitle", "gpsFeatureRationale", "gpsFeatureModalPositiveButton", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "styles", "Les/g2;", "serverComponentErrors", "isSubmitting", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "transitionError", "isRestoringState", "navBarTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;ZZZLhr/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;Ljava/util/List;ZLcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;ZLjava/lang/String;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "A", "b", "p", "c", "Ljava/util/List;", "getComponents", "()Ljava/util/List;", "d", "t", "e", "Z", "()Z", "f", "g", "h", "Lhr/g;", "q", "()Lhr/g;", "i", "o", "j", "n", "k", "getGpsPermissionsModalPositiveButton", "l", "m", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "getStyles", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "s", "r", "w", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "u", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "v", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* data */ class Input implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Input> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String sessionToken;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String inquiryId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final List<UiComponentConfig> components;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String stepName;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean backStepEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean cancelButtonEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean finalStep;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final InquirySessionConfig inquirySessionConfig;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @Nullable
        public final String gpsPermissionsTitle;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        @Nullable
        public final String gpsPermissionsRationale;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        @Nullable
        public final String gpsPermissionsModalPositiveButton;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        @Nullable
        public final String gpsPermissionsModalNegativeButton;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        @Nullable
        public final String gpsFeatureTitle;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        @Nullable
        public final String gpsFeatureRationale;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        @Nullable
        public final String gpsFeatureModalPositiveButton;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        @Nullable
        public final StepStyles.UiStepStyle styles;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        @Nullable
        public final List<C4520g2> serverComponentErrors;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
        public final boolean isSubmitting;

        /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
        @Nullable
        public final InternalErrorInfo transitionError;

        /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
        public final boolean isRestoringState;

        /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
        @Nullable
        public final String navBarTitle;

        /* JADX INFO: renamed from: es.s6$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<Input> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Input createFromParcel(Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                ArrayList arrayList2 = null;
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i10 = parcel.readInt();
                    arrayList = new ArrayList(i10);
                    for (int i11 = 0; i11 != i10; i11++) {
                        arrayList.add(parcel.readParcelable(Input.class.getClassLoader()));
                    }
                }
                String string3 = parcel.readString();
                boolean z10 = true;
                boolean z11 = parcel.readInt() != 0;
                boolean z12 = parcel.readInt() != 0;
                if (parcel.readInt() == 0) {
                    z10 = false;
                }
                InquirySessionConfig inquirySessionConfig = (InquirySessionConfig) parcel.readParcelable(r5.getClassLoader());
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                StepStyles.UiStepStyle uiStepStyle = (StepStyles.UiStepStyle) parcel.readParcelable(Input.class.getClassLoader());
                if (parcel.readInt() != 0) {
                    int i12 = parcel.readInt();
                    ArrayList arrayList3 = new ArrayList(i12);
                    int i13 = 0;
                    while (i13 != i12) {
                        arrayList3.add(C4520g2.CREATOR.createFromParcel(parcel));
                        i13++;
                        i12 = i12;
                    }
                    arrayList2 = arrayList3;
                }
                return new Input(string, string2, arrayList, string3, z11, z12, z10, inquirySessionConfig, string4, string5, string6, string7, string8, string9, string10, uiStepStyle, arrayList2, parcel.readInt() != 0, (InternalErrorInfo) parcel.readParcelable(Input.class.getClassLoader()), parcel.readInt() != 0, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Input[] newArray(int i10) {
                return new Input[i10];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Input(@NotNull String sessionToken, @NotNull String inquiryId, @Nullable List<? extends UiComponentConfig> list, @NotNull String stepName, boolean z10, boolean z11, boolean z12, @NotNull InquirySessionConfig inquirySessionConfig, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable List<C4520g2> list2, boolean z13, @Nullable InternalErrorInfo internalErrorInfo, boolean z14, @Nullable String str8) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
            Intrinsics.checkNotNullParameter(stepName, "stepName");
            Intrinsics.checkNotNullParameter(inquirySessionConfig, "inquirySessionConfig");
            this.sessionToken = sessionToken;
            this.inquiryId = inquiryId;
            this.components = list;
            this.stepName = stepName;
            this.backStepEnabled = z10;
            this.cancelButtonEnabled = z11;
            this.finalStep = z12;
            this.inquirySessionConfig = inquirySessionConfig;
            this.gpsPermissionsTitle = str;
            this.gpsPermissionsRationale = str2;
            this.gpsPermissionsModalPositiveButton = str3;
            this.gpsPermissionsModalNegativeButton = str4;
            this.gpsFeatureTitle = str5;
            this.gpsFeatureRationale = str6;
            this.gpsFeatureModalPositiveButton = str7;
            this.styles = uiStepStyle;
            this.serverComponentErrors = list2;
            this.isSubmitting = z13;
            this.transitionError = internalErrorInfo;
            this.isRestoringState = z14;
            this.navBarTitle = str8;
        }

        @NotNull
        /* JADX INFO: renamed from: A, reason: from getter */
        public final String getSessionToken() {
            return this.sessionToken;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getBackStepEnabled() {
            return this.backStepEnabled;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Input)) {
                return false;
            }
            Input input = (Input) other;
            return Intrinsics.m30301c(this.sessionToken, input.sessionToken) && Intrinsics.m30301c(this.inquiryId, input.inquiryId) && Intrinsics.m30301c(this.components, input.components) && Intrinsics.m30301c(this.stepName, input.stepName) && this.backStepEnabled == input.backStepEnabled && this.cancelButtonEnabled == input.cancelButtonEnabled && this.finalStep == input.finalStep && Intrinsics.m30301c(this.inquirySessionConfig, input.inquirySessionConfig) && Intrinsics.m30301c(this.gpsPermissionsTitle, input.gpsPermissionsTitle) && Intrinsics.m30301c(this.gpsPermissionsRationale, input.gpsPermissionsRationale) && Intrinsics.m30301c(this.gpsPermissionsModalPositiveButton, input.gpsPermissionsModalPositiveButton) && Intrinsics.m30301c(this.gpsPermissionsModalNegativeButton, input.gpsPermissionsModalNegativeButton) && Intrinsics.m30301c(this.gpsFeatureTitle, input.gpsFeatureTitle) && Intrinsics.m30301c(this.gpsFeatureRationale, input.gpsFeatureRationale) && Intrinsics.m30301c(this.gpsFeatureModalPositiveButton, input.gpsFeatureModalPositiveButton) && Intrinsics.m30301c(this.styles, input.styles) && Intrinsics.m30301c(this.serverComponentErrors, input.serverComponentErrors) && this.isSubmitting == input.isSubmitting && Intrinsics.m30301c(this.transitionError, input.transitionError) && this.isRestoringState == input.isRestoringState && Intrinsics.m30301c(this.navBarTitle, input.navBarTitle);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getCancelButtonEnabled() {
            return this.cancelButtonEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getFinalStep() {
            return this.finalStep;
        }

        @Nullable
        public final List<UiComponentConfig> getComponents() {
            return this.components;
        }

        @Nullable
        public final StepStyles.UiStepStyle getStyles() {
            return this.styles;
        }

        public int hashCode() {
            int iHashCode = ((this.sessionToken.hashCode() * 31) + this.inquiryId.hashCode()) * 31;
            List<UiComponentConfig> list = this.components;
            int iHashCode2 = (((((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.stepName.hashCode()) * 31) + Boolean.hashCode(this.backStepEnabled)) * 31) + Boolean.hashCode(this.cancelButtonEnabled)) * 31) + Boolean.hashCode(this.finalStep)) * 31) + this.inquirySessionConfig.hashCode()) * 31;
            String str = this.gpsPermissionsTitle;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.gpsPermissionsRationale;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.gpsPermissionsModalPositiveButton;
            int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.gpsPermissionsModalNegativeButton;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.gpsFeatureTitle;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.gpsFeatureRationale;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.gpsFeatureModalPositiveButton;
            int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
            StepStyles.UiStepStyle uiStepStyle = this.styles;
            int iHashCode10 = (iHashCode9 + (uiStepStyle == null ? 0 : uiStepStyle.hashCode())) * 31;
            List<C4520g2> list2 = this.serverComponentErrors;
            int iHashCode11 = (((iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31) + Boolean.hashCode(this.isSubmitting)) * 31;
            InternalErrorInfo internalErrorInfo = this.transitionError;
            int iHashCode12 = (((iHashCode11 + (internalErrorInfo == null ? 0 : internalErrorInfo.hashCode())) * 31) + Boolean.hashCode(this.isRestoringState)) * 31;
            String str8 = this.navBarTitle;
            return iHashCode12 + (str8 != null ? str8.hashCode() : 0);
        }

        @Nullable
        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getGpsFeatureModalPositiveButton() {
            return this.gpsFeatureModalPositiveButton;
        }

        @Nullable
        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getGpsFeatureRationale() {
            return this.gpsFeatureRationale;
        }

        @Nullable
        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getGpsFeatureTitle() {
            return this.gpsFeatureTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getGpsPermissionsModalNegativeButton() {
            return this.gpsPermissionsModalNegativeButton;
        }

        @Nullable
        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getGpsPermissionsRationale() {
            return this.gpsPermissionsRationale;
        }

        @Nullable
        /* JADX INFO: renamed from: o, reason: from getter */
        public final String getGpsPermissionsTitle() {
            return this.gpsPermissionsTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: p, reason: from getter */
        public final String getInquiryId() {
            return this.inquiryId;
        }

        @NotNull
        /* JADX INFO: renamed from: q, reason: from getter */
        public final InquirySessionConfig getInquirySessionConfig() {
            return this.inquirySessionConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: r, reason: from getter */
        public final String getNavBarTitle() {
            return this.navBarTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: s */
        public final List<C4520g2> m22156s() {
            return this.serverComponentErrors;
        }

        @NotNull
        /* JADX INFO: renamed from: t, reason: from getter */
        public final String getStepName() {
            return this.stepName;
        }

        @NotNull
        public String toString() {
            return "Input(sessionToken=" + this.sessionToken + ", inquiryId=" + this.inquiryId + ", components=" + this.components + ", stepName=" + this.stepName + ", backStepEnabled=" + this.backStepEnabled + ", cancelButtonEnabled=" + this.cancelButtonEnabled + ", finalStep=" + this.finalStep + ", inquirySessionConfig=" + this.inquirySessionConfig + ", gpsPermissionsTitle=" + this.gpsPermissionsTitle + ", gpsPermissionsRationale=" + this.gpsPermissionsRationale + ", gpsPermissionsModalPositiveButton=" + this.gpsPermissionsModalPositiveButton + ", gpsPermissionsModalNegativeButton=" + this.gpsPermissionsModalNegativeButton + ", gpsFeatureTitle=" + this.gpsFeatureTitle + ", gpsFeatureRationale=" + this.gpsFeatureRationale + ", gpsFeatureModalPositiveButton=" + this.gpsFeatureModalPositiveButton + ", styles=" + this.styles + ", serverComponentErrors=" + this.serverComponentErrors + ", isSubmitting=" + this.isSubmitting + ", transitionError=" + this.transitionError + ", isRestoringState=" + this.isRestoringState + ", navBarTitle=" + this.navBarTitle + ")";
        }

        @Nullable
        /* JADX INFO: renamed from: u, reason: from getter */
        public final InternalErrorInfo getTransitionError() {
            return this.transitionError;
        }

        /* JADX INFO: renamed from: v, reason: from getter */
        public final boolean getIsRestoringState() {
            return this.isRestoringState;
        }

        /* JADX INFO: renamed from: w, reason: from getter */
        public final boolean getIsSubmitting() {
            return this.isSubmitting;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.sessionToken);
            dest.writeString(this.inquiryId);
            List<UiComponentConfig> list = this.components;
            if (list == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list.size());
                Iterator<UiComponentConfig> it = list.iterator();
                while (it.hasNext()) {
                    dest.writeParcelable(it.next(), flags);
                }
            }
            dest.writeString(this.stepName);
            dest.writeInt(this.backStepEnabled ? 1 : 0);
            dest.writeInt(this.cancelButtonEnabled ? 1 : 0);
            dest.writeInt(this.finalStep ? 1 : 0);
            dest.writeParcelable(this.inquirySessionConfig, flags);
            dest.writeString(this.gpsPermissionsTitle);
            dest.writeString(this.gpsPermissionsRationale);
            dest.writeString(this.gpsPermissionsModalPositiveButton);
            dest.writeString(this.gpsPermissionsModalNegativeButton);
            dest.writeString(this.gpsFeatureTitle);
            dest.writeString(this.gpsFeatureRationale);
            dest.writeString(this.gpsFeatureModalPositiveButton);
            dest.writeParcelable(this.styles, flags);
            List<C4520g2> list2 = this.serverComponentErrors;
            if (list2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(list2.size());
                Iterator<C4520g2> it2 = list2.iterator();
                while (it2.hasNext()) {
                    it2.next().writeToParcel(dest, flags);
                }
            }
            dest.writeInt(this.isSubmitting ? 1 : 0);
            dest.writeParcelable(this.transitionError, flags);
            dest.writeInt(this.isRestoringState ? 1 : 0);
            dest.writeString(this.navBarTitle);
        }
    }

    /* JADX INFO: renamed from: es.s6$c */
    @Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, m29992d2 = {"Les/s6$c;", BuildConfig.FLAVOR, "b", "f", "e", "d", "c", "a", "Les/s6$c$a;", "Les/s6$c$b;", "Les/s6$c$c;", "Les/s6$c$d;", "Les/s6$c$e;", "Les/s6$c$f;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface c {

        /* JADX INFO: renamed from: es.s6$c$a */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Les/s6$c$a;", "Les/s6$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class a implements c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final a f18631a = new a();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return 1353460011;
            }

            @NotNull
            public String toString() {
                return "Back";
            }
        }

        /* JADX INFO: renamed from: es.s6$c$b */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Les/s6$c$b;", "Les/s6$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class b implements c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final b f18632a = new b();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return -650975523;
            }

            @NotNull
            public String toString() {
                return "Canceled";
            }
        }

        /* JADX INFO: renamed from: es.s6$c$c, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m29992d2 = {"Les/s6$c$c;", "Les/s6$c;", "<init>", "()V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class C14070c implements c {

            /* JADX INFO: renamed from: a */
            @NotNull
            public static final C14070c f18633a = new C14070c();

            public boolean equals(@Nullable Object other) {
                return this == other || (other instanceof C14070c);
            }

            public int hashCode() {
                return -584917881;
            }

            @NotNull
            public String toString() {
                return "Completed";
            }
        }

        /* JADX INFO: renamed from: es.s6$c$d */
        @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m29992d2 = {"Les/s6$c$d;", "Les/s6$c;", BuildConfig.FLAVOR, "message", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class d implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @Nullable
            public final String message;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @NotNull
            public final InternalErrorInfo cause;

            public d(@Nullable String str, @NotNull InternalErrorInfo cause) {
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.message = str;
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getCause() {
                return this.cause;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getMessage() {
                return this.message;
            }
        }

        /* JADX INFO: renamed from: es.s6$c$e, reason: from toString */
        @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Les/s6$c$e;", "Les/s6$c;", BuildConfig.FLAVOR, "canReuseWorkflow", "<init>", "(Z)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class FinishedWithTransition implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final boolean canReuseWorkflow;

            public FinishedWithTransition(boolean z10) {
                this.canReuseWorkflow = z10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final boolean getCanReuseWorkflow() {
                return this.canReuseWorkflow;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof FinishedWithTransition) && this.canReuseWorkflow == ((FinishedWithTransition) other).canReuseWorkflow;
            }

            public int hashCode() {
                return Boolean.hashCode(this.canReuseWorkflow);
            }

            @NotNull
            public String toString() {
                return "FinishedWithTransition(canReuseWorkflow=" + this.canReuseWorkflow + ")";
            }
        }

        /* JADX INFO: renamed from: es.s6$c$f, reason: from toString */
        @Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\f¨\u0006\u001d"}, m29992d2 = {"Les/s6$c$f;", "Les/s6$c;", "Lqr/x5;", "fromComponent", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", "componentParams", "fromStep", "<init>", "(Lqr/x5;Ljava/util/Map;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lqr/x5;", "b", "()Lqr/x5;", "Ljava/util/Map;", "()Ljava/util/Map;", "c", "Ljava/lang/String;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class FinishedWithoutTransition implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final InterfaceC10529x5 fromComponent;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            @NotNull
            public final Map<String, ComponentParam> componentParams;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            @NotNull
            public final String fromStep;

            /* JADX WARN: Multi-variable type inference failed */
            public FinishedWithoutTransition(@NotNull InterfaceC10529x5 fromComponent, @NotNull Map<String, ? extends ComponentParam> componentParams, @NotNull String fromStep) {
                Intrinsics.checkNotNullParameter(fromComponent, "fromComponent");
                Intrinsics.checkNotNullParameter(componentParams, "componentParams");
                Intrinsics.checkNotNullParameter(fromStep, "fromStep");
                this.fromComponent = fromComponent;
                this.componentParams = componentParams;
                this.fromStep = fromStep;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final Map<String, ComponentParam> m22166a() {
                return this.componentParams;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final InterfaceC10529x5 getFromComponent() {
                return this.fromComponent;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getFromStep() {
                return this.fromStep;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FinishedWithoutTransition)) {
                    return false;
                }
                FinishedWithoutTransition finishedWithoutTransition = (FinishedWithoutTransition) other;
                return Intrinsics.m30301c(this.fromComponent, finishedWithoutTransition.fromComponent) && Intrinsics.m30301c(this.componentParams, finishedWithoutTransition.componentParams) && Intrinsics.m30301c(this.fromStep, finishedWithoutTransition.fromStep);
            }

            public int hashCode() {
                return (((this.fromComponent.hashCode() * 31) + this.componentParams.hashCode()) * 31) + this.fromStep.hashCode();
            }

            @NotNull
            public String toString() {
                return "FinishedWithoutTransition(fromComponent=" + this.fromComponent + ", componentParams=" + this.componentParams + ", fromStep=" + this.fromStep + ")";
            }
        }
    }

    /* JADX INFO: renamed from: es.s6$d */
    @Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m29992d2 = {"Les/s6$d;", BuildConfig.FLAVOR, "<init>", "()V", "a", "Les/s6$d$a;", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class d {

        /* JADX INFO: renamed from: es.s6$d$a */
        @Metadata(m29991d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u00015B\u0099\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012*\u0010\u0012\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\u00110\r\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u0016\u0012\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00110\u0016\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013\u0012$\u0010\u001f\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\u00110\u001d\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\u001d\u0012\u0006\u0010%\u001a\u00020\u000e\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010(\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013\u0012\u0018\u0010+\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u001d\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020\u000e\u0012\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0004\b0\u00101J\u0017\u00105\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u000202¢\u0006\u0004\b5\u00106R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b5\u00107\u001a\u0004\b8\u00109R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u00109R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u00109R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b;\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b=\u0010A\u001a\u0004\bB\u0010CR;\u0010\u0012\u001a&\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\u00110\r8\u0006¢\u0006\f\n\u0004\b8\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0006¢\u0006\f\n\u0004\bK\u0010H\u001a\u0004\bL\u0010JR#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u00168\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00110\u00168\u0006¢\u0006\f\n\u0004\bQ\u0010N\u001a\u0004\bR\u0010PR\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bR\u0010H\u001a\u0004\bQ\u0010JR\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bO\u0010H\u001a\u0004\bS\u0010JR5\u0010\u001f\u001a \u0012\u0004\u0012\u00020\u001e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\u00110\u001d8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\bB\u0010W\u001a\u0004\b:\u0010XR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0006¢\u0006\f\n\u0004\b?\u0010H\u001a\u0004\bY\u0010JR)\u0010$\u001a\u0014\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00110\u001d8\u0006¢\u0006\f\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010VR\u0017\u0010%\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bL\u0010[\u001a\u0004\b\\\u0010]R\u0019\u0010'\u001a\u0004\u0018\u00010&8\u0006¢\u0006\f\n\u0004\bE\u0010^\u001a\u0004\b_\u0010`R\u0019\u0010(\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bI\u0010A\u001a\u0004\bG\u0010CR\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0006¢\u0006\f\n\u0004\ba\u0010H\u001a\u0004\bb\u0010JR)\u0010+\u001a\u0014\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u001d8\u0006¢\u0006\f\n\u0004\bb\u0010T\u001a\u0004\ba\u0010VR\u0019\u0010-\u001a\u0004\u0018\u00010,8\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\bM\u0010eR\u0017\u0010.\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\bf\u0010]R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00110\u00138\u0006¢\u0006\f\n\u0004\bU\u0010H\u001a\u0004\bc\u0010JR\u0013\u0010i\u001a\u0004\u0018\u00010g8F¢\u0006\u0006\u001a\u0004\b<\u0010hR\u0013\u0010j\u001a\u0004\u0018\u00010g8F¢\u0006\u0006\u001a\u0004\bK\u0010hR\u0013\u0010n\u001a\u0004\u0018\u00010k8F¢\u0006\u0006\u001a\u0004\bl\u0010m¨\u0006o"}, m29992d2 = {"Les/s6$d$a;", "Les/s6$d;", BuildConfig.FLAVOR, "Lqr/x5;", "components", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "componentConfigs", "Les/g2;", "componentErrors", "Lir/a;", "navigationState", BuildConfig.FLAVOR, "navBarTitle", "Lkotlin/Function3;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/ui/network/ComponentParam;", BuildConfig.FLAVOR, "onClick", "Lkotlin/Function0;", "onComplete", "onCancel", "Lkotlin/Function1;", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/GovernmentIdNfcScanComponent;", "launchNfcScan", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/JpMyNumberNfcScanComponent;", "launchJpMyNumberNfcScan", "launchActionFromHelpSheet", "launchSecondaryActionFromHelpSheet", "Lkotlin/Function2;", "Lqr/d6;", "onVerifyPersonaClick", "Les/s6$d$a$a;", "autoSubmit", "onBack", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/InputAddressComponent;", "onSuggestionSelected", "isLoading", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "styles", "error", "onErrorDismissed", "Lcom/withpersona/sdk2/inquiry/steps/ui/components/a;", "onCreateReusablePersonaClick", "Lrr/o;", "helpBottomSheetViewModel", "shouldLaunchHelpBottomSheet", "onHelpBottomSheetDismissed", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Lir/a;Ljava/lang/String;Lpu/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Les/s6$d$a$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ZLcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lrr/o;ZLkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "a", "(Landroid/content/Context;)Landroid/graphics/drawable/Drawable;", "Ljava/util/List;", "f", "()Ljava/util/List;", "b", "d", "c", "e", "Lir/a;", "o", "()Lir/a;", "Ljava/lang/String;", "n", "()Ljava/lang/String;", "Lpu/n;", "r", "()Lpu/n;", "g", "Lkotlin/jvm/functions/Function0;", "s", "()Lkotlin/jvm/functions/Function0;", "h", "q", "i", "Lkotlin/jvm/functions/Function1;", "l", "()Lkotlin/jvm/functions/Function1;", "j", "k", "m", "Lkotlin/jvm/functions/Function2;", "x", "()Lkotlin/jvm/functions/Function2;", "Les/s6$d$a$a;", "()Les/s6$d$a$a;", "p", "w", "Z", "B", "()Z", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "A", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "t", "u", "v", "Lrr/o;", "()Lrr/o;", "z", BuildConfig.FLAVOR, "()Ljava/lang/Integer;", "backgroundColor", "headerButtonColor", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$PositionType;", "y", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StyleElements$PositionType;", "pageLevelVerticalAlignment", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends d {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final List<InterfaceC10529x5> components;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @Nullable
            public final List<UiComponentConfig> componentConfigs;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @NotNull
            public final List<C4520g2> componentErrors;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final C6663a navigationState;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata */
            @Nullable
            public final String navBarTitle;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata */
            @NotNull
            public final InterfaceC10125n<InterfaceC10529x5, Boolean, Map<String, ? extends ComponentParam>, Unit> onClick;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onComplete;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onCancel;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final Function1<GovernmentIdNfcScanComponent, Unit> launchNfcScan;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final Function1<JpMyNumberNfcScanComponent, Unit> launchJpMyNumberNfcScan;

            /* JADX INFO: renamed from: k, reason: from kotlin metadata */
            @Nullable
            public final Function0<Unit> launchActionFromHelpSheet;

            /* JADX INFO: renamed from: l, reason: from kotlin metadata */
            @Nullable
            public final Function0<Unit> launchSecondaryActionFromHelpSheet;

            /* JADX INFO: renamed from: m, reason: from kotlin metadata */
            @NotNull
            public final Function2<C10388d6, Map<String, ? extends ComponentParam>, Unit> onVerifyPersonaClick;

            /* JADX INFO: renamed from: n, reason: from kotlin metadata */
            @Nullable
            public final AutoSubmit autoSubmit;

            /* JADX INFO: renamed from: o, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onBack;

            /* JADX INFO: renamed from: p, reason: from kotlin metadata */
            @NotNull
            public final Function2<InputAddressComponent, String, Unit> onSuggestionSelected;

            /* JADX INFO: renamed from: q, reason: from kotlin metadata */
            public final boolean isLoading;

            /* JADX INFO: renamed from: r, reason: from kotlin metadata */
            @Nullable
            public final StepStyles.UiStepStyle styles;

            /* JADX INFO: renamed from: s, reason: from kotlin metadata */
            @Nullable
            public final String error;

            /* JADX INFO: renamed from: t, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onErrorDismissed;

            /* JADX INFO: renamed from: u, reason: from kotlin metadata */
            @NotNull
            public final Function2<CreatePersonaSheetComponent, InterfaceC10529x5, Unit> onCreateReusablePersonaClick;

            /* JADX INFO: renamed from: v, reason: from kotlin metadata */
            @Nullable
            public final HelpBottomSheetViewModel helpBottomSheetViewModel;

            /* JADX INFO: renamed from: w, reason: from kotlin metadata */
            public final boolean shouldLaunchHelpBottomSheet;

            /* JADX INFO: renamed from: x, reason: from kotlin metadata */
            @NotNull
            public final Function0<Unit> onHelpBottomSheetDismissed;

            /* JADX INFO: renamed from: es.s6$d$a$a, reason: collision with other inner class name and from toString */
            @Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Les/s6$d$a$a;", BuildConfig.FLAVOR, "Lqr/d;", "component", BuildConfig.FLAVOR, "countdownText", BuildConfig.FLAVOR, "isReadyToSubmit", "<init>", "(Lqr/d;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lqr/d;", "()Lqr/d;", "b", "Ljava/lang/String;", "c", "Z", "()Z", "ui_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final /* data */ class AutoSubmit {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
                @NotNull
                public final InterfaceC10381d component;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
                @Nullable
                public final String countdownText;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
                public final boolean isReadyToSubmit;

                public AutoSubmit(@NotNull InterfaceC10381d component, @Nullable String str, boolean z10) {
                    Intrinsics.checkNotNullParameter(component, "component");
                    this.component = component;
                    this.countdownText = str;
                    this.isReadyToSubmit = z10;
                }

                @NotNull
                /* JADX INFO: renamed from: a, reason: from getter */
                public final InterfaceC10381d getComponent() {
                    return this.component;
                }

                @Nullable
                /* JADX INFO: renamed from: b, reason: from getter */
                public final String getCountdownText() {
                    return this.countdownText;
                }

                /* JADX INFO: renamed from: c, reason: from getter */
                public final boolean getIsReadyToSubmit() {
                    return this.isReadyToSubmit;
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof AutoSubmit)) {
                        return false;
                    }
                    AutoSubmit autoSubmit = (AutoSubmit) other;
                    return Intrinsics.m30301c(this.component, autoSubmit.component) && Intrinsics.m30301c(this.countdownText, autoSubmit.countdownText) && this.isReadyToSubmit == autoSubmit.isReadyToSubmit;
                }

                public int hashCode() {
                    int iHashCode = this.component.hashCode() * 31;
                    String str = this.countdownText;
                    return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isReadyToSubmit);
                }

                @NotNull
                public String toString() {
                    return "AutoSubmit(component=" + this.component + ", countdownText=" + this.countdownText + ", isReadyToSubmit=" + this.isReadyToSubmit + ")";
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(@NotNull List<? extends InterfaceC10529x5> components, @Nullable List<? extends UiComponentConfig> list, @NotNull List<C4520g2> componentErrors, @NotNull C6663a navigationState, @Nullable String str, @NotNull InterfaceC10125n<? super InterfaceC10529x5, ? super Boolean, ? super Map<String, ? extends ComponentParam>, Unit> onClick, @NotNull Function0<Unit> onComplete, @NotNull Function0<Unit> onCancel, @NotNull Function1<? super GovernmentIdNfcScanComponent, Unit> launchNfcScan, @NotNull Function1<? super JpMyNumberNfcScanComponent, Unit> launchJpMyNumberNfcScan, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function1, @NotNull Function2<? super C10388d6, ? super Map<String, ? extends ComponentParam>, Unit> onVerifyPersonaClick, @Nullable AutoSubmit autoSubmit, @NotNull Function0<Unit> onBack, @NotNull Function2<? super InputAddressComponent, ? super String, Unit> onSuggestionSelected, boolean z10, @Nullable StepStyles.UiStepStyle uiStepStyle, @Nullable String str2, @NotNull Function0<Unit> onErrorDismissed, @NotNull Function2<? super CreatePersonaSheetComponent, ? super InterfaceC10529x5, Unit> onCreateReusablePersonaClick, @Nullable HelpBottomSheetViewModel helpBottomSheetViewModel, boolean z11, @NotNull Function0<Unit> onHelpBottomSheetDismissed) {
                super(null);
                Intrinsics.checkNotNullParameter(components, "components");
                Intrinsics.checkNotNullParameter(componentErrors, "componentErrors");
                Intrinsics.checkNotNullParameter(navigationState, "navigationState");
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                Intrinsics.checkNotNullParameter(onComplete, "onComplete");
                Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                Intrinsics.checkNotNullParameter(launchNfcScan, "launchNfcScan");
                Intrinsics.checkNotNullParameter(launchJpMyNumberNfcScan, "launchJpMyNumberNfcScan");
                Intrinsics.checkNotNullParameter(onVerifyPersonaClick, "onVerifyPersonaClick");
                Intrinsics.checkNotNullParameter(onBack, "onBack");
                Intrinsics.checkNotNullParameter(onSuggestionSelected, "onSuggestionSelected");
                Intrinsics.checkNotNullParameter(onErrorDismissed, "onErrorDismissed");
                Intrinsics.checkNotNullParameter(onCreateReusablePersonaClick, "onCreateReusablePersonaClick");
                Intrinsics.checkNotNullParameter(onHelpBottomSheetDismissed, "onHelpBottomSheetDismissed");
                this.components = components;
                this.componentConfigs = list;
                this.componentErrors = componentErrors;
                this.navigationState = navigationState;
                this.navBarTitle = str;
                this.onClick = onClick;
                this.onComplete = onComplete;
                this.onCancel = onCancel;
                this.launchNfcScan = launchNfcScan;
                this.launchJpMyNumberNfcScan = launchJpMyNumberNfcScan;
                this.launchActionFromHelpSheet = function0;
                this.launchSecondaryActionFromHelpSheet = function1;
                this.onVerifyPersonaClick = onVerifyPersonaClick;
                this.autoSubmit = autoSubmit;
                this.onBack = onBack;
                this.onSuggestionSelected = onSuggestionSelected;
                this.isLoading = z10;
                this.styles = uiStepStyle;
                this.error = str2;
                this.onErrorDismissed = onErrorDismissed;
                this.onCreateReusablePersonaClick = onCreateReusablePersonaClick;
                this.helpBottomSheetViewModel = helpBottomSheetViewModel;
                this.shouldLaunchHelpBottomSheet = z11;
                this.onHelpBottomSheetDismissed = onHelpBottomSheetDismissed;
            }

            @Nullable
            /* JADX INFO: renamed from: A, reason: from getter */
            public final StepStyles.UiStepStyle getStyles() {
                return this.styles;
            }

            /* JADX INFO: renamed from: B, reason: from getter */
            public final boolean getIsLoading() {
                return this.isLoading;
            }

            @Nullable
            /* JADX INFO: renamed from: a */
            public final Drawable m22171a(@NotNull Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                StepStyles.UiStepStyle uiStepStyle = this.styles;
                if (uiStepStyle != null) {
                    return C0934d.m5446a(uiStepStyle, context);
                }
                return null;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final AutoSubmit getAutoSubmit() {
                return this.autoSubmit;
            }

            @Nullable
            /* JADX INFO: renamed from: c */
            public final Integer m22173c() {
                StepStyles.UiStepStyle uiStepStyle = this.styles;
                if (uiStepStyle != null) {
                    return uiStepStyle.getBackgroundColorValue();
                }
                return null;
            }

            @Nullable
            /* JADX INFO: renamed from: d */
            public final List<UiComponentConfig> m22174d() {
                return this.componentConfigs;
            }

            @NotNull
            /* JADX INFO: renamed from: e */
            public final List<C4520g2> m22175e() {
                return this.componentErrors;
            }

            @NotNull
            /* JADX INFO: renamed from: f */
            public final List<InterfaceC10529x5> m22176f() {
                return this.components;
            }

            @Nullable
            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getError() {
                return this.error;
            }

            @Nullable
            /* JADX INFO: renamed from: h */
            public final Integer m22178h() {
                AttributeStyles.HeaderButtonColorStyle headerButtonColor;
                StyleElements.SimpleElementColor headerButton;
                StyleElements.SimpleElementColorValue base;
                StepStyles.UiStepStyle uiStepStyle = this.styles;
                if (uiStepStyle == null || (headerButtonColor = uiStepStyle.getHeaderButtonColor()) == null || (headerButton = headerButtonColor.getHeaderButton()) == null || (base = headerButton.getBase()) == null) {
                    return null;
                }
                return base.getValue();
            }

            @Nullable
            /* JADX INFO: renamed from: i, reason: from getter */
            public final HelpBottomSheetViewModel getHelpBottomSheetViewModel() {
                return this.helpBottomSheetViewModel;
            }

            @Nullable
            /* JADX INFO: renamed from: j */
            public final Function0<Unit> m22180j() {
                return this.launchActionFromHelpSheet;
            }

            @NotNull
            /* JADX INFO: renamed from: k */
            public final Function1<JpMyNumberNfcScanComponent, Unit> m22181k() {
                return this.launchJpMyNumberNfcScan;
            }

            @NotNull
            /* JADX INFO: renamed from: l */
            public final Function1<GovernmentIdNfcScanComponent, Unit> m22182l() {
                return this.launchNfcScan;
            }

            @Nullable
            /* JADX INFO: renamed from: m */
            public final Function0<Unit> m22183m() {
                return this.launchSecondaryActionFromHelpSheet;
            }

            @Nullable
            /* JADX INFO: renamed from: n, reason: from getter */
            public final String getNavBarTitle() {
                return this.navBarTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: o, reason: from getter */
            public final C6663a getNavigationState() {
                return this.navigationState;
            }

            @NotNull
            /* JADX INFO: renamed from: p */
            public final Function0<Unit> m22186p() {
                return this.onBack;
            }

            @NotNull
            /* JADX INFO: renamed from: q */
            public final Function0<Unit> m22187q() {
                return this.onCancel;
            }

            @NotNull
            /* JADX INFO: renamed from: r */
            public final InterfaceC10125n<InterfaceC10529x5, Boolean, Map<String, ? extends ComponentParam>, Unit> m22188r() {
                return this.onClick;
            }

            @NotNull
            /* JADX INFO: renamed from: s */
            public final Function0<Unit> m22189s() {
                return this.onComplete;
            }

            @NotNull
            /* JADX INFO: renamed from: t */
            public final Function2<CreatePersonaSheetComponent, InterfaceC10529x5, Unit> m22190t() {
                return this.onCreateReusablePersonaClick;
            }

            @NotNull
            /* JADX INFO: renamed from: u */
            public final Function0<Unit> m22191u() {
                return this.onErrorDismissed;
            }

            @NotNull
            /* JADX INFO: renamed from: v */
            public final Function0<Unit> m22192v() {
                return this.onHelpBottomSheetDismissed;
            }

            @NotNull
            /* JADX INFO: renamed from: w */
            public final Function2<InputAddressComponent, String, Unit> m22193w() {
                return this.onSuggestionSelected;
            }

            @NotNull
            /* JADX INFO: renamed from: x */
            public final Function2<C10388d6, Map<String, ? extends ComponentParam>, Unit> m22194x() {
                return this.onVerifyPersonaClick;
            }

            @Nullable
            /* JADX INFO: renamed from: y */
            public final StyleElements.PositionType m22195y() {
                StepStyles.UiStepStyle uiStepStyle = this.styles;
                if (uiStepStyle != null) {
                    return uiStepStyle.getPageLevelVerticalAlignment();
                }
                return null;
            }

            /* JADX INFO: renamed from: z, reason: from getter */
            public final boolean getShouldLaunchHelpBottomSheet() {
                return this.shouldLaunchHelpBottomSheet;
            }
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public d() {
        }
    }

    /* JADX INFO: renamed from: es.s6$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18667a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f18668b;

        static {
            int[] iArr = new int[EnumC5397s1.values().length];
            try {
                iArr[EnumC5397s1.PermissionGranted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5397s1.PermissionRejected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5397s1.SettingsLaunched.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18667a = iArr;
            int[] iArr2 = new int[GovernmentIdNfcScan.DataGroupTypes.values().length];
            try {
                iArr2[GovernmentIdNfcScan.DataGroupTypes.Dg1.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[GovernmentIdNfcScan.DataGroupTypes.Dg2.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[GovernmentIdNfcScan.DataGroupTypes.Dg14.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[GovernmentIdNfcScan.DataGroupTypes.Sod.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f18668b = iArr2;
        }
    }

    /* JADX INFO: renamed from: es.s6$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class f implements Function1<InterfaceC10405g0, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final f f18669a = new f();

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(InterfaceC10405g0 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: es.s6$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.UiWorkflow$render$3$1", m26366f = "UiWorkflow.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18670t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC4538i4, c, Object>.a f18671u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C4620s6 f18672v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC4538i4 f18673w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ InterfaceC10418i f18674x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(AbstractC7629k<? super Input, AbstractC4538i4, ? extends c, ? extends Object>.a aVar, C4620s6 c4620s6, AbstractC4538i4 abstractC4538i4, InterfaceC10418i interfaceC10418i, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18671u = aVar;
            this.f18672v = c4620s6;
            this.f18673w = abstractC4538i4;
            this.f18674x = interfaceC10418i;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m22202p(AbstractC4538i4 abstractC4538i4, InterfaceC10418i interfaceC10418i, AbstractC7636r.c cVar) {
            String strM30631N;
            AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
            Integer autoSubmitIntervalSeconds = interfaceC10418i.getAutoSubmitIntervalSeconds();
            Intrinsics.checkNotNull(autoSubmitIntervalSeconds);
            int iIntValue = autoSubmitIntervalSeconds.intValue();
            String autoSubmitCountdownText = interfaceC10418i.getAutoSubmitCountdownText();
            if (autoSubmitCountdownText != null) {
                Integer autoSubmitIntervalSeconds2 = interfaceC10418i.getAutoSubmitIntervalSeconds();
                Intrinsics.checkNotNull(autoSubmitIntervalSeconds2);
                strM30631N = C7318x.m30631N(autoSubmitCountdownText, "{time}", String.valueOf(autoSubmitIntervalSeconds2.intValue()), false, 4, null);
            } else {
                strM30631N = null;
            }
            cVar.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, new AbstractC4538i4.Displaying.AutoSubmit(interfaceC10418i, iIntValue, strM30631N), null, false, false, null, null, null, false, 0, null, 0, 262015, null));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f18671u, this.f18672v, this.f18673w, this.f18674x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f18670t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC7626h<AbstractC7636r<? super Input, AbstractC4538i4, ? extends c>> interfaceC7626hMo31523d = this.f18671u.mo31523d();
            C4620s6 c4620s6 = this.f18672v;
            final AbstractC4538i4 abstractC4538i4 = this.f18673w;
            final InterfaceC10418i interfaceC10418i = this.f18674x;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.t6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C4620s6.g.m22202p(abstractC4538i4, interfaceC10418i, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: es.s6$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.UiWorkflow$render$4$1", m26366f = "UiWorkflow.kt", m26367l = {188}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18675t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC4538i4, c, Object>.a f18676u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C4620s6 f18677v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC4538i4.Displaying.AutoSubmit f18678w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ AbstractC4538i4 f18679x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(AbstractC7629k<? super Input, AbstractC4538i4, ? extends c, ? extends Object>.a aVar, C4620s6 c4620s6, AbstractC4538i4.Displaying.AutoSubmit autoSubmit, AbstractC4538i4 abstractC4538i4, InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18676u = aVar;
            this.f18677v = c4620s6;
            this.f18678w = autoSubmit;
            this.f18679x = abstractC4538i4;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m22204p(AbstractC4538i4.Displaying.AutoSubmit autoSubmit, AbstractC4538i4 abstractC4538i4, AbstractC7636r.c cVar) {
            int countdown = autoSubmit.getCountdown() - 1;
            AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
            InterfaceC10381d component = autoSubmit.getComponent();
            String autoSubmitCountdownText = autoSubmit.getComponent().getAutoSubmitCountdownText();
            cVar.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, new AbstractC4538i4.Displaying.AutoSubmit(component, countdown, autoSubmitCountdownText != null ? C7318x.m30631N(autoSubmitCountdownText, "{time}", String.valueOf(countdown), false, 4, null) : null), null, false, false, null, null, null, false, 0, null, 0, 262015, null));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new h(this.f18676u, this.f18677v, this.f18678w, this.f18679x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18675t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f18675t = 1;
                if (C1061z0.m5964b(1000L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7626h<AbstractC7636r<? super Input, AbstractC4538i4, ? extends c>> interfaceC7626hMo31523d = this.f18676u.mo31523d();
            C4620s6 c4620s6 = this.f18677v;
            final AbstractC4538i4.Displaying.AutoSubmit autoSubmit = this.f18678w;
            final AbstractC4538i4 abstractC4538i4 = this.f18679x;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.u6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C4620s6.h.m22204p(autoSubmit, abstractC4538i4, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: es.s6$i */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.ui.UiWorkflow$runGovIdNfcWork$1", m26366f = "UiWorkflow.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class i extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public final /* synthetic */ AbstractC4538i4.Displaying.NfcScan f18680A;

        /* JADX INFO: renamed from: B */
        public final /* synthetic */ AbstractC4538i4.Displaying f18681B;

        /* JADX INFO: renamed from: t */
        public int f18682t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC7629k<Input, AbstractC4538i4, c, Object>.a f18683u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C4620s6 f18684v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ GovernmentIdNfcScan.Attributes f18685w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ String f18686x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ Date f18687y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ Date f18688z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(AbstractC7629k<? super Input, AbstractC4538i4, ? extends c, ? extends Object>.a aVar, C4620s6 c4620s6, GovernmentIdNfcScan.Attributes attributes, String str, Date date, Date date2, AbstractC4538i4.Displaying.NfcScan nfcScan, AbstractC4538i4.Displaying displaying, InterfaceC4681b<? super i> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18683u = aVar;
            this.f18684v = c4620s6;
            this.f18685w = attributes;
            this.f18686x = str;
            this.f18687y = date;
            this.f18688z = date2;
            this.f18680A = nfcScan;
            this.f18681B = displaying;
        }

        /* JADX INFO: renamed from: p */
        public static final Unit m22206p(GovernmentIdNfcScan.Attributes attributes, C4620s6 c4620s6, String str, Date date, Date date2, AbstractC4538i4.Displaying.NfcScan nfcScan, AbstractC4538i4.Displaying displaying, AbstractC7636r.c cVar) {
            String string;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (attributes == null || (string = attributes.getRequiredText()) == null) {
                string = c4620s6.applicationContext.getString(C6910g.f27235F);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (StringsKt.m30512p0(str)) {
                linkedHashMap.put(GovernmentIdNfcScan.documentNumberName, string);
            }
            if (date == null) {
                linkedHashMap.put(GovernmentIdNfcScan.dateOfBirthName, string);
            }
            if (date2 == null) {
                linkedHashMap.put(GovernmentIdNfcScan.expirationDateName, string);
            }
            cVar.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, C7218o.m30201d(new C4520g2(new UiComponentError.UiGovernmentIdNfcScanComponentError(nfcScan.getComponent().getName(), null, linkedHashMap, 2, null), 0L, 2, null)), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262107, null));
            return Unit.f28062a;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new i(this.f18683u, this.f18684v, this.f18685w, this.f18686x, this.f18687y, this.f18688z, this.f18680A, this.f18681B, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f18682t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC7626h<AbstractC7636r<? super Input, AbstractC4538i4, ? extends c>> interfaceC7626hMo31523d = this.f18683u.mo31523d();
            final C4620s6 c4620s6 = this.f18684v;
            final GovernmentIdNfcScan.Attributes attributes = this.f18685w;
            final String str = this.f18686x;
            final Date date = this.f18687y;
            final Date date2 = this.f18688z;
            final AbstractC4538i4.Displaying.NfcScan nfcScan = this.f18680A;
            final AbstractC4538i4.Displaying displaying = this.f18681B;
            interfaceC7626hMo31523d.mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.v6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C4620s6.i.m22206p(attributes, c4620s6, str, date, date2, nfcScan, displaying, (AbstractC7636r.c) obj2);
                }
            }, 1, null));
            return Unit.f28062a;
        }
    }

    public C4620s6(@NotNull Context applicationContext, @NotNull C4463p.a nfcScanWorkerFactory, @NotNull C13906u.a scanJpMyNumberNfcWorkerFactory, @NotNull C7334c sandboxFlags, @NotNull C4583o1.a createReusablePersonaWorkerFactory, @NotNull C4660x6.a verifyReusablePersonaWorkerFactory, @NotNull C6664b navigationStateManager, @NotNull C5382n1 permissionRequestWorkflow, @NotNull C4551k1 componentWorkHelper, @NotNull C3888c externalEventLogger, @NotNull C11430e featureFlagManager, @NotNull TrackingEventsLogger trackingEventsLogger) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(nfcScanWorkerFactory, "nfcScanWorkerFactory");
        Intrinsics.checkNotNullParameter(scanJpMyNumberNfcWorkerFactory, "scanJpMyNumberNfcWorkerFactory");
        Intrinsics.checkNotNullParameter(sandboxFlags, "sandboxFlags");
        Intrinsics.checkNotNullParameter(createReusablePersonaWorkerFactory, "createReusablePersonaWorkerFactory");
        Intrinsics.checkNotNullParameter(verifyReusablePersonaWorkerFactory, "verifyReusablePersonaWorkerFactory");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(permissionRequestWorkflow, "permissionRequestWorkflow");
        Intrinsics.checkNotNullParameter(componentWorkHelper, "componentWorkHelper");
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        this.applicationContext = applicationContext;
        this.nfcScanWorkerFactory = nfcScanWorkerFactory;
        this.scanJpMyNumberNfcWorkerFactory = scanJpMyNumberNfcWorkerFactory;
        this.sandboxFlags = sandboxFlags;
        this.createReusablePersonaWorkerFactory = createReusablePersonaWorkerFactory;
        this.verifyReusablePersonaWorkerFactory = verifyReusablePersonaWorkerFactory;
        this.navigationStateManager = navigationStateManager;
        this.permissionRequestWorkflow = permissionRequestWorkflow;
        this.componentWorkHelper = componentWorkHelper;
        this.externalEventLogger = externalEventLogger;
        this.featureFlagManager = featureFlagManager;
        this.trackingEventsLogger = trackingEventsLogger;
    }

    /* JADX INFO: renamed from: A1 */
    public static final boolean m22013A1(JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, JpMyNumberNfcScanComponent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m30301c(it.getName(), jpMyNumberNfcScanComponent.getName());
    }

    /* JADX INFO: renamed from: B1 */
    public static final Unit m22015B1(AbstractC4538i4.Displaying displaying, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262079, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D1 */
    public static final Unit m22018D1(boolean z10, InterfaceC10529x5 interfaceC10529x5, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof InterfaceC10505u2) {
            ((InterfaceC10505u2) it).mo17838b(z10 ? Intrinsics.m30301c(it.getName(), interfaceC10529x5.getName()) : true);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F0 */
    public static final Unit m22021F0(Function1 function1, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H0 */
    public static final Unit m22024H0(C4620s6 c4620s6, Input input, AbstractC4538i4 abstractC4538i4, AbstractC7629k.a aVar, InterfaceC10529x5 component) {
        Intrinsics.checkNotNullParameter(component, "component");
        c4620s6.componentWorkHelper.m21973n0(input, (AbstractC4538i4.Displaying) abstractC4538i4, aVar, component);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I0 */
    public static final Unit m22026I0(C4620s6 c4620s6, AbstractC4538i4 abstractC4538i4, AbstractC7629k.a aVar) {
        TrackingEventsLogger.logUiStepButtonEvent$default(c4620s6.trackingEventsLogger, UiStepButtonType.Complete, null, ((AbstractC4538i4.Displaying) abstractC4538i4).getStepName(), false, 10, null);
        aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.u4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22028J0((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J0 */
    public static final Unit m22028J0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC4538i4.Displaying displaying = objM31587c instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) objM31587c : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262015, null));
        action.m31588d(c.C14070c.f18633a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K0 */
    public static final Unit m22030K0(C4620s6 c4620s6, AbstractC4538i4 abstractC4538i4, AbstractC7629k.a aVar, final Input input) {
        TrackingEventsLogger.logUiStepButtonEvent$default(c4620s6.trackingEventsLogger, UiStepButtonType.Cancel, null, ((AbstractC4538i4.Displaying) abstractC4538i4).getStepName(), false, 10, null);
        aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.g5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22032L0(input, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L0 */
    public static final Unit m22032L0(Input input, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC4538i4.Displaying displaying = objM31587c instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) objM31587c : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262015, null));
        action.m31588d(input.getFinalStep() ? c.C14070c.f18633a : c.b.f18632a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M0 */
    public static final Unit m22034M0(C4620s6 c4620s6, AbstractC4538i4 abstractC4538i4, AbstractC7629k.a aVar, GovernmentIdNfcScanComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        c4620s6.m22140q0(component, (AbstractC4538i4.Displaying) abstractC4538i4, aVar);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N0 */
    public static final Unit m22036N0(C4620s6 c4620s6, AbstractC4538i4 abstractC4538i4, AbstractC7629k.a aVar, JpMyNumberNfcScanComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        c4620s6.m22138n0(component, (AbstractC4538i4.Displaying) abstractC4538i4, aVar);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O0 */
    public static final Unit m22038O0(InterfaceC10405g0 interfaceC10405g0, C4620s6 c4620s6, AbstractC4538i4 abstractC4538i4, AbstractC7629k.a aVar) {
        if (interfaceC10405g0 != null && (interfaceC10405g0 instanceof GovernmentIdNfcScanComponent)) {
            c4620s6.m22140q0((GovernmentIdNfcScanComponent) interfaceC10405g0, (AbstractC4538i4.Displaying) abstractC4538i4, aVar);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P0 */
    public static final Unit m22040P0(final InterfaceC10405g0 interfaceC10405g0, C4620s6 c4620s6, final AbstractC4538i4 abstractC4538i4, AbstractC7629k.a aVar) {
        GovernmentIdNfcScan.Attributes attributes;
        String unableToScanTransitionComponentName;
        if (interfaceC10405g0 != null && (interfaceC10405g0 instanceof GovernmentIdNfcScanComponent) && (attributes = ((GovernmentIdNfcScanComponent) interfaceC10405g0).getConfig().getAttributes()) != null && (unableToScanTransitionComponentName = attributes.getUnableToScanTransitionComponentName()) != null && (!StringsKt.m30512p0(unableToScanTransitionComponentName))) {
            c4620s6.m22130C1(interfaceC10405g0, true, (AbstractC4538i4.Displaying) abstractC4538i4);
            aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.m5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22042Q0(abstractC4538i4, interfaceC10405g0, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q0 */
    public static final Unit m22042Q0(AbstractC4538i4 abstractC4538i4, InterfaceC10405g0 interfaceC10405g0, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        GovernmentIdNfcScan.Attributes attributes = ((GovernmentIdNfcScanComponent) interfaceC10405g0).getConfig().getAttributes();
        action.m31589e(C4567m1.m21990b(displaying, attributes != null ? attributes.getUnableToScanTransitionComponentName() : null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R0 */
    public static final Unit m22044R0(C4620s6 c4620s6, final AbstractC4538i4 abstractC4538i4, AbstractC7629k.a aVar, final C10388d6 component, final Map componentParams) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(componentParams, "componentParams");
        c4620s6.m22130C1(component, true, (AbstractC4538i4.Displaying) abstractC4538i4);
        aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.d5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22046S0(abstractC4538i4, component, componentParams, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S0 */
    public static final Unit m22046S0(AbstractC4538i4 abstractC4538i4, C10388d6 c10388d6, Map map, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v((AbstractC4538i4.Displaying) abstractC4538i4, null, null, null, null, null, null, null, null, new AbstractC4538i4.b.VerifyReusablePersona(c10388d6, map), false, false, null, null, null, false, 0, null, 0, 261887, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T0 */
    public static final boolean m22048T0(InterfaceC10418i component) {
        Intrinsics.checkNotNullParameter(component, "component");
        return component.getAutoSubmitIntervalSeconds() != null;
    }

    /* JADX INFO: renamed from: U0 */
    public static final Unit m22050U0(AbstractC7629k.a aVar, C4620s6 c4620s6) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.f5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22052V0((AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V0 */
    public static final Unit m22052V0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(c.a.f18631a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W0 */
    public static final Unit m22054W0(AbstractC7629k.a aVar, C4620s6 c4620s6, final AbstractC4538i4 abstractC4538i4, final InputAddressComponent component, final String addressId) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.a5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22056X0(abstractC4538i4, component, addressId, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X0 */
    public static final Unit m22056X0(AbstractC4538i4 abstractC4538i4, InputAddressComponent inputAddressComponent, String str, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), inputAddressComponent, inputAddressComponent.m17871V(str).m17868S(Boolean.TRUE)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262142, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y0 */
    public static final Unit m22058Y0(AbstractC7629k.a aVar, C4620s6 c4620s6, final AbstractC4538i4 abstractC4538i4) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.n5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22060Z0(abstractC4538i4, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z0 */
    public static final Unit m22060Z0(AbstractC4538i4 abstractC4538i4, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v((AbstractC4538i4.Displaying) abstractC4538i4, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262127, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a1 */
    public static final Unit m22062a1(AbstractC7629k.a aVar, C4620s6 c4620s6, final AbstractC4538i4 abstractC4538i4, final CreatePersonaSheetComponent createReusablePersonaComponent, final InterfaceC10529x5 buttonClicked) {
        Intrinsics.checkNotNullParameter(createReusablePersonaComponent, "createReusablePersonaComponent");
        Intrinsics.checkNotNullParameter(buttonClicked, "buttonClicked");
        aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.l5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22064b1(abstractC4538i4, createReusablePersonaComponent, buttonClicked, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b1 */
    public static final Unit m22064b1(AbstractC4538i4 abstractC4538i4, CreatePersonaSheetComponent createPersonaSheetComponent, InterfaceC10529x5 interfaceC10529x5, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        List<InterfaceC10529x5> components = displaying.getComponents();
        InterfaceC10418i interfaceC10418i = interfaceC10529x5 instanceof InterfaceC10418i ? (InterfaceC10418i) interfaceC10529x5 : null;
        if (interfaceC10418i != null) {
            interfaceC10418i.mo17838b(true);
        }
        Unit unit = Unit.f28062a;
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(components, createPersonaSheetComponent, C10481r.m41671b(createPersonaSheetComponent, interfaceC10529x5, interfaceC10529x5)), null, null, null, null, null, null, null, new AbstractC4538i4.b.CreateReusablePersona(createPersonaSheetComponent), false, false, null, null, null, false, 0, null, 0, 261886, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c1 */
    public static final Unit m22066c1(AbstractC7629k.a aVar, C4620s6 c4620s6, final AbstractC4538i4 abstractC4538i4) {
        aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.o5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22068d1(abstractC4538i4, (AbstractC7636r.c) obj);
            }
        }, 1, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d1 */
    public static final Unit m22068d1(AbstractC4538i4 abstractC4538i4, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v((AbstractC4538i4.Displaying) abstractC4538i4, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 245759, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e1 */
    public static final AbstractC7636r m22070e1(final C4620s6 c4620s6, final AbstractC7629k.a aVar, final boolean z10, final AbstractC4538i4 abstractC4538i4, final C5382n1.Output it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.w4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22072f1(it, aVar, c4620s6, z10, abstractC4538i4, (AbstractC7636r.c) obj);
            }
        }, 1, null);
    }

    /* JADX INFO: renamed from: f1 */
    public static final Unit m22072f1(C5382n1.Output output, AbstractC7629k.a aVar, final C4620s6 c4620s6, boolean z10, final AbstractC4538i4 abstractC4538i4, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        int i10 = e.f18667a[output.getPermissionState().getResult().ordinal()];
        if (i10 == 1) {
            aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.q5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22074g1(this.f18561a, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else if (i10 != 2) {
            if (i10 != 3) {
                throw new C13944l();
            }
            aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.t5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22083j1(abstractC4538i4, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else if (z10) {
            aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.r5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22077h1(this.f18578a, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else {
            aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.s5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22080i1(abstractC4538i4, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g1 */
    public static final Unit m22074g1(C4620s6 c4620s6, AbstractC7636r.c a10) {
        Intrinsics.checkNotNullParameter(a10, "$this$a");
        Object objM31587c = a10.m31587c();
        AbstractC4538i4.Displaying displaying = objM31587c instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) objM31587c : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        c4620s6.m22131D0(a10, displaying);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h1 */
    public static final Unit m22077h1(C4620s6 c4620s6, AbstractC7636r.c a10) {
        Intrinsics.checkNotNullParameter(a10, "$this$a");
        Object objM31587c = a10.m31587c();
        AbstractC4538i4.Displaying displaying = objM31587c instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) objM31587c : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        c4620s6.m22131D0(a10, displaying);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i1 */
    public static final Unit m22080i1(AbstractC4538i4 abstractC4538i4, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, String.valueOf(Integer.parseInt(displaying.getRequestPermissionKey()) + 1), false, 0, null, 0, 252927, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j1 */
    public static final Unit m22083j1(AbstractC4538i4 abstractC4538i4, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v((AbstractC4538i4.Displaying) abstractC4538i4, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261119, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k1 */
    public static final Unit m22086k1(final C4620s6 c4620s6, final AbstractC4538i4 abstractC4538i4, Input input, AbstractC7629k.a aVar, final InterfaceC10529x5 uiComponent, boolean z10, final Map componentParams) {
        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
        Intrinsics.checkNotNullParameter(componentParams, "componentParams");
        UiStepButtonType uiStepButtonTypeM21994a = C4570m4.m21994a(uiComponent);
        if (uiStepButtonTypeM21994a != null) {
            TrackingEventsLogger.logUiStepButtonEvent$default(c4620s6.trackingEventsLogger, uiStepButtonTypeM21994a, uiComponent.getName(), ((AbstractC4538i4.Displaying) abstractC4538i4).getStepName(), false, 8, null);
        }
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) abstractC4538i4;
        c4620s6.m22130C1(uiComponent, z10, displaying);
        if (input.getInquirySessionConfig().getGpsCollectionRequirement() == EnumC6292a.NONE || displaying.getHasRequestedGpsPermissions()) {
            aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.i5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22092m1(componentParams, uiComponent, c4620s6, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else {
            aVar.mo31523d().mo21498a(C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.h5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22089l1(abstractC4538i4, componentParams, uiComponent, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l1 */
    public static final Unit m22089l1(AbstractC4538i4 abstractC4538i4, Map map, InterfaceC10529x5 interfaceC10529x5, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v((AbstractC4538i4.Displaying) abstractC4538i4, null, null, null, null, null, null, null, null, null, false, true, map, interfaceC10529x5, null, false, 0, null, 0, 254847, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m1 */
    public static final Unit m22092m1(Map map, InterfaceC10529x5 interfaceC10529x5, C4620s6 c4620s6, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC4538i4.Displaying displaying = objM31587c instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) objM31587c : null;
        if (displaying == null) {
            return Unit.f28062a;
        }
        AbstractC4538i4.Displaying displayingM21805v = AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, map, interfaceC10529x5, null, false, 0, null, 0, 255871, null);
        action.m31589e(displayingM21805v);
        c4620s6.m22131D0(action, displayingM21805v);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m22095o0(AbstractC4538i4.Displaying displaying, JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, AbstractC7636r.c action) {
        String enableNfcPrompt;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        String name = jpMyNumberNfcScanComponent.getName();
        JpMyNumberNfcScan.Attributes attributes = jpMyNumberNfcScanComponent.getConfig().getAttributes();
        if (attributes == null || (enableNfcPrompt = attributes.getEnableNfcPrompt()) == null) {
            enableNfcPrompt = BuildConfig.FLAVOR;
        }
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, C7218o.m30201d(new C4520g2(new UiComponentError.UiInputComponentError(name, BuildConfig.FLAVOR, enableNfcPrompt), 0L, 2, null)), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262139, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o1 */
    public static final AbstractC7636r m22096o1(C4620s6 c4620s6, final AbstractC4538i4.Displaying displaying, final AbstractC4538i4.Displaying.NfcScan nfcScan, final GovernmentIdNfcScanComponent governmentIdNfcScanComponent, final AbstractC4459l output) {
        Intrinsics.checkNotNullParameter(output, "output");
        if (Intrinsics.m30301c(output, AbstractC4459l.a.f18088a)) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.v5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22099p1(displaying, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (output instanceof AbstractC4459l.b) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.w5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22101q1(nfcScan, governmentIdNfcScanComponent, displaying, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (output instanceof AbstractC4459l.f) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.x5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22104r1(output, displaying, nfcScan, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (output instanceof AbstractC4459l.e) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.y5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22109t1(displaying, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (output instanceof AbstractC4459l.ReenterDetails) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.z5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22112u1(displaying, output, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: p0 */
    public static final Unit m22098p0(AbstractC4538i4.Displaying displaying, JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, C7220p.m30215k(), null, null, null, new AbstractC4538i4.Displaying.JpMyNumberNfcScan(jpMyNumberNfcScanComponent), null, null, false, false, null, null, null, false, 0, null, 0, 262075, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p1 */
    public static final Unit m22099p1(AbstractC4538i4.Displaying displaying, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262111, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q1 */
    public static final Unit m22101q1(AbstractC4538i4.Displaying.NfcScan nfcScan, GovernmentIdNfcScanComponent governmentIdNfcScanComponent, AbstractC4538i4.Displaying displaying, AbstractC7636r.c action) {
        String scanDocumentError;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        String name = nfcScan.getComponent().getName();
        GovernmentIdNfcScan.Attributes attributes = governmentIdNfcScanComponent.getConfig().getAttributes();
        if (attributes == null || (scanDocumentError = attributes.getScanDocumentError()) == null) {
            scanDocumentError = BuildConfig.FLAVOR;
        }
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, C7218o.m30201d(new C4520g2(new UiComponentError.UiInputComponentError(name, BuildConfig.FLAVOR, scanDocumentError), 0L, 2, null)), null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262107, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r0 */
    public static final Unit m22103r0(GovernmentIdNfcScanComponent governmentIdNfcScanComponent, AbstractC4538i4.Displaying displaying, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, new AbstractC4538i4.Displaying.NfcScan(governmentIdNfcScanComponent), null, null, null, false, false, null, null, null, false, 0, null, 0, 245727, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r1 */
    public static final Unit m22104r1(AbstractC4459l abstractC4459l, AbstractC4538i4.Displaying displaying, final AbstractC4538i4.Displaying.NfcScan nfcScan, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC4538i4.Displaying displaying2 = objM31587c instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) objM31587c : null;
        if (displaying2 == null) {
            return Unit.f28062a;
        }
        GovernmentIdNfcScanComponent governmentIdNfcScanComponent = (GovernmentIdNfcScanComponent) C11100h.m43712a(displaying2.getComponents(), C7252d0.m30323b(GovernmentIdNfcScanComponent.class), new Function1() { // from class: es.l6
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C4620s6.m22106s1(nfcScan, (GovernmentIdNfcScanComponent) obj));
            }
        });
        if (governmentIdNfcScanComponent == null) {
            return Unit.f28062a;
        }
        AbstractC4459l.f fVar = (AbstractC4459l.f) abstractC4459l;
        governmentIdNfcScanComponent.getNfcDataController().m43729c(new GovernmentIdNfcData(fVar.getDg1Uri(), fVar.getDg2Uri(), fVar.getSodUri(), fVar.getChipAuthenticationStatus()));
        action.m31589e(C4567m1.m21990b(displaying, fVar.getSubmitButtonComponentName()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s1 */
    public static final boolean m22106s1(AbstractC4538i4.Displaying.NfcScan nfcScan, GovernmentIdNfcScanComponent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m30301c(it.getName(), nfcScan.getComponent().getName());
    }

    /* JADX INFO: renamed from: t0 */
    public static final AbstractC7636r m22108t0(final AbstractC4538i4.b bVar, final C4620s6 c4620s6, final AbstractC4538i4.Displaying displaying, final C4583o1.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((AbstractC4538i4.b.CreateReusablePersona) bVar).getCreatePersonaSheetComponent().getAutoCompleteOnDismiss()) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.h6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22111u0((AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (Intrinsics.m30301c(it, C4583o1.b.a.f18507a)) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.i6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22114v0(displaying, bVar, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C4583o1.b.Error) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.j6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22116w0(it, displaying, c4620s6, bVar, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: t1 */
    public static final Unit m22109t1(AbstractC4538i4.Displaying displaying, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, true, 0, null, 0, 245727, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u0 */
    public static final Unit m22111u0(AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31588d(c.C14070c.f18633a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u1 */
    public static final Unit m22112u1(AbstractC4538i4.Displaying displaying, AbstractC4459l abstractC4459l, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(C4567m1.m21990b(displaying, ((AbstractC4459l.ReenterDetails) abstractC4459l).getButtonComponentName()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v0 */
    public static final Unit m22114v0(AbstractC4538i4.Displaying displaying, AbstractC4538i4.b bVar, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        AbstractC4538i4.b.CreateReusablePersona createReusablePersona = (AbstractC4538i4.b.CreateReusablePersona) bVar;
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), createReusablePersona.getCreatePersonaSheetComponent(), CreatePersonaSheetComponent.m18007f(createReusablePersona.getCreatePersonaSheetComponent(), null, null, null, false, true, false, false, null, 0L, 463, null)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261886, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w0 */
    public static final Unit m22116w0(C4583o1.b bVar, AbstractC4538i4.Displaying displaying, C4620s6 c4620s6, AbstractC4538i4.b bVar2, AbstractC7636r.c action) {
        AbstractC4538i4.Displaying displayingM21805v;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        if (((C4583o1.b.Error) bVar).getErrorInfo() instanceof InternalErrorInfo.NetworkErrorInfo) {
            displayingM21805v = AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, c4620s6.applicationContext.getString(C6910g.f27231B), null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261871, null);
        } else {
            AbstractC4538i4.b.CreateReusablePersona createReusablePersona = (AbstractC4538i4.b.CreateReusablePersona) bVar2;
            displayingM21805v = AbstractC4538i4.Displaying.m21805v(displaying, C3390g.m18112m(displaying.getComponents(), createReusablePersona.getCreatePersonaSheetComponent(), CreatePersonaSheetComponent.m18007f(createReusablePersona.getCreatePersonaSheetComponent(), null, null, null, false, true, false, false, null, 0L, 463, null)), null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261886, null);
        }
        action.m31589e(displayingM21805v);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w1 */
    public static final AbstractC7636r m22117w1(C4620s6 c4620s6, final AbstractC4538i4.Displaying displaying, final JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, final AbstractC13894i output) {
        Intrinsics.checkNotNullParameter(output, "output");
        if (output instanceof AbstractC13894i.c) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.a6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22120x1(output, displaying, jpMyNumberNfcScanComponent, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (output instanceof AbstractC13894i.b) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.b6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22126z1(output, displaying, jpMyNumberNfcScanComponent, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (Intrinsics.m30301c(output, AbstractC13894i.a.f50419a)) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.c6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22015B1(displaying, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: x0 */
    public static final AbstractC7636r m22119x0(final C4620s6 c4620s6, final AbstractC4538i4.Displaying displaying, final C4660x6.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C4660x6.b.a.f18830a)) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.d6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22122y0(displaying, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        if (it instanceof C4660x6.b.Error) {
            return C7644z.m31632d(c4620s6, null, new Function1() { // from class: es.e6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22125z0(it, c4620s6, displaying, (AbstractC7636r.c) obj);
                }
            }, 1, null);
        }
        throw new C13944l();
    }

    /* JADX INFO: renamed from: x1 */
    public static final Unit m22120x1(AbstractC13894i abstractC13894i, AbstractC4538i4.Displaying displaying, final JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, AbstractC7636r.c action) {
        C11103k c11103kM18002j;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC4538i4.Displaying displaying2 = objM31587c instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) objM31587c : null;
        if (displaying2 == null) {
            return Unit.f28062a;
        }
        JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent2 = (JpMyNumberNfcScanComponent) C11100h.m43712a(displaying2.getComponents(), C7252d0.m30323b(JpMyNumberNfcScanComponent.class), new Function1() { // from class: es.m6
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C4620s6.m22123y1(jpMyNumberNfcScanComponent, (JpMyNumberNfcScanComponent) obj));
            }
        });
        if (jpMyNumberNfcScanComponent2 != null && (c11103kM18002j = jpMyNumberNfcScanComponent2.getScanResultController()) != null) {
            c11103kM18002j.m43732c(((AbstractC13894i.c) abstractC13894i).getResult());
        }
        action.m31589e(C4567m1.m21990b(displaying, ((AbstractC13894i.c) abstractC13894i).getTransitionComponentName()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y0 */
    public static final Unit m22122y0(AbstractC4538i4.Displaying displaying, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261887, null));
        action.m31588d(new c.FinishedWithTransition(true));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y1 */
    public static final boolean m22123y1(JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, JpMyNumberNfcScanComponent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Intrinsics.m30301c(it.getName(), jpMyNumberNfcScanComponent.getName());
    }

    /* JADX INFO: renamed from: z0 */
    public static final Unit m22125z0(C4660x6.b bVar, C4620s6 c4620s6, AbstractC4538i4.Displaying displaying, AbstractC7636r.c action) {
        Intrinsics.checkNotNullParameter(action, "$this$action");
        action.m31589e(((C4660x6.b.Error) bVar).getErrorInfo() instanceof InternalErrorInfo.NetworkErrorInfo ? AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, c4620s6.applicationContext.getString(C6910g.f27231B), null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261871, null) : AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 261887, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z1 */
    public static final Unit m22126z1(AbstractC13894i abstractC13894i, AbstractC4538i4.Displaying displaying, final JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent, AbstractC7636r.c action) {
        C11103k c11103kM18002j;
        Intrinsics.checkNotNullParameter(action, "$this$action");
        Object objM31587c = action.m31587c();
        AbstractC4538i4.Displaying displaying2 = objM31587c instanceof AbstractC4538i4.Displaying ? (AbstractC4538i4.Displaying) objM31587c : null;
        if (displaying2 == null) {
            return Unit.f28062a;
        }
        JpMyNumberNfcScanComponent jpMyNumberNfcScanComponent2 = (JpMyNumberNfcScanComponent) C11100h.m43712a(displaying2.getComponents(), C7252d0.m30323b(JpMyNumberNfcScanComponent.class), new Function1() { // from class: es.k6
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C4620s6.m22013A1(jpMyNumberNfcScanComponent, (JpMyNumberNfcScanComponent) obj));
            }
        });
        if (jpMyNumberNfcScanComponent2 != null && (c11103kM18002j = jpMyNumberNfcScanComponent2.getScanResultController()) != null) {
            c11103kM18002j.m43732c(((AbstractC13894i.b) abstractC13894i).getResult());
        }
        String transitionComponentName = ((AbstractC13894i.b) abstractC13894i).getTransitionComponentName();
        action.m31589e((transitionComponentName == null || transitionComponentName.length() == 0) ? AbstractC4538i4.Displaying.m21805v(displaying, null, null, null, null, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262079, null) : C4567m1.m21990b(displaying, transitionComponentName));
        return Unit.f28062a;
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public AbstractC4538i4 mo22135d(@NotNull Input props, @Nullable Snapshot snapshot) {
        List<InterfaceC10529x5> listM30215k;
        Intrinsics.checkNotNullParameter(props, "props");
        if (snapshot != null) {
            C4728h c4728hM31556b = snapshot.m31556b();
            Parcelable parcelable = null;
            if (c4728hM31556b.m22450I() <= 0) {
                c4728hM31556b = null;
            }
            if (c4728hM31556b != null) {
                Parcel parcelObtain = Parcel.obtain();
                Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
                byte[] bArrMo22455O = c4728hM31556b.mo22455O();
                parcelObtain.unmarshall(bArrMo22455O, 0, bArrMo22455O.length);
                parcelObtain.setDataPosition(0);
                parcelable = parcelObtain.readParcelable(Snapshot.class.getClassLoader());
                Intrinsics.checkNotNull(parcelable);
                Intrinsics.checkNotNullExpressionValue(parcelable, "parcel.readParcelable<T>…class.java.classLoader)!!");
                parcelObtain.recycle();
            }
            AbstractC4538i4 abstractC4538i4 = (AbstractC4538i4) parcelable;
            if (abstractC4538i4 != null) {
                return abstractC4538i4;
            }
        }
        List<UiComponentConfig> components = props.getComponents();
        if (components == null || (listM30215k = C3390g.m18108i(components)) == null) {
            listM30215k = C7220p.m30215k();
        }
        if (!this.featureFlagManager.m44600a(C11445t.f42060a)) {
            listM30215k = C4567m1.m21992d(listM30215k);
        }
        List<InterfaceC10529x5> list = listM30215k;
        String stepName = props.getStepName();
        StepStyles.UiStepStyle styles = props.getStyles();
        List<C4520g2> listM22156s = props.m22156s();
        if (listM22156s == null) {
            listM22156s = C7220p.m30215k();
        }
        return new AbstractC4538i4.Displaying(list, stepName, listM22156s, styles, null, null, null, null, null, false, false, null, null, null, false, 0, null, 0, 262128, null);
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m22128B0(JpMyNumberNfcScanComponent component) {
        List<String> listM52586d;
        if (!this.sandboxFlags.m30754c()) {
            return !C13902q.f50467a.m52582c(this.applicationContext);
        }
        JpMyNumberNfcScan.Attributes attributes = component.getConfig().getAttributes();
        boolean zM30301c = attributes != null ? Intrinsics.m30301c(attributes.getPreferVendorMocks(), Boolean.TRUE) : false;
        JpMyNumberNfcValidOperation jpMyNumberNfcValidOperationM18003k = component.getValidOperation();
        return !zM30301c && C13905t.f50476a.m52588a((jpMyNumberNfcValidOperationM18003k == null || (listM52586d = jpMyNumberNfcValidOperationM18003k.m52586d()) == null) ? null : (String) CollectionsKt.firstOrNull(listM52586d));
    }

    /* JADX INFO: renamed from: C0 */
    public final void m22129C0(Input renderProps, AbstractC4538i4 renderState) {
        AbstractC3894i dVar;
        if (!(renderState instanceof AbstractC4538i4.Displaying)) {
            throw new C13944l();
        }
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) renderState;
        if (displaying.getPendingAction() != null) {
            AbstractC4538i4.b pendingAction = displaying.getPendingAction();
            if (pendingAction instanceof AbstractC4538i4.b.CreateReusablePersona) {
                dVar = new AbstractC3894i.a(renderProps.getStepName());
            } else {
                if (!(pendingAction instanceof AbstractC4538i4.b.VerifyReusablePersona)) {
                    throw new C13944l();
                }
                dVar = new AbstractC3894i.g(renderProps.getStepName());
            }
        } else {
            dVar = displaying.getNfcScan() != null ? new AbstractC3894i.d(renderProps.getStepName()) : new AbstractC3894i.f(renderProps.getStepName());
        }
        String str = dVar.getStepName() + ":" + dVar;
        if (Intrinsics.m30301c(str, this.lastLoggedPage)) {
            return;
        }
        this.lastLoggedPage = str;
        this.externalEventLogger.m19866c(dVar);
        this.trackingEventsLogger.logInquiryPageViewEvent(dVar.getStepName(), dVar.toString(), false);
    }

    /* JADX INFO: renamed from: C1 */
    public final void m22130C1(final InterfaceC10529x5 tappedUiComponent, final boolean isTappedComponentVisible, AbstractC4538i4.Displaying renderState) {
        m22132E0(renderState.getComponents(), new Function1() { // from class: es.g6
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22018D1(isTappedComponentVisible, tappedUiComponent, (InterfaceC10529x5) obj);
            }
        });
    }

    /* JADX INFO: renamed from: D0 */
    public final void m22131D0(AbstractC7636r<? super Input, AbstractC4538i4, ? extends c>.c cVar, AbstractC4538i4.Displaying displaying) {
        InterfaceC10529x5 triggeringComponent = displaying.getTriggeringComponent();
        Map<String, ComponentParam> mapM21821y = displaying.m21821y();
        if (triggeringComponent == null || mapM21821y == null) {
            return;
        }
        cVar.m31588d(new c.FinishedWithoutTransition(triggeringComponent, mapM21821y, displaying.getStepName()));
    }

    /* JADX INFO: renamed from: E0 */
    public final void m22132E0(List<? extends InterfaceC10529x5> list, final Function1<? super InterfaceC10529x5, Unit> function1) {
        for (InterfaceC10529x5 interfaceC10529x5 : list) {
            if (interfaceC10529x5 instanceof InterfaceC10536y5) {
                m22132E0(((InterfaceC10536y5) interfaceC10529x5).getChildren(), new Function1() { // from class: es.e5
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C4620s6.m22021F0(function1, (InterfaceC10529x5) obj);
                    }
                });
            } else {
                function1.invoke(interfaceC10529x5);
            }
        }
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: E1, reason: merged with bridge method [inline-methods] */
    public Snapshot mo22137g(@NotNull AbstractC4538i4 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return C8809r.m36191a(state);
    }

    @Override // p277ln.AbstractC7629k
    @NotNull
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public Object mo22136f(@NotNull final Input renderProps, @NotNull final AbstractC4538i4 renderState, @NotNull final AbstractC7629k<? super Input, AbstractC4538i4, ? extends c, ? extends Object>.a context) {
        final C4620s6 c4620s6;
        final AbstractC4538i4 abstractC4538i4;
        d.a.AutoSubmit autoSubmit;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(context, "context");
        if (renderProps.getIsRestoringState()) {
            return Unit.f28062a;
        }
        m22129C0(renderProps, renderState);
        if (!(renderState instanceof AbstractC4538i4.Displaying)) {
            throw new C13944l();
        }
        AbstractC4538i4.Displaying displaying = (AbstractC4538i4.Displaying) renderState;
        m22141s0(renderProps, displaying, context);
        final InterfaceC10405g0 interfaceC10405g0 = (InterfaceC10405g0) C11100h.m43712a(displaying.getComponents(), C7252d0.m30323b(InterfaceC10405g0.class), f.f18669a);
        boolean z10 = interfaceC10405g0 != null && interfaceC10405g0.isEnabled();
        this.navigationStateManager.m28162c(renderProps.getBackStepEnabled(), renderProps.getCancelButtonEnabled(), displaying.getPendingAction() == null && !renderProps.getIsSubmitting(), z10);
        m22132E0(displaying.getComponents(), new Function1() { // from class: es.n4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22024H0(this.f18486a, renderProps, renderState, context, (InterfaceC10529x5) obj);
            }
        });
        if (displaying.getNfcScan() != null) {
            m22139n1(renderProps, displaying, context, displaying.getNfcScan());
        }
        if (displaying.getJpMyNumberNfcScan() != null) {
            m22142v1(renderProps, displaying, context, displaying.getJpMyNumberNfcScan());
        }
        EnumC5381n0 enumC5381n0 = renderProps.getInquirySessionConfig().getGpsPrecisionRequirement() == EnumC6296e.ROUGH ? EnumC5381n0.RoughLocation : EnumC5381n0.PreciseLocation;
        final boolean z11 = renderProps.getInquirySessionConfig().getGpsCollectionRequirement() == EnumC6292a.OPTIONAL;
        String error = displaying.getError();
        if (error == null && renderProps.getTransitionError() != null) {
            error = this.applicationContext.getString(C6910g.f27231B);
        }
        String str = error;
        if (displaying.getAutoSubmit() == null) {
            InterfaceC10418i interfaceC10418i = (InterfaceC10418i) C11100h.m43712a(displaying.getComponents(), C7252d0.m30323b(InterfaceC10418i.class), new Function1() { // from class: es.p6
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C4620s6.m22048T0((InterfaceC10418i) obj));
                }
            });
            if (interfaceC10418i != null) {
                context.mo31521b("begin_countdown", new g(context, this, renderState, interfaceC10418i, null));
            }
        }
        AbstractC4538i4.Displaying.AutoSubmit autoSubmit2 = displaying.getAutoSubmit();
        if (autoSubmit2 == null || autoSubmit2.getCountdown() < 1) {
            c4620s6 = this;
            abstractC4538i4 = renderState;
        } else {
            String str2 = "countdown_" + autoSubmit2.getCountdown();
            h hVar = new h(context, this, autoSubmit2, renderState, null);
            c4620s6 = this;
            abstractC4538i4 = renderState;
            context.mo31521b(str2, hVar);
        }
        List<InterfaceC10529x5> components = displaying.getComponents();
        List<UiComponentConfig> components2 = renderProps.getComponents();
        List<C4520g2> listM21820x = displaying.m21820x();
        List<C4520g2> listM22156s = renderProps.m22156s();
        if (listM22156s == null) {
            listM22156s = C7220p.m30215k();
        }
        List listW0 = CollectionsKt.m30052w0(listM21820x, listM22156s);
        C6663a c6663aM28161b = c4620s6.navigationStateManager.m28161b();
        String navBarTitle = renderProps.getNavBarTitle();
        if (renderProps.getIsSubmitting() || displaying.getAutoSubmit() == null) {
            autoSubmit = null;
        } else {
            autoSubmit = new d.a.AutoSubmit(displaying.getAutoSubmit().getComponent(), displaying.getAutoSubmit().getCountdownText(), displaying.getAutoSubmit().getCountdown() <= 0);
        }
        d.a aVar = new d.a(components, components2, listW0, c6663aM28161b, navBarTitle, new InterfaceC10125n() { // from class: es.q6
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C4620s6.m22086k1(this.f18562a, abstractC4538i4, renderProps, context, (InterfaceC10529x5) obj, ((Boolean) obj2).booleanValue(), (Map) obj3);
            }
        }, new Function0() { // from class: es.r6
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4620s6.m22026I0(this.f18579a, abstractC4538i4, context);
            }
        }, new Function0() { // from class: es.o4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4620s6.m22030K0(this.f18523a, abstractC4538i4, context, renderProps);
            }
        }, new Function1() { // from class: es.p4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22034M0(this.f18543a, abstractC4538i4, context, (GovernmentIdNfcScanComponent) obj);
            }
        }, new Function1() { // from class: es.q4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22036N0(this.f18558a, abstractC4538i4, context, (JpMyNumberNfcScanComponent) obj);
            }
        }, new Function0() { // from class: es.r4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4620s6.m22038O0(interfaceC10405g0, c4620s6, abstractC4538i4, context);
            }
        }, new Function0() { // from class: es.s4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4620s6.m22040P0(interfaceC10405g0, c4620s6, abstractC4538i4, context);
            }
        }, new Function2() { // from class: es.t4
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C4620s6.m22044R0(this.f18701a, abstractC4538i4, context, (C10388d6) obj, (Map) obj2);
            }
        }, autoSubmit, new Function0() { // from class: es.y4
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4620s6.m22050U0(context, c4620s6);
            }
        }, new Function2() { // from class: es.j5
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C4620s6.m22054W0(context, c4620s6, abstractC4538i4, (InputAddressComponent) obj, (String) obj2);
            }
        }, displaying.getPendingAction() != null || renderProps.getIsSubmitting(), displaying.getStyles(), str, new Function0() { // from class: es.u5
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4620s6.m22058Y0(context, c4620s6, abstractC4538i4);
            }
        }, new Function2() { // from class: es.f6
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C4620s6.m22062a1(context, c4620s6, abstractC4538i4, (CreatePersonaSheetComponent) obj, (InterfaceC10529x5) obj2);
            }
        }, interfaceC10405g0 != null ? InterfaceC10405g0.m41559D2(interfaceC10405g0, 0, 1, null) : null, z10 && displaying.getShowHelpBottomSheet(), new Function0() { // from class: es.n6
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4620s6.m22066c1(context, c4620s6, abstractC4538i4);
            }
        });
        boolean isRequestingGpsPermissions = displaying.getIsRequestingGpsPermissions();
        String gpsPermissionsTitle = renderProps.getGpsPermissionsTitle();
        if (gpsPermissionsTitle == null) {
            gpsPermissionsTitle = BuildConfig.FLAVOR;
        }
        String gpsPermissionsRationale = renderProps.getGpsPermissionsRationale();
        if (gpsPermissionsRationale == null) {
            gpsPermissionsRationale = "Gps permission are required to verify your identity";
        }
        Context context2 = c4620s6.applicationContext;
        String string = context2.getString(C6910g.f27261c0, C12928g.m49497b(context2));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String gpsFeatureModalPositiveButton = renderProps.getGpsFeatureModalPositiveButton();
        if (gpsFeatureModalPositiveButton == null) {
            gpsFeatureModalPositiveButton = c4620s6.applicationContext.getString(C6910g.f27233D);
            Intrinsics.checkNotNullExpressionValue(gpsFeatureModalPositiveButton, "getString(...)");
        }
        String gpsPermissionsModalNegativeButton = renderProps.getGpsPermissionsModalNegativeButton();
        if (gpsPermissionsModalNegativeButton == null) {
            gpsPermissionsModalNegativeButton = c4620s6.applicationContext.getString(C6910g.f27233D);
            Intrinsics.checkNotNullExpressionValue(gpsPermissionsModalNegativeButton, "getString(...)");
        }
        return C5415y1.m24790d(aVar, context, isRequestingGpsPermissions, enumC5381n0, z11, gpsPermissionsTitle, gpsPermissionsRationale, string, gpsFeatureModalPositiveButton, gpsPermissionsModalNegativeButton, renderProps.getGpsFeatureTitle(), renderProps.getGpsFeatureRationale(), renderProps.getGpsPermissionsModalNegativeButton(), c4620s6.permissionRequestWorkflow, renderProps.getStyles(), displaying.getRequestPermissionKey(), new Function1() { // from class: es.o6
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22070e1(this.f18528a, context, z11, abstractC4538i4, (C5382n1.Output) obj);
            }
        });
    }

    /* JADX INFO: renamed from: n0 */
    public final void m22138n0(final JpMyNumberNfcScanComponent component, final AbstractC4538i4.Displaying renderState, AbstractC7629k<? super Input, AbstractC4538i4, ? extends c, ? extends Object>.a context) {
        if (component.getValidOperation() == null) {
            return;
        }
        if (m22128B0(component)) {
            context.mo31523d().mo21498a(C7644z.m31632d(this, null, new Function1() { // from class: es.b5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22095o0(renderState, component, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        } else {
            m22130C1(component, true, renderState);
            context.mo31523d().mo21498a(C7644z.m31632d(this, null, new Function1() { // from class: es.c5
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22098p0(renderState, component, (AbstractC7636r.c) obj);
                }
            }, 1, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0143 A[PHI: r13
      0x0143: PHI (r13v11 java.lang.String) = (r13v3 java.lang.String), (r13v12 java.lang.String) binds: [B:95:0x014e, B:89:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: n1 */
    public final void m22139n1(Input renderProps, final AbstractC4538i4.Displaying renderState, AbstractC7629k<? super Input, AbstractC4538i4, ? extends c, ? extends Object>.a context, final AbstractC4538i4.Displaying.NfcScan nfcScan) {
        List<? extends EnumC4450c> listM30218n;
        String scanDocumentError;
        String str;
        String incorrectIdDetailsTransitionComponentName;
        String unableToScanTransitionComponentName;
        String successfulScanTransitionComponentName;
        String rescanDocumentPrompt;
        String scanDocumentPromptTitle;
        String errorModalReenterIdDetailsButtonText;
        String errorModalTroubleshootingTipsButtonText;
        String errorModalTryAgainButtonText;
        String errorModalGenericErrorText;
        String errorModalGenericErrorTitle;
        String errorModalIncorrectIdDetailsText;
        String errorModalIncorrectIdDetailsTitle;
        String errorModalLostConnectionText;
        String errorModalLostConnectionTitle;
        String errorModalChipNotDetectedText;
        String errorModalChipNotDetectedTitle;
        String scanDocumentError2;
        String authenticationErrorPrompt;
        String enableNfcPrompt;
        String scanDocumentSuccess;
        String scanDocumentSuccessTitle;
        String authenticatingTitle;
        String readingTitle;
        String reading;
        String authenticating;
        String scanDocumentPrompt;
        String scanDocumentPromptTitle2;
        List<GovernmentIdNfcScan.DataGroupTypes> enabledDataGroups;
        EnumC4450c enumC4450c;
        final GovernmentIdNfcScanComponent component = nfcScan.getComponent();
        String strMo36194b = component.getCardAccessNumberController().mo36194b();
        String strMo36194b2 = component.getDocumentNumberController().mo36194b();
        Date dateM43704b = component.getDateOfBirthController().m43704b();
        Date dateM43704b2 = component.getExpirationDateController().m43704b();
        GovernmentIdNfcScan.Attributes attributes = component.getConfig().getAttributes();
        if (StringsKt.m30512p0(strMo36194b2) || dateM43704b == null || dateM43704b2 == null) {
            context.mo31521b("client_side_nfc_form_validation", new i(context, this, attributes, strMo36194b2, dateM43704b, dateM43704b2, nfcScan, renderState, null));
            return;
        }
        MrzKey mrzKey = new MrzKey(strMo36194b2, dateM43704b2, dateM43704b);
        if (attributes == null || (enabledDataGroups = attributes.getEnabledDataGroups()) == null) {
            listM30218n = C7220p.m30218n(EnumC4450c.Dg1, EnumC4450c.Dg2, EnumC4450c.Sod);
        } else {
            listM30218n = new ArrayList<>();
            Iterator<T> it = enabledDataGroups.iterator();
            while (it.hasNext()) {
                int i10 = e.f18668b[((GovernmentIdNfcScan.DataGroupTypes) it.next()).ordinal()];
                if (i10 == 1) {
                    enumC4450c = EnumC4450c.Dg1;
                } else if (i10 == 2) {
                    enumC4450c = EnumC4450c.Dg2;
                } else if (i10 != 3) {
                    enumC4450c = i10 != 4 ? null : EnumC4450c.Sod;
                } else {
                    enumC4450c = EnumC4450c.Dg14;
                }
                if (enumC4450c != null) {
                    listM30218n.add(enumC4450c);
                }
            }
        }
        C4463p.a aVar = this.nfcScanWorkerFactory;
        String str2 = (attributes == null || (scanDocumentPromptTitle2 = attributes.getScanDocumentPromptTitle()) == null) ? BuildConfig.FLAVOR : scanDocumentPromptTitle2;
        String str3 = (attributes == null || (scanDocumentPrompt = attributes.getScanDocumentPrompt()) == null) ? BuildConfig.FLAVOR : scanDocumentPrompt;
        String str4 = (attributes == null || (authenticating = attributes.getAuthenticating()) == null) ? BuildConfig.FLAVOR : authenticating;
        String str5 = (attributes == null || (reading = attributes.getReading()) == null) ? BuildConfig.FLAVOR : reading;
        String str6 = (attributes == null || (readingTitle = attributes.getReadingTitle()) == null) ? BuildConfig.FLAVOR : readingTitle;
        String str7 = (attributes == null || (authenticatingTitle = attributes.getAuthenticatingTitle()) == null) ? BuildConfig.FLAVOR : authenticatingTitle;
        String string = this.applicationContext.getString(C6910g.f27232C);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str8 = (attributes == null || (scanDocumentSuccessTitle = attributes.getScanDocumentSuccessTitle()) == null) ? BuildConfig.FLAVOR : scanDocumentSuccessTitle;
        String str9 = (attributes == null || (scanDocumentSuccess = attributes.getScanDocumentSuccess()) == null) ? BuildConfig.FLAVOR : scanDocumentSuccess;
        String str10 = (attributes == null || (enableNfcPrompt = attributes.getEnableNfcPrompt()) == null) ? BuildConfig.FLAVOR : enableNfcPrompt;
        String string2 = this.applicationContext.getString(C6910g.f27233D);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = this.applicationContext.getString(C6910g.f27232C);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        if (attributes == null || (scanDocumentError = attributes.getConnectionLostPrompt()) == null) {
            scanDocumentError = attributes != null ? attributes.getScanDocumentError() : null;
            if (scanDocumentError == null) {
                str = BuildConfig.FLAVOR;
            } else {
                str = scanDocumentError;
            }
        } else {
            str = scanDocumentError;
        }
        String string4 = this.applicationContext.getString(C6910g.f27235F);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str11 = (attributes == null || (authenticationErrorPrompt = attributes.getAuthenticationErrorPrompt()) == null) ? BuildConfig.FLAVOR : authenticationErrorPrompt;
        String string5 = this.applicationContext.getString(C6910g.f27235F);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String str12 = (attributes == null || (scanDocumentError2 = attributes.getScanDocumentError()) == null) ? BuildConfig.FLAVOR : scanDocumentError2;
        String string6 = this.applicationContext.getString(C6910g.f27235F);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        C7641w.m31623l(context, aVar.mo21635a(strMo36194b, mrzKey, new PassportNfcStrings(str2, str3, str4, str7, str5, str6, string, str8, str9, str10, string2, string3, str, string4, str11, string5, str12, string6, (attributes == null || (errorModalChipNotDetectedTitle = attributes.getErrorModalChipNotDetectedTitle()) == null) ? BuildConfig.FLAVOR : errorModalChipNotDetectedTitle, (attributes == null || (errorModalChipNotDetectedText = attributes.getErrorModalChipNotDetectedText()) == null) ? BuildConfig.FLAVOR : errorModalChipNotDetectedText, (attributes == null || (errorModalLostConnectionTitle = attributes.getErrorModalLostConnectionTitle()) == null) ? BuildConfig.FLAVOR : errorModalLostConnectionTitle, (attributes == null || (errorModalLostConnectionText = attributes.getErrorModalLostConnectionText()) == null) ? BuildConfig.FLAVOR : errorModalLostConnectionText, (attributes == null || (errorModalIncorrectIdDetailsTitle = attributes.getErrorModalIncorrectIdDetailsTitle()) == null) ? BuildConfig.FLAVOR : errorModalIncorrectIdDetailsTitle, (attributes == null || (errorModalIncorrectIdDetailsText = attributes.getErrorModalIncorrectIdDetailsText()) == null) ? BuildConfig.FLAVOR : errorModalIncorrectIdDetailsText, (attributes == null || (errorModalGenericErrorTitle = attributes.getErrorModalGenericErrorTitle()) == null) ? BuildConfig.FLAVOR : errorModalGenericErrorTitle, (attributes == null || (errorModalGenericErrorText = attributes.getErrorModalGenericErrorText()) == null) ? BuildConfig.FLAVOR : errorModalGenericErrorText, (attributes == null || (errorModalTryAgainButtonText = attributes.getErrorModalTryAgainButtonText()) == null) ? BuildConfig.FLAVOR : errorModalTryAgainButtonText, (attributes == null || (errorModalTroubleshootingTipsButtonText = attributes.getErrorModalTroubleshootingTipsButtonText()) == null) ? BuildConfig.FLAVOR : errorModalTroubleshootingTipsButtonText, (attributes == null || (errorModalReenterIdDetailsButtonText = attributes.getErrorModalReenterIdDetailsButtonText()) == null) ? BuildConfig.FLAVOR : errorModalReenterIdDetailsButtonText, (attributes == null || (scanDocumentPromptTitle = attributes.getScanDocumentPromptTitle()) == null) ? BuildConfig.FLAVOR : scanDocumentPromptTitle, (attributes == null || (rescanDocumentPrompt = attributes.getRescanDocumentPrompt()) == null) ? BuildConfig.FLAVOR : rescanDocumentPrompt, (attributes == null || (successfulScanTransitionComponentName = attributes.getSuccessfulScanTransitionComponentName()) == null) ? BuildConfig.FLAVOR : successfulScanTransitionComponentName, (attributes == null || (unableToScanTransitionComponentName = attributes.getUnableToScanTransitionComponentName()) == null) ? BuildConfig.FLAVOR : unableToScanTransitionComponentName, (attributes == null || (incorrectIdDetailsTransitionComponentName = attributes.getIncorrectIdDetailsTransitionComponentName()) == null) ? BuildConfig.FLAVOR : incorrectIdDetailsTransitionComponentName), listM30218n, renderProps.getStyles(), null, component.getConfig().getStyles()), C7252d0.m30332k(C4463p.class), BuildConfig.FLAVOR, new Function1() { // from class: es.k5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22096o1(this.f18434a, renderState, nfcScan, component, (AbstractC4459l) obj);
            }
        });
    }

    /* JADX INFO: renamed from: q0 */
    public final void m22140q0(final GovernmentIdNfcScanComponent component, final AbstractC4538i4.Displaying renderState, AbstractC7629k<? super Input, AbstractC4538i4, ? extends c, ? extends Object>.a context) {
        m22130C1(component, true, renderState);
        context.mo31523d().mo21498a(C7644z.m31632d(this, null, new Function1() { // from class: es.v4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22103r0(component, renderState, (AbstractC7636r.c) obj);
            }
        }, 1, null));
    }

    /* JADX INFO: renamed from: s0 */
    public final void m22141s0(Input renderProps, final AbstractC4538i4.Displaying renderState, AbstractC7629k<? super Input, AbstractC4538i4, ? extends c, ? extends Object>.a context) {
        final AbstractC4538i4.b pendingAction = renderState.getPendingAction();
        if (pendingAction instanceof AbstractC4538i4.b.CreateReusablePersona) {
            C4583o1.a aVar = this.createReusablePersonaWorkerFactory;
            String sessionToken = renderProps.getSessionToken();
            String inquiryId = renderProps.getInquiryId();
            AbstractC4538i4.b.CreateReusablePersona createReusablePersona = (AbstractC4538i4.b.CreateReusablePersona) pendingAction;
            String url = createReusablePersona.getCreatePersonaSheetComponent().getUrl();
            if (url == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C7641w.m31623l(context, aVar.mo22004a(sessionToken, inquiryId, url, createReusablePersona.getCreatePersonaSheetComponent().getName()), C7252d0.m30332k(C4583o1.class), BuildConfig.FLAVOR, new Function1() { // from class: es.x4
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C4620s6.m22108t0(pendingAction, this, renderState, (C4583o1.b) obj);
                }
            });
            return;
        }
        if (!(pendingAction instanceof AbstractC4538i4.b.VerifyReusablePersona)) {
            if (pendingAction != null) {
                throw new C13944l();
            }
            return;
        }
        C4660x6.a aVar2 = this.verifyReusablePersonaWorkerFactory;
        String sessionToken2 = renderProps.getSessionToken();
        String inquiryId2 = renderProps.getInquiryId();
        AbstractC4538i4.b.VerifyReusablePersona verifyReusablePersona = (AbstractC4538i4.b.VerifyReusablePersona) pendingAction;
        String url2 = verifyReusablePersona.getVerifyPersonaButtonComponent().getUrl();
        if (url2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        C7641w.m31623l(context, aVar2.mo22227a(sessionToken2, inquiryId2, url2, verifyReusablePersona.getVerifyPersonaButtonComponent().getName(), verifyReusablePersona.m21839a()), C7252d0.m30332k(C4660x6.class), BuildConfig.FLAVOR, new Function1() { // from class: es.z4
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22119x0(this.f18874a, renderState, (C4660x6.b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: v1 */
    public final void m22142v1(Input renderProps, final AbstractC4538i4.Displaying renderState, AbstractC7629k<? super Input, AbstractC4538i4, ? extends c, ? extends Object>.a context, AbstractC4538i4.Displaying.JpMyNumberNfcScan jpMyNumberNfcScan) {
        Boolean preferVendorMocks;
        final JpMyNumberNfcScanComponent component = jpMyNumberNfcScan.getComponent();
        JpMyNumberNfcValidOperation jpMyNumberNfcValidOperationM18003k = component.getValidOperation();
        if (jpMyNumberNfcValidOperationM18003k == null) {
            return;
        }
        JpMyNumberNfcScan.Attributes attributes = component.getConfig().getAttributes();
        C7641w.m31623l(context, this.scanJpMyNumberNfcWorkerFactory.mo52600a(jpMyNumberNfcValidOperationM18003k, JpMyNumberNfcStrings.INSTANCE.m52577a(attributes), attributes != null ? attributes.getTransitionComponents() : null, component.getConfig().getStyles(), renderProps.getStyles(), null, (attributes == null || (preferVendorMocks = attributes.getPreferVendorMocks()) == null) ? false : preferVendorMocks.booleanValue()), C7252d0.m30332k(C13906u.class), BuildConfig.FLAVOR, new Function1() { // from class: es.p5
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4620s6.m22117w1(this.f18546a, renderState, component, (AbstractC13894i) obj);
            }
        });
    }
}
