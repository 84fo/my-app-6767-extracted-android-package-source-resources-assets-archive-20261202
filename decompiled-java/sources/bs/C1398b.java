package bs;

import android.content.Context;
import android.view.View;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.network.dto.JsonLogicBoolean;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p397qr.InterfaceC10412h0;
import p397qr.InterfaceC10529x5;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: bs.b */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J?\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R#\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m29992d2 = {"Lbs/b;", "Landroid/view/View;", "Lbs/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, "componentParams", BuildConfig.FLAVOR, "triggeringComponentIsHidden", "uiStateValues", BuildConfig.FLAVOR, "a", "(Ljava/util/Map;ZLjava/util/Map;)V", BuildConfig.FLAVOR, "Ljava/lang/ref/WeakReference;", "Lqr/x5;", "Ljava/util/List;", "getAssociatedComponents", "()Ljava/util/List;", "associatedComponents", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C1398b extends View implements InterfaceC1397a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final List<WeakReference<InterfaceC10529x5>> associatedComponents;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1398b(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.associatedComponents = new ArrayList();
    }

    @Override // bs.InterfaceC1397a
    /* JADX INFO: renamed from: a */
    public void mo7629a(@NotNull Map<String, ? extends Object> componentParams, boolean triggeringComponentIsHidden, @NotNull Map<String, ? extends Object> uiStateValues) {
        boolean zBooleanValue;
        Boolean value;
        Intrinsics.checkNotNullParameter(componentParams, "componentParams");
        Intrinsics.checkNotNullParameter(uiStateValues, "uiStateValues");
        if (triggeringComponentIsHidden) {
            setVisibility(8);
            return;
        }
        Iterator<T> it = this.associatedComponents.iterator();
        loop0: while (true) {
            zBooleanValue = false;
            while (it.hasNext()) {
                InterfaceC10529x5 interfaceC10529x5 = (InterfaceC10529x5) ((WeakReference) it.next()).get();
                InterfaceC10412h0 interfaceC10412h0 = interfaceC10529x5 instanceof InterfaceC10412h0 ? (InterfaceC10412h0) interfaceC10529x5 : null;
                JsonLogicBoolean hidden = interfaceC10412h0 != null ? interfaceC10412h0.getHidden() : null;
                if (hidden != null && (value = hidden.getValue(componentParams, interfaceC10529x5, uiStateValues)) != null) {
                    zBooleanValue = value.booleanValue();
                }
            }
            break loop0;
        }
        setVisibility(zBooleanValue ? 8 : 0);
    }

    @NotNull
    public final List<WeakReference<InterfaceC10529x5>> getAssociatedComponents() {
        return this.associatedComponents;
    }
}
