package p144g0;

import android.util.Range;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p184i0.AbstractC6377b;
import p205j0.EnumC6711c;
import p233k0.EnumC6938b;
import p297n0.AbstractC8548t3;
import p372q0.C10212c;
import p433s0.C10858f;
import p549x2.InterfaceC12772a;
import p634zt.C13944l;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.C7223q0;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g0.g2 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001Bc\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0013\u0010\u0017\u001a\u00020\u0012*\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0006¢\u0006\f\n\u0004\b+\u0010!\u001a\u0004\b,\u0010#R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b-\u0010#R\u001a\u00101\u001a\u00020\n8WX\u0096D¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R<\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f022\u0012\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f028\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u00104\u001a\u0004\b'\u00105R$\u0010:\u001a\u0002072\u0006\u00103\u001a\u0002078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b/\u00108\u001a\u0004\b+\u00109R\u001a\u0010<\u001a\u00020;8WX\u0096D¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, m29992d2 = {"Lg0/g2;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "Lg0/w2;", "useCases", "Lg0/y2;", "viewPort", "Lg0/n;", "effects", "Landroid/util/Range;", BuildConfig.FLAVOR, "frameRateRange", BuildConfig.FLAVOR, "Li0/b;", "requiredFeatureGroup", "preferredFeatureGroup", "<init>", "(Ljava/util/List;Lg0/y2;Ljava/util/List;Landroid/util/Range;Ljava/util/Set;Ljava/util/List;)V", BuildConfig.FLAVOR, "p", "()V", "o", "q", "n", "(Lg0/w2;)V", BuildConfig.FLAVOR, "j", "(Lg0/w2;)Ljava/lang/String;", "a", "Lg0/y2;", "l", "()Lg0/y2;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "Landroid/util/Range;", "f", "()Landroid/util/Range;", "d", "Ljava/util/Set;", "h", "()Ljava/util/Set;", "e", "g", "k", "I", "i", "()I", "sessionType", "Lx2/a;", "value", "Lx2/a;", "()Lx2/a;", "featureSelectionListener", "Ljava/util/concurrent/Executor;", "Ljava/util/concurrent/Executor;", "()Ljava/util/concurrent/Executor;", "featureSelectionListenerExecutor", BuildConfig.FLAVOR, "isLegacy", "Z", "m", "()Z", "camera-core_release"}, m29993k = 1, m29994mv = {2, 0, 0}, m29996xi = 48)
public class C5512g2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final C5584y2 viewPort;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC5537n> effects;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Range<Integer> frameRateRange;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Set<AbstractC6377b> requiredFeatureGroup;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC6377b> preferredFeatureGroup;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC5576w2> useCases;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int sessionType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public InterfaceC12772a<Set<AbstractC6377b>> featureSelectionListener;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Executor featureSelectionListenerExecutor;

    /* JADX INFO: renamed from: g0.g2$a */
    @Metadata(m29993k = 3, m29994mv = {2, 0, 0}, m29996xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21631a;

        static {
            int[] iArr = new int[EnumC6938b.values().length];
            try {
                iArr[EnumC6938b.DYNAMIC_RANGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6938b.FPS_RANGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6938b.VIDEO_STABILIZATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6938b.IMAGE_FORMAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f21631a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5512g2(@NotNull List<? extends AbstractC5576w2> useCases, @Nullable C5584y2 c5584y2, @NotNull List<? extends AbstractC5537n> effects, @NotNull Range<Integer> frameRateRange, @NotNull Set<? extends AbstractC6377b> requiredFeatureGroup, @NotNull List<? extends AbstractC6377b> preferredFeatureGroup) {
        Intrinsics.checkNotNullParameter(useCases, "useCases");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(frameRateRange, "frameRateRange");
        Intrinsics.checkNotNullParameter(requiredFeatureGroup, "requiredFeatureGroup");
        Intrinsics.checkNotNullParameter(preferredFeatureGroup, "preferredFeatureGroup");
        this.viewPort = c5584y2;
        this.effects = effects;
        this.frameRateRange = frameRateRange;
        this.requiredFeatureGroup = requiredFeatureGroup;
        this.preferredFeatureGroup = preferredFeatureGroup;
        this.useCases = CollectionsKt.m30027X(useCases);
        this.featureSelectionListener = new InterfaceC12772a() { // from class: g0.f2
            @Override // p549x2.InterfaceC12772a
            public final void accept(Object obj) {
                C5512g2.m25193b((Set) obj);
            }
        };
        ScheduledExecutorService scheduledExecutorServiceM40918e = C10212c.m40918e();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceM40918e, "mainThreadExecutor(...)");
        this.featureSelectionListenerExecutor = scheduledExecutorServiceM40918e;
        m25207p();
        m25206o();
    }

    /* JADX INFO: renamed from: b */
    public static final void m25193b(Set set) {
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<AbstractC5537n> m25194c() {
        return this.effects;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final InterfaceC12772a<Set<AbstractC6377b>> m25195d() {
        return this.featureSelectionListener;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Executor getFeatureSelectionListenerExecutor() {
        return this.featureSelectionListenerExecutor;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final Range<Integer> m25197f() {
        return this.frameRateRange;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final List<AbstractC6377b> m25198g() {
        return this.preferredFeatureGroup;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final Set<AbstractC6377b> m25199h() {
        return this.requiredFeatureGroup;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public int getSessionType() {
        return this.sessionType;
    }

    /* JADX INFO: renamed from: j */
    public final String m25201j(AbstractC5576w2 abstractC5576w2) {
        if (abstractC5576w2 instanceof C5488a2) {
            return "Preview";
        }
        if (abstractC5576w2 instanceof C5507f1) {
            return "ImageCapture";
        }
        if (abstractC5576w2 instanceof C5566u0) {
            return "ImageAnalysis";
        }
        return C10858f.m42796e0(abstractC5576w2) ? "VideoCapture" : "UseCase";
    }

    @NotNull
    /* JADX INFO: renamed from: k */
    public final List<AbstractC5576w2> m25202k() {
        return this.useCases;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final C5584y2 getViewPort() {
        return this.viewPort;
    }

    /* JADX INFO: renamed from: m */
    public boolean mo25204m() {
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final void m25205n(AbstractC5576w2 abstractC5576w2) {
        String str;
        String str2;
        String str3;
        String strM25201j = m25201j(abstractC5576w2);
        EnumC6938b enumC6938bM28536a = EnumC6711c.INSTANCE.m28536a(abstractC5576w2);
        if (enumC6938bM28536a == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("A ");
        Intrinsics.checkNotNull(enumC6938bM28536a);
        sb2.append(enumC6938bM28536a.name());
        sb2.append(" value is set to ");
        sb2.append(strM25201j);
        sb2.append(" despite using feature groups. Do not use APIs like ");
        sb2.append(strM25201j);
        sb2.append(".Builder.");
        int[] iArr = a.f21631a;
        int i10 = iArr[enumC6938bM28536a.ordinal()];
        if (i10 == 1) {
            str = "setDynamicRange";
        } else if (i10 == 2) {
            str = "setTargetFrameRateRange";
        } else if (i10 == 3) {
            str = C10858f.m42796e0(abstractC5576w2) ? "setVideoStabilizationEnabled" : "setPreviewStabilizationEnabled";
        } else {
            if (i10 != 4) {
                throw new C13944l();
            }
            str = "setOutputFormat";
        }
        sb2.append(str);
        sb2.append(" while using feature groups. If ");
        int i11 = iArr[enumC6938bM28536a.ordinal()];
        if (i11 == 1) {
            str2 = "HDR";
        } else if (i11 == 2) {
            str2 = "60 FPS";
        } else if (i11 == 3) {
            str2 = "stabilization";
        } else {
            if (i11 != 4) {
                throw new C13944l();
            }
            str2 = "JPEG_R output format";
        }
        sb2.append(str2);
        sb2.append(" is required, instead set ");
        int i12 = iArr[enumC6938bM28536a.ordinal()];
        if (i12 == 1) {
            str3 = "GroupableFeature.HDR_HLG10";
        } else if (i12 == 2) {
            str3 = "GroupableFeature.FPS_60";
        } else if (i12 == 3) {
            str3 = "GroupableFeature.PREVIEW_STABILIZATION";
        } else {
            if (i12 != 4) {
                throw new C13944l();
            }
            str3 = "GroupableFeature.IMAGE_ULTRA_HDR";
        }
        sb2.append(str3);
        sb2.append(" as either a required or preferred feature.");
        throw new IllegalArgumentException(sb2.toString().toString());
    }

    /* JADX INFO: renamed from: o */
    public final void m25206o() {
        if (this.requiredFeatureGroup.isEmpty() && this.preferredFeatureGroup.isEmpty()) {
            return;
        }
        m25208q();
        if (CollectionsKt.m30027X(this.preferredFeatureGroup).size() != this.preferredFeatureGroup.size()) {
            throw new IllegalArgumentException(("Duplicate values in preferredFeatures(" + this.preferredFeatureGroup + ')').toString());
        }
        Set setI0 = CollectionsKt.m30038i0(this.requiredFeatureGroup, this.preferredFeatureGroup);
        if (!setI0.isEmpty()) {
            throw new IllegalArgumentException(("requiredFeatures and preferredFeatures have duplicate values: " + setI0).toString());
        }
        for (AbstractC5576w2 abstractC5576w2 : this.useCases) {
            if (EnumC6711c.INSTANCE.m28537b(abstractC5576w2) == EnumC6711c.UNDEFINED) {
                throw new IllegalArgumentException((abstractC5576w2 + " is not supported with feature group").toString());
            }
            m25205n(abstractC5576w2);
        }
        if (!this.effects.isEmpty()) {
            throw new IllegalArgumentException("Effects aren't supported with feature group yet");
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m25207p() {
        if (Intrinsics.m30301c(this.frameRateRange, AbstractC8548t3.f32666a)) {
            return;
        }
        Iterator<AbstractC5576w2> it = this.useCases.iterator();
        while (it.hasNext()) {
            if (it.next().m25426e().m34923f0()) {
                throw new IllegalArgumentException("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m25208q() {
        Set<AbstractC6377b> set = this.requiredFeatureGroup;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(set, 10));
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC6377b) it.next()).getFeatureTypeInternal());
        }
        for (EnumC6938b enumC6938b : CollectionsKt.m30027X(arrayList)) {
            Set<AbstractC6377b> set2 = this.requiredFeatureGroup;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set2) {
                if (((AbstractC6377b) obj).getFeatureTypeInternal() == enumC6938b) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() > 1) {
                throw new IllegalArgumentException(("requiredFeatures has conflicting feature values: " + arrayList2).toString());
            }
        }
    }

    public /* synthetic */ C5512g2(List list, C5584y2 c5584y2, List list2, Range range, Set set, List list3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : c5584y2, (i10 & 4) != 0 ? C7220p.m30215k() : list2, (i10 & 8) != 0 ? AbstractC8548t3.f32666a : range, (i10 & 16) != 0 ? C7223q0.m30231d() : set, (i10 & 32) != 0 ? C7220p.m30215k() : list3);
    }
}
