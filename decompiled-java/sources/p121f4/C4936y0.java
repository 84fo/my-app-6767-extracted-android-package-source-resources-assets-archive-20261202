package p121f4;

import androidx.p637lifecycle.AbstractC0727x0;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0731z0;
import androidx.p637lifecycle.InterfaceC0683c1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p263l4.CreationExtras;
import p575xu.InterfaceC12969c;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.AbstractC7267m;

/* JADX INFO: renamed from: f4.y0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aa\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u0018\u0010\u0010\u001a\u00020\u000f\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002²\u0006\u0018\u0010\u0010\u001a\u00020\u000f\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00008\nX\u008a\u0084\u0002"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Lf4/q;", "Lxu/c;", "viewModelClass", "Lkotlin/Function0;", "Landroidx/lifecycle/b1;", "storeProducer", "Ll4/a;", "extrasProducer", "Landroidx/lifecycle/a1$c;", "factoryProducer", "Lzt/h;", "b", "(Lf4/q;Lxu/c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lzt/h;", "Landroidx/lifecycle/c1;", "owner", "fragment-ktx_release"}, m29993k = 2, m29994mv = {1, 8, 0}, m29996xi = 48)
public final class C4936y0 {

    /* JADX INFO: renamed from: f4.y0$a */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/a1$c;", "b", "()Landroidx/lifecycle/a1$c;"}, m29993k = 3, m29994mv = {1, 8, 0})
    public static final class a extends AbstractC7267m implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f20099i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ComponentCallbacksC4919q componentCallbacksC4919q) {
            super(0);
            this.f20099i = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            return this.f20099i.mo3661W();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final <VM extends AbstractC0727x0> InterfaceC13940h<VM> m23687b(@NotNull ComponentCallbacksC4919q componentCallbacksC4919q, @NotNull InterfaceC12969c<VM> interfaceC12969c, @NotNull Function0<? extends C0680b1> function0, @NotNull Function0<? extends CreationExtras> function1, @Nullable Function0<? extends C0677a1.c> function2) {
        if (function2 == null) {
            function2 = new a(componentCallbacksC4919q);
        }
        return new C0731z0(interfaceC12969c, function0, function2, function1);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC0683c1 m23688c(InterfaceC13940h<? extends InterfaceC0683c1> interfaceC13940h) {
        return interfaceC13940h.getValue();
    }
}
