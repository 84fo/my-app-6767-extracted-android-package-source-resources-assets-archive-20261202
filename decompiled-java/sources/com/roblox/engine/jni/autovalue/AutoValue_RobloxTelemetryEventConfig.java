package com.roblox.engine.jni.autovalue;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_RobloxTelemetryEventConfig extends RobloxTelemetryEventConfig {
    private final List<String> backEnds;
    private final String eventName;
    private final int throttlingHundredthPercentage;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_RobloxTelemetryEventConfig$a */
    public static final class C3096a extends RobloxTelemetryEventConfig.AbstractC3106a {

        /* JADX INFO: renamed from: a */
        public String f12603a;

        /* JADX INFO: renamed from: b */
        public List<String> f12604b;

        /* JADX INFO: renamed from: c */
        public int f12605c;

        /* JADX INFO: renamed from: d */
        public byte f12606d;

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig.AbstractC3106a
        /* JADX INFO: renamed from: a */
        public RobloxTelemetryEventConfig mo16246a() {
            String str;
            List<String> list;
            if (this.f12606d == 1 && (str = this.f12603a) != null && (list = this.f12604b) != null) {
                return new AutoValue_RobloxTelemetryEventConfig(str, list, this.f12605c);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12603a == null) {
                sb2.append(" eventName");
            }
            if (this.f12604b == null) {
                sb2.append(" backEnds");
            }
            if ((1 & this.f12606d) == 0) {
                sb2.append(" throttlingHundredthPercentage");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig.AbstractC3106a
        /* JADX INFO: renamed from: c */
        public RobloxTelemetryEventConfig.AbstractC3106a mo16247c(List<String> list) {
            if (list == null) {
                throw new NullPointerException("Null backEnds");
            }
            this.f12604b = list;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig.AbstractC3106a
        /* JADX INFO: renamed from: d */
        public RobloxTelemetryEventConfig.AbstractC3106a mo16248d(String str) {
            if (str == null) {
                throw new NullPointerException("Null eventName");
            }
            this.f12603a = str;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig.AbstractC3106a
        /* JADX INFO: renamed from: e */
        public RobloxTelemetryEventConfig.AbstractC3106a mo16249e(int i10) {
            this.f12605c = i10;
            this.f12606d = (byte) (this.f12606d | 1);
            return this;
        }
    }

    @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig
    public List<String> backEnds() {
        return this.backEnds;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RobloxTelemetryEventConfig) {
            RobloxTelemetryEventConfig robloxTelemetryEventConfig = (RobloxTelemetryEventConfig) obj;
            if (this.eventName.equals(robloxTelemetryEventConfig.eventName()) && this.backEnds.equals(robloxTelemetryEventConfig.backEnds()) && this.throttlingHundredthPercentage == robloxTelemetryEventConfig.throttlingHundredthPercentage()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig
    public String eventName() {
        return this.eventName;
    }

    public int hashCode() {
        return ((((this.eventName.hashCode() ^ 1000003) * 1000003) ^ this.backEnds.hashCode()) * 1000003) ^ this.throttlingHundredthPercentage;
    }

    @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig
    public int throttlingHundredthPercentage() {
        return this.throttlingHundredthPercentage;
    }

    public String toString() {
        return "RobloxTelemetryEventConfig{eventName=" + this.eventName + ", backEnds=" + this.backEnds + ", throttlingHundredthPercentage=" + this.throttlingHundredthPercentage + "}";
    }

    private AutoValue_RobloxTelemetryEventConfig(String str, List<String> list, int i10) {
        this.eventName = str;
        this.backEnds = list;
        this.throttlingHundredthPercentage = i10;
    }
}
