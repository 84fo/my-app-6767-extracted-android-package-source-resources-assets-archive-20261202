package p510vp;

import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.governmentid.video_capture.VideoCaptureConfig;
import com.withpersona.sdk2.inquiry.internal.AbstractC3251j;
import com.withpersona.sdk2.inquiry.internal.AbstractC3280w;
import com.withpersona.sdk2.inquiry.internal.C3230a;
import com.withpersona.sdk2.inquiry.internal.C3231a0;
import com.withpersona.sdk2.inquiry.internal.C3234c;
import com.withpersona.sdk2.inquiry.internal.C3237f;
import com.withpersona.sdk2.inquiry.internal.C3249h;
import com.withpersona.sdk2.inquiry.internal.C3252k;
import com.withpersona.sdk2.inquiry.internal.C3255n;
import com.withpersona.sdk2.inquiry.internal.C3273p;
import com.withpersona.sdk2.inquiry.internal.C3275r;
import com.withpersona.sdk2.inquiry.internal.C3277t;
import com.withpersona.sdk2.inquiry.internal.C3278u;
import com.withpersona.sdk2.inquiry.internal.C3281x;
import com.withpersona.sdk2.inquiry.internal.InterfaceC3253l;
import com.withpersona.sdk2.inquiry.internal.InterfaceC3254m;
import com.withpersona.sdk2.inquiry.internal.network.AbstractC3262a;
import com.withpersona.sdk2.inquiry.internal.network.AbstractC3263b;
import com.withpersona.sdk2.inquiry.internal.network.AbstractC3265d;
import com.withpersona.sdk2.inquiry.internal.network.AbstractC3269h;
import com.withpersona.sdk2.inquiry.internal.network.AbstractC3270i;
import com.withpersona.sdk2.inquiry.internal.network.InterfaceC3268g;
import com.withpersona.sdk2.inquiry.network.core.ErrorResponse;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.core.dto.UiComponentError;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPosition;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPositionKt;
import com.withpersona.sdk2.inquiry.network.dto.government_id.CaptureOptionNativeMobile;
import com.withpersona.sdk2.inquiry.network.dto.government_id.Id;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.TrackingMetadataProvider;
import com.withpersona.sdk2.inquiry.tracking.model.UiFramework;
import es.C4520g2;
import es.C4620s6;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import hr.InquirySessionConfig;
import ir.C6664b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kp.InterfaceC7330d;
import ls.AbstractC7683d;
import ls.C7686g;
import ls.InterfaceC7687h;
import mq.C8174a1;
import mq.C8268m0;
import mq.C8301q5;
import mq.EnumC8188c;
import mq.InterfaceC8359z0;
import mq.PoseConfigs;
import no.C8876n;
import no.C8907u2;
import np.AbstractC8929a0;
import np.C8938f;
import np.C8961q0;
import np.C8966t;
import np.EnumC8933c0;
import np.InterfaceC8957o0;
import org.jetbrains.annotations.NotNull;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p083dr.C3888c;
import p083dr.InterfaceC3886a;
import p083dr.InterfaceC3890e;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p279lp.C7654g;
import p279lp.C7669v;
import p428rq.PoseInfo;
import p484uo.C11843c;
import p485up.C11846a;
import p485up.InquiryAttributes;
import p509vo.C12161d2;
import p509vo.C12178h;
import p509vo.IdConfig;
import p568xn.EnumC12881a;
import p571xq.C12934j;
import p628zn.EnumC13875a;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.collections.IndexedValue;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import to.C11425b;
import to.C11430e;
import to.C11448w;
import to.C11450y;

