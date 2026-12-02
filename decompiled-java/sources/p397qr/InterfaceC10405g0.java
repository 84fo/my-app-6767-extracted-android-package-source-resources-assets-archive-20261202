package p397qr;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.Nullable;
import p429rr.HelpBottomSheetViewModel;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: qr.g0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, m29992d2 = {"Lqr/g0;", "Lqr/x5;", BuildConfig.FLAVOR, "timesShown", "Lrr/o;", "o1", "(I)Lrr/o;", BuildConfig.FLAVOR, "isEnabled", "()Z", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC10405g0 extends InterfaceC10529x5 {
    /* JADX INFO: renamed from: D2 */
    static /* synthetic */ HelpBottomSheetViewModel m41559D2(InterfaceC10405g0 interfaceC10405g0, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getViewModel");
        }
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return interfaceC10405g0.mo17845o1(i10);
    }

    boolean isEnabled();

    @Nullable
    /* JADX INFO: renamed from: o1 */
    HelpBottomSheetViewModel mo17845o1(int timesShown);
}
