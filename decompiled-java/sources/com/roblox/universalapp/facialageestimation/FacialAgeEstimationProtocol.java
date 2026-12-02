package com.roblox.universalapp.facialageestimation;

import android.util.Log;
import androidx.annotation.Keep;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryBackend;
import com.roblox.protocols.telemetrybindingsplatforminterface.generated.TelemetryConfig;
import com.roblox.universalapp.facialageestimation.FacialAgeEstimationProtocol;
import java.lang.reflect.InvocationTargetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p135fn.C5266c;
import p204j.ActivityC6690b;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.collections.C7221p0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(m29991d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\tJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001c\u0010\tJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0015R\u0014\u0010\u001f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006,"}, m29992d2 = {"Lcom/roblox/universalapp/facialageestimation/FacialAgeEstimationProtocol;", "Landroidx/lifecycle/f;", "Lcom/roblox/universalapp/facialageestimation/a$a;", "<init>", "()V", BuildConfig.FLAVOR, "stateName", BuildConfig.FLAVOR, "logFAECounter", "(Ljava/lang/String;)V", BuildConfig.FLAVOR, "nativeListenerPtr", "setListener", "(J)V", BuildConfig.FLAVOR, "isAvailable", "()Z", "isInInquiryFlow", "inquiryId", "sessionToken", "startInquiry", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroidx/lifecycle/s;", "owner", "onCreate", "(Landroidx/lifecycle/s;)V", "onDestroy", "onComplete", "onCancel", "debugMessage", "onError", "TAG", "Ljava/lang/String;", "Ljava/lang/Long;", "Lcom/roblox/universalapp/facialageestimation/a;", "personaSdk", "Lcom/roblox/universalapp/facialageestimation/a;", "Z", "Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "faeCounter$delegate", "Lzt/h;", "getFaeCounter", "()Lcom/roblox/protocols/telemetrybindingsplatforminterface/generated/TelemetryConfig;", "faeCounter", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class FacialAgeEstimationProtocol implements InterfaceC0690f, InterfaceC3174a.a {

    @NotNull
    private static final String TAG = "FacialAgeEstimationProtocol";
    private static boolean isInInquiryFlow;

    @Nullable
    private static Long nativeListenerPtr;

    @Nullable
    private static InterfaceC3174a personaSdk;

    @NotNull
    public static final FacialAgeEstimationProtocol INSTANCE = new FacialAgeEstimationProtocol();

    /* JADX INFO: renamed from: faeCounter$delegate, reason: from kotlin metadata */
    @NotNull
    private static final InterfaceC13940h faeCounter = C13941i.m52686a(new Function0() { // from class: um.a
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FacialAgeEstimationProtocol.faeCounter_delegate$lambda$0();
        }
    });

    private FacialAgeEstimationProtocol() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TelemetryConfig faeCounter_delegate$lambda$0() {
        C5266c c5266c = C5266c.f20809a;
        C5266c.a aVar = new C5266c.a("fae_counter", C7221p0.m30227c(TelemetryBackend.COUNTER));
        aVar.mo24358b(2025, 10, 23);
        aVar.mo24357a("Facial age estimation related counters");
        return aVar.m24377d();
    }

    private final TelemetryConfig getFaeCounter() {
        return (TelemetryConfig) faeCounter.getValue();
    }

    private final void logFAECounter(String stateName) {
        TelemetryConfig faeCounter2 = getFaeCounter();
        C5266c c5266c = C5266c.f20809a;
        C5266c.b bVar = new C5266c.b();
        bVar.mo24362c("state", stateName);
        C5266c.m24374g(faeCounter2, bVar.m24388l(), 0.0d, 4, null);
    }

    @Keep
    public final boolean isAvailable() {
        return personaSdk != null;
    }

    public final boolean isInInquiryFlow() {
        return isInInquiryFlow;
    }

    @Override // com.roblox.universalapp.facialageestimation.InterfaceC3174a.a
    public void onCancel(@NotNull String inquiryId) {
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Log.i(TAG, "Inquiry canceled: " + inquiryId);
        isInInquiryFlow = false;
        Long l10 = nativeListenerPtr;
        if (l10 != null) {
            JNIInquiryResultListener.onCancel(l10.longValue(), inquiryId);
            INSTANCE.logFAECounter("fae_inquiry_canceled");
        } else {
            logFAECounter("fae_null_native_listener");
            Log.e(TAG, "Native listener pointer is null");
        }
    }

    @Override // com.roblox.universalapp.facialageestimation.InterfaceC3174a.a
    public void onComplete(@NotNull String inquiryId) {
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Log.i(TAG, "Inquiry completed: " + inquiryId);
        isInInquiryFlow = false;
        Long l10 = nativeListenerPtr;
        if (l10 != null) {
            JNIInquiryResultListener.onComplete(l10.longValue(), inquiryId);
            INSTANCE.logFAECounter("fae_inquiry_completed");
        } else {
            Log.e(TAG, "Native listener pointer is null");
            logFAECounter("fae_null_native_listener");
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        ActivityC6690b activityC6690b = owner instanceof ActivityC6690b ? (ActivityC6690b) owner : null;
        if (activityC6690b == null) {
            return;
        }
        try {
            Object objNewInstance = Class.forName("com.roblox.client.personasdk.PersonaActivityResultLauncher").getConstructor(null).newInstance(null);
            Intrinsics.m30302d(objNewInstance, "null cannot be cast to non-null type com.roblox.universalapp.facialageestimation.PersonaSdk");
            InterfaceC3174a interfaceC3174a = (InterfaceC3174a) objNewInstance;
            interfaceC3174a.onActivityCreated(activityC6690b);
            personaSdk = interfaceC3174a;
        } catch (Exception e10) {
            if (e10 instanceof ClassNotFoundException) {
                Log.e(TAG, "Class not found: " + e10.getMessage());
                return;
            }
            if (e10 instanceof NoSuchMethodException) {
                Log.e(TAG, "No such method: " + e10.getMessage());
                return;
            }
            if ((e10 instanceof IllegalAccessException) || (e10 instanceof InvocationTargetException) || (e10 instanceof InstantiationException)) {
                Log.e(TAG, "Failed to create PersonaActivityResultLauncher instance: " + e10.getMessage());
                return;
            }
            Log.e(TAG, "Unknown error: " + e10.getMessage());
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        personaSdk = null;
        isInInquiryFlow = false;
    }

    @Override // com.roblox.universalapp.facialageestimation.InterfaceC3174a.a
    public void onError(@NotNull String inquiryId, @NotNull String debugMessage) {
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Intrinsics.checkNotNullParameter(debugMessage, "debugMessage");
        Log.e(TAG, "Inquiry error: " + inquiryId + ", debug message: " + debugMessage);
        isInInquiryFlow = false;
        Long l10 = nativeListenerPtr;
        if (l10 == null) {
            logFAECounter("fae_null_native_listener");
        } else {
            JNIInquiryResultListener.onError(l10.longValue(), inquiryId, debugMessage);
            INSTANCE.logFAECounter("fae_inquiry_error");
        }
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onPause(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onPause(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onResume(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onResume(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStart(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStart(interfaceC0716s);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public /* bridge */ void onStop(@NotNull InterfaceC0716s interfaceC0716s) {
        super.onStop(interfaceC0716s);
    }

    @Keep
    public final void setListener(long nativeListenerPtr2) {
        nativeListenerPtr = Long.valueOf(nativeListenerPtr2);
    }

    @Keep
    public final void startInquiry(@NotNull String inquiryId, @NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(inquiryId, "inquiryId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        InterfaceC3174a interfaceC3174a = personaSdk;
        if (interfaceC3174a != null) {
            isInInquiryFlow = true;
            FacialAgeEstimationProtocol facialAgeEstimationProtocol = INSTANCE;
            interfaceC3174a.launchInquiry(inquiryId, sessionToken, facialAgeEstimationProtocol);
            facialAgeEstimationProtocol.logFAECounter("fae_launch_inquiry");
            return;
        }
        Log.e(TAG, "PersonaSdk is not initialized");
        Long l10 = nativeListenerPtr;
        if (l10 != null) {
            JNIInquiryResultListener.onError(l10.longValue(), inquiryId, "PersonaSdk is not initialized");
        } else {
            logFAECounter("fae_null_native_listener");
            Log.e(TAG, "Native listener pointer is null");
        }
        logFAECounter("fae_sdk_not_initialized");
    }
}
