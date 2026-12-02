package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import backtraceio.library.services.BacktraceMetrics;
import com.appsflyer.share.attribution.RequestError;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.mlkit.vision.common.InputImage;
import java.util.HashMap;
import p617z9.InterfaceC13762a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t1 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractBinderC2179t1 extends BinderC2106p0 implements InterfaceC2197u1 {
    public AbstractBinderC2179t1() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static InterfaceC2197u1 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC2197u1 ? (InterfaceC2197u1) iInterfaceQueryLocalInterface : new C2161s1(iBinder);
    }

    @Override // com.google.android.gms.internal.measurement.BinderC2106p0
    /* JADX INFO: renamed from: r2 */
    public final boolean mo10092r2(int i10, Parcel parcel, Parcel parcel2, int i11) {
        InterfaceC2251x1 c2215v1 = null;
        InterfaceC1827a2 c2269y1 = null;
        InterfaceC2251x1 c2215v2 = null;
        InterfaceC2251x1 c2215v3 = null;
        InterfaceC2251x1 c2215v4 = null;
        InterfaceC2251x1 c2215v5 = null;
        InterfaceC1903e2 c1846b2 = null;
        InterfaceC1903e2 c1846b3 = null;
        InterfaceC1903e2 c1846b4 = null;
        InterfaceC2251x1 c2215v6 = null;
        InterfaceC2251x1 c2215v7 = null;
        InterfaceC2251x1 c2215v8 = null;
        InterfaceC2251x1 c2215v9 = null;
        InterfaceC2251x1 c2215v10 = null;
        InterfaceC2251x1 c2215v11 = null;
        InterfaceC1941g2 c1922f2 = null;
        InterfaceC2251x1 c2215v12 = null;
        InterfaceC2251x1 c2215v13 = null;
        InterfaceC2251x1 c2215v14 = null;
        InterfaceC2251x1 c2215v15 = null;
        InterfaceC2251x1 c2215v16 = null;
        switch (i10) {
            case 1:
                InterfaceC13762a interfaceC13762aM52294s2 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                C1960h2 c1960h2 = (C1960h2) C2124q0.m11083b(parcel, C1960h2.CREATOR);
                long j10 = parcel.readLong();
                C2124q0.m11087f(parcel);
                initialize(interfaceC13762aM52294s2, c1960h2, j10);
                break;
            case 2:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                boolean zM11082a = C2124q0.m11082a(parcel);
                boolean zM11082a2 = C2124q0.m11082a(parcel);
                long j11 = parcel.readLong();
                C2124q0.m11087f(parcel);
                logEvent(string, string2, bundle, zM11082a, zM11082a2, j11);
                break;
            case 3:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                Bundle bundle2 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v1 = iInterfaceQueryLocalInterface instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface : new C2215v1(strongBinder);
                }
                long j12 = parcel.readLong();
                C2124q0.m11087f(parcel);
                logEventAndBundle(string3, string4, bundle2, c2215v1, j12);
                break;
            case 4:
                String string5 = parcel.readString();
                String string6 = parcel.readString();
                InterfaceC13762a interfaceC13762aM52294s3 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                boolean zM11082a3 = C2124q0.m11082a(parcel);
                long j13 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setUserProperty(string5, string6, interfaceC13762aM52294s3, zM11082a3, j13);
                break;
            case 5:
                String string7 = parcel.readString();
                String string8 = parcel.readString();
                boolean zM11082a4 = C2124q0.m11082a(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v16 = iInterfaceQueryLocalInterface2 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface2 : new C2215v1(strongBinder2);
                }
                C2124q0.m11087f(parcel);
                getUserProperties(string7, string8, zM11082a4, c2215v16);
                break;
            case 6:
                String string9 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v15 = iInterfaceQueryLocalInterface3 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface3 : new C2215v1(strongBinder3);
                }
                C2124q0.m11087f(parcel);
                getMaxUserProperties(string9, c2215v15);
                break;
            case 7:
                String string10 = parcel.readString();
                long j14 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setUserId(string10, j14);
                break;
            case 8:
                Bundle bundle3 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                long j15 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setConditionalUserProperty(bundle3, j15);
                break;
            case 9:
                String string11 = parcel.readString();
                String string12 = parcel.readString();
                Bundle bundle4 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                C2124q0.m11087f(parcel);
                clearConditionalUserProperty(string11, string12, bundle4);
                break;
            case 10:
                String string13 = parcel.readString();
                String string14 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v14 = iInterfaceQueryLocalInterface4 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface4 : new C2215v1(strongBinder4);
                }
                C2124q0.m11087f(parcel);
                getConditionalUserProperties(string13, string14, c2215v14);
                break;
            case 11:
                boolean zM11082a5 = C2124q0.m11082a(parcel);
                long j16 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setMeasurementEnabled(zM11082a5, j16);
                break;
            case 12:
                long j17 = parcel.readLong();
                C2124q0.m11087f(parcel);
                resetAnalyticsData(j17);
                break;
            case 13:
                long j18 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setMinimumSessionDuration(j18);
                break;
            case 14:
                long j19 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setSessionTimeoutDuration(j19);
                break;
            case 15:
                InterfaceC13762a interfaceC13762aM52294s4 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                String string15 = parcel.readString();
                String string16 = parcel.readString();
                long j20 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setCurrentScreen(interfaceC13762aM52294s4, string15, string16, j20);
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v13 = iInterfaceQueryLocalInterface5 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface5 : new C2215v1(strongBinder5);
                }
                C2124q0.m11087f(parcel);
                getCurrentScreenName(c2215v13);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v12 = iInterfaceQueryLocalInterface6 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface6 : new C2215v1(strongBinder6);
                }
                C2124q0.m11087f(parcel);
                getCurrentScreenClass(c2215v12);
                break;
            case MlKitException.UNSUPPORTED /* 18 */:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    c1922f2 = iInterfaceQueryLocalInterface7 instanceof InterfaceC1941g2 ? (InterfaceC1941g2) iInterfaceQueryLocalInterface7 : new C1922f2(strongBinder7);
                }
                C2124q0.m11087f(parcel);
                setInstanceIdProvider(c1922f2);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v11 = iInterfaceQueryLocalInterface8 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface8 : new C2215v1(strongBinder8);
                }
                C2124q0.m11087f(parcel);
                getCachedAppInstanceId(c2215v11);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v10 = iInterfaceQueryLocalInterface9 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface9 : new C2215v1(strongBinder9);
                }
                C2124q0.m11087f(parcel);
                getAppInstanceId(c2215v10);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v9 = iInterfaceQueryLocalInterface10 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface10 : new C2215v1(strongBinder10);
                }
                C2124q0.m11087f(parcel);
                getGmpAppId(c2215v9);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v8 = iInterfaceQueryLocalInterface11 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface11 : new C2215v1(strongBinder11);
                }
                C2124q0.m11087f(parcel);
                generateEventId(c2215v8);
                break;
            case 23:
                String string17 = parcel.readString();
                long j21 = parcel.readLong();
                C2124q0.m11087f(parcel);
                beginAdUnitExposure(string17, j21);
                break;
            case 24:
                String string18 = parcel.readString();
                long j22 = parcel.readLong();
                C2124q0.m11087f(parcel);
                endAdUnitExposure(string18, j22);
                break;
            case 25:
                InterfaceC13762a interfaceC13762aM52294s5 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                long j23 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityStarted(interfaceC13762aM52294s5, j23);
                break;
            case 26:
                InterfaceC13762a interfaceC13762aM52294s6 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                long j24 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityStopped(interfaceC13762aM52294s6, j24);
                break;
            case 27:
                InterfaceC13762a interfaceC13762aM52294s7 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                Bundle bundle5 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                long j25 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityCreated(interfaceC13762aM52294s7, bundle5, j25);
                break;
            case 28:
                InterfaceC13762a interfaceC13762aM52294s8 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                long j26 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityDestroyed(interfaceC13762aM52294s8, j26);
                break;
            case 29:
                InterfaceC13762a interfaceC13762aM52294s9 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                long j27 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityPaused(interfaceC13762aM52294s9, j27);
                break;
            case BacktraceMetrics.defaultTimeIntervalInMin /* 30 */:
                InterfaceC13762a interfaceC13762aM52294s10 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                long j28 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityResumed(interfaceC13762aM52294s10, j28);
                break;
            case 31:
                InterfaceC13762a interfaceC13762aM52294s11 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v7 = iInterfaceQueryLocalInterface12 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface12 : new C2215v1(strongBinder12);
                }
                long j29 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivitySaveInstanceState(interfaceC13762aM52294s11, c2215v7, j29);
                break;
            case Barcode.FORMAT_EAN_13 /* 32 */:
                Bundle bundle6 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v6 = iInterfaceQueryLocalInterface13 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface13 : new C2215v1(strongBinder13);
                }
                long j30 = parcel.readLong();
                C2124q0.m11087f(parcel);
                performAction(bundle6, c2215v6, j30);
                break;
            case 33:
                int i12 = parcel.readInt();
                String string19 = parcel.readString();
                InterfaceC13762a interfaceC13762aM52294s12 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                InterfaceC13762a interfaceC13762aM52294s13 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                InterfaceC13762a interfaceC13762aM52294s14 = InterfaceC13762a.a.m52294s2(parcel.readStrongBinder());
                C2124q0.m11087f(parcel);
                logHealthData(i12, string19, interfaceC13762aM52294s12, interfaceC13762aM52294s13, interfaceC13762aM52294s14);
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c1846b4 = iInterfaceQueryLocalInterface14 instanceof InterfaceC1903e2 ? (InterfaceC1903e2) iInterfaceQueryLocalInterface14 : new C1846b2(strongBinder14);
                }
                C2124q0.m11087f(parcel);
                setEventInterceptor(c1846b4);
                break;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c1846b3 = iInterfaceQueryLocalInterface15 instanceof InterfaceC1903e2 ? (InterfaceC1903e2) iInterfaceQueryLocalInterface15 : new C1846b2(strongBinder15);
                }
                C2124q0.m11087f(parcel);
                registerOnMeasurementEventListener(c1846b3);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    c1846b2 = iInterfaceQueryLocalInterface16 instanceof InterfaceC1903e2 ? (InterfaceC1903e2) iInterfaceQueryLocalInterface16 : new C1846b2(strongBinder16);
                }
                C2124q0.m11087f(parcel);
                unregisterOnMeasurementEventListener(c1846b2);
                break;
            case 37:
                HashMap mapM11086e = C2124q0.m11086e(parcel);
                C2124q0.m11087f(parcel);
                initForTests(mapM11086e);
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v5 = iInterfaceQueryLocalInterface17 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface17 : new C2215v1(strongBinder17);
                }
                int i13 = parcel.readInt();
                C2124q0.m11087f(parcel);
                getTestFlag(c2215v5, i13);
                break;
            case 39:
                boolean zM11082a6 = C2124q0.m11082a(parcel);
                C2124q0.m11087f(parcel);
                setDataCollectionEnabled(zM11082a6);
                break;
            case RequestError.NETWORK_FAILURE /* 40 */:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v4 = iInterfaceQueryLocalInterface18 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface18 : new C2215v1(strongBinder18);
                }
                C2124q0.m11087f(parcel);
                isDataCollectionEnabled(c2215v4);
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
            case 47:
            case 49:
            default:
                return false;
            case 42:
                Bundle bundle7 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                C2124q0.m11087f(parcel);
                setDefaultEventParameters(bundle7);
                break;
            case 43:
                long j31 = parcel.readLong();
                C2124q0.m11087f(parcel);
                clearMeasurementEnabled(j31);
                break;
            case 44:
                Bundle bundle8 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                long j32 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setConsent(bundle8, j32);
                break;
            case 45:
                Bundle bundle9 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                long j33 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setConsentThirdParty(bundle9, j33);
                break;
            case 46:
                IBinder strongBinder19 = parcel.readStrongBinder();
                if (strongBinder19 != null) {
                    IInterface iInterfaceQueryLocalInterface19 = strongBinder19.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v3 = iInterfaceQueryLocalInterface19 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface19 : new C2215v1(strongBinder19);
                }
                C2124q0.m11087f(parcel);
                getSessionId(c2215v3);
                break;
            case 48:
                Intent intent = (Intent) C2124q0.m11083b(parcel, Intent.CREATOR);
                C2124q0.m11087f(parcel);
                setSgtmDebugInfo(intent);
                break;
            case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                C1997j2 c1997j2 = (C1997j2) C2124q0.m11083b(parcel, C1997j2.CREATOR);
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                long j34 = parcel.readLong();
                C2124q0.m11087f(parcel);
                setCurrentScreenByScionActivityInfo(c1997j2, string20, string21, j34);
                break;
            case 51:
                C1997j2 c1997j3 = (C1997j2) C2124q0.m11083b(parcel, C1997j2.CREATOR);
                long j35 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityStartedByScionActivityInfo(c1997j3, j35);
                break;
            case 52:
                C1997j2 c1997j4 = (C1997j2) C2124q0.m11083b(parcel, C1997j2.CREATOR);
                long j36 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityStoppedByScionActivityInfo(c1997j4, j36);
                break;
            case 53:
                C1997j2 c1997j5 = (C1997j2) C2124q0.m11083b(parcel, C1997j2.CREATOR);
                Bundle bundle10 = (Bundle) C2124q0.m11083b(parcel, Bundle.CREATOR);
                long j37 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityCreatedByScionActivityInfo(c1997j5, bundle10, j37);
                break;
            case 54:
                C1997j2 c1997j6 = (C1997j2) C2124q0.m11083b(parcel, C1997j2.CREATOR);
                long j38 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityDestroyedByScionActivityInfo(c1997j6, j38);
                break;
            case 55:
                C1997j2 c1997j7 = (C1997j2) C2124q0.m11083b(parcel, C1997j2.CREATOR);
                long j39 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityPausedByScionActivityInfo(c1997j7, j39);
                break;
            case 56:
                C1997j2 c1997j8 = (C1997j2) C2124q0.m11083b(parcel, C1997j2.CREATOR);
                long j40 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivityResumedByScionActivityInfo(c1997j8, j40);
                break;
            case 57:
                C1997j2 c1997j9 = (C1997j2) C2124q0.m11083b(parcel, C1997j2.CREATOR);
                IBinder strongBinder20 = parcel.readStrongBinder();
                if (strongBinder20 != null) {
                    IInterface iInterfaceQueryLocalInterface20 = strongBinder20.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    c2215v2 = iInterfaceQueryLocalInterface20 instanceof InterfaceC2251x1 ? (InterfaceC2251x1) iInterfaceQueryLocalInterface20 : new C2215v1(strongBinder20);
                }
                long j41 = parcel.readLong();
                C2124q0.m11087f(parcel);
                onActivitySaveInstanceStateByScionActivityInfo(c1997j9, c2215v2, j41);
                break;
            case 58:
                IBinder strongBinder21 = parcel.readStrongBinder();
                if (strongBinder21 != null) {
                    IInterface iInterfaceQueryLocalInterface21 = strongBinder21.queryLocalInterface("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
                    c2269y1 = iInterfaceQueryLocalInterface21 instanceof InterfaceC1827a2 ? (InterfaceC1827a2) iInterfaceQueryLocalInterface21 : new C2269y1(strongBinder21);
                }
                C2124q0.m11087f(parcel);
                retrieveAndUploadBatches(c2269y1);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
