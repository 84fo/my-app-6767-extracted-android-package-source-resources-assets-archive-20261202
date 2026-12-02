package p461tq;

import android.content.Context;
import android.os.Parcelable;
import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorException;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.network.dto.PendingPageTextPosition;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import com.withpersona.sdk2.inquiry.selfie.video_capture.VideoCaptureConfig;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6663a;
import ir.C6664b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import ls.AbstractC7683d;
import ls.C7686g;
import ls.InterfaceC7687h;
import ls.TimerWorker;
import mq.AbstractC8181b0;
import mq.AbstractC8352y0;
import mq.C8182b1;
import mq.C8189c0;
import mq.C8213f0;
import mq.C8238i1;
import mq.C8251j6;
import mq.C8301q5;
import mq.EnumC8188c;
import mq.EnumC8229h0;
import mq.InterfaceC8172a;
import mq.InterfaceC8359z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1061z0;
import p019av.InterfaceC1021p0;
import p083dr.InterfaceC3895j;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p137fq.C5382n1;
import p137fq.C5415y1;
import p137fq.EnumC5381n0;
import p137fq.EnumC5397s1;
import p140fu.C5447c;
import p144g0.C5515h1;
import p180hq.C6286i;
import p226jq.C6910g;
import p228js.C6917b;
import p254ks.C7377c;
import p254ks.InterfaceC7375a;
import p346or.C9766b;
import p346or.C9768d;
import p368pq.C10102a;
import p396qq.C10354c;
import p428rq.C10799b;
import p428rq.PoseInfo;
import p483un.C11801c;
import p568xn.EnumC12881a;
import p568xn.EnumC12883c;
import p571xq.C12928g;
import p599yn.InterfaceC13301a;
import p628zn.EnumC13875a;
import p634zt.C13933d;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p635zu.EnumC13960b;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7279y;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;
import p638kotlin.time.C7321a;
import p638kotlin.time.C7322b;
import sn.AbstractC11037k;
import sn.C11008a0;
import sn.C11009a1;
import sn.C11023f0;
import sn.C11036j1;
import sn.C11042m;
import sn.C11049p0;
import sn.C11057t0;
import sn.C11060v;
import sn.C11061v0;
import sn.C11069z0;
import to.C11423a;
import to.C11430e;

