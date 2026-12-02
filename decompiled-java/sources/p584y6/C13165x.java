package p584y6;

import android.view.View;
import org.jetbrains.annotations.NotNull;
import p288m6.C7889a;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: y6.x */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m29992d2 = {"Landroid/view/View;", "Ly6/w;", "a", "(Landroid/view/View;)Ly6/w;", "requestManager", "coil-core_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13165x {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final ViewOnAttachStateChangeListenerC13164w m50373a(@NotNull View view) {
        ViewOnAttachStateChangeListenerC13164w viewOnAttachStateChangeListenerC13164w;
        Object tag = view.getTag(C7889a.f29842a);
        ViewOnAttachStateChangeListenerC13164w viewOnAttachStateChangeListenerC13164w2 = tag instanceof ViewOnAttachStateChangeListenerC13164w ? (ViewOnAttachStateChangeListenerC13164w) tag : null;
        if (viewOnAttachStateChangeListenerC13164w2 != null) {
            return viewOnAttachStateChangeListenerC13164w2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(C7889a.f29842a);
                viewOnAttachStateChangeListenerC13164w = tag2 instanceof ViewOnAttachStateChangeListenerC13164w ? (ViewOnAttachStateChangeListenerC13164w) tag2 : null;
                if (viewOnAttachStateChangeListenerC13164w == null) {
                    viewOnAttachStateChangeListenerC13164w = new ViewOnAttachStateChangeListenerC13164w(view);
                    view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC13164w);
                    view.setTag(C7889a.f29842a, viewOnAttachStateChangeListenerC13164w);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return viewOnAttachStateChangeListenerC13164w;
    }
}
