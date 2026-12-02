package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2197u1 extends IInterface {
    void beginAdUnitExposure(String str, long j10);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j10);

    void endAdUnitExposure(String str, long j10);

    void generateEventId(InterfaceC2251x1 interfaceC2251x1);

    void getAppInstanceId(InterfaceC2251x1 interfaceC2251x1);

    void getCachedAppInstanceId(InterfaceC2251x1 interfaceC2251x1);

    void getConditionalUserProperties(String str, String str2, InterfaceC2251x1 interfaceC2251x1);

    void getCurrentScreenClass(InterfaceC2251x1 interfaceC2251x1);

    void getCurrentScreenName(InterfaceC2251x1 interfaceC2251x1);

    void getGmpAppId(InterfaceC2251x1 interfaceC2251x1);

    void getMaxUserProperties(String str, InterfaceC2251x1 interfaceC2251x1);

    void getSessionId(InterfaceC2251x1 interfaceC2251x1);

    void getTestFlag(InterfaceC2251x1 interfaceC2251x1, int i10);

    void getUserProperties(String str, String str2, boolean z10, InterfaceC2251x1 interfaceC2251x1);

    void initForTests(Map map);

    void initialize(InterfaceC13762a interfaceC13762a, C1960h2 c1960h2, long j10);

    void isDataCollectionEnabled(InterfaceC2251x1 interfaceC2251x1);

    void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10);

    void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC2251x1 interfaceC2251x1, long j10);

    void logHealthData(int i10, String str, InterfaceC13762a interfaceC13762a, InterfaceC13762a interfaceC13762a2, InterfaceC13762a interfaceC13762a3);

    void onActivityCreated(InterfaceC13762a interfaceC13762a, Bundle bundle, long j10);

    void onActivityCreatedByScionActivityInfo(C1997j2 c1997j2, Bundle bundle, long j10);

    void onActivityDestroyed(InterfaceC13762a interfaceC13762a, long j10);

    void onActivityDestroyedByScionActivityInfo(C1997j2 c1997j2, long j10);

    void onActivityPaused(InterfaceC13762a interfaceC13762a, long j10);

    void onActivityPausedByScionActivityInfo(C1997j2 c1997j2, long j10);

    void onActivityResumed(InterfaceC13762a interfaceC13762a, long j10);

    void onActivityResumedByScionActivityInfo(C1997j2 c1997j2, long j10);

    void onActivitySaveInstanceState(InterfaceC13762a interfaceC13762a, InterfaceC2251x1 interfaceC2251x1, long j10);

    void onActivitySaveInstanceStateByScionActivityInfo(C1997j2 c1997j2, InterfaceC2251x1 interfaceC2251x1, long j10);

    void onActivityStarted(InterfaceC13762a interfaceC13762a, long j10);

    void onActivityStartedByScionActivityInfo(C1997j2 c1997j2, long j10);

    void onActivityStopped(InterfaceC13762a interfaceC13762a, long j10);

    void onActivityStoppedByScionActivityInfo(C1997j2 c1997j2, long j10);

    void performAction(Bundle bundle, InterfaceC2251x1 interfaceC2251x1, long j10);

    void registerOnMeasurementEventListener(InterfaceC1903e2 interfaceC1903e2);

    void resetAnalyticsData(long j10);

    void retrieveAndUploadBatches(InterfaceC1827a2 interfaceC1827a2);

    void setConditionalUserProperty(Bundle bundle, long j10);

    void setConsent(Bundle bundle, long j10);

    void setConsentThirdParty(Bundle bundle, long j10);

    void setCurrentScreen(InterfaceC13762a interfaceC13762a, String str, String str2, long j10);

    void setCurrentScreenByScionActivityInfo(C1997j2 c1997j2, String str, String str2, long j10);

    void setDataCollectionEnabled(boolean z10);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(InterfaceC1903e2 interfaceC1903e2);

    void setInstanceIdProvider(InterfaceC1941g2 interfaceC1941g2);

    void setMeasurementEnabled(boolean z10, long j10);

    void setMinimumSessionDuration(long j10);

    void setSessionTimeoutDuration(long j10);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j10);

    void setUserProperty(String str, String str2, InterfaceC13762a interfaceC13762a, boolean z10, long j10);

    void unregisterOnMeasurementEventListener(InterfaceC1903e2 interfaceC1903e2);
}
