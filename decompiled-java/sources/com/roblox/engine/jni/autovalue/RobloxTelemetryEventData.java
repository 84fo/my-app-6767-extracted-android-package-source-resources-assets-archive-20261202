package com.roblox.engine.jni.autovalue;

import android.util.Pair;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class RobloxTelemetryEventData {
    public static final String STANDARDIZED_FIELD_KEY_ADD_OS_INFO = "addOSInfo";
    public static final String STANDARDIZED_FIELD_KEY_ADD_PLACE_ID = "addPlaceId";
    public static final String STANDARDIZED_FIELD_KEY_ADD_PLACE_INSTANCE_ID = "addPlaceInstanceId";
    public static final String STANDARDIZED_FIELD_KEY_ADD_PLACE_SESSION_ID = "addSessionId";
    public static final String STANDARDIZED_FIELD_KEY_ADD_PLAY_SESSION_ID = "addPlaySessionId";
    public static final String STANDARDIZED_FIELD_KEY_ADD_universe_ID = "addUniverseId";

    /* JADX INFO: renamed from: com.roblox.engine.jni.autovalue.RobloxTelemetryEventData$a */
    public static abstract class AbstractC3107a {
        /* JADX INFO: renamed from: a */
        public abstract RobloxTelemetryEventData mo16250a();

        /* JADX INFO: renamed from: b */
        public final RobloxTelemetryEventData m16292b() {
            return mo16250a();
        }

        /* JADX INFO: renamed from: c */
        public abstract AbstractC3107a mo16251c(List<Pair<String, String>> list);

        /* JADX INFO: renamed from: d */
        public abstract AbstractC3107a mo16252d(List<String> list);
    }

    public static AbstractC3107a builder() {
        return new AutoValue_RobloxTelemetryEventData.C3097a().m16253e(BuildConfig.FLAVOR).mo16251c(new ArrayList()).mo16252d(new ArrayList());
    }

    public abstract List<Pair<String, String>> customStringFields();

    public abstract String eventContext();

    public abstract List<String> standardizedFields();
}
