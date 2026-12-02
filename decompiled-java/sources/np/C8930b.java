package np;

import com.withpersona.sdk2.inquiry.network.dto.GpsCollectionRequirement;
import com.withpersona.sdk2.inquiry.network.dto.GpsPrecisionRequirement;
import hr.EnumC6292a;
import hr.EnumC6296e;
import org.jetbrains.annotations.NotNull;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: np.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/network/dto/GpsCollectionRequirement;", "Lhr/a;", "a", "(Lcom/withpersona/sdk2/inquiry/network/dto/GpsCollectionRequirement;)Lhr/a;", "Lcom/withpersona/sdk2/inquiry/network/dto/GpsPrecisionRequirement;", "Lhr/e;", "b", "(Lcom/withpersona/sdk2/inquiry/network/dto/GpsPrecisionRequirement;)Lhr/e;", "inquiry-internal_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8930b {

    /* JADX INFO: renamed from: np.b$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34064a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f34065b;

        static {
            int[] iArr = new int[GpsCollectionRequirement.values().length];
            try {
                iArr[GpsCollectionRequirement.REQUIRE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GpsCollectionRequirement.OPTIONAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GpsCollectionRequirement.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f34064a = iArr;
            int[] iArr2 = new int[GpsPrecisionRequirement.values().length];
            try {
                iArr2[GpsPrecisionRequirement.PRECISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[GpsPrecisionRequirement.ROUGH.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f34065b = iArr2;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final EnumC6292a m36619a(@NotNull GpsCollectionRequirement gpsCollectionRequirement) {
        Intrinsics.checkNotNullParameter(gpsCollectionRequirement, "<this>");
        int i10 = a.f34064a[gpsCollectionRequirement.ordinal()];
        if (i10 == 1) {
            return EnumC6292a.REQUIRED;
        }
        if (i10 == 2) {
            return EnumC6292a.OPTIONAL;
        }
        if (i10 == 3) {
            return EnumC6292a.NONE;
        }
        throw new C13944l();
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final EnumC6296e m36620b(@NotNull GpsPrecisionRequirement gpsPrecisionRequirement) {
        Intrinsics.checkNotNullParameter(gpsPrecisionRequirement, "<this>");
        int i10 = a.f34065b[gpsPrecisionRequirement.ordinal()];
        if (i10 == 1) {
            return EnumC6296e.PRECISE;
        }
        if (i10 == 2) {
            return EnumC6296e.ROUGH;
        }
        throw new C13944l();
    }
}
