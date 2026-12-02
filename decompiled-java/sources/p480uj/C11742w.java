package p480uj;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p422rj.C10748h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uj.w */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lorg/json/JSONObject;", BuildConfig.FLAVOR, "key", "a", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", BuildConfig.FLAVOR, "condition", "Lkotlin/Function0;", "message", BuildConfig.FLAVOR, "b", "(ZLkotlin/jvm/functions/Function0;)V", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11742w {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final String m45463a(@NotNull JSONObject jSONObject, @NotNull String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (jSONObject.isNull(key)) {
            return null;
        }
        return jSONObject.getString(key);
    }

    /* JADX INFO: renamed from: b */
    public static final void m45464b(boolean z10, @NotNull Function0<String> message) throws C10748h {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!z10) {
            throw new C10748h(message.invoke());
        }
    }
}
