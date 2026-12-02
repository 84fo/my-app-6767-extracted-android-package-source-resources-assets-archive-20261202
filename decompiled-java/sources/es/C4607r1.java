package es;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p093e3.AbstractC4035m;
import p093e3.C4028i0;
import p093e3.C4030j0;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.Charsets;

/* JADX INFO: renamed from: es.r1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\" \u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m29992d2 = {"Le3/m;", BuildConfig.FLAVOR, "a", "(Le3/m;)Ljava/lang/String;", "getResponseData$annotations", "(Le3/m;)V", "responseData", "ui_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4607r1 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final String m22011a(@NotNull AbstractC4035m abstractC4035m) {
        Intrinsics.checkNotNullParameter(abstractC4035m, "<this>");
        try {
            if (abstractC4035m instanceof C4030j0) {
                return ((C4030j0) abstractC4035m).getCredentialJson();
            }
            if (!(abstractC4035m instanceof C4028i0)) {
                return null;
            }
            byte[] byteArray = abstractC4035m.getData().getByteArray("identityToken");
            String str = byteArray != null ? new String(byteArray, Charsets.UTF_8) : null;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data", new JSONObject(str));
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
