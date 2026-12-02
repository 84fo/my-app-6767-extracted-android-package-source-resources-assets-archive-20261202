package p144g0;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g0.q1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rR\u001a\u0010\u0013\u001a\u00020\u000e8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m29992d2 = {"Lg0/q1;", "Lg0/g2;", BuildConfig.FLAVOR, "Lg0/w2;", "useCases", "Lg0/y2;", "viewPort", "Lg0/n;", "effects", "<init>", "(Ljava/util/List;Lg0/y2;Ljava/util/List;)V", "Lg0/x2;", "useCaseGroup", "(Lg0/x2;)V", BuildConfig.FLAVOR, "j", "Z", "m", "()Z", "isLegacy", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class C5551q1 extends C5512g2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final boolean isLegacy;

    public /* synthetic */ C5551q1(List list, C5584y2 c5584y2, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : c5584y2, (i10 & 4) != 0 ? C7220p.m30215k() : list2);
    }

    @Override // p144g0.C5512g2
    /* JADX INFO: renamed from: m, reason: from getter */
    public boolean getIsLegacy() {
        return this.isLegacy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5551q1(@NotNull List<? extends AbstractC5576w2> useCases, @Nullable C5584y2 c5584y2, @NotNull List<? extends AbstractC5537n> effects) {
        super(useCases, c5584y2, effects, null, null, null, 56, null);
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.isLegacy = true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5551q1(@NotNull C5580x2 useCaseGroup) {
        Intrinsics.checkNotNullParameter(useCaseGroup, "useCaseGroup");
        List<AbstractC5576w2> listM25469b = useCaseGroup.m25469b();
        Intrinsics.checkNotNullExpressionValue(listM25469b, "getUseCases(...)");
        C5584y2 c5584y2M25470c = useCaseGroup.m25470c();
        List<AbstractC5537n> listM25468a = useCaseGroup.m25468a();
        Intrinsics.checkNotNullExpressionValue(listM25468a, "getEffects(...)");
        this(listM25469b, c5584y2M25470c, listM25468a);
    }
}
