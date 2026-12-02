package p571xq;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p089e.C3985p0;
import p089e.C3999w0;
import p089e.InterfaceC3989r0;
import p575xu.C12970d;
import p575xu.InterfaceC12969c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: xq.m0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a)\u0010\t\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000b\u001a\u00020\u0007*\u00020\u00002\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a.\u0010\u0012\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u000e*\u00020\r*\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0082\u0010¢\u0006\u0004\b\u0012\u0010\u0013\",\u0010\u001a\u001a\u0004\u0018\u00010\u0014*\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u00148B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m29992d2 = {"Landroid/view/View;", "Le/r0;", "c", "(Landroid/view/View;)Le/r0;", BuildConfig.FLAVOR, "enabled", "Lkotlin/Function0;", BuildConfig.FLAVOR, "onBack", "f", "(Landroid/view/View;ZLkotlin/jvm/functions/Function0;)V", "e", "(Landroid/view/View;Lkotlin/jvm/functions/Function0;)V", BuildConfig.FLAVOR, "T", "Landroid/content/Context;", "Lxu/c;", "ownerClass", "d", "(Landroid/content/Context;Lxu/c;)Ljava/lang/Object;", "Lxq/p;", "value", "b", "(Landroid/view/View;)Lxq/p;", "h", "(Landroid/view/View;Lxq/p;)V", "onBackPressedCallbackOrNull", "shared_release"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12941m0 {
    /* JADX INFO: renamed from: b */
    public static final ViewOnAttachStateChangeListenerC12946p m49528b(View view) {
        return (ViewOnAttachStateChangeListenerC12946p) view.getTag(C12951t.f47532u);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static final InterfaceC3989r0 m49529c(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        InterfaceC3989r0 interfaceC3989r0M20247a = C3999w0.m20247a(view);
        if (interfaceC3989r0M20247a != null) {
            return interfaceC3989r0M20247a;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return (InterfaceC3989r0) m49530d(context, C7252d0.m30323b(InterfaceC3989r0.class));
    }

    /* JADX INFO: renamed from: d */
    public static final <T> T m49530d(Context context, InterfaceC12969c<T> interfaceC12969c) {
        while (!interfaceC12969c.mo30346b(context)) {
            ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
            if (contextWrapper == null || (context = contextWrapper.getBaseContext()) == null) {
                return null;
            }
        }
        return (T) C12970d.m49571a(interfaceC12969c, context);
    }

    /* JADX INFO: renamed from: e */
    public static final void m49531e(@NotNull View view, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (function0 != null) {
            m49532f(view, true, function0);
        } else {
            m49532f(view, false, new Function0() { // from class: xq.l0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12941m0.m49533g();
                }
            });
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m49532f(@NotNull View view, boolean z10, @NotNull Function0<Unit> onBack) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        ViewOnAttachStateChangeListenerC12946p viewOnAttachStateChangeListenerC12946pM49528b = m49528b(view);
        if (viewOnAttachStateChangeListenerC12946pM49528b == null) {
            viewOnAttachStateChangeListenerC12946pM49528b = new ViewOnAttachStateChangeListenerC12946p();
            m49534h(view, viewOnAttachStateChangeListenerC12946pM49528b);
            view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC12946pM49528b);
            InterfaceC3989r0 interfaceC3989r0M49529c = m49529c(view);
            C3985p0 c3985p0Mo20180P = interfaceC3989r0M49529c != null ? interfaceC3989r0M49529c.mo20180P() : null;
            if (c3985p0Mo20180P == null) {
                throw new IllegalArgumentException(("Unable to find a onBackPressedDispatcherOwner for " + view + ".").toString());
            }
            InterfaceC0716s interfaceC0716sM3641a = androidx.p637lifecycle.View.m3641a(view);
            if (interfaceC0716sM3641a == null) {
                throw new IllegalArgumentException(("Unable to find a ViewTreeLifecycleOwner for " + view + ".").toString());
            }
            c3985p0Mo20180P.m20216d(interfaceC0716sM3641a, viewOnAttachStateChangeListenerC12946pM49528b);
        }
        viewOnAttachStateChangeListenerC12946pM49528b.setEnabled(z10);
        viewOnAttachStateChangeListenerC12946pM49528b.m49549s(onBack);
    }

    /* JADX INFO: renamed from: g */
    public static final Unit m49533g() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h */
    public static final void m49534h(View view, ViewOnAttachStateChangeListenerC12946p viewOnAttachStateChangeListenerC12946p) {
        view.setTag(C12951t.f47532u, viewOnAttachStateChangeListenerC12946p);
    }
}
