package sl;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.p637lifecycle.InterfaceC0690f;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import com.google.android.gms.tasks.Task;
import com.roblox.protocols.appagesignalsplatforminterface.generated.AppAgeSignalsPlatformError;
import com.roblox.protocols.appagesignalsplatforminterface.generated.AppAgeSignalsPlatformSuccess;
import com.roblox.protocols.appagesignalsplatforminterface.generated.AppAgeSignalsProvider;
import com.roblox.protocols.appagesignalsplatforminterface.generated.IAppAgeSignalsCore;
import com.roblox.protocols.appagesignalsplatforminterface.generated.IPlatformAppAgeSignals;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p340ok.C9721q;
import p417rd.AbstractC10666e;
import p417rd.C10662a;
import p417rd.C10664c;
import p417rd.C10665d;
import p417rd.InterfaceC10663b;
import p457tb.InterfaceC11282f;
import p457tb.InterfaceC11284g;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sl.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u00020\u00152\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m29992d2 = {"Lsl/d;", "Landroidx/lifecycle/f;", "Lcom/roblox/protocols/appagesignalsplatforminterface/generated/IPlatformAppAgeSignals;", "<init>", "()V", "Landroidx/lifecycle/s;", "owner", BuildConfig.FLAVOR, "onCreate", "(Landroidx/lifecycle/s;)V", "onDestroy", BuildConfig.FLAVOR, "getAgeSignal", "()Z", "isAgeSignalAvailable", "Lrd/e;", "result", "Ljava/util/HashMap;", BuildConfig.FLAVOR, "d", "(Lrd/e;)Ljava/util/HashMap;", BuildConfig.FLAVOR, "status", "j", "(I)Ljava/lang/String;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "e", "(Ljava/lang/Exception;)I", "Lcom/roblox/protocols/appagesignalsplatforminterface/generated/IAppAgeSignalsCore;", "b", "Lcom/roblox/protocols/appagesignalsplatforminterface/generated/IAppAgeSignalsCore;", "appAgeSignalsCore", "Landroid/content/Context;", "c", "Landroid/content/Context;", "applicationContext", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11002d extends IPlatformAppAgeSignals implements InterfaceC0690f {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11002d f40665a = new C11002d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static IAppAgeSignalsCore appAgeSignalsCore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static Context applicationContext;

    /* JADX INFO: renamed from: f */
    public static final Unit m43319f(IAppAgeSignalsCore iAppAgeSignalsCore, AbstractC10666e abstractC10666e) {
        C11002d c11002d = f40665a;
        Intrinsics.checkNotNull(abstractC10666e);
        iAppAgeSignalsCore.onGetAgeSignalSucceeded(new AppAgeSignalsPlatformSuccess(AppAgeSignalsProvider.GOOGLE, c11002d.m43322d(abstractC10666e)));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public static final void m43320h(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: renamed from: i */
    public static final void m43321i(IAppAgeSignalsCore iAppAgeSignalsCore, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        int iM43323e = f40665a.m43323e(exception);
        AppAgeSignalsProvider appAgeSignalsProvider = AppAgeSignalsProvider.GOOGLE;
        String message = exception.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        iAppAgeSignalsCore.onGetAgeSignalFailed(new AppAgeSignalsPlatformError(appAgeSignalsProvider, iM43323e, message));
    }

    /* JADX INFO: renamed from: d */
    public final HashMap<String, String> m43322d(AbstractC10666e result) {
        HashMap<String, String> map = new HashMap<>();
        Integer numMo42075f = result.mo42075f();
        if (numMo42075f != null) {
            map.put("userStatus", f40665a.m43324j(numMo42075f.intValue()));
        }
        Integer numMo42071a = result.mo42071a();
        if (numMo42071a != null) {
            map.put("ageLower", String.valueOf(numMo42071a.intValue()));
        }
        Integer numMo42072b = result.mo42072b();
        if (numMo42072b != null) {
            map.put("ageUpper", String.valueOf(numMo42072b.intValue()));
        }
        String strMo42073d = result.mo42073d();
        if (strMo42073d != null) {
            map.put("installId", strMo42073d);
        }
        return map;
    }

    /* JADX INFO: renamed from: e */
    public final int m43323e(Exception exception) {
        if (exception instanceof C10662a) {
            return ((C10662a) exception).m42063c();
        }
        return -1;
    }

    @Override // com.roblox.protocols.appagesignalsplatforminterface.generated.IPlatformAppAgeSignals
    public boolean getAgeSignal() {
        Context context = applicationContext;
        final IAppAgeSignalsCore iAppAgeSignalsCore = appAgeSignalsCore;
        if (context == null || iAppAgeSignalsCore == null) {
            C9721q.m38945e("AppAgeSignalsHandler", "getAgeSignal: protocol not yet initialized");
            return false;
        }
        try {
            InterfaceC10663b interfaceC10663bM42065a = C10664c.m42065a(context);
            Intrinsics.checkNotNullExpressionValue(interfaceC10663bM42065a, "create(...)");
            C10665d c10665dM42067a = C10665d.m42066a().m42067a();
            Intrinsics.checkNotNullExpressionValue(c10665dM42067a, "build(...)");
            Task<AbstractC10666e> taskMo42064a = interfaceC10663bM42065a.mo42064a(c10665dM42067a);
            final Function1 function1 = new Function1() { // from class: sl.a
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C11002d.m43319f(iAppAgeSignalsCore, (AbstractC10666e) obj);
                }
            };
            taskMo42064a.mo12263g(new InterfaceC11284g() { // from class: sl.b
                @Override // p457tb.InterfaceC11284g
                public final void onSuccess(Object obj) {
                    C11002d.m43320h(function1, obj);
                }
            }).mo12261e(new InterfaceC11282f() { // from class: sl.c
                @Override // p457tb.InterfaceC11282f
                public final void onFailure(Exception exc) {
                    C11002d.m43321i(iAppAgeSignalsCore, exc);
                }
            });
            return true;
        } catch (IllegalStateException e10) {
            C9721q.m38946f("AppAgeSignalsHandler", "getAgeSignal: IllegalStateException", e10);
            return false;
        } catch (C10662a e11) {
            C9721q.m38946f("AppAgeSignalsHandler", "getAgeSignal: AgeSignalsException", e11);
            return false;
        } catch (Exception e12) {
            C9721q.m38946f("AppAgeSignalsHandler", "getAgeSignal: unexpected " + e12.getClass().getSimpleName(), e12);
            return false;
        }
    }

    @Override // com.roblox.protocols.appagesignalsplatforminterface.generated.IPlatformAppAgeSignals
    public boolean isAgeSignalAvailable() {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final String m43324j(int status) {
        if (status == 0) {
            return "VERIFIED";
        }
        if (status == 1) {
            return "SUPERVISED";
        }
        if (status == 2) {
            return "SUPERVISED_APPROVAL_PENDING";
        }
        if (status == 3) {
            return "SUPERVISED_APPROVAL_DENIED";
        }
        if (status == 4) {
            return "UNKNOWN";
        }
        return "UNRECOGNIZED_" + status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onCreate(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        ContextWrapper contextWrapper = owner instanceof ContextWrapper ? (ContextWrapper) owner : null;
        applicationContext = contextWrapper != null ? contextWrapper.getApplicationContext() : null;
        appAgeSignalsCore = IAppAgeSignalsCore.setPlatformImpl(this);
    }

    @Override // androidx.p637lifecycle.InterfaceC0690f
    public void onDestroy(@NotNull InterfaceC0716s owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        appAgeSignalsCore = null;
        applicationContext = null;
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
}
