package p340ok;

import android.util.Log;
import com.appsflyer.sdk_base.referrer.Payload;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ok.o */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m29992d2 = {"Lorg/json/JSONObject;", Payload.SOURCE, BuildConfig.FLAVOR, "a", "(Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "utils_googleRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9719o {
    /* JADX INFO: renamed from: a */
    public static final void m38939a(@NotNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        Object objM52691b;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 == null) {
            return;
        }
        try {
            C13946n.Companion companion = C13946n.INSTANCE;
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
            objM52691b = C13946n.m52691b(Unit.f28062a);
        } catch (Throwable th2) {
            C13946n.Companion companion2 = C13946n.INSTANCE;
            objM52691b = C13946n.m52691b(C13947o.m52700a(th2));
        }
        Throwable thM52694e = C13946n.m52694e(objM52691b);
        if (thM52694e != null) {
            Log.e("JSONObjectUtils", "merge: ", thM52694e);
        }
    }
}