/* JADX INFO: renamed from: vp.e0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000â\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\bA\b\u0000\u0018\u0000 ¿\u00012\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001:\u0004À\u0001Á\u0001Bç\u0001\b\u0001\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u00102\u001a\u000201\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u00108\u001a\u000207\u0012\b\b\u0001\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u00020\u0003H\u0002¢\u0006\u0004\b?\u0010@J-\u0010F\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020B2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010I\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ-\u0010L\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020K2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\bL\u0010MJ-\u0010O\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020N2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00052\u0006\u0010C\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00052\u0006\u0010C\u001a\u00020TH\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010X\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020WH\u0002¢\u0006\u0004\bX\u0010YJ-\u0010[\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020Z2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\b[\u0010\\J-\u0010^\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020]2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\b^\u0010_J-\u0010a\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020`2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\ba\u0010bJ%\u0010d\u001a\u00020\u00052\u0006\u0010C\u001a\u00020c2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\bd\u0010eJ-\u0010g\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020f2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\bg\u0010hJ-\u0010j\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010C\u001a\u00020i2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\bj\u0010kJ?\u0010r\u001a\u00020\u00052\u0006\u0010A\u001a\u00020\u00022\u0006\u0010m\u001a\u00020l2\b\u0010o\u001a\u0004\u0018\u00010n2\u0006\u0010q\u001a\u00020p2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020>0DH\u0002¢\u0006\u0004\br\u0010sJ%\u0010v\u001a\u00020>2\u0006\u0010C\u001a\u00020\u00032\f\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00030tH\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020>H\u0002¢\u0006\u0004\bx\u0010yJ\u0017\u0010|\u001a\u00020B2\u0006\u0010{\u001a\u00020zH\u0002¢\u0006\u0004\b|\u0010}J\u0014\u0010\u007f\u001a\u00020p*\u00020~H\u0002¢\u0006\u0005\b\u007f\u0010\u0080\u0001J5\u0010\u0085\u0001\u001a\u00020>2\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0007\u0010\u0083\u0001\u001a\u00020~2\f\b\u0002\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001b\u0010\u0088\u0001\u001a\u00020>2\u0007\u0010\u0087\u0001\u001a\u00020\u0004H\u0014¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u001a\u0010\u008a\u0001\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u000f\u0010\u008c\u0001\u001a\u00020>¢\u0006\u0005\b\u008c\u0001\u0010yR\u0016\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0016\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u0010*\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0016\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0016\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0016\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0016\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u0016\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u0016\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u0016\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001¨\u0006Â\u0001"}, m29992d2 = {"Lvp/e0;", "Lls/d;", "Lcom/withpersona/sdk2/inquiry/internal/m;", "Lcom/withpersona/sdk2/inquiry/internal/j;", "Lcom/withpersona/sdk2/inquiry/internal/l;", "Lvp/s0;", "props", "Landroidx/lifecycle/l0;", "savedStateHandle", "Lcom/withpersona/sdk2/inquiry/internal/c$a;", "createInquiryWorker", "Lcom/withpersona/sdk2/inquiry/internal/a$a;", "inquirySessionWorker", "Lcom/withpersona/sdk2/inquiry/internal/n$b;", "pollingWorker", "Lcom/withpersona/sdk2/inquiry/internal/u$a;", "transitionBackWorker", "Lcom/withpersona/sdk2/inquiry/internal/x$a;", "transitionWorkerFactory", "Lcom/withpersona/sdk2/inquiry/internal/a0$a;", "updateInquirySessionWorkerFactory", "Lcom/withpersona/sdk2/inquiry/internal/f$a;", "exchangeOneTimeCodeWorkerFactory", "Lcom/withpersona/sdk2/inquiry/internal/p$a;", "redeemRelaySessionWorkerFactory", "Lvo/d2;", "governmentIdWorkflow", "Lmq/q5;", "selfieWorkflow", "Les/s6;", "uiWorkflow", "Lno/u2;", "documentWorkflow", "Llp/v;", "integrationWorkflow", "Ldr/e;", "externalInquiryController", "Lir/b;", "navigationStateManager", "Ldr/c;", "externalEventLogger", "Lnp/q0;", "uiStepSavedStateHelper", "Lcom/withpersona/sdk2/inquiry/internal/r$a;", "restoreUiStepStateWorkerFactory", "Luo/c$a;", "featureFlagWorkerFactory", "Lto/e;", "featureFlagManager", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingMetadataProvider;", "trackingMetadataProvider", "Lcom/withpersona/sdk2/inquiry/internal/t;", "silentNetworkAuthenticationManager", "Lnp/f;", "deviceMetricsOrchestrator", "Lav/p0;", "coroutineScope", "<init>", "(Lcom/withpersona/sdk2/inquiry/internal/m;Landroidx/lifecycle/l0;Lcom/withpersona/sdk2/inquiry/internal/c$a;Lcom/withpersona/sdk2/inquiry/internal/a$a;Lcom/withpersona/sdk2/inquiry/internal/n$b;Lcom/withpersona/sdk2/inquiry/internal/u$a;Lcom/withpersona/sdk2/inquiry/internal/x$a;Lcom/withpersona/sdk2/inquiry/internal/a0$a;Lcom/withpersona/sdk2/inquiry/internal/f$a;Lcom/withpersona/sdk2/inquiry/internal/p$a;Lvo/d2;Lmq/q5;Les/s6;Lno/u2;Llp/v;Ldr/e;Lir/b;Ldr/c;Lnp/q0;Lcom/withpersona/sdk2/inquiry/internal/r$a;Luo/c$a;Lto/e;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lcom/withpersona/sdk2/inquiry/tracking/TrackingMetadataProvider;Lcom/withpersona/sdk2/inquiry/internal/t;Lnp/f;Lav/p0;)V", "state", BuildConfig.FLAVOR, "G", "(Lcom/withpersona/sdk2/inquiry/internal/j;)V", "renderProps", "Lcom/withpersona/sdk2/inquiry/internal/j$l;", "renderState", "Lkotlin/Function0;", "backAction", "k0", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$l;Lkotlin/jvm/functions/Function0;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$f;", "U", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$f;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$k;", "h0", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$k;Lkotlin/jvm/functions/Function0;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$m;", "l0", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$m;Lkotlin/jvm/functions/Function0;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$d;", "Q", "(Lcom/withpersona/sdk2/inquiry/internal/j$d;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$a;", "M", "(Lcom/withpersona/sdk2/inquiry/internal/j$a;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$g;", "Z", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$g;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$c;", "O", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$c;Lkotlin/jvm/functions/Function0;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$e;", "S", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$e;Lkotlin/jvm/functions/Function0;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$i;", "e0", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$i;Lkotlin/jvm/functions/Function0;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$h;", "c0", "(Lcom/withpersona/sdk2/inquiry/internal/j$h;Lkotlin/jvm/functions/Function0;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$b;", "N", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$b;Lkotlin/jvm/functions/Function0;)Lvp/s0;", "Lcom/withpersona/sdk2/inquiry/internal/j$j;", "g0", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lcom/withpersona/sdk2/inquiry/internal/j$j;Lkotlin/jvm/functions/Function0;)Lvp/s0;", "Lup/e;", "attributes", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;", "styles", BuildConfig.FLAVOR, "didGoBack", "X", "(Lcom/withpersona/sdk2/inquiry/internal/m;Lup/e;Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyle;ZLkotlin/jvm/functions/Function0;)Lvp/s0;", "Lls/g;", "context", "q0", "(Lcom/withpersona/sdk2/inquiry/internal/j;Lls/g;)V", "w0", "()V", "Lnp/o0;", "stepState", "p0", "(Lnp/o0;)Lcom/withpersona/sdk2/inquiry/internal/j$l;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "K", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)Z", BuildConfig.FLAVOR, "sessionToken", "error", "errorMessage", "x0", "(Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;Ljava/lang/String;)V", "output", "z0", "(Lcom/withpersona/sdk2/inquiry/internal/l;)V", "F", "(Lcom/withpersona/sdk2/inquiry/internal/m;)Lcom/withpersona/sdk2/inquiry/internal/j;", "L", "e", "Landroidx/lifecycle/l0;", "f", "Lcom/withpersona/sdk2/inquiry/internal/c$a;", "g", "Lcom/withpersona/sdk2/inquiry/internal/a$a;", "h", "Lcom/withpersona/sdk2/inquiry/internal/n$b;", "i", "Lcom/withpersona/sdk2/inquiry/internal/u$a;", "j", "Lcom/withpersona/sdk2/inquiry/internal/x$a;", "k", "Lcom/withpersona/sdk2/inquiry/internal/a0$a;", "l", "Lcom/withpersona/sdk2/inquiry/internal/f$a;", "m", "Lcom/withpersona/sdk2/inquiry/internal/p$a;", "n", "Lvo/d2;", "o", "Lmq/q5;", "p", "Les/s6;", "q", "Lno/u2;", "r", "Llp/v;", "s", "Ldr/e;", "t", "Lir/b;", "u", "Ldr/c;", "v", "Lnp/q0;", "w", "Lcom/withpersona/sdk2/inquiry/internal/r$a;", "x", "Luo/c$a;", "y", "Lto/e;", "z", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "A", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingMetadataProvider;", "B", "Lcom/withpersona/sdk2/inquiry/internal/t;", "C", "Lnp/f;", "D", "a", "b", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12285e0 extends AbstractC7683d<InterfaceC3254m, AbstractC3251j, InterfaceC3253l, InterfaceC12314s0> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final TrackingMetadataProvider trackingMetadataProvider;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final C3277t silentNetworkAuthenticationManager;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final C8938f deviceMetricsOrchestrator;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C3234c.a createInquiryWorker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C3230a.a inquirySessionWorker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C3255n.b pollingWorker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C3278u.a transitionBackWorker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C3281x.a transitionWorkerFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C3231a0.a updateInquirySessionWorkerFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C3237f.a exchangeOneTimeCodeWorkerFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C3273p.a redeemRelaySessionWorkerFactory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C12161d2 governmentIdWorkflow;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C8301q5 selfieWorkflow;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C4620s6 uiWorkflow;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C8907u2 documentWorkflow;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C7669v integrationWorkflow;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3890e externalInquiryController;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final C8961q0 uiStepSavedStateHelper;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final C3275r.a restoreUiStepStateWorkerFactory;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final C11843c.a featureFlagWorkerFactory;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: vp.e0$b */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\ba\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lvp/e0$b;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/internal/m;", "props", "Landroidx/lifecycle/l0;", "savedStateHandle", "Lvp/e0;", "a", "(Lcom/withpersona/sdk2/inquiry/internal/m;Landroidx/lifecycle/l0;)Lvp/e0;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {
        @NotNull
        /* JADX INFO: renamed from: a */
        C12285e0 mo47680a(@NotNull InterfaceC3254m props, @NotNull C0703l0 savedStateHandle);
    }

    /* JADX INFO: renamed from: vp.e0$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f45278a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f45279b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f45280c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f45281d;

        static {
            int[] iArr = new int[NextStep.Selfie.CaptureMethod.values().length];
            try {
                iArr[NextStep.Selfie.CaptureMethod.ONLY_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NextStep.Selfie.CaptureMethod.PROFILE_AND_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NextStep.Selfie.CaptureMethod.CONFIGURABLE_POSES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f45278a = iArr;
            int[] iArr2 = new int[EnumC8188c.values().length];
            try {
                iArr2[EnumC8188c.V0.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC8188c.V1.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f45279b = iArr2;
            int[] iArr3 = new int[EnumC8933c0.values().length];
            try {
                iArr3[EnumC8933c0.Background.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[EnumC8933c0.Blocking.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            f45280c = iArr3;
            int[] iArr4 = new int[NextStep.Document.StartPage.values().length];
            try {
                iArr4[NextStep.Document.StartPage.PROMPT.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr4[NextStep.Document.StartPage.REVIEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            f45281d = iArr4;
        }
    }

    /* JADX INFO: renamed from: vp.e0$d */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.state.InquiryStateManager$handleState$5", m26366f = "InquiryStateManager.kt", m26367l = {211}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f45282t;

        /* JADX INFO: renamed from: vp.e0$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12285e0 f45284a;

            public a(C12285e0 c12285e0) {
                this.f45284a = c12285e0;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC3886a interfaceC3886a, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (!(interfaceC3886a instanceof InterfaceC3886a.CancelRequest)) {
                    throw new C13944l();
                }
                InterfaceC3886a.CancelRequest cancelRequest = (InterfaceC3886a.CancelRequest) interfaceC3886a;
                C12285e0.m47614I(this.f45284a, cancelRequest.getForce(), cancelRequest.getSkipBackendCall());
                return Unit.f28062a;
            }
        }

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C12285e0.this.new d(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f45282t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h<InterfaceC3886a> interfaceC3920hMo17068c = C12285e0.this.externalInquiryController.mo17068c();
                a aVar = new a(C12285e0.this);
                this.f45282t = 1;
                if (interfaceC3920hMo17068c.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: vp.e0$e */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.state.InquiryStateManager$renderComplete$1", m26366f = "InquiryStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f45285t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC3251j.Complete f45287v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC3251j.Complete complete, InterfaceC4681b<? super e> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f45287v = complete;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C12285e0.this.new e(this.f45287v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f45285t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C12285e0.this.m47679z0(new InterfaceC3253l.Complete(this.f45287v.getInquiryId(), this.f45287v.getInquiryStatus(), this.f45287v.m17091s(), this.f45287v.getSessionToken(), this.f45287v.getRedirectUri()));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: vp.e0$f */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.state.InquiryStateManager$renderUiStep$2", m26366f = "InquiryStateManager.kt", m26367l = {846}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f45288t;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C12285e0.this.new f(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f45288t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f45288t = 1;
                if (C1061z0.m5964b(2000L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7687h interfaceC7687hM31756i = C12285e0.this.m31742d().m31756i();
            AbstractC3251j.UiStepRunning uiStepRunning = interfaceC7687hM31756i instanceof AbstractC3251j.UiStepRunning ? (AbstractC3251j.UiStepRunning) interfaceC7687hM31756i : null;
            if (uiStepRunning == null) {
                return Unit.f28062a;
            }
            C12285e0.this.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, false, null, 1966079, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12285e0(@NotNull InterfaceC3254m props, @NotNull C0703l0 savedStateHandle, @NotNull C3234c.a createInquiryWorker, @NotNull C3230a.a inquirySessionWorker, @NotNull C3255n.b pollingWorker, @NotNull C3278u.a transitionBackWorker, @NotNull C3281x.a transitionWorkerFactory, @NotNull C3231a0.a updateInquirySessionWorkerFactory, @NotNull C3237f.a exchangeOneTimeCodeWorkerFactory, @NotNull C3273p.a redeemRelaySessionWorkerFactory, @NotNull C12161d2 governmentIdWorkflow, @NotNull C8301q5 selfieWorkflow, @NotNull C4620s6 uiWorkflow, @NotNull C8907u2 documentWorkflow, @NotNull C7669v integrationWorkflow, @NotNull InterfaceC3890e externalInquiryController, @NotNull C6664b navigationStateManager, @NotNull C3888c externalEventLogger, @NotNull C8961q0 uiStepSavedStateHelper, @NotNull C3275r.a restoreUiStepStateWorkerFactory, @NotNull C11843c.a featureFlagWorkerFactory, @NotNull C11430e featureFlagManager, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull TrackingMetadataProvider trackingMetadataProvider, @NotNull C3277t silentNetworkAuthenticationManager, @NotNull C8938f deviceMetricsOrchestrator, @NotNull InterfaceC1021p0 coroutineScope) {
        super(props, savedStateHandle, coroutineScope);
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(createInquiryWorker, "createInquiryWorker");
        Intrinsics.checkNotNullParameter(inquirySessionWorker, "inquirySessionWorker");
        Intrinsics.checkNotNullParameter(pollingWorker, "pollingWorker");
        Intrinsics.checkNotNullParameter(transitionBackWorker, "transitionBackWorker");
        Intrinsics.checkNotNullParameter(transitionWorkerFactory, "transitionWorkerFactory");
        Intrinsics.checkNotNullParameter(updateInquirySessionWorkerFactory, "updateInquirySessionWorkerFactory");
        Intrinsics.checkNotNullParameter(exchangeOneTimeCodeWorkerFactory, "exchangeOneTimeCodeWorkerFactory");
        Intrinsics.checkNotNullParameter(redeemRelaySessionWorkerFactory, "redeemRelaySessionWorkerFactory");
        Intrinsics.checkNotNullParameter(governmentIdWorkflow, "governmentIdWorkflow");
        Intrinsics.checkNotNullParameter(selfieWorkflow, "selfieWorkflow");
        Intrinsics.checkNotNullParameter(uiWorkflow, "uiWorkflow");
        Intrinsics.checkNotNullParameter(documentWorkflow, "documentWorkflow");
        Intrinsics.checkNotNullParameter(integrationWorkflow, "integrationWorkflow");
        Intrinsics.checkNotNullParameter(externalInquiryController, "externalInquiryController");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(uiStepSavedStateHelper, "uiStepSavedStateHelper");
        Intrinsics.checkNotNullParameter(restoreUiStepStateWorkerFactory, "restoreUiStepStateWorkerFactory");
        Intrinsics.checkNotNullParameter(featureFlagWorkerFactory, "featureFlagWorkerFactory");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(trackingMetadataProvider, "trackingMetadataProvider");
        Intrinsics.checkNotNullParameter(silentNetworkAuthenticationManager, "silentNetworkAuthenticationManager");
        Intrinsics.checkNotNullParameter(deviceMetricsOrchestrator, "deviceMetricsOrchestrator");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.savedStateHandle = savedStateHandle;
        this.createInquiryWorker = createInquiryWorker;
        this.inquirySessionWorker = inquirySessionWorker;
        this.pollingWorker = pollingWorker;
        this.transitionBackWorker = transitionBackWorker;
        this.transitionWorkerFactory = transitionWorkerFactory;
        this.updateInquirySessionWorkerFactory = updateInquirySessionWorkerFactory;
        this.exchangeOneTimeCodeWorkerFactory = exchangeOneTimeCodeWorkerFactory;
        this.redeemRelaySessionWorkerFactory = redeemRelaySessionWorkerFactory;
        this.governmentIdWorkflow = governmentIdWorkflow;
        this.selfieWorkflow = selfieWorkflow;
        this.uiWorkflow = uiWorkflow;
        this.documentWorkflow = documentWorkflow;
        this.integrationWorkflow = integrationWorkflow;
        this.externalInquiryController = externalInquiryController;
        this.navigationStateManager = navigationStateManager;
        this.externalEventLogger = externalEventLogger;
        this.uiStepSavedStateHelper = uiStepSavedStateHelper;
        this.restoreUiStepStateWorkerFactory = restoreUiStepStateWorkerFactory;
        this.featureFlagWorkerFactory = featureFlagWorkerFactory;
        this.featureFlagManager = featureFlagManager;
        this.trackingEventsLogger = trackingEventsLogger;
        this.trackingMetadataProvider = trackingMetadataProvider;
        this.silentNetworkAuthenticationManager = silentNetworkAuthenticationManager;
        this.deviceMetricsOrchestrator = deviceMetricsOrchestrator;
        if (m31742d().m31756i() == null) {
            m31744f(m47657F(props));
        } else {
            AbstractC3251j abstractC3251j = (AbstractC3251j) m31742d().m31756i();
            if (abstractC3251j instanceof AbstractC3251j.UiStepRunning) {
                m31744f(AbstractC3251j.UiStepRunning.m17212r((AbstractC3251j.UiStepRunning) abstractC3251j, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, true, null, 1572863, null));
            }
        }
        m31742d().m31761o(new Function1() { // from class: vp.j
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47609B(this.f45335a, (AbstractC3251j) obj);
            }
        });
    }

    /* JADX INFO: renamed from: B */
    public static final Unit m47609B(C12285e0 c12285e0, AbstractC3251j abstractC3251j) {
        if (abstractC3251j == null) {
            return Unit.f28062a;
        }
        c12285e0.m47658G(abstractC3251j);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H */
    public static final Unit m47613H(C12285e0 c12285e0) {
        m47615J(c12285e0, false, false, 4, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I */
    public static final void m47614I(C12285e0 c12285e0, boolean z10, boolean z11) {
        AbstractC3251j abstractC3251j = (AbstractC3251j) c12285e0.m31742d().m31756i();
        if (abstractC3251j == null) {
            return;
        }
        String inquiryId = abstractC3251j.getInquiryId();
        String sessionToken = abstractC3251j.getSessionToken();
        StepStyle styles = abstractC3251j.getStyles();
        NextStep.CancelDialog cancelDialog = abstractC3251j.getCancelDialog();
        String title = cancelDialog != null ? cancelDialog.getTitle() : null;
        NextStep.CancelDialog cancelDialog2 = abstractC3251j.getCancelDialog();
        String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
        NextStep.CancelDialog cancelDialog3 = abstractC3251j.getCancelDialog();
        String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
        NextStep.CancelDialog cancelDialog4 = abstractC3251j.getCancelDialog();
        c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, z10, z11, null, Barcode.FORMAT_UPC_A, null));
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ void m47615J(C12285e0 c12285e0, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        m47614I(c12285e0, z10, z11);
    }

    /* JADX INFO: renamed from: P */
    public static final Unit m47616P(C12285e0 c12285e0, AbstractC3251j.CreateInquirySession createInquirySession, AbstractC3263b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC3263b.Success) {
            AbstractC3263b.Success success = (AbstractC3263b.Success) it;
            c12285e0.m31744f(new AbstractC3251j.LoadFeatureFlagSession(createInquirySession.getInquiryId(), success.getSessionToken(), success.getTrackingEventsUrl(), success.getInquirySessionConfig()));
            c12285e0.externalEventLogger.m19865b(new InterfaceC7330d.StartEvent(createInquirySession.getInquiryId(), C3249h.INSTANCE.m17047a(success.getSessionToken())));
        } else {
            if (!(it instanceof AbstractC3263b.Error)) {
                throw new C13944l();
            }
            m47655y0(c12285e0, createInquirySession.getSessionToken(), ((AbstractC3263b.Error) it).getCause(), null, 4, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R */
    public static final Unit m47617R(C12285e0 c12285e0, AbstractC3251j.DocumentStepRunning documentStepRunning, C8907u2.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C8907u2.c.b.f33881a)) {
            String inquiryId = documentStepRunning.getInquiryId();
            String sessionToken = documentStepRunning.getSessionToken();
            StepStyles.DocumentStepStyle styles = documentStepRunning.getStyles();
            NextStep.CancelDialog cancelDialog = documentStepRunning.getCancelDialog();
            String title = cancelDialog != null ? cancelDialog.getTitle() : null;
            NextStep.CancelDialog cancelDialog2 = documentStepRunning.getCancelDialog();
            String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
            NextStep.CancelDialog cancelDialog3 = documentStepRunning.getCancelDialog();
            String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
            NextStep.CancelDialog cancelDialog4 = documentStepRunning.getCancelDialog();
            c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, false, false, null, 896, null));
        } else if (Intrinsics.m30301c(it, C8907u2.c.a.f33880a)) {
            c12285e0.m31744f(AbstractC3251j.DocumentStepRunning.m17107r(documentStepRunning, null, null, null, AbstractC3280w.c.f14276a, null, null, null, null, null, null, null, null, null, null, 16375, null));
        } else if (it instanceof C8907u2.c.Errored) {
            C8907u2.c.Errored c14185c = (C8907u2.c.Errored) it;
            if (c12285e0.m47659K(c14185c.getCause())) {
                c12285e0.m31744f(c12285e0.m47675p0(documentStepRunning));
            } else {
                m47655y0(c12285e0, documentStepRunning.getSessionToken(), c14185c.getCause(), null, 4, null);
            }
        } else {
            if (!Intrinsics.m30301c(it, C8907u2.c.d.f33883a)) {
                throw new C13944l();
            }
            c12285e0.m31744f(AbstractC3251j.DocumentStepRunning.m17107r(documentStepRunning, null, null, null, new AbstractC3280w.UpdateInquirySession(null, false), null, null, null, null, null, null, null, null, null, null, 16375, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T */
    public static final Unit m47618T(C12285e0 c12285e0, AbstractC3251j.ExchangeOneTimeCode exchangeOneTimeCode, AbstractC3265d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC3265d.Success) {
            AbstractC3265d.Success success = (AbstractC3265d.Success) it;
            if (success.getSessionToken() == null) {
                c12285e0.m31744f(new AbstractC3251j.CreateInquirySession(success.getInquiryId(), null, null, 6, null));
            } else {
                String inquiryId = success.getInquiryId();
                String sessionToken = success.getSessionToken();
                String trackingEventsUrl = success.getTrackingEventsUrl();
                InquirySessionConfig inquirySessionConfig = success.getInquirySessionConfig();
                if (inquirySessionConfig == null) {
                    inquirySessionConfig = InquirySessionConfig.INSTANCE.m27221a();
                }
                c12285e0.m31744f(new AbstractC3251j.LoadFeatureFlagSession(inquiryId, sessionToken, trackingEventsUrl, inquirySessionConfig));
            }
        } else {
            if (!(it instanceof AbstractC3265d.Error)) {
                throw new C13944l();
            }
            m47655y0(c12285e0, exchangeOneTimeCode.getSessionToken(), ((AbstractC3265d.Error) it).getCause(), null, 4, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V */
    public static final Unit m47619V(C12285e0 c12285e0, AbstractC3251j.GovernmentIdStepRunning governmentIdStepRunning, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C12161d2.b.C14250b.f44462a)) {
            String inquiryId = governmentIdStepRunning.getInquiryId();
            String sessionToken = governmentIdStepRunning.getSessionToken();
            StepStyles.GovernmentIdStepStyle styles = governmentIdStepRunning.getStyles();
            NextStep.CancelDialog cancelDialog = governmentIdStepRunning.getCancelDialog();
            String title = cancelDialog != null ? cancelDialog.getTitle() : null;
            NextStep.CancelDialog cancelDialog2 = governmentIdStepRunning.getCancelDialog();
            String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
            NextStep.CancelDialog cancelDialog3 = governmentIdStepRunning.getCancelDialog();
            String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
            NextStep.CancelDialog cancelDialog4 = governmentIdStepRunning.getCancelDialog();
            c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, false, false, null, 896, null));
        } else if (it instanceof C12161d2.b.c) {
            C12161d2.b.c cVar = (C12161d2.b.c) it;
            if (c12285e0.m47659K(cVar.getCause())) {
                c12285e0.m31744f(c12285e0.m47675p0(governmentIdStepRunning));
            } else {
                m47655y0(c12285e0, governmentIdStepRunning.getSessionToken(), cVar.getCause(), null, 4, null);
            }
        } else if (Intrinsics.m30301c(it, C12161d2.b.d.f44464a)) {
            c12285e0.m31744f(AbstractC3251j.GovernmentIdStepRunning.m17121r(governmentIdStepRunning, null, null, null, new AbstractC3280w.UpdateInquirySession(null, false), null, null, null, null, null, null, false, false, null, null, null, 0, 0L, null, null, false, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, -9, 63, null));
        } else {
            if (!Intrinsics.m30301c(it, C12161d2.b.a.f44461a)) {
                throw new C13944l();
            }
            c12285e0.m31744f(AbstractC3251j.GovernmentIdStepRunning.m17121r(governmentIdStepRunning, null, null, null, AbstractC3280w.c.f14276a, null, null, null, null, null, null, false, false, null, null, null, 0, 0L, null, null, false, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, -9, 63, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W */
    public static final Unit m47620W(C12285e0 c12285e0, AbstractC3251j.GovernmentIdStepRunning governmentIdStepRunning, C12161d2.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C12161d2.b.C14250b.f44462a)) {
            String inquiryId = governmentIdStepRunning.getInquiryId();
            String sessionToken = governmentIdStepRunning.getSessionToken();
            StepStyles.GovernmentIdStepStyle styles = governmentIdStepRunning.getStyles();
            NextStep.CancelDialog cancelDialog = governmentIdStepRunning.getCancelDialog();
            String title = cancelDialog != null ? cancelDialog.getTitle() : null;
            NextStep.CancelDialog cancelDialog2 = governmentIdStepRunning.getCancelDialog();
            String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
            NextStep.CancelDialog cancelDialog3 = governmentIdStepRunning.getCancelDialog();
            String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
            NextStep.CancelDialog cancelDialog4 = governmentIdStepRunning.getCancelDialog();
            c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, false, false, null, 896, null));
        } else if (it instanceof C12161d2.b.c) {
            C12161d2.b.c cVar = (C12161d2.b.c) it;
            if (c12285e0.m47659K(cVar.getCause())) {
                c12285e0.m31744f(c12285e0.m47675p0(governmentIdStepRunning));
            } else {
                m47655y0(c12285e0, governmentIdStepRunning.getSessionToken(), cVar.getCause(), null, 4, null);
            }
        } else if (Intrinsics.m30301c(it, C12161d2.b.d.f44464a)) {
            c12285e0.m31744f(AbstractC3251j.GovernmentIdStepRunning.m17121r(governmentIdStepRunning, null, null, null, new AbstractC3280w.UpdateInquirySession(null, false), null, null, null, null, null, null, false, false, null, null, null, 0, 0L, null, null, false, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, -9, 63, null));
        } else {
            if (!Intrinsics.m30301c(it, C12161d2.b.a.f44461a)) {
                throw new C13944l();
            }
            c12285e0.m31744f(AbstractC3251j.GovernmentIdStepRunning.m17121r(governmentIdStepRunning, null, null, null, AbstractC3280w.c.f14276a, null, null, null, null, null, null, false, false, null, null, null, 0, 0L, null, null, false, null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, null, -9, 63, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y */
    public static final Unit m47621Y(C12285e0 c12285e0, InquiryAttributes inquiryAttributes, AbstractC3262a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC3262a.Success) {
            AbstractC3262a.Success success = (AbstractC3262a.Success) it;
            String redirectUri = success.getRedirectUri();
            if (redirectUri != null) {
                c12285e0.savedStateHandle.m3697i("redirect_uri", redirectUri);
            }
            if (C12934j.m49518e(success.getInquiryId())) {
                c12285e0.m47679z0(new InterfaceC3253l.ReinitializeWithFallbackMode(success.getInquiryId(), success.getFallbackSessionToken()));
            } else {
                c12285e0.m31744f(new AbstractC3251j.CreateInquirySession(success.getInquiryId(), null, success.getInquirySession(), 2, null));
            }
        } else {
            if (!(it instanceof AbstractC3262a.Error)) {
                throw new C13944l();
            }
            AbstractC3262a.Error error = (AbstractC3262a.Error) it;
            c12285e0.m47678x0(inquiryAttributes.getSessionToken(), error.getCause(), error.getDebugMessage());
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a0 */
    public static final Unit m47622a0(C12285e0 c12285e0, AbstractC3251j.IntegrationStepRunning integrationStepRunning, C7669v.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.m30301c(it, C7669v.c.C14139c.f29226a)) {
            if (Intrinsics.m30301c(it, C7669v.c.d.f29227a)) {
                c12285e0.m31744f(AbstractC3251j.IntegrationStepRunning.m17155r(integrationStepRunning, null, null, null, new AbstractC3280w.UpdateInquirySession(null, false), null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, 1048567, null));
            } else if (Intrinsics.m30301c(it, C7669v.c.a.f29224a)) {
                c12285e0.m31744f(AbstractC3251j.IntegrationStepRunning.m17155r(integrationStepRunning, null, null, null, AbstractC3280w.c.f14276a, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, 1048567, null));
            } else {
                if (!Intrinsics.m30301c(it, C7669v.c.b.f29225a)) {
                    throw new C13944l();
                }
                String inquiryId = integrationStepRunning.getInquiryId();
                String sessionToken = integrationStepRunning.getSessionToken();
                StepStyles.IntegrationStepStyle styles = integrationStepRunning.getStyles();
                NextStep.CancelDialog cancelDialog = integrationStepRunning.getCancelDialog();
                String title = cancelDialog != null ? cancelDialog.getTitle() : null;
                NextStep.CancelDialog cancelDialog2 = integrationStepRunning.getCancelDialog();
                String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
                NextStep.CancelDialog cancelDialog3 = integrationStepRunning.getCancelDialog();
                String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
                NextStep.CancelDialog cancelDialog4 = integrationStepRunning.getCancelDialog();
                c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, false, false, null, 896, null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b0 */
    public static final Unit m47623b0(C12285e0 c12285e0, AbstractC3251j.IntegrationStepRunning integrationStepRunning, C7669v.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!Intrinsics.m30301c(it, C7669v.c.C14139c.f29226a)) {
            if (Intrinsics.m30301c(it, C7669v.c.d.f29227a)) {
                c12285e0.m31744f(AbstractC3251j.IntegrationStepRunning.m17155r(integrationStepRunning, null, null, null, new AbstractC3280w.UpdateInquirySession(null, false), null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, 1048567, null));
            } else if (Intrinsics.m30301c(it, C7669v.c.a.f29224a)) {
                c12285e0.m31744f(AbstractC3251j.IntegrationStepRunning.m17155r(integrationStepRunning, null, null, null, AbstractC3280w.c.f14276a, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, 1048567, null));
            } else {
                if (!Intrinsics.m30301c(it, C7669v.c.b.f29225a)) {
                    throw new C13944l();
                }
                String inquiryId = integrationStepRunning.getInquiryId();
                String sessionToken = integrationStepRunning.getSessionToken();
                StepStyles.IntegrationStepStyle styles = integrationStepRunning.getStyles();
                NextStep.CancelDialog cancelDialog = integrationStepRunning.getCancelDialog();
                String title = cancelDialog != null ? cancelDialog.getTitle() : null;
                NextStep.CancelDialog cancelDialog2 = integrationStepRunning.getCancelDialog();
                String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
                NextStep.CancelDialog cancelDialog3 = integrationStepRunning.getCancelDialog();
                String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
                NextStep.CancelDialog cancelDialog4 = integrationStepRunning.getCancelDialog();
                c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, false, false, null, 896, null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d0 */
    public static final Unit m47624d0(C12285e0 c12285e0, AbstractC3251j.LoadFeatureFlagSession loadFeatureFlagSession, C11843c.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!(it instanceof C11843c.b.Success) && !(it instanceof C11843c.b.a)) {
            throw new C13944l();
        }
        c12285e0.trackingEventsLogger.setIsEnabled(!c12285e0.m31740b().getValue().mo17255Q());
        c12285e0.trackingMetadataProvider.setFeatureFlags(c12285e0.featureFlagManager.m44601b());
        TrackingEventsLogger.logInquiryStartEvent$default(c12285e0.trackingEventsLogger, C3252k.m17227a(c12285e0.m31740b().getValue(), c12285e0.featureFlagManager.m44600a(C11448w.f42069a) ? UiFramework.PersonaWorkflow : UiFramework.SquareWorkflow), false, 2, null);
        if (c12285e0.featureFlagManager.m44600a(C11425b.f42028a)) {
            c12285e0.deviceMetricsOrchestrator.m36633a(loadFeatureFlagSession.getSessionToken());
        }
        c12285e0.m31744f(new AbstractC3251j.ShowLoadingSpinner(loadFeatureFlagSession.getSessionToken(), loadFeatureFlagSession.getTrackingEventsUrl(), null, loadFeatureFlagSession.getInquiryId(), null, true, loadFeatureFlagSession.getInquirySessionConfig(), 4, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f0 */
    public static final Unit m47625f0(C12285e0 c12285e0, AbstractC3251j.RedeemRelaySession redeemRelaySession, InterfaceC3268g it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof InterfaceC3268g.Success) {
            InterfaceC3268g.Success success = (InterfaceC3268g.Success) it;
            if (success.getSessionToken() == null) {
                c12285e0.m31744f(new AbstractC3251j.CreateInquirySession(success.getInquiryId(), null, null, 6, null));
            } else {
                String inquiryId = success.getInquiryId();
                String sessionToken = success.getSessionToken();
                InquirySessionConfig inquirySessionConfig = success.getInquirySessionConfig();
                if (inquirySessionConfig == null) {
                    inquirySessionConfig = InquirySessionConfig.INSTANCE.m27221a();
                }
                c12285e0.m31744f(new AbstractC3251j.LoadFeatureFlagSession(inquiryId, sessionToken, null, inquirySessionConfig, 4, null));
            }
        } else {
            if (!(it instanceof InterfaceC3268g.Error)) {
                throw new C13944l();
            }
            m47655y0(c12285e0, redeemRelaySession.getSessionToken(), ((InterfaceC3268g.Error) it).getCause(), null, 4, null);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Unit m47629i0(C12285e0 c12285e0, AbstractC3251j.SelfieStepRunning selfieStepRunning, C8301q5.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C8301q5.c.b.f31000a)) {
            String inquiryId = selfieStepRunning.getInquiryId();
            String sessionToken = selfieStepRunning.getSessionToken();
            StepStyles.SelfieStepStyle styles = selfieStepRunning.getStyles();
            NextStep.CancelDialog cancelDialog = selfieStepRunning.getCancelDialog();
            String title = cancelDialog != null ? cancelDialog.getTitle() : null;
            NextStep.CancelDialog cancelDialog2 = selfieStepRunning.getCancelDialog();
            String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
            NextStep.CancelDialog cancelDialog3 = selfieStepRunning.getCancelDialog();
            String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
            NextStep.CancelDialog cancelDialog4 = selfieStepRunning.getCancelDialog();
            c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, false, false, null, 896, null));
        } else if (Intrinsics.m30301c(it, C8301q5.c.d.f31002a)) {
            c12285e0.m31744f(AbstractC3251j.SelfieStepRunning.m17178r(selfieStepRunning, null, null, null, new AbstractC3280w.UpdateInquirySession(null, false), null, null, null, null, null, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, -9, 1, null));
        } else if (Intrinsics.m30301c(it, C8301q5.c.a.f30999a)) {
            c12285e0.m31744f(AbstractC3251j.SelfieStepRunning.m17178r(selfieStepRunning, null, null, null, AbstractC3280w.c.f14276a, null, null, null, null, null, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, -9, 1, null));
        } else {
            if (!(it instanceof C8301q5.c.Error)) {
                throw new C13944l();
            }
            C8301q5.c.Error c14153c = (C8301q5.c.Error) it;
            if (c12285e0.m47659K(c14153c.getCause())) {
                c12285e0.m31744f(c12285e0.m47675p0(selfieStepRunning));
            } else {
                m47655y0(c12285e0, selfieStepRunning.getSessionToken(), c14153c.getCause(), null, 4, null);
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j0 */
    public static final Unit m47631j0(C12285e0 c12285e0, AbstractC3251j.SelfieStepRunning selfieStepRunning, C8301q5.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C8301q5.c.b.f31000a)) {
            String inquiryId = selfieStepRunning.getInquiryId();
            String sessionToken = selfieStepRunning.getSessionToken();
            StepStyles.SelfieStepStyle styles = selfieStepRunning.getStyles();
            NextStep.CancelDialog cancelDialog = selfieStepRunning.getCancelDialog();
            String title = cancelDialog != null ? cancelDialog.getTitle() : null;
            NextStep.CancelDialog cancelDialog2 = selfieStepRunning.getCancelDialog();
            String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
            NextStep.CancelDialog cancelDialog3 = selfieStepRunning.getCancelDialog();
            String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
            NextStep.CancelDialog cancelDialog4 = selfieStepRunning.getCancelDialog();
            c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, false, false, null, 896, null));
        } else if (Intrinsics.m30301c(it, C8301q5.c.d.f31002a)) {
            c12285e0.m31744f(AbstractC3251j.SelfieStepRunning.m17178r(selfieStepRunning, null, null, null, new AbstractC3280w.UpdateInquirySession(null, false), null, null, null, null, null, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, -9, 1, null));
        } else if (Intrinsics.m30301c(it, C8301q5.c.a.f30999a)) {
            c12285e0.m31744f(AbstractC3251j.SelfieStepRunning.m17178r(selfieStepRunning, null, null, null, AbstractC3280w.c.f14276a, null, null, null, null, null, false, false, null, false, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, -9, 1, null));
        } else {
            if (!(it instanceof C8301q5.c.Error)) {
                throw new C13944l();
            }
            C8301q5.c.Error c14153c = (C8301q5.c.Error) it;
            if (c12285e0.m47659K(c14153c.getCause())) {
                c12285e0.m31744f(c12285e0.m47675p0(selfieStepRunning));
            } else {
                m47655y0(c12285e0, selfieStepRunning.getSessionToken(), c14153c.getCause(), null, 4, null);
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m0 */
    public static final Unit m47635m0(C12285e0 c12285e0, AbstractC3251j.UiStepRunning uiStepRunning, C4620s6.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C4620s6.c.b.f18632a)) {
            String inquiryId = uiStepRunning.getInquiryId();
            String sessionToken = uiStepRunning.getSessionToken();
            StepStyles.UiStepStyle styles = uiStepRunning.getStyles();
            NextStep.CancelDialog cancelDialog = uiStepRunning.getCancelDialog();
            String title = cancelDialog != null ? cancelDialog.getTitle() : null;
            NextStep.CancelDialog cancelDialog2 = uiStepRunning.getCancelDialog();
            String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
            NextStep.CancelDialog cancelDialog3 = uiStepRunning.getCancelDialog();
            String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
            NextStep.CancelDialog cancelDialog4 = uiStepRunning.getCancelDialog();
            c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, false, false, null, 896, null));
        } else if (it instanceof C4620s6.c.d) {
            C4620s6.c.d dVar = (C4620s6.c.d) it;
            if (c12285e0.m47659K(dVar.getCause())) {
                c12285e0.m31744f(c12285e0.m47675p0(uiStepRunning));
            } else {
                c12285e0.m47678x0(uiStepRunning.getSessionToken(), dVar.getCause(), dVar.getMessage());
            }
        } else if (it instanceof C4620s6.c.FinishedWithoutTransition) {
            C4620s6.c.FinishedWithoutTransition fVar = (C4620s6.c.FinishedWithoutTransition) it;
            c12285e0.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning, null, null, null, new AbstractC3280w.Transitioning(new C3281x.TransitionData(fVar.getFromComponent(), fVar.m22166a(), fVar.getFromStep())), null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, false, null, 2097143, null));
        } else if (it instanceof C4620s6.c.FinishedWithTransition) {
            c12285e0.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning, null, null, null, new AbstractC3280w.UpdateInquirySession(null, ((C4620s6.c.FinishedWithTransition) it).getCanReuseWorkflow()), null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, false, null, 2097143, null));
        } else if (it instanceof C4620s6.c.a) {
            c12285e0.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning, null, null, null, AbstractC3280w.c.f14276a, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, false, null, 2097143, null));
        } else {
            if (!(it instanceof C4620s6.c.C14070c)) {
                throw new C13944l();
            }
            c12285e0.m47679z0(new InterfaceC3253l.Complete(uiStepRunning.getInquiryId(), uiStepRunning.getInquiryStatus(), uiStepRunning.m17220v(), uiStepRunning.getSessionToken(), uiStepRunning.getRedirectUri()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n0 */
    public static final Unit m47637n0(C12285e0 c12285e0, AbstractC3251j.UiStepRunning uiStepRunning, C4620s6.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C4620s6.c.b.f18632a)) {
            String inquiryId = uiStepRunning.getInquiryId();
            String sessionToken = uiStepRunning.getSessionToken();
            StepStyles.UiStepStyle styles = uiStepRunning.getStyles();
            NextStep.CancelDialog cancelDialog = uiStepRunning.getCancelDialog();
            String title = cancelDialog != null ? cancelDialog.getTitle() : null;
            NextStep.CancelDialog cancelDialog2 = uiStepRunning.getCancelDialog();
            String prompt = cancelDialog2 != null ? cancelDialog2.getPrompt() : null;
            NextStep.CancelDialog cancelDialog3 = uiStepRunning.getCancelDialog();
            String btnResume = cancelDialog3 != null ? cancelDialog3.getBtnResume() : null;
            NextStep.CancelDialog cancelDialog4 = uiStepRunning.getCancelDialog();
            c12285e0.m47679z0(new InterfaceC3253l.Cancel(inquiryId, sessionToken, styles, title, prompt, btnResume, cancelDialog4 != null ? cancelDialog4.getBtnSubmit() : null, false, false, null, 896, null));
        } else if (it instanceof C4620s6.c.d) {
            C4620s6.c.d dVar = (C4620s6.c.d) it;
            if (c12285e0.m47659K(dVar.getCause())) {
                c12285e0.m31744f(c12285e0.m47675p0(uiStepRunning));
            } else {
                c12285e0.m47678x0(uiStepRunning.getSessionToken(), dVar.getCause(), dVar.getMessage());
            }
        } else if (it instanceof C4620s6.c.FinishedWithoutTransition) {
            C4620s6.c.FinishedWithoutTransition fVar = (C4620s6.c.FinishedWithoutTransition) it;
            c12285e0.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning, null, null, null, new AbstractC3280w.Transitioning(new C3281x.TransitionData(fVar.getFromComponent(), fVar.m22166a(), fVar.getFromStep())), null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, false, null, 2097143, null));
        } else if (it instanceof C4620s6.c.FinishedWithTransition) {
            c12285e0.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning, null, null, null, new AbstractC3280w.UpdateInquirySession(null, ((C4620s6.c.FinishedWithTransition) it).getCanReuseWorkflow()), null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, false, null, 2097143, null));
        } else if (it instanceof C4620s6.c.a) {
            c12285e0.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning, null, null, null, AbstractC3280w.c.f14276a, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, false, null, 2097143, null));
        } else {
            if (!(it instanceof C4620s6.c.C14070c)) {
                throw new C13944l();
            }
            c12285e0.m47679z0(new InterfaceC3253l.Complete(uiStepRunning.getInquiryId(), uiStepRunning.getInquiryStatus(), uiStepRunning.m17220v(), uiStepRunning.getSessionToken(), uiStepRunning.getRedirectUri()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m47639o0(C12285e0 c12285e0, AbstractC3251j.UiStepRunning uiStepRunning, C3275r.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C3275r.b.a.f14244a)) {
            if (!(c12285e0.m31742d().m31756i() instanceof AbstractC3251j.UiStepRunning)) {
                return Unit.f28062a;
            }
            c12285e0.m31744f(c12285e0.m47675p0(uiStepRunning));
        } else {
            if (!(it instanceof C3275r.b.C14022b)) {
                throw new C13944l();
            }
            InterfaceC7687h interfaceC7687hM31756i = c12285e0.m31742d().m31756i();
            AbstractC3251j.UiStepRunning uiStepRunning2 = interfaceC7687hM31756i instanceof AbstractC3251j.UiStepRunning ? (AbstractC3251j.UiStepRunning) interfaceC7687hM31756i : null;
            if (uiStepRunning2 == null) {
                return Unit.f28062a;
            }
            c12285e0.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning2, null, null, null, null, null, null, null, null, null, ((C3275r.b.C14022b) it).m17488a(), false, false, false, null, null, null, null, null, null, false, null, 1572351, null));
        }
        return Unit.f28062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r0 */
    public static final void m47643r0(C12285e0 c12285e0, AbstractC3251j abstractC3251j, String str, InternalErrorInfo internalErrorInfo) {
        Collection<UiComponentError> collectionValues;
        if (!(internalErrorInfo instanceof InternalErrorInfo.NetworkErrorInfo)) {
            if (!(internalErrorInfo instanceof InternalErrorInfo.CameraErrorInfo) && !(internalErrorInfo instanceof InternalErrorInfo.ConfigurationErrorInfo) && !(internalErrorInfo instanceof InternalErrorInfo.IntegrationErrorInfo) && !(internalErrorInfo instanceof InternalErrorInfo.NoDiskSpaceErrorInfo) && !(internalErrorInfo instanceof InternalErrorInfo.PermissionErrorInfo) && !(internalErrorInfo instanceof InternalErrorInfo.UnknownErrorInfo) && !(internalErrorInfo instanceof InternalErrorInfo.WebRtcIntegrationErrorInfo) && !(internalErrorInfo instanceof InternalErrorInfo.InvalidOneTimeLinkCode)) {
                throw new C13944l();
            }
            m47655y0(c12285e0, str, internalErrorInfo, null, 4, null);
            return;
        }
        InternalErrorInfo.NetworkErrorInfo networkErrorInfo = (InternalErrorInfo.NetworkErrorInfo) internalErrorInfo;
        ErrorResponse.Error responseError = networkErrorInfo.getResponseError();
        arrayList = null;
        ArrayList arrayList = null;
        if (responseError instanceof ErrorResponse.Error.InvalidFieldValueError) {
            InterfaceC7687h interfaceC7687hM31756i = c12285e0.m31742d().m31756i();
            AbstractC3251j.UiStepRunning uiStepRunning = interfaceC7687hM31756i instanceof AbstractC3251j.UiStepRunning ? (AbstractC3251j.UiStepRunning) interfaceC7687hM31756i : null;
            if (uiStepRunning == null) {
                return;
            }
            Map<String, UiComponentError> details = ((ErrorResponse.Error.InvalidFieldValueError) responseError).getDetails();
            if (details != null && (collectionValues = details.values()) != null) {
                Collection<UiComponentError> collection = collectionValues;
                arrayList = new ArrayList(C7222q.m30228u(collection, 10));
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C4520g2((UiComponentError) it.next(), 0L, 2, null));
                }
            }
            c12285e0.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, arrayList, null, null, false, null, 2031607, null));
            return;
        }
        if (responseError instanceof ErrorResponse.Error.InconsistentTransitionError) {
            if (abstractC3251j instanceof InterfaceC8957o0) {
                c12285e0.m31744f(c12285e0.m47675p0((InterfaceC8957o0) abstractC3251j));
                return;
            } else {
                m47655y0(c12285e0, str, internalErrorInfo, null, 4, null);
                return;
            }
        }
        if (!(responseError instanceof ErrorResponse.Error.FieldNotFoundError) && !(responseError instanceof ErrorResponse.Error.InactiveTemplateError) && !(responseError instanceof ErrorResponse.Error.InvalidConfigError) && !(responseError instanceof ErrorResponse.Error.RateLimitExceededError) && !(responseError instanceof ErrorResponse.Error.TransitionFromTerminalStateError) && !(responseError instanceof ErrorResponse.Error.UnauthenticatedError) && !(responseError instanceof ErrorResponse.Error.UnknownError) && responseError != null) {
            throw new C13944l();
        }
        if (!networkErrorInfo.isRecoverable()) {
            m47655y0(c12285e0, str, internalErrorInfo, null, 4, null);
            return;
        }
        InterfaceC7687h interfaceC7687hM31756i2 = c12285e0.m31742d().m31756i();
        AbstractC3251j.UiStepRunning uiStepRunning2 = interfaceC7687hM31756i2 instanceof AbstractC3251j.UiStepRunning ? (AbstractC3251j.UiStepRunning) interfaceC7687hM31756i2 : null;
        if (uiStepRunning2 == null) {
            return;
        }
        c12285e0.m31744f(AbstractC3251j.UiStepRunning.m17212r(uiStepRunning2, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, networkErrorInfo, null, false, null, 1966071, null));
    }

    /* JADX INFO: renamed from: s0 */
    public static final Unit m47645s0(C12285e0 c12285e0, AbstractC3251j abstractC3251j, String str, C3281x.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C3281x.b.Error) {
            m47643r0(c12285e0, abstractC3251j, str, ((C3281x.b.Error) it).getCause());
        } else {
            if (!(it instanceof C3281x.b.Success)) {
                throw new C13944l();
            }
            AbstractC3251j abstractC3251j2 = (AbstractC3251j) c12285e0.m31742d().m31756i();
            if (abstractC3251j2 == null) {
                return Unit.f28062a;
            }
            c12285e0.m31744f(abstractC3251j2.m17087p(new AbstractC3280w.UpdateInquirySession(((C3281x.b.Success) it).getNextState(), false)));
        }
        return Unit.f28062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t0 */
    public static final Unit m47647t0(C12285e0 c12285e0, String str, AbstractC3280w abstractC3280w, AbstractC3270i it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC3270i.Error) {
            m47655y0(c12285e0, str, ((AbstractC3270i.Error) it).getCause(), null, 4, null);
        } else {
            if (!Intrinsics.m30301c(it, AbstractC3270i.b.f14229a)) {
                throw new C13944l();
            }
            AbstractC3251j abstractC3251j = (AbstractC3251j) c12285e0.m31742d().m31756i();
            if (abstractC3251j == null) {
                return Unit.f28062a;
            }
            AbstractC3280w.UpdateInquirySession dVar = (AbstractC3280w.UpdateInquirySession) abstractC3280w;
            if (dVar.getNextStep() != null) {
                c12285e0.m31744f(dVar.getNextStep());
            } else {
                c12285e0.m31744f(abstractC3251j.m17087p(new AbstractC3280w.CheckingForNextState(null, dVar.getCanReuseWorkflow(), 1, 0 == true ? 1 : 0)));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u0 */
    public static final Unit m47649u0(C12285e0 c12285e0, AbstractC3280w abstractC3280w, AbstractC3251j abstractC3251j, String str, C3255n.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C3255n.c.Success) {
            c12285e0.m31744f(((C3255n.c.Success) it).m17296a((AbstractC3251j) c12285e0.m31742d().m31756i(), ((AbstractC3280w.CheckingForNextState) abstractC3280w).getCanReuseWorkflow()));
        } else {
            if (!(it instanceof C3255n.c.Error)) {
                throw new C13944l();
            }
            m47643r0(c12285e0, abstractC3251j, str, ((C3255n.c.Error) it).getCause());
        }
        return Unit.f28062a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v0 */
    public static final Unit m47651v0(C12285e0 c12285e0, AbstractC3251j abstractC3251j, String str, AbstractC3269h it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC3269h.Success) {
            AbstractC3269h.Success success = (AbstractC3269h.Success) it;
            success.getNextState().m17086o(true);
            c12285e0.m31744f(success.getNextState());
        } else {
            if (!(it instanceof AbstractC3269h.Error)) {
                throw new C13944l();
            }
            AbstractC3269h.Error error = (AbstractC3269h.Error) it;
            if (c12285e0.m47659K(error.getCause()) && (abstractC3251j instanceof InterfaceC8957o0)) {
                c12285e0.m31744f(c12285e0.m47675p0((InterfaceC8957o0) abstractC3251j));
            } else {
                m47655y0(c12285e0, str, error.getCause(), null, 4, null);
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y0 */
    public static /* synthetic */ void m47655y0(C12285e0 c12285e0, String str, InternalErrorInfo internalErrorInfo, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        c12285e0.m47678x0(str, internalErrorInfo, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* JADX INFO: renamed from: F */
    public final AbstractC3251j m47657F(@NotNull InterfaceC3254m props) {
        Intrinsics.checkNotNullParameter(props, "props");
        if (props instanceof InterfaceC3254m.TemplateProps) {
            InterfaceC3254m.TemplateProps templateProps = (InterfaceC3254m.TemplateProps) props;
            return new AbstractC3251j.CreateInquiryFromTemplate(templateProps.getTemplateId(), templateProps.getTemplateVersion(), templateProps.getAccountId(), templateProps.getEnvironmentId(), templateProps.getReferenceId(), templateProps.m17271g(), templateProps.getThemeSetId(), templateProps.getStaticInquiryTemplate(), null, templateProps.getRedirectUri(), Barcode.FORMAT_QR_CODE, null);
        }
        int i10 = 2;
        InquirySessionConfig inquirySessionConfig = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (props instanceof InterfaceC3254m.OneTimeCodeProps) {
            return new AbstractC3251j.ExchangeOneTimeCode(((InterfaceC3254m.OneTimeCodeProps) props).getOneTimeLinkCode(), inquirySessionConfig, i10, objArr3 == true ? 1 : 0);
        }
        if (props instanceof InterfaceC3254m.RelaySessionProps) {
            return new AbstractC3251j.RedeemRelaySession(((InterfaceC3254m.RelaySessionProps) props).getRelaySessionToken(), objArr2 == true ? 1 : 0, i10, objArr == true ? 1 : 0);
        }
        if (!(props instanceof InterfaceC3254m.InquiryProps)) {
            throw new C13944l();
        }
        InterfaceC3254m.InquiryProps inquiryProps = (InterfaceC3254m.InquiryProps) props;
        if (C12934j.m49518e(inquiryProps.getInquiryId()) && inquiryProps.getSessionToken() != null) {
            return new AbstractC3251j.ResumeFallbackInquiry(inquiryProps.getInquiryId(), inquiryProps.getSessionToken(), null, 4, null);
        }
        String sessionToken = inquiryProps.getSessionToken();
        if (sessionToken != null && sessionToken.length() != 0) {
            return new AbstractC3251j.LoadFeatureFlagSession(inquiryProps.getInquiryId(), inquiryProps.getSessionToken(), null, InquirySessionConfig.INSTANCE.m27221a(), 4, null);
        }
        return new AbstractC3251j.CreateInquirySession(inquiryProps.getInquiryId(), null, null, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: G */
    public final void m47658G(AbstractC3251j state) {
        InterfaceC12314s0 interfaceC12314s0M47669c0;
        String redirectUri;
        String sessionToken = state.getSessionToken();
        if (sessionToken != null) {
            if (StringsKt.m30512p0(sessionToken)) {
                sessionToken = null;
            }
            if (sessionToken != null) {
                this.trackingEventsLogger.setSessionToken(sessionToken);
            }
        }
        String trackingEventsUrl = state.getTrackingEventsUrl();
        if (trackingEventsUrl != null) {
            this.trackingEventsLogger.setTrackingEventsUrl(trackingEventsUrl);
        }
        InterfaceC8957o0 interfaceC8957o0 = state instanceof InterfaceC8957o0 ? (InterfaceC8957o0) state : null;
        if (interfaceC8957o0 != null && (redirectUri = interfaceC8957o0.getRedirectUri()) != null) {
            this.savedStateHandle.m3697i("redirect_uri", redirectUri);
        }
        m47676q0(state, m31742d());
        this.silentNetworkAuthenticationManager.m17494d(state);
        AbstractC3280w transitionStatus = state.getTransitionStatus();
        AbstractC3280w.c cVar = AbstractC3280w.c.f14276a;
        if (Intrinsics.m30301c(transitionStatus, cVar)) {
            this.silentNetworkAuthenticationManager.m17492b();
        }
        this.navigationStateManager.m28163e(Intrinsics.m30301c(state.getTransitionStatus(), cVar));
        Function0<Unit> function0 = new Function0() { // from class: vp.u
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12285e0.m47613H(this.f45385a);
            }
        };
        m31742d().m31759m("controllerRequestCollector", new d(null));
        InterfaceC3254m value = m31740b().getValue();
        if (state instanceof AbstractC3251j.CreateInquiryFromTemplate) {
            interfaceC12314s0M47669c0 = m47662N(value, (AbstractC3251j.CreateInquiryFromTemplate) state, function0);
        } else if (state instanceof AbstractC3251j.ResumeFallbackInquiry) {
            interfaceC12314s0M47669c0 = m47671g0(value, (AbstractC3251j.ResumeFallbackInquiry) state, function0);
        } else if (state instanceof AbstractC3251j.CreateInquirySession) {
            interfaceC12314s0M47669c0 = m47663O(value, (AbstractC3251j.CreateInquirySession) state, function0);
        } else if (state instanceof AbstractC3251j.ExchangeOneTimeCode) {
            interfaceC12314s0M47669c0 = m47665S(value, (AbstractC3251j.ExchangeOneTimeCode) state, function0);
        } else if (state instanceof AbstractC3251j.RedeemRelaySession) {
            interfaceC12314s0M47669c0 = m47670e0(value, (AbstractC3251j.RedeemRelaySession) state, function0);
        } else if (state instanceof AbstractC3251j.ShowLoadingSpinner) {
            interfaceC12314s0M47669c0 = m47673k0(value, (AbstractC3251j.ShowLoadingSpinner) state, function0);
        } else if (state instanceof AbstractC3251j.GovernmentIdStepRunning) {
            interfaceC12314s0M47669c0 = m47666U(value, (AbstractC3251j.GovernmentIdStepRunning) state);
        } else if (state instanceof AbstractC3251j.SelfieStepRunning) {
            interfaceC12314s0M47669c0 = m47672h0(value, (AbstractC3251j.SelfieStepRunning) state, function0);
        } else if (state instanceof AbstractC3251j.UiStepRunning) {
            interfaceC12314s0M47669c0 = m47674l0(value, (AbstractC3251j.UiStepRunning) state, function0);
        } else if (state instanceof AbstractC3251j.DocumentStepRunning) {
            interfaceC12314s0M47669c0 = m47664Q((AbstractC3251j.DocumentStepRunning) state);
        } else if (state instanceof AbstractC3251j.Complete) {
            interfaceC12314s0M47669c0 = m47661M((AbstractC3251j.Complete) state);
        } else if (state instanceof AbstractC3251j.IntegrationStepRunning) {
            interfaceC12314s0M47669c0 = m47668Z(value, (AbstractC3251j.IntegrationStepRunning) state);
        } else {
            if (!(state instanceof AbstractC3251j.LoadFeatureFlagSession)) {
                throw new C13944l();
            }
            interfaceC12314s0M47669c0 = m47669c0((AbstractC3251j.LoadFeatureFlagSession) state, function0);
        }
        m31741c().setValue(interfaceC12314s0M47669c0);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m47659K(InternalErrorInfo internalErrorInfo) {
        if (!(internalErrorInfo instanceof InternalErrorInfo.NetworkErrorInfo)) {
            return false;
        }
        InternalErrorInfo.NetworkErrorInfo networkErrorInfo = (InternalErrorInfo.NetworkErrorInfo) internalErrorInfo;
        return (networkErrorInfo.getResponseError() instanceof ErrorResponse.Error.InconsistentTransitionError) || (networkErrorInfo.getResponseError() instanceof ErrorResponse.Error.TransitionFromTerminalStateError);
    }

    /* JADX INFO: renamed from: L */
    public final void m47660L() {
        m47677w0();
        this.silentNetworkAuthenticationManager.m17493c();
        this.deviceMetricsOrchestrator.m36634b();
    }

    /* JADX INFO: renamed from: M */
    public final InterfaceC12314s0 m47661M(AbstractC3251j.Complete renderState) {
        m31742d().m31759m("complete", new e(renderState, null));
        return new C12272a();
    }

    /* JADX INFO: renamed from: N */
    public final InterfaceC12314s0 m47662N(InterfaceC3254m renderProps, AbstractC3251j.CreateInquiryFromTemplate renderState, Function0<Unit> backAction) {
        return m47667X(renderProps, new InquiryAttributes(renderState.getTemplateId(), renderState.getTemplateVersion(), renderState.getInquiryId(), renderState.getSessionToken(), renderProps.getEnvironment(), renderState.getEnvironmentId(), renderState.getAccountId(), renderState.getReferenceId(), null, renderState.m17097s(), renderState.getThemeSetId(), null, 2304, null), renderState.getStyles(), renderState.getDidGoBack(), backAction);
    }

    /* JADX INFO: renamed from: O */
    public final InterfaceC12314s0 m47663O(InterfaceC3254m renderProps, final AbstractC3251j.CreateInquirySession renderState, Function0<Unit> backAction) {
        C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
        m31742d().m31760n(this.inquirySessionWorker.mo16831a(renderState.getInquiryId(), renderState.getInquirySessionDataWrapper()), new Function1() { // from class: vp.v
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47616P(this.f45389a, renderState, (AbstractC3263b) obj);
            }
        });
        return new C12318u0(new AbstractC8929a0.a(renderState.getStyles(), true, backAction), renderState.getDidGoBack());
    }

    /* JADX INFO: renamed from: Q */
    public final InterfaceC12314s0 m47664Q(final AbstractC3251j.DocumentStepRunning renderState) {
        C8907u2.e bVar;
        NextStep.Document.Config config = renderState.getDocumentStep().getConfig();
        String documentId = config.getDocumentId();
        int i10 = c.f45281d[config.getStartPage().ordinal()];
        if (i10 == 1) {
            bVar = C8907u2.e.a.f33924a;
        } else {
            if (i10 != 2) {
                throw new C13944l();
            }
            bVar = documentId != null ? new C8907u2.e.Review(documentId) : C8907u2.e.a.f33924a;
        }
        C8907u2.e eVar = bVar;
        String sessionToken = renderState.getSessionToken();
        String inquiryId = renderState.getInquiryId();
        String fromStep = renderState.getFromStep();
        String fromComponent = renderState.getFromComponent();
        String title = config.getLocalizations().getPromptPage().getTitle();
        String prompt = config.getLocalizations().getPromptPage().getPrompt();
        String disclaimer = config.getLocalizations().getPromptPage().getDisclaimer();
        String btnSubmit = config.getLocalizations().getPromptPage().getBtnSubmit();
        String title2 = config.getLocalizations().getPendingPage().getTitle();
        String description = config.getLocalizations().getPendingPage().getDescription();
        String fieldKeyDocument = config.getFieldKeyDocument();
        String kind = config.getKind();
        int documentFileLimit = config.getDocumentFileLimit();
        Boolean backStepEnabled = config.getBackStepEnabled();
        boolean zBooleanValue = backStepEnabled != null ? backStepEnabled.booleanValue() : false;
        Boolean cancelButtonEnabled = config.getCancelButtonEnabled();
        boolean zBooleanValue2 = cancelButtonEnabled != null ? cancelButtonEnabled.booleanValue() : true;
        String cameraPermissionsTitle = config.getLocalizations().getPromptPage().getCameraPermissionsTitle();
        String cameraPermissionsPrompt = config.getLocalizations().getPromptPage().getCameraPermissionsPrompt();
        String cameraPermissionsAllowButtonText = config.getLocalizations().getPromptPage().getCameraPermissionsAllowButtonText();
        String cameraPermissionsCancelButtonText = config.getLocalizations().getPromptPage().getCameraPermissionsCancelButtonText();
        String largeFileErrorPrompt = config.getLocalizations().getPromptPage().getLargeFileErrorPrompt();
        StepStyles.DocumentStepStyle styles = renderState.getStyles();
        C8876n pages = renderState.getPages();
        NextStep.Document.AssetConfig assetConfig = renderState.getAssetConfig();
        if (assetConfig == null) {
            assetConfig = new NextStep.Document.AssetConfig(null, null, 3, null);
        }
        PendingPageTextPosition pendingPageTextVerticalPosition = config.getPendingPageTextVerticalPosition();
        if (pendingPageTextVerticalPosition == null) {
            pendingPageTextVerticalPosition = PendingPageTextPositionKt.getDEFAULT_PROCESSING_TEXT_POSITION();
        }
        String navBarTitle = config.getLocalizations().getPromptPage().getNavBarTitle();
        NextStep.Document.CheckPage checkPage = config.getLocalizations().getCheckPage();
        C8907u2.Input bVar2 = new C8907u2.Input(sessionToken, inquiryId, fromStep, fromComponent, title, prompt, disclaimer, btnSubmit, title2, description, fieldKeyDocument, kind, documentId, eVar, pages, documentFileLimit, zBooleanValue, zBooleanValue2, cameraPermissionsTitle, cameraPermissionsPrompt, cameraPermissionsAllowButtonText, cameraPermissionsCancelButtonText, largeFileErrorPrompt, styles, assetConfig, pendingPageTextVerticalPosition, navBarTitle, checkPage != null ? checkPage.getNavBarTitle() : null, config.getLocalizations().getPendingPage().getNavBarTitle(), renderState.getCustomPendingPage());
        Function1 function1 = new Function1() { // from class: vp.a0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47617R(this.f45214a, renderState, (C8907u2.c) obj);
            }
        };
        if (this.featureFlagManager.m44600a(C11448w.f42069a)) {
            return new C12275b(!Intrinsics.m30301c(renderState.getTransitionStatus(), AbstractC3280w.c.f14276a), bVar2, renderState.getFromStep(), renderState.getDidGoBack(), function1);
        }
        return new C12281d(!Intrinsics.m30301c(renderState.getTransitionStatus(), AbstractC3280w.c.f14276a), this.documentWorkflow, bVar2, renderState.getFromStep(), renderState.getDidGoBack(), function1);
    }

    /* JADX INFO: renamed from: S */
    public final InterfaceC12314s0 m47665S(InterfaceC3254m renderProps, final AbstractC3251j.ExchangeOneTimeCode renderState, Function0<Unit> backAction) {
        C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
        m31742d().m31760n(this.exchangeOneTimeCodeWorkerFactory.create(renderState.getOneTimeLinkCode()), new Function1() { // from class: vp.n
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47618T(this.f45346a, renderState, (AbstractC3265d) obj);
            }
        });
        return new C12318u0(new AbstractC8929a0.a(renderState.getStyles(), true, backAction), renderState.getDidGoBack());
    }

    /* JADX INFO: renamed from: U */
    public final InterfaceC12314s0 m47666U(InterfaceC3254m renderProps, final AbstractC3251j.GovernmentIdStepRunning renderState) {
        String sessionToken = renderState.getSessionToken();
        String countryCode = renderState.getCountryCode();
        List<Id> listM17125F = renderState.m17125F();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM17125F.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Id id2 = (Id) it.next();
            String countryCode2 = renderState.getCountryCode();
            IdConfig idConfigM47182o = C12178h.m47182o(id2, countryCode2 != null ? countryCode2 : "US", renderState.getManualCaptureButtonDelayMs());
            if (idConfigM47182o != null) {
                arrayList.add(idConfigM47182o);
            }
        }
        String inquiryId = renderState.getInquiryId();
        String fromStep = renderState.getFromStep();
        String fromComponent = renderState.getFromComponent();
        boolean backStepEnabled = renderState.getBackStepEnabled();
        boolean cancelButtonEnabled = renderState.getCancelButtonEnabled();
        List<CaptureOptionNativeMobile> listM17124D = renderState.m17124D();
        StepStyles.GovernmentIdStepStyle styles = renderState.getStyles();
        int imageCaptureCount = renderState.getImageCaptureCount();
        String fieldKeyDocument = renderState.getFieldKeyDocument();
        String fieldKeyIdClass = renderState.getFieldKeyIdClass();
        NextStep.GovernmentId.Localizations localizations = renderState.getLocalizations();
        String countryCode3 = renderState.getCountryCode();
        String str = countryCode3 != null ? countryCode3 : "US";
        List<NextStep.GovernmentId.LocalizationOverride> listM17132O = renderState.m17132O();
        C12161d2.a.Strings bVarM45860l = C11846a.m45860l(localizations, str, listM17132O != null ? CollectionsKt.m30006E0(listM17132O) : null);
        long manualCaptureButtonDelayMs = renderState.getManualCaptureButtonDelayMs();
        Integer theme = renderProps.getTheme();
        boolean shouldSkipReviewScreen = renderState.getShouldSkipReviewScreen();
        List<NextStep.GovernmentId.CaptureFileType> listM17123C = renderState.m17123C();
        List<NextStep.GovernmentId.VideoCaptureMethod> listM17142Z = renderState.m17142Z();
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(listM17142Z, 10));
        Iterator<T> it2 = listM17142Z.iterator();
        while (it2.hasNext()) {
            arrayList2.add(EnumC13875a.valueOf(((NextStep.GovernmentId.VideoCaptureMethod) it2.next()).toString()));
        }
        VideoCaptureConfig videoCaptureConfig = new VideoCaptureConfig(0L, listM17123C, arrayList2, renderState.getWebRtcJwt(), renderState.getAudioEnabled(), 1, null);
        NextStep.GovernmentId.AssetConfig assetConfig = renderState.getAssetConfig();
        NextStep.GovernmentId.AssetConfig assetConfig2 = assetConfig == null ? new NextStep.GovernmentId.AssetConfig(null, null, null, null, null, 31, null) : assetConfig;
        AbstractC3280w transitionStatus = renderState.getTransitionStatus();
        AbstractC3280w.c cVar = AbstractC3280w.c.f14276a;
        C12161d2.a aVar = new C12161d2.a(sessionToken, countryCode, arrayList, inquiryId, fromStep, fromComponent, backStepEnabled, cancelButtonEnabled, listM17124D, styles, bVarM45860l, imageCaptureCount, fieldKeyDocument, fieldKeyIdClass, manualCaptureButtonDelayMs, shouldSkipReviewScreen, theme, videoCaptureConfig, assetConfig2, !Intrinsics.m30301c(transitionStatus, cVar), renderState.getAutoClassificationConfig(), renderState.getReviewCaptureButtonsAxis(), renderState.getPendingPageTextVerticalPosition(), renderState.getDigitalIdConfig(), renderState.getStaticCaptureTipsEnabled(), renderState.getHolographicTorchEnabledDurationMs(), renderState.getDesignVersion(), renderState.getFlowWatermarkText(), renderState.getCustomPendingPage());
        if (this.featureFlagManager.m44600a(C11448w.f42069a)) {
            return new C12287f(!Intrinsics.m30301c(renderState.getTransitionStatus(), cVar), aVar, renderState.getFromStep(), renderState.getDidGoBack(), new Function1() { // from class: vp.x
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47619V(this.f45400a, renderState, (C12161d2.b) obj);
                }
            });
        }
        return new C12291h(!Intrinsics.m30301c(renderState.getTransitionStatus(), cVar), this.governmentIdWorkflow, aVar, renderState.getFromStep(), renderState.getDidGoBack(), new Function1() { // from class: vp.y
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47620W(this.f45408a, renderState, (C12161d2.b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: X */
    public final InterfaceC12314s0 m47667X(InterfaceC3254m renderProps, final InquiryAttributes attributes, StepStyle styles, boolean didGoBack, Function0<Unit> backAction) {
        C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
        m31742d().m31760n(this.createInquiryWorker.mo16842a(attributes), new Function1() { // from class: vp.w
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47621Y(this.f45396a, attributes, (AbstractC3262a) obj);
            }
        });
        return new C12318u0(new AbstractC8929a0.a(styles, true, backAction), didGoBack);
    }

    /* JADX INFO: renamed from: Z */
    public final InterfaceC12314s0 m47668Z(InterfaceC3254m renderProps, final AbstractC3251j.IntegrationStepRunning renderState) {
        String sessionToken = renderState.getSessionToken();
        String inquiryId = renderState.getInquiryId();
        String strM17165y = renderState.m17165y();
        String type = renderState.getType();
        String flowUrl = renderState.getFlowUrl();
        String redirectPath = renderState.getRedirectPath();
        NextStep.Integration.IntegrationStepBrowserType integrationStepBrowserType = renderState.getIntegrationStepBrowserType();
        boolean backStepEnabled = renderState.getBackStepEnabled();
        boolean cancelButtonEnabled = renderState.getCancelButtonEnabled();
        InquirySessionConfig inquirySessionConfig = renderState.getInquirySessionConfig();
        StepStyles.IntegrationStepStyle styles = renderState.getStyles();
        InternalErrorInfo transitionError = renderState.getTransitionError();
        C7654g integrationPage = renderState.getIntegrationPage();
        AbstractC3280w transitionStatus = renderState.getTransitionStatus();
        boolean z10 = false;
        if (transitionStatus instanceof AbstractC3280w.CheckingForNextState) {
            int i10 = c.f45280c[((AbstractC3280w.CheckingForNextState) renderState.getTransitionStatus()).getPollingMode().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new C13944l();
                }
                z10 = true;
            }
        } else if ((transitionStatus instanceof AbstractC3280w.Transitioning) || Intrinsics.m30301c(transitionStatus, AbstractC3280w.c.f14276a) || (transitionStatus instanceof AbstractC3280w.UpdateInquirySession)) {
            z10 = true;
        } else if (transitionStatus != null) {
            throw new C13944l();
        }
        C7669v.Input bVar = new C7669v.Input(inquiryId, sessionToken, strM17165y, type, flowUrl, redirectPath, integrationStepBrowserType, backStepEnabled, cancelButtonEnabled, inquirySessionConfig, styles, transitionError, integrationPage, z10);
        if (this.featureFlagManager.m44600a(C11448w.f42069a)) {
            return new C12306o0(!Intrinsics.m30301c(renderState.getTransitionStatus(), AbstractC3280w.c.f14276a), bVar, renderState.getFromStep(), renderState.getDidGoBack(), new Function1() { // from class: vp.c0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47622a0(this.f45232a, renderState, (C7669v.c) obj);
                }
            });
        }
        return new C12310q0(!Intrinsics.m30301c(renderState.getTransitionStatus(), AbstractC3280w.c.f14276a), this.integrationWorkflow, bVar, renderState.getFromStep(), renderState.getDidGoBack(), new Function1() { // from class: vp.d0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47623b0(this.f45246a, renderState, (C7669v.c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC12314s0 m47669c0(final AbstractC3251j.LoadFeatureFlagSession renderState, Function0<Unit> backAction) {
        C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
        m31742d().m31760n(this.featureFlagWorkerFactory.create(renderState.getSessionToken()), new Function1() { // from class: vp.z
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47624d0(this.f45412a, renderState, (C11843c.b) obj);
            }
        });
        return new C12318u0(new AbstractC8929a0.a(renderState.getStyles(), true, backAction), renderState.getDidGoBack());
    }

    /* JADX INFO: renamed from: e0 */
    public final InterfaceC12314s0 m47670e0(InterfaceC3254m renderProps, final AbstractC3251j.RedeemRelaySession renderState, Function0<Unit> backAction) {
        C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
        m31742d().m31760n(this.redeemRelaySessionWorkerFactory.create(renderState.getRelaySessionToken()), new Function1() { // from class: vp.b0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47625f0(this.f45226a, renderState, (InterfaceC3268g) obj);
            }
        });
        return new C12318u0(new AbstractC8929a0.a(renderState.getStyles(), true, backAction), renderState.getDidGoBack());
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC12314s0 m47671g0(InterfaceC3254m renderProps, AbstractC3251j.ResumeFallbackInquiry renderState, Function0<Unit> backAction) {
        return m47667X(renderProps, new InquiryAttributes(null, null, renderState.getFallbackInquiryId(), renderState.getFallbackSessionToken(), renderProps.getEnvironment(), null, null, null, null, null, null, null, 4067, null), renderState.getStyles(), renderState.getDidGoBack(), backAction);
    }

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC12314s0 m47672h0(InterfaceC3254m renderProps, final AbstractC3251j.SelfieStepRunning renderState, Function0<Unit> backAction) {
        List listM30201d;
        List<PoseInfo> listM17184H;
        List<NextStep.Selfie.SelfiePose> listM17183G = renderState.m17183G();
        if (listM17183G == null || listM17183G.isEmpty()) {
            int i10 = c.f45278a[renderState.getSelfieType().ordinal()];
            if (i10 == 1) {
                listM30201d = C7218o.m30201d(EnumC12881a.Center);
            } else {
                if (i10 != 2 && i10 != 3) {
                    throw new C13944l();
                }
                listM30201d = C7220p.m30218n(EnumC12881a.Center, EnumC12881a.Left, EnumC12881a.Right);
            }
        } else {
            List<NextStep.Selfie.SelfiePose> listM17183G2 = renderState.m17183G();
            listM30201d = new ArrayList(C7222q.m30228u(listM17183G2, 10));
            Iterator<T> it = listM17183G2.iterator();
            while (it.hasNext()) {
                listM30201d.add(C8268m0.m33320c((NextStep.Selfie.SelfiePose) it.next()));
            }
        }
        List<PoseInfo> listM17184H2 = renderState.m17184H();
        if (listM17184H2 == null || listM17184H2.isEmpty()) {
            Iterable<IndexedValue> iterableS0 = CollectionsKt.m30020S0(listM30201d);
            ArrayList arrayList = new ArrayList(C7222q.m30228u(iterableS0, 10));
            for (IndexedValue indexedValue : iterableS0) {
                int index = indexedValue.getIndex();
                arrayList.add(new PoseInfo(index, (EnumC12881a) indexedValue.m30057b(), index == C7220p.m30217m(listM30201d), null));
            }
            listM17184H = arrayList;
        } else {
            listM17184H = renderState.m17184H();
        }
        String sessionToken = renderState.getSessionToken();
        String inquiryId = renderState.getInquiryId();
        String fromComponent = renderState.getFromComponent();
        String fromStep = renderState.getFromStep();
        boolean backStepEnabled = renderState.getBackStepEnabled();
        boolean cancelButtonEnabled = renderState.getCancelButtonEnabled();
        String fieldKeySelfie = renderState.getFieldKeySelfie();
        boolean requireStrictSelfieCapture = renderState.getRequireStrictSelfieCapture();
        boolean skipPromptPage = renderState.getSkipPromptPage();
        C8301q5.Input.Strings c14152bM45856h = C11846a.m45856h(renderState.getLocalizations(), renderState.getSelfieType() == NextStep.Selfie.CaptureMethod.ONLY_CENTER);
        InterfaceC8359z0 interfaceC8359z0M33188a = C8174a1.m33188a(renderState.getSelfieType());
        List<PoseInfo> listM17184H3 = renderState.m17184H();
        Long poseTimeoutMs = renderState.getPoseTimeoutMs();
        String cameraPermissionsTitle = renderState.getLocalizations().getPromptPage().getCameraPermissionsTitle();
        String cameraPermissionsPrompt = renderState.getLocalizations().getPromptPage().getCameraPermissionsPrompt();
        String cameraPermissionsAllowButtonText = renderState.getLocalizations().getPromptPage().getCameraPermissionsAllowButtonText();
        String cameraPermissionsCancelButtonText = renderState.getLocalizations().getPromptPage().getCameraPermissionsCancelButtonText();
        String microphonePermissionsTitle = renderState.getLocalizations().getPromptPage().getMicrophonePermissionsTitle();
        String microphonePermissionsPrompt = renderState.getLocalizations().getPromptPage().getMicrophonePermissionsPrompt();
        String microphonePermissionsBtnContinueMobile = renderState.getLocalizations().getPromptPage().getMicrophonePermissionsBtnContinueMobile();
        String microphonePermissionsBtnCancel = renderState.getLocalizations().getPromptPage().getMicrophonePermissionsBtnCancel();
        StepStyles.SelfieStepStyle styles = renderState.getStyles();
        NextStep.Selfie.AssetConfig assetConfig = renderState.getAssetConfig();
        if (assetConfig == null) {
            assetConfig = new NextStep.Selfie.AssetConfig(null, null, 3, null);
        }
        NextStep.Selfie.AssetConfig assetConfig2 = assetConfig;
        PendingPageTextPosition pendingPageTextVerticalPosition = renderState.getPendingPageTextVerticalPosition();
        List<NextStep.Selfie.CaptureFileType> listM17203y = renderState.m17203y();
        List<NextStep.Selfie.VideoCaptureMethod> listM17194U = renderState.m17194U();
        ArrayList arrayList2 = new ArrayList(C7222q.m30228u(listM17194U, 10));
        Iterator<T> it2 = listM17194U.iterator();
        while (it2.hasNext()) {
            arrayList2.add(EnumC13875a.valueOf(((NextStep.Selfie.VideoCaptureMethod) it2.next()).toString()));
        }
        com.withpersona.sdk2.inquiry.selfie.video_capture.VideoCaptureConfig videoCaptureConfig = new com.withpersona.sdk2.inquiry.selfie.video_capture.VideoCaptureConfig(0L, listM17203y, arrayList2, renderState.getWebRtcJwt(), renderState.getAudioEnabled(), 1, null);
        PoseConfigs poseConfigs = renderState.getPoseConfigs();
        int i11 = c.f45279b[renderState.getDesignVersion().ordinal()];
        EnumC8188c designVersion = (i11 == 1 || i11 == 2) ? this.featureFlagManager.m44600a(C11450y.f42075a) ? EnumC8188c.V1 : EnumC8188c.V0 : renderState.getDesignVersion();
        String fileUploadUrl = renderState.getFileUploadUrl();
        String flowWatermarkText = renderState.getFlowWatermarkText();
        List<PoseInfo> listM17184H4 = renderState.m17184H();
        C8301q5.Input bVar = new C8301q5.Input(sessionToken, inquiryId, fromComponent, fromStep, backStepEnabled, cancelButtonEnabled, fieldKeySelfie, requireStrictSelfieCapture, skipPromptPage, c14152bM45856h, interfaceC8359z0M33188a, listM17184H, listM17184H3, poseTimeoutMs, cameraPermissionsTitle, cameraPermissionsPrompt, cameraPermissionsAllowButtonText, cameraPermissionsCancelButtonText, microphonePermissionsTitle, microphonePermissionsPrompt, microphonePermissionsBtnContinueMobile, microphonePermissionsBtnCancel, styles, videoCaptureConfig, assetConfig2, pendingPageTextVerticalPosition, poseConfigs, designVersion, fileUploadUrl, flowWatermarkText, !(listM17184H4 == null || listM17184H4.isEmpty()), renderState.getCustomPendingPage());
        if (this.featureFlagManager.m44600a(C11448w.f42069a)) {
            return new C12320v0(!Intrinsics.m30301c(renderState.getTransitionStatus(), AbstractC3280w.c.f14276a), bVar, renderState.getFromStep(), renderState.getDidGoBack(), new Function1() { // from class: vp.s
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47629i0(this.f45379a, renderState, (C8301q5.c) obj);
                }
            });
        }
        return new C12324x0(!Intrinsics.m30301c(renderState.getTransitionStatus(), AbstractC3280w.c.f14276a), this.selfieWorkflow, bVar, renderState.getFromStep(), renderState.getDidGoBack(), new Function1() { // from class: vp.t
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12285e0.m47631j0(this.f45381a, renderState, (C8301q5.c) obj);
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    public final InterfaceC12314s0 m47673k0(InterfaceC3254m renderProps, AbstractC3251j.ShowLoadingSpinner renderState, Function0<Unit> backAction) {
        C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
        return new C12318u0(new AbstractC8929a0.a(renderState.getStyles(), renderState.getUseBasicSpinner(), backAction), renderState.getDidGoBack());
    }

    /* JADX INFO: renamed from: l0 */
    public final InterfaceC12314s0 m47674l0(InterfaceC3254m renderProps, AbstractC3251j.UiStepRunning renderState, Function0<Unit> backAction) {
        final AbstractC3251j.UiStepRunning uiStepRunning;
        InterfaceC12314s0 c12280c1;
        NextStep.C3313Ui.PromptPage promptPage;
        NextStep.C3313Ui.PromptPage promptPage2;
        NextStep.C3313Ui.PromptPage promptPage3;
        NextStep.C3313Ui.PromptPage promptPage4;
        NextStep.C3313Ui.PromptPage promptPage5;
        NextStep.C3313Ui.PromptPage promptPage6;
        NextStep.C3313Ui.PromptPage promptPage7;
        NextStep.C3313Ui.PromptPage promptPage8;
        String sessionToken = renderState.getSessionToken();
        String inquiryId = renderState.getInquiryId();
        List<UiComponentConfig> components = renderState.getComponents();
        String stepName = renderState.getStepName();
        boolean backStepEnabled = renderState.getBackStepEnabled();
        boolean cancelButtonEnabled = renderState.getCancelButtonEnabled();
        boolean finalStep = renderState.getFinalStep();
        InquirySessionConfig inquirySessionConfig = renderState.getInquirySessionConfig();
        NextStep.C3313Ui.Localizations localizations = renderState.getLocalizations();
        String gpsPermissionsTitle = (localizations == null || (promptPage8 = localizations.getPromptPage()) == null) ? null : promptPage8.getGpsPermissionsTitle();
        NextStep.C3313Ui.Localizations localizations2 = renderState.getLocalizations();
        String gpsPermissionsPrompt = (localizations2 == null || (promptPage7 = localizations2.getPromptPage()) == null) ? null : promptPage7.getGpsPermissionsPrompt();
        NextStep.C3313Ui.Localizations localizations3 = renderState.getLocalizations();
        String gpsPermissionsAllowButtonText = (localizations3 == null || (promptPage6 = localizations3.getPromptPage()) == null) ? null : promptPage6.getGpsPermissionsAllowButtonText();
        NextStep.C3313Ui.Localizations localizations4 = renderState.getLocalizations();
        String gpsPermissionsBtnCancel = (localizations4 == null || (promptPage5 = localizations4.getPromptPage()) == null) ? null : promptPage5.getGpsPermissionsBtnCancel();
        NextStep.C3313Ui.Localizations localizations5 = renderState.getLocalizations();
        String gpsFeatureTitle = (localizations5 == null || (promptPage4 = localizations5.getPromptPage()) == null) ? null : promptPage4.getGpsFeatureTitle();
        NextStep.C3313Ui.Localizations localizations6 = renderState.getLocalizations();
        String gpsFeaturePrompt = (localizations6 == null || (promptPage3 = localizations6.getPromptPage()) == null) ? null : promptPage3.getGpsFeaturePrompt();
        NextStep.C3313Ui.Localizations localizations7 = renderState.getLocalizations();
        String gpsFeatureTurnOnText = (localizations7 == null || (promptPage2 = localizations7.getPromptPage()) == null) ? null : promptPage2.getGpsFeatureTurnOnText();
        StepStyles.UiStepStyle styles = renderState.getStyles();
        List<C4520g2> listM17224z = renderState.m17224z();
        AbstractC3280w transitionStatus = renderState.getTransitionStatus();
        String str = gpsPermissionsTitle;
        boolean z10 = false;
        if (transitionStatus instanceof AbstractC3280w.CheckingForNextState) {
            int i10 = c.f45280c[((AbstractC3280w.CheckingForNextState) renderState.getTransitionStatus()).getPollingMode().ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new C13944l();
                }
                z10 = true;
            }
        } else if ((transitionStatus instanceof AbstractC3280w.Transitioning) || Intrinsics.m30301c(transitionStatus, AbstractC3280w.c.f14276a) || (transitionStatus instanceof AbstractC3280w.UpdateInquirySession)) {
            z10 = true;
        } else if (transitionStatus != null) {
            throw new C13944l();
        }
        InternalErrorInfo transitionError = renderState.getTransitionError();
        boolean isRestoringState = renderState.getIsRestoringState();
        NextStep.C3313Ui.Localizations localizations8 = renderState.getLocalizations();
        C4620s6.Input bVar = new C4620s6.Input(sessionToken, inquiryId, components, stepName, backStepEnabled, cancelButtonEnabled, finalStep, inquirySessionConfig, str, gpsPermissionsPrompt, gpsFeatureTurnOnText, gpsPermissionsBtnCancel, gpsFeatureTitle, gpsFeaturePrompt, gpsPermissionsAllowButtonText, styles, listM17224z, z10, transitionError, isRestoringState, (localizations8 == null || (promptPage = localizations8.getPromptPage()) == null) ? null : promptPage.getNavBarTitle());
        C11430e c11430e = this.featureFlagManager;
        C11448w c11448w = C11448w.f42069a;
        if (c11430e.m44600a(c11448w)) {
            uiStepRunning = renderState;
            c12280c1 = new C12274a1(!Intrinsics.m30301c(renderState.getTransitionStatus(), AbstractC3280w.c.f14276a), bVar, renderState.getClientSideKey(), renderState.getDidGoBack(), new Function1() { // from class: vp.k
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47635m0(this.f45337a, uiStepRunning, (C4620s6.c) obj);
                }
            });
        } else {
            uiStepRunning = renderState;
            c12280c1 = new C12280c1(!Intrinsics.m30301c(uiStepRunning.getTransitionStatus(), AbstractC3280w.c.f14276a), this.uiWorkflow, bVar, uiStepRunning.getClientSideKey(), uiStepRunning.getDidGoBack(), new Function1() { // from class: vp.l
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47637n0(this.f45340a, uiStepRunning, (C4620s6.c) obj);
                }
            });
        }
        if (uiStepRunning.getIsRestoringState()) {
            m31742d().m31760n(this.restoreUiStepStateWorkerFactory.mo17487a(uiStepRunning.getSessionToken(), uiStepRunning.getInquiryId(), uiStepRunning.getStepName()), new Function1() { // from class: vp.m
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47639o0(this.f45343a, uiStepRunning, (C3275r.b) obj);
                }
            });
            if (!this.featureFlagManager.m44600a(c11448w)) {
                return new C12318u0(new AbstractC8929a0.a(uiStepRunning.getStyles(), true, backAction), uiStepRunning.getDidGoBack());
            }
        } else if (uiStepRunning.getTransitionError() != null) {
            m31742d().m31759m(C8966t.m36715a(uiStepRunning.getTransitionError()).name(), new f(null));
        }
        return c12280c1;
    }

    /* JADX INFO: renamed from: p0 */
    public final AbstractC3251j.ShowLoadingSpinner m47675p0(InterfaceC8957o0 stepState) {
        return new AbstractC3251j.ShowLoadingSpinner(stepState.m36682A(), stepState.m36685i(), null, stepState.m36684g(), stepState.getStyles(), true, stepState.m36683a(), 4, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m47676q0(final AbstractC3251j renderState, C7686g<AbstractC3251j> context) {
        final String sessionToken = renderState.getSessionToken();
        String inquiryId = renderState.getInquiryId();
        String fromStep = renderState.getFromStep();
        final AbstractC3280w transitionStatus = renderState.getTransitionStatus();
        if (transitionStatus instanceof AbstractC3280w.Transitioning) {
            if (sessionToken == null || inquiryId == null) {
                return;
            }
            context.m31760n(this.transitionWorkerFactory.mo17538a(sessionToken, renderState.getTrackingEventsUrl(), inquiryId, m31740b().getValue().getShareToken(), m31740b().getValue().mo17256f1(), renderState.getInquirySessionConfig(), ((AbstractC3280w.Transitioning) transitionStatus).getTransitionData()), new Function1() { // from class: vp.o
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47645s0(this.f45351a, renderState, sessionToken, (C3281x.b) obj);
                }
            });
            return;
        }
        if (transitionStatus instanceof AbstractC3280w.UpdateInquirySession) {
            if (sessionToken == null || inquiryId == null) {
                return;
            }
            context.m31760n(this.updateInquirySessionWorkerFactory.mo16836a(sessionToken, inquiryId, renderState.getInquirySessionConfig()), new Function1() { // from class: vp.p
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47647t0(this.f45359a, sessionToken, transitionStatus, (AbstractC3270i) obj);
                }
            });
            return;
        }
        if (transitionStatus instanceof AbstractC3280w.CheckingForNextState) {
            if (sessionToken == null || inquiryId == null) {
                return;
            }
            AbstractC3280w.CheckingForNextState aVar = (AbstractC3280w.CheckingForNextState) transitionStatus;
            context.m31760n(this.pollingWorker.mo17294a(sessionToken, renderState.getTrackingEventsUrl(), inquiryId, aVar.getPollingMode(), renderState.getInquirySessionConfig(), aVar.getCanReuseWorkflow()), new Function1() { // from class: vp.q
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47649u0(this.f45364a, transitionStatus, renderState, sessionToken, (C3255n.c) obj);
                }
            });
            return;
        }
        if (!Intrinsics.m30301c(transitionStatus, AbstractC3280w.c.f14276a)) {
            if (transitionStatus != null) {
                throw new C13944l();
            }
        } else {
            if (sessionToken == null || inquiryId == null || fromStep == null) {
                return;
            }
            context.m31760n(this.transitionBackWorker.mo17505a(sessionToken, renderState.getTrackingEventsUrl(), inquiryId, fromStep, renderState.getInquirySessionConfig()), new Function1() { // from class: vp.r
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C12285e0.m47651v0(this.f45374a, renderState, sessionToken, (AbstractC3269h) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m47677w0() {
        AbstractC3251j abstractC3251j = (AbstractC3251j) m31742d().m31756i();
        if (abstractC3251j != null && (abstractC3251j instanceof AbstractC3251j.UiStepRunning)) {
            AbstractC3251j.UiStepRunning uiStepRunning = (AbstractC3251j.UiStepRunning) abstractC3251j;
            this.uiStepSavedStateHelper.m36699e(uiStepRunning.getSessionToken(), uiStepRunning.getInquiryId(), uiStepRunning.getStepName(), uiStepRunning.getComponents());
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m47678x0(String sessionToken, InternalErrorInfo error, String errorMessage) {
        if (errorMessage == null) {
            errorMessage = C8966t.m36716b(error);
        }
        m47679z0(new InterfaceC3253l.Error(errorMessage, C8966t.m36715a(error), error, sessionToken));
    }

    /* JADX INFO: renamed from: z0 */
    public void m47679z0(@NotNull InterfaceC3253l output) {
        Intrinsics.checkNotNullParameter(output, "output");
        if (output instanceof InterfaceC3253l.Cancel) {
            InterfaceC3253l.Cancel cancel = (InterfaceC3253l.Cancel) output;
            if (cancel.getRedirectUri() == null) {
                output = InterfaceC3253l.Cancel.m17229f(cancel, null, null, null, null, null, null, null, false, false, (String) this.savedStateHandle.m3690b("redirect_uri"), 511, null);
            }
        }
        super.m31743e(output);
    }
}
