package p144g0;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p297n0.AbstractC8466e2;
import p297n0.C8463e;
import p549x2.C12778g;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g0.s */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0012B!\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028G¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058G¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0011¨\u0006\u001c"}, m29992d2 = {"Lg0/s;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "cameraIds", "Ln0/e2;", "compatibilityId", "<init>", "(Ljava/util/List;Ln0/e2;)V", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", BuildConfig.FLAVOR, "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/util/List;", "getCameraIds", "()Ljava/util/List;", "b", "Ln0/e2;", "getCompatibilityId", "()Ln0/e2;", "c", "internalId", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C5557s {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<String> cameraIds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final AbstractC8466e2 compatibilityId;

    /* JADX INFO: renamed from: g0.s$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m29992d2 = {"Lg0/s$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "cameraIds", "Ln0/e2;", "compatibilityId", "Lg0/s;", "c", "(Ljava/util/List;Ln0/e2;)Lg0/s;", "primaryCameraId", "secondaryCameraId", "b", "(Ljava/lang/String;Ljava/lang/String;Ln0/e2;)Lg0/s;", "Ln0/e;", "primaryInfo", "secondaryInfo", "e", "(Ln0/e;Ln0/e;)Lg0/s;", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ C5557s m25305d(Companion companion, String str, String str2, AbstractC8466e2 abstractC8466e2, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            if ((i10 & 4) != 0) {
                abstractC8466e2 = null;
            }
            return companion.m25307b(str, str2, abstractC8466e2);
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C5557s m25306a(@NotNull String primaryCameraId) {
            Intrinsics.checkNotNullParameter(primaryCameraId, "primaryCameraId");
            return m25305d(this, primaryCameraId, null, null, 6, null);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C5557s m25307b(@NotNull String primaryCameraId, @Nullable String secondaryCameraId, @Nullable AbstractC8466e2 compatibilityId) {
            Intrinsics.checkNotNullParameter(primaryCameraId, "primaryCameraId");
            List<String> listM30220p = C7220p.m30220p(primaryCameraId);
            if (secondaryCameraId != null) {
                listM30220p.add(secondaryCameraId);
            }
            return m25308c(listM30220p, compatibilityId);
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C5557s m25308c(@NotNull List<String> cameraIds, @Nullable AbstractC8466e2 compatibilityId) {
            Intrinsics.checkNotNullParameter(cameraIds, "cameraIds");
            return new C5557s(cameraIds, compatibilityId, null);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C5557s m25309e(@NotNull C8463e primaryInfo, @Nullable C8463e secondaryInfo) {
            Intrinsics.checkNotNullParameter(primaryInfo, "primaryInfo");
            String strMo6202e = secondaryInfo != null ? secondaryInfo.mo6202e() : null;
            AbstractC8466e2 abstractC8466e2Mo34849b0 = primaryInfo.m34782C().mo34849b0();
            Intrinsics.checkNotNullExpressionValue(abstractC8466e2Mo34849b0, "getCompatibilityId(...)");
            String strMo6202e2 = primaryInfo.mo6202e();
            Intrinsics.checkNotNullExpressionValue(strMo6202e2, "getCameraId(...)");
            return m25307b(strMo6202e2, strMo6202e, abstractC8466e2Mo34849b0);
        }

        public Companion() {
        }
    }

    public /* synthetic */ C5557s(List list, AbstractC8466e2 abstractC8466e2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, abstractC8466e2);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final C5557s m25302a(@NotNull String str) {
        return INSTANCE.m25306a(str);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final C5557s m25303b(@NotNull C8463e c8463e, @Nullable C8463e c8463e2) {
        return INSTANCE.m25309e(c8463e, c8463e2);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m25304c() {
        C12778g.m48590j(this.cameraIds.size() == 1, "getInternalId() is only available for single-camera identifiers.");
        return (String) CollectionsKt.m30033d0(this.cameraIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C5557s)) {
            return false;
        }
        C5557s c5557s = (C5557s) other;
        return Intrinsics.m30301c(this.cameraIds, c5557s.cameraIds) && Intrinsics.m30301c(this.compatibilityId, c5557s.compatibilityId);
    }

    public int hashCode() {
        int iHashCode = this.cameraIds.hashCode() * 31;
        AbstractC8466e2 abstractC8466e2 = this.compatibilityId;
        return iHashCode + (abstractC8466e2 != null ? abstractC8466e2.hashCode() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0037  */
    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CameraIdentifier{cameraIds=");
        sb2.append(CollectionsKt.m30042m0(this.cameraIds, ",", null, null, 0, null, null, 62, null));
        AbstractC8466e2 abstractC8466e2 = this.compatibilityId;
        if (abstractC8466e2 != null) {
            str = ", compatId=" + abstractC8466e2;
            if (str == null) {
                str = BuildConfig.FLAVOR;
            }
        } else {
            str = BuildConfig.FLAVOR;
        }
        sb2.append(str);
        sb2.append('}');
        return sb2.toString();
    }

    public C5557s(List<String> list, AbstractC8466e2 abstractC8466e2) {
        this.cameraIds = list;
        this.compatibilityId = abstractC8466e2;
        C12778g.m48582b(!list.isEmpty(), "Camera ID set cannot be empty.");
    }
}
