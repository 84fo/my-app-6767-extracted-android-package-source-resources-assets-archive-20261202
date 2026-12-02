package androidx.credentials.playservices.controllers;

import android.content.Intent;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.credentials.playservices.controllers.ResponseUtils;
import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093e3.C4034l0;
import p093e3.InterfaceC4041p;
import p120f3.AbstractC4876n;
import p120f3.C4879q;
import p323o3.C9086a;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m29992d2 = {"Landroidx/credentials/playservices/controllers/ResponseUtils;", BuildConfig.FLAVOR, "<init>", "()V", "Companion", "credentials-play-services-auth_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class ResponseUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "GetCredentialController";

    @Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m29992d2 = {"Landroidx/credentials/playservices/controllers/ResponseUtils$Companion;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "uniqueRequestCode", "resultCode", "Landroid/content/Intent;", "data", "Ljava/util/concurrent/Executor;", "executor", "Le3/p;", "Le3/l0;", "Lf3/n;", "callback", "Landroid/os/CancellationSignal;", "cancellationSignal", BuildConfig.FLAVOR, "handleGetCredentialResponse", "(IILandroid/content/Intent;Ljava/util/concurrent/Executor;Le3/p;Landroid/os/CancellationSignal;)V", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "credentials-play-services-auth_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleGetCredentialResponse$lambda$0(CancellationSignal cancellationSignal, Function0 f10) {
            Intrinsics.checkNotNullParameter(f10, "f");
            CredentialProviderController.INSTANCE.m2542xd7d57380(cancellationSignal, f10);
            return Unit.f28062a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleGetCredentialResponse$lambda$2(Executor executor, final InterfaceC4041p interfaceC4041p, final AbstractC4876n e10) {
            Intrinsics.checkNotNullParameter(e10, "e");
            executor.execute(new Runnable() { // from class: k3.m
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC4041p.mo20351a(e10);
                }
            });
            return Unit.f28062a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleGetCredentialResponse$lambda$4(Executor executor, final InterfaceC4041p interfaceC4041p) {
            executor.execute(new Runnable() { // from class: k3.e
                @Override // java.lang.Runnable
                public final void run() {
                    ResponseUtils.Companion.handleGetCredentialResponse$lambda$4$lambda$3(interfaceC4041p);
                }
            });
            return Unit.f28062a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void handleGetCredentialResponse$lambda$4$lambda$3(InterfaceC4041p interfaceC4041p) {
            interfaceC4041p.mo20351a(new C4879q("No provider data returned."));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleGetCredentialResponse$lambda$6(Executor executor, final InterfaceC4041p interfaceC4041p, final C4034l0 c4034l0) {
            executor.execute(new Runnable() { // from class: k3.g
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC4041p.onResult(c4034l0);
                }
            });
            return Unit.f28062a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit handleGetCredentialResponse$lambda$8(Executor executor, final InterfaceC4041p interfaceC4041p, final AbstractC4876n abstractC4876n) {
            executor.execute(new Runnable() { // from class: k3.f
                @Override // java.lang.Runnable
                public final void run() {
                    ResponseUtils.Companion.handleGetCredentialResponse$lambda$8$lambda$7(interfaceC4041p, abstractC4876n);
                }
            });
            return Unit.f28062a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void handleGetCredentialResponse$lambda$8$lambda$7(InterfaceC4041p interfaceC4041p, AbstractC4876n abstractC4876n) {
            if (abstractC4876n == null) {
                abstractC4876n = new C4879q("No provider data returned");
            }
            interfaceC4041p.mo20351a(abstractC4876n);
        }

        public final void handleGetCredentialResponse(int uniqueRequestCode, int resultCode, @Nullable Intent data, @NotNull final Executor executor, @NotNull final InterfaceC4041p<C4034l0, AbstractC4876n> callback, @Nullable CancellationSignal cancellationSignal) {
            Intrinsics.checkNotNullParameter(executor, "executor");
            Intrinsics.checkNotNullParameter(callback, "callback");
            CredentialProviderBaseController.Companion companion = CredentialProviderBaseController.INSTANCE;
            if (uniqueRequestCode != companion.m2538xa2b31783()) {
                Log.w(ResponseUtils.TAG, "Returned request code " + companion.m2538xa2b31783() + " which  does not match what was given " + uniqueRequestCode);
                return;
            }
            CredentialProviderController.Companion companion2 = CredentialProviderController.INSTANCE;
            if (companion2.m2545x7474352d(resultCode, new Function2() { // from class: k3.h
                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ResponseUtils.Companion.handleGetCredentialResponse$lambda$0((CancellationSignal) obj, (Function0) obj2);
                }
            }, new Function1() { // from class: k3.i
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ResponseUtils.Companion.handleGetCredentialResponse$lambda$2(executor, callback, (AbstractC4876n) obj);
                }
            }, cancellationSignal)) {
                return;
            }
            if (data == null) {
                companion2.m2542xd7d57380(cancellationSignal, new Function0() { // from class: k3.j
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ResponseUtils.Companion.handleGetCredentialResponse$lambda$4(executor, callback);
                    }
                });
                return;
            }
            C9086a.Companion companion3 = C9086a.INSTANCE;
            final C4034l0 c4034l0M37147d = companion3.m37147d(data);
            if (c4034l0M37147d != null) {
                companion2.m2542xd7d57380(cancellationSignal, new Function0() { // from class: k3.k
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ResponseUtils.Companion.handleGetCredentialResponse$lambda$6(executor, callback, c4034l0M37147d);
                    }
                });
            } else {
                final AbstractC4876n abstractC4876nM37146c = companion3.m37146c(data);
                companion2.m2542xd7d57380(cancellationSignal, new Function0() { // from class: k3.l
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ResponseUtils.Companion.handleGetCredentialResponse$lambda$8(executor, callback, abstractC4876nM37146c);
                    }
                });
            }
        }

        private Companion() {
        }
    }

    public static final void handleGetCredentialResponse(int i10, int i11, @Nullable Intent intent, @NotNull Executor executor, @NotNull InterfaceC4041p<C4034l0, AbstractC4876n> interfaceC4041p, @Nullable CancellationSignal cancellationSignal) {
        INSTANCE.handleGetCredentialResponse(i10, i11, intent, executor, interfaceC4041p, cancellationSignal);
    }
}
