package p485up;

import com.withpersona.sdk2.inquiry.network.dto.Attributes;
import com.withpersona.sdk2.inquiry.network.dto.GpsCollectionRequirement;
import com.withpersona.sdk2.inquiry.network.dto.GpsPrecisionRequirement;
import hr.EnumC6292a;
import hr.EnumC6296e;
import hr.InquirySessionConfig;
import np.C8930b;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: up.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/Attributes;", "Lhr/g;", "a", "(Lcom/withpersona/sdk2/inquiry/network/dto/Attributes;)Lhr/g;", "inquiry-internal_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11848c {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final InquirySessionConfig m45876a(@NotNull Attributes attributes) {
        EnumC6292a enumC6292aM36619a;
        EnumC6296e enumC6296eM36620b;
        Intrinsics.checkNotNullParameter(attributes, "<this>");
        GpsCollectionRequirement gpsCollectionRequirement = attributes.getGpsCollectionRequirement();
        if (gpsCollectionRequirement == null || (enumC6292aM36619a = C8930b.m36619a(gpsCollectionRequirement)) == null) {
            enumC6292aM36619a = EnumC6292a.NONE;
        }
        GpsPrecisionRequirement gpsPrecisionRequirement = attributes.getGpsPrecisionRequirement();
        if (gpsPrecisionRequirement == null || (enumC6296eM36620b = C8930b.m36620b(gpsPrecisionRequirement)) == null) {
            enumC6296eM36620b = EnumC6296e.PRECISE;
        }
        return new InquirySessionConfig(enumC6292aM36619a, enumC6296eM36620b, attributes.getPlayIntegrityProjectId() != null);
    }
}
