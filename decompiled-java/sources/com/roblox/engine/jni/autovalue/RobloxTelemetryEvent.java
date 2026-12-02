package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RobloxTelemetryEvent {
    public static final String EPHEMERAL_COUNTER_EVENT_TYPE = "EphemeralCounter";
    public static final String EPHEMERAL_STAT_EVENT_TYPE = "EphemeralStat";
    public static final String ROBLOX_TELEMETRY_EVENT_TYPE = "RobloxTelemetry";

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.RobloxTelemetryEvent$a */
    public static abstract class AbstractC3105a {
        /* JADX INFO: renamed from: a */
        public abstract RobloxTelemetryEvent mo16242a();

        /* JADX INFO: renamed from: b */
        public final RobloxTelemetryEvent m16290b() {
            return mo16242a();
        }

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3105a mo16243c(RobloxTelemetryEventConfig robloxTelemetryEventConfig);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3105a mo16244d(RobloxTelemetryEventData robloxTelemetryEventData);

        /* JADX INFO: renamed from: e */
        public abstract AbstractC3105a mo16245e(String str);
    }

    public static AbstractC3105a builder() {
        return new AutoValue_RobloxTelemetryEvent.C3095a();
    }

    public abstract RobloxTelemetryEventConfig config();

    public abstract RobloxTelemetryEventData data();

    public abstract String eventType();
}
