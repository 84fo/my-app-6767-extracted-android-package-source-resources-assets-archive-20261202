package com.google.android.gms.measurement.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C1997j2;
import com.google.android.gms.internal.measurement.C2289z3;
import java.util.List;
import java.util.Map;
import p331ob.InterfaceC9213a9;
import p331ob.InterfaceC9628z8;

/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementSdk {

    /* JADX INFO: renamed from: a */
    public final C2289z3 f9641a;

    /* JADX INFO: renamed from: com.google.android.gms.measurement.api.AppMeasurementSdk$a */
    public interface InterfaceC2593a extends InterfaceC9628z8 {
    }

    /* JADX INFO: renamed from: com.google.android.gms.measurement.api.AppMeasurementSdk$b */
    public interface InterfaceC2594b extends InterfaceC9213a9 {
    }

    public AppMeasurementSdk(C2289z3 c2289z3) {
        this.f9641a = c2289z3;
    }

    @NonNull
    public static AppMeasurementSdk getInstance(@NonNull Context context) {
        return C2289z3.m11458r(context, null).m11488s();
    }

    public void beginAdUnitExposure(@NonNull String str) {
        this.f9641a.m11465G(str);
    }

    public void clearConditionalUserProperty(@NonNull String str, String str2, Bundle bundle) {
        this.f9641a.m11460B(str, str2, bundle);
    }

    public void endAdUnitExposure(@NonNull String str) {
        this.f9641a.m11466H(str);
    }

    public long generateEventId() {
        return this.f9641a.m11470L();
    }

    public String getAppIdOrigin() {
        return this.f9641a.m11477g();
    }

    public String getAppInstanceId() {
        return this.f9641a.m11469K();
    }

    @NonNull
    public List<Bundle> getConditionalUserProperties(String str, String str2) {
        return this.f9641a.m11461C(str, str2);
    }

    public String getCurrentScreenClass() {
        return this.f9641a.m11472b();
    }

    public String getCurrentScreenName() {
        return this.f9641a.m11471a();
    }

    public String getGmpAppId() {
        return this.f9641a.m11468J();
    }

    public int getMaxUserProperties(@NonNull String str) {
        return this.f9641a.m11476f(str);
    }

    @NonNull
    public Map<String, Object> getUserProperties(String str, String str2, boolean z10) {
        return this.f9641a.m11473c(str, str2, z10);
    }

    public void logEvent(@NonNull String str, @NonNull String str2, Bundle bundle) {
        this.f9641a.m11493x(str, str2, bundle);
    }

    public void logEventNoInterceptor(@NonNull String str, @NonNull String str2, Bundle bundle, long j10) {
        this.f9641a.m11494y(str, str2, bundle, j10);
    }

    public void performAction(@NonNull Bundle bundle) {
        this.f9641a.m11475e(bundle, false);
    }

    public Bundle performActionWithResponse(@NonNull Bundle bundle) {
        return this.f9641a.m11475e(bundle, true);
    }

    public void registerOnMeasurementEventListener(@NonNull InterfaceC2594b interfaceC2594b) {
        this.f9641a.m11491v(interfaceC2594b);
    }

    public void setConditionalUserProperty(@NonNull Bundle bundle) {
        this.f9641a.m11459A(bundle);
    }

    @Deprecated
    public void setConsent(@NonNull Bundle bundle) {
    }

    public void setCurrentScreen(@NonNull Activity activity, String str, String str2) {
        this.f9641a.m11462D(C1997j2.m10681a(activity), str, str2);
    }

    public void setEventInterceptor(@NonNull InterfaceC2593a interfaceC2593a) {
        this.f9641a.m11490u(interfaceC2593a);
    }

    @Deprecated
    public void setMeasurementEnabled(Boolean bool) {
    }

    public void setUserProperty(@NonNull String str, @NonNull String str2, @NonNull Object obj) {
        this.f9641a.m11495z(str, str2, obj, true);
    }

    public void unregisterOnMeasurementEventListener(@NonNull InterfaceC2594b interfaceC2594b) {
        this.f9641a.m11492w(interfaceC2594b);
    }

    public final void zza(boolean z10) {
        this.f9641a.m11478h(z10);
    }

    @Deprecated
    public void setMeasurementEnabled(boolean z10) {
    }

    @NonNull
    @Deprecated
    public static AppMeasurementSdk getInstance(@NonNull Context context, @NonNull String str, @NonNull String str2, String str3, @NonNull Bundle bundle) {
        return C2289z3.m11458r(context, bundle).m11488s();
    }
}
