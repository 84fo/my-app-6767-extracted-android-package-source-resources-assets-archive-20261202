package com.roblox.engine.jni.autovalue;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RobloxTelemetryEventConfig {
    public static final String EPHEMERAL_COUNTER_BACKEND = "EphemeralCounter";
    public static final String EVENT_INGEST_BACKEND = "EventIngest";
    public static final String POINTS_BACKEND = "Points";

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig$a */
    public static abstract class AbstractC3106a {
        /* JADX INFO: renamed from: a */
        public abstract RobloxTelemetryEventConfig mo16246a();

        /* JADX INFO: renamed from: b */
        public final RobloxTelemetryEventConfig m16291b() {
            return mo16246a();
        }

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3106a mo16247c(List<String> list);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3106a mo16248d(String str);

        /* JADX INFO: renamed from: e */
        public abstract AbstractC3106a mo16249e(int i10);
    }

    public static AbstractC3106a builder() {
        return new AutoValue_RobloxTelemetryEventConfig.C3096a().mo16249e(0).mo16247c(new ArrayList());
    }

    public abstract List<String> backEnds();

    public abstract String eventName();

    public abstract int throttlingHundredthPercentage();
}
