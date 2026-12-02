package com.roblox.protocols.externalidentity;

import android.content.Intent;
import android.os.SystemClock;
import androidx.annotation.Keep;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import bi.C1336h;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.externalidentity.ExternalIdentityHandler;
import com.roblox.protocols.externalidentityplatforminterface.generated.ExternalIdentityCapabilities;
import com.roblox.protocols.externalidentityplatforminterface.generated.ExternalIdentityProofType;
import com.roblox.protocols.externalidentityplatforminterface.generated.ExternalIdentityProvider;
import com.roblox.protocols.externalidentityplatforminterface.generated.ExternalIdentityRequest;
import com.roblox.protocols.externalidentityplatforminterface.generated.ExternalIdentityResult;
import com.roblox.protocols.externalidentityplatforminterface.generated.ExternalIdentityStatus;
import com.roblox.protocols.externalidentityplatforminterface.generated.IExternalIdentityCoreListener;
import com.roblox.protocols.externalidentityplatforminterface.generated.IPlatformExternalIdentity;
import com.roblox.universalapp.linking.JNIWebLoginProtocol;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.C1063z2;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p204j.ActivityC6690b;
import p340ok.C9716l;
import p597yl.C13291f;
import p597yl.InterfaceC13286a;
import p598ym.C13298g;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.C7285d;
import tm.AbstractC11407g;
import tm.C11401a;
import tm.C11404d;
import tm.C11406f;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u001f\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJK\u0010#\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b%\u0010\u001dJS\u0010'\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u000f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u0004J\u001f\u0010-\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b-\u0010\u001dJ\u000f\u0010.\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u0010/J\u0017\u00103\u001a\u00020\f2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\f2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b5\u00104J\u0017\u00106\u001a\u00020\f2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b6\u00104J\u0017\u00107\u001a\u00020\f2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b7\u00104J\u0017\u00108\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b8\u0010\u0015J\u001f\u0010;\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b=\u0010\u0015R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u0010B\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010O\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010Q\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010PR(\u0010S\u001a\u00020R8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\bS\u0010T\u0012\u0004\bY\u0010\u0004\u001a\u0004\bU\u0010V\"\u0004\bW\u0010X¨\u0006Z"}, m29992d2 = {"Lcom/roblox/protocols/externalidentity/ExternalIdentityHandler;", "Landroidx/lifecycle/f;", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/IPlatformExternalIdentity;", "<init>", "()V", BuildConfig.FLAVOR, "url", BuildConfig.FLAVOR, "onAppleRedirectReceived", "(Ljava/lang/String;)Z", "Lj/b;", "foregroundActivity", BuildConfig.FLAVOR, "bringHostToFront", "(Lj/b;)V", BuildConfig.FLAVOR, "operationId", "idToken", "onGoogleProofSuccess", "(JLjava/lang/String;)V", "onAppleDismissedWithoutRedirect", "(J)V", "errorClassName", "onAppleLaunchFailed", "onGoogleProofCancelled", "onGoogleProofError", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProvider;", "provider", "beginInFlight", "(JLcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProvider;)V", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityStatus;", "status", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProofType;", "proofType", "errorClass", "completeInFlight", "(JLcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProvider;Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityStatus;Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProofType;Ljava/lang/String;Ljava/lang/String;)V", "cancelInFlight", "durationMs", "emitProofResult", "(JLcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProvider;Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityStatus;JLcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProofType;Ljava/lang/String;Ljava/lang/String;)V", "inFlightDurationMs", "()J", "clearInFlightTrackers", "abortInFlightProof", "reportUnavailable", "isGoogleSignInAvailable", "()Z", "isAppleSignInAvailable", "Landroidx/lifecycle/s;", "owner", "onCreate", "(Landroidx/lifecycle/s;)V", "onResume", "onPause", "onDestroy", "getCapabilities", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityRequest;", "request", "acquireProof", "(JLcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityRequest;)V", "cancel", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/IExternalIdentityCoreListener;", "core", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/IExternalIdentityCoreListener;", "Ljava/lang/ref/WeakReference;", "activityWeakRef", "Ljava/lang/ref/WeakReference;", "Lav/p0;", "scope", "Lav/p0;", "Lav/d2;", "runningJob", "Lav/d2;", "Ltm/d;", "appleSession", "Ltm/d;", "inFlightProofProvider", "Lcom/roblox/protocols/externalidentityplatforminterface/generated/ExternalIdentityProvider;", "inFlightOperationId", "Ljava/lang/Long;", "inFlightStartedAtElapsedMs", "Lyl/a;", "eventReporter", "Lyl/a;", "getEventReporter$universalapp_googleProdRelease", "()Lyl/a;", "setEventReporter$universalapp_googleProdRelease", "(Lyl/a;)V", "getEventReporter$universalapp_googleProdRelease$annotations", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class ExternalIdentityHandler extends IPlatformExternalIdentity implements InterfaceC0690f {

    @Nullable
    private static WeakReference<ActivityC6690b> activityWeakRef;

    @Nullable
    private static C11404d appleSession;

    @Nullable
    private static IExternalIdentityCoreListener core;

    @Nullable
    private static Long inFlightOperationId;

    @Nullable
    private static ExternalIdentityProvider inFlightProofProvider;

    @Nullable
    private static Long inFlightStartedAtElapsedMs;

    @Nullable
    private static InterfaceC0965d2 runningJob;

    @NotNull
    public static final ExternalIdentityHandler INSTANCE = new ExternalIdentityHandler();

    @NotNull
    private static final InterfaceC1021p0 scope = C1025q0.m5911a(C1063z2.m5969b(null, 1, null).plus(C0979g1.m5663c().getImmediate()));

    @NotNull
    private static InterfaceC13286a eventReporter = C13291f.f48640a;

    /* JADX INFO: renamed from: com.roblox.protocols.externalidentity.ExternalIdentityHandler$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class C3144a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12764a;

        static {
            int[] iArr = new int[ExternalIdentityProvider.values().length];
            try {
                iArr[ExternalIdentityProvider.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ExternalIdentityProvider.APPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12764a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.roblox.protocols.externalidentity.ExternalIdentityHandler$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.roblox.protocols.externalidentity.ExternalIdentityHandler$acquireProof$1", m26366f = "ExternalIdentityHandler.kt", m26367l = {103}, m26368m = "invokeSuspend", m26369v = 1)
    public static final class C3145b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f12765t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ ActivityC6690b f12766u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ ExternalIdentityRequest f12767v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ long f12768w;

        /* JADX INFO: renamed from: com.roblox.protocols.externalidentity.ExternalIdentityHandler$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ long f12769a;

            public a(long j10) {
                this.f12769a = j10;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC11407g abstractC11407g, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (!Intrinsics.m30301c(abstractC11407g, AbstractC11407g.c.f41982a)) {
                    if (Intrinsics.m30301c(abstractC11407g, AbstractC11407g.a.f41980a)) {
                        ExternalIdentityHandler.INSTANCE.onGoogleProofCancelled(this.f12769a);
                    } else if (abstractC11407g instanceof AbstractC11407g.Error) {
                        ExternalIdentityHandler.INSTANCE.onGoogleProofError(this.f12769a, ((AbstractC11407g.Error) abstractC11407g).getErrorName());
                    } else {
                        if (!(abstractC11407g instanceof AbstractC11407g.Success)) {
                            throw new C13944l();
                        }
                        ExternalIdentityHandler.INSTANCE.onGoogleProofSuccess(this.f12769a, ((AbstractC11407g.Success) abstractC11407g).getIdToken());
                    }
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3145b(ActivityC6690b activityC6690b, ExternalIdentityRequest externalIdentityRequest, long j10, InterfaceC4681b<? super C3145b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f12766u = activityC6690b;
            this.f12767v = externalIdentityRequest;
            this.f12768w = j10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3145b(this.f12766u, this.f12767v, this.f12768w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3145b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f12765t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                C11406f c11406f = new C11406f(this.f12766u);
                String nonce = this.f12767v.getNonce();
                Intrinsics.checkNotNullExpressionValue(nonce, "getNonce(...)");
                InterfaceC3920h<AbstractC11407g> interfaceC3920hM44566c = c11406f.m44566c(nonce);
                a aVar = new a(this.f12768w);
                this.f12765t = 1;
                if (interfaceC3920hM44566c.collect(aVar, this) == objM24843e) {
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
    }

    private ExternalIdentityHandler() {
    }

    private final void abortInFlightProof() {
        Long l10 = inFlightOperationId;
        ExternalIdentityProvider externalIdentityProvider = inFlightProofProvider;
        if (l10 != null && externalIdentityProvider != null) {
            cancelInFlight(l10.longValue(), externalIdentityProvider);
            return;
        }
        InterfaceC0965d2 interfaceC0965d2 = runningJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        runningJob = null;
        clearInFlightTrackers();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit acquireProof$lambda$1(long j10) {
        INSTANCE.onAppleDismissedWithoutRedirect(j10);
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit acquireProof$lambda$2(long j10, String errorClassName) {
        Intrinsics.checkNotNullParameter(errorClassName, "errorClassName");
        INSTANCE.onAppleLaunchFailed(j10, errorClassName);
        return Unit.f28062a;
    }

    private final void beginInFlight(long operationId, ExternalIdentityProvider provider) {
        inFlightOperationId = Long.valueOf(operationId);
        inFlightProofProvider = provider;
        inFlightStartedAtElapsedMs = Long.valueOf(SystemClock.elapsedRealtime());
        eventReporter.mo50757b(provider);
    }

    public static final void bringHostToFront(@NotNull ActivityC6690b foregroundActivity) {
        ActivityC6690b activityC6690b;
        Intrinsics.checkNotNullParameter(foregroundActivity, "foregroundActivity");
        WeakReference<ActivityC6690b> weakReference = activityWeakRef;
        if (weakReference == null || (activityC6690b = weakReference.get()) == null || activityC6690b.isFinishing() || activityC6690b.isDestroyed()) {
            return;
        }
        Intent intentAddFlags = new Intent(foregroundActivity, activityC6690b.getClass()).addFlags(603979776);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        foregroundActivity.startActivity(intentAddFlags);
    }

    private final void cancelInFlight(long operationId, ExternalIdentityProvider provider) {
        emitProofResult$default(this, operationId, provider, ExternalIdentityStatus.CANCELLED, inFlightDurationMs(), null, null, null, 112, null);
        InterfaceC0965d2 interfaceC0965d2 = runningJob;
        if (interfaceC0965d2 != null) {
            InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
        }
        runningJob = null;
        clearInFlightTrackers();
    }

    private final void clearInFlightTrackers() {
        C11404d c11404d = appleSession;
        if (c11404d != null) {
            c11404d.m44555e();
        }
        appleSession = null;
        inFlightProofProvider = null;
        inFlightOperationId = null;
        inFlightStartedAtElapsedMs = null;
    }

    private final void completeInFlight(long operationId, ExternalIdentityProvider provider, ExternalIdentityStatus status, ExternalIdentityProofType proofType, String errorClass, String idToken) {
        emitProofResult(operationId, provider, status, inFlightDurationMs(), proofType, errorClass, idToken);
        runningJob = null;
        clearInFlightTrackers();
    }

    public static /* synthetic */ void completeInFlight$default(ExternalIdentityHandler externalIdentityHandler, long j10, ExternalIdentityProvider externalIdentityProvider, ExternalIdentityStatus externalIdentityStatus, ExternalIdentityProofType externalIdentityProofType, String str, String str2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            externalIdentityProofType = null;
        }
        if ((i10 & 16) != 0) {
            str = null;
        }
        if ((i10 & 32) != 0) {
            str2 = null;
        }
        externalIdentityHandler.completeInFlight(j10, externalIdentityProvider, externalIdentityStatus, externalIdentityProofType, str, str2);
    }

    private final void emitProofResult(long operationId, ExternalIdentityProvider provider, ExternalIdentityStatus status, long durationMs, ExternalIdentityProofType proofType, String errorClass, String idToken) {
        eventReporter.mo50756a(provider, C13291f.f48640a.m50765j(status), errorClass, durationMs);
        IExternalIdentityCoreListener iExternalIdentityCoreListener = core;
        if (iExternalIdentityCoreListener != null) {
            iExternalIdentityCoreListener.onProofResult(operationId, new ExternalIdentityResult(provider, status, proofType, errorClass), idToken);
        }
    }

    public static /* synthetic */ void emitProofResult$default(ExternalIdentityHandler externalIdentityHandler, long j10, ExternalIdentityProvider externalIdentityProvider, ExternalIdentityStatus externalIdentityStatus, long j11, ExternalIdentityProofType externalIdentityProofType, String str, String str2, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            externalIdentityProofType = null;
        }
        if ((i10 & 32) != 0) {
            str = null;
        }
        if ((i10 & 64) != 0) {
            str2 = null;
        }
        externalIdentityHandler.emitProofResult(j10, externalIdentityProvider, externalIdentityStatus, j11, externalIdentityProofType, str, str2);
    }

    public static /* synthetic */ void getEventReporter$universalapp_googleProdRelease$annotations() {
    }

    private final long inFlightDurationMs() {
        Long l10 = inFlightStartedAtElapsedMs;
        if (l10 == null) {
            return 0L;
        }
        return C7285d.m30409d(SystemClock.elapsedRealtime() - l10.longValue(), 0L);
    }

    private final boolean isAppleSignInAvailable() {
        return C1336h.m7066a().mo7188R1();
    }

    private final boolean isGoogleSignInAvailable() {
        ActivityC6690b activityC6690b;
        WeakReference<ActivityC6690b> weakReference = activityWeakRef;
        return ((weakReference == null || (activityC6690b = weakReference.get()) == null) ? false : C9716l.m38934b(activityC6690b)) && C1336h.m7066a().mo7419x5();
    }

    private final void onAppleDismissedWithoutRedirect(long operationId) {
        Long l10 = inFlightOperationId;
        if (l10 != null && l10.longValue() == operationId && inFlightProofProvider == ExternalIdentityProvider.APPLE) {
            cancel(operationId);
        }
    }

    private final void onAppleLaunchFailed(long operationId, String errorClassName) {
        Long l10 = inFlightOperationId;
        if (l10 != null && l10.longValue() == operationId) {
            ExternalIdentityProvider externalIdentityProvider = inFlightProofProvider;
            ExternalIdentityProvider externalIdentityProvider2 = ExternalIdentityProvider.APPLE;
            if (externalIdentityProvider != externalIdentityProvider2) {
                return;
            }
            completeInFlight$default(this, operationId, externalIdentityProvider2, ExternalIdentityStatus.FAILED, null, errorClassName, null, 40, null);
        }
    }

    public static final boolean onAppleRedirectReceived(@Nullable String url) {
        Long l10 = inFlightOperationId;
        ExternalIdentityProvider externalIdentityProvider = inFlightProofProvider;
        if (l10 == null || externalIdentityProvider != ExternalIdentityProvider.APPLE) {
            return false;
        }
        if (url == null || url.length() == 0 || !JNIWebLoginProtocol.maybeHandleColdStartProtocolLaunch(url)) {
            completeInFlight$default(INSTANCE, l10.longValue(), externalIdentityProvider, ExternalIdentityStatus.FAILED, null, "Apple sign in failed or missing ticket", null, 40, null);
            return true;
        }
        C13298g.m50776G().m50800m(url);
        completeInFlight$default(INSTANCE, l10.longValue(), externalIdentityProvider, ExternalIdentityStatus.SUCCESS, ExternalIdentityProofType.SESSIONESTABLISHED, null, null, 48, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGoogleProofCancelled(long operationId) {
        Long l10 = inFlightOperationId;
        if (l10 != null && l10.longValue() == operationId) {
            completeInFlight$default(this, operationId, ExternalIdentityProvider.GOOGLE, ExternalIdentityStatus.CANCELLED, null, null, null, 56, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGoogleProofError(long operationId, String errorClassName) {
        Long l10 = inFlightOperationId;
        if (l10 != null && l10.longValue() == operationId) {
            completeInFlight$default(this, operationId, ExternalIdentityProvider.GOOGLE, ExternalIdentityStatus.FAILED, null, errorClassName, null, 40, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGoogleProofSuccess(long operationId, String idToken) {
        Long l10 = inFlightOperationId;
        if (l10 != null && l10.longValue() == operationId) {
            completeInFlight$default(this, operationId, ExternalIdentityProvider.GOOGLE, ExternalIdentityStatus.SUCCESS, ExternalIdentityProofType.IDTOKEN, null, idToken, 16, null);
        }
    }

    private final void reportUnavailable(long operationId, ExternalIdentityProvider provider) {
        emitProofResult$default(this, operationId, provider, ExternalIdentityStatus.UNAVAILABLE, 0L, null, null, null, 112, null);
    }

    @Override // com.roblox.protocols.externalidentityplatforminterface.generated.IPlatformExternalIdentity
    public void acquireProof(long operationId, @NotNull ExternalIdentityRequest request) {
        ActivityC6690b activityC6690b;
        Intrinsics.checkNotNullParameter(request, "request");
        WeakReference<ActivityC6690b> weakReference = activityWeakRef;
        if (weakReference == null || (activityC6690b = weakReference.get()) == null) {
            ExternalIdentityProvider provider = request.getProvider();
            Intrinsics.checkNotNullExpressionValue(provider, "getProvider(...)");
            reportUnavailable(operationId, provider);
            return;
        }
        abortInFlightProof();
        ExternalIdentityProvider provider2 = request.getProvider();
        int i10 = provider2 == null ? -1 : C3144a.f12764a[provider2.ordinal()];
        if (i10 == 1) {
            if (!isGoogleSignInAvailable()) {
                ExternalIdentityProvider provider3 = request.getProvider();
                Intrinsics.checkNotNullExpressionValue(provider3, "getProvider(...)");
                reportUnavailable(operationId, provider3);
                return;
            } else {
                ExternalIdentityProvider provider4 = request.getProvider();
                Intrinsics.checkNotNullExpressionValue(provider4, "getProvider(...)");
                beginInFlight(operationId, provider4);
                runningJob = C0997k.m5804d(scope, null, null, new C3145b(activityC6690b, request, operationId, null), 3, null);
                return;
            }
        }
        if (i10 != 2) {
            throw new C13944l();
        }
        if (!isAppleSignInAvailable()) {
            ExternalIdentityProvider provider5 = request.getProvider();
            Intrinsics.checkNotNullExpressionValue(provider5, "getProvider(...)");
            reportUnavailable(operationId, provider5);
        } else {
            ExternalIdentityProvider provider6 = request.getProvider();
            Intrinsics.checkNotNullExpressionValue(provider6, "getProvider(...)");
            beginInFlight(operationId, provider6);
            C11404d c11404d = new C11404d(operationId, new C11401a(activityC6690b), scope, new Function1() { // from class: yl.b
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ExternalIdentityHandler.acquireProof$lambda$1(((Long) obj).longValue());
                }
            }, new Function2() { // from class: yl.c
                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ExternalIdentityHandler.acquireProof$lambda$2(((Long) obj).longValue(), (String) obj2);
                }
            });
            appleSession = c11404d;
            c11404d.m44561k(request.getBrowserStartUrl());
        }
    }

    @Override // com.roblox.protocols.externalidentityplatforminterface.generated.IPlatformExternalIdentity
    public void cancel(long operationId) {
        ExternalIdentityProvider externalIdentityProvider = inFlightProofProvider;
        Long l10 = inFlightOperationId;
        if (l10 == null || l10.longValue() != operationId || externalIdentityProvider == null) {
            return;
        }
        cancelInFlight(operationId, externalIdentityProvider);
    }

    @Override // com.roblox.protocols.externalidentityplatforminterface.generated.IPlatformExternalIdentity
    public void getCapabilities(long operationId) {
        ExternalIdentityCapabilities externalIdentityCapabilities = new ExternalIdentityCapabilities(isGoogleSignInAvailable(), isAppleSignInAvailable());
        IExternalIdentityCoreListener iExternalIdentityCoreListener = core;
        if (iExternalIdentityCoreListener != null) {
            iExternalIdentityCoreListener.onCapabilitiesResult(operationId, externalIdentityCapabilities);
        }
    }

    @NotNull
    public final InterfaceC13286a getEventReporter$universalapp_googleProdRelease() {
        return eventReporter;
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        core = IExternalIdentityCoreListener.setPlatformImpl(this);
        ActivityC6690b activityC6690b = owner instanceof ActivityC6690b ? (ActivityC6690b) owner : null;
        if (activityC6690b != null) {
            activityWeakRef = new WeakReference<>(activityC6690b);
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Long l10 = inFlightOperationId;
        ExternalIdentityProvider externalIdentityProvider = inFlightProofProvider;
        if (l10 == null || externalIdentityProvider == null) {
            InterfaceC0965d2 interfaceC0965d2 = runningJob;
            if (interfaceC0965d2 != null) {
                InterfaceC0965d2.a.m5621a(interfaceC0965d2, null, 1, null);
            }
            runningJob = null;
        } else {
            cancelInFlight(l10.longValue(), externalIdentityProvider);
        }
        core = null;
        WeakReference<ActivityC6690b> weakReference = activityWeakRef;
        if (weakReference != null) {
            weakReference.clear();
        }
        activityWeakRef = null;
        clearInFlightTrackers();
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onPause(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C11404d c11404d = appleSession;
        if (c11404d != null) {
            c11404d.m44558h();
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onResume(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C11404d c11404d = appleSession;
        if (c11404d != null) {
            c11404d.m44559i();
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStart(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStart(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStop(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStop(interfaceC0716s);
    }

    public final void setEventReporter$universalapp_googleProdRelease(@NotNull InterfaceC13286a interfaceC13286a) {
        Intrinsics.checkNotNullParameter(interfaceC13286a, "<set-?>");
        eventReporter = interfaceC13286a;
    }
}
