package p297n0;

import com.github.luben.zstd.BuildConfig;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p144g0.C5526k0;
import p549x2.C12778g;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n0.y1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m29992d2 = {"Ln0/y1;", BuildConfig.FLAVOR, "<init>", "()V", "Lg0/k0;", "dynamicRangeToTest", BuildConfig.FLAVOR, "fullySpecifiedDynamicRanges", BuildConfig.FLAVOR, "c", "(Lg0/k0;Ljava/util/Set;)Z", "underSpecifiedDynamicRange", "fullySpecifiedDynamicRange", "d", "(Lg0/k0;Lg0/k0;)Z", "a", "b", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C8571y1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C8571y1 f32789a = new C8571y1();

    /* JADX WARN: Code duplicated, block: B:14:0x0034 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[RETURN] */
    /* JADX INFO: renamed from: c */
    public static final boolean m35260c(@NotNull C5526k0 dynamicRangeToTest, @NotNull Set<C5526k0> fullySpecifiedDynamicRanges) {
        Intrinsics.checkNotNullParameter(dynamicRangeToTest, "dynamicRangeToTest");
        Intrinsics.checkNotNullParameter(fullySpecifiedDynamicRanges, "fullySpecifiedDynamicRanges");
        if (dynamicRangeToTest.m25247e()) {
            return fullySpecifiedDynamicRanges.contains(dynamicRangeToTest);
        }
        for (Object obj : fullySpecifiedDynamicRanges) {
            if (f32789a.m35263d(dynamicRangeToTest, (C5526k0) obj)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m35261a(C5526k0 dynamicRangeToTest, C5526k0 fullySpecifiedDynamicRange) {
        C12778g.m48590j(fullySpecifiedDynamicRange.m25247e(), "Fully specified range is not actually fully specified.");
        return dynamicRangeToTest.m25244a() == 0 || dynamicRangeToTest.m25244a() == fullySpecifiedDynamicRange.m25244a();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m35262b(C5526k0 dynamicRangeToTest, C5526k0 fullySpecifiedDynamicRange) {
        C12778g.m48590j(fullySpecifiedDynamicRange.m25247e(), "Fully specified range is not actually fully specified.");
        int iM25245b = dynamicRangeToTest.m25245b();
        if (iM25245b == 0) {
            return true;
        }
        int iM25245b2 = fullySpecifiedDynamicRange.m25245b();
        return (iM25245b == 2 && iM25245b2 != 1) || iM25245b == iM25245b2;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m35263d(C5526k0 underSpecifiedDynamicRange, C5526k0 fullySpecifiedDynamicRange) {
        return m35261a(underSpecifiedDynamicRange, fullySpecifiedDynamicRange) && m35262b(underSpecifiedDynamicRange, fullySpecifiedDynamicRange);
    }
}
