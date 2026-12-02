package com.roblox.engine.jni.autovalue;

import android.util.Pair;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class AutoValue_RobloxTelemetryEventData extends RobloxTelemetryEventData {
    private final List<Pair<String, String>> customStringFields;
    private final String eventContext;
    private final List<String> standardizedFields;

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.AutoValue_RobloxTelemetryEventData$a */
    public static final class C3097a extends RobloxTelemetryEventData.AbstractC3107a {

        /* JADX INFO: renamed from: a */
        public String f12607a;

        /* JADX INFO: renamed from: b */
        public List<Pair<String, String>> f12608b;

        /* JADX INFO: renamed from: c */
        public List<String> f12609c;

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventData.AbstractC3107a
        /* JADX INFO: renamed from: a */
        public RobloxTelemetryEventData mo16250a() {
            List<Pair<String, String>> list;
            List<String> list2;
            String str = this.f12607a;
            if (str != null && (list = this.f12608b) != null && (list2 = this.f12609c) != null) {
                return new AutoValue_RobloxTelemetryEventData(str, list, list2);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12607a == null) {
                sb2.append(" eventContext");
            }
            if (this.f12608b == null) {
                sb2.append(" customStringFields");
            }
            if (this.f12609c == null) {
                sb2.append(" standardizedFields");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb2));
        }

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventData.AbstractC3107a
        /* JADX INFO: renamed from: c */
        public RobloxTelemetryEventData.AbstractC3107a mo16251c(List<Pair<String, String>> list) {
            if (list == null) {
                throw new NullPointerException("Null customStringFields");
            }
            this.f12608b = list;
            return this;
        }

        @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventData.AbstractC3107a
        /* JADX INFO: renamed from: d */
        public RobloxTelemetryEventData.AbstractC3107a mo16252d(List<String> list) {
            if (list == null) {
                throw new NullPointerException("Null standardizedFields");
            }
            this.f12609c = list;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public RobloxTelemetryEventData.AbstractC3107a m16253e(String str) {
            if (str == null) {
                throw new NullPointerException("Null eventContext");
            }
            this.f12607a = str;
            return this;
        }
    }

    @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventData
    public List<Pair<String, String>> customStringFields() {
        return this.customStringFields;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RobloxTelemetryEventData) {
            RobloxTelemetryEventData robloxTelemetryEventData = (RobloxTelemetryEventData) obj;
            if (this.eventContext.equals(robloxTelemetryEventData.eventContext()) && this.customStringFields.equals(robloxTelemetryEventData.customStringFields()) && this.standardizedFields.equals(robloxTelemetryEventData.standardizedFields())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventData
    public String eventContext() {
        return this.eventContext;
    }

    public int hashCode() {
        return ((((this.eventContext.hashCode() ^ 1000003) * 1000003) ^ this.customStringFields.hashCode()) * 1000003) ^ this.standardizedFields.hashCode();
    }

    @Override // com.roblox.engine.jni.autovalue.RobloxTelemetryEventData
    public List<String> standardizedFields() {
        return this.standardizedFields;
    }

    public String toString() {
        return "RobloxTelemetryEventData{eventContext=" + this.eventContext + ", customStringFields=" + this.customStringFields + ", standardizedFields=" + this.standardizedFields + "}";
    }

    private AutoValue_RobloxTelemetryEventData(String str, List<Pair<String, String>> list, List<String> list2) {
        this.eventContext = str;
        this.customStringFields = list;
        this.standardizedFields = list2;
    }
}
