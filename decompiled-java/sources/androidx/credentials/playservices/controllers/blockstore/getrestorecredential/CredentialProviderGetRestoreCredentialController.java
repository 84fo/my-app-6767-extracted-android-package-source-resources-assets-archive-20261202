package androidx.credentials.playservices.controllers.blockstore.getrestorecredential;

import android.content.Context;
import android.os.CancellationSignal;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.credentials.playservices.controllers.CredentialProviderController;
import androidx.credentials.playservices.controllers.blockstore.getrestorecredential.CredentialProviderGetRestoreCredentialController;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093e3.AbstractC4035m;
import p093e3.AbstractC4045r;
import p093e3.C4032k0;
import p093e3.C4034l0;
import p093e3.C4044q0;
import p093e3.InterfaceC4041p;
import p120f3.AbstractC4876n;
import p120f3.C4879q;
import p120f3.C4881s;
import p153g9.C5773e;
import p153g9.C5775g;
import p153g9.C5777i;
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
@Metadata(m29991d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u00002 \u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001B\u000f\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\u00022\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Landroidx/credentials/playservices/controllers/blockstore/getrestorecredential/CredentialProviderGetRestoreCredentialController;", "Landroidx/credentials/playservices/controllers/CredentialProviderController;", "Le3/k0;", "Lg9/e;", "Lg9/g;", "Le3/l0;", "Lf3/n;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "request", "Le3/p;", "callback", "Ljava/util/concurrent/Executor;", "executor", "Landroid/os/CancellationSignal;", "cancellationSignal", BuildConfig.FLAVOR, "invokePlayServices", "(Le3/k0;Le3/p;Ljava/util/concurrent/Executor;Landroid/os/CancellationSignal;)V", "convertRequestToPlayServices", "(Le3/k0;)Lg9/e;", Payload.RESPONSE, "convertResponseToCredentialManager", "(Lg9/g;)Le3/l0;", "Landroid/content/Context;", "credentials-play-services-auth_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class CredentialProviderGetRestoreCredentialController extends CredentialProviderController<C4032k0, C5773e, C5775g, C4034l0, AbstractC4876n> {

    @NotNull
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CredentialProviderGetRestoreCredentialController(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokePlayServices$lambda$4(CredentialProviderGetRestoreCredentialController credentialProviderGetRestoreCredentialController, CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p interfaceC4041p, C5775g c5775g) {
        try {
            Intrinsics.checkNotNull(c5775g);
            final C4034l0 c4034l0ConvertResponseToCredentialManager = credentialProviderGetRestoreCredentialController.convertResponseToCredentialManager(c5775g);
            CredentialProviderController.INSTANCE.m2542xd7d57380(cancellationSignal, new Function0() { // from class: m3.h
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CredentialProviderGetRestoreCredentialController.invokePlayServices$lambda$4$lambda$1(executor, interfaceC4041p, c4034l0ConvertResponseToCredentialManager);
                }
            });
        } catch (Exception e10) {
            CredentialProviderController.INSTANCE.m2542xd7d57380(cancellationSignal, new Function0() { // from class: m3.i
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return CredentialProviderGetRestoreCredentialController.invokePlayServices$lambda$4$lambda$3(executor, interfaceC4041p, e10);
                }
            });
        }
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokePlayServices$lambda$4$lambda$1(Executor executor, final InterfaceC4041p interfaceC4041p, final C4034l0 c4034l0) {
        executor.execute(new Runnable() { // from class: m3.e
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC4041p.onResult(c4034l0);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokePlayServices$lambda$4$lambda$3(Executor executor, final InterfaceC4041p interfaceC4041p, final Exception exc) {
        executor.execute(new Runnable() { // from class: m3.d
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetRestoreCredentialController.invokePlayServices$lambda$4$lambda$3$lambda$2(interfaceC4041p, exc);
            }
        });
        return Unit.f28062a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokePlayServices$lambda$4$lambda$3$lambda$2(InterfaceC4041p interfaceC4041p, Exception exc) {
        interfaceC4041p.mo20351a(exc instanceof C4881s ? (AbstractC4876n) exc : new C4879q(exc.getMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, f3.q] */
    /* JADX WARN: Type inference failed for: r1v5, types: [T, f3.q] */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, f3.q] */
    public static final void invokePlayServices$lambda$8(CancellationSignal cancellationSignal, final Executor executor, final InterfaceC4041p interfaceC4041p, Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        final C7250c0 c7250c0 = new C7250c0();
        c7250c0.f28156a = new C4879q("Get restore credential failed for unknown reason, failure: " + e10.getMessage());
        if (e10 instanceof C7481b) {
            C7481b c7481b = (C7481b) e10;
            if (c7481b.m31188b() == 40201) {
                c7250c0.f28156a = new C4879q("The restore credential internal service had a failure, failure: " + e10.getMessage());
            } else {
                c7250c0.f28156a = new C4879q("The restore credential service failed with unsupported status code, failure: " + e10.getMessage() + ", status code: " + c7481b.m31188b());
            }
        }
        CredentialProviderController.INSTANCE.m2542xd7d57380(cancellationSignal, new Function0() { // from class: m3.f
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CredentialProviderGetRestoreCredentialController.invokePlayServices$lambda$8$lambda$7(executor, interfaceC4041p, c7250c0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokePlayServices$lambda$8$lambda$7(Executor executor, final InterfaceC4041p interfaceC4041p, final C7250c0 c7250c0) {
        executor.execute(new Runnable() { // from class: m3.g
            @Override // java.lang.Runnable
            public final void run() {
                CredentialProviderGetRestoreCredentialController.invokePlayServices$lambda$8$lambda$7$lambda$6(interfaceC4041p, c7250c0);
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
    public C5773e convertRequestToPlayServices(@NotNull C4032k0 request) {
        AbstractC4045r abstractC4045r;
        Intrinsics.checkNotNullParameter(request, "request");
        Iterator<AbstractC4045r> it = request.m20327a().iterator();
        do {
            abstractC4045r = null;
            if (!it.hasNext()) {
                break;
            }
        } while (!(it.next() instanceof C4044q0));
        Intrinsics.m30319u("credentialOption");
        return new C5773e(abstractC4045r.getRequestData());
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    @NotNull
    public C4034l0 convertResponseToCredentialManager(@NotNull C5775g response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return new C4034l0(AbstractC4035m.INSTANCE.m20342b("androidx.credentials.TYPE_RESTORE_CREDENTIAL", response.getResponseBundle()));
    }

    @Override // androidx.credentials.playservices.controllers.CredentialProviderController
    public void invokePlayServices(@NotNull C4032k0 request, @NotNull final InterfaceC4041p<C4034l0, AbstractC4876n> callback, @NotNull final Executor executor, @Nullable final CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(executor, "executor");
        if (CredentialProviderPlayServicesImpl.INSTANCE.cancellationReviewer$credentials_play_services_auth_release(cancellationSignal)) {
            return;
        }
        Task<C5775g> taskMo25972c = C5777i.m25971a(this.context).mo25972c(convertRequestToPlayServices(request));
        final Function1 function1 = new Function1() { // from class: m3.a
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CredentialProviderGetRestoreCredentialController.invokePlayServices$lambda$4(this.f29805a, cancellationSignal, executor, callback, (C5775g) obj);
            }
        };
        taskMo25972c.mo12263g(new InterfaceC11284g() { // from class: m3.b
            @Override // p457tb.InterfaceC11284g
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        }).mo12261e(new InterfaceC11282f() { // from class: m3.c
            @Override // p457tb.InterfaceC11282f
            public final void onFailure(Exception exc) {
                CredentialProviderGetRestoreCredentialController.invokePlayServices$lambda$8(cancellationSignal, executor, callback, exc);
            }
        });
    }
}
