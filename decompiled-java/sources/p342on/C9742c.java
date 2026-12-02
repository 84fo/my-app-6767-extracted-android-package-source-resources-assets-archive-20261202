package p342on;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p095e5.C4076m;
import p095e5.InterfaceC4072i;
import p575xu.C12970d;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: on.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\u000bJ.\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\r*\u00020\u0001*\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0082\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m29992d2 = {"Lon/c;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/view/View;", "view", "Landroidx/lifecycle/s;", "a", "(Landroid/view/View;)Landroidx/lifecycle/s;", "Le5/i;", "c", "(Landroid/view/View;)Le5/i;", "d", "T", "Landroid/content/Context;", "Lxu/c;", "ownerClass", "b", "(Landroid/content/Context;Lxu/c;)Ljava/lang/Object;", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C9742c {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C9742c f36566a = new C9742c();

    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC0716s m39040a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC0716s interfaceC0716sM3641a = androidx.p637lifecycle.View.m3641a(view);
        if (interfaceC0716sM3641a != null) {
            return interfaceC0716sM3641a;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        return (InterfaceC0716s) m39041b(context, C7252d0.m30323b(InterfaceC0716s.class));
    }

    /* JADX INFO: renamed from: b */
    public final <T> T m39041b(Context context, InterfaceC12969c<T> interfaceC12969c) {
        while (!interfaceC12969c.mo30346b(context)) {
            ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
            if (contextWrapper == null || (context = contextWrapper.getBaseContext()) == null) {
                return null;
            }
        }
        return (T) C12970d.m49571a(interfaceC12969c, context);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final InterfaceC4072i m39042c(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC4072i interfaceC4072iM39043d = m39043d(view);
        if (interfaceC4072iM39043d != null) {
            return interfaceC4072iM39043d;
        }
        throw new IllegalStateException(Intrinsics.m30310l("Expected to find a SavedStateRegistryOwner either in a parent view or the Context of ", view).toString());
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC4072i m39043d(View view) {
        InterfaceC4072i interfaceC4072iM20418a = C4076m.m20418a(view);
        if (interfaceC4072iM20418a != null) {
            return interfaceC4072iM20418a;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        return (InterfaceC4072i) m39041b(context, C7252d0.m30323b(InterfaceC4072i.class));
    }
}
