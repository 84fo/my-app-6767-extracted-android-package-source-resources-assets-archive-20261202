package com.withpersona.sdk2.inquiry.tracking.network;

import android.content.Context;
import com.withpersona.sdk2.inquiry.network.core.JsonAdapterBinding;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_InterceptorFactory;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_KeyInflectionFactory;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_MoshiFactory;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_OkhttpClientFactory;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_ProvideMoshiJsonAdapterFactoryFactory;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_ResponseInterceptorFactory;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_RetrofitFactory;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_UseServerStylesFactory;
import com.withpersona.sdk2.inquiry.network.core.NetworkStateManager;
import com.withpersona.sdk2.inquiry.network.core.NetworkStateManager_Factory;
import com.withpersona.sdk2.inquiry.network.dto.NetworkInquiryModule_ProvideMoshiJsonAdapterFactoryFactory;
import com.withpersona.sdk2.inquiry.network.dto.NetworkInquiryModule_UserAgentFactory;
import hn.AbstractC6234h;
import hn.C6249w;
import java.util.Map;
import java.util.Set;
import mo.C8128a0;
import mo.C8135e;
import mo.C8136f;
import mo.C8138h;
import mo.C8148r;
import mo.C8149s;
import mo.C8156z;
import mo.InterfaceC8129b;
import mo.InterfaceC8141k;
import mv.C8393d0;
import mv.InterfaceC8387a0;
import p033bq.C1383b;
import p033bq.C1385d;
import p033bq.C1386e;
import p033bq.C1387f;
import p033bq.C1388g;
import p445sw.C11158y;
import p543wt.C12696c;
import p543wt.C12700g;
import p543wt.C12701h;
import p543wt.C12703j;
import p543wt.InterfaceC12702i;

/* JADX INFO: loaded from: classes3.dex */
public final class DaggerTrackingEventsServiceComponent {

    public static final class Builder {
        private C8135e deviceModule;
        private NetworkCoreModule networkCoreModule;
        private TrackingEventsServiceModule trackingEventsServiceModule;

        public TrackingEventsServiceComponent build() {
            C12701h.m48411a(this.networkCoreModule, NetworkCoreModule.class);
            C12701h.m48411a(this.trackingEventsServiceModule, TrackingEventsServiceModule.class);
            if (this.deviceModule == null) {
                this.deviceModule = new C8135e();
            }
            return new TrackingEventsServiceComponentImpl(this.networkCoreModule, this.trackingEventsServiceModule, this.deviceModule);
        }

        public Builder deviceModule(C8135e c8135e) {
            this.deviceModule = (C8135e) C12701h.m48412b(c8135e);
            return this;
        }

        public Builder networkCoreModule(NetworkCoreModule networkCoreModule) {
            this.networkCoreModule = (NetworkCoreModule) C12701h.m48412b(networkCoreModule);
            return this;
        }

        public Builder trackingEventsServiceModule(TrackingEventsServiceModule trackingEventsServiceModule) {
            this.trackingEventsServiceModule = (TrackingEventsServiceModule) C12701h.m48412b(trackingEventsServiceModule);
            return this;
        }

        private Builder() {
        }
    }

    public static final class TrackingEventsServiceComponentImpl implements TrackingEventsServiceComponent {
        InterfaceC12702i<InterfaceC8141k> appSetIdHelperProvider;
        InterfaceC12702i<InterfaceC8129b> deviceInfoProvider;
        InterfaceC12702i<C1386e.a> factoryProvider;
        InterfaceC12702i<InterfaceC8387a0> interceptorProvider;
        InterfaceC12702i<String> keyInflectionProvider;
        InterfaceC12702i<C1383b> loggerProvider;
        InterfaceC12702i<Map<String, String>> mapOfStringAndStringProvider;
        InterfaceC12702i<C6249w> moshiProvider;
        InterfaceC12702i<NetworkStateManager> networkStateManagerProvider;
        InterfaceC12702i<C8393d0> okhttpClientProvider;
        InterfaceC12702i<Context> provideContextProvider;
        InterfaceC12702i<TrackingEventsServiceApi> provideTrackingEventsServiceApiProvider;
        InterfaceC12702i<C8148r> realDeviceInfoProvider;
        InterfaceC12702i<C8156z> realDeviceVendorIDProvider;
        InterfaceC12702i<InterfaceC8387a0> responseInterceptorProvider;
        InterfaceC12702i<C11158y> retrofitProvider;
        InterfaceC12702i<String> serverEndpointProvider;
        InterfaceC12702i<Set<InterfaceC8387a0>> setOfInterceptorProvider;
        InterfaceC12702i<Set<JsonAdapterBinding<?>>> setOfJsonAdapterBindingOfProvider;
        InterfaceC12702i<Set<AbstractC6234h.e>> setOfJsonAdapterFactoryProvider;
        InterfaceC12702i<Set<Object>> setOfObjectProvider;
        C1387f subsystemLoggerProvider;
        private final TrackingEventsServiceComponentImpl trackingEventsServiceComponentImpl = this;
        InterfaceC12702i<TrackingEventsService> trackingEventsServiceProvider;
        InterfaceC12702i<String> useServerStylesProvider;

