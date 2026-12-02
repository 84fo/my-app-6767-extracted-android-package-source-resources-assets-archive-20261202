package com.roblox.engine.jni.autovalue;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_RobloxTelemetryEvent extends RobloxTelemetryEvent {
    private final RobloxTelemetryEventConfig config;
    private final RobloxTelemetryEventData data;
    private final String eventType;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_RobloxTelemetryEvent$a */
    public static final class C3095a extends RobloxTelemetryEvent.AbstractC3105a {

        /* JADX INFO: renamed from: a */
        public String f12600a;

        /* JADX INFO: renamed from: b */
        public RobloxTelemetryEventData f12601b;

        /* JADX INFO: renamed from: c */
        public RobloxTelemetryEventConfig f12602c;

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEvent.AbstractC3105a
        /* JADX INFO: renamed from: a */
        public RobloxTelemetryEvent mo16242a() {
            RobloxTelemetryEventData robloxTelemetryEventData;
            RobloxTelemetryEventConfig robloxTelemetryEventConfig;
            String str = this.f12600a;
            if (str != null && (robloxTelemetryEventData = this.f12601b) != null && (robloxTelemetryEventConfig = this.f12602c) != null) {
                return new AutoValue_RobloxTelemetryEvent(str, robloxTelemetryEventData, robloxTelemetryEventConfig);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12600a == null) {
                sb2.append(" eventType");
            }
            if (this.f12601b == null) {
                sb2.append(" data");
            }
            if (this.f12602c == null) {
                sb2.append(" config");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEvent.AbstractC3105a
        /* JADX INFO: renamed from: c */
        public RobloxTelemetryEvent.AbstractC3105a mo16243c(RobloxTelemetryEventConfig robloxTelemetryEventConfig) {
            if (robloxTelemetryEventConfig == null) {
                throw new NullPointerException("Null config");
            }
            this.f12602c = robloxTelemetryEventConfig;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEvent.AbstractC3105a
        /* JADX INFO: renamed from: d */
        public RobloxTelemetryEvent.AbstractC3105a mo16244d(RobloxTelemetryEventData robloxTelemetryEventData) {
            if (robloxTelemetryEventData == null) {
                throw new NullPointerException("Null data");
            }
            this.f12601b = robloxTelemetryEventData;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEvent.AbstractC3105a
        /* JADX INFO: renamed from: e */
        public RobloxTelemetryEvent.AbstractC3105a mo16245e(String str) {
            if (str == null) {
                throw new NullPointerException("Null eventType");
            }
            this.f12600a = str;
            return this;
        }
    }

    @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEvent
    public RobloxTelemetryEventConfig config() {
        return this.config;
    }

    @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEvent
    public RobloxTelemetryEventData data() {
        return this.data;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RobloxTelemetryEvent) {
            RobloxTelemetryEvent robloxTelemetryEvent = (RobloxTelemetryEvent) obj;
            if (this.eventType.equals(robloxTelemetryEvent.eventType()) && this.data.equals(robloxTelemetryEvent.data()) && this.config.equals(robloxTelemetryEvent.config())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEvent
    public String eventType() {
        return this.eventType;
    }

    public int hashCode() {
        return ((((this.eventType.hashCode() ^ 1000003) * 1000003) ^ this.data.hashCode()) * 1000003) ^ this.config.hashCode();
    }

    public String toString() {
        return "RobloxTelemetryEvent{eventType=" + this.eventType + ", data=" + this.data + ", config=" + this.config + "}";
    }

    private AutoValue_RobloxTelemetryEvent(String str, RobloxTelemetryEventData robloxTelemetryEventData, RobloxTelemetryEventConfig robloxTelemetryEventConfig) {
        this.eventType = str;
        this.data = robloxTelemetryEventData;
        this.config = robloxTelemetryEventConfig;
    }
}
