package p428rq;

import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.common.MlKitException;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorException;
import com.withpersona.sdk2.inquiry.network.core.NetworkUtilsKt;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import com.withpersona.sdk2.inquiry.selfie.network.SelfiePoseStateRequest;
import com.withpersona.sdk2.inquiry.selfie.network.SelfiePoseStateRequestAttributes;
import com.withpersona.sdk2.inquiry.selfie.network.SelfiePoseStateRequestData;
import com.withpersona.sdk2.inquiry.selfie.network.SelfiePoseStateResponse;
import cu.C3457a;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6005b;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mq.C8268m0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.C0987i;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p019av.InterfaceC1049w0;
import p087dv.InterfaceC3911c0;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p396qq.InterfaceC10352a;
import p445sw.C11157x;
import p568xn.EnumC12881a;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.collections.C7211k0;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rq.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001b2\u00020\u0001:\u0003&$(Bg\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\n\u0012\u0010\b\u0001\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0017H\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@¢\u0006\u0004\b\u001f\u0010\u001cJ$\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001a0!2\u0006\u0010 \u001a\u00020\u0015H\u0082@¢\u0006\u0004\b#\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R(\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f03028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R0\u0010<\u001a\u001e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020807j\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u000208`98\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?R\u0016\u0010A\u001a\u0004\u0018\u00010\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010@¨\u0006B"}, m29992d2 = {"Lrq/b;", BuildConfig.FLAVOR, "Landroidx/lifecycle/l0;", "savedStateHandle", "Lqq/a;", "selfieService", "Lav/p0;", "coroutineScope", "Lav/l0;", "ioDispatcher", BuildConfig.FLAVOR, "inquiryId", "sessionToken", "stepName", BuildConfig.FLAVOR, "Lrq/a;", "initialPoseInfo", BuildConfig.FLAVOR, "perPoseTimeoutMs", "<init>", "(Landroidx/lifecycle/l0;Lqq/a;Lav/p0;Lav/l0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V", BuildConfig.FLAVOR, "index", BuildConfig.FLAVOR, "n", "(I)V", "Lzt/n;", "k", "(ILeu/b;)Ljava/lang/Object;", "o", "(Leu/b;)Ljava/lang/Object;", "m", "poseIndex", "Lav/w0;", "Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateResponse;", "l", "a", "Lqq/a;", "b", "Lav/p0;", "c", "Lav/l0;", "d", "Ljava/lang/String;", "e", "f", "Lkv/a;", "g", "Lkv/a;", "mutex", "Ldv/c0;", BuildConfig.FLAVOR, "h", "Ldv/c0;", "indexToPoseInfo", "Ljava/util/LinkedHashMap;", "Lrq/b$c;", "Lkotlin/collections/LinkedHashMap;", "i", "Ljava/util/LinkedHashMap;", "fetchPostJobs", "j", "J", "()J", "()Lrq/a;", "lastPose", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10799b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC10352a selfieService;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 coroutineScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC1003l0 ioDispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String inquiryId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String sessionToken;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String stepName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a mutex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3911c0<Map<Integer, PoseInfo>> indexToPoseInfo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final LinkedHashMap<Integer, c> fetchPostJobs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final long perPoseTimeoutMs;

    /* JADX INFO: renamed from: rq.b$b */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JI\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, m29992d2 = {"Lrq/b$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "inquiryId", "sessionToken", "stepName", BuildConfig.FLAVOR, "Lrq/a;", "initialPoseInfo", BuildConfig.FLAVOR, "perPoseTimeoutMs", "Lrq/b;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)Lrq/b;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {
        @NotNull
        /* JADX INFO: renamed from: a */
        C10799b mo42485a(@NotNull String inquiryId, @NotNull String sessionToken, @NotNull String stepName, @Nullable List<PoseInfo> initialPoseInfo, @Nullable Long perPoseTimeoutMs);
    }

    /* JADX INFO: renamed from: rq.b$c */
    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lrq/b$c;", BuildConfig.FLAVOR, "Lav/w0;", "Lzt/n;", "Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateResponse;", "job", "<init>", "(Lav/w0;)V", "a", "Lav/w0;", "()Lav/w0;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC1049w0<C13946n<SelfiePoseStateResponse>> job;

        public c(@NotNull InterfaceC1049w0<C13946n<SelfiePoseStateResponse>> job) {
            Intrinsics.checkNotNullParameter(job, "job");
            this.job = job;
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final InterfaceC1049w0<C13946n<SelfiePoseStateResponse>> m42486a() {
            return this.job;
        }
    }

    /* JADX INFO: renamed from: rq.b$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.pose.SelfiePoseManager", m26366f = "SelfiePoseManager.kt", m26367l = {MlKitException.MODEL_INCOMPATIBLE_WITH_TFLITE}, m26368m = "getPose-gIAlu-s")
    public static final class d extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public int f39963t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f39964u;

        /* JADX INFO: renamed from: w */
        public int f39966w;

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39964u = obj;
            this.f39966w |= Integer.MIN_VALUE;
            Object objM42480k = C10799b.this.m42480k(0, this);
            return objM42480k == C5447c.m24843e() ? objM42480k : C13946n.m52690a(objM42480k);
        }
    }

    /* JADX INFO: renamed from: rq.b$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.pose.SelfiePoseManager", m26366f = "SelfiePoseManager.kt", m26367l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 216}, m26368m = "loadNextPoseAsyncInternal")
    public static final class e extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public int f39967t;

        /* JADX INFO: renamed from: u */
        public int f39968u;

        /* JADX INFO: renamed from: v */
        public Object f39969v;

        /* JADX INFO: renamed from: w */
        public Object f39970w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f39971x;

        /* JADX INFO: renamed from: z */
        public int f39973z;

        public e(InterfaceC4681b<? super e> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39971x = obj;
            this.f39973z |= Integer.MIN_VALUE;
            return C10799b.this.m42481l(0, this);
        }
    }

    /* JADX INFO: renamed from: rq.b$f */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lzt/n;", "Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateResponse;", "<anonymous>", "(Lav/p0;)Lzt/n;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.pose.SelfiePoseManager$loadNextPoseAsyncInternal$job$1", m26366f = "SelfiePoseManager.kt", m26367l = {138}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C13946n<? extends SelfiePoseStateResponse>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f39974t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ int f39976v;

        /* JADX INFO: renamed from: rq.b$f$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t8, T t10) {
                return C3457a.m18316a(((SelfiePoseStateResponse.SelfiePoseState) t8).getIndex(), ((SelfiePoseStateResponse.SelfiePoseState) t10).getIndex());
            }
        }

        /* JADX INFO: renamed from: rq.b$f$b */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lsw/x;", "Lcom/withpersona/sdk2/inquiry/selfie/network/SelfiePoseStateResponse;", "<anonymous>", "(Lav/p0;)Lsw/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.pose.SelfiePoseManager$loadNextPoseAsyncInternal$job$1$response$1", m26366f = "SelfiePoseManager.kt", m26367l = {139}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super C11157x<SelfiePoseStateResponse>>, Object> {

            /* JADX INFO: renamed from: t */
            public int f39977t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C10799b f39978u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ int f39979v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C10799b c10799b, int i10, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f39978u = c10799b;
                this.f39979v = i10;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f39978u, this.f39979v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C11157x<SelfiePoseStateResponse>> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f39977t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                InterfaceC10352a interfaceC10352a = this.f39978u.selfieService;
                String str = this.f39978u.sessionToken;
                SelfiePoseStateRequest selfiePoseStateRequest = new SelfiePoseStateRequest(new SelfiePoseStateRequestData("inquiry", this.f39978u.inquiryId, new SelfiePoseStateRequestAttributes(this.f39979v, this.f39978u.stepName)));
                this.f39977t = 1;
                Object objM41360a = interfaceC10352a.m41360a(str, selfiePoseStateRequest, this);
                return objM41360a == objM24843e ? objM24843e : objM41360a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i10, InterfaceC4681b<? super f> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f39976v = i10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10799b.this.new f(this.f39976v, interfaceC4681b);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<SelfiePoseStateResponse>> interfaceC4681b) {
            return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code duplicated, block: B:55:0x011c  */
        /* JADX WARN: Instruction removed from duplicated block: B:55:0x011c, please report this as an issue */
        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM52691b;
            EnumC12881a enumC12881aM33320c;
            Boolean complete;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f39974t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                AbstractC1003l0 abstractC1003l0 = C10799b.this.ioDispatcher;
                b bVar = new b(C10799b.this, this.f39976v, null);
                this.f39974t = 1;
                obj = C0987i.m5707g(abstractC1003l0, bVar, this);
                if (obj == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C11157x c11157x = (C11157x) obj;
            if (c11157x.m43927g()) {
                SelfiePoseStateResponse selfiePoseStateResponse = (SelfiePoseStateResponse) c11157x.m43923a();
                if (selfiePoseStateResponse == null) {
                    C13946n.Companion companion = C13946n.INSTANCE;
                    objM52691b = C13946n.m52691b(C13947o.m52700a(new RuntimeException("Response body is null.")));
                } else {
                    List<SelfiePoseStateResponse.SelfiePoseState> listM17595b = selfiePoseStateResponse.m17595b();
                    if (listM17595b != null) {
                        List<SelfiePoseStateResponse.SelfiePoseState> list = listM17595b;
                        int i11 = this.f39976v;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            C13946n.Companion companion2 = C13946n.INSTANCE;
                            objM52691b = C13946n.m52691b(C13947o.m52700a(new IllegalArgumentException("Requested pose at index " + this.f39976v + " however response did not include requested index.")));
                        } else {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Integer index = ((SelfiePoseStateResponse.SelfiePoseState) it.next()).getIndex();
                                if (index != null && index.intValue() == i11) {
                                    InterfaceC3911c0 interfaceC3911c0 = C10799b.this.indexToPoseInfo;
                                    Map mapM30132y = C7211k0.m30132y((Map) C10799b.this.indexToPoseInfo.getValue());
                                    int i12 = 0;
                                    for (SelfiePoseStateResponse.SelfiePoseState selfiePoseState : CollectionsKt.m30007F0(selfiePoseStateResponse.m17595b(), new a())) {
                                        int i13 = i12 + 1;
                                        Integer index2 = selfiePoseState.getIndex();
                                        if (index2 != null) {
                                            Integer numM26363c = C6005b.m26363c(index2.intValue());
                                            int iIntValue = selfiePoseState.getIndex().intValue();
                                            NextStep.Selfie.SelfiePose pose = selfiePoseState.getPose();
                                            if (pose != null && (enumC12881aM33320c = C8268m0.m33320c(pose)) != null && (complete = selfiePoseStateResponse.getComplete()) != null) {
                                                boolean z10 = complete.booleanValue() && i12 == C7220p.m30217m(selfiePoseStateResponse.m17595b());
                                                String token = selfiePoseState.getToken();
                                                if (token != null) {
                                                    mapM30132y.put(numM26363c, new PoseInfo(iIntValue, enumC12881aM33320c, z10, token));
                                                }
                                            }
                                        }
                                        i12 = i13;
                                    }
                                    interfaceC3911c0.setValue(mapM30132y);
                                    objM52691b = C13946n.m52691b(selfiePoseStateResponse);
                                }
                            }
                            C13946n.Companion companion3 = C13946n.INSTANCE;
                            objM52691b = C13946n.m52691b(C13947o.m52700a(new IllegalArgumentException("Requested pose at index " + this.f39976v + " however response did not include requested index.")));
                        }
                    } else {
                        C13946n.Companion companion4 = C13946n.INSTANCE;
                        objM52691b = C13946n.m52691b(C13947o.m52700a(new IllegalArgumentException("Requested pose at index " + this.f39976v + " however response did not include requested index.")));
                    }
                }
            } else {
                C13946n.Companion companion5 = C13946n.INSTANCE;
                objM52691b = C13946n.m52691b(C13947o.m52700a(new InternalErrorException(NetworkUtilsKt.toErrorInfo(c11157x))));
            }
            return C13946n.m52690a(objM52691b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super C13946n<? extends SelfiePoseStateResponse>> interfaceC4681b) {
            return invoke2(interfaceC1021p0, (InterfaceC4681b<? super C13946n<SelfiePoseStateResponse>>) interfaceC4681b);
        }
    }

    /* JADX INFO: renamed from: rq.b$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.pose.SelfiePoseManager", m26366f = "SelfiePoseManager.kt", m26367l = {123, 123}, m26368m = "loadNextPoseInternal-gIAlu-s")
    public static final class g extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public int f39980t;

        /* JADX INFO: renamed from: u */
        public Object f39981u;

        /* JADX INFO: renamed from: v */
        public Object f39982v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f39983w;

        /* JADX INFO: renamed from: y */
        public int f39985y;

        public g(InterfaceC4681b<? super g> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39983w = obj;
            this.f39985y |= Integer.MIN_VALUE;
            Object objM42482m = C10799b.this.m42482m(0, this);
            return objM42482m == C5447c.m24843e() ? objM42482m : C13946n.m52690a(objM42482m);
        }
    }

    /* JADX INFO: renamed from: rq.b$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.pose.SelfiePoseManager$loadPoseAsync$1", m26366f = "SelfiePoseManager.kt", m26367l = {91}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f39986t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ int f39988v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(int i10, InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f39988v = i10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10799b.this.new h(this.f39988v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f39986t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C10799b c10799b = C10799b.this;
                int i11 = this.f39988v;
                this.f39986t = 1;
                if (c10799b.m42482m(i11, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                ((C13946n) obj).getValue();
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: rq.b$i */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.pose.SelfiePoseManager", m26366f = "SelfiePoseManager.kt", m26367l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR}, m26368m = "reset")
    public static final class i extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f39989t;

        /* JADX INFO: renamed from: u */
        public int f39990u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f39991v;

        /* JADX INFO: renamed from: x */
        public int f39993x;

        public i(InterfaceC4681b<? super i> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f39991v = obj;
            this.f39993x |= Integer.MIN_VALUE;
            return C10799b.this.m42484o(this);
        }
    }

    public C10799b(@NotNull C0703l0 savedStateHandle, @NotNull InterfaceC10352a selfieService, @NotNull InterfaceC1021p0 coroutineScope, @NotNull AbstractC1003l0 ioDispatcher, @NotNull String inquiryId, @NotNull String sessionToken, @NotNull String stepName, @Nullable List<PoseInfo> list, @Nullable Long l10) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(selfieService, "selfieService");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(ioDispatcher, "ioDispatcher");
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(stepName, "stepName");
        this.selfieService = selfieService;
        this.coroutineScope = coroutineScope;
        this.ioDispatcher = ioDispatcher;
        this.inquiryId = inquiryId;
        this.sessionToken = sessionToken;
        this.stepName = stepName;
        this.mutex = C7389g.m30891b(false, 1, null);
        this.indexToPoseInfo = savedStateHandle.m3693e("com.withpersona.sdk2.inquiry.selfie.pose.SelfiePoseOrderManager.KEY_INDEX_TO_POSE_INFO:" + stepName, C7211k0.m30117j());
        this.fetchPostJobs = new LinkedHashMap<>();
        this.perPoseTimeoutMs = l10 != null ? l10.longValue() : 5000L;
        if (this.indexToPoseInfo.getValue().isEmpty()) {
            InterfaceC3911c0<Map<Integer, PoseInfo>> interfaceC3911c0 = this.indexToPoseInfo;
            Map mapM30110d = C7209j0.m30110d();
            if (list != null) {
                for (PoseInfo poseInfo : list) {
                    mapM30110d.put(Integer.valueOf(poseInfo.getIndex()), poseInfo);
                }
            }
            interfaceC3911c0.setValue(C7209j0.m30109c(mapM30110d));
        }
    }

    /* JADX INFO: renamed from: i */
    public final PoseInfo m42478i() {
        Object next;
        Iterator<T> it = this.indexToPoseInfo.getValue().values().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((PoseInfo) next).getIsLast()) {
                return (PoseInfo) next;
            }
        }
        next = null;
        return (PoseInfo) next;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final long getPerPoseTimeoutMs() {
        return this.perPoseTimeoutMs;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: k */
    public final Object m42480k(int i10, @NotNull InterfaceC4681b<? super C13946n<PoseInfo>> interfaceC4681b) {
        d dVar;
        if (interfaceC4681b instanceof d) {
            dVar = (d) interfaceC4681b;
            int i11 = dVar.f39966w;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                dVar.f39966w = i11 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC4681b);
            }
        } else {
            dVar = new d(interfaceC4681b);
        }
        Object obj = dVar.f39964u;
        Object objM24843e = C5447c.m24843e();
        int i12 = dVar.f39966w;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return ((C13946n) obj).getValue();
        }
        C13947o.m52701b(obj);
        dVar.f39963t = i10;
        dVar.f39966w = 1;
        Object objM42482m = m42482m(i10, dVar);
        return objM42482m == objM24843e ? objM24843e : objM42482m;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m42481l(int i10, InterfaceC4681b<? super InterfaceC1049w0<C13946n<SelfiePoseStateResponse>>> interfaceC4681b) {
        e eVar;
        InterfaceC7383a interfaceC7383a;
        InterfaceC1049w0 interfaceC1049w0;
        InterfaceC7383a interfaceC7383a2;
        if (interfaceC4681b instanceof e) {
            eVar = (e) interfaceC4681b;
            int i11 = eVar.f39973z;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                eVar.f39973z = i11 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC4681b);
            }
        } else {
            eVar = new e(interfaceC4681b);
        }
        Object obj = eVar.f39971x;
        Object objM24843e = C5447c.m24843e();
        int i12 = eVar.f39973z;
        try {
            if (i12 == 0) {
                C13947o.m52701b(obj);
                interfaceC7383a = this.mutex;
                eVar.f39969v = interfaceC7383a;
                eVar.f39967t = i10;
                eVar.f39968u = 0;
                eVar.f39973z = 1;
                if (interfaceC7383a.mo221d(null, eVar) != objM24843e) {
                }
                return objM24843e;
            }
            if (i12 == 1) {
                i10 = eVar.f39967t;
                interfaceC7383a = (InterfaceC7383a) eVar.f39969v;
                C13947o.m52701b(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = eVar.f39967t;
                interfaceC7383a2 = (InterfaceC7383a) eVar.f39970w;
                interfaceC1049w0 = (InterfaceC1049w0) eVar.f39969v;
                C13947o.m52701b(obj);
            }
            try {
                this.fetchPostJobs.put(C6005b.m26363c(i10), new c(interfaceC1049w0));
                Unit unit = Unit.f28062a;
                return interfaceC1049w0;
            } finally {
                interfaceC7383a2.mo223f(null);
            }
            c cVar = this.fetchPostJobs.get(C6005b.m26363c(i10));
            if (cVar != null) {
                InterfaceC1049w0<C13946n<SelfiePoseStateResponse>> interfaceC1049w0M42486a = cVar.m42486a();
                interfaceC7383a.mo223f(null);
                return interfaceC1049w0M42486a;
            }
            Unit unit2 = Unit.f28062a;
            interfaceC7383a.mo223f(null);
            InterfaceC1049w0 interfaceC1049w0M5802b = C0997k.m5802b(this.coroutineScope, null, null, new f(i10, null), 3, null);
            InterfaceC7383a interfaceC7383a3 = this.mutex;
            eVar.f39969v = interfaceC1049w0M5802b;
            eVar.f39970w = interfaceC7383a3;
            eVar.f39967t = i10;
            eVar.f39968u = 0;
            eVar.f39973z = 2;
            if (interfaceC7383a3.mo221d(null, eVar) != objM24843e) {
                interfaceC1049w0 = interfaceC1049w0M5802b;
                interfaceC7383a2 = interfaceC7383a3;
                this.fetchPostJobs.put(C6005b.m26363c(i10), new c(interfaceC1049w0));
                Unit unit3 = Unit.f28062a;
                return interfaceC1049w0;
            }
            return objM24843e;
        } catch (Throwable th2) {
            interfaceC7383a.mo223f(null);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d8, code lost:
    
        if (r9 == r1) goto L32;
     */
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m42482m(int i10, InterfaceC4681b<? super C13946n<PoseInfo>> interfaceC4681b) {
        g gVar;
        PoseInfo poseInfoM42478i;
        PoseInfo poseInfo;
        if (interfaceC4681b instanceof g) {
            gVar = (g) interfaceC4681b;
            int i11 = gVar.f39985y;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                gVar.f39985y = i11 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC4681b);
            }
        } else {
            gVar = new g(interfaceC4681b);
        }
        Object objMo5954y = gVar.f39983w;
        Object objM24843e = C5447c.m24843e();
        int i12 = gVar.f39985y;
        if (i12 != 0) {
            if (i12 == 1) {
                i10 = gVar.f39980t;
                poseInfoM42478i = (PoseInfo) gVar.f39982v;
                poseInfo = (PoseInfo) gVar.f39981u;
                C13947o.m52701b(objMo5954y);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = gVar.f39980t;
                C13947o.m52701b(objMo5954y);
            }
            Object value = ((C13946n) objMo5954y).getValue();
            if (!C13946n.m52697h(value)) {
                return C13946n.m52691b(value);
            }
            PoseInfo poseInfo2 = this.indexToPoseInfo.getValue().get(C6005b.m26363c(i10));
            if (poseInfo2 != null) {
                return C13946n.m52691b(poseInfo2);
            }
            throw new IllegalStateException("This shouldn't be possible.");
        }
        C13947o.m52701b(objMo5954y);
        PoseInfo poseInfo3 = this.indexToPoseInfo.getValue().get(C6005b.m26363c(i10));
        if (poseInfo3 != null) {
            return C13946n.m52691b(poseInfo3);
        }
        poseInfoM42478i = m42478i();
        if (poseInfoM42478i == null || i10 <= poseInfoM42478i.getIndex()) {
            gVar.f39981u = C6015l.m26378a(poseInfo3);
            gVar.f39982v = C6015l.m26378a(poseInfoM42478i);
            gVar.f39980t = i10;
            gVar.f39985y = 1;
            Object objM42481l = m42481l(i10, gVar);
            if (objM42481l != objM24843e) {
                poseInfo = poseInfo3;
                objMo5954y = objM42481l;
            }
            return objM24843e;
        }
        C13946n.Companion companion = C13946n.INSTANCE;
        return C13946n.m52691b(C13947o.m52700a(new RuntimeException("Next pose index (" + i10 + ") out of bounds (max is " + poseInfoM42478i.getIndex() + ").")));
        gVar.f39981u = C6015l.m26378a(poseInfo);
        gVar.f39982v = C6015l.m26378a(poseInfoM42478i);
        gVar.f39980t = i10;
        gVar.f39985y = 2;
        objMo5954y = ((InterfaceC1049w0) objMo5954y).mo5954y(gVar);
    }

    /* JADX INFO: renamed from: n */
    public final void m42483n(int index) {
        if (this.indexToPoseInfo.getValue().get(Integer.valueOf(index)) != null) {
            return;
        }
        C0997k.m5804d(this.coroutineScope, null, null, new h(index, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: o */
    public final Object m42484o(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        i iVar;
        InterfaceC7383a interfaceC7383a;
        if (interfaceC4681b instanceof i) {
            iVar = (i) interfaceC4681b;
            int i10 = iVar.f39993x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f39993x = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC4681b);
            }
        } else {
            iVar = new i(interfaceC4681b);
        }
        Object obj = iVar.f39991v;
        Object objM24843e = C5447c.m24843e();
        int i11 = iVar.f39993x;
        if (i11 == 0) {
            C13947o.m52701b(obj);
            InterfaceC7383a interfaceC7383a2 = this.mutex;
            iVar.f39989t = interfaceC7383a2;
            iVar.f39990u = 0;
            iVar.f39993x = 1;
            if (interfaceC7383a2.mo221d(null, iVar) == objM24843e) {
                return objM24843e;
            }
            interfaceC7383a = interfaceC7383a2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7383a = (InterfaceC7383a) iVar.f39989t;
            C13947o.m52701b(obj);
        }
        try {
            this.indexToPoseInfo.setValue(C7211k0.m30117j());
            this.fetchPostJobs.clear();
            Unit unit = Unit.f28062a;
            return Unit.f28062a;
        } finally {
            interfaceC7383a.mo223f(null);
        }
    }
}
