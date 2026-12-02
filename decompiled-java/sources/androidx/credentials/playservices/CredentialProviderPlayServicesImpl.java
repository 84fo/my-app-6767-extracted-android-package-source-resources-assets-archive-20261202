package androidx.credentials.playservices;

import android.content.Context;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import androidx.credentials.playservices.controllers.blockstore.createrestorecredential.CredentialProviderCreateRestoreCredentialController;
import androidx.credentials.playservices.controllers.blockstore.getrestorecredential.CredentialProviderGetRestoreCredentialController;
import androidx.credentials.playservices.controllers.identityauth.beginsignin.CredentialProviderBeginSignInController;
import androidx.credentials.playservices.controllers.identityauth.createpassword.CredentialProviderCreatePasswordController;
import androidx.credentials.playservices.controllers.identityauth.createpublickeycredential.CredentialProviderCreatePublicKeyCredentialController;
import androidx.credentials.playservices.controllers.identityauth.getsigninintent.CredentialProviderGetSignInIntentController;
import androidx.credentials.playservices.controllers.identitycredentials.createdigitalcredential.CreateDigitalCredentialController;
import androidx.credentials.playservices.controllers.identitycredentials.createpasswordcredential.CreatePasswordCredentialController;
import androidx.credentials.playservices.controllers.identitycredentials.createpublickeycredential.CreatePublicKeyCredentialController;
import androidx.credentials.playservices.controllers.identitycredentials.getcredential.GetCredentialController;
import androidx.credentials.playservices.controllers.identitycredentials.getdigitalcredential.CredentialProviderGetDigitalCredentialController;
import androidx.credentials.playservices.controllers.identitycredentials.signalcredentialstate.SignalCredentialStateController;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p010a9.C0118f;
import p093e3.AbstractC4013b;
import p093e3.AbstractC4015c;
import p093e3.AbstractC4045r;
import p093e3.AbstractC4056w0;
import p093e3.C4011a;
import p093e3.C4019e;
import p093e3.C4023g;
import p093e3.C4027i;
import p093e3.C4031k;
import p093e3.C4032k0;
import p093e3.C4034l0;
import p093e3.C4038n0;
import p093e3.C4044q0;
import p093e3.C4048s0;
import p093e3.C4058x0;
import p093e3.InterfaceC4041p;
import p093e3.InterfaceC4047s;
import p120f3.AbstractC4863a;
import p120f3.AbstractC4868f;
import p120f3.AbstractC4876n;
import p120f3.C4864b;
import p120f3.C4865c;
import p120f3.C4871i;
import p120f3.C4878p;
import p162h3.AbstractC6091f;
import p196ic.C6493c;
import p242k9.C7038b;
import p242k9.C7044e;
import p268l9.C7481b;
import p456ta.C11232c;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ?\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016JE\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00172\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0010H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJE\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u001c2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u0010H\u0017¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0015\u0010\"\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010$J?\u0010%\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0016¢\u0006\u0004\b%\u0010\u0016J3\u0010)\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020&2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0\u0010H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R(\u0010-\u001a\u00020,8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b-\u0010.\u0012\u0004\b3\u00104\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00066"}, m29992d2 = {"Landroidx/credentials/playservices/CredentialProviderPlayServicesImpl;", "Le3/s;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "minApkVersion", "isGooglePlayServicesAvailable", "(Landroid/content/Context;I)I", "Le3/a;", "request", "Landroid/os/CancellationSignal;", "cancellationSignal", "Ljava/util/concurrent/Executor;", "executor", "Le3/p;", "Ljava/lang/Void;", "Lf3/a;", "callback", BuildConfig.FLAVOR, "runFallbackClearCredFlow", "(Le3/a;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Le3/p;)V", "Le3/k0;", "Le3/l0;", "Lf3/n;", "onGetCredential", "(Landroid/content/Context;Le3/k0;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Le3/p;)V", "Le3/b;", "Le3/c;", "Lf3/f;", "onCreateCredential", "(Landroid/content/Context;Le3/b;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Le3/p;)V", BuildConfig.FLAVOR, "isAvailableOnDevice", "()Z", "(I)Z", "onClearCredential", "Le3/w0;", "Le3/x0;", "Lh3/f;", "onSignalCredentialState", "(Le3/w0;Ljava/util/concurrent/Executor;Le3/p;)V", "Landroid/content/Context;", "Lk9/e;", "googleApiAvailability", "Lk9/e;", "getGoogleApiAvailability", "()Lk9/e;", "setGoogleApiAvailability", "(Lk9/e;)V", "getGoogleApiAvailability$annotations", "()V", "Companion", "credentials-play-services-auth_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class CredentialProviderPlayServicesImpl implements InterfaceC4047s {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;

    @NotNull
    private static final String TAG = "PlayServicesImpl";

    @NotNull
    private final Context context;

    @NotNull
    private C7044e googleApiAvailability;

    @Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0015\u0010\u0013J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0017\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u001c8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001eR\u0014\u0010 \u001a\u00020\u001c8\u0006X\u0087T¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0014\u0010!\u001a\u00020\u001c8\u0006X\u0087T¢\u0006\u0006\n\u0004\b!\u0010\u001e¨\u0006\""}, m29992d2 = {"Landroidx/credentials/playservices/CredentialProviderPlayServicesImpl$Companion;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/os/CancellationSignal;", "cancellationSignal", "Lkotlin/Function0;", BuildConfig.FLAVOR, "callback", "cancellationReviewerWithCallback$credentials_play_services_auth_release", "(Landroid/os/CancellationSignal;Lkotlin/jvm/functions/Function0;)V", "cancellationReviewerWithCallback", BuildConfig.FLAVOR, "cancellationReviewer$credentials_play_services_auth_release", "(Landroid/os/CancellationSignal;)Z", "cancellationReviewer", "Le3/k0;", "request", "isGetSignInIntentRequest$credentials_play_services_auth_release", "(Le3/k0;)Z", "isGetSignInIntentRequest", "isGetRestoreCredentialRequest$credentials_play_services_auth_release", "isGetRestoreCredentialRequest", "isDigitalCredentialRequest$credentials_play_services_auth_release", "isDigitalCredentialRequest", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", BuildConfig.FLAVOR, "MIN_GMS_APK_VERSION", "I", "PRE_U_MIN_GMS_APK_VERSION", "MIN_GMS_APK_VERSION_RESTORE_CRED", "MIN_GMS_APK_VERSION_DIGITAL_CRED", "credentials-play-services-auth_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean cancellationReviewer$credentials_play_services_auth_release(@Nullable CancellationSignal cancellationSignal) {
            if (cancellationSignal == null) {
                Log.i(CredentialProviderPlayServicesImpl.TAG, "No cancellationSignal found");
                return false;
            }
            if (!cancellationSignal.isCanceled()) {
                return false;
            }
            Log.i(CredentialProviderPlayServicesImpl.TAG, "the flow has been canceled");
            return true;
        }

        /* JADX INFO: renamed from: cancellationReviewerWithCallback$credentials_play_services_auth_release */
        public final void m2532xee23955a(@Nullable CancellationSignal cancellationSignal, @NotNull Function0<Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
                return;
            }
            callback.invoke();
        }

        /* JADX INFO: renamed from: isDigitalCredentialRequest$credentials_play_services_auth_release */
        public final boolean m2533x5c80d6a3(@NotNull C4032k0 request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Iterator<AbstractC4045r> it = request.m20327a().iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C4038n0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: isGetRestoreCredentialRequest$credentials_play_services_auth_release */
        public final boolean m2534xf9cbe037(@NotNull C4032k0 request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Iterator<AbstractC4045r> it = request.m20327a().iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C4044q0) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isGetSignInIntentRequest$credentials_play_services_auth_release(@NotNull C4032k0 request) {
            Intrinsics.checkNotNullParameter(request, "request");
            Iterator<AbstractC4045r> it = request.m20327a().iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C6493c) {
                    return true;
                }
            }
            return false;
        }

        private Companion() {
        }
    }

    public CredentialProviderPlayServicesImpl(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        C7044e c7044eM29535o = C7044e.m29535o();
        Intrinsics.checkNotNullExpressionValue(c7044eM29535o, "getInstance(...)");
        this.googleApiAvailability = c7044eM29535o;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    private final int isGooglePlayServicesAvailable(Context context, int minApkVersion) {
        return this.googleApiAvailability.mo29541h(context, minApkVersion);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClearCredential$lambda$10(CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p interfaceC4041p, Boolean bool) {
        INSTANCE.m2532xee23955a(cancellationSignal, new Function0() { // from class: androidx.credentials.playservices.m
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialProviderPlayServicesImpl.onClearCredential$lambda$10$lambda$9(executor, interfaceC4041p);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClearCredential$lambda$10$lambda$9(Executor executor, final InterfaceC4041p interfaceC4041p) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.n
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC4041p.onResult(null);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, f3.c] */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, f3.c] */
    public static final void onClearCredential$lambda$14(CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p interfaceC4041p, Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        Log.w(TAG, "Clearing restore credential failed", e10);
        final C7250c0 c7250c0 = new C7250c0();
        c7250c0.f28156a = new C4865c("Clear restore credential failed for unknown reason.");
        if ((e10 instanceof C7481b) && ((C7481b) e10).m31188b() == 40201) {
            c7250c0.f28156a = new C4865c("The restore credential internal service had a failure.");
        }
        INSTANCE.m2532xee23955a(cancellationSignal, new Function0() { // from class: androidx.credentials.playservices.p
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13(executor, interfaceC4041p, c7250c0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClearCredential$lambda$14$lambda$13(Executor executor, final InterfaceC4041p interfaceC4041p, final C7250c0 c7250c0) {
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.g
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$14$lambda$13$lambda$12(interfaceC4041p, c7250c0);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$14$lambda$13$lambda$12(InterfaceC4041p interfaceC4041p, C7250c0 c7250c0) {
        interfaceC4041p.mo20351a(c7250c0.f28156a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClearCredential$lambda$17(CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p interfaceC4041p, C11232c c11232c) {
        INSTANCE.m2532xee23955a(cancellationSignal, new Function0() { // from class: androidx.credentials.playservices.c
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialProviderPlayServicesImpl.onClearCredential$lambda$17$lambda$16(executor, interfaceC4041p);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClearCredential$lambda$17$lambda$16(Executor executor, final InterfaceC4041p interfaceC4041p) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.b
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC4041p.onResult(null);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$19(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, C4011a c4011a, CancellationSignal cancellationSignal, Executor executor, InterfaceC4041p interfaceC4041p, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(c4011a, cancellationSignal, executor, interfaceC4041p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClearCredential$lambda$7(Executor executor, final InterfaceC4041p interfaceC4041p) {
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.d
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$7$lambda$6(interfaceC4041p);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClearCredential$lambda$7$lambda$6(InterfaceC4041p interfaceC4041p) {
        interfaceC4041p.mo20351a(new C4864b("clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateCredential$lambda$5(Executor executor, final InterfaceC4041p interfaceC4041p) {
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.o
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5$lambda$4(interfaceC4041p);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateCredential$lambda$5$lambda$4(InterfaceC4041p interfaceC4041p) {
        interfaceC4041p.mo20351a(new C4871i("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onGetCredential$lambda$1(Executor executor, final InterfaceC4041p interfaceC4041p) {
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.t
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$1$lambda$0(interfaceC4041p);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$1$lambda$0(InterfaceC4041p interfaceC4041p) {
        interfaceC4041p.mo20351a(new C4878p("this device requires a Google Play Services update for the given feature to be supported"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onGetCredential$lambda$3(Executor executor, final InterfaceC4041p interfaceC4041p) {
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.r
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderPlayServicesImpl.onGetCredential$lambda$3$lambda$2(interfaceC4041p);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGetCredential$lambda$3$lambda$2(InterfaceC4041p interfaceC4041p) {
        interfaceC4041p.mo20351a(new C4878p("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private final void runFallbackClearCredFlow(C4011a request, final CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p<Void, AbstractC4863a> callback) {
        Task<Void> taskMo416s = C0118f.m403b(this.context).mo416s();
        final Function1 function1 = new Function1() { // from class: androidx.credentials.playservices.h
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22(cancellationSignal, executor, callback, (Void) obj);
            }
        };
        taskMo416s.mo12263g(new InterfaceC11284g() { // from class: androidx.credentials.playservices.i
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        }).mo12261e(new InterfaceC11282f() { // from class: androidx.credentials.playservices.j
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27(this.f2477a, cancellationSignal, executor, callback, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runFallbackClearCredFlow$lambda$22(CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p interfaceC4041p, Void r10) {
        INSTANCE.m2532xee23955a(cancellationSignal, new Function0() { // from class: androidx.credentials.playservices.s
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$22$lambda$21(executor, interfaceC4041p);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runFallbackClearCredFlow$lambda$22$lambda$21(Executor executor, final InterfaceC4041p interfaceC4041p) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.e
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC4041p.onResult(null);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p interfaceC4041p, final Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        INSTANCE.m2532xee23955a(cancellationSignal, new Function0() { // from class: androidx.credentials.playservices.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(e10, executor, interfaceC4041p);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25(final Exception exc, Executor executor, final InterfaceC4041p interfaceC4041p) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new Runnable() { // from class: androidx.credentials.playservices.q
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(interfaceC4041p, exc);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runFallbackClearCredFlow$lambda$27$lambda$26$lambda$25$lambda$24(InterfaceC4041p interfaceC4041p, Exception exc) {
        interfaceC4041p.mo20351a(new C4865c(exc.getMessage()));
    }

    @NotNull
    public final C7044e getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    @Override // p093e3.InterfaceC4047s
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    public void onClearCredential(@NotNull C4011a request, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC4041p<Void, AbstractC4863a> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!INSTANCE.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            throw null;
        }
    }

    @Override // p093e3.InterfaceC4047s
    public void onCreateCredential(@NotNull Context context, @NotNull AbstractC4013b request, @Nullable CancellationSignal cancellationSignal, @NotNull final Executor executor, @NotNull final InterfaceC4041p<AbstractC4015c, AbstractC4868f> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Companion companion = INSTANCE;
        if (companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        if (request instanceof C4023g) {
            if (isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                CreatePasswordCredentialController.INSTANCE.getInstance(context).invokePlayServices((C4023g) request, callback, executor, cancellationSignal);
                return;
            } else {
                CredentialProviderCreatePasswordController.INSTANCE.getInstance(context).invokePlayServices((C4023g) request, callback, executor, cancellationSignal);
                return;
            }
        }
        if (request instanceof C4027i) {
            if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
                C4027i c4027i = (C4027i) request;
                if (!c4027i.getIsConditional()) {
                    CredentialProviderCreatePublicKeyCredentialController.INSTANCE.getInstance(context).invokePlayServices(c4027i, callback, executor, cancellationSignal);
                    return;
                }
            }
            CreatePublicKeyCredentialController.INSTANCE.getInstance(context).invokePlayServices((C4027i) request, callback, executor, cancellationSignal);
            return;
        }
        if (!(request instanceof C4031k)) {
            if (!(request instanceof C4019e)) {
                throw new UnsupportedOperationException("Create Credential request is unsupported, not password or publickeycredential");
            }
            new CreateDigitalCredentialController(context).invokePlayServices((C4019e) request, callback, executor, cancellationSignal);
        } else if (isAvailableOnDevice(MIN_GMS_APK_VERSION_RESTORE_CRED)) {
            new CredentialProviderCreateRestoreCredentialController(context).invokePlayServices((C4031k) request, callback, executor, cancellationSignal);
        } else {
            companion.m2532xee23955a(cancellationSignal, new Function0() { // from class: androidx.credentials.playservices.k
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CredentialProviderPlayServicesImpl.onCreateCredential$lambda$5(executor, callback);
                }
            });
        }
    }

    @Override // p093e3.InterfaceC4047s
    public /* bridge */ /* synthetic */ void onGetCredential(@NotNull Context context, @NotNull C4048s0 c4048s0, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC4041p interfaceC4041p) {
        super.onGetCredential(context, c4048s0, cancellationSignal, executor, (InterfaceC4041p<C4034l0, AbstractC4876n>) interfaceC4041p);
    }

    @Override // p093e3.InterfaceC4047s
    public /* bridge */ /* synthetic */ void onPrepareCredential(@NotNull C4032k0 c4032k0, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull InterfaceC4041p interfaceC4041p) {
        super.onPrepareCredential(c4032k0, cancellationSignal, executor, interfaceC4041p);
    }

    public void onSignalCredentialState(@NotNull AbstractC4056w0 request, @NotNull Executor executor, @NotNull InterfaceC4041p<C4058x0, AbstractC6091f> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CredentialProviderController.invokePlayServices$default(SignalCredentialStateController.INSTANCE.getInstance(this.context), request, callback, executor, null, 8, null);
    }

    public final void setGoogleApiAvailability(@NotNull C7044e c7044e) {
        Intrinsics.checkNotNullParameter(c7044e, "<set-?>");
        this.googleApiAvailability = c7044e;
    }

    public final boolean isAvailableOnDevice(int minApkVersion) {
        int iIsGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, minApkVersion);
        boolean z10 = iIsGooglePlayServicesAvailable == 0;
        if (!z10) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new C7038b(iIsGooglePlayServicesAvailable));
        }
        return z10;
    }

    @Override // p093e3.InterfaceC4047s
    public void onGetCredential(@NotNull Context context, @NotNull C4032k0 request, @Nullable CancellationSignal cancellationSignal, @NotNull final Executor executor, @NotNull final InterfaceC4041p<C4034l0, AbstractC4876n> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Companion companion = INSTANCE;
        if (companion.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        if (companion.m2533x5c80d6a3(request)) {
            if (isAvailableOnDevice(MIN_GMS_APK_VERSION_DIGITAL_CRED)) {
                new CredentialProviderGetDigitalCredentialController(context).invokePlayServices(request, callback, executor, cancellationSignal);
                return;
            } else {
                companion.m2532xee23955a(cancellationSignal, new Function0() { // from class: androidx.credentials.playservices.a
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CredentialProviderPlayServicesImpl.onGetCredential$lambda$1(executor, callback);
                    }
                });
                return;
            }
        }
        if (companion.m2534xf9cbe037(request)) {
            if (isAvailableOnDevice(MIN_GMS_APK_VERSION_RESTORE_CRED)) {
                new CredentialProviderGetRestoreCredentialController(context).invokePlayServices(request, callback, executor, cancellationSignal);
                return;
            } else {
                companion.m2532xee23955a(cancellationSignal, new Function0() { // from class: androidx.credentials.playservices.l
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CredentialProviderPlayServicesImpl.onGetCredential$lambda$3(executor, callback);
                    }
                });
                return;
            }
        }
        if (isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
            new GetCredentialController(context).invokePlayServices(request, callback, executor, cancellationSignal);
        } else if (companion.isGetSignInIntentRequest$credentials_play_services_auth_release(request)) {
            new CredentialProviderGetSignInIntentController(context).invokePlayServices(request, callback, executor, cancellationSignal);
        } else {
            new CredentialProviderBeginSignInController(context).invokePlayServices(request, callback, executor, cancellationSignal);
        }
    }
}
