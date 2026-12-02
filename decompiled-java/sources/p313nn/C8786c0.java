package p313nn;

import android.content.res.Resources;
import android.view.View;
import androidx.p637lifecycle.AbstractC0704m;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import p019av.C0980g2;
import p019av.C0987i;
import p019av.C1025q0;
import p019av.CoroutineName;
import p019av.EnumC1029r0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p342on.C9742c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.coroutines.C7242e;
import p638kotlin.coroutines.CoroutineContext;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: nn.c0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aD\u0010\n\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0000H\u0003¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, m29992d2 = {"Landroid/view/View;", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/Function2;", "Lav/p0;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "Lav/d2;", "b", "(Landroid/view/View;Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;)Lav/d2;", "Lnn/c;", "a", "(Landroid/view/View;)Lnn/c;", "wf1-core-android"}, m29993k = 2, m29994mv = {1, 6, 0}, m29996xi = 48)
public final class C8786c0 {

    /* JADX INFO: renamed from: nn.c0$a */
    @Metadata(m29991d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m29992d2 = {BuildConfig.FLAVOR, "b", "()V"}, m29993k = 3, m29994mv = {1, 6, 0})
    public static final class a extends AbstractC7267m implements Function0<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewOnAttachStateChangeListenerC8785c f33505i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CoroutineContext f33506j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> f33507k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(ViewOnAttachStateChangeListenerC8785c viewOnAttachStateChangeListenerC8785c, CoroutineContext coroutineContext, Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
            super(0);
            this.f33505i = viewOnAttachStateChangeListenerC8785c;
            this.f33506j = coroutineContext;
            this.f33507k = function2;
        }

        /* JADX INFO: renamed from: b */
        public final void m36128b() {
            C0987i.m5703c(this.f33505i.getCoroutineScope(), this.f33506j, EnumC1029r0.UNDISPATCHED, this.f33507k);
        }

        @Override // p638kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m36128b();
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final ViewOnAttachStateChangeListenerC8785c m36125a(View view) {
        Object tag = view.getTag(C8807p.f33570b);
        ViewOnAttachStateChangeListenerC8785c viewOnAttachStateChangeListenerC8785c = null;
        ViewOnAttachStateChangeListenerC8785c viewOnAttachStateChangeListenerC8785c2 = tag instanceof ViewOnAttachStateChangeListenerC8785c ? (ViewOnAttachStateChangeListenerC8785c) tag : null;
        if (viewOnAttachStateChangeListenerC8785c2 != null && C1025q0.m5919i(viewOnAttachStateChangeListenerC8785c2.getCoroutineScope())) {
            viewOnAttachStateChangeListenerC8785c = viewOnAttachStateChangeListenerC8785c2;
        }
        if (viewOnAttachStateChangeListenerC8785c != null) {
            return viewOnAttachStateChangeListenerC8785c;
        }
        InterfaceC0716s interfaceC0716sM39040a = C9742c.f36566a.m39040a(view);
        if (interfaceC0716sM39040a == null) {
            throw new IllegalStateException("ViewTreeLifecycleOwner is required by View.ensureAttachedScope");
        }
        AbstractC0704m abstractC0704mM3722a = C0718t.m3722a(interfaceC0716sM39040a);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        sb3.append((Object) view.getClass().getName());
        sb3.append('@');
        sb3.append(view.hashCode());
        sb2.append(sb3.toString());
        if (view.getId() != -1) {
            try {
                String resourceEntryName = view.getResources().getResourceEntryName(view.getId());
                sb2.append('-');
                sb2.append(resourceEntryName);
            } catch (Resources.NotFoundException unused) {
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        ViewOnAttachStateChangeListenerC8785c viewOnAttachStateChangeListenerC8785c3 = new ViewOnAttachStateChangeListenerC8785c(C1025q0.m5920j(abstractC0704mM3722a, new CoroutineName(string)));
        view.setTag(C8807p.f33570b, viewOnAttachStateChangeListenerC8785c3);
        view.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC8785c3);
        return viewOnAttachStateChangeListenerC8785c3;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final InterfaceC0965d2 m36126b(@NotNull View view, @NotNull CoroutineContext context, @NotNull Function2<? super InterfaceC1021p0, ? super InterfaceC4681b<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        if (context.get(InterfaceC0965d2.INSTANCE) != null) {
            throw new IllegalArgumentException("Expected custom CoroutineContext to not contain a Job.");
        }
        ViewOnAttachStateChangeListenerC8785c viewOnAttachStateChangeListenerC8785cM36125a = m36125a(view);
        a aVar = new a(viewOnAttachStateChangeListenerC8785cM36125a, context, block);
        if (view.isAttachedToWindow()) {
            aVar.invoke();
        } else {
            viewOnAttachStateChangeListenerC8785cM36125a.m36123c(aVar);
        }
        return C0980g2.m5674j(viewOnAttachStateChangeListenerC8785cM36125a.getCoroutineScope().getCoroutineContext());
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC0965d2 m36127c(View view, CoroutineContext coroutineContext, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            coroutineContext = C7242e.f28124a;
        }
        return m36126b(view, coroutineContext, function2);
    }
}
