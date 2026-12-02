package p397qr;

import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.InputSelectBoxComponentStyle;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.RemoteImage;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: qr.i2 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\rR\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019À\u0006\u0003"}, m29992d2 = {"Lqr/i2;", BuildConfig.FLAVOR, "Lcom/withpersona/sdk2/inquiry/network/dto/ui/InputSelectBoxComponentStyle;", "getStyles", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/InputSelectBoxComponentStyle;", "styles", BuildConfig.FLAVOR, "j", "()Z", "canSelectMultipleValues", BuildConfig.FLAVOR, "Lqr/l4;", "g", "()Ljava/util/List;", "options", BuildConfig.FLAVOR, "f", "()Ljava/lang/String;", "label", "l", "selectedOptions", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "n", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/RemoteImage;", "leadingImageTemplate", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC10421i2 {
    @Nullable
    /* JADX INFO: renamed from: f */
    String mo17970f();

    @NotNull
    /* JADX INFO: renamed from: g */
    List<Option> mo17971g();

    @Nullable
    InputSelectBoxComponentStyle getStyles();

    /* JADX INFO: renamed from: j */
    boolean mo17972j();

    @NotNull
    /* JADX INFO: renamed from: l */
    List<Option> mo17973l();

    @Nullable
    /* JADX INFO: renamed from: n */
    default RemoteImage mo17974n() {
        return null;
    }
}
