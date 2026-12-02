package zm;

import com.github.luben.zstd.BuildConfig;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEvent;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventConfig;
import com.roblox.engine.jni.autovalue.RobloxTelemetryEventData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: zm.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0018\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {BuildConfig.FLAVOR, "eventName", BuildConfig.FLAVOR, "Lkotlin/Pair;", "customFields", BuildConfig.FLAVOR, "throttlingHundredthPercentage", "Lcom/roblox/engine/jni/autovalue/RobloxTelemetryEvent;", "a", "(Ljava/lang/String;Ljava/util/List;I)Lcom/roblox/engine/jni/autovalue/RobloxTelemetryEvent;", "universalapp_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13874b {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final RobloxTelemetryEvent m52476a(@NotNull String eventName, @NotNull List<Pair<String, String>> customFields, int i10) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(customFields, "customFields");
        List<String> listM30201d = C7218o.m30201d(RobloxTelemetryEventConfig.EVENT_INGEST_BACKEND);
        List<String> listM30201d2 = C7218o.m30201d(RobloxTelemetryEventData.STANDARDIZED_FIELD_KEY_ADD_OS_INFO);
        List<Pair<String, String>> list = customFields;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(android.util.Pair.create((String) pair.m29998a(), (String) pair.m29999b()));
        }
        RobloxTelemetryEvent robloxTelemetryEventM16290b = RobloxTelemetryEvent.builder().mo16245e(RobloxTelemetryEvent.ROBLOX_TELEMETRY_EVENT_TYPE).mo16243c(RobloxTelemetryEventConfig.builder().mo16247c(listM30201d).mo16249e(i10).mo16248d(eventName).m16291b()).mo16244d(RobloxTelemetryEventData.builder().mo16252d(listM30201d2).mo16251c(arrayList).m16292b()).m16290b();
        Intrinsics.checkNotNullExpressionValue(robloxTelemetryEventM16290b, "build(...)");
        return robloxTelemetryEventM16290b;
    }
}