        public TrackingEventsServiceComponentImpl(NetworkCoreModule networkCoreModule, TrackingEventsServiceModule trackingEventsServiceModule, C8135e c8135e) {
            initialize(networkCoreModule, trackingEventsServiceModule, c8135e);
        }

        private void initialize(NetworkCoreModule networkCoreModule, TrackingEventsServiceModule trackingEventsServiceModule, C8135e c8135e) {
            this.serverEndpointProvider = TrackingEventsServiceModule_ServerEndpointFactory.create(trackingEventsServiceModule);
            InterfaceC12702i<NetworkStateManager> interfaceC12702iM48400c = C12696c.m48400c(NetworkStateManager_Factory.create());
            this.networkStateManagerProvider = interfaceC12702iM48400c;
            this.responseInterceptorProvider = NetworkCoreModule_ResponseInterceptorFactory.create(networkCoreModule, interfaceC12702iM48400c);
            this.setOfObjectProvider = setOfObjectBuilder(networkCoreModule, trackingEventsServiceModule, c8135e);
            this.setOfJsonAdapterBindingOfProvider = setOfJsonAdapterBindingOfBuilder(networkCoreModule, trackingEventsServiceModule, c8135e);
            C12703j<AbstractC6234h.e> ofJsonAdapterFactoryBuilder = setOfJsonAdapterFactoryBuilder(networkCoreModule, trackingEventsServiceModule, c8135e);
            this.setOfJsonAdapterFactoryProvider = ofJsonAdapterFactoryBuilder;
            InterfaceC12702i<C6249w> interfaceC12702iM48400c2 = C12696c.m48400c(NetworkCoreModule_MoshiFactory.create(networkCoreModule, this.setOfObjectProvider, this.setOfJsonAdapterBindingOfProvider, ofJsonAdapterFactoryBuilder));
            this.moshiProvider = interfaceC12702iM48400c2;
            this.interceptorProvider = NetworkCoreModule_InterceptorFactory.create(networkCoreModule, interfaceC12702iM48400c2);
            this.setOfInterceptorProvider = setOfInterceptorBuilder(networkCoreModule, trackingEventsServiceModule, c8135e);
            this.keyInflectionProvider = NetworkCoreModule_KeyInflectionFactory.create(networkCoreModule);
            this.useServerStylesProvider = NetworkCoreModule_UseServerStylesFactory.create(networkCoreModule);
            this.mapOfStringAndStringProvider = mapOfStringAndStringBuilder(networkCoreModule, trackingEventsServiceModule, c8135e);
            TrackingEventsServiceModule_ProvideContextFactory trackingEventsServiceModule_ProvideContextFactoryCreate = TrackingEventsServiceModule_ProvideContextFactory.create(trackingEventsServiceModule);
            this.provideContextProvider = trackingEventsServiceModule_ProvideContextFactoryCreate;
            C8128a0 c8128a0M33045a = C8128a0.m33045a(trackingEventsServiceModule_ProvideContextFactoryCreate);
            this.realDeviceVendorIDProvider = c8128a0M33045a;
            this.appSetIdHelperProvider = C12696c.m48400c(C8136f.m33081b(c8135e, c8128a0M33045a));
            C8149s c8149sM33106a = C8149s.m33106a(this.provideContextProvider);
            this.realDeviceInfoProvider = c8149sM33106a;
            this.deviceInfoProvider = C12696c.m48400c(C8138h.m33086a(c8135e, c8149sM33106a));
            C1385d c1385dM7596a = C1385d.m7596a(this.provideContextProvider);
            this.loggerProvider = c1385dM7596a;
            C1387f c1387fM7601a = C1387f.m7601a(c1385dM7596a);
            this.subsystemLoggerProvider = c1387fM7601a;
            InterfaceC12702i<C1386e.a> interfaceC12702iM7604a = C1388g.m7604a(c1387fM7601a);
            this.factoryProvider = interfaceC12702iM7604a;
            NetworkCoreModule_OkhttpClientFactory networkCoreModule_OkhttpClientFactoryCreate = NetworkCoreModule_OkhttpClientFactory.create(networkCoreModule, this.setOfInterceptorProvider, this.mapOfStringAndStringProvider, this.provideContextProvider, this.appSetIdHelperProvider, this.deviceInfoProvider, interfaceC12702iM7604a, this.networkStateManagerProvider);
            this.okhttpClientProvider = networkCoreModule_OkhttpClientFactoryCreate;
            InterfaceC12702i<C11158y> interfaceC12702iM48400c3 = C12696c.m48400c(NetworkCoreModule_RetrofitFactory.create(networkCoreModule, this.serverEndpointProvider, networkCoreModule_OkhttpClientFactoryCreate, this.moshiProvider));
            this.retrofitProvider = interfaceC12702iM48400c3;
            InterfaceC12702i<TrackingEventsServiceApi> interfaceC12702iM48400c4 = C12696c.m48400c(C3409xcdd31602.create(trackingEventsServiceModule, interfaceC12702iM48400c3));
            this.provideTrackingEventsServiceApiProvider = interfaceC12702iM48400c4;
            this.trackingEventsServiceProvider = C12696c.m48400c(TrackingEventsService_Factory.create(interfaceC12702iM48400c4));
        }

