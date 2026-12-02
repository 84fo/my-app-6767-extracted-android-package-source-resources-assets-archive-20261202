package p337oh;

import android.app.Activity;
import bh.C1303r0;
import org.jetbrains.annotations.NotNull;
import p340ok.C9701a0;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: oh.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m29992d2 = {"Landroid/app/Activity;", "Loh/i;", "c", "(Landroid/app/Activity;)Loh/i;", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C9689c {
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final InterfaceC9695i m38870c(@NotNull final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return new C9692f(activity, new Function0() { // from class: oh.a
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9689c.m38871d(activity);
            }
        }, null, new Function0() { // from class: oh.b
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C9689c.m38872e(activity);
            }
        }, 4, null);
    }

    /* JADX INFO: renamed from: d */
    public static final String m38871d(Activity activity) {
        String string = activity.getString(C1303r0.f5476n, activity.getString(C1303r0.f5382E));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX INFO: renamed from: e */
    public static final Unit m38872e(Activity activity) {
        C9701a0.m38896d(activity);
        return Unit.f28062a;
    }
}
