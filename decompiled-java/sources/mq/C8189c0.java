package mq;

import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;
import er.C4468c;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.C6015l;
import gu.InterfaceC6009f;
import ls.InterfaceC7689j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C1061z0;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p277ln.InterfaceC7633o;
import p428rq.PoseInfo;
import p568xn.C12882b;
import p568xn.C12884d;
import p568xn.EnumC12881a;
import p568xn.EnumC12883c;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import sn.AbstractC11018d1;
import sn.C11012b1;
import sn.ImageLightCondition;
import tt.InterfaceC11562a;

/* JADX INFO: renamed from: mq.c0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0003\u0014\u0016\u0012B=\b\u0007\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\t2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\t2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u00020\t2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001e\u001a\u00020\u001d*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010/\u001a\u00020\t*\u0004\u0018\u00010,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, m29992d2 = {"Lmq/c0;", "Lln/o;", "Lmq/c0$c;", "Lls/j;", "Ltt/a;", "Lsn/b1;", "selfieDirectionFeed", "Lrq/a;", "poseInfo", BuildConfig.FLAVOR, "captureOnPoseDetected", "Lmq/f0;", "selfieEventLogger", "Ler/c;", "sdkFilesManager", "<init>", "(Ltt/a;Lrq/a;ZLmq/f0;Ler/c;)V", "otherWorker", "a", "(Lln/o;)Z", "c", "(Lls/j;)Z", "b", "Ldv/h;", "run", "()Ldv/h;", "Lxn/d;", "Lxn/a;", "pose", BuildConfig.FLAVOR, "l", "(Lxn/d;Lxn/a;)F", "Ltt/a;", "Lrq/a;", "d", "Z", "e", "Lmq/f0;", "f", "Ler/c;", BuildConfig.FLAVOR, "g", "I", "numRetries", "Lsn/k0;", "m", "(Lsn/k0;)Z", "isLowLight", "h", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8189c0 implements InterfaceC7633o<c>, InterfaceC7689j<c> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11562a<C11012b1> selfieDirectionFeed;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final PoseInfo poseInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean captureOnPoseDetected;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C8213f0 selfieEventLogger;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C4468c sdkFilesManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int numRetries;

    /* JADX INFO: renamed from: mq.c0$b */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, m29992d2 = {"Lmq/c0$b;", BuildConfig.FLAVOR, "Lmq/f0;", "selfieEventLogger", "Lrq/a;", "poseInfo", BuildConfig.FLAVOR, "captureOnPoseDetected", "Lmq/c0;", "a", "(Lmq/f0;Lrq/a;Z)Lmq/c0;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {
        @NotNull
        /* JADX INFO: renamed from: a */
        C8189c0 mo33215a(@NotNull C8213f0 selfieEventLogger, @NotNull PoseInfo poseInfo, boolean captureOnPoseDetected);
    }

    /* JADX INFO: renamed from: mq.c0$c */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m29992d2 = {"Lmq/c0$c;", BuildConfig.FLAVOR, "<init>", "()V", "a", "c", "b", "Lmq/c0$c$a;", "Lmq/c0$c$b;", "Lmq/c0$c$c;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: mq.c0$c$a */
        @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\f\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lmq/c0$c$a;", "Lmq/c0$c;", "Lmq/b0;", "selfie", BuildConfig.FLAVOR, "poseScore", "Lxn/b;", "brightnessInfo", BuildConfig.FLAVOR, "isDimLightConditions", "<init>", "(Lmq/b0;FLxn/b;Z)V", "a", "Lmq/b0;", "c", "()Lmq/b0;", "b", "F", "()F", "Lxn/b;", "()Lxn/b;", "d", "Z", "()Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @Nullable
            public final AbstractC8181b0 selfie;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final float poseScore;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @Nullable
            public final C12882b brightnessInfo;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final boolean isDimLightConditions;

            public a(@Nullable AbstractC8181b0 abstractC8181b0, float f10, @Nullable C12882b c12882b, boolean z10) {
                super(null);
                this.selfie = abstractC8181b0;
                this.poseScore = f10;
                this.brightnessInfo = c12882b;
                this.isDimLightConditions = z10;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final C12882b getBrightnessInfo() {
                return this.brightnessInfo;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final float getPoseScore() {
                return this.poseScore;
            }

            @Nullable
            /* JADX INFO: renamed from: c, reason: from getter */
            public final AbstractC8181b0 getSelfie() {
                return this.selfie;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final boolean getIsDimLightConditions() {
                return this.isDimLightConditions;
            }
        }

        /* JADX INFO: renamed from: mq.c0$c$b */
        @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lmq/c0$c$b;", "Lmq/c0$c;", BuildConfig.FLAVOR, "error", "<init>", "(Ljava/lang/Throwable;)V", "a", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class b extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final Throwable error;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(@NotNull Throwable error) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final Throwable getError() {
                return this.error;
            }
        }

        /* JADX INFO: renamed from: mq.c0$c$c, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\f\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m29992d2 = {"Lmq/c0$c$c;", "Lmq/c0$c;", "Lxn/c;", "error", BuildConfig.FLAVOR, "poseScore", "Lxn/b;", "brightnessInfo", BuildConfig.FLAVOR, "isDimLightConditions", "<init>", "(Lxn/c;FLxn/b;Z)V", "a", "Lxn/c;", "b", "()Lxn/c;", "F", "c", "()F", "Lxn/b;", "()Lxn/b;", "d", "Z", "()Z", "selfie_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class C14148c extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @NotNull
            public final EnumC12883c error;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final float poseScore;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            @Nullable
            public final C12882b brightnessInfo;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            public final boolean isDimLightConditions;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14148c(@NotNull EnumC12883c error, float f10, @Nullable C12882b c12882b, boolean z10) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                this.error = error;
                this.poseScore = f10;
                this.brightnessInfo = c12882b;
                this.isDimLightConditions = z10;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final C12882b getBrightnessInfo() {
                return this.brightnessInfo;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final EnumC12883c getError() {
                return this.error;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final float getPoseScore() {
                return this.poseScore;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final boolean getIsDimLightConditions() {
                return this.isDimLightConditions;
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: mq.c0$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30572a;

        static {
            int[] iArr = new int[EnumC12881a.values().length];
            try {
                iArr[EnumC12881a.Center.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12881a.Left.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12881a.Right.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12881a.Up.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC12881a.Down.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f30572a = iArr;
        }
    }

    /* JADX INFO: renamed from: mq.c0$e */
    @Metadata(m29991d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m29992d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Ldv/h;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e implements InterfaceC3920h<c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC3920h f30573a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C8189c0 f30574b;

        /* JADX INFO: renamed from: mq.c0$e$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC3922i f30575a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C8189c0 f30576b;

            /* JADX INFO: renamed from: mq.c0$e$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.selfie.SelfieAnalyzeWorker$run$$inlined$mapNotNull$1$2", m26366f = "SelfieAnalyzeWorker.kt", m26367l = {105, 124}, m26368m = "emit")
            public static final class C14149a extends AbstractC6007d {

                /* JADX INFO: renamed from: A */
                public Object f30577A;

                /* JADX INFO: renamed from: B */
                public Object f30578B;

                /* JADX INFO: renamed from: C */
                public Object f30579C;

                /* JADX INFO: renamed from: D */
                public Object f30580D;

                /* JADX INFO: renamed from: E */
                public Object f30581E;

                /* JADX INFO: renamed from: F */
                public int f30582F;

                /* JADX INFO: renamed from: G */
                public int f30583G;

                /* JADX INFO: renamed from: H */
                public int f30584H;

                /* JADX INFO: renamed from: I */
                public int f30585I;

                /* JADX INFO: renamed from: J */
                public boolean f30586J;

                /* JADX INFO: renamed from: t */
                public /* synthetic */ Object f30587t;

                /* JADX INFO: renamed from: u */
                public int f30588u;

                /* JADX INFO: renamed from: v */
                public Object f30589v;

                /* JADX INFO: renamed from: x */
                public Object f30591x;

                /* JADX INFO: renamed from: y */
                public Object f30592y;

                /* JADX INFO: renamed from: z */
                public Object f30593z;

                public C14149a(InterfaceC4681b interfaceC4681b) {
                    super(interfaceC4681b);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    this.f30587t = obj;
                    this.f30588u |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3922i interfaceC3922i, C8189c0 c8189c0) {
                this.f30575a = interfaceC3922i;
                this.f30576b = c8189c0;
            }

            /* JADX WARN: Code duplicated, block: B:52:0x019e  */
            /* JADX WARN: Code duplicated, block: B:58:0x01af  */
            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:59:0x01dd, code lost:
            
                if (r15.emit(r8, r0) == r1) goto L60;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [int, xn.d] */
            @Override // p087dv.InterfaceC3922i
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                C14149a c14149a;
                Bitmap bitmap;
                C12884d c12884d;
                int i10;
                Object c14148c;
                Object obj2;
                InterfaceC3922i interfaceC3922i;
                C14149a c14149a2;
                Object c14148c2;
                InterfaceC3922i interfaceC3922i2;
                AbstractC11018d1 selfiePhoto;
                Bitmap bitmap2;
                if (interfaceC4681b instanceof C14149a) {
                    c14149a = (C14149a) interfaceC4681b;
                    int i11 = c14149a.f30588u;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c14149a.f30588u = i11 - Integer.MIN_VALUE;
                    } else {
                        c14149a = new C14149a(interfaceC4681b);
                    }
                } else {
                    c14149a = new C14149a(interfaceC4681b);
                }
                Object obj3 = c14149a.f30587t;
                Object objM24843e = C5447c.m24843e();
                ?? r10 = c14149a.f30588u;
                try {
                    if (r10 != 0) {
                        if (r10 == 1) {
                            int i12 = c14149a.f30582F;
                            c12884d = (C12884d) c14149a.f30580D;
                            InterfaceC3922i interfaceC3922i3 = (InterfaceC3922i) c14149a.f30593z;
                            obj2 = c14149a.f30592y;
                            c14149a2 = (C14149a) c14149a.f30591x;
                            Object obj4 = c14149a.f30589v;
                            C13947o.m52701b(obj3);
                            i10 = i12;
                            obj = obj4;
                            interfaceC3922i = interfaceC3922i3;
                        } else {
                            if (r10 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C13947o.m52701b(obj3);
                        }
                        return Unit.f28062a;
                    }
                    C13947o.m52701b(obj3);
                    InterfaceC3922i interfaceC3922i4 = this.f30575a;
                    c12884d = (C12884d) obj;
                    C8189c0 c8189c0 = this.f30576b;
                    boolean zM33214m = c8189c0.m33214m(c12884d.getLightCondition());
                    AbstractC11018d1 selfiePhoto2 = c12884d.getSelfiePhoto();
                    this.f30576b.selfieEventLogger.m33236h(this.f30576b.poseInfo.getPose(), c12884d);
                    i10 = 0;
                    if (selfiePhoto2 != null) {
                        if (C8268m0.m33321d(selfiePhoto2) != this.f30576b.poseInfo.getPose()) {
                            EnumC12883c enumC12883c = EnumC12883c.IncorrectPose;
                            C8189c0 c8189c1 = this.f30576b;
                            c14148c2 = new c.C14148c(enumC12883c, c8189c1.m33213l(c12884d, c8189c1.poseInfo.getPose()), c12884d.getBrightnessInfo(), zM33214m);
                        } else if (this.f30576b.captureOnPoseDetected) {
                            Object objM33319b = C8268m0.m33319b(selfiePhoto2, this.f30576b.sdkFilesManager, this.f30576b.poseInfo);
                            Throwable thM52694e = C13946n.m52694e(objM33319b);
                            if (thM52694e == null) {
                                c14148c2 = new c.a((AbstractC8181b0) objM33319b, 1.0f, c12884d.getBrightnessInfo(), zM33214m);
                            } else {
                                c14148c = new c.b(thM52694e);
                            }
                        } else {
                            c14148c2 = new c.a(null, 1.0f, c12884d.getBrightnessInfo(), zM33214m);
                        }
                        obj2 = obj;
                        c14149a2 = c14149a;
                        interfaceC3922i2 = interfaceC3922i4;
                        selfiePhoto = c12884d.getSelfiePhoto();
                        if (selfiePhoto != null && (bitmap2 = selfiePhoto.getBitmap()) != null && !bitmap2.isRecycled()) {
                            bitmap2.recycle();
                        }
                        if (c14148c2 != null) {
                            c14149a.f30589v = C6015l.m26378a(obj);
                            c14149a.f30591x = C6015l.m26378a(c14149a2);
                            c14149a.f30592y = C6015l.m26378a(obj2);
                            c14149a.f30593z = C6015l.m26378a(interfaceC3922i2);
                            c14149a.f30577A = C6015l.m26378a(c14148c2);
                            c14149a.f30578B = null;
                            c14149a.f30579C = null;
                            c14149a.f30580D = null;
                            c14149a.f30581E = null;
                            c14149a.f30582F = i10;
                            c14149a.f30588u = 2;
                        }
                        return Unit.f28062a;
                    }
                    EnumC12883c error = c12884d.getError();
                    EnumC12883c enumC12883c2 = EnumC12883c.FaceDetectionUnsupported;
                    if (error == enumC12883c2) {
                        this.f30576b.numRetries++;
                        if (this.f30576b.numRetries >= 6) {
                            c14148c = new c.C14148c(enumC12883c2, 0.0f, c12884d.getBrightnessInfo(), zM33214m);
                        } else {
                            c14149a.f30589v = C6015l.m26378a(obj);
                            c14149a.f30591x = C6015l.m26378a(c14149a);
                            c14149a.f30592y = C6015l.m26378a(obj);
                            c14149a.f30593z = interfaceC3922i4;
                            c14149a.f30577A = C6015l.m26378a(c14149a);
                            c14149a.f30578B = C6015l.m26378a(c12884d);
                            c14149a.f30579C = C6015l.m26378a(c8189c0);
                            c14149a.f30580D = c12884d;
                            c14149a.f30581E = C6015l.m26378a(selfiePhoto2);
                            c14149a.f30582F = 0;
                            c14149a.f30583G = 0;
                            c14149a.f30584H = 0;
                            c14149a.f30585I = 0;
                            c14149a.f30586J = zM33214m;
                            c14149a.f30588u = 1;
                            if (C1061z0.m5964b(500L, c14149a) != objM24843e) {
                                obj2 = obj;
                                interfaceC3922i = interfaceC3922i4;
                                c14149a2 = c14149a;
                            }
                        }
                        return objM24843e;
                    }
                    EnumC12883c error2 = c12884d.getError();
                    if (error2 == null) {
                        error2 = EnumC12883c.Other;
                    }
                    C8189c0 c8189c2 = this.f30576b;
                    c14148c = new c.C14148c(error2, c8189c2.m33213l(c12884d, c8189c2.poseInfo.getPose()), c12884d.getBrightnessInfo(), zM33214m);
                    obj2 = obj;
                    c14149a2 = c14149a;
                    c14148c2 = c14148c;
                    interfaceC3922i2 = interfaceC3922i4;
                    selfiePhoto = c12884d.getSelfiePhoto();
                    if (selfiePhoto != null) {
                        bitmap2.recycle();
                    }
                    if (c14148c2 != null) {
                        c14149a.f30589v = C6015l.m26378a(obj);
                        c14149a.f30591x = C6015l.m26378a(c14149a2);
                        c14149a.f30592y = C6015l.m26378a(obj2);
                        c14149a.f30593z = C6015l.m26378a(interfaceC3922i2);
                        c14149a.f30577A = C6015l.m26378a(c14148c2);
                        c14149a.f30578B = null;
                        c14149a.f30579C = null;
                        c14149a.f30580D = null;
                        c14149a.f30581E = null;
                        c14149a.f30582F = i10;
                        c14149a.f30588u = 2;
                    }
                    return Unit.f28062a;
                    interfaceC3922i2 = interfaceC3922i;
                    c14148c2 = null;
                    selfiePhoto = c12884d.getSelfiePhoto();
                    if (selfiePhoto != null) {
                        bitmap2.recycle();
                    }
                    if (c14148c2 != null) {
                        c14149a.f30589v = C6015l.m26378a(obj);
                        c14149a.f30591x = C6015l.m26378a(c14149a2);
                        c14149a.f30592y = C6015l.m26378a(obj2);
                        c14149a.f30593z = C6015l.m26378a(interfaceC3922i2);
                        c14149a.f30577A = C6015l.m26378a(c14148c2);
                        c14149a.f30578B = null;
                        c14149a.f30579C = null;
                        c14149a.f30580D = null;
                        c14149a.f30581E = null;
                        c14149a.f30582F = i10;
                        c14149a.f30588u = 2;
                    }
                    return Unit.f28062a;
                } catch (Throwable th2) {
                    AbstractC11018d1 selfiePhoto3 = r10.getSelfiePhoto();
                    if (selfiePhoto3 != null && (bitmap = selfiePhoto3.getBitmap()) != null && !bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    throw th2;
                }
            }
        }

        public e(InterfaceC3920h interfaceC3920h, C8189c0 c8189c0) {
            this.f30573a = interfaceC3920h;
            this.f30574b = c8189c0;
        }

        @Override // p087dv.InterfaceC3920h
        public Object collect(InterfaceC3922i<? super c> interfaceC3922i, InterfaceC4681b interfaceC4681b) {
            Object objCollect = this.f30573a.collect(new a(interfaceC3922i, this.f30574b), interfaceC4681b);
            return objCollect == C5447c.m24843e() ? objCollect : Unit.f28062a;
        }
    }

    public C8189c0(@NotNull InterfaceC11562a<C11012b1> selfieDirectionFeed, @NotNull PoseInfo poseInfo, boolean z10, @NotNull C8213f0 selfieEventLogger, @NotNull C4468c sdkFilesManager) {
        Intrinsics.checkNotNullParameter(selfieDirectionFeed, "selfieDirectionFeed");
        Intrinsics.checkNotNullParameter(poseInfo, "poseInfo");
        Intrinsics.checkNotNullParameter(selfieEventLogger, "selfieEventLogger");
        Intrinsics.checkNotNullParameter(sdkFilesManager, "sdkFilesManager");
        this.selfieDirectionFeed = selfieDirectionFeed;
        this.poseInfo = poseInfo;
        this.captureOnPoseDetected = z10;
        this.selfieEventLogger = selfieEventLogger;
        this.sdkFilesManager = sdkFilesManager;
    }

    @Override // p277ln.InterfaceC7633o
    /* JADX INFO: renamed from: a */
    public boolean mo16662a(@NotNull InterfaceC7633o<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        if (!(otherWorker instanceof C8189c0)) {
            return false;
        }
        C8189c0 c8189c0 = (C8189c0) otherWorker;
        return Intrinsics.m30301c(c8189c0.poseInfo, this.poseInfo) && c8189c0.captureOnPoseDetected == this.captureOnPoseDetected;
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        return otherWorker instanceof C8189c0;
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        if (!(otherWorker instanceof C8189c0)) {
            return false;
        }
        C8189c0 c8189c0 = (C8189c0) otherWorker;
        return Intrinsics.m30301c(c8189c0.poseInfo, this.poseInfo) && c8189c0.captureOnPoseDetected == this.captureOnPoseDetected;
    }

    /* JADX INFO: renamed from: l */
    public final float m33213l(C12884d c12884d, EnumC12881a enumC12881a) {
        float fMin;
        if (c12884d.getFacesInFrame() != 1) {
            return 0.0f;
        }
        int i10 = d.f30572a[enumC12881a.ordinal()];
        if (i10 == 1) {
            boolean z10 = (c12884d.getIsFaceTooClose() || c12884d.getIsFaceTooFar()) ? false : true;
            boolean isFaceCentered = c12884d.getIsFaceCentered();
            float fM30414i = C7285d.m30414i((Math.abs(c12884d.getFaceAngleY()) - 10.0f) / 90.0f, 0.0f, 1.0f);
            float f10 = z10 ? 0.33f : 0.0f;
            if (isFaceCentered) {
                f10 += 0.17f;
            }
            return fM30414i > 0.0f ? f10 + (fM30414i * 0.5f) : f10;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                if (i10 != 4) {
                    if (i10 != 5) {
                        throw new C13944l();
                    }
                    if (c12884d.getIsFaceTooClose() || c12884d.getIsFaceTooFar() || !c12884d.getIsFaceCentered()) {
                        return 0.0f;
                    }
                    fMin = Math.min(Math.abs(((-5.0f) - c12884d.getFaceAngleX()) / (-5.0f)), 1.0f);
                } else {
                    if (c12884d.getIsFaceTooClose() || c12884d.getIsFaceTooFar() || !c12884d.getIsFaceCentered()) {
                        return 0.0f;
                    }
                    fMin = Math.min(Math.abs((10.0f - c12884d.getFaceAngleX()) / 10.0f), 1.0f);
                }
            } else {
                if (c12884d.getIsFaceTooClose() || c12884d.getIsFaceTooFar() || !c12884d.getIsFaceCentered()) {
                    return 0.0f;
                }
                fMin = Math.min(Math.abs(((-15.0f) - c12884d.getFaceAngleY()) / (-15.0f)), 1.0f);
            }
        } else {
            if (c12884d.getIsFaceTooClose() || c12884d.getIsFaceTooFar() || !c12884d.getIsFaceCentered()) {
                return 0.0f;
            }
            fMin = Math.min(Math.abs((15.0f - c12884d.getFaceAngleY()) / 15.0f), 1.0f);
        }
        return 1.0f - fMin;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m33214m(ImageLightCondition imageLightCondition) {
        if (imageLightCondition == null) {
            return false;
        }
        return (imageLightCondition.getLuminosity() < 0.34d && !((imageLightCondition.getRmsContrast() > 0.3d ? 1 : (imageLightCondition.getRmsContrast() == 0.3d ? 0 : -1)) > 0 && (imageLightCondition.getLowHighContrast() > 0.5d ? 1 : (imageLightCondition.getLowHighContrast() == 0.5d ? 0 : -1)) > 0)) || (imageLightCondition.getLuminosity() < 0.45d && ((imageLightCondition.getRmsContrast() > 0.2d ? 1 : (imageLightCondition.getRmsContrast() == 0.2d ? 0 : -1)) < 0 || (imageLightCondition.getLowHighContrast() > 0.2d ? 1 : (imageLightCondition.getLowHighContrast() == 0.2d ? 0 : -1)) < 0));
    }

    @Override // p277ln.InterfaceC7633o, ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<c> run() {
        C11012b1 c11012b1 = this.selfieDirectionFeed.get();
        Intrinsics.checkNotNullExpressionValue(c11012b1, "get(...)");
        return C3924j.m20024y(new e(C3924j.m20013n(c11012b1, 1), this), C0979g1.m5661a());
    }
}
