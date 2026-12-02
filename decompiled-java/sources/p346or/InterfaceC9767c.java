package p346or;

import android.os.Parcelable;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.components.UiComponentConfig;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.styling.StepStyles;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p397qr.InterfaceC10529x5;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7215m0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: or.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u000eR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u0016\u0010\r\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000fÀ\u0006\u0003"}, m29992d2 = {"Lor/c;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "Lqr/x5;", "getComponents", "()Ljava/util/List;", "components", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/components/UiComponentConfig;", "W0", "componentConfigs", "Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "getStyles", "()Lcom/withpersona/sdk2/inquiry/network/dto/ui/styling/StepStyles$UiStepStyle;", "styles", "a", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface InterfaceC9767c extends Parcelable {

    /* JADX INFO: renamed from: or.c$a */
    @Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\r0\f¢\u0006\u0004\b\u000e\u0010\u000fR,\u0010\u0012\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011¨\u0006\u0013"}, m29992d2 = {"Lor/c$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "actionName", "Lkotlin/Function1;", "Lqr/x5;", BuildConfig.FLAVOR, "cb", "a", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lor/c$a;", BuildConfig.FLAVOR, "Lkotlin/Pair;", "b", "()Ljava/util/List;", BuildConfig.FLAVOR, "Ljava/util/Map;", "componentNameToAction", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Map<String, Function1<InterfaceC10529x5, Unit>> componentNameToAction = new LinkedHashMap();

        @NotNull
        /* JADX INFO: renamed from: a */
        public final a m39126a(@Nullable String actionName, @NotNull Function1<? super InterfaceC10529x5, Unit> cb2) {
            Intrinsics.checkNotNullParameter(cb2, "cb");
            if (actionName == null) {
                return this;
            }
            this.componentNameToAction.put(actionName, cb2);
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> m39127b() {
            return C7215m0.m30195z(this.componentNameToAction);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: W0 */
    List<UiComponentConfig> mo31663W0();

    @Nullable
    List<InterfaceC10529x5> getComponents();

    @Nullable
    StepStyles.UiStepStyle getStyles();
}
