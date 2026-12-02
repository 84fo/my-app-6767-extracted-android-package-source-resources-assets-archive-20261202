package p433s0;

import android.media.MediaCodec;
import android.util.Range;
import com.github.luben.zstd.BuildConfig;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import p144g0.C5555r1;
import p297n0.AbstractC8551u1;
import p297n0.C8506l1;
import p297n0.C8523o3;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s0.g */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f*\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u000e*\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\u00020\u000e*\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m29992d2 = {"Ls0/g;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "Ln0/o3$f;", "outputConfigs", "Ln0/l1$a;", "repeatingConfigBuilder", BuildConfig.FLAVOR, "e", "(Ljava/util/Collection;Ln0/l1$a;)V", "Landroid/util/Range;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "c", "(Landroid/util/Range;)Z", "f", "(Landroid/util/Range;)Landroid/util/Range;", "a", "(Ljava/util/Collection;)Z", "b", "(Ln0/l1$a;)Z", "Ln0/u1;", "d", "(Ln0/u1;)Z", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C10859g {
    /* JADX INFO: renamed from: a */
    public final boolean m42834a(Collection<? extends C8523o3.f> collection) {
        Collection<? extends C8523o3.f> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return false;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            AbstractC8551u1 abstractC8551u1Mo35062f = ((C8523o3.f) it.next()).mo35062f();
            Intrinsics.checkNotNullExpressionValue(abstractC8551u1Mo35062f, "getSurface(...)");
            if (m42837d(abstractC8551u1Mo35062f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m42835b(C8506l1.a aVar) {
        Set<AbstractC8551u1> setM34978m = aVar.m34978m();
        Intrinsics.checkNotNullExpressionValue(setM34978m, "getSurfaces(...)");
        Set<AbstractC8551u1> set = setM34978m;
        if ((set instanceof Collection) && set.isEmpty()) {
            return false;
        }
        for (AbstractC8551u1 abstractC8551u1 : set) {
            Intrinsics.checkNotNull(abstractC8551u1);
            if (m42837d(abstractC8551u1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m42836c(Range<Integer> range) {
        return ((Number) range.getUpper()).intValue() >= 120 && Intrinsics.m30301c(range.getLower(), range.getUpper());
    }

    /* JADX INFO: renamed from: d */
    public final boolean m42837d(AbstractC8551u1 abstractC8551u1) {
        return Intrinsics.m30301c(abstractC8551u1.m35147g(), MediaCodec.class);
    }

    /* JADX INFO: renamed from: e */
    public final void m42838e(@NotNull Collection<? extends C8523o3.f> outputConfigs, @NotNull C8506l1.a repeatingConfigBuilder) {
        Range<Integer> rangeM34977l;
        Intrinsics.checkNotNullParameter(outputConfigs, "outputConfigs");
        Intrinsics.checkNotNullParameter(repeatingConfigBuilder, "repeatingConfigBuilder");
        if (outputConfigs.size() != 2 || !m42834a(outputConfigs) || m42835b(repeatingConfigBuilder) || (rangeM34977l = repeatingConfigBuilder.m34977l()) == null) {
            return;
        }
        if (!m42836c(rangeM34977l)) {
            rangeM34977l = null;
        }
        if (rangeM34977l != null) {
            repeatingConfigBuilder.m34982q(m42839f(rangeM34977l));
        }
    }

    /* JADX INFO: renamed from: f */
    public final Range<Integer> m42839f(Range<Integer> range) {
        Range<Integer> range2 = new Range<>(30, range.getUpper());
        C5555r1.m25289a("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range2);
        return range2;
    }
}
