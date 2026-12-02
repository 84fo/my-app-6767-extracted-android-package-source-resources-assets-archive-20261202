package androidx.credentials.playservices.controllers.blockstore.createrestorecredential;

import android.content.Context;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import androidx.credentials.playservices.controllers.blockstore.createrestorecredential.CredentialProviderCreateRestoreCredentialController;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093e3.AbstractC4015c;
import p093e3.C4031k;
import p093e3.C4033l;
import p093e3.InterfaceC4041p;
import p120f3.AbstractC4868f;
import p120f3.C4872j;
import p147g3.C5602d;
import p153g9.C5769a;
import p153g9.C5771c;
import p153g9.C5777i;
import p187i3.C6411a;
import p187i3.C6412b;
import p268l9.C7481b;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Landroidx/credentials/playservices/controllers/blockstore/createrestorecredential/CredentialProviderCreateRestoreCredentialController;", "Landroidx/credentials/playservices/controllers/CredentialProviderController;", "Le3/k;", "Lg9/a;", "Lg9/c;", "Le3/c;", "Lf3/f;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "request", "Le3/p;", "callback", "Ljava/util/concurrent/Executor;", "executor", "Landroid/os/CancellationSignal;", "cancellationSignal", BuildConfig.FLAVOR, "invokePlayServices", "(Le3/k;Le3/p;Ljava/util/concurrent/Executor;Landroid/os/CancellationSignal;)V", "convertRequestToPlayServices", "(Le3/k;)Lg9/a;", Payload.RESPONSE, "convertResponseToCredentialManager", "(Lg9/c;)Le3/c;", "Landroid/content/Context;", "credentials-play-services-auth_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class CredentialProviderCreateRestoreCredentialController extends CredentialProviderController<C4031k, C5769a, C5771c, AbstractC4015c, AbstractC4868f> {

    @NotNull
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderCreateRestoreCredentialController(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokePlayServices$lambda$4(CredentialProviderCreateRestoreCredentialController credentialProviderCreateRestoreCredentialController, CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p interfaceC4041p, C5771c c5771c) {
        try {
            Intrinsics.checkNotNull(c5771c);
            final AbstractC4015c abstractC4015cConvertResponseToCredentialManager = credentialProviderCreateRestoreCredentialController.convertResponseToCredentialManager(c5771c);
            CredentialProviderController.INSTANCE.m2542xd7d57380(cancellationSignal, new Function0() { // from class: l3.c
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CredentialProviderCreateRestoreCredentialController.invokePlayServices$lambda$4$lambda$1(executor, interfaceC4041p, abstractC4015cConvertResponseToCredentialManager);
                }
            });
        } catch (Exception e10) {
            CredentialProviderController.INSTANCE.m2542xd7d57380(cancellationSignal, new Function0() { // from class: l3.d
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CredentialProviderCreateRestoreCredentialController.invokePlayServices$lambda$4$lambda$3(executor, interfaceC4041p, e10);
                }
            });
        }
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokePlayServices$lambda$4$lambda$1(Executor executor, final InterfaceC4041p interfaceC4041p, final AbstractC4015c abstractC4015c) {
        executor.execute(new Runnable() { // from class: l3.a
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC4041p.onResult(abstractC4015c);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokePlayServices$lambda$4$lambda$3(Executor executor, final InterfaceC4041p interfaceC4041p, final Exception exc) {
        executor.execute(new Runnable() { // from class: l3.e
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreateRestoreCredentialController.invokePlayServices$lambda$4$lambda$3$lambda$2(interfaceC4041p, exc);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokePlayServices$lambda$4$lambda$3$lambda$2(InterfaceC4041p interfaceC4041p, Exception exc) {
        interfaceC4041p.mo20351a(new C4872j(exc.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, f3.j] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, f3.j] */
    /* JADX WARN: Type inference failed for: r1v6, types: [T, i3.a] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, f3.j] */
    /* JADX WARN: Type inference failed for: r8v6, types: [T, i3.b] */
    public static final void invokePlayServices$lambda$8(CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p interfaceC4041p, Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        final C7250c0 c7250c0 = new C7250c0();
        c7250c0.f28156a = new C4872j("Create restore credential failed for unknown reason, failure: " + e10.getMessage());
        if (e10 instanceof C7481b) {
            C7481b c7481b = (C7481b) e10;
            switch (c7481b.m31188b()) {
                case 40201:
                    c7250c0.f28156a = new C4872j("The restore credential internal service had a failure, failure: " + e10.getMessage());
                    break;
                case 40202:
                    c7250c0.f28156a = new C6411a(new C5602d(), "The request did not match the fido spec, failure: " + e10.getMessage());
                    break;
                case 40203:
                    c7250c0.f28156a = new C6412b("E2ee is not available on the device. Check whether the backup and screen lock are enabled.");
                    break;
                default:
                    c7250c0.f28156a = new C4872j("The restore credential service failed with unsupported status code, failure: " + e10.getMessage() + ", status code: " + c7481b.m31188b());
                    break;
            }
        }
        CredentialProviderController.INSTANCE.m2542xd7d57380(cancellationSignal, new Function0() { // from class: l3.i
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialProviderCreateRestoreCredentialController.invokePlayServices$lambda$8$lambda$7(executor, interfaceC4041p, c7250c0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokePlayServices$lambda$8$lambda$7(Executor executor, final InterfaceC4041p interfaceC4041p, final C7250c0 c7250c0) {
        executor.execute(new Runnable() { // from class: l3.b
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderCreateRestoreCredentialController.invokePlayServices$lambda$8$lambda$7$lambda$6(interfaceC4041p, c7250c0);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokePlayServices$lambda$8$lambda$7$lambda$6(InterfaceC4041p interfaceC4041p, C7250c0 c7250c0) {
        interfaceC4041p.mo20351a(c7250c0.f28156a);
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    @NotNull
    public C5769a convertRequestToPlayServices(@NotNull C4031k request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new C5769a(request.getCredentialData());
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    @NotNull
    public AbstractC4015c convertResponseToCredentialManager(@NotNull C5771c response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return C4033l.INSTANCE.m20336a(response.getResponseBundle());
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public void invokePlayServices(@NotNull C4031k request, @NotNull final InterfaceC4041p<AbstractC4015c, AbstractC4868f> callback, @NotNull final Executor executor, @Nullable final CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(executor, "executor");
        if (CredentialProviderPlayServicesImpl.INSTANCE.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        Task<C5771c> taskMo25973m = C5777i.m25971a(this.context).mo25973m(convertRequestToPlayServices(request));
        final Function1 function1 = new Function1() { // from class: l3.f
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CredentialProviderCreateRestoreCredentialController.invokePlayServices$lambda$4(this.f28545a, cancellationSignal, executor, callback, (C5771c) obj);
            }
        };
        taskMo25973m.mo12263g(new InterfaceC11284g() { // from class: l3.g
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        }).mo12261e(new InterfaceC11282f() { // from class: l3.h
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                CredentialProviderCreateRestoreCredentialController.invokePlayServices$lambda$8(cancellationSignal, executor, callback, exc);
            }
        });
    }
}
