package com.withpersona.sdk2.inquiry.internal;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.network.C3266e;
import com.withpersona.sdk2.inquiry.network.core.InternalErrorInfo;
import com.withpersona.sdk2.inquiry.network.dto.CheckInquiryResponse;
import eu.InterfaceC4681b;
import gr.C5995b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import hr.InquirySessionConfig;
import ls.InterfaceC7689j;
import mo.InterfaceC8127a;
import np.EnumC8933c0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.C3924j;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p253kq.C7334c;
import p427rp.C10795i;
import p485up.InterfaceC11868w;
import p632zr.InterfaceC13915a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.n */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\b\u0000\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003!#=B\u007f\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010!\u001a\u00020\u000b2\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\u0001H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010$R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/n;", "Lls/j;", "Lcom/withpersona/sdk2/inquiry/internal/n$c;", BuildConfig.FLAVOR, "sessionToken", "trackingEventsUrl", "inquiryId", "Lnp/c0;", "pollingMode", "Lhr/g;", "inquirySessionConfig", BuildConfig.FLAVOR, "canReuseWorkflow", "Lup/w;", "service", "Lmo/a;", "deviceIdProvider", "Lkq/c;", "sandboxFlags", "Lrp/i;", "fallbackModeManager", "Lzr/a;", "fontDownloader", "Lgr/b;", "themeManager", "Lcom/withpersona/sdk2/inquiry/internal/network/e;", "inquiryApiHelper", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnp/c0;Lhr/g;ZLup/w;Lmo/a;Lkq/c;Lrp/i;Lzr/a;Lgr/b;Lcom/withpersona/sdk2/inquiry/internal/network/e;)V", "Ldv/h;", "run", "()Ldv/h;", "otherWorker", "c", "(Lls/j;)Z", "b", "Ljava/lang/String;", "p", "()Ljava/lang/String;", "d", "o", "e", "Lnp/c0;", "f", "Lhr/g;", "g", "Z", "h", "Lup/w;", "i", "Lmo/a;", "j", "Lkq/c;", "k", "Lrp/i;", "l", "Lzr/a;", "m", "Lgr/b;", "n", "Lcom/withpersona/sdk2/inquiry/internal/network/e;", "a", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3255n implements InterfaceC7689j<c> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String sessionToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final String trackingEventsUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String inquiryId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC8933c0 pollingMode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InquirySessionConfig inquirySessionConfig;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean canReuseWorkflow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC11868w service;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8127a deviceIdProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C7334c sandboxFlags;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C10795i fallbackModeManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13915a fontDownloader;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C5995b themeManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C3266e inquiryApiHelper;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.n$b */
    @Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001JG\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000fÀ\u0006\u0003"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/n$b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "sessionToken", "trackingEventsUrl", "inquiryId", "Lnp/c0;", "pollingMode", "Lhr/g;", "inquirySessionConfig", BuildConfig.FLAVOR, "canReuseWorkflow", "Lcom/withpersona/sdk2/inquiry/internal/n;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lnp/c0;Lhr/g;Z)Lcom/withpersona/sdk2/inquiry/internal/n;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface b {
        @NotNull
        /* JADX INFO: renamed from: a */
        C3255n mo17294a(@NotNull String sessionToken, @Nullable String trackingEventsUrl, @NotNull String inquiryId, @NotNull EnumC8933c0 pollingMode, @NotNull InquirySessionConfig inquirySessionConfig, boolean canReuseWorkflow);
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.n$c */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/n$c;", BuildConfig.FLAVOR, "<init>", "()V", "b", "a", "Lcom/withpersona/sdk2/inquiry/internal/n$c$a;", "Lcom/withpersona/sdk2/inquiry/internal/n$c$b;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static abstract class c {

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.n$c$a, reason: from toString */
        @Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/n$c$a;", "Lcom/withpersona/sdk2/inquiry/internal/n$c;", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "cause", "<init>", "(Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "()Lcom/withpersona/sdk2/inquiry/network/core/InternalErrorInfo;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Error extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final InternalErrorInfo cause;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull InternalErrorInfo cause) {
                super(null);
                Intrinsics.checkNotNullParameter(cause, "cause");
                this.cause = cause;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final InternalErrorInfo getCause() {
                return this.cause;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.m30301c(this.cause, ((Error) other).cause);
            }

            public int hashCode() {
                return this.cause.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(cause=" + this.cause + ")";
            }
        }

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.n$c$b, reason: from toString */
        @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/n$c$b;", "Lcom/withpersona/sdk2/inquiry/internal/n$c;", "Lcom/withpersona/sdk2/inquiry/internal/j;", "nextState", "<init>", "(Lcom/withpersona/sdk2/inquiry/internal/j;)V", "currentState", BuildConfig.FLAVOR, "canReuseWorkflow", "a", "(Lcom/withpersona/sdk2/inquiry/internal/j;Z)Lcom/withpersona/sdk2/inquiry/internal/j;", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/withpersona/sdk2/inquiry/internal/j;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* data */ class Success extends c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            @NotNull
            public final AbstractC3251j nextState;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull AbstractC3251j nextState) {
                super(null);
                Intrinsics.checkNotNullParameter(nextState, "nextState");
                this.nextState = nextState;
            }

            @NotNull
            /* JADX INFO: renamed from: a */
            public final AbstractC3251j m17296a(@Nullable AbstractC3251j currentState, boolean canReuseWorkflow) {
                AbstractC3251j abstractC3251j = this.nextState;
                if (canReuseWorkflow && (abstractC3251j instanceof AbstractC3251j.UiStepRunning) && (currentState instanceof AbstractC3251j.UiStepRunning)) {
                    AbstractC3251j.UiStepRunning uiStepRunning = (AbstractC3251j.UiStepRunning) abstractC3251j;
                    AbstractC3251j.UiStepRunning uiStepRunning2 = (AbstractC3251j.UiStepRunning) currentState;
                    if (Intrinsics.m30301c(uiStepRunning.getStepName(), uiStepRunning2.getStepName())) {
                        return AbstractC3251j.UiStepRunning.m17212r(uiStepRunning, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, uiStepRunning2.getClientSideKey(), null, null, null, false, null, 2064383, null);
                    }
                }
                return abstractC3251j;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.m30301c(this.nextState, ((Success) other).nextState);
            }

            public int hashCode() {
                return this.nextState.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(nextState=" + this.nextState + ")";
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public c() {
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.n$d */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Ldv/i;", "Lcom/withpersona/sdk2/inquiry/internal/n$c;", BuildConfig.FLAVOR, "<anonymous>", "(Ldv/i;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.PollingWorker$run$1", m26366f = "PollingWorker.kt", m26367l = {52, 63, 142, 153, 160, 164, 170, 174}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC3922i<? super c>, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: A */
        public Object f13975A;

        /* JADX INFO: renamed from: B */
        public Object f13976B;

        /* JADX INFO: renamed from: C */
        public Object f13977C;

        /* JADX INFO: renamed from: D */
        public int f13978D;

        /* JADX INFO: renamed from: E */
        public long f13979E;

        /* JADX INFO: renamed from: F */
        public int f13980F;

        /* JADX INFO: renamed from: G */
        public /* synthetic */ Object f13981G;

        /* JADX INFO: renamed from: t */
        public Object f13983t;

        /* JADX INFO: renamed from: u */
        public Object f13984u;

        /* JADX INFO: renamed from: v */
        public Object f13985v;

        /* JADX INFO: renamed from: w */
        public Object f13986w;

        /* JADX INFO: renamed from: x */
        public Object f13987x;

        /* JADX INFO: renamed from: y */
        public Object f13988y;

        /* JADX INFO: renamed from: z */
        public Object f13989z;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.n$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f13990a;

            static {
                int[] iArr = new int[CheckInquiryResponse.PollingMode.values().length];
                try {
                    iArr[CheckInquiryResponse.PollingMode.Blocking.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CheckInquiryResponse.PollingMode.Background.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[CheckInquiryResponse.PollingMode.None.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f13990a = iArr;
            }
        }

        public d(InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            d dVar = C3255n.this.new d(interfaceC4681b);
            dVar.f13981G = obj;
            return dVar;
        }

        /* JADX WARN: Code duplicated, block: B:128:0x049e  */
        /* JADX WARN: Code duplicated, block: B:135:0x04e6  */
        /* JADX WARN: Code duplicated, block: B:137:0x04e9  */
        /* JADX WARN: Code duplicated, block: B:142:0x0524  */
        /* JADX WARN: Code duplicated, block: B:146:0x054d  */
        /* JADX WARN: Code duplicated, block: B:162:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:170:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:0x01a3 A[Catch: IOException -> 0x0190, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0190, blocks: (B:31:0x018a, B:37:0x01a3), top: B:170:0x018a }] */
        /* JADX WARN: Code duplicated, block: B:45:0x01ec  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:146:0x054d -> B:8:0x0048). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x056c -> B:26:0x014e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // gu.AbstractC6004a
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instruction units count: 1496
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.withpersona.sdk2.inquiry.internal.C3255n.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p638kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3922i<? super c> interfaceC3922i, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC3922i, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    public C3255n(@NotNull String sessionToken, @Nullable String str, @NotNull String inquiryId, @NotNull EnumC8933c0 pollingMode, @NotNull InquirySessionConfig inquirySessionConfig, boolean z10, @NotNull InterfaceC11868w service, @NotNull InterfaceC8127a deviceIdProvider, @NotNull C7334c sandboxFlags, @NotNull C10795i fallbackModeManager, @NotNull InterfaceC13915a fontDownloader, @NotNull C5995b themeManager, @NotNull C3266e inquiryApiHelper) {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Intrinsics.checkNotNullParameter(pollingMode, "pollingMode");
        Intrinsics.checkNotNullParameter(inquirySessionConfig, "inquirySessionConfig");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(deviceIdProvider, "deviceIdProvider");
        Intrinsics.checkNotNullParameter(sandboxFlags, "sandboxFlags");
        Intrinsics.checkNotNullParameter(fallbackModeManager, "fallbackModeManager");
        Intrinsics.checkNotNullParameter(fontDownloader, "fontDownloader");
        Intrinsics.checkNotNullParameter(themeManager, "themeManager");
        Intrinsics.checkNotNullParameter(inquiryApiHelper, "inquiryApiHelper");
        this.sessionToken = sessionToken;
        this.trackingEventsUrl = str;
        this.inquiryId = inquiryId;
        this.pollingMode = pollingMode;
        this.inquirySessionConfig = inquirySessionConfig;
        this.canReuseWorkflow = z10;
        this.service = service;
        this.deviceIdProvider = deviceIdProvider;
        this.sandboxFlags = sandboxFlags;
        this.fallbackModeManager = fallbackModeManager;
        this.fontDownloader = fontDownloader;
        this.themeManager = themeManager;
        this.inquiryApiHelper = inquiryApiHelper;
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: b */
    public boolean mo16663b(@NotNull InterfaceC7689j<?> interfaceC7689j) {
        return super.mo16663b(interfaceC7689j);
    }

    @Override // ls.InterfaceC7689j
    /* JADX INFO: renamed from: c */
    public boolean mo16664c(@NotNull InterfaceC7689j<?> otherWorker) {
        Intrinsics.checkNotNullParameter(otherWorker, "otherWorker");
        if (!(otherWorker instanceof C3255n)) {
            return false;
        }
        C3255n c3255n = (C3255n) otherWorker;
        return Intrinsics.m30301c(this.sessionToken, c3255n.sessionToken) && Intrinsics.m30301c(this.inquiryId, c3255n.inquiryId) && this.pollingMode == c3255n.pollingMode;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getInquiryId() {
        return this.inquiryId;
    }

    @NotNull
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @Override // ls.InterfaceC7689j
    @NotNull
    public InterfaceC3920h<c> run() {
        return C3924j.m20022w(new d(null));
    }
}
