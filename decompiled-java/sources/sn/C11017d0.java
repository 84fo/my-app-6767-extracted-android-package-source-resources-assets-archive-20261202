package sn;

import android.content.Context;
import android.content.ContextWrapper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p204j.ActivityC6690b;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sn.d0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003¨\u0006\u0005"}, m29992d2 = {"Landroid/content/Context;", "Lj/b;", "a", "(Landroid/content/Context;)Lj/b;", "b", "camera_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11017d0 {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final ActivityC6690b m43403a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof ActivityC6690b) {
            return (ActivityC6690b) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return m43403a(baseContext);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final ActivityC6690b m43404b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        ActivityC6690b activityC6690bM43403a = m43403a(context);
        if (activityC6690bM43403a != null) {
            return activityC6690bM43403a;
        }
        throw new IllegalArgumentException("Required value was null.");
    }
}
