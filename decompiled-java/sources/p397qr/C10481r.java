package p397qr;

import android.view.View;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.C3390g;
import com.withpersona.sdk2.inquiry.steps.p055ui.components.CreatePersonaSheetComponent;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p346or.UiComponentScreen;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qr.r */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/steps/ui/components/a;", "Lqr/x5;", "old", "new", "b", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/a;Lqr/x5;Lqr/x5;)Lcom/withpersona/sdk2/inquiry/steps/ui/components/a;", "Lqr/z5;", "uiComponentHelper", "Landroid/view/View;", "a", "(Lcom/withpersona/sdk2/inquiry/steps/ui/components/a;Lqr/z5;)Landroid/view/View;", "ui-step-renderer_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10481r {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final View m41670a(@NotNull CreatePersonaSheetComponent createPersonaSheetComponent, @NotNull C10543z5 uiComponentHelper) {
        Intrinsics.checkNotNullParameter(createPersonaSheetComponent, "<this>");
        Intrinsics.checkNotNullParameter(uiComponentHelper, "uiComponentHelper");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final CreatePersonaSheetComponent m41671b(@NotNull CreatePersonaSheetComponent createPersonaSheetComponent, @NotNull InterfaceC10529x5 old, @NotNull InterfaceC10529x5 interfaceC10529x5) {
        Intrinsics.checkNotNullParameter(createPersonaSheetComponent, "<this>");
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(interfaceC10529x5, "new");
        UiComponentScreen screen = createPersonaSheetComponent.getScreen();
        List<InterfaceC10529x5> components = createPersonaSheetComponent.getScreen().getComponents();
        return CreatePersonaSheetComponent.m18007f(createPersonaSheetComponent, null, null, null, false, false, false, false, UiComponentScreen.m39129g(screen, components != null ? C3390g.m18112m(components, old, interfaceC10529x5) : null, null, null, 6, null), 0L, 383, null);
    }
}
