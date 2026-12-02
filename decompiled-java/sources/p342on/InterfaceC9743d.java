package p342on;

import android.view.View;
import androidx.p637lifecycle.AbstractC0702l;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: on.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u0000 \u00052\u00020\u0001:\u0001\u0006J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, m29992d2 = {"Lon/d;", "Landroidx/lifecycle/s;", BuildConfig.FLAVOR, "K", "()V", "Po", "a", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
public interface InterfaceC9743d extends InterfaceC0716s {

    /* JADX INFO: renamed from: Po, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f36568a;

    /* JADX INFO: renamed from: on.d$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m29992d2 = {"Lon/d$a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/view/View;", "view", "Lkotlin/Function1;", "Landroidx/lifecycle/l;", "findParentLifecycle", BuildConfig.FLAVOR, "d", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Lon/d;", "c", "(Landroid/view/View;)Lon/d;", "b", "(Landroid/view/View;)Landroidx/lifecycle/l;", "wf1-core-android"}, m29993k = 1, m29994mv = {1, 6, 0}, m29996xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ Companion f36568a = new Companion();

        /* JADX INFO: renamed from: on.d$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroid/view/View;", "v", "Landroidx/lifecycle/l;", "a", "(Landroid/view/View;)Landroidx/lifecycle/l;"}, m29993k = 3, m29994mv = {1, 6, 0})
        public static final class C14201a extends AbstractC7267m implements Function1<View, AbstractC0702l> {

            /* JADX INFO: renamed from: i */
            public static final C14201a f36569i = new C14201a();

            public C14201a() {
                super(1);
            }

            @Override // p638kotlin.jvm.functions.Function1
            @NotNull
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC0702l invoke(@NotNull View v8) {
                Intrinsics.checkNotNullParameter(v8, "v");
                return Companion.f36568a.m39046b(v8);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m39045e(Companion companion, View view, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                function1 = C14201a.f36569i;
            }
            companion.m39048d(view, function1);
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC0702l m39046b(View view) {
            InterfaceC0716s interfaceC0716sM39040a;
            Object parent = view.getParent();
            AbstractC0702l abstractC0702lMo3649a = null;
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null && (interfaceC0716sM39040a = C9742c.f36566a.m39040a(view2)) != null) {
                abstractC0702lMo3649a = interfaceC0716sM39040a.mo3649a();
            }
            if (abstractC0702lMo3649a != null) {
                return abstractC0702lMo3649a;
            }
            throw new IllegalStateException(("Expected parent or context of " + view + " to have or be a ViewTreeLifecycleOwner").toString());
        }

        @Nullable
        /* JADX INFO: renamed from: c */
        public final InterfaceC9743d m39047c(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            InterfaceC0716s interfaceC0716sM3641a = androidx.p637lifecycle.View.m3641a(view);
            if (interfaceC0716sM3641a instanceof InterfaceC9743d) {
                return (InterfaceC9743d) interfaceC0716sM3641a;
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public final void m39048d(@NotNull View view, @NotNull Function1<? super View, ? extends AbstractC0702l> findParentLifecycle) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(findParentLifecycle, "findParentLifecycle");
            ViewOnAttachStateChangeListenerC9741b viewOnAttachStateChangeListenerC9741b = new ViewOnAttachStateChangeListenerC9741b(findParentLifecycle, false, 2, null);
            androidx.p637lifecycle.View.m3642b(view, viewOnAttachStateChangeListenerC9741b);
            view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC9741b);
        }
    }

    /* JADX INFO: renamed from: K */
    void mo39038K();
}