        public C12700g<String, String> mapOfStringAndStringBuilder(NetworkCoreModule networkCoreModule, TrackingEventsServiceModule trackingEventsServiceModule, C8135e c8135e) {
            C12700g.b bVarM48407b = C12700g.m48407b(3);
            bVarM48407b.m48410c("User-Agent", NetworkInquiryModule_UserAgentFactory.create());
            bVarM48407b.m48410c("Key-Inflection", this.keyInflectionProvider);
            bVarM48407b.m48410c("Persona-Use-Mobile-Server-Styles", this.useServerStylesProvider);
            return bVarM48407b.m48409b();
        }

        public C12703j<InterfaceC8387a0> setOfInterceptorBuilder(NetworkCoreModule networkCoreModule, TrackingEventsServiceModule trackingEventsServiceModule, C8135e c8135e) {
            C12703j.b bVarM48416a = C12703j.m48416a(2, 0);
            bVarM48416a.m48419b(this.responseInterceptorProvider);
            bVarM48416a.m48419b(this.interceptorProvider);
            return bVarM48416a.m48420c();
        }

        public C12703j<JsonAdapterBinding<?>> setOfJsonAdapterBindingOfBuilder(NetworkCoreModule networkCoreModule, TrackingEventsServiceModule trackingEventsServiceModule, C8135e c8135e) {
            C12703j.b bVarM48416a = C12703j.m48416a(0, 1);
            bVarM48416a.m48418a(C3408x6e2655ed.create());
            return bVarM48416a.m48420c();
        }

        public C12703j<AbstractC6234h.e> setOfJsonAdapterFactoryBuilder(NetworkCoreModule networkCoreModule, TrackingEventsServiceModule trackingEventsServiceModule, C8135e c8135e) {
            C12703j.b bVarM48416a = C12703j.m48416a(0, 2);
            bVarM48416a.m48418a(NetworkInquiryModule_ProvideMoshiJsonAdapterFactoryFactory.create());
            bVarM48416a.m48418a(NetworkCoreModule_ProvideMoshiJsonAdapterFactoryFactory.create());
            return bVarM48416a.m48420c();
        }

        public C12703j<Object> setOfObjectBuilder(NetworkCoreModule networkCoreModule, TrackingEventsServiceModule trackingEventsServiceModule, C8135e c8135e) {
            C12703j.b bVarM48416a = C12703j.m48416a(0, 1);
            bVarM48416a.m48418a(TrackingEventsServiceModule_ProvideMoshiJsonAdapterFactory.create());
            return bVarM48416a.m48420c();
        }

        @Override // com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsServiceComponent
        public TrackingEventsService trackingEventsService() {
            return this.trackingEventsServiceProvider.get();
        }
    }

    private DaggerTrackingEventsServiceComponent() {
    }

    public static Builder builder() {
        return new Builder();
    }
}
