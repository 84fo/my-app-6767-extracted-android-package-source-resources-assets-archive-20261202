package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2161s1 extends C2088o0 implements InterfaceC2197u1 {
    public C2161s1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void beginAdUnitExposure(String str, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeLong(j10);
        m11022t2(23, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        C2124q0.m11084c(parcelM11021s2, bundle);
        m11022t2(9, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void endAdUnitExposure(String str, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeLong(j10);
        m11022t2(24, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void generateEventId(InterfaceC2251x1 interfaceC2251x1) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        m11022t2(22, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void getCachedAppInstanceId(InterfaceC2251x1 interfaceC2251x1) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        m11022t2(19, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void getConditionalUserProperties(String str, String str2, InterfaceC2251x1 interfaceC2251x1) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        m11022t2(10, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void getCurrentScreenClass(InterfaceC2251x1 interfaceC2251x1) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        m11022t2(17, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void getCurrentScreenName(InterfaceC2251x1 interfaceC2251x1) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        m11022t2(16, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void getGmpAppId(InterfaceC2251x1 interfaceC2251x1) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        m11022t2(21, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void getMaxUserProperties(String str, InterfaceC2251x1 interfaceC2251x1) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        m11022t2(6, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void getUserProperties(String str, String str2, boolean z10, InterfaceC2251x1 interfaceC2251x1) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        ClassLoader classLoader = C2124q0.f8827a;
        parcelM11021s2.writeInt(z10 ? 1 : 0);
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        m11022t2(5, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void initialize(InterfaceC13762a interfaceC13762a, C1960h2 c1960h2, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC13762a);
        C2124q0.m11084c(parcelM11021s2, c1960h2);
        parcelM11021s2.writeLong(j10);
        m11022t2(1, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void logEvent(String str, String str2, Bundle bundle, boolean z10, boolean z11, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        C2124q0.m11084c(parcelM11021s2, bundle);
        parcelM11021s2.writeInt(z10 ? 1 : 0);
        parcelM11021s2.writeInt(z11 ? 1 : 0);
        parcelM11021s2.writeLong(j10);
        m11022t2(2, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void logHealthData(int i10, String str, InterfaceC13762a interfaceC13762a, InterfaceC13762a interfaceC13762a2, InterfaceC13762a interfaceC13762a3) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeInt(5);
        parcelM11021s2.writeString(str);
        C2124q0.m11085d(parcelM11021s2, interfaceC13762a);
        C2124q0.m11085d(parcelM11021s2, interfaceC13762a2);
        C2124q0.m11085d(parcelM11021s2, interfaceC13762a3);
        m11022t2(33, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void onActivityCreatedByScionActivityInfo(C1997j2 c1997j2, Bundle bundle, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c1997j2);
        C2124q0.m11084c(parcelM11021s2, bundle);
        parcelM11021s2.writeLong(j10);
        m11022t2(53, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void onActivityDestroyedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c1997j2);
        parcelM11021s2.writeLong(j10);
        m11022t2(54, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void onActivityPausedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c1997j2);
        parcelM11021s2.writeLong(j10);
        m11022t2(55, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void onActivityResumedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c1997j2);
        parcelM11021s2.writeLong(j10);
        m11022t2(56, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void onActivitySaveInstanceStateByScionActivityInfo(C1997j2 c1997j2, InterfaceC2251x1 interfaceC2251x1, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c1997j2);
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        parcelM11021s2.writeLong(j10);
        m11022t2(57, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void onActivityStartedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c1997j2);
        parcelM11021s2.writeLong(j10);
        m11022t2(51, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void onActivityStoppedByScionActivityInfo(C1997j2 c1997j2, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c1997j2);
        parcelM11021s2.writeLong(j10);
        m11022t2(52, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void performAction(Bundle bundle, InterfaceC2251x1 interfaceC2251x1, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, bundle);
        C2124q0.m11085d(parcelM11021s2, interfaceC2251x1);
        parcelM11021s2.writeLong(j10);
        m11022t2(32, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void registerOnMeasurementEventListener(InterfaceC1903e2 interfaceC1903e2) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC1903e2);
        m11022t2(35, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void retrieveAndUploadBatches(InterfaceC1827a2 interfaceC1827a2) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC1827a2);
        m11022t2(58, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void setConditionalUserProperty(Bundle bundle, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, bundle);
        parcelM11021s2.writeLong(j10);
        m11022t2(8, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void setConsentThirdParty(Bundle bundle, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, bundle);
        parcelM11021s2.writeLong(j10);
        m11022t2(45, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void setCurrentScreenByScionActivityInfo(C1997j2 c1997j2, String str, String str2, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11084c(parcelM11021s2, c1997j2);
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        parcelM11021s2.writeLong(j10);
        m11022t2(50, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void setDataCollectionEnabled(boolean z10) {
        Parcel parcelM11021s2 = m11021s2();
        ClassLoader classLoader = C2124q0.f8827a;
        parcelM11021s2.writeInt(z10 ? 1 : 0);
        m11022t2(39, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void setEventInterceptor(InterfaceC1903e2 interfaceC1903e2) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC1903e2);
        m11022t2(34, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void setMeasurementEnabled(boolean z10, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        ClassLoader classLoader = C2124q0.f8827a;
        parcelM11021s2.writeInt(z10 ? 1 : 0);
        parcelM11021s2.writeLong(j10);
        m11022t2(11, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void setUserProperty(String str, String str2, InterfaceC13762a interfaceC13762a, boolean z10, long j10) {
        Parcel parcelM11021s2 = m11021s2();
        parcelM11021s2.writeString(str);
        parcelM11021s2.writeString(str2);
        C2124q0.m11085d(parcelM11021s2, interfaceC13762a);
        parcelM11021s2.writeInt(z10 ? 1 : 0);
        parcelM11021s2.writeLong(j10);
        m11022t2(4, parcelM11021s2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2197u1
    public final void unregisterOnMeasurementEventListener(InterfaceC1903e2 interfaceC1903e2) {
        Parcel parcelM11021s2 = m11021s2();
        C2124q0.m11085d(parcelM11021s2, interfaceC1903e2);
        m11022t2(36, parcelM11021s2);
    }
}
