package p539wo;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.NextStep;
import java.util.Iterator;
import java.util.List;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;

/* JADX INFO: renamed from: wo.p */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a5\u0010\u0006\u001a\u0004\u0018\u00010\u0002*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/NextStep$GovernmentId$LocalizationOverride;", BuildConfig.FLAVOR, "countryCode", "idClass", "page", "b", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "government-id_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12656p {
    /* JADX INFO: renamed from: b */
    public static final String m48346b(List<NextStep.GovernmentId.LocalizationOverride> list, String str, String str2, String str3) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            NextStep.GovernmentId.LocalizationOverride localizationOverride = (NextStep.GovernmentId.LocalizationOverride) next;
            if (C7318x.m30622E(localizationOverride.getCountryCode(), str, true) && Intrinsics.m30301c(localizationOverride.getPage(), str3) && (Intrinsics.m30301c(localizationOverride.getIdClass(), str2) || localizationOverride.getIdClass() == null)) {
                if (Intrinsics.m30301c(localizationOverride.getKey(), str2)) {
                    break;
                }
            }
        }
        NextStep.GovernmentId.LocalizationOverride localizationOverride2 = (NextStep.GovernmentId.LocalizationOverride) next;
        if (localizationOverride2 != null) {
            return localizationOverride2.getText();
        }
        return null;
    }
}
