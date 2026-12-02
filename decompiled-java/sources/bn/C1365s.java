package bn;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: bn.s */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m29992d2 = {"Lbn/s;", BuildConfig.FLAVOR, "<init>", "()V", "Lkotlin/Function0;", BuildConfig.FLAVOR, "isEnabled", "Lorg/json/JSONObject;", "a", "(Lkotlin/jvm/functions/Function0;)Lorg/json/JSONObject;", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1365s {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C1365s f5800a = new C1365s();

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final JSONObject m7553a(@NotNull Function0<Boolean> isEnabled) throws JSONException {
        Intrinsics.checkNotNullParameter(isEnabled, "isEnabled");
        JSONObject jSONObjectPut = new JSONObject().put("enabled", isEnabled.invoke().booleanValue());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }
}
