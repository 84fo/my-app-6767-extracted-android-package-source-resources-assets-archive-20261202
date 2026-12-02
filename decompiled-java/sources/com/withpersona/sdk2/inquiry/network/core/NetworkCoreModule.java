package com.withpersona.sdk2.inquiry.network.core;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import hn.AbstractC6234h;
import hn.C6249w;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import mo.InterfaceC8129b;
import mo.InterfaceC8141k;
import mv.AbstractC8403i0;
import mv.C8389b0;
import mv.C8393d0;
import mv.C8397f0;
import mv.C8401h0;
import mv.EnumC8395e0;
import mv.InterfaceC8387a0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p033bq.C1386e;
import p445sw.C11158y;
import p491uw.C11946a;
import p638kotlin.Unit;
import p638kotlin.collections.C7223q0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkCoreModule {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private String certificateFingerprint;

    @Nullable
    private String environmentId;

    @Nullable
    private final String locale;
    private final boolean redactAppIdentifyingInformation;

    @Nullable
    private final String styleVariant;
    private final boolean useServerStyle;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Set<AbstractC6234h.e> provideMoshiJsonAdapterFactory() {
            return C7223q0.m30234g(ErrorResponse.Companion.getAdapter(), InternalErrorInfo.Companion.createAdapter());
        }

        private Companion() {
        }
    }

    public static final class NetworkConstants {

        @NotNull
        public static final String HEADER_KEY_PERSONA_ENVIRONMENT_ID = "Persona-Environment-Id";

        @NotNull
        public static final String HEADER_KEY_PERSONA_ORGANIZATION_ID = "Persona-Organization-Id";

        @NotNull
        public static final NetworkConstants INSTANCE = new NetworkConstants();

        private NetworkConstants() {
        }
    }

    public NetworkCoreModule(boolean z10, @Nullable String str, @Nullable String str2, @Nullable String str3, boolean z11) {
        this.useServerStyle = z10;
        this.environmentId = str;
        this.locale = str2;
        this.styleVariant = str3;
        this.redactAppIdentifyingInformation = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C8401h0 interceptor$lambda$10(C6249w c6249w, InterfaceC8387a0.a aVar) {
        String str = BuildConfig.FLAVOR;
        try {
            return aVar.mo34176a(aVar.mo34178h());
        } catch (ConnectException e10) {
            C8401h0.a aVarM34461f = new C8401h0.a().m34472q(aVar.mo34178h()).m34470o(EnumC8395e0.HTTP_2).m34461f(0);
            String localizedMessage = e10.getLocalizedMessage();
            if (localizedMessage != null) {
                str = localizedMessage;
            }
            return aVarM34461f.m34467l(str).m34457b(AbstractC8403i0.INSTANCE.m34488c(c6249w.m27071c(ErrorResponse.class).toJson(ErrorResponse.Companion.create(e10.getLocalizedMessage())), C8389b0.INSTANCE.m34189a("application/json"))).m34458c();
        } catch (SocketTimeoutException e11) {
            C8401h0.a aVarM34461f2 = new C8401h0.a().m34472q(aVar.mo34178h()).m34470o(EnumC8395e0.HTTP_2).m34461f(0);
            String localizedMessage2 = e11.getLocalizedMessage();
            if (localizedMessage2 != null) {
                str = localizedMessage2;
            }
            return aVarM34461f2.m34467l(str).m34457b(AbstractC8403i0.INSTANCE.m34488c(c6249w.m27071c(ErrorResponse.class).toJson(ErrorResponse.Companion.create(e11.getLocalizedMessage())), C8389b0.INSTANCE.m34189a("application/json"))).m34458c();
        } catch (UnknownHostException e12) {
            C8401h0.a aVarM34461f3 = new C8401h0.a().m34472q(aVar.mo34178h()).m34470o(EnumC8395e0.HTTP_2).m34461f(0);
            String localizedMessage3 = e12.getLocalizedMessage();
            if (localizedMessage3 != null) {
                str = localizedMessage3;
            }
            return aVarM34461f3.m34467l(str).m34457b(AbstractC8403i0.INSTANCE.m34488c(c6249w.m27071c(ErrorResponse.class).toJson(ErrorResponse.Companion.create(e12.getLocalizedMessage())), C8389b0.INSTANCE.m34189a("application/json"))).m34458c();
        } catch (IOException e13) {
            C8401h0.a aVarM34461f4 = new C8401h0.a().m34472q(aVar.mo34178h()).m34470o(EnumC8395e0.HTTP_2).m34461f(0);
            String localizedMessage4 = e13.getLocalizedMessage();
            if (localizedMessage4 != null) {
                str = localizedMessage4;
            }
            return aVarM34461f4.m34467l(str).m34457b(AbstractC8403i0.INSTANCE.m34488c(c6249w.m27071c(ErrorResponse.class).toJson(ErrorResponse.Companion.create(e13.getLocalizedMessage())), C8389b0.INSTANCE.m34189a("application/json"))).m34458c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit okhttpClient$lambda$0(NetworkCoreModule networkCoreModule, String str) {
        networkCoreModule.certificateFingerprint = str;
        return Unit.f28062a;
    }

    @NotNull
    public static final Set<AbstractC6234h.e> provideMoshiJsonAdapterFactory() {
        return Companion.provideMoshiJsonAdapterFactory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C8401h0 responseInterceptor$lambda$9(NetworkStateManager networkStateManager, NetworkCoreModule networkCoreModule, InterfaceC8387a0.a aVar) {
        C8401h0 c8401h0Mo34176a = aVar.mo34176a(aVar.mo34178h());
        String strM34572a = c8401h0Mo34176a.getHeaders().m34572a(NetworkConstants.HEADER_KEY_PERSONA_ORGANIZATION_ID);
        if (strM34572a != null) {
            networkStateManager.setOrganizationId(strM34572a);
        }
        String strM34572a2 = c8401h0Mo34176a.getHeaders().m34572a(NetworkConstants.HEADER_KEY_PERSONA_ENVIRONMENT_ID);
        if (strM34572a2 != null) {
            networkCoreModule.environmentId = strM34572a2;
        }
        return c8401h0Mo34176a;
    }

    @NotNull
    public final InterfaceC8387a0 interceptor(@NotNull final C6249w c6249w) {
        return new InterfaceC8387a0() { // from class: com.withpersona.sdk2.inquiry.network.core.e
            @Override // mv.InterfaceC8387a0
            public final C8401h0 intercept(InterfaceC8387a0.a aVar) {
                return NetworkCoreModule.interceptor$lambda$10(c6249w, aVar);
            }
        };
    }

    @NotNull
    public final String keyInflection() {
        return "camel";
    }

    @NotNull
    public final C6249w moshi(@NotNull Set<Object> set, @NotNull Set<JsonAdapterBinding<?>> set2, @NotNull Set<AbstractC6234h.e> set3) {
        C6249w.b bVar = new C6249w.b();
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            bVar.m27078b(it.next());
        }
        Iterator<T> it2 = set2.iterator();
        while (it2.hasNext()) {
            JsonAdapterBinding jsonAdapterBinding = (JsonAdapterBinding) it2.next();
            bVar.m27079c(jsonAdapterBinding.getClazz(), jsonAdapterBinding.getJsonAdapter());
        }
        Iterator<T> it3 = set3.iterator();
        while (it3.hasNext()) {
            bVar.m27077a((AbstractC6234h.e) it3.next());
        }
        return bVar.m27080d();
    }

    @NotNull
    public final C8393d0 okhttpClient(@NotNull Set<InterfaceC8387a0> set, @NotNull final Map<String, String> map, @NotNull final Context context, @NotNull final InterfaceC8141k interfaceC8141k, @NotNull final InterfaceC8129b interfaceC8129b, @NotNull final C1386e.a aVar, @NotNull final NetworkStateManager networkStateManager) {
        C8393d0.a aVarM34336b = new C8393d0.a().m34345k(new C3305b(new Function1() { // from class: com.withpersona.sdk2.inquiry.network.core.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkCoreModule.okhttpClient$lambda$0(this.f14326a, (String) obj);
            }
        })).m34336b(new InterfaceC8387a0() { // from class: com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule$okhttpClient$$inlined$-addNetworkInterceptor$1
            @Override // mv.InterfaceC8387a0
            @NotNull
            public final C8401h0 intercept(@NotNull InterfaceC8387a0.a aVar2) {
                C8397f0.a aVarM34379j = aVar2.mo34178h().m34379j();
                if (!aVar2.mo34178h().getHeaders().m34575d().contains("Accept")) {
                    aVarM34379j = aVarM34379j.m34395m("Accept", "application/json");
                }
                C8397f0.a aVarM34395m = aVarM34379j.m34395m("Persona-Version", "2025-11-18").m34395m("Persona-Device-Manufacturer", interfaceC8129b.mo33050c()).m34395m("Persona-Device-Model", interfaceC8129b.mo33049b()).m34395m("Persona-Device-OS", "Android").m34395m("Persona-Device-OS-Version", interfaceC8129b.mo33051d()).m34395m("VTDGJLGG", String.valueOf(interfaceC8129b.mo33048a()));
                String str = this.styleVariant;
                if (str == null) {
                    str = (context.getResources().getConfiguration().uiMode & 48) == 32 ? "dark" : "light";
                }
                C8397f0.a aVarM34395m2 = aVarM34395m.m34395m("Persona-Style-Variant", str);
                String string = this.locale;
                if (string == null) {
                    string = Locale.getDefault().toString();
                }
                C8397f0.a aVarM34395m3 = aVarM34395m2.m34395m("Persona-Device-Locale", string);
                if (!this.redactAppIdentifyingInformation) {
                    aVarM34395m3.m34395m("Persona-App-Bundle", context.getPackageName());
                    aVarM34395m3.m34395m("Persona-Device-Vendor-Id", interfaceC8141k.mo33096b());
                }
                String organizationId = networkStateManager.getOrganizationId();
                if (organizationId != null) {
                    aVarM34395m3.m34395m(NetworkCoreModule.NetworkConstants.HEADER_KEY_PERSONA_ORGANIZATION_ID, organizationId);
                }
                String str2 = this.environmentId;
                if (str2 != null) {
                    aVarM34395m3.m34395m(NetworkCoreModule.NetworkConstants.HEADER_KEY_PERSONA_ENVIRONMENT_ID, str2);
                }
                for (Map.Entry entry : map.entrySet()) {
                    aVarM34395m3.m34395m((String) entry.getKey(), (String) entry.getValue());
                }
                String str3 = this.certificateFingerprint;
                if (str3 != null) {
                    aVarM34395m3.m34395m("BMRWJMTB", str3);
                }
                return aVar2.mo34176a(C3304a.m17558a(C3304a.f14320a, aVarM34395m3.m34384b(), aVar.create(NetworkUtilsKt.SUBSYSTEM), 0L, 2, (Object) null));
            }
        });
        TimeUnit timeUnit = TimeUnit.MINUTES;
        C8393d0.a aVarM34340f = aVarM34336b.m34331T(1L, timeUnit).m34334W(1L, timeUnit).m34340f(1L, timeUnit);
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            aVarM34340f.m34335a((InterfaceC8387a0) it.next());
        }
        return aVarM34340f.m34337c();
    }

    @NotNull
    public final InterfaceC8387a0 responseInterceptor(@NotNull final NetworkStateManager networkStateManager) {
        return new InterfaceC8387a0() { // from class: com.withpersona.sdk2.inquiry.network.core.d
            @Override // mv.InterfaceC8387a0
            public final C8401h0 intercept(InterfaceC8387a0.a aVar) {
                return NetworkCoreModule.responseInterceptor$lambda$9(networkStateManager, this, aVar);
            }
        };
    }

    @NotNull
    public final C11158y retrofit(@NotNull String str, @NotNull C8393d0 c8393d0, @NotNull C6249w c6249w) {
        return new C11158y.b().m43946g(c8393d0).m43942c(str).m43941b(C11946a.m46347f(c6249w)).m43944e();
    }

    @NotNull
    public final String useServerStyles() {
        return String.valueOf(this.useServerStyle);
    }

    public /* synthetic */ NetworkCoreModule(boolean z10, String str, String str2, String str3, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, (i10 & 2) != 0 ? null : str, str2, str3, z11);
    }
}