/* JADX INFO: renamed from: tq.k2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Ü\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ®\u00012\u00020\u00012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0002:\u0004¯\u0001°\u0001B\u0097\u0001\b\u0007\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0001\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u0002002\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00107\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010:\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010=\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020<H\u0002¢\u0006\u0004\b=\u0010>J\u001f\u0010@\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020?H\u0002¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020BH\u0002¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020EH\u0002¢\u0006\u0004\bF\u0010GJ\u001f\u0010I\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ\u001f\u0010L\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u001f\u0010O\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020NH\u0002¢\u0006\u0004\bO\u0010PJ\u001f\u0010R\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u001f\u0010U\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020TH\u0002¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020W2\u0006\u0010*\u001a\u00020\u0003H\u0002¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020W2\u0006\u0010*\u001a\u00020\u0003H\u0002¢\u0006\u0004\bZ\u0010YJ\u0017\u0010\\\u001a\u00020[2\u0006\u0010*\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010_\u001a\u00020^H\u0002¢\u0006\u0004\b_\u0010`J\u001f\u0010b\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020aH\u0002¢\u0006\u0004\bb\u0010cJ\u001f\u0010e\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020dH\u0002¢\u0006\u0004\be\u0010fJ9\u0010m\u001a\u00020\u0004\"\f\b\u0000\u0010h*\u00020\u0004*\u00020g*\b\u0012\u0004\u0012\u00020\u00040i2\u0006\u0010j\u001a\u00028\u00002\b\u0010l\u001a\u0004\u0018\u00010kH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020^H\u0002¢\u0006\u0004\bo\u0010`J\u0017\u0010q\u001a\u00020^2\u0006\u0010p\u001a\u00020\u0005H\u0002¢\u0006\u0004\bq\u0010rJ\u0017\u0010u\u001a\u00020^2\u0006\u0010t\u001a\u00020sH\u0002¢\u0006\u0004\bu\u0010vJ\u0015\u0010x\u001a\u00020\u00042\u0006\u0010w\u001a\u00020\u0003¢\u0006\u0004\bx\u0010yJ\u001d\u0010z\u001a\u00020^2\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020\u0004¢\u0006\u0004\bz\u0010{J-\u0010~\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00032\u0006\u0010,\u001a\u00020|2\f\u0010}\u001a\b\u0012\u0004\u0012\u00020\u00040iH\u0000¢\u0006\u0004\b~\u0010\u007fJ(\u0010\u0082\u0001\u001a\u00020^*\b\u0012\u0004\u0012\u00020\u00040i2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001H\u0000¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J9\u0010\u0087\u0001\u001a\u0014\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020^0\u0085\u0001j\u0003`\u0086\u0001*\b\u0012\u0004\u0012\u00020\u00040i2\t\b\u0002\u0010\u0084\u0001\u001a\u00020WH\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u001a\u0010©\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0018\u0010\u00ad\u0001\u001a\u00030ª\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001¨\u0006±\u0001"}, m29992d2 = {"Ltq/k2;", BuildConfig.FLAVOR, "Lls/d;", "Lmq/q5$b;", "Lmq/y0;", "Lmq/q5$c;", "Lmq/q5$d;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Landroid/content/Context;", "applicationContext", "Lqq/c$a;", "submitVerificationWorker", "Ljs/b$a;", "webRtcWorkerFactory", "Lmq/c0$b;", "selfieAnalyzeWorker", "Lhq/i$a;", "permissionRequestWorkerFactory", "Lsn/a0$a;", "cameraXControllerFactory", "Lun/c$a;", "camera2ControllerFactory", "Lyn/a;", "cameraStatsManager", "Lir/b;", "navigationStateManager", "Lpq/a;", "directFileUploader", "Lav/p0;", "coroutineScope", "Lrq/b$b;", "selfiePoseManagerFactory", "Lmq/f0;", "selfieEventLogger", "Lto/e;", "featureFlagManager", "Ler/c;", "sdkFilesManager", "<init>", "(Lmq/q5$b;Landroidx/lifecycle/l0;Landroid/content/Context;Lqq/c$a;Ljs/b$a;Lmq/c0$b;Lhq/i$a;Lsn/a0$a;Lun/c$a;Lyn/a;Lir/b;Lpq/a;Lav/p0;Lrq/b$b;Lmq/f0;Lto/e;Ler/c;)V", "renderProps", "Lmq/y0$a;", "renderState", "g1", "(Lmq/q5$b;Lmq/y0$a;)Lmq/q5$d;", "Lmq/y0$k;", "Lmq/q5$d$b;", "e2", "(Lmq/q5$b;Lmq/y0$k;)Lmq/q5$d$b;", "Lmq/y0$p;", "J2", "(Lmq/q5$b;Lmq/y0$p;)Lmq/q5$d;", "Lmq/y0$i;", "X1", "(Lmq/q5$b;Lmq/y0$i;)Lmq/q5$d;", "Lmq/y0$q;", "R2", "(Lmq/q5$b;Lmq/y0$q;)Lmq/q5$d;", "Lmq/y0$l;", "j2", "(Lmq/q5$b;Lmq/y0$l;)Lmq/q5$d;", "Lmq/y0$m;", "o2", "(Lmq/q5$b;Lmq/y0$m;)Lmq/q5$d;", "Lmq/y0$n;", "w2", "(Lmq/q5$b;Lmq/y0$n;)Lmq/q5$d;", "Lmq/y0$d;", "A1", "(Lmq/q5$b;Lmq/y0$d;)Lmq/q5$d;", "Lmq/y0$e;", "F1", "(Lmq/q5$b;Lmq/y0$e;)Lmq/q5$d;", "Lmq/y0$b;", "o1", "(Lmq/q5$b;Lmq/y0$b;)Lmq/q5$d;", "Lmq/y0$c;", "v1", "(Lmq/q5$b;Lmq/y0$c;)Lmq/q5$d;", "Lmq/y0$g;", "R1", "(Lmq/q5$b;Lmq/y0$g;)Lmq/q5$d;", "Lmq/y0$r;", "a3", "(Lmq/q5$b;Lmq/y0$r;)Lmq/q5$d;", BuildConfig.FLAVOR, "k3", "(Lmq/q5$b;)Z", "e1", "Lzn/a;", "j3", "(Lmq/q5$b;)Lzn/a;", BuildConfig.FLAVOR, "i3", "()V", "Lmq/y0$j;", "Z1", "(Lmq/q5$b;Lmq/y0$j;)Lmq/q5$d;", "Lmq/y0$o;", "C2", "(Lmq/q5$b;Lmq/y0$o;)Lmq/q5$d;", "Lmq/a;", "T", "Lls/g;", "currentState", "Lmq/b0;", "capturedSelfie", "f1", "(Lls/g;Lmq/y0;Lmq/b0;)Lmq/y0;", "f3", "output", "h3", "(Lmq/q5$c;)V", BuildConfig.FLAVOR, "error", "g3", "(Ljava/lang/Throwable;)V", "props", "b1", "(Lmq/q5$b;)Lmq/y0;", "d1", "(Lmq/q5$b;Lmq/y0;)V", "Lmq/y0$f;", "workflowContext", "Q1", "(Lmq/q5$b;Lmq/y0$f;Lls/g;)Lmq/q5$d;", "Lks/a;", "webRtcManagerBridge", "c1", "(Lls/g;Lks/a;)V", "inRecoverableState", "Lkotlin/Function1;", "Lcom/withpersona/sdk2/inquiry/selfie/CameraErrorHandler;", "Z0", "(Lls/g;Z)Lkotlin/jvm/functions/Function1;", "e", "Landroidx/lifecycle/l0;", "f", "Landroid/content/Context;", "g", "Lqq/c$a;", "h", "Ljs/b$a;", "i", "Lmq/c0$b;", "j", "Lhq/i$a;", "k", "Lsn/a0$a;", "l", "Lun/c$a;", "m", "Lyn/a;", "n", "Lir/b;", "o", "Lpq/a;", "p", "Lrq/b$b;", "q", "Lmq/f0;", "r", "Lto/e;", "s", "Ler/c;", "t", "Lks/a;", "webRtcManager", "Lrq/b;", "u", "Lrq/b;", "selfiePoseManager", "v", "c", "d", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11503k2 extends AbstractC7683d<C8301q5.Input, AbstractC8352y0, C8301q5.c, C8301q5.d> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C10354c.a submitVerificationWorker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C6917b.a webRtcWorkerFactory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C8189c0.b selfieAnalyzeWorker;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C6286i.a permissionRequestWorkerFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C11008a0.a cameraXControllerFactory;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C11801c.a camera2ControllerFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13301a cameraStatsManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C10102a directFileUploader;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C10799b.b selfiePoseManagerFactory;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C8213f0 selfieEventLogger;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C11430e featureFlagManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @Nullable
    public final InterfaceC7375a webRtcManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final C10799b selfiePoseManager;

    /* JADX INFO: renamed from: tq.k2$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$1$1", m26366f = "SelfieStepStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42189t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ AbstractC8352y0 f42191v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC8352y0 abstractC8352y0, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f42191v = abstractC8352y0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11503k2.this.new a(this.f42191v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f42189t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C11503k2 c11503k2 = C11503k2.this;
            c11503k2.m44874d1(c11503k2.m31740b().getValue(), this.f42191v);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: tq.k2$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$2", m26366f = "SelfieStepStateManager.kt", m26367l = {173}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42192t;

        /* JADX INFO: renamed from: tq.k2$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C11503k2 f42194a;

            public a(C11503k2 c11503k2) {
                this.f42194a = c11503k2;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C8301q5.Input input, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C11503k2 c11503k2 = this.f42194a;
                AbstractC8352y0 abstractC8352y0 = (AbstractC8352y0) c11503k2.m31742d().m31756i();
                if (abstractC8352y0 == null) {
                    return Unit.f28062a;
                }
                c11503k2.m44874d1(input, abstractC8352y0);
                return Unit.f28062a;
            }
        }

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11503k2.this.new b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42192t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C8301q5.Input> interfaceC3911c0M31740b = C11503k2.this.m31740b();
                a aVar = new a(C11503k2.this);
                this.f42192t = 1;
                if (interfaceC3911c0M31740b.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            throw new C13933d();
        }
    }

    /* JADX INFO: renamed from: tq.k2$d */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Ltq/k2$d;", BuildConfig.FLAVOR, "Lmq/q5$b;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Ltq/k2;", "a", "(Lmq/q5$b;Landroidx/lifecycle/l0;)Ltq/k2;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface d {
        @NotNull
        /* JADX INFO: renamed from: a */
        C11503k2 mo44891a(@NotNull C8301q5.Input initialProps, @NotNull C0703l0 savedStateHandle);
    }

    /* JADX INFO: renamed from: tq.k2$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f42195a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f42196b;

        static {
            int[] iArr = new int[EnumC12881a.values().length];
            try {
                iArr[EnumC12881a.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12881a.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12881a.Up.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12881a.Down.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC12881a.Center.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f42195a = iArr;
            int[] iArr2 = new int[EnumC8229h0.values().length];
            try {
                iArr2[EnumC8229h0.Left.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC8229h0.Right.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[EnumC8229h0.Center.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[EnumC8229h0.Up.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[EnumC8229h0.Down.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            f42196b = iArr2;
        }
    }

    /* JADX INFO: renamed from: tq.k2$f */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$handleState$1", m26366f = "SelfieStepStateManager.kt", m26367l = {MlKitException.CODE_SCANNER_CANCELLED}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42197t;

        public f(InterfaceC4681b<? super f> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C11503k2.this.new f(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42197t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11042m c11042m = C11042m.f40865a;
                Context context = C11503k2.this.applicationContext;
                this.f42197t = 1;
                if (c11042m.m43493b(context, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7375a interfaceC7375a = C11503k2.this.webRtcManager;
            if (interfaceC7375a != null) {
                interfaceC7375a.m30843e();
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$g */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$handleState$2", m26366f = "SelfieStepStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42199t;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C11503k2.this.new g(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f42199t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C11503k2.this.m44882i3();
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$h */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$renderAcquireNextPose$1", m26366f = "SelfieStepStateManager.kt", m26367l = {270}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42201t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ int f42203v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i10, InterfaceC4681b<? super h> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42203v = i10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C11503k2.this.new h(this.f42203v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42201t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C10799b c10799b = C11503k2.this.selfiePoseManager;
                int i11 = this.f42203v;
                this.f42201t = 1;
                Object objM42480k = c10799b.m42480k(i11, this);
                if (objM42480k == objM24843e) {
                    return objM24843e;
                }
                value = objM42480k;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                value = ((C13946n) obj).getValue();
            }
            C11503k2 c11503k2 = C11503k2.this;
            if (C13946n.m52697h(value)) {
                PoseInfo poseInfo = (PoseInfo) value;
                InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
                AbstractC8352y0.AcquireNextPose acquireNextPose = interfaceC7687hM31756i instanceof AbstractC8352y0.AcquireNextPose ? (AbstractC8352y0.AcquireNextPose) interfaceC7687hM31756i : null;
                if (acquireNextPose != null) {
                    c11503k2.m31742d().m31762p(c11503k2.m44877f1(c11503k2.m31742d(), AbstractC8352y0.AcquireNextPose.m33933z(acquireNextPose, null, 0L, null, null, null, false, C7218o.m30201d(poseInfo), null, false, 447, null), null));
                }
            }
            C11503k2 c11503k3 = C11503k2.this;
            Throwable thM52694e = C13946n.m52694e(value);
            if (thM52694e != null) {
                c11503k3.m44880g3(thM52694e);
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$i */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$renderCapture$1", m26366f = "SelfieStepStateManager.kt", m26367l = {1368, 1376}, m26368m = "invokeSuspend")
    public static final class i extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public long f42204t;

        /* JADX INFO: renamed from: u */
        public Object f42205u;

        /* JADX INFO: renamed from: v */
        public int f42206v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ AbstractC8352y0.Capture f42207w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ C11503k2 f42208x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C8301q5.Input f42209y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(AbstractC8352y0.Capture capture, C11503k2 c11503k2, C8301q5.Input input, InterfaceC4681b<? super i> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42207w = capture;
            this.f42208x = c11503k2;
            this.f42209y = input;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new i(this.f42207w, this.f42208x, this.f42209y, interfaceC4681b);
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            long j10;
            AbstractC8352y0.Capture capture;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42206v;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long jLongValue = this.f42207w.getCaptureDeadlineEpochMs().longValue() - System.currentTimeMillis();
                C7321a.Companion companion = C7321a.INSTANCE;
                long jM30700q = C7322b.m30700q(jLongValue, EnumC13960b.MILLISECONDS);
                this.f42204t = jLongValue;
                this.f42206v = 1;
                if (C1061z0.m5965c(jM30700q, this) != objM24843e) {
                    j10 = jLongValue;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                j10 = this.f42204t;
                C13947o.m52701b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                capture = (AbstractC8352y0.Capture) this.f42205u;
                C13947o.m52701b(obj);
            }
            this.f42208x.selfieEventLogger.m33242n();
            if (this.f42208x.m31740b().getValue().getSkipPromptPage()) {
                this.f42208x.m31742d().m31762p(new AbstractC8352y0.AcquireNextPose(capture.getCameraProperties(), capture.getStartSelfieTimestamp(), C7220p.m30215k(), C11507l2.m44903a(this.f42208x.m31742d(), false), capture.getCameraFacingMode(), capture.getIsFlashEnabled(), this.f42207w.mo33180i(), this.f42209y.getPoseConfigs(), capture.getAutoCaptureSupported()));
            } else {
                this.f42208x.m31742d().m31762p(new AbstractC8352y0.ShowInstructions(null, null, this.f42209y.getStrings().getSelfieHintPoseTimeout(), 2, null));
            }
            return Unit.f28062a;
            InterfaceC7687h interfaceC7687hM31756i = this.f42208x.m31742d().m31756i();
            AbstractC8352y0.Capture capture2 = interfaceC7687hM31756i instanceof AbstractC8352y0.Capture ? (AbstractC8352y0.Capture) interfaceC7687hM31756i : null;
            if (capture2 != null && Intrinsics.m30301c(capture2.getCaptureDeadlineEpochMs(), this.f42207w.getCaptureDeadlineEpochMs())) {
                C11507l2.m44905c(capture2);
                C10799b c10799b = this.f42208x.selfiePoseManager;
                this.f42205u = capture2;
                this.f42204t = j10;
                this.f42206v = 2;
                if (c10799b.m42484o(this) != objM24843e) {
                    capture = capture2;
                    this.f42208x.selfieEventLogger.m33242n();
                    if (this.f42208x.m31740b().getValue().getSkipPromptPage()) {
                        this.f42208x.m31742d().m31762p(new AbstractC8352y0.AcquireNextPose(capture.getCameraProperties(), capture.getStartSelfieTimestamp(), C7220p.m30215k(), C11507l2.m44903a(this.f42208x.m31742d(), false), capture.getCameraFacingMode(), capture.getIsFlashEnabled(), this.f42207w.mo33180i(), this.f42209y.getPoseConfigs(), capture.getAutoCaptureSupported()));
                    } else {
                        this.f42208x.m31742d().m31762p(new AbstractC8352y0.ShowInstructions(null, null, this.f42209y.getStrings().getSelfieHintPoseTimeout(), 2, null));
                    }
                    return Unit.f28062a;
                }
                return objM24843e;
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$j */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$renderCapture$3", m26366f = "SelfieStepStateManager.kt", m26367l = {1533}, m26368m = "invokeSuspend")
    public static final class j extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42210t;

        public j(InterfaceC4681b<? super j> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C11503k2.this.new j(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42210t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f42210t = 1;
                if (C1061z0.m5964b(1000L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7687h interfaceC7687hM31756i = C11503k2.this.m31742d().m31756i();
            AbstractC8352y0.Capture capture = interfaceC7687hM31756i instanceof AbstractC8352y0.Capture ? (AbstractC8352y0.Capture) interfaceC7687hM31756i : null;
            if (capture == null) {
                return Unit.f28062a;
            }
            C11503k2.this.m31742d().m31762p(capture.m33944y((57343 & 1) != 0 ? capture.selfieError : null, (57343 & 2) != 0 ? capture.poseScore : 0.0f, (57343 & 4) != 0 ? capture.brightnessInfo : null, (57343 & 8) != 0 ? capture.selfies : null, (57343 & 16) != 0 ? capture.posesNeeded : null, (57343 & 32) != 0 ? capture.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture.isFlashEnabled : false, (57343 & 8192) != 0 ? capture.flashState : AbstractC8352y0.h.ReadyToCapture, (57343 & 16384) != 0 ? capture.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture.isDimLightConditions : false));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((j) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$k */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$renderCapture$4", m26366f = "SelfieStepStateManager.kt", m26367l = {1545}, m26368m = "invokeSuspend")
    public static final class k extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42212t;

        public k(InterfaceC4681b<? super k> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C11503k2.this.new k(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42212t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f42212t = 1;
                if (C1061z0.m5964b(3000L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7687h interfaceC7687hM31756i = C11503k2.this.m31742d().m31756i();
            AbstractC8352y0.Capture capture = interfaceC7687hM31756i instanceof AbstractC8352y0.Capture ? (AbstractC8352y0.Capture) interfaceC7687hM31756i : null;
            if (capture == null) {
                return Unit.f28062a;
            }
            C11503k2.this.m31742d().m31762p(capture.m33944y((57343 & 1) != 0 ? capture.selfieError : null, (57343 & 2) != 0 ? capture.poseScore : 0.0f, (57343 & 4) != 0 ? capture.brightnessInfo : null, (57343 & 8) != 0 ? capture.selfies : null, (57343 & 16) != 0 ? capture.posesNeeded : null, (57343 & 32) != 0 ? capture.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture.isFlashEnabled : false, (57343 & 8192) != 0 ? capture.flashState : AbstractC8352y0.h.Enabled, (57343 & 16384) != 0 ? capture.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture.isDimLightConditions : false));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((k) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$l */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$renderCountdownToCapture$2", m26366f = "SelfieStepStateManager.kt", m26367l = {1180}, m26368m = "invokeSuspend")
    public static final class l extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public long f42214t;

        /* JADX INFO: renamed from: u */
        public int f42215u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8301q5.Input f42216v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C11503k2 f42217w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ AbstractC8352y0.CountdownToCapture f42218x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(C8301q5.Input input, C11503k2 c11503k2, AbstractC8352y0.CountdownToCapture countdownToCapture, InterfaceC4681b<? super l> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42216v = input;
            this.f42217w = c11503k2;
            this.f42218x = countdownToCapture;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new l(this.f42216v, this.f42217w, this.f42218x, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            long j10;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42215u;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long jM33202a = C8182b1.m33202a(this.f42216v);
                this.f42214t = jM33202a;
                this.f42215u = 1;
                if (C1061z0.m5964b(jM33202a, this) == objM24843e) {
                    return objM24843e;
                }
                j10 = jM33202a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f42214t;
                C13947o.m52701b(obj);
            }
            InterfaceC7687h interfaceC7687hM31756i = this.f42217w.m31742d().m31756i();
            AbstractC8352y0.CountdownToCapture countdownToCapture = interfaceC7687hM31756i instanceof AbstractC8352y0.CountdownToCapture ? (AbstractC8352y0.CountdownToCapture) interfaceC7687hM31756i : null;
            if (countdownToCapture == null) {
                return Unit.f28062a;
            }
            int countDown = countdownToCapture.getCountDown();
            if (countDown <= 1 || j10 <= 0) {
                this.f42217w.m31742d().m31762p(new AbstractC8352y0.Capture(countdownToCapture.getSelfieError(), this.f42218x.getPoseScore(), this.f42218x.getBrightnessInfo(), null, countdownToCapture.mo33180i(), countdownToCapture.getStartCaptureTimestamp(), false, this.f42218x.getStartSelfieTimestamp(), countdownToCapture.getCameraProperties(), C11507l2.m44903a(this.f42217w.m31742d(), false), this.f42216v.getPoseConfigs(), this.f42218x.getCameraFacingMode(), this.f42218x.getIsFlashEnabled(), null, null, countdownToCapture.getIsDimLightConditions(), 24648, null));
            } else {
                this.f42217w.m31742d().m31762p(countdownToCapture.m33959y((32764 & 1) != 0 ? countdownToCapture.countDown : countDown - 1, (32764 & 2) != 0 ? countdownToCapture.selfieError : countdownToCapture.getSelfieError(), (32764 & 4) != 0 ? countdownToCapture.startCaptureTimestamp : 0L, (32764 & 8) != 0 ? countdownToCapture.cameraProperties : null, (32764 & 16) != 0 ? countdownToCapture.startSelfieTimestamp : 0L, (32764 & 32) != 0 ? countdownToCapture.poseScore : 0.0f, (32764 & 64) != 0 ? countdownToCapture.brightnessInfo : null, (32764 & Barcode.FORMAT_ITF) != 0 ? countdownToCapture.posesNeeded : null, (32764 & Barcode.FORMAT_QR_CODE) != 0 ? countdownToCapture.selfies : null, (32764 & Barcode.FORMAT_UPC_A) != 0 ? countdownToCapture.backState : null, (32764 & Barcode.FORMAT_UPC_E) != 0 ? countdownToCapture.poseConfigs : null, (32764 & Barcode.FORMAT_PDF417) != 0 ? countdownToCapture.autoCaptureSupported : false, (32764 & Barcode.FORMAT_AZTEC) != 0 ? countdownToCapture.cameraFacingMode : null, (32764 & 8192) != 0 ? countdownToCapture.isFlashEnabled : false, (32764 & 16384) != 0 ? countdownToCapture.isDimLightConditions : false));
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((l) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$m */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$renderCountdownToManualCapture$1", m26366f = "SelfieStepStateManager.kt", m26367l = {1275}, m26368m = "invokeSuspend")
    public static final class m extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42219t;

        public m(InterfaceC4681b<? super m> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C11503k2.this.new m(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42219t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                this.f42219t = 1;
                if (C1061z0.m5964b(1000L, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7687h interfaceC7687hM31756i = C11503k2.this.m31742d().m31756i();
            AbstractC8352y0.CountdownToManualCapture countdownToManualCapture = interfaceC7687hM31756i instanceof AbstractC8352y0.CountdownToManualCapture ? (AbstractC8352y0.CountdownToManualCapture) interfaceC7687hM31756i : null;
            if (countdownToManualCapture == null) {
                return Unit.f28062a;
            }
            int countDown = countdownToManualCapture.getCountDown();
            if (countDown >= 1) {
                C11503k2.this.m31742d().m31762p(countdownToManualCapture.m33966y((4092 & 1) != 0 ? countdownToManualCapture.countDown : countDown - 1, (4092 & 2) != 0 ? countdownToManualCapture.selfieError : countdownToManualCapture.getSelfieError(), (4092 & 4) != 0 ? countdownToManualCapture.cameraProperties : null, (4092 & 8) != 0 ? countdownToManualCapture.posesNeeded : null, (4092 & 16) != 0 ? countdownToManualCapture.startCaptureTimestamp : 0L, (4092 & 32) != 0 ? countdownToManualCapture.autoCaptureSupported : false, (4092 & 64) != 0 ? countdownToManualCapture.startSelfieTimestamp : 0L, (4092 & Barcode.FORMAT_ITF) != 0 ? countdownToManualCapture.backState : null, (4092 & Barcode.FORMAT_QR_CODE) != 0 ? countdownToManualCapture.poseConfigs : null, (4092 & Barcode.FORMAT_UPC_A) != 0 ? countdownToManualCapture.cameraFacingMode : null, (4092 & Barcode.FORMAT_UPC_E) != 0 ? countdownToManualCapture.isFlashEnabled : false, (4092 & Barcode.FORMAT_PDF417) != 0 ? countdownToManualCapture.isDimLightConditions : false));
            }
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((m) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$n */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$renderFinalizeVideoCapture$1", m26366f = "SelfieStepStateManager.kt", m26367l = {1995}, m26368m = "invokeSuspend")
    public static final class n extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42221t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ AbstractC8352y0.FinalizeLocalVideoCapture f42222u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C7686g<AbstractC8352y0> f42223v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture, C7686g<AbstractC8352y0> c7686g, InterfaceC4681b<? super n> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42222u = finalizeLocalVideoCapture;
            this.f42223v = c7686g;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new n(this.f42222u, this.f42223v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42221t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                long minDurationMs = this.f42222u.getMinDurationMs();
                this.f42221t = 1;
                if (C1061z0.m5964b(minDurationMs, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7687h interfaceC7687hM31756i = this.f42223v.m31756i();
            AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture = interfaceC7687hM31756i instanceof AbstractC8352y0.FinalizeLocalVideoCapture ? (AbstractC8352y0.FinalizeLocalVideoCapture) interfaceC7687hM31756i : null;
            if (finalizeLocalVideoCapture == null) {
                return Unit.f28062a;
            }
            this.f42223v.m31762p(AbstractC8352y0.FinalizeLocalVideoCapture.m33969z(finalizeLocalVideoCapture, null, 0L, true, false, null, 0L, null, null, 251, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((n) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$o */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$renderShowInstructions$1", m26366f = "SelfieStepStateManager.kt", m26367l = {373}, m26368m = "invokeSuspend")
    public static final class o extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42224t;

        public o(InterfaceC4681b<? super o> interfaceC4681b) {
            super(1, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C11503k2.this.new o(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f42224t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C7321a.Companion companion = C7321a.INSTANCE;
                long jM30699p = C7322b.m30699p(3, EnumC13960b.SECONDS);
                this.f42224t = 1;
                if (C1061z0.m5965c(jM30699p, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            InterfaceC7687h interfaceC7687hM31756i = C11503k2.this.m31742d().m31756i();
            AbstractC8352y0.ShowInstructions showInstructions = interfaceC7687hM31756i instanceof AbstractC8352y0.ShowInstructions ? (AbstractC8352y0.ShowInstructions) interfaceC7687hM31756i : null;
            if (showInstructions == null) {
                return Unit.f28062a;
            }
            C11503k2.this.m31742d().m31762p(AbstractC8352y0.ShowInstructions.m33991z(showInstructions, null, null, null, 3, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((o) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: tq.k2$p */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.state.SelfieStepStateManager$runManualCaptureEnabledChecker$1", m26366f = "SelfieStepStateManager.kt", m26367l = {2216}, m26368m = "invokeSuspend")
    public static final class p extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f42226t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C7279y f42227u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C11503k2 f42228v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(C7279y c7279y, C11503k2 c11503k2, InterfaceC4681b<? super p> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f42227u = c7279y;
            this.f42228v = c11503k2;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return new p(this.f42227u, this.f42228v, interfaceC4681b);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0020  */
        /* JADX WARN: Code duplicated, block: B:13:0x002a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x003b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0028 -> B:14:0x002b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0020
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = p140fu.C5447c.m24843e()
                int r1 = r5.f42226t
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                p634zt.C13947o.m52701b(r6)
                goto L2b
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                p634zt.C13947o.m52701b(r6)
            L1a:
                kotlin.jvm.internal.y r6 = r5.f42227u
                boolean r6 = r6.f28176a
                if (r6 == 0) goto L53
                r5.f42226t = r2
                r3 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r6 = p019av.C1061z0.m5964b(r3, r5)
                if (r6 != r0) goto L2b
                return r0
            L2b:
                tq.k2 r6 = r5.f42228v
                ls.g r6 = r6.m31742d()
                ls.h r6 = r6.m31756i()
                mq.y0 r6 = (mq.AbstractC8352y0) r6
                boolean r1 = r6 instanceof mq.InterfaceC8180b
                if (r1 == 0) goto L1a
                r1 = r6
                mq.b r1 = (mq.InterfaceC8180b) r1
                boolean r1 = r1.mo33190o()
                if (r1 == 0) goto L1a
                tq.k2 r1 = r5.f42228v
                ls.g r1 = r1.m31742d()
                r1.m31762p(r6)
                kotlin.jvm.internal.y r6 = r5.f42227u
                r1 = 0
                r6.f28176a = r1
                goto L1a
            L53:
                kotlin.Unit r6 = p638kotlin.Unit.f28062a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p461tq.C11503k2.p.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((p) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11503k2(@NotNull C8301q5.Input initialProps, @NotNull C0703l0 savedStateHandle, @NotNull Context applicationContext, @NotNull C10354c.a submitVerificationWorker, @NotNull C6917b.a webRtcWorkerFactory, @NotNull C8189c0.b selfieAnalyzeWorker, @NotNull C6286i.a permissionRequestWorkerFactory, @NotNull C11008a0.a cameraXControllerFactory, @NotNull C11801c.a camera2ControllerFactory, @NotNull InterfaceC13301a cameraStatsManager, @NotNull C6664b navigationStateManager, @NotNull C10102a directFileUploader, @NotNull final InterfaceC1021p0 coroutineScope, @NotNull C10799b.b selfiePoseManagerFactory, @NotNull C8213f0 selfieEventLogger, @NotNull C11430e featureFlagManager, @NotNull C4468c sdkFilesManager) {
        super(initialProps, savedStateHandle, coroutineScope);
        Intrinsics.checkNotNullParameter(initialProps, "initialProps");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(submitVerificationWorker, "submitVerificationWorker");
        Intrinsics.checkNotNullParameter(webRtcWorkerFactory, "webRtcWorkerFactory");
        Intrinsics.checkNotNullParameter(selfieAnalyzeWorker, "selfieAnalyzeWorker");
        Intrinsics.checkNotNullParameter(permissionRequestWorkerFactory, "permissionRequestWorkerFactory");
        Intrinsics.checkNotNullParameter(cameraXControllerFactory, "cameraXControllerFactory");
        Intrinsics.checkNotNullParameter(camera2ControllerFactory, "camera2ControllerFactory");
        Intrinsics.checkNotNullParameter(cameraStatsManager, "cameraStatsManager");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(directFileUploader, "directFileUploader");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(selfiePoseManagerFactory, "selfiePoseManagerFactory");
        Intrinsics.checkNotNullParameter(selfieEventLogger, "selfieEventLogger");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.savedStateHandle = savedStateHandle;
        this.applicationContext = applicationContext;
        this.submitVerificationWorker = submitVerificationWorker;
        this.webRtcWorkerFactory = webRtcWorkerFactory;
        this.selfieAnalyzeWorker = selfieAnalyzeWorker;
        this.permissionRequestWorkerFactory = permissionRequestWorkerFactory;
        this.cameraXControllerFactory = cameraXControllerFactory;
        this.camera2ControllerFactory = camera2ControllerFactory;
        this.cameraStatsManager = cameraStatsManager;
        this.navigationStateManager = navigationStateManager;
        this.directFileUploader = directFileUploader;
        this.selfiePoseManagerFactory = selfiePoseManagerFactory;
        this.selfieEventLogger = selfieEventLogger;
        this.featureFlagManager = featureFlagManager;
        this.sdkFilesManager = sdkFilesManager;
        this.webRtcManager = C7377c.m30849b();
        this.selfiePoseManager = selfiePoseManagerFactory.mo42485a(m31740b().getValue().getInquiryId(), m31740b().getValue().getSessionToken(), m31740b().getValue().getFromStep(), m31740b().getValue().m33632B(), m31740b().getValue().getPoseTimeoutMs());
        selfieEventLogger.m33243o(m31740b().getValue().getUsePerPoseReveal());
        if (m31742d().m31756i() == null) {
            m31742d().m31762p(m44872b1(m31740b().getValue()));
        }
        m31742d().m31761o(new Function1() { // from class: tq.a
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44738Q0(coroutineScope, this, (AbstractC8352y0) obj);
            }
        });
        C0997k.m5804d(coroutineScope, C0979g1.m5664d(), null, new b(null), 2, null);
    }

    /* JADX INFO: renamed from: A2 */
    public static final Unit m44679A2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B1 */
    public static final Unit m44682B1(C11503k2 c11503k2, AbstractC8352y0.CountdownToCapture countdownToCapture, C8301q5.Input input, C8189c0.c output) {
        Intrinsics.checkNotNullParameter(output, "output");
        InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
        AbstractC8352y0.CountdownToCapture countdownToCapture2 = interfaceC7687hM31756i instanceof AbstractC8352y0.CountdownToCapture ? (AbstractC8352y0.CountdownToCapture) interfaceC7687hM31756i : null;
        if (countdownToCapture2 == null) {
            return Unit.f28062a;
        }
        if (!(output instanceof C8189c0.c.a)) {
            if (output instanceof C8189c0.c.b) {
                c11503k2.m44880g3(((C8189c0.c.b) output).getError());
            } else {
                if (!(output instanceof C8189c0.c.C14148c)) {
                    throw new C13944l();
                }
                c11503k2.m31742d().m31762p(new AbstractC8352y0.StartCapture(false, null, countdownToCapture2.getPoseScore(), countdownToCapture2.getBrightnessInfo(), countdownToCapture.mo33180i(), null, countdownToCapture2.getStartCaptureTimestamp(), false, countdownToCapture2.getStartSelfieTimestamp(), countdownToCapture2.getCameraProperties(), C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), countdownToCapture2.getCameraFacingMode(), countdownToCapture2.getIsFlashEnabled(), ((C8189c0.c.C14148c) output).getIsDimLightConditions(), 163, null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B2 */
    public static final Unit m44683B2(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C1 */
    public static final Unit m44686C1(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D1 */
    public static final Unit m44689D1(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX INFO: renamed from: D2 */
    public static final Unit m44690D2(C11503k2 c11503k2, boolean z10, C10354c.d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C10354c.d.b) {
            c11503k2.m44881h3(C8301q5.c.d.f31002a);
        } else {
            if (!(it instanceof C10354c.d.Error)) {
                throw new C13944l();
            }
            InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
            AbstractC8352y0.Submit submit = interfaceC7687hM31756i instanceof AbstractC8352y0.Submit ? (AbstractC8352y0.Submit) interfaceC7687hM31756i : null;
            if (submit == null) {
                return Unit.f28062a;
            }
            if (z10) {
                C10354c.d.Error error = (C10354c.d.Error) it;
                if (C8251j6.m33268B(error.getCause())) {
                    c11503k2.m31742d().m31762p(AbstractC8352y0.Submit.m34016z(submit, null, null, null, 0L, null, null, 0, error.getCause(), 127, null));
                } else {
                    c11503k2.m44881h3(new C8301q5.c.Error(((C10354c.d.Error) it).getCause()));
                }
            } else {
                c11503k2.m44881h3(new C8301q5.c.Error(((C10354c.d.Error) it).getCause()));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E1 */
    public static final Unit m44693E1(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E2 */
    public static final Unit m44694E2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F2 */
    public static final Unit m44697F2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G1 */
    public static final Unit m44700G1(PoseInfo poseInfo, EnumC12881a enumC12881a, C11503k2 c11503k2, AbstractC8352y0.CountdownToManualCapture countdownToManualCapture, String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        c11503k2.m31742d().m31762p(c11503k2.m44877f1(c11503k2.m31742d(), countdownToManualCapture, new AbstractC8181b0.SelfieImage(absolutePath, AbstractC8181b0.a.MANUAL, enumC12881a, System.currentTimeMillis(), poseInfo.getToken())));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G2 */
    public static final Unit m44701G2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H1 */
    public static final Unit m44704H1(C11503k2 c11503k2, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c11503k2.m44880g3(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H2 */
    public static final Unit m44705H2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I1 */
    public static final Unit m44708I1(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I2 */
    public static final Unit m44709I2(C11503k2 c11503k2) {
        InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
        AbstractC8352y0.Submit submit = interfaceC7687hM31756i instanceof AbstractC8352y0.Submit ? (AbstractC8352y0.Submit) interfaceC7687hM31756i : null;
        if (submit == null) {
            return Unit.f28062a;
        }
        c11503k2.m31742d().m31762p(AbstractC8352y0.Submit.m34016z(submit, null, null, null, 0L, null, null, submit.getSubmitAttempt() + 1, null, 63, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J1 */
    public static final Unit m44712J1(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K1 */
    public static final Unit m44715K1(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K2 */
    public static final Unit m44716K2(C11503k2 c11503k2, C8301q5.Input input, AbstractC8352y0.WaitForCameraFeed waitForCameraFeed, long j10, C11060v cameraProperties) {
        Parcelable showPoseHint;
        Intrinsics.checkNotNullParameter(cameraProperties, "cameraProperties");
        c11503k2.selfieEventLogger.m33242n();
        if (c11503k2.m44884j3(input) == EnumC13875a.Stream) {
            c11503k2.selfieEventLogger.m33239k();
            c11503k2.m31742d().m31762p(new AbstractC8352y0.WaitForWebRtcSetup(input.getVideoCaptureConfig().getWebRtcJwt(), cameraProperties, j10, C11507l2.m44903a(c11503k2.m31742d(), false), waitForCameraFeed.m34028i(), input.getPoseConfigs(), true, waitForCameraFeed.getCameraFacingMode(), waitForCameraFeed.getIsFlashEnabled()));
        } else {
            c11503k2.selfieEventLogger.m33230b((AbstractC8352y0) c11503k2.m31742d().m31756i());
            EnumC12881a pose = ((PoseInfo) CollectionsKt.m30033d0(waitForCameraFeed.m34028i())).getPose();
            C7686g<AbstractC8352y0> c7686gM31742d = c11503k2.m31742d();
            if (input.getUsePerPoseReveal()) {
                showPoseHint = new AbstractC8352y0.AcquireNextPose(cameraProperties, j10, C7220p.m30215k(), C11507l2.m44903a(c11503k2.m31742d(), false), waitForCameraFeed.getCameraFacingMode(), waitForCameraFeed.getIsFlashEnabled(), waitForCameraFeed.m34028i(), input.getPoseConfigs(), true);
            } else if (pose == EnumC12881a.Center) {
                showPoseHint = new AbstractC8352y0.StartCapture(false, null, 0.0f, null, waitForCameraFeed.m34028i(), null, System.currentTimeMillis(), false, j10, cameraProperties, C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), waitForCameraFeed.getCameraFacingMode(), waitForCameraFeed.getIsFlashEnabled(), false, 163, null);
            } else {
                showPoseHint = new AbstractC8352y0.ShowPoseHint(C7220p.m30215k(), waitForCameraFeed.m34028i(), true, cameraProperties, j10, C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), waitForCameraFeed.getCameraFacingMode(), waitForCameraFeed.getIsFlashEnabled());
            }
            c7686gM31742d.m31762p(showPoseHint);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L1 */
    public static final Unit m44719L1(C7686g c7686g, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = new ArrayList();
        String absolutePath = it.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        arrayList.add(new AbstractC8181b0.SelfieVideo(absolutePath, AbstractC8181b0.a.MANUAL));
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture = interfaceC7687hM31756i instanceof AbstractC8352y0.FinalizeLocalVideoCapture ? (AbstractC8352y0.FinalizeLocalVideoCapture) interfaceC7687hM31756i : null;
        if (finalizeLocalVideoCapture == null) {
            return Unit.f28062a;
        }
        c7686g.m31762p(AbstractC8352y0.FinalizeLocalVideoCapture.m33969z(finalizeLocalVideoCapture, CollectionsKt.m30052w0(finalizeLocalVideoCapture.mo33931w(), arrayList), 0L, false, true, null, 0L, null, null, 246, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L2 */
    public static final Unit m44720L2(C11503k2 c11503k2, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m44772a1(c11503k2, c11503k2.m31742d(), false, 1, null).invoke(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M1 */
    public static final Unit m44723M1(C7686g c7686g, C8301q5.Input input, AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture) {
        InterfaceC7687h interfaceC7687hM31756i = c7686g.m31756i();
        AbstractC8352y0.FinalizeLocalVideoCapture finalizeLocalVideoCapture2 = interfaceC7687hM31756i instanceof AbstractC8352y0.FinalizeLocalVideoCapture ? (AbstractC8352y0.FinalizeLocalVideoCapture) interfaceC7687hM31756i : null;
        if (finalizeLocalVideoCapture2 != null && finalizeLocalVideoCapture2.getIsFinalizeComplete()) {
            c7686g.m31762p(C11507l2.m44907e(c7686g, input.getPoseConfigs(), finalizeLocalVideoCapture2.mo33931w(), null, finalizeLocalVideoCapture.getCameraProperties(), finalizeLocalVideoCapture.getStartSelfieTimestamp(), C11507l2.m44903a(c7686g, false)));
            return Unit.f28062a;
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M2 */
    public static final Unit m44724M2(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N1 */
    public static final Unit m44727N1(C11503k2 c11503k2, C7686g c7686g) {
        c11503k2.m44873c1(c7686g, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N2 */
    public static final Unit m44728N2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O1 */
    public static final Unit m44731O1(C11503k2 c11503k2) {
        c11503k2.m31743e(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O2 */
    public static final Unit m44732O2(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P1 */
    public static final Unit m44735P1(C11503k2 c11503k2, C7686g c7686g, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c7686g, input, true);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P2 */
    public static final Unit m44736P2(C11503k2 c11503k2, AbstractC8352y0.WaitForCameraFeed waitForCameraFeed, C8301q5.Input input, C6286i.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getPermissionState().getResult() == EnumC5397s1.PermissionGranted) {
            c11503k2.m31742d().m31762p(AbstractC8352y0.WaitForCameraFeed.m34025z(waitForCameraFeed, true, false, null, null, null, false, null, false, 254, null));
        } else if (!input.getSkipPromptPage()) {
            c11503k2.m31742d().m31762p(new AbstractC8352y0.ShowInstructions(null, null, null, 6, null));
        } else if (input.getBackStepEnabled()) {
            c11503k2.m44881h3(C8301q5.c.a.f30999a);
        } else if (it.getPermissionState().getResult() == EnumC5397s1.SettingsLaunched) {
            c11503k2.m31742d().m31762p(AbstractC8352y0.WaitForCameraFeed.m34025z(waitForCameraFeed, true, false, null, null, null, false, null, false, 254, null));
        } else {
            c11503k2.m44881h3(new C8301q5.c.Error(new InternalErrorInfo.PermissionErrorInfo("User rejected camera permissions for the selfie flow.")));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q0 */
    public static final Unit m44738Q0(InterfaceC1021p0 interfaceC1021p0, C11503k2 c11503k2, AbstractC8352y0 abstractC8352y0) {
        if (abstractC8352y0 == null) {
            return Unit.f28062a;
        }
        C0997k.m5804d(interfaceC1021p0, C0979g1.m5664d(), null, c11503k2.new a(abstractC8352y0, null), 2, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q2 */
    public static final Unit m44739Q2(C11503k2 c11503k2, AbstractC8352y0.WaitForCameraFeed waitForCameraFeed, C8301q5.Input input, C6286i.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getPermissionState().getResult() == EnumC5397s1.PermissionGranted) {
            c11503k2.m31742d().m31762p(AbstractC8352y0.WaitForCameraFeed.m34025z(waitForCameraFeed, false, true, null, null, null, false, null, false, 253, null));
        } else if (!input.getSkipPromptPage()) {
            c11503k2.m31742d().m31762p(new AbstractC8352y0.ShowInstructions(null, null, null, 6, null));
        } else if (input.getBackStepEnabled()) {
            c11503k2.m44881h3(C8301q5.c.a.f30999a);
        } else if (it.getPermissionState().getResult() == EnumC5397s1.SettingsLaunched) {
            c11503k2.m31742d().m31762p(AbstractC8352y0.WaitForCameraFeed.m34025z(waitForCameraFeed, false, true, null, null, null, false, null, false, 253, null));
        } else {
            c11503k2.m44881h3(new C8301q5.c.Error(new InternalErrorInfo.PermissionErrorInfo("User rejected camera permissions for the selfie flow.")));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S1 */
    public static final Unit m44744S1(C11503k2 c11503k2, C8301q5.Input input, AbstractC8352y0.g gVar, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c11503k2.selfieEventLogger.m33241m(input.getFromStep());
        c11503k2.m31742d().m31762p(new AbstractC8352y0.r(gVar.mo33931w(), it, gVar.getCameraProperties(), gVar.getStartSelfieTimestamp(), C11507l2.m44903a(c11503k2.m31742d(), false), gVar.getCameraFacingMode()));
        c11503k2.webRtcManager.m30843e();
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S2 */
    public static final Unit m44745S2(final AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup, final C11503k2 c11503k2, final C8301q5.Input input, C6917b.b it) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C6917b.b.C14119b) {
            C11060v cameraProperties = waitForWebRtcSetup.getCameraProperties();
            InterfaceC7375a interfaceC7375a = c11503k2.webRtcManager;
            if (interfaceC7375a != null) {
                interfaceC7375a.m30840b(c11503k2.webRtcWorkerFactory.getService());
            }
            InterfaceC7375a interfaceC7375a2 = c11503k2.webRtcManager;
            if (interfaceC7375a2 != null) {
                interfaceC7375a2.m30847i(c11503k2.applicationContext);
            }
            int width = cameraProperties.getSize().getWidth();
            int height = cameraProperties.getSize().getHeight();
            if (cameraProperties.getRotation() == 90 || cameraProperties.getRotation() == 270) {
                i10 = width;
                i11 = height;
            } else {
                i11 = width;
                i10 = height;
            }
            InterfaceC7375a interfaceC7375a3 = c11503k2.webRtcManager;
            if (interfaceC7375a3 != null) {
                C6917b.b.C14119b c14119b = (C6917b.b.C14119b) it;
                interfaceC7375a3.m30844f(c14119b.getResult().getUsername(), c14119b.getResult().getCredential(), c14119b.getResult().getServerUrl(), waitForWebRtcSetup.getWebRtcJwt(), i11, i10, input.getVideoCaptureConfig().getRecordAudio(), new Function0() { // from class: tq.e2
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C11503k2.m44749T2(this.f42128a, input, waitForWebRtcSetup);
                    }
                }, new Function0() { // from class: tq.f2
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C11503k2.m44753U2(this.f42136a, waitForWebRtcSetup);
                    }
                }, new Function0() { // from class: tq.g2
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C11503k2.m44757V2(this.f42144a, input);
                    }
                }, new Function1() { // from class: tq.h2
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C11503k2.m44761W2(this.f42151a, (String) obj);
                    }
                });
            }
        } else {
            if (!(it instanceof C6917b.b.Error)) {
                throw new C13944l();
            }
            InterfaceC7375a interfaceC7375a4 = c11503k2.webRtcManager;
            if (interfaceC7375a4 != null) {
                interfaceC7375a4.m30839a();
            }
            c11503k2.m31742d().m31762p(new AbstractC8352y0.RestartCamera(false, false, C11507l2.m44903a(c11503k2.m31742d(), false), waitForWebRtcSetup.getCameraFacingMode(), 3, null));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T1 */
    public static final Unit m44748T1() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T2 */
    public static final Unit m44749T2(C11503k2 c11503k2, C8301q5.Input input, AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup) {
        c11503k2.selfieEventLogger.m33240l(input.getFromStep());
        c11503k2.selfieEventLogger.m33230b((AbstractC8352y0) c11503k2.m31742d().m31756i());
        c11503k2.m31742d().m31762p(new AbstractC8352y0.StartCapture(false, null, 0.0f, null, waitForWebRtcSetup.mo33180i(), null, System.currentTimeMillis(), false, waitForWebRtcSetup.getStartSelfieTimestamp(), waitForWebRtcSetup.getCameraProperties(), C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), waitForWebRtcSetup.getCameraFacingMode(), waitForWebRtcSetup.getIsFlashEnabled(), false, 163, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U1 */
    public static final Unit m44752U1(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U2 */
    public static final Unit m44753U2(C11503k2 c11503k2, AbstractC8352y0.WaitForWebRtcSetup waitForWebRtcSetup) {
        c11503k2.webRtcManager.m30839a();
        c11503k2.m31742d().m31762p(new AbstractC8352y0.RestartCamera(false, false, C11507l2.m44903a(c11503k2.m31742d(), false), waitForWebRtcSetup.getCameraFacingMode(), 3, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V1 */
    public static final Unit m44756V1(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V2 */
    public static final Unit m44757V2(C11503k2 c11503k2, C8301q5.Input input) {
        c11503k2.selfieEventLogger.m33238j(input.getFromStep());
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W1 */
    public static final Unit m44760W1(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W2 */
    public static final Unit m44761W2(C11503k2 c11503k2, String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        c11503k2.selfieEventLogger.m33237i(step);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X2 */
    public static final Unit m44764X2(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y0 */
    public static final Unit m44766Y0(C7686g c7686g, C11503k2 c11503k2, boolean z10, Throwable cameraError) {
        Intrinsics.checkNotNullParameter(cameraError, "cameraError");
        AbstractC8352y0 abstractC8352y0 = (AbstractC8352y0) c7686g.m31756i();
        if (abstractC8352y0 == null) {
            return Unit.f28062a;
        }
        if (!(cameraError instanceof AbstractC11037k)) {
            c11503k2.m31743e(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Unexpected camera error with type " + cameraError.getClass().getCanonicalName())));
            return Unit.f28062a;
        }
        AbstractC11037k abstractC11037k = (AbstractC11037k) cameraError;
        if (!(abstractC11037k instanceof C11057t0)) {
            if (abstractC11037k instanceof C11061v0) {
                c11503k2.m31743e(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Unable to find a camera that satisfies the requirements for the selfie flow.")));
            } else if (abstractC11037k instanceof C11049p0) {
                c11503k2.m31743e(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Audio recording permission is required but was not granted.")));
            } else if (abstractC11037k instanceof C11009a1) {
                if (z10) {
                    C11507l2.m44905c(abstractC8352y0);
                    if (C8251j6.m33274H(abstractC8352y0)) {
                        c7686g.m31762p(new AbstractC8352y0.RestartCamera(false, false, C11507l2.m44903a(c7686g, false), abstractC8352y0.getCameraFacingMode(), 3, null));
                    }
                } else {
                    c11503k2.m31743e(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Recording too long.")));
                }
            } else if (abstractC11037k instanceof C11023f0) {
                c11503k2.m31743e(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Unable to save video capture to device.")));
            } else if (abstractC11037k instanceof C11036j1) {
                c11503k2.m31743e(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Unsupported device.")));
            } else {
                if (!(abstractC11037k instanceof C11069z0)) {
                    throw new C13944l();
                }
                if (z10) {
                    C11507l2.m44905c(abstractC8352y0);
                    if (C8251j6.m33274H(abstractC8352y0)) {
                        c7686g.m31762p(new AbstractC8352y0.RestartCamera(false, false, C11507l2.m44903a(c7686g, false), abstractC8352y0.getCameraFacingMode(), 3, null));
                    }
                } else {
                    c11503k2.m31743e(new C8301q5.c.Error(new InternalErrorInfo.CameraErrorInfo("Recording interrupted.")));
                }
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y1 */
    public static final Unit m44767Y1(C11503k2 c11503k2, C8301q5.Input input, AbstractC8352y0.RestartCamera restartCamera) {
        c11503k2.m31742d().m31762p(new AbstractC8352y0.WaitForCameraFeed(false, false, C11507l2.m44903a(c11503k2.m31742d(), false), input.m33662z(), input.getPoseConfigs(), false, restartCamera.getCameraFacingMode(), false, 163, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y2 */
    public static final Unit m44768Y2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z2 */
    public static final Unit m44770Z2(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: a1 */
    public static /* synthetic */ Function1 m44772a1(C11503k2 c11503k2, C7686g c7686g, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return c11503k2.m44869Z0(c7686g, z10);
    }

    /* JADX INFO: renamed from: a2 */
    public static final Unit m44773a2(C11503k2 c11503k2, AbstractC8352y0.j jVar) {
        InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
        AbstractC8352y0.j jVar2 = interfaceC7687hM31756i instanceof AbstractC8352y0.j ? (AbstractC8352y0.j) interfaceC7687hM31756i : null;
        if (jVar2 == null) {
            return Unit.f28062a;
        }
        c11503k2.m31742d().m31762p(new AbstractC8352y0.Submit(jVar2.mo33931w(), jVar2.getWebRtcObjectId(), jVar2.getCameraProperties(), jVar2.getStartSelfieTimestamp(), C11507l2.m44903a(c11503k2.m31742d(), true), jVar.getCameraFacingMode(), 0, null, 192, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b2 */
    public static final Unit m44775b2(C11503k2 c11503k2, C8301q5.Input input, AbstractC8352y0.j jVar) {
        c11503k2.m31742d().m31762p(new AbstractC8352y0.WaitForCameraFeed(false, false, C11507l2.m44903a(c11503k2.m31742d(), false), input.m33662z(), input.getPoseConfigs(), false, jVar.getCameraFacingMode(), false, 163, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: b3 */
    public static final Unit m44776b3(C11503k2 c11503k2, AbstractC8352y0.r rVar) {
        c11503k2.m31742d().m31762p(C11507l2.m44907e(c11503k2.m31742d(), c11503k2.m31740b().getValue().getPoseConfigs(), rVar.mo33931w(), rVar.getWebRtcObjectId(), rVar.getCameraProperties(), rVar.getStartSelfieTimestamp(), C11507l2.m44903a(c11503k2.m31742d(), false)));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c2 */
    public static final Unit m44778c2(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c3 */
    public static final Unit m44779c3(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d2 */
    public static final Unit m44781d2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d3 */
    public static final Unit m44782d3(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e3 */
    public static final Unit m44784e3(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f2 */
    public static final Unit m44786f2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g2 */
    public static final Unit m44789g2(C11503k2 c11503k2, AbstractC8352y0.ShowInstructions showInstructions) {
        c11503k2.m31744f(AbstractC8352y0.ShowInstructions.m33991z(showInstructions, null, null, null, 3, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h1 */
    public static final Unit m44792h1(EnumC12881a pose, boolean z10) {
        Intrinsics.checkNotNullParameter(pose, "pose");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h2 */
    public static final Unit m44793h2(C11503k2 c11503k2, C8301q5.Input input, AbstractC8352y0.ShowInstructions showInstructions) {
        c11503k2.selfieEventLogger.m33231c();
        c11503k2.m31742d().m31762p(new AbstractC8352y0.WaitForCameraFeed(false, false, C11507l2.m44904b(c11503k2.m31742d(), false, 1, null), input.m33662z(), input.getPoseConfigs(), false, showInstructions.getCameraFacingMode(), false, 163, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i1 */
    public static final Unit m44796i1(C11503k2 c11503k2, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
        AbstractC8352y0.AcquireNextPose acquireNextPose = interfaceC7687hM31756i instanceof AbstractC8352y0.AcquireNextPose ? (AbstractC8352y0.AcquireNextPose) interfaceC7687hM31756i : null;
        if (acquireNextPose == null) {
            return Unit.f28062a;
        }
        C11507l2.m44905c(acquireNextPose);
        c11503k2.m31742d().m31762p(new AbstractC8352y0.AcquireNextPose(acquireNextPose.getCameraProperties(), acquireNextPose.getStartSelfieTimestamp(), C7220p.m30215k(), C11507l2.m44903a(c11503k2.m31742d(), false), acquireNextPose.getCameraFacingMode(), acquireNextPose.getIsFlashEnabled(), C7220p.m30215k(), acquireNextPose.getPoseConfigs(), acquireNextPose.getAutoCaptureSupported()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i2 */
    public static final Unit m44797i2(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j1 */
    public static final Unit m44800j1(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k1 */
    public static final Unit m44803k1(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: k2 */
    public static final Unit m44804k2(C11503k2 c11503k2, AbstractC8352y0.ShowPoseHint showPoseHint, C8301q5.Input input) {
        C7686g<AbstractC8352y0> c7686gM31742d = c11503k2.m31742d();
        List<PoseInfo> listMo33180i = showPoseHint.mo33180i();
        c7686gM31742d.m31762p(new AbstractC8352y0.Capture(null, 0.0f, null, showPoseHint.mo33931w(), listMo33180i, System.currentTimeMillis(), showPoseHint.getAutoCaptureSupported(), showPoseHint.getStartSelfieTimestamp(), showPoseHint.getCameraProperties(), C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), showPoseHint.getCameraFacingMode(), showPoseHint.getIsFlashEnabled(), null, c11503k2.m31740b().getValue().getUsePerPoseReveal() ? Long.valueOf(System.currentTimeMillis() + c11503k2.selfiePoseManager.getPerPoseTimeoutMs()) : null, false, 8193, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l1 */
    public static final Unit m44807l1(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: l2 */
    public static final Unit m44808l2(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m1 */
    public static final Unit m44811m1(C11503k2 c11503k2, C11060v.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c11503k2.m31742d().m31762p(new AbstractC8352y0.RestartCamera(false, false, C11507l2.m44903a(c11503k2.m31742d(), false), it, 3, null));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m2 */
    public static final Unit m44812m2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n1 */
    public static final Unit m44815n1(boolean z10) {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n2 */
    public static final Unit m44816n2(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p1 */
    public static final Unit m44821p1(C11503k2 c11503k2, AbstractC8352y0.Capture capture, C8189c0.c output) {
        Intrinsics.checkNotNullParameter(output, "output");
        InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
        AbstractC8352y0.Capture capture2 = interfaceC7687hM31756i instanceof AbstractC8352y0.Capture ? (AbstractC8352y0.Capture) interfaceC7687hM31756i : null;
        if (capture2 == null) {
            return Unit.f28062a;
        }
        if (output instanceof C8189c0.c.a) {
            C8189c0.c.a aVar = (C8189c0.c.a) output;
            if (aVar.getSelfie() != null) {
                AbstractC8181b0 selfie = aVar.getSelfie();
                if (selfie == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                c11503k2.selfieEventLogger.m33235g(capture2, selfie);
                c11503k2.m31742d().m31762p(c11503k2.m44877f1(c11503k2.m31742d(), capture, selfie));
            } else {
                c11503k2.m31742d().m31762p(capture2.m33944y((57343 & 1) != 0 ? capture2.selfieError : null, (57343 & 2) != 0 ? capture2.poseScore : 0.0f, (57343 & 4) != 0 ? capture2.brightnessInfo : null, (57343 & 8) != 0 ? capture2.selfies : null, (57343 & 16) != 0 ? capture2.posesNeeded : null, (57343 & 32) != 0 ? capture2.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture2.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture2.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture2.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture2.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture2.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture2.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture2.isFlashEnabled : false, (57343 & 8192) != 0 ? capture2.flashState : AbstractC8352y0.h.FlashOn, (57343 & 16384) != 0 ? capture2.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture2.isDimLightConditions : false));
            }
        } else if (output instanceof C8189c0.c.C14148c) {
            C8189c0.c.C14148c c14148c = (C8189c0.c.C14148c) output;
            if (c14148c.getError() == EnumC12883c.FaceDetectionUnsupported) {
                c11503k2.m31742d().m31762p(capture2.m33944y((57343 & 1) != 0 ? capture2.selfieError : null, (57343 & 2) != 0 ? capture2.poseScore : c14148c.getPoseScore(), (57343 & 4) != 0 ? capture2.brightnessInfo : c14148c.getBrightnessInfo(), (57343 & 8) != 0 ? capture2.selfies : null, (57343 & 16) != 0 ? capture2.posesNeeded : null, (57343 & 32) != 0 ? capture2.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture2.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture2.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture2.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture2.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture2.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture2.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture2.isFlashEnabled : false, (57343 & 8192) != 0 ? capture2.flashState : null, (57343 & 16384) != 0 ? capture2.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture2.isDimLightConditions : c14148c.getIsDimLightConditions()));
            } else {
                c11503k2.m31742d().m31762p(capture2.m33944y((57343 & 1) != 0 ? capture2.selfieError : c14148c.getError(), (57343 & 2) != 0 ? capture2.poseScore : c14148c.getPoseScore(), (57343 & 4) != 0 ? capture2.brightnessInfo : c14148c.getBrightnessInfo(), (57343 & 8) != 0 ? capture2.selfies : null, (57343 & 16) != 0 ? capture2.posesNeeded : null, (57343 & 32) != 0 ? capture2.startCaptureTimestamp : 0L, (57343 & 64) != 0 ? capture2.autoCaptureSupported : false, (57343 & Barcode.FORMAT_ITF) != 0 ? capture2.startSelfieTimestamp : 0L, (57343 & Barcode.FORMAT_QR_CODE) != 0 ? capture2.cameraProperties : null, (57343 & Barcode.FORMAT_UPC_A) != 0 ? capture2.backState : null, (57343 & Barcode.FORMAT_UPC_E) != 0 ? capture2.poseConfigs : null, (57343 & Barcode.FORMAT_PDF417) != 0 ? capture2.cameraFacingMode : null, (57343 & Barcode.FORMAT_AZTEC) != 0 ? capture2.isFlashEnabled : false, (57343 & 8192) != 0 ? capture2.flashState : null, (57343 & 16384) != 0 ? capture2.captureDeadlineEpochMs : null, (57343 & 32768) != 0 ? capture2.isDimLightConditions : c14148c.getIsDimLightConditions()));
            }
        } else {
            if (!(output instanceof C8189c0.c.b)) {
                throw new C13944l();
            }
            c11503k2.m44880g3(((C8189c0.c.b) output).getError());
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p2 */
    public static final Unit m44822p2(C11503k2 c11503k2, AbstractC8352y0.StartCapture startCapture, C8301q5.Input input, C8189c0.c output) {
        Intrinsics.checkNotNullParameter(output, "output");
        InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
        AbstractC8352y0.StartCapture startCapture2 = interfaceC7687hM31756i instanceof AbstractC8352y0.StartCapture ? (AbstractC8352y0.StartCapture) interfaceC7687hM31756i : null;
        if (startCapture2 == null) {
            return Unit.f28062a;
        }
        if (output instanceof C8189c0.c.a) {
            C8189c0.c.a aVar = (C8189c0.c.a) output;
            c11503k2.m31742d().m31762p(new AbstractC8352y0.StartCaptureFaceDetected(startCapture.getStartCaptureTimestamp(), startCapture.getCameraProperties(), startCapture.getStartSelfieTimestamp(), aVar.getPoseScore(), aVar.getBrightnessInfo(), startCapture.mo33180i(), startCapture.mo33931w(), C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), startCapture.getAutoCaptureSupported(), startCapture.getCameraFacingMode(), startCapture.getIsFlashEnabled(), aVar.getIsDimLightConditions()));
        } else if (output instanceof C8189c0.c.b) {
            c11503k2.m44880g3(((C8189c0.c.b) output).getError());
        } else {
            if (!(output instanceof C8189c0.c.C14148c)) {
                throw new C13944l();
            }
            C8189c0.c.C14148c c14148c = (C8189c0.c.C14148c) output;
            c11503k2.m31742d().m31762p(c14148c.getError() == EnumC12883c.FaceDetectionUnsupported ? startCapture2.m34005y((16242 & 1) != 0 ? startCapture2.centered : false, (16242 & 2) != 0 ? startCapture2.selfieError : null, (16242 & 4) != 0 ? startCapture2.poseScore : c14148c.getPoseScore(), (16242 & 8) != 0 ? startCapture2.brightnessInfo : c14148c.getBrightnessInfo(), (16242 & 16) != 0 ? startCapture2.posesNeeded : null, (16242 & 32) != 0 ? startCapture2.selfies : null, (16242 & 64) != 0 ? startCapture2.startCaptureTimestamp : 0L, (16242 & Barcode.FORMAT_ITF) != 0 ? startCapture2.autoCaptureSupported : false, (16242 & Barcode.FORMAT_QR_CODE) != 0 ? startCapture2.startSelfieTimestamp : 0L, (16242 & Barcode.FORMAT_UPC_A) != 0 ? startCapture2.cameraProperties : null, (16242 & Barcode.FORMAT_UPC_E) != 0 ? startCapture2.backState : null, (16242 & Barcode.FORMAT_PDF417) != 0 ? startCapture2.poseConfigs : null, (16242 & Barcode.FORMAT_AZTEC) != 0 ? startCapture2.cameraFacingMode : null, (16242 & 8192) != 0 ? startCapture2.isFlashEnabled : false, (16242 & 16384) != 0 ? startCapture2.isDimLightConditions : c14148c.getIsDimLightConditions()) : startCapture2.m34005y((16242 & 1) != 0 ? startCapture2.centered : false, (16242 & 2) != 0 ? startCapture2.selfieError : c14148c.getError(), (16242 & 4) != 0 ? startCapture2.poseScore : c14148c.getPoseScore(), (16242 & 8) != 0 ? startCapture2.brightnessInfo : c14148c.getBrightnessInfo(), (16242 & 16) != 0 ? startCapture2.posesNeeded : null, (16242 & 32) != 0 ? startCapture2.selfies : null, (16242 & 64) != 0 ? startCapture2.startCaptureTimestamp : 0L, (16242 & Barcode.FORMAT_ITF) != 0 ? startCapture2.autoCaptureSupported : false, (16242 & Barcode.FORMAT_QR_CODE) != 0 ? startCapture2.startSelfieTimestamp : 0L, (16242 & Barcode.FORMAT_UPC_A) != 0 ? startCapture2.cameraProperties : null, (16242 & Barcode.FORMAT_UPC_E) != 0 ? startCapture2.backState : null, (16242 & Barcode.FORMAT_PDF417) != 0 ? startCapture2.poseConfigs : null, (16242 & Barcode.FORMAT_AZTEC) != 0 ? startCapture2.cameraFacingMode : null, (16242 & 8192) != 0 ? startCapture2.isFlashEnabled : false, (16242 & 16384) != 0 ? startCapture2.isDimLightConditions : c14148c.getIsDimLightConditions()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q1 */
    public static final Unit m44825q1(PoseInfo poseInfo, EnumC12881a enumC12881a, C11503k2 c11503k2, AbstractC8352y0.Capture capture, String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        c11503k2.m31742d().m31762p(c11503k2.m44877f1(c11503k2.m31742d(), capture, new AbstractC8181b0.SelfieImage(absolutePath, AbstractC8181b0.a.MANUAL, enumC12881a, System.currentTimeMillis(), poseInfo.getToken())));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q2 */
    public static final Unit m44826q2(C11503k2 c11503k2, AbstractC8352y0.StartCapture startCapture, C8301q5.Input input) {
        InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
        AbstractC8352y0.StartCapture startCapture2 = interfaceC7687hM31756i instanceof AbstractC8352y0.StartCapture ? (AbstractC8352y0.StartCapture) interfaceC7687hM31756i : null;
        if (startCapture2 == null) {
            return Unit.f28062a;
        }
        c11503k2.m31742d().m31762p(new AbstractC8352y0.CountdownToManualCapture(3, null, startCapture2.getCameraProperties(), startCapture2.mo33180i(), System.currentTimeMillis(), startCapture2.getAutoCaptureSupported(), startCapture.getStartSelfieTimestamp(), C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), startCapture.getCameraFacingMode(), startCapture.getIsFlashEnabled(), startCapture.getIsDimLightConditions(), 2, null));
        c11503k2.selfieEventLogger.m33232d(startCapture2);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r1 */
    public static final Unit m44829r1(C11503k2 c11503k2, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c11503k2.m44880g3(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r2 */
    public static final Unit m44830r2(PoseInfo poseInfo, C11503k2 c11503k2, AbstractC8352y0.StartCapture startCapture, String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        c11503k2.m31742d().m31762p(c11503k2.m44877f1(c11503k2.m31742d(), startCapture, new AbstractC8181b0.SelfieImage(absolutePath, AbstractC8181b0.a.MANUAL, poseInfo.getPose(), System.currentTimeMillis(), poseInfo.getToken())));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s1 */
    public static final Unit m44833s1(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s2 */
    public static final Unit m44834s2(C11503k2 c11503k2, Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c11503k2.m44880g3(it);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t1 */
    public static final Unit m44837t1(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t2 */
    public static final Unit m44838t2(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u1 */
    public static final Unit m44841u1(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u2 */
    public static final Unit m44842u2(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v2 */
    public static final Unit m44845v2(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w1 */
    public static final Unit m44848w1(C11503k2 c11503k2) {
        InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
        AbstractC8352y0.c cVar = interfaceC7687hM31756i instanceof AbstractC8352y0.c ? (AbstractC8352y0.c) interfaceC7687hM31756i : null;
        AbstractC8352y0 nextState = cVar != null ? cVar.getNextState() : null;
        if (nextState != null) {
            c11503k2.m31742d().m31762p(nextState);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x1 */
    public static final Unit m44851x1(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x2 */
    public static final Unit m44852x2(C11503k2 c11503k2, AbstractC8352y0.StartCaptureFaceDetected startCaptureFaceDetected, C8301q5.Input input, C8189c0.c output) {
        Intrinsics.checkNotNullParameter(output, "output");
        if (!(output instanceof C8189c0.c.a)) {
            if (output instanceof C8189c0.c.b) {
                c11503k2.m44880g3(((C8189c0.c.b) output).getError());
            } else {
                if (!(output instanceof C8189c0.c.C14148c)) {
                    throw new C13944l();
                }
                C7686g<AbstractC8352y0> c7686gM31742d = c11503k2.m31742d();
                C8189c0.c.C14148c c14148c = (C8189c0.c.C14148c) output;
                EnumC12883c error = c14148c.getError();
                List<PoseInfo> listMo33180i = startCaptureFaceDetected.mo33180i();
                long startCaptureTimestamp = startCaptureFaceDetected.getStartCaptureTimestamp();
                C11060v cameraProperties = startCaptureFaceDetected.getCameraProperties();
                c7686gM31742d.m31762p(new AbstractC8352y0.StartCapture(false, error, c14148c.getPoseScore(), c14148c.getBrightnessInfo(), listMo33180i, null, startCaptureTimestamp, false, startCaptureFaceDetected.getStartSelfieTimestamp(), cameraProperties, C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), startCaptureFaceDetected.getCameraFacingMode(), startCaptureFaceDetected.getIsFlashEnabled(), c14148c.getIsDimLightConditions(), 161, null));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y1 */
    public static final Unit m44855y1(C11503k2 c11503k2) {
        c11503k2.m44881h3(C8301q5.c.b.f31000a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y2 */
    public static final Unit m44856y2(C11503k2 c11503k2, C8301q5.Input input, Unit it) {
        Parcelable countdownToCapture;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC7687h interfaceC7687hM31756i = c11503k2.m31742d().m31756i();
        AbstractC8352y0.StartCaptureFaceDetected startCaptureFaceDetected = interfaceC7687hM31756i instanceof AbstractC8352y0.StartCaptureFaceDetected ? (AbstractC8352y0.StartCaptureFaceDetected) interfaceC7687hM31756i : null;
        if (startCaptureFaceDetected == null) {
            return Unit.f28062a;
        }
        c11503k2.selfieEventLogger.m33229a(startCaptureFaceDetected);
        boolean z10 = input.getDesignVersion() == EnumC8188c.K0000 && startCaptureFaceDetected.mo33182k() == EnumC12881a.Center;
        C7686g<AbstractC8352y0> c7686gM31742d = c11503k2.m31742d();
        if (z10) {
            List<PoseInfo> listMo33180i = startCaptureFaceDetected.mo33180i();
            List<AbstractC8181b0> listMo33931w = startCaptureFaceDetected.mo33931w();
            long startCaptureTimestamp = startCaptureFaceDetected.getStartCaptureTimestamp();
            C11060v cameraProperties = startCaptureFaceDetected.getCameraProperties();
            countdownToCapture = new AbstractC8352y0.Capture(null, startCaptureFaceDetected.getPoseScore(), startCaptureFaceDetected.getBrightnessInfo(), listMo33931w, listMo33180i, startCaptureTimestamp, startCaptureFaceDetected.getAutoCaptureSupported(), startCaptureFaceDetected.getStartSelfieTimestamp(), cameraProperties, C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), startCaptureFaceDetected.getCameraFacingMode(), startCaptureFaceDetected.getIsFlashEnabled(), null, null, startCaptureFaceDetected.getIsDimLightConditions(), 24577, null);
        } else {
            countdownToCapture = new AbstractC8352y0.CountdownToCapture(3, null, startCaptureFaceDetected.getStartCaptureTimestamp(), startCaptureFaceDetected.getCameraProperties(), startCaptureFaceDetected.getStartSelfieTimestamp(), startCaptureFaceDetected.getPoseScore(), startCaptureFaceDetected.getBrightnessInfo(), startCaptureFaceDetected.mo33180i(), startCaptureFaceDetected.mo33931w(), C11507l2.m44903a(c11503k2.m31742d(), false), input.getPoseConfigs(), startCaptureFaceDetected.getAutoCaptureSupported(), startCaptureFaceDetected.getCameraFacingMode(), startCaptureFaceDetected.getIsFlashEnabled(), startCaptureFaceDetected.getIsDimLightConditions(), 2, null);
        }
        c7686gM31742d.m31762p(countdownToCapture);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z1 */
    public static final Unit m44859z1(C11503k2 c11503k2, C8301q5.Input input) {
        C11507l2.m44906d(c11503k2.applicationContext, c11503k2.m31742d(), input, c11503k2.m44875e1(input));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z2 */
    public static final Unit m44860z2(C11503k2 c11503k2) {
        c11503k2.m44873c1(c11503k2.m31742d(), c11503k2.webRtcManager);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: A1 */
    public final C8301q5.d m44861A1(final C8301q5.Input renderProps, final AbstractC8352y0.CountdownToCapture renderState) {
        if (renderState.mo33183l().getAutoCaptureEnabled()) {
            m31742d().m31760n(this.selfieAnalyzeWorker.mo33215a(this.selfieEventLogger, renderState.mo33185p(), false), new Function1() { // from class: tq.q
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44682B1(this.f42272a, renderState, renderProps, (C8189c0.c) obj);
                }
            });
        }
        m31742d().m31759m("countdown_" + renderState.getCountDown(), new l(renderProps, this, renderState, null));
        EnumC12883c selfieError = renderState.getSelfieError();
        String strM33203b = selfieError != null ? C8182b1.m33203b(selfieError, renderProps.getStrings(), renderState.mo33182k()) : null;
        String selfieHintCenterFace = strM33203b == null ? renderProps.getStrings().getSelfieHintCenterFace() : strM33203b;
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        C8301q5.d.c.b.C14157b c14157b = new C8301q5.d.c.b.C14157b(renderState.getCountDown(), C8301q5.d.c.EnumC14160c.CENTER, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M44772a1 = m44772a1(this, m31742d(), false, 1, null);
        EnumC13875a enumC13875aM44884j3 = m44884j3(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        return C8238i1.m33254g(renderProps, c7686gM31742d, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : selfieHintCenterFace, strM33203b, renderState.getAutoCaptureSupported(), c14157b, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: tq.r
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44686C1(this.f42277a);
            }
        }, new Function0() { // from class: tq.s
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44689D1(this.f42281a);
            }
        }, function1M44772a1, new Function0() { // from class: tq.t
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44693E1(this.f42286a, renderProps);
            }
        }, enumC13875aM44884j3, interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, renderState.getPoseScore(), renderState.getBrightnessInfo(), renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), renderState.getIsDimLightConditions(), (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: C2 */
    public final C8301q5.d m44862C2(C8301q5.Input renderProps, AbstractC8352y0.Submit renderState) {
        final boolean z10 = renderProps.getDesignVersion() == EnumC8188c.K0000;
        if (renderState.getRecoverableSubmitError() == null) {
            m31742d().m31760n(this.submitVerificationWorker.mo41388a(renderProps.getSessionToken(), renderProps.getInquiryId(), renderProps.getFromComponent(), renderProps.getFromStep(), renderProps.getSelfieType(), renderProps.getFieldKeySelfie(), renderState.mo33931w(), renderState.getWebRtcObjectId(), renderState.getCameraProperties(), renderState.getStartSelfieTimestamp(), renderProps.getFileUploadUrl(), this.selfiePoseManager), new Function1() { // from class: tq.l1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44690D2(this.f42236a, z10, (C10354c.d) obj);
                }
            });
        }
        C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
        C9766b customPendingPage = renderProps.getCustomPendingPage();
        if (customPendingPage != null && renderState.getRecoverableSubmitError() == null) {
            return new C8301q5.d.C14161d(C9768d.m39128a(customPendingPage), this.navigationStateManager.m28161b(), renderProps.getStyles(), new Function0() { // from class: tq.m1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11503k2.m44694E2(this.f42241a);
                }
            }, new Function0() { // from class: tq.n1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11503k2.m44697F2(this.f42261a);
                }
            }, renderProps.getStrings().getPendingPageNavBarTitle());
        }
        String processingTitle = renderProps.getStrings().getProcessingTitle();
        C4468c c4468c = this.sdkFilesManager;
        String processingDescription = renderProps.getStrings().getProcessingDescription();
        PendingPageTextPosition pendingPageTextVerticalPosition = renderProps.getPendingPageTextVerticalPosition();
        StepStyles.SelfieStepStyle styles = renderProps.getStyles();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function0 function0 = new Function0() { // from class: tq.p1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44701G2(this.f42271a);
            }
        };
        Function0 function1 = new Function0() { // from class: tq.q1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44705H2(this.f42276a);
            }
        };
        NextStep.Selfie.AssetConfig.RecordPage recordPage = renderProps.getAssetConfig().getRecordPage();
        return new C8301q5.d.g(processingTitle, c4468c, processingDescription, pendingPageTextVerticalPosition, styles, c6663aM28161b, function0, function1, recordPage != null ? recordPage.getLoadingPictograph() : null, renderProps.getStrings().getPendingPageNavBarTitle(), renderProps.getDesignVersion(), C8251j6.m33297w(renderState), renderProps.getStrings().getSelfieHintVerifying(), renderState.getRecoverableSubmitError(), new Function0() { // from class: tq.r1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44709I2(this.f42280a);
            }
        });
    }

    /* JADX INFO: renamed from: F1 */
    public final C8301q5.d m44863F1(final C8301q5.Input renderProps, AbstractC8352y0.CountdownToManualCapture renderState) {
        C8301q5.d.c.EnumC14160c enumC14160c;
        final AbstractC8352y0.CountdownToManualCapture countdownToManualCapture;
        C8301q5.d.c.b c14157b;
        final PoseInfo poseInfoMo33185p = renderState.mo33185p();
        final EnumC12881a pose = poseInfoMo33185p.getPose();
        int i10 = e.f42195a[pose.ordinal()];
        if (i10 == 1) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_LEFT;
        } else if (i10 == 2) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_RIGHT;
        } else if (i10 == 3) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_UP;
        } else if (i10 == 4) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_DOWN;
        } else {
            if (i10 != 5) {
                throw new C13944l();
            }
            enumC14160c = C8301q5.d.c.EnumC14160c.CENTER;
        }
        C8301q5.d.c.EnumC14160c enumC14160c2 = enumC14160c;
        m31742d().m31759m("countdown_to_manual_capture_" + renderState.getCountDown(), new m(null));
        EnumC12883c selfieError = renderState.getSelfieError();
        String strM33203b = selfieError != null ? C8182b1.m33203b(selfieError, renderProps.getStrings(), renderState.mo33182k()) : null;
        String selfieHintCenterFace = strM33203b == null ? renderProps.getStrings().getSelfieHintCenterFace() : strM33203b;
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        if (renderState.getCountDown() == 0) {
            countdownToManualCapture = renderState;
            c14157b = new C8301q5.d.c.b.C14159d(new Function1() { // from class: tq.x1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44700G1(poseInfoMo33185p, pose, this, countdownToManualCapture, (String) obj);
                }
            }, new Function1() { // from class: tq.y1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44704H1(this.f42315a, (Throwable) obj);
                }
            }, true, enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
        } else {
            countdownToManualCapture = renderState;
            c14157b = new C8301q5.d.c.b.C14157b(countdownToManualCapture.getCountDown(), enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        }
        C8301q5.d.c.b bVar = c14157b;
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M44772a1 = m44772a1(this, m31742d(), false, 1, null);
        EnumC13875a enumC13875aM44884j3 = m44884j3(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        return C8238i1.m33254g(renderProps, c7686gM31742d, countdownToManualCapture.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : selfieHintCenterFace, strM33203b, countdownToManualCapture.getAutoCaptureSupported(), bVar, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: tq.a2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44708I1(this.f42101a);
            }
        }, new Function0() { // from class: tq.b2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44712J1(this.f42107a);
            }
        }, function1M44772a1, new Function0() { // from class: tq.c2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44715K1(this.f42113a, renderProps);
            }
        }, enumC13875aM44884j3, interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, countdownToManualCapture.getCameraFacingMode(), countdownToManualCapture.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), countdownToManualCapture.getIsDimLightConditions(), (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: J2 */
    public final C8301q5.d m44864J2(final C8301q5.Input renderProps, final AbstractC8352y0.WaitForCameraFeed renderState) {
        boolean z10 = (renderState.getHasRequestedCameraPermissions() || C5415y1.m24788b(this.applicationContext, EnumC5381n0.Camera)) ? false : true;
        boolean z11 = !renderState.getHasRequestedAudioPermissions() && m44875e1(renderProps) && C12928g.m49501f(this.applicationContext) && renderProps.getVideoCaptureConfig().getRecordAudio() && !C5415y1.m24788b(this.applicationContext, EnumC5381n0.RecordAudio);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        PoseInfo poseInfo = (PoseInfo) CollectionsKt.firstOrNull(renderState.m34028i());
        C8301q5.d dVarM33254g = C8238i1.m33254g(renderProps, c7686gM31742d, poseInfo != null ? poseInfo.getPose() : null, renderProps.getStrings().getCapturePageTitle(), (1006632960 & 16) != 0 ? null : null, null, false, new C8301q5.d.c.b.g(new Function1() { // from class: tq.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44716K2(this.f42229a, renderProps, renderState, jCurrentTimeMillis, (C11060v) obj);
            }
        }, C8301q5.d.c.EnumC14160c.CLEAR, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), m44884j3(renderProps) == EnumC13875a.Upload, renderProps.getVideoCaptureConfig().getMaxRecordingLengthMs(), new Function1() { // from class: tq.w
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44720L2(this.f42299a, (Throwable) obj);
            }
        }), C8251j6.m33269C(renderProps), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: tq.h0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44724M2(this.f42147a);
            }
        }, new Function0() { // from class: tq.s0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44728N2(this.f42282a);
            }
        }, m44772a1(this, m31742d(), false, 1, null), new Function0() { // from class: tq.d1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44732O2(this.f42118a, renderProps);
            }
        }, m44884j3(renderProps), this.webRtcManager, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : z10 || z11, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
        if (z10) {
            C7686g<AbstractC8352y0> c7686gM31742d2 = m31742d();
            C6286i.a aVar = this.permissionRequestWorkerFactory;
            EnumC5381n0 enumC5381n0 = EnumC5381n0.Camera;
            String cameraPermissionsTitle = renderProps.getCameraPermissionsTitle();
            String str = cameraPermissionsTitle == null ? BuildConfig.FLAVOR : cameraPermissionsTitle;
            String cameraPermissionsRationale = renderProps.getCameraPermissionsRationale();
            if (cameraPermissionsRationale == null) {
                cameraPermissionsRationale = this.applicationContext.getString(C6910g.f27237H);
                Intrinsics.checkNotNullExpressionValue(cameraPermissionsRationale, "getString(...)");
            }
            String str2 = cameraPermissionsRationale;
            Context context = this.applicationContext;
            String string = context.getString(C6910g.f27236G, C12928g.m49497b(context));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c7686gM31742d2.m31760n(aVar.mo27187a(new C5382n1.Props(enumC5381n0, false, str, str2, string, renderProps.getCameraPermissionsModalPositiveButton(), renderProps.getCameraPermissionsModalNegativeButton(), null, null, null, renderProps.getStyles(), 898, null)), new Function1() { // from class: tq.o1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44736P2(this.f42265a, renderState, renderProps, (C6286i.b) obj);
                }
            });
            return dVarM33254g;
        }
        if (z11) {
            C7686g<AbstractC8352y0> c7686gM31742d3 = m31742d();
            C6286i.a aVar2 = this.permissionRequestWorkerFactory;
            EnumC5381n0 enumC5381n1 = EnumC5381n0.RecordAudio;
            String microphonePermissionsRationale = renderProps.getMicrophonePermissionsRationale();
            if (microphonePermissionsRationale == null) {
                microphonePermissionsRationale = this.applicationContext.getString(C6910g.f27248S);
                Intrinsics.checkNotNullExpressionValue(microphonePermissionsRationale, "getString(...)");
            }
            String str3 = microphonePermissionsRationale;
            Context context2 = this.applicationContext;
            String string2 = context2.getString(C6910g.f27247R, C12928g.m49497b(context2));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String microphonePermissionsModalPositiveButton = renderProps.getMicrophonePermissionsModalPositiveButton();
            String microphonePermissionsModalNegativeButton = renderProps.getMicrophonePermissionsModalNegativeButton();
            String microphonePermissionsTitle = renderProps.getMicrophonePermissionsTitle();
            c7686gM31742d3.m31760n(aVar2.mo27187a(new C5382n1.Props(enumC5381n1, false, microphonePermissionsTitle == null ? BuildConfig.FLAVOR : microphonePermissionsTitle, str3, string2, microphonePermissionsModalPositiveButton, microphonePermissionsModalNegativeButton, null, null, null, renderProps.getStyles(), 898, null)), new Function1() { // from class: tq.z1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44739Q2(this.f42317a, renderState, renderProps, (C6286i.b) obj);
                }
            });
        }
        return dVarM33254g;
    }

    @NotNull
    /* JADX INFO: renamed from: Q1 */
    public final C8301q5.d m44865Q1(@NotNull final C8301q5.Input renderProps, @NotNull final AbstractC8352y0.FinalizeLocalVideoCapture renderState, @NotNull final C7686g<AbstractC8352y0> workflowContext) {
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        Intrinsics.checkNotNullParameter(workflowContext, "workflowContext");
        workflowContext.m31759m("finalize_delay", new n(renderState, workflowContext, null));
        return C8238i1.m33254g(renderProps, workflowContext, null, null, (1006632960 & 16) != 0 ? null : null, null, false, new C8301q5.d.c.b.C14158c(new Function1() { // from class: tq.b1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44719L1(workflowContext, (File) obj);
            }
        }, new Function0() { // from class: tq.c1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44723M1(workflowContext, renderProps, renderState);
            }
        }, renderState.getIsDelayComplete(), renderState.getIsFinalizeComplete() ? C8301q5.d.c.EnumC14160c.COMPLETE : C8301q5.d.c.EnumC14160c.FINALIZING, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a)), C8251j6.m33269C(renderProps), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: tq.e1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44727N1(this.f42126a, workflowContext);
            }
        }, new Function0() { // from class: tq.f1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44731O1(this.f42135a);
            }
        }, m44869Z0(workflowContext, false), new Function0() { // from class: tq.g1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44735P1(this.f42141a, workflowContext, renderProps);
            }
        }, EnumC13875a.Upload, null, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), false, this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: R1 */
    public final C8301q5.d m44866R1(final C8301q5.Input renderProps, AbstractC8352y0.g renderState) {
        final AbstractC8352y0.g gVar;
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        if (interfaceC7375a != null) {
            gVar = renderState;
            interfaceC7375a.m30845g(renderProps.getFromStep(), new Function1() { // from class: tq.k
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44744S1(this.f42164a, renderProps, gVar, (String) obj);
                }
            });
        } else {
            gVar = renderState;
        }
        return C8238i1.m33254g(renderProps, m31742d(), null, renderProps.getStrings().getCapturePageTitle(), (1006632960 & 16) != 0 ? null : null, null, false, new C8301q5.d.c.b.h(new Function0() { // from class: tq.m
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44748T1();
            }
        }, false, C8301q5.d.c.EnumC14160c.FINALIZING, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a)), C8251j6.m33269C(renderProps), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: tq.n
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44752U1(this.f42257a);
            }
        }, new Function0() { // from class: tq.o
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44756V1(this.f42263a);
            }
        }, m44869Z0(m31742d(), false), new Function0() { // from class: tq.p
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44760W1(this.f42268a, renderProps);
            }
        }, m44884j3(renderProps), this.webRtcManager, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, gVar.getCameraFacingMode(), false, this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: R2 */
    public final C8301q5.d m44867R2(final C8301q5.Input renderProps, final AbstractC8352y0.WaitForWebRtcSetup renderState) {
        m31742d().m31760n(this.webRtcWorkerFactory.m29023a(renderProps.getVideoCaptureConfig().getWebRtcJwt()), new Function1() { // from class: tq.u
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44745S2(renderState, this, renderProps, (C6917b.b) obj);
            }
        });
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        C8301q5.d.c.b.i iVar = new C8301q5.d.c.b.i(C8301q5.d.c.EnumC14160c.CLEAR, renderProps.getVideoCaptureConfig().getMaxRecordingLengthMs(), !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M44772a1 = m44772a1(this, m31742d(), false, 1, null);
        EnumC13875a enumC13875aM44884j3 = m44884j3(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        return C8238i1.m33254g(renderProps, c7686gM31742d, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : null, null, false, iVar, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: tq.v
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44764X2(this.f42296a);
            }
        }, new Function0() { // from class: tq.x
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44768Y2(this.f42304a);
            }
        }, function1M44772a1, new Function0() { // from class: tq.y
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44770Z2(this.f42312a, renderProps);
            }
        }, enumC13875aM44884j3, interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: X1 */
    public final C8301q5.d m44868X1(final C8301q5.Input renderProps, final AbstractC8352y0.RestartCamera renderState) {
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        if (interfaceC7375a != null) {
            interfaceC7375a.m30843e();
        }
        return new C8301q5.d.e(new Function0() { // from class: tq.i2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44767Y1(this.f42155a, renderProps, renderState);
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: Z0 */
    public final Function1<Throwable, Unit> m44869Z0(@NotNull final C7686g<AbstractC8352y0> c7686g, final boolean z10) {
        Intrinsics.checkNotNullParameter(c7686g, "<this>");
        return new Function1() { // from class: tq.d2
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44766Y0(c7686g, this, z10, (Throwable) obj);
            }
        };
    }

    /* JADX INFO: renamed from: Z1 */
    public final C8301q5.d m44870Z1(final C8301q5.Input renderProps, final AbstractC8352y0.j renderState) {
        String selfieCheckPageTitle = renderProps.getStrings().getSelfieCheckPageTitle();
        if (selfieCheckPageTitle == null) {
            selfieCheckPageTitle = this.applicationContext.getString(C6910g.f27246Q);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageTitle, "getString(...)");
        }
        String selfieCheckPageDescription = renderProps.getStrings().getSelfieCheckPageDescription();
        if (selfieCheckPageDescription == null) {
            selfieCheckPageDescription = this.applicationContext.getString(C6910g.f27238I);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageDescription, "getString(...)");
        }
        String selfieCheckPageLabelFront = renderProps.getStrings().getSelfieCheckPageLabelFront();
        if (selfieCheckPageLabelFront == null) {
            selfieCheckPageLabelFront = this.applicationContext.getString(C6910g.f27242M);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelFront, "getString(...)");
        }
        String selfieCheckPageLabelLeft = renderProps.getStrings().getSelfieCheckPageLabelLeft();
        if (selfieCheckPageLabelLeft == null) {
            selfieCheckPageLabelLeft = this.applicationContext.getString(C6910g.f27243N);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelLeft, "getString(...)");
        }
        String selfieCheckPageLabelRight = renderProps.getStrings().getSelfieCheckPageLabelRight();
        if (selfieCheckPageLabelRight == null) {
            selfieCheckPageLabelRight = this.applicationContext.getString(C6910g.f27244O);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelRight, "getString(...)");
        }
        String selfieCheckPageLabelUp = renderProps.getStrings().getSelfieCheckPageLabelUp();
        if (selfieCheckPageLabelUp == null) {
            selfieCheckPageLabelUp = this.applicationContext.getString(C6910g.f27245P);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelUp, "getString(...)");
        }
        String selfieCheckPageLabelDown = renderProps.getStrings().getSelfieCheckPageLabelDown();
        if (selfieCheckPageLabelDown == null) {
            selfieCheckPageLabelDown = this.applicationContext.getString(C6910g.f27241L);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageLabelDown, "getString(...)");
        }
        String selfieCheckPageBtnSubmit = renderProps.getStrings().getSelfieCheckPageBtnSubmit();
        if (selfieCheckPageBtnSubmit == null) {
            selfieCheckPageBtnSubmit = this.applicationContext.getString(C6910g.f27240K);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageBtnSubmit, "getString(...)");
        }
        String selfieCheckPageBtnRetake = renderProps.getStrings().getSelfieCheckPageBtnRetake();
        if (selfieCheckPageBtnRetake == null) {
            selfieCheckPageBtnRetake = this.applicationContext.getString(C6910g.f27239J);
            Intrinsics.checkNotNullExpressionValue(selfieCheckPageBtnRetake, "getString(...)");
        }
        return new C8301q5.d.f(new C8301q5.d.f.Strings(selfieCheckPageTitle, selfieCheckPageDescription, selfieCheckPageLabelFront, selfieCheckPageLabelLeft, selfieCheckPageLabelRight, selfieCheckPageLabelUp, selfieCheckPageLabelDown, selfieCheckPageBtnSubmit, selfieCheckPageBtnRetake), renderState.m33987y(), renderProps.getStyles(), this.navigationStateManager.m28161b(), new Function0() { // from class: tq.j2
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44773a2(this.f42162a, renderState);
            }
        }, new Function0() { // from class: tq.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44775b2(this.f42102a, renderProps, renderState);
            }
        }, new Function0() { // from class: tq.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44778c2(this.f42108a);
            }
        }, new Function0() { // from class: tq.d
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44781d2(this.f42115a);
            }
        }, renderProps.getStrings().getCheckPageNavBarTitle());
    }

    /* JADX INFO: renamed from: a3 */
    public final C8301q5.d m44871a3(final C8301q5.Input renderProps, final AbstractC8352y0.r renderState) {
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        C8301q5.d.c.b.h hVar = new C8301q5.d.c.b.h(new Function0() { // from class: tq.g0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44776b3(this.f42139a, renderState);
            }
        }, false, C8301q5.d.c.EnumC14160c.COMPLETE, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M44772a1 = m44772a1(this, m31742d(), false, 1, null);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        return C8238i1.m33254g(renderProps, c7686gM31742d, null, capturePageTitle, (1006632960 & 16) != 0 ? null : null, null, false, hVar, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: tq.i0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44779c3(this.f42153a);
            }
        }, new Function0() { // from class: tq.j0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44782d3(this.f42160a);
            }
        }, function1M44772a1, new Function0() { // from class: tq.k0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44784e3(this.f42167a, renderProps);
            }
        }, m44884j3(renderProps), interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), false, this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    @NotNull
    /* JADX INFO: renamed from: b1 */
    public final AbstractC8352y0 m44872b1(@NotNull C8301q5.Input props) {
        Intrinsics.checkNotNullParameter(props, "props");
        return props.getSkipPromptPage() ? new AbstractC8352y0.WaitForCameraFeed(false, false, null, props.m33662z(), props.getPoseConfigs(), false, C11060v.b.User, false, 163, null) : new AbstractC8352y0.ShowInstructions(null, null, null, 6, null);
    }

    /* JADX INFO: renamed from: c1 */
    public final void m44873c1(@NotNull C7686g<AbstractC8352y0> c7686g, @Nullable InterfaceC7375a interfaceC7375a) {
        Intrinsics.checkNotNullParameter(c7686g, "<this>");
        AbstractC8352y0 abstractC8352y0 = (AbstractC8352y0) c7686g.m31756i();
        AbstractC8352y0 backState = abstractC8352y0 != null ? abstractC8352y0.getBackState() : null;
        if (interfaceC7375a != null) {
            interfaceC7375a.m30843e();
        }
        if (backState != null) {
            backState.m33932x(true);
            c7686g.m31762p(backState);
        } else if (m31740b().getValue().getBackStepEnabled()) {
            m31743e(C8301q5.c.a.f30999a);
        } else {
            m31743e(C8301q5.c.b.f31000a);
        }
    }

    /* JADX INFO: renamed from: d1 */
    public final void m44874d1(@NotNull C8301q5.Input renderProps, @NotNull AbstractC8352y0 renderState) {
        C8301q5.d dVarM44879g1;
        Intrinsics.checkNotNullParameter(renderProps, "renderProps");
        Intrinsics.checkNotNullParameter(renderState, "renderState");
        InterfaceC3895j interfaceC3895jM44908f = C11507l2.m44908f(renderState);
        if (!C8251j6.m33274H(renderState)) {
            m31742d().m31759m("close_camera", new f(null));
        }
        if (!m44885k3(renderProps)) {
            m31742d().m31759m("output_webrtc_error", new g(null));
        }
        boolean z10 = renderState instanceof AbstractC8352y0.Submit;
        C6664b.m28160d(this.navigationStateManager, renderProps.getBackStepEnabled(), renderProps.getCancelButtonEnabled(), !z10, false, 8, null);
        this.selfieEventLogger.m33233e(renderProps.getFromStep(), interfaceC3895jM44908f);
        if (renderState instanceof AbstractC8352y0.ShowInstructions) {
            dVarM44879g1 = m44876e2(renderProps, (AbstractC8352y0.ShowInstructions) renderState);
        } else if (renderState instanceof AbstractC8352y0.WaitForWebRtcSetup) {
            dVarM44879g1 = m44867R2(renderProps, (AbstractC8352y0.WaitForWebRtcSetup) renderState);
        } else if (renderState instanceof AbstractC8352y0.WaitForCameraFeed) {
            dVarM44879g1 = m44864J2(renderProps, (AbstractC8352y0.WaitForCameraFeed) renderState);
        } else if (renderState instanceof AbstractC8352y0.RestartCamera) {
            dVarM44879g1 = m44868X1(renderProps, (AbstractC8352y0.RestartCamera) renderState);
        } else if (renderState instanceof AbstractC8352y0.ShowPoseHint) {
            dVarM44879g1 = m44883j2(renderProps, (AbstractC8352y0.ShowPoseHint) renderState);
        } else if (renderState instanceof AbstractC8352y0.StartCapture) {
            dVarM44879g1 = m44887o2(renderProps, (AbstractC8352y0.StartCapture) renderState);
        } else if (renderState instanceof AbstractC8352y0.StartCaptureFaceDetected) {
            dVarM44879g1 = m44889w2(renderProps, (AbstractC8352y0.StartCaptureFaceDetected) renderState);
        } else if (renderState instanceof AbstractC8352y0.CountdownToCapture) {
            dVarM44879g1 = m44861A1(renderProps, (AbstractC8352y0.CountdownToCapture) renderState);
        } else if (renderState instanceof AbstractC8352y0.CountdownToManualCapture) {
            dVarM44879g1 = m44863F1(renderProps, (AbstractC8352y0.CountdownToManualCapture) renderState);
        } else if (renderState instanceof AbstractC8352y0.Capture) {
            dVarM44879g1 = m44886o1(renderProps, (AbstractC8352y0.Capture) renderState);
        } else if (renderState instanceof AbstractC8352y0.c) {
            dVarM44879g1 = m44888v1(renderProps, (AbstractC8352y0.c) renderState);
        } else if (renderState instanceof AbstractC8352y0.FinalizeLocalVideoCapture) {
            dVarM44879g1 = m44865Q1(renderProps, (AbstractC8352y0.FinalizeLocalVideoCapture) renderState, m31742d());
        } else if (renderState instanceof AbstractC8352y0.g) {
            dVarM44879g1 = m44866R1(renderProps, (AbstractC8352y0.g) renderState);
        } else if (renderState instanceof AbstractC8352y0.r) {
            dVarM44879g1 = m44871a3(renderProps, (AbstractC8352y0.r) renderState);
        } else if (renderState instanceof AbstractC8352y0.j) {
            dVarM44879g1 = m44870Z1(renderProps, (AbstractC8352y0.j) renderState);
        } else if (z10) {
            dVarM44879g1 = m44862C2(renderProps, (AbstractC8352y0.Submit) renderState);
        } else {
            if (!(renderState instanceof AbstractC8352y0.AcquireNextPose)) {
                throw new C13944l();
            }
            dVarM44879g1 = m44879g1(renderProps, (AbstractC8352y0.AcquireNextPose) renderState);
        }
        m31741c().setValue(dVarM44879g1);
    }

    /* JADX INFO: renamed from: e1 */
    public final boolean m44875e1(C8301q5.Input renderProps) {
        VideoCaptureConfig videoCaptureConfig = renderProps.getVideoCaptureConfig();
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        Boolean boolValueOf = interfaceC7375a != null ? Boolean.valueOf(interfaceC7375a.m30842d()) : null;
        InterfaceC7375a interfaceC7375a2 = this.webRtcManager;
        Object objM17606i = videoCaptureConfig.m17606i(boolValueOf, interfaceC7375a2 != null ? Boolean.valueOf(interfaceC7375a2.m30846h()) : null, this.applicationContext);
        if (C13946n.m52694e(objM17606i) == null) {
            return ((Boolean) objM17606i).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: e2 */
    public final C8301q5.d.b m44876e2(final C8301q5.Input renderProps, final AbstractC8352y0.ShowInstructions renderState) {
        RemoteImage selfiePictograph = null;
        if (renderState.getErrorMessage() != null) {
            m31742d().m31759m("toast_message_timeout", new o(null));
        }
        String title = renderProps.getStrings().getTitle();
        String prompt = renderProps.getStrings().getPrompt();
        String disclosure = renderProps.getStrings().getDisclosure();
        String startButton = renderProps.getStrings().getStartButton();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        InterfaceC8359z0 selfieType = renderProps.getSelfieType();
        if (Intrinsics.m30301c(selfieType, InterfaceC8359z0.a.f31625a)) {
            NextStep.Selfie.AssetConfig.PromptPage promptPage = renderProps.getAssetConfig().getPromptPage();
            if (promptPage != null) {
                selfiePictograph = promptPage.getSelfieCenterPictograph();
            }
        } else {
            if (!Intrinsics.m30301c(selfieType, InterfaceC8359z0.c.f31627a) && !Intrinsics.m30301c(selfieType, InterfaceC8359z0.b.f31626a)) {
                throw new C13944l();
            }
            NextStep.Selfie.AssetConfig.PromptPage promptPage2 = renderProps.getAssetConfig().getPromptPage();
            if (promptPage2 != null) {
                selfiePictograph = promptPage2.getSelfiePictograph();
            }
        }
        return new C8301q5.d.b(title, prompt, disclosure, startButton, renderProps.getStyles(), selfiePictograph, c6663aM28161b, renderProps.getSelfieType(), renderProps.m33662z(), renderProps.getStrings().getPromptPageNavBarTitle(), renderState.getErrorMessage(), new Function0() { // from class: tq.h1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44793h2(this.f42148a, renderProps, renderState);
            }
        }, new Function0() { // from class: tq.i1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44797i2(this.f42154a);
            }
        }, new Function0() { // from class: tq.j1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44786f2(this.f42161a);
            }
        }, new Function0() { // from class: tq.k1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44789g2(this.f42169a, renderState);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:34:0x0124  */
    /* JADX WARN: Code duplicated, block: B:35:0x015b  */
    /* JADX WARN: Code duplicated, block: B:37:0x016d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0181  */
    /* JADX WARN: Code duplicated, block: B:40:0x0184  */
    /* JADX WARN: Code duplicated, block: B:42:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:44:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x01d1  */
    /* JADX INFO: renamed from: f1 */
    public final <T extends AbstractC8352y0 & InterfaceC8172a> AbstractC8352y0 m44877f1(C7686g<AbstractC8352y0> c7686g, T t8, AbstractC8181b0 abstractC8181b0) {
        AbstractC8352y0 abstractC8352y0M44907e;
        long j10;
        if (abstractC8181b0 != null) {
            this.selfieEventLogger.m33234f(t8, abstractC8181b0);
        }
        String fileUploadUrl = m31740b().getValue().getFileUploadUrl();
        if (fileUploadUrl != null && (abstractC8181b0 instanceof AbstractC8181b0.SelfieImage)) {
            this.directFileUploader.m40306j(((AbstractC8181b0.SelfieImage) abstractC8181b0).getAbsoluteFilePath(), fileUploadUrl);
        }
        List<AbstractC8181b0> listX0 = abstractC8181b0 != null ? CollectionsKt.m30053x0(t8.mo33931w(), abstractC8181b0) : t8.mo33931w();
        List<PoseInfo> listY = abstractC8181b0 != null ? CollectionsKt.m30028Y(t8.mo33180i(), 1) : t8.mo33180i();
        if (m31740b().getValue().getUsePerPoseReveal()) {
            this.selfiePoseManager.m42483n(listX0.size() + 1);
        }
        if (m31740b().getValue().getUsePerPoseReveal() && abstractC8181b0 != null) {
            T t10 = t8;
            if (!((PoseInfo) CollectionsKt.m30033d0(t10.mo33180i())).getIsLast()) {
                T t11 = t8;
                abstractC8352y0M44907e = new AbstractC8352y0.AcquireNextPose(t10.getCameraProperties(), t10.getStartSelfieTimestamp(), listX0, t8.getBackState(), t8.getCameraFacingMode(), t11.getIsFlashEnabled(), listY, t11.getPoseConfigs(), t11.getAutoCaptureSupported());
            } else if (listY.isEmpty()) {
                if (m44884j3(m31740b().getValue()) == EnumC13875a.Upload) {
                    if (m31740b().getValue().getDesignVersion() == EnumC8188c.K0000) {
                        j10 = 0;
                    } else {
                        j10 = 3000;
                    }
                    T t12 = t8;
                    abstractC8352y0M44907e = new AbstractC8352y0.FinalizeLocalVideoCapture(listX0, j10, false, false, t12.getCameraProperties(), t12.getStartSelfieTimestamp(), t8.getBackState(), t8.getCameraFacingMode(), 12, null);
                } else if (m44884j3(m31740b().getValue()) == EnumC13875a.Stream) {
                    T t13 = t8;
                    abstractC8352y0M44907e = new AbstractC8352y0.g(listX0, t13.getCameraProperties(), t13.getStartSelfieTimestamp(), t8.getBackState(), t8.getCameraFacingMode());
                } else {
                    T t14 = t8;
                    abstractC8352y0M44907e = C11507l2.m44907e(c7686g, m31740b().getValue().getPoseConfigs(), listX0, null, t14.getCameraProperties(), t14.getStartSelfieTimestamp(), t8.getBackState());
                }
            } else if (((PoseInfo) CollectionsKt.m30033d0(listY)).getPose() == EnumC12881a.Center) {
                T t15 = t8;
                abstractC8352y0M44907e = new AbstractC8352y0.StartCapture(false, null, 0.0f, null, listY, listX0, System.currentTimeMillis(), false, t15.getStartSelfieTimestamp(), t15.getCameraProperties(), t8.getBackState(), m31740b().getValue().getPoseConfigs(), t8.getCameraFacingMode(), t8.getIsFlashEnabled(), false, 131, null);
            } else {
                T t16 = t8;
                abstractC8352y0M44907e = new AbstractC8352y0.ShowPoseHint(listX0, listY, t16.getAutoCaptureSupported(), t16.getCameraProperties(), t16.getStartSelfieTimestamp(), t8.getBackState(), m31740b().getValue().getPoseConfigs(), t8.getCameraFacingMode(), t8.getIsFlashEnabled());
            }
        } else if (listY.isEmpty()) {
            if (((PoseInfo) CollectionsKt.m30033d0(listY)).getPose() == EnumC12881a.Center) {
                T t17 = t8;
                abstractC8352y0M44907e = new AbstractC8352y0.StartCapture(false, null, 0.0f, null, listY, listX0, System.currentTimeMillis(), false, t17.getStartSelfieTimestamp(), t17.getCameraProperties(), t8.getBackState(), m31740b().getValue().getPoseConfigs(), t8.getCameraFacingMode(), t8.getIsFlashEnabled(), false, 131, null);
            } else {
                T t18 = t8;
                abstractC8352y0M44907e = new AbstractC8352y0.ShowPoseHint(listX0, listY, t18.getAutoCaptureSupported(), t18.getCameraProperties(), t18.getStartSelfieTimestamp(), t8.getBackState(), m31740b().getValue().getPoseConfigs(), t8.getCameraFacingMode(), t8.getIsFlashEnabled());
            }
        } else if (m44884j3(m31740b().getValue()) == EnumC13875a.Upload) {
            if (m31740b().getValue().getDesignVersion() == EnumC8188c.K0000) {
                j10 = 0;
            } else {
                j10 = 3000;
            }
            T t19 = t8;
            abstractC8352y0M44907e = new AbstractC8352y0.FinalizeLocalVideoCapture(listX0, j10, false, false, t19.getCameraProperties(), t19.getStartSelfieTimestamp(), t8.getBackState(), t8.getCameraFacingMode(), 12, null);
        } else if (m44884j3(m31740b().getValue()) == EnumC13875a.Stream) {
            T t110 = t8;
            abstractC8352y0M44907e = new AbstractC8352y0.g(listX0, t110.getCameraProperties(), t110.getStartSelfieTimestamp(), t8.getBackState(), t8.getCameraFacingMode());
        } else {
            T t111 = t8;
            abstractC8352y0M44907e = C11507l2.m44907e(c7686g, m31740b().getValue().getPoseConfigs(), listX0, null, t111.getCameraProperties(), t111.getStartSelfieTimestamp(), t8.getBackState());
        }
        AbstractC8352y0 abstractC8352y0 = abstractC8352y0M44907e;
        return abstractC8181b0 == null ? abstractC8352y0 : new AbstractC8352y0.c(abstractC8352y0, t8.mo33182k(), t8.getBackState(), t8.getCameraFacingMode(), t8.getIsFlashEnabled());
    }

    /* JADX INFO: renamed from: f3 */
    public final void m44878f3() {
        C7279y c7279y = new C7279y();
        c7279y.f28176a = true;
        m31742d().m31759m("check_if_manual_capture_enabled", new p(c7279y, this, null));
    }

    /* JADX INFO: renamed from: g1 */
    public final C8301q5.d m44879g1(final C8301q5.Input renderProps, AbstractC8352y0.AcquireNextPose renderState) {
        int size = renderState.mo33931w().size();
        m31742d().m31759m("fetch_pose_" + size, new h(size, null));
        return new C8301q5.d.a(renderProps.getStrings().getCapturePageTitle(), null, null, null, renderProps.getStrings().getCaptureSuccess(), renderProps.getStrings().getDisclaimer(), null, renderProps.getStrings().getSelfieHintAutoCaptureTimeout(), renderProps.getStrings().getSelfieHintVerifying(), false, new C8301q5.d.a.AbstractC14154a.C14155a(C8301q5.d.a.b.CLEAR, renderProps.getSessionToken(), renderProps.getInquiryId(), renderProps.getFromStep(), new Function2() { // from class: tq.z
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C11503k2.m44792h1((EnumC12881a) obj, ((Boolean) obj2).booleanValue());
            }
        }, new Function1() { // from class: tq.a0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44796i1(this.f42098a, (Throwable) obj);
            }
        }), renderProps.getStyles(), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: tq.b0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44800j1(this.f42105a);
            }
        }, new Function0() { // from class: tq.c0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44803k1(this.f42109a);
            }
        }, m44772a1(this, m31742d(), false, 1, null), new Function0() { // from class: tq.d0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44807l1(this.f42116a, renderProps);
            }
        }, m44884j3(renderProps), this.webRtcManager, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, new Function1() { // from class: tq.e0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44811m1(this.f42125a, (C11060v.b) obj);
            }
        }, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), false, false, new Function1() { // from class: tq.f0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44815n1(((Boolean) obj).booleanValue());
            }
        }, null, false, false, false, renderProps.getDesignVersion(), renderProps.getFlowWatermarkText(), null, 0, 64, null);
    }

    /* JADX INFO: renamed from: g3 */
    public final void m44880g3(Throwable error) {
        String message;
        String message2 = error.getMessage();
        if (message2 != null && StringsKt.m30482a0(message2, "ENOSPC", false, 2, null)) {
            m44881h3(new C8301q5.c.Error(new InternalErrorInfo.NoDiskSpaceErrorInfo(null, 1, null)));
            return;
        }
        if (!(error instanceof C5515h1)) {
            if (error instanceof InternalErrorException) {
                m44881h3(new C8301q5.c.Error(((InternalErrorException) error).getErrorInfo()));
                return;
            }
            m44881h3(new C8301q5.c.Error(new InternalErrorInfo.UnknownErrorInfo("Unknown error. Type: " + error.getClass().getCanonicalName())));
            return;
        }
        Throwable cause = error.getCause();
        if (cause != null && (message = cause.getMessage()) != null && StringsKt.m30482a0(message, "ENOSPC", false, 2, null)) {
            m44881h3(new C8301q5.c.Error(new InternalErrorInfo.NoDiskSpaceErrorInfo(null, 1, null)));
            return;
        }
        m44881h3(new C8301q5.c.Error(new InternalErrorInfo.UnknownErrorInfo("Unknown error. Type: " + error.getClass().getCanonicalName())));
    }

    /* JADX INFO: renamed from: h3 */
    public final void m44881h3(C8301q5.c output) {
        InterfaceC7375a interfaceC7375a;
        if (((output instanceof C8301q5.c.d) || (output instanceof C8301q5.c.a) || (output instanceof C8301q5.c.Error) || (output instanceof C8301q5.c.b)) && (interfaceC7375a = this.webRtcManager) != null) {
            interfaceC7375a.m30843e();
        }
        m31743e(output);
    }

    /* JADX INFO: renamed from: i3 */
    public final void m44882i3() {
        m31743e(new C8301q5.c.Error(new InternalErrorInfo.WebRtcIntegrationErrorInfo("WebRTC is listed as the preferred or only capture method, but it has not been configured for this project.")));
    }

    /* JADX INFO: renamed from: j2 */
    public final C8301q5.d m44883j2(final C8301q5.Input renderProps, final AbstractC8352y0.ShowPoseHint renderState) {
        EnumC8229h0 enumC8229h0;
        String selfieHintLookLeft;
        C8301q5.d.c.EnumC14160c enumC14160c;
        int i10 = e.f42195a[renderState.mo33182k().ordinal()];
        if (i10 == 1) {
            enumC8229h0 = EnumC8229h0.Left;
        } else if (i10 == 2) {
            enumC8229h0 = EnumC8229h0.Right;
        } else if (i10 == 3) {
            enumC8229h0 = EnumC8229h0.Up;
        } else {
            if (i10 != 4) {
                if (i10 != 5) {
                    throw new C13944l();
                }
                throw new IllegalStateException("Pose hint cannot be shown for center pose");
            }
            enumC8229h0 = EnumC8229h0.Down;
        }
        int[] iArr = e.f42196b;
        int i11 = iArr[enumC8229h0.ordinal()];
        if (i11 == 1) {
            selfieHintLookLeft = renderProps.getStrings().getSelfieHintLookLeft();
        } else if (i11 == 2) {
            selfieHintLookLeft = renderProps.getStrings().getSelfieHintLookRight();
        } else if (i11 == 3) {
            selfieHintLookLeft = renderProps.getStrings().getSelfieHintPoseNotCentered();
        } else if (i11 == 4) {
            selfieHintLookLeft = renderProps.getStrings().getSelfieHintLookUp();
        } else {
            if (i11 != 5) {
                throw new C13944l();
            }
            selfieHintLookLeft = renderProps.getStrings().getSelfieHintLookDown();
        }
        EnumC8229h0 enumC8229h1 = enumC8229h0;
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        int i12 = iArr[enumC8229h1.ordinal()];
        if (i12 == 1) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_LEFT_HINT;
        } else if (i12 == 2) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_RIGHT_HINT;
        } else if (i12 == 3) {
            enumC14160c = C8301q5.d.c.EnumC14160c.CENTER;
        } else if (i12 == 4) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_UP_HINT;
        } else {
            if (i12 != 5) {
                throw new C13944l();
            }
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_DOWN_HINT;
        }
        C8301q5.d.c.b.f fVar = new C8301q5.d.c.b.f(new Function0() { // from class: tq.x0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44804k2(this.f42305a, renderState, renderProps);
            }
        }, enumC14160c, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M44772a1 = m44772a1(this, m31742d(), false, 1, null);
        EnumC13875a enumC13875aM44884j3 = m44884j3(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        String str = selfieHintLookLeft;
        C8301q5.d.c.AssetOverrides assetOverridesM33269C = C8251j6.m33269C(renderProps);
        boolean recordAudio = renderProps.getVideoCaptureConfig().getRecordAudio();
        C11008a0.a aVar = this.cameraXControllerFactory;
        C11801c.a aVar2 = this.camera2ControllerFactory;
        return C8238i1.m33254g(renderProps, c7686gM31742d, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : str, null, renderState.getAutoCaptureSupported(), fVar, assetOverridesM33269C, requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: tq.y0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44808l2(this.f42314a);
            }
        }, new Function0() { // from class: tq.z0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44812m2(this.f42316a);
            }
        }, function1M44772a1, new Function0() { // from class: tq.a1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44816n2(this.f42099a, renderProps);
            }
        }, enumC13875aM44884j3, interfaceC7375a, recordAudio, aVar, aVar2, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: j3 */
    public final EnumC13875a m44884j3(C8301q5.Input renderProps) {
        VideoCaptureConfig videoCaptureConfig = renderProps.getVideoCaptureConfig();
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        Boolean boolValueOf = interfaceC7375a != null ? Boolean.valueOf(interfaceC7375a.m30842d()) : null;
        InterfaceC7375a interfaceC7375a2 = this.webRtcManager;
        Object objM17608k = videoCaptureConfig.m17608k(boolValueOf, interfaceC7375a2 != null ? Boolean.valueOf(interfaceC7375a2.m30846h()) : null, this.applicationContext);
        return C13946n.m52694e(objM17608k) == null ? (EnumC13875a) objM17608k : EnumC13875a.None;
    }

    /* JADX INFO: renamed from: k3 */
    public final boolean m44885k3(C8301q5.Input renderProps) {
        VideoCaptureConfig videoCaptureConfig = renderProps.getVideoCaptureConfig();
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        Boolean boolValueOf = interfaceC7375a != null ? Boolean.valueOf(interfaceC7375a.m30842d()) : null;
        InterfaceC7375a interfaceC7375a2 = this.webRtcManager;
        Object objM17606i = videoCaptureConfig.m17606i(boolValueOf, interfaceC7375a2 != null ? Boolean.valueOf(interfaceC7375a2.m30846h()) : null, this.applicationContext);
        if (C13946n.m52694e(objM17606i) != null) {
            return false;
        }
        ((Boolean) objM17606i).getClass();
        return true;
    }

    /* JADX INFO: renamed from: o1 */
    public final C8301q5.d m44886o1(final C8301q5.Input renderProps, final AbstractC8352y0.Capture renderState) {
        AbstractC8352y0.h flashState;
        String selfieHintCenterFace;
        C8301q5.d.c.EnumC14160c enumC14160c;
        C8301q5.d.c.b aVar;
        if (renderState.getCaptureDeadlineEpochMs() != null) {
            m31742d().m31759m("per_pose_capture_timeout_" + renderState.getCaptureDeadlineEpochMs(), new i(renderState, this, renderProps, null));
        }
        final PoseInfo poseInfoMo33185p = renderState.mo33185p();
        final EnumC12881a pose = poseInfoMo33185p.getPose();
        if (renderState.getIsFlashEnabled()) {
            flashState = renderState.getFlashState() == AbstractC8352y0.h.Disabled ? AbstractC8352y0.h.Enabled : renderState.getFlashState();
        } else {
            flashState = AbstractC8352y0.h.Disabled;
        }
        if (renderState.mo33183l().getAutoCaptureEnabled()) {
            m31742d().m31760n(this.selfieAnalyzeWorker.mo33215a(this.selfieEventLogger, renderState.mo33185p(), flashState == AbstractC8352y0.h.Disabled || flashState == AbstractC8352y0.h.ReadyToCapture), new Function1() { // from class: tq.e
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44821p1(this.f42123a, renderState, (C8189c0.c) obj);
                }
            });
        }
        EnumC12883c selfieError = renderState.getSelfieError();
        String strM33203b = selfieError != null ? C8182b1.m33203b(selfieError, renderProps.getStrings(), renderState.mo33182k()) : null;
        if (pose == EnumC12881a.Left) {
            selfieHintCenterFace = renderProps.getStrings().getSelfieHintLookLeft();
        } else if (pose == EnumC12881a.Right) {
            selfieHintCenterFace = renderProps.getStrings().getSelfieHintLookRight();
        } else if (renderState.getSelfieError() != null) {
            selfieHintCenterFace = strM33203b;
        } else {
            selfieHintCenterFace = pose == EnumC12881a.Center ? renderProps.getStrings().getSelfieHintCenterFace() : null;
        }
        int i10 = e.f42195a[pose.ordinal()];
        if (i10 == 1) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_LEFT;
        } else if (i10 == 2) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_RIGHT;
        } else if (i10 == 3) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_UP;
        } else if (i10 == 4) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_DOWN;
        } else {
            if (i10 != 5) {
                throw new C13944l();
            }
            enumC14160c = C8301q5.d.c.EnumC14160c.CENTER;
        }
        C8301q5.d.c.EnumC14160c enumC14160c2 = enumC14160c;
        if (!renderState.mo33190o() || flashState == AbstractC8352y0.h.FlashOn || flashState == AbstractC8352y0.h.ReadyToCapture) {
            aVar = new C8301q5.d.c.b.a(enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
        } else {
            aVar = new C8301q5.d.c.b.C14159d(new Function1() { // from class: tq.f
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44825q1(poseInfoMo33185p, pose, this, renderState, (String) obj);
                }
            }, new Function1() { // from class: tq.g
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44829r1(this.f42138a, (Throwable) obj);
                }
            }, false, enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false, 4, null);
        }
        if (!renderState.mo33190o()) {
            m44878f3();
        }
        AbstractC8352y0.h hVar = AbstractC8352y0.h.FlashOn;
        if (flashState == hVar) {
            m31742d().m31759m("wait_to_capture_with_flash_on", new j(null));
        }
        AbstractC8352y0.h hVar2 = AbstractC8352y0.h.ReadyToCapture;
        if (flashState == hVar2) {
            m31742d().m31759m("turn_off_flash", new k(null));
        }
        EnumC13875a enumC13875aM44884j3 = m44884j3(renderProps);
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        String str = selfieHintCenterFace;
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M44772a1 = m44772a1(this, m31742d(), false, 1, null);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        C8301q5.d.c.AssetOverrides assetOverridesM33269C = C8251j6.m33269C(renderProps);
        boolean recordAudio = renderProps.getVideoCaptureConfig().getRecordAudio();
        C11008a0.a aVar2 = this.cameraXControllerFactory;
        C11801c.a aVar3 = this.camera2ControllerFactory;
        return C8238i1.m33254g(renderProps, c7686gM31742d, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : str, strM33203b, renderState.getAutoCaptureSupported(), aVar, assetOverridesM33269C, requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: tq.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44833s1(this.f42146a);
            }
        }, new Function0() { // from class: tq.i
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44837t1(this.f42152a);
            }
        }, function1M44772a1, new Function0() { // from class: tq.j
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44841u1(this.f42158a, renderProps);
            }
        }, enumC13875aM44884j3, interfaceC7375a, recordAudio, aVar2, aVar3, renderState.getPoseScore(), renderState.getBrightnessInfo(), renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), renderState.getIsDimLightConditions(), (1006632960 & 67108864) != 0 ? false : renderState.getFlashState() == hVar || renderState.getFlashState() == hVar2, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : m44884j3(renderProps) == EnumC13875a.Upload, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: o2 */
    public final C8301q5.d m44887o2(final C8301q5.Input renderProps, final AbstractC8352y0.StartCapture renderState) {
        C8301q5.d.c.EnumC14160c enumC14160c;
        Object obj;
        C8301q5.d.c.b aVar;
        if (renderState.mo33183l().getAutoCaptureEnabled()) {
            m31742d().m31760n(this.selfieAnalyzeWorker.mo33215a(this.selfieEventLogger, renderState.mo33185p(), false), new Function1() { // from class: tq.l0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C11503k2.m44822p2(this.f42233a, renderState, renderProps, (C8189c0.c) obj2);
                }
            });
        }
        final PoseInfo poseInfoMo33185p = renderState.mo33185p();
        boolean zMo33190o = renderState.mo33190o();
        if (!zMo33190o) {
            m44878f3();
        }
        int i10 = e.f42195a[poseInfoMo33185p.getPose().ordinal()];
        if (i10 == 1) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_LEFT;
        } else if (i10 == 2) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_RIGHT;
        } else if (i10 == 3) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_UP;
        } else if (i10 == 4) {
            enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_DOWN;
        } else {
            if (i10 != 5) {
                throw new C13944l();
            }
            enumC14160c = C8301q5.d.c.EnumC14160c.CENTER;
        }
        C8301q5.d.c.EnumC14160c enumC14160c2 = enumC14160c;
        EnumC12883c selfieError = renderState.getSelfieError();
        String strM33203b = selfieError != null ? C8182b1.m33203b(selfieError, renderProps.getStrings(), renderState.mo33182k()) : null;
        String selfieHintTakePhoto = strM33203b == null ? renderProps.getStrings().getSelfieHintTakePhoto() : strM33203b;
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        if (!zMo33190o) {
            obj = null;
            aVar = new C8301q5.d.c.b.a(enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
        } else if (m44875e1(renderProps)) {
            aVar = new C8301q5.d.c.b.e(new Function0() { // from class: tq.m0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C11503k2.m44826q2(this.f42238a, renderState, renderProps);
                }
            }, enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a));
            obj = null;
        } else {
            Function1 function1 = new Function1() { // from class: tq.n0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C11503k2.m44830r2(poseInfoMo33185p, this, renderState, (String) obj2);
                }
            };
            obj = null;
            aVar = new C8301q5.d.c.b.C14159d(function1, new Function1() { // from class: tq.o0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C11503k2.m44834s2(this.f42264a, (Throwable) obj2);
                }
            }, false, enumC14160c2, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false, 4, null);
        }
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M44772a1 = m44772a1(this, m31742d(), false, 1, obj);
        EnumC13875a enumC13875aM44884j3 = m44884j3(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        return C8238i1.m33254g(renderProps, c7686gM31742d, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : selfieHintTakePhoto, strM33203b, renderState.getAutoCaptureSupported(), aVar, C8251j6.m33269C(renderProps), requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: tq.p0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44838t2(this.f42270a);
            }
        }, new Function0() { // from class: tq.q0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44842u2(this.f42275a);
            }
        }, function1M44772a1, new Function0() { // from class: tq.r0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44845v2(this.f42278a, renderProps);
            }
        }, enumC13875aM44884j3, interfaceC7375a, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, renderState.getPoseScore(), renderState.getBrightnessInfo(), renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), renderState.getIsDimLightConditions(), (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: v1 */
    public final C8301q5.d m44888v1(final C8301q5.Input renderProps, AbstractC8352y0.c renderState) {
        C8301q5.d.c.EnumC14160c enumC14160c;
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        if (renderState.getNextState() instanceof AbstractC8352y0.Submit) {
            enumC14160c = C8301q5.d.c.EnumC14160c.COMPLETE_WITH_CAPTURE;
        } else {
            int i10 = e.f42195a[renderState.getCompletedPose().ordinal()];
            if (i10 == 1) {
                enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_LEFT_COMPLETE;
            } else if (i10 == 2) {
                enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_RIGHT_COMPLETE;
            } else if (i10 == 3) {
                enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_UP_COMPLETE;
            } else if (i10 == 4) {
                enumC14160c = C8301q5.d.c.EnumC14160c.LOOK_DOWN_COMPLETE;
            } else {
                if (i10 != 5) {
                    throw new C13944l();
                }
                enumC14160c = C8301q5.d.c.EnumC14160c.CENTER_COMPLETE;
            }
        }
        return C8238i1.m33254g(renderProps, c7686gM31742d, null, capturePageTitle, (1006632960 & 16) != 0 ? null : null, null, false, new C8301q5.d.c.b.h(new Function0() { // from class: tq.t0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44848w1(this.f42288a);
            }
        }, true, enumC14160c, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a)), C8251j6.m33269C(renderProps), renderProps.getRequireStrictSelfieCapture(), this.navigationStateManager.m28161b(), new Function0() { // from class: tq.u0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44851x1(this.f42294a);
            }
        }, new Function0() { // from class: tq.v0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44855y1(this.f42297a);
            }
        }, m44772a1(this, m31742d(), false, 1, null), new Function0() { // from class: tq.w0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44859z1(this.f42300a, renderProps);
            }
        }, m44884j3(renderProps), this.webRtcManager, renderProps.getVideoCaptureConfig().getRecordAudio(), this.cameraXControllerFactory, this.camera2ControllerFactory, 0.0f, null, renderState.getCameraFacingMode(), renderState.getIsFlashOn(), this.featureFlagManager.m44600a(C11423a.f42022a), false, (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }

    /* JADX INFO: renamed from: w2 */
    public final C8301q5.d m44889w2(final C8301q5.Input renderProps, final AbstractC8352y0.StartCaptureFaceDetected renderState) {
        if (renderState.mo33183l().getAutoCaptureEnabled()) {
            m31742d().m31760n(this.selfieAnalyzeWorker.mo33215a(this.selfieEventLogger, renderState.mo33185p(), false), new Function1() { // from class: tq.s1
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11503k2.m44852x2(this.f42283a, renderState, renderProps, (C8189c0.c) obj);
                }
            });
        }
        m31742d().m31760n(new TimerWorker(1000L), new Function1() { // from class: tq.t1
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C11503k2.m44856y2(this.f42289a, renderProps, (Unit) obj);
            }
        });
        C7686g<AbstractC8352y0> c7686gM31742d = m31742d();
        String capturePageTitle = renderProps.getStrings().getCapturePageTitle();
        String selfieHintHoldStill = renderProps.getStrings().getSelfieHintHoldStill();
        String selfieHintHoldStill2 = renderProps.getStrings().getSelfieHintHoldStill();
        C8301q5.d.c.b.a aVar = new C8301q5.d.c.b.a(C8301q5.d.c.EnumC14160c.CENTER, !Intrinsics.m30301c(renderProps.getSelfieType(), InterfaceC8359z0.b.f31626a), false);
        boolean requireStrictSelfieCapture = renderProps.getRequireStrictSelfieCapture();
        C6663a c6663aM28161b = this.navigationStateManager.m28161b();
        Function1 function1M44772a1 = m44772a1(this, m31742d(), false, 1, null);
        EnumC13875a enumC13875aM44884j3 = m44884j3(renderProps);
        InterfaceC7375a interfaceC7375a = this.webRtcManager;
        C8301q5.d.c.AssetOverrides assetOverridesM33269C = C8251j6.m33269C(renderProps);
        boolean recordAudio = renderProps.getVideoCaptureConfig().getRecordAudio();
        C11008a0.a aVar2 = this.cameraXControllerFactory;
        C11801c.a aVar3 = this.camera2ControllerFactory;
        return C8238i1.m33254g(renderProps, c7686gM31742d, renderState.mo33182k(), capturePageTitle, (1006632960 & 16) != 0 ? null : selfieHintHoldStill, selfieHintHoldStill2, renderState.getAutoCaptureSupported(), aVar, assetOverridesM33269C, requireStrictSelfieCapture, c6663aM28161b, new Function0() { // from class: tq.u1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44860z2(this.f42295a);
            }
        }, new Function0() { // from class: tq.v1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44679A2(this.f42298a);
            }
        }, function1M44772a1, new Function0() { // from class: tq.w1
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11503k2.m44683B2(this.f42302a, renderProps);
            }
        }, enumC13875aM44884j3, interfaceC7375a, recordAudio, aVar2, aVar3, renderState.getPoseScore(), renderState.getBrightnessInfo(), renderState.getCameraFacingMode(), renderState.getIsFlashEnabled(), this.featureFlagManager.m44600a(C11423a.f42022a), renderState.getIsDimLightConditions(), (1006632960 & 67108864) != 0 ? false : false, (1006632960 & 134217728) != 0 ? false : false, (1006632960 & 268435456) != 0 ? false : false, (1006632960 & 536870912) != 0);
    }
}
