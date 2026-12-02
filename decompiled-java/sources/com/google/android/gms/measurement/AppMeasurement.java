package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.C1960h2;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p307nb.AbstractC8664c;
import p307nb.C8662a;
import p307nb.C8663b;
import p329o9.C9177s;
import p331ob.C9397l7;
import p331ob.C9500r8;
import p331ob.InterfaceC9582wa;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: b */
    public static volatile AppMeasurement f9636b;

    /* JADX INFO: renamed from: a */
    public final AbstractC8664c f9637a;

    public static class ConditionalUserProperty {

        @Keep
        public boolean mActive;

        @NonNull
        @Keep
        public String mAppId;

        @Keep
        public long mCreationTimestamp;

        @NonNull
        @Keep
        public String mExpiredEventName;

        @NonNull
        @Keep
        public Bundle mExpiredEventParams;

        @NonNull
        @Keep
        public String mName;

        @NonNull
        @Keep
        public String mOrigin;

        @Keep
        public long mTimeToLive;

        @NonNull
        @Keep
        public String mTimedOutEventName;

        @NonNull
        @Keep
        public Bundle mTimedOutEventParams;

        @NonNull
        @Keep
        public String mTriggerEventName;

        @Keep
        public long mTriggerTimeout;

        @NonNull
        @Keep
        public String mTriggeredEventName;

        @NonNull
        @Keep
        public Bundle mTriggeredEventParams;

        @Keep
        public long mTriggeredTimestamp;

        @NonNull
        @Keep
        public Object mValue;

        public ConditionalUserProperty() {
        }

        public ConditionalUserProperty(@NonNull Bundle bundle) {
            C9177s.m37507l(bundle);
            this.mAppId = (String) C9500r8.m38162b(bundle, "app_id", String.class, null);
            this.mOrigin = (String) C9500r8.m38162b(bundle, "origin", String.class, null);
            this.mName = (String) C9500r8.m38162b(bundle, "name", String.class, null);
            this.mValue = C9500r8.m38162b(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) C9500r8.m38162b(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) C9500r8.m38162b(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) C9500r8.m38162b(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) C9500r8.m38162b(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) C9500r8.m38162b(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) C9500r8.m38162b(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) C9500r8.m38162b(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) C9500r8.m38162b(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) C9500r8.m38162b(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) C9500r8.m38162b(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
            this.mCreationTimestamp = ((Long) C9500r8.m38162b(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) C9500r8.m38162b(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(C9397l7 c9397l7) {
        this.f9637a = new C8662a(c9397l7);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @NonNull
    @Keep
    @Deprecated
    public static AppMeasurement getInstance(@NonNull Context context) {
        if (f9636b == null) {
            synchronized (AppMeasurement.class) {
                if (f9636b == null) {
                    InterfaceC9582wa interfaceC9582wa = (InterfaceC9582wa) FirebaseAnalytics.class.getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    if (interfaceC9582wa != null) {
                        f9636b = new AppMeasurement(interfaceC9582wa);
                    } else {
                        f9636b = new AppMeasurement(C9397l7.m37980O(context, new C1960h2(0L, 0L, true, null, null), null));
                    }
                }
            }
        }
        return f9636b;
    }

    @Keep
    public void beginAdUnitExposure(@NonNull String str) {
        this.f9637a.mo28916h(str);
    }

    @Keep
    public void clearConditionalUserProperty(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.f9637a.mo28919k(str, str2, bundle);
    }

    @Keep
    public void endAdUnitExposure(@NonNull String str) {
        this.f9637a.mo28911c(str);
    }

    @Keep
    public long generateEventId() {
        return this.f9637a.mo28914f();
    }

    @NonNull
    @Keep
    public String getAppInstanceId() {
        return this.f9637a.mo28913e();
    }

    @NonNull
    @Keep
    public List<ConditionalUserProperty> getConditionalUserProperties(@NonNull String str, @NonNull String str2) {
        List listMo28920l = this.f9637a.mo28920l(str, str2);
        ArrayList arrayList = new ArrayList(listMo28920l == null ? 0 : listMo28920l.size());
        Iterator it = listMo28920l.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty((Bundle) it.next()));
        }
        return arrayList;
    }

    @NonNull
    @Keep
    public String getCurrentScreenClass() {
        return this.f9637a.mo28912d();
    }

    @NonNull
    @Keep
    public String getCurrentScreenName() {
        return this.f9637a.zzh();
    }

    @NonNull
    @Keep
    public String getGmpAppId() {
        return this.f9637a.mo28915g();
    }

    @Keep
    public int getMaxUserProperties(@NonNull String str) {
        return this.f9637a.mo28917i(str);
    }

    @NonNull
    @Keep
    public Map<String, Object> getUserProperties(@NonNull String str, @NonNull String str2, boolean z10) {
        return this.f9637a.mo28918j(str, str2, z10);
    }

    @Keep
    public void logEventInternal(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        this.f9637a.mo28909a(str, str2, bundle);
    }

    @Keep
    public void setConditionalUserProperty(@NonNull ConditionalUserProperty conditionalUserProperty) {
        C9177s.m37507l(conditionalUserProperty);
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            C9500r8.m38161a(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        AbstractC8664c abstractC8664c = this.f9637a;
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        abstractC8664c.mo28910b(bundle);
    }

    public AppMeasurement(InterfaceC9582wa interfaceC9582wa) {
        this.f9637a = new C8663b(interfaceC9582wa);
    }
}
