package p093e3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialRequest;
import android.credentials.CreateCredentialResponse;
import android.credentials.Credential;
import android.credentials.CredentialManager;
import android.credentials.GetCredentialException;
import android.credentials.GetCredentialRequest;
import android.credentials.GetCredentialResponse;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.p017os.OutcomeReceiver;
import android.util.Log;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p120f3.AbstractC4868f;
import p120f3.AbstractC4876n;
import p120f3.C4873k;
import p120f3.C4880r;
import p208j3.C6724a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.d0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 ;2\u00020\u0001:\u00018B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JE\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00132\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u001d\u0010(\u001a\u00020#2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00100&H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020*2\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u0010/\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0003¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u0002012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010.\u001a\u000204H\u0003¢\u0006\u0004\b5\u00106R\u0016\u0010:\u001a\u0004\u0018\u0001078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, m29992d2 = {"Le3/d0;", "Le3/s;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Le3/k0;", "request", "Landroid/os/CancellationSignal;", "cancellationSignal", "Ljava/util/concurrent/Executor;", "executor", "Le3/p;", "Le3/l0;", "Lf3/n;", "callback", BuildConfig.FLAVOR, "onGetCredential", "(Landroid/content/Context;Le3/k0;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Le3/p;)V", "Le3/b;", "Le3/c;", "Lf3/f;", "onCreateCredential", "(Landroid/content/Context;Le3/b;Landroid/os/CancellationSignal;Ljava/util/concurrent/Executor;Le3/p;)V", "Landroid/credentials/GetCredentialException;", "error", "g", "(Landroid/credentials/GetCredentialException;)Lf3/n;", "Landroid/credentials/CreateCredentialException;", "f", "(Landroid/credentials/CreateCredentialException;)Lf3/f;", "Landroid/credentials/GetCredentialResponse;", Payload.RESPONSE, "e", "(Landroid/credentials/GetCredentialResponse;)Le3/l0;", BuildConfig.FLAVOR, "isAvailableOnDevice", "()Z", "Lkotlin/Function0;", "handleNullCredMan", "h", "(Lkotlin/jvm/functions/Function0;)Z", "Landroid/credentials/CreateCredentialRequest;", "c", "(Le3/b;Landroid/content/Context;)Landroid/credentials/CreateCredentialRequest;", "Landroid/credentials/CreateCredentialRequest$Builder;", "builder", "k", "(Le3/b;Landroid/credentials/CreateCredentialRequest$Builder;)V", "Landroid/credentials/GetCredentialRequest;", "d", "(Le3/k0;)Landroid/credentials/GetCredentialRequest;", "Landroid/credentials/GetCredentialRequest$Builder;", "l", "(Le3/k0;Landroid/credentials/GetCredentialRequest$Builder;)V", "Landroid/credentials/CredentialManager;", "a", "Landroid/credentials/CredentialManager;", "credentialManager", "b", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4018d0 implements InterfaceC4047s {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final CredentialManager credentialManager;

    /* JADX INFO: renamed from: e3.d0$b */
    @Metadata(m29991d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"e3/d0$b", "Landroid/os/OutcomeReceiver;", "Landroid/credentials/CreateCredentialResponse;", "Landroid/credentials/CreateCredentialException;", Payload.RESPONSE, BuildConfig.FLAVOR, "b", "(Landroid/credentials/CreateCredentialResponse;)V", "error", "a", "(Landroid/credentials/CreateCredentialException;)V", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class b implements OutcomeReceiver {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4041p<AbstractC4015c, AbstractC4868f> f16944a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC4013b f16945b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C4018d0 f16946c;

        public b(InterfaceC4041p<AbstractC4015c, AbstractC4868f> interfaceC4041p, AbstractC4013b abstractC4013b, C4018d0 c4018d0) {
            this.f16944a = interfaceC4041p;
            this.f16945b = abstractC4013b;
            this.f16946c = c4018d0;
        }

        /* JADX INFO: renamed from: a */
        public void m20300a(CreateCredentialException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            Log.i("CredManProvService", "CreateCredentialResponse error returned from framework");
            this.f16944a.mo20351a(this.f16946c.m20295f(error));
        }

        /* JADX INFO: renamed from: b */
        public void m20301b(CreateCredentialResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            Log.i("CredManProvService", "Create Result returned from framework: ");
            InterfaceC4041p<AbstractC4015c, AbstractC4868f> interfaceC4041p = this.f16944a;
            AbstractC4015c.Companion companion = AbstractC4015c.INSTANCE;
            String str = this.f16945b.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String();
            Bundle data = response.getData();
            Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
            interfaceC4041p.onResult(companion.m20286a(str, data));
        }

        public /* bridge */ /* synthetic */ void onError(Throwable th2) {
            m20300a(C4020e0.m20305a(th2));
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            m20301b(C4022f0.m20308a(obj));
        }
    }

    /* JADX INFO: renamed from: e3.d0$c */
    @Metadata(m29991d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"e3/d0$c", "Landroid/os/OutcomeReceiver;", "Landroid/credentials/GetCredentialResponse;", "Landroid/credentials/GetCredentialException;", Payload.RESPONSE, BuildConfig.FLAVOR, "b", "(Landroid/credentials/GetCredentialResponse;)V", "error", "a", "(Landroid/credentials/GetCredentialException;)V", "credentials_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class c implements OutcomeReceiver {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC4041p<C4034l0, AbstractC4876n> f16947a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4018d0 f16948b;

        public c(InterfaceC4041p<C4034l0, AbstractC4876n> interfaceC4041p, C4018d0 c4018d0) {
            this.f16947a = interfaceC4041p;
            this.f16948b = c4018d0;
        }

        /* JADX INFO: renamed from: a */
        public void m20302a(GetCredentialException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            Log.i("CredManProvService", "GetCredentialResponse error returned from framework");
            this.f16947a.mo20351a(this.f16948b.m20296g(error));
        }

        /* JADX INFO: renamed from: b */
        public void m20303b(GetCredentialResponse response) {
            Intrinsics.checkNotNullParameter(response, "response");
            Log.i("CredManProvService", "GetCredentialResponse returned from framework");
            this.f16947a.onResult(this.f16948b.m20294e(response));
        }

        public /* bridge */ /* synthetic */ void onError(Throwable th2) {
            m20302a(C4024g0.m20313a(th2));
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            m20303b(C4026h0.m20315a(obj));
        }
    }

    public C4018d0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.credentialManager = C4012a0.m20278a(context.getSystemService("credential"));
    }

    /* JADX INFO: renamed from: i */
    public static final Unit m20290i(InterfaceC4041p interfaceC4041p) {
        interfaceC4041p.mo20351a(new C4873k("Your device doesn't support credential manager"));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j */
    public static final Unit m20291j(InterfaceC4041p interfaceC4041p) {
        interfaceC4041p.mo20351a(new C4880r("Your device doesn't support credential manager"));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: c */
    public final CreateCredentialRequest m20292c(AbstractC4013b request, Context context) {
        C4060z.m20386a();
        CreateCredentialRequest.Builder alwaysSendAppInfoToProvider = C4059y.m20385a(request.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), C6724a.m28557a(request, context), request.getCandidateQueryData()).setIsSystemProviderRequired(request.getIsSystemProviderRequired()).setAlwaysSendAppInfoToProvider(true);
        Intrinsics.checkNotNullExpressionValue(alwaysSendAppInfoToProvider, "setAlwaysSendAppInfoToProvider(...)");
        m20298k(request, alwaysSendAppInfoToProvider);
        CreateCredentialRequest createCredentialRequestBuild = alwaysSendAppInfoToProvider.build();
        Intrinsics.checkNotNullExpressionValue(createCredentialRequestBuild, "build(...)");
        return createCredentialRequestBuild;
    }

    /* JADX INFO: renamed from: d */
    public final GetCredentialRequest m20293d(C4032k0 request) {
        C4055w.m20380a();
        GetCredentialRequest.Builder builderM20377a = C4051u.m20377a(C4032k0.INSTANCE.m20335a(request));
        for (AbstractC4045r abstractC4045r : request.m20327a()) {
            C4057x.m20384a();
            builderM20377a.addCredentialOption(C4053v.m20378a(abstractC4045r.getCom.appsflyer.sdk_base.referrer.Payload.TYPE java.lang.String(), abstractC4045r.getRequestData(), abstractC4045r.getCandidateQueryData()).setIsSystemProviderRequired(abstractC4045r.getIsSystemProviderRequired()).setAllowedProviders(abstractC4045r.m20357a()).build());
        }
        m20299l(request, builderM20377a);
        GetCredentialRequest getCredentialRequestBuild = builderM20377a.build();
        Intrinsics.checkNotNullExpressionValue(getCredentialRequestBuild, "build(...)");
        return getCredentialRequestBuild;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C4034l0 m20294e(@NotNull GetCredentialResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Credential credential = response.getCredential();
        Intrinsics.checkNotNullExpressionValue(credential, "getCredential(...)");
        AbstractC4035m.Companion companion = AbstractC4035m.INSTANCE;
        String type = credential.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        Bundle data = credential.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        return new C4034l0(companion.m20342b(type, data));
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final AbstractC4868f m20295f(@NotNull CreateCredentialException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        String type = error.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return C6724a.m28558b(type, error.getMessage());
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final AbstractC4876n m20296g(@NotNull GetCredentialException error) {
        Intrinsics.checkNotNullParameter(error, "error");
        String type = error.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return C6724a.m28559c(type, error.getMessage());
    }

    /* JADX INFO: renamed from: h */
    public final boolean m20297h(Function0<Unit> handleNullCredMan) {
        if (this.credentialManager != null) {
            return false;
        }
        handleNullCredMan.invoke();
        return true;
    }

    @Override // p093e3.InterfaceC4047s
    public boolean isAvailableOnDevice() {
        return Build.VERSION.SDK_INT >= 34 && this.credentialManager != null;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: k */
    public final void m20298k(AbstractC4013b request, CreateCredentialRequest.Builder builder) {
        if (request.getOrigin() != null) {
            builder.setOrigin(request.getOrigin());
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: l */
    public final void m20299l(C4032k0 request, GetCredentialRequest.Builder builder) {
        if (request.getOrigin() != null) {
            builder.setOrigin(request.getOrigin());
        }
    }

    @Override // p093e3.InterfaceC4047s
    public void onCreateCredential(@NotNull Context context, @NotNull AbstractC4013b request, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull final InterfaceC4041p<AbstractC4015c, AbstractC4868f> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (m20297h(new Function0() { // from class: e3.c0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4018d0.m20290i(callback);
            }
        })) {
            return;
        }
        b bVar = new b(callback, request, this);
        CredentialManager credentialManager = this.credentialManager;
        Intrinsics.checkNotNull(credentialManager);
        credentialManager.createCredential(context, m20292c(request, context), cancellationSignal, executor, bVar);
    }

    @Override // p093e3.InterfaceC4047s
    public void onGetCredential(@NotNull Context context, @NotNull C4032k0 request, @Nullable CancellationSignal cancellationSignal, @NotNull Executor executor, @NotNull final InterfaceC4041p<C4034l0, AbstractC4876n> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (m20297h(new Function0() { // from class: e3.b0
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4018d0.m20291j(callback);
            }
        })) {
            return;
        }
        c cVar = new c(callback, this);
        CredentialManager credentialManager = this.credentialManager;
        Intrinsics.checkNotNull(credentialManager);
        credentialManager.getCredential(context, m20293d(request), cancellationSignal, executor, cVar);
    }
}
