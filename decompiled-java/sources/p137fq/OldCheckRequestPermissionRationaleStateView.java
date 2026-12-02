package p137fq;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.github.luben.zstd.BuildConfig;
import gq.C5991a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p204j.ActivityC6690b;
import p235k2.C6947b;
import p313nn.C8816y;
import p313nn.InterfaceC8783b;
import p313nn.InterfaceC8784b0;
import p313nn.InterfaceC8801k;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p438s5.InterfaceC10880a;
import p571xq.C12928g;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: fq.m0, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR \u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00000\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006 "}, m29992d2 = {"Lfq/m0;", "Lnn/b;", "Lfq/n0;", "permission", BuildConfig.FLAVOR, "isPermanentPermissionRejectionCheck", "Lkotlin/Function1;", BuildConfig.FLAVOR, "callback", "<init>", "(Lfq/n0;ZLkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", BuildConfig.FLAVOR, "hashCode", "()I", BuildConfig.FLAVOR, "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lfq/n0;", "b", "Z", "c", "Lkotlin/jvm/functions/Function1;", "Lnn/b0;", "d", "Lnn/b0;", "()Lnn/b0;", "viewFactory", "permissions_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class OldCheckRequestPermissionRationaleStateView implements InterfaceC8783b<OldCheckRequestPermissionRationaleStateView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC5381n0 permission;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isPermanentPermissionRejectionCheck;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    public final Function1<Boolean, Unit> callback;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8784b0<OldCheckRequestPermissionRationaleStateView> viewFactory;

    /* JADX INFO: renamed from: fq.m0$a */
    @Metadata(m29991d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0003\u0018\u0001*\u00020\u0002\"\b\b\u0002\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m29992d2 = {"Ls5/a;", "BindingT", BuildConfig.FLAVOR, "RenderingT", "binding", "Lnn/k;", "a", "(Ls5/a;)Lnn/k;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class a extends AbstractC7267m implements Function1<C5991a, InterfaceC8801k<OldCheckRequestPermissionRationaleStateView>> {

        /* JADX INFO: renamed from: fq.m0$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\n\b\u0001\u0010\u0003\u0018\u0001*\u00020\u0002\"\b\b\u0002\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m29992d2 = {"Ls5/a;", "BindingT", BuildConfig.FLAVOR, "RenderingT", "rendering", "Lnn/z;", "viewEnvironment", BuildConfig.FLAVOR, "a", "(Ljava/lang/Object;Lnn/z;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        public static final class C14085a<RenderingT> implements InterfaceC8801k {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ InterfaceC10880a f21132b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ OldCheckRequestPermissionRationaleStateView f21133c;

            public C14085a(InterfaceC10880a interfaceC10880a, OldCheckRequestPermissionRationaleStateView oldCheckRequestPermissionRationaleStateView) {
                this.f21132b = interfaceC10880a;
                this.f21133c = oldCheckRequestPermissionRationaleStateView;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p313nn.InterfaceC8801k
            /* JADX INFO: renamed from: a */
            public final void mo21782a(@NotNull RenderingT rendering, @NotNull ViewEnvironment viewEnvironment) {
                Intrinsics.checkNotNullParameter(rendering, "rendering");
                Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
                OldCheckRequestPermissionRationaleStateView oldCheckRequestPermissionRationaleStateView = (OldCheckRequestPermissionRationaleStateView) rendering;
                C5991a c5991a = (C5991a) this.f21132b;
                Context context = c5991a.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ActivityC6690b activityC6690bM49503h = C12928g.m49503h(context);
                if (oldCheckRequestPermissionRationaleStateView.callback != null) {
                    c5991a.getRoot().post(new c(c5991a, this.f21133c, oldCheckRequestPermissionRationaleStateView, activityC6690bM49503h));
                }
            }
        }

        public a() {
            super(1);
        }

        @Override // p638kotlin.jvm.functions.Function1
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8801k<OldCheckRequestPermissionRationaleStateView> invoke(@NotNull C5991a binding) {
            Intrinsics.checkNotNullParameter(binding, "binding");
            return new C14085a(binding, OldCheckRequestPermissionRationaleStateView.this);
        }
    }

    /* JADX INFO: renamed from: fq.m0$b */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class b extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C5991a> {

        /* JADX INFO: renamed from: a */
        public static final b f21134a = new b();

        public b() {
            super(3, C5991a.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/permissions/databinding/Pi2CheckRequestPermissionRationaleStateBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C5991a m24620d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C5991a.m26317b(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C5991a invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m24620d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: fq.m0$c */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5991a f21135a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ OldCheckRequestPermissionRationaleStateView f21136b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ OldCheckRequestPermissionRationaleStateView f21137c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ActivityC6690b f21138d;

        public c(C5991a c5991a, OldCheckRequestPermissionRationaleStateView oldCheckRequestPermissionRationaleStateView, OldCheckRequestPermissionRationaleStateView oldCheckRequestPermissionRationaleStateView2, ActivityC6690b activityC6690b) {
            this.f21135a = c5991a;
            this.f21136b = oldCheckRequestPermissionRationaleStateView;
            this.f21137c = oldCheckRequestPermissionRationaleStateView2;
            this.f21138d = activityC6690b;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f21135a.getRoot().isAttachedToWindow()) {
                if (this.f21136b.permission != EnumC5381n0.RecordAudio || this.f21136b.isPermanentPermissionRejectionCheck) {
                    this.f21137c.callback.invoke(Boolean.valueOf(C6947b.m29114v(this.f21138d, C5412x1.m24783c(this.f21137c.permission))));
                } else {
                    this.f21137c.callback.invoke(Boolean.TRUE);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OldCheckRequestPermissionRationaleStateView(@NotNull EnumC5381n0 permission, boolean z10, @Nullable Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        this.permission = permission;
        this.isPermanentPermissionRejectionCheck = z10;
        this.callback = function1;
        InterfaceC8801k.Companion companion = InterfaceC8801k.INSTANCE;
        this.viewFactory = new C8816y(C7252d0.m30323b(OldCheckRequestPermissionRationaleStateView.class), b.f21134a, new a());
    }

    @Override // p313nn.InterfaceC8783b
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC8784b0<OldCheckRequestPermissionRationaleStateView> mo24609a() {
        return this.viewFactory;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OldCheckRequestPermissionRationaleStateView)) {
            return false;
        }
        OldCheckRequestPermissionRationaleStateView oldCheckRequestPermissionRationaleStateView = (OldCheckRequestPermissionRationaleStateView) other;
        return this.permission == oldCheckRequestPermissionRationaleStateView.permission && this.isPermanentPermissionRejectionCheck == oldCheckRequestPermissionRationaleStateView.isPermanentPermissionRejectionCheck && Intrinsics.m30301c(this.callback, oldCheckRequestPermissionRationaleStateView.callback);
    }

    public int hashCode() {
        int iHashCode = ((this.permission.hashCode() * 31) + Boolean.hashCode(this.isPermanentPermissionRejectionCheck)) * 31;
        Function1<Boolean, Unit> function1 = this.callback;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    @NotNull
    public String toString() {
        return "OldCheckRequestPermissionRationaleStateView(permission=" + this.permission + ", isPermanentPermissionRejectionCheck=" + this.isPermanentPermissionRejectionCheck + ", callback=" + this.callback + ")";
    }
}
