package mp;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0703l0;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0698j;
import androidx.p637lifecycle.InterfaceC0716s;
import br.C1390b;
import com.github.luben.zstd.BuildConfig;
import cr.AbstractC3445c;
import cr.C3446d;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p121f4.C4936y0;
import p121f4.ComponentCallbacksC4919q;
import p140fu.C5447c;
import p227jr.C6913a;
import p227jr.C6914b;
import p263l4.CreationExtras;
import p279lp.C7660m;
import p279lp.C7669v;
import p313nn.C8792f0;
import p313nn.InterfaceC8784b0;
import p313nn.ViewEnvironment;
import p369pu.InterfaceC10125n;
import p602yq.C13363b;
import p602yq.C13364c;
import p634zt.C13933d;
import p634zt.C13941i;
import p634zt.C13947o;
import p634zt.C13951s;
import p634zt.EnumC13943k;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7209j0;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: mp.c */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 ?2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002@AB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R!\u0010-\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u0012\u0004\b,\u0010\u0005\u001a\u0004\b*\u0010+R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b0\u00101R\u001b\u00108\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R$\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\n\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006B"}, m29992d2 = {"Lmp/c;", "Lcr/c;", "Lbr/b;", "Llp/m;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "rendering", "q2", "(Llp/m;)V", "Llp/v$b;", "input", "Lkotlin/Function1;", "Llp/v$c;", "handler", "r2", "(Llp/v$b;Lkotlin/jvm/functions/Function1;)V", "Lmp/m$a;", "j0", "Lmp/m$a;", "p2", "()Lmp/m$a;", "setViewModelFactory", "(Lmp/m$a;)V", "viewModelFactory", "Ljr/a;", "k0", "Ljr/a;", "m2", "()Ljr/a;", "setSystemUiController", "(Ljr/a;)V", "systemUiController", "Lnn/z;", "l0", "Lzt/h;", "n2", "()Lnn/z;", "getViewEnvironment$annotations", "viewEnvironment", "Lmp/m;", "m0", "o2", "()Lmp/m;", "viewModel", "Lmp/c$c;", "n0", "Lyq/c;", "l2", "()Lmp/c$c;", "args", "o0", "Lkotlin/jvm/functions/Function1;", "currentOutputHandler", "p0", "Landroid/view/View;", "currentView", "q0", "b", "c", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C8159c extends AbstractC3445c<C1390b, C7660m> {

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public C8169m.a viewModelFactory;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public C6913a systemUiController;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewEnvironment;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewModel;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    @NotNull
    public final C13364c args;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    @Nullable
    public Function1<? super C7669v.c, Unit> currentOutputHandler;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    @Nullable
    public View currentView;

    /* JADX INFO: renamed from: mp.c$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C1390b> {

        /* JADX INFO: renamed from: a */
        public static final a f30456a = new a();

        public a() {
            super(3, C1390b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/shared/databinding/Pi2GenericUiStepScreenBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C1390b m33135d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C1390b.m7609c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C1390b invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m33135d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: mp.c$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lmp/c$b;", BuildConfig.FLAVOR, "<init>", "()V", "Llp/v$b;", "props", "Lmp/c;", "a", "(Llp/v$b;)Lmp/c;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C8159c m33136a(@NotNull C7669v.Input props) {
            Intrinsics.checkNotNullParameter(props, "props");
            return (C8159c) C13363b.m50981a(new C8159c(), new c(props));
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: mp.c$c */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lmp/c$c;", "Landroid/os/Parcelable;", "Llp/v$b;", "props", "<init>", "(Llp/v$b;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Llp/v$b;", "()Llp/v$b;", "integration_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C7669v.Input props;

        /* JADX INFO: renamed from: mp.c$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new c(C7669v.Input.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(@NotNull C7669v.Input props) {
            Intrinsics.checkNotNullParameter(props, "props");
            this.props = props;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C7669v.Input getProps() {
            return this.props;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            this.props.writeToParcel(dest, flags);
        }
    }

    /* JADX INFO: renamed from: mp.c$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.integration.fragment.IntegrationStepFragment$onViewCreated$1", m26366f = "IntegrationStepFragment.kt", m26367l = {73}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f30458t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C8166j f30459u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8159c f30460v;

        /* JADX INFO: renamed from: mp.c$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C8159c f30461a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C8166j f30462b;

            public a(C8159c c8159c, C8166j c8166j) {
                this.f30461a = c8159c;
                this.f30462b = c8166j;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C7669v.c cVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (cVar == null) {
                    return Unit.f28062a;
                }
                if (this.f30461a.currentOutputHandler != null) {
                    this.f30462b.m31739a().setValue(null);
                    Function1 function1 = this.f30461a.currentOutputHandler;
                    if (function1 != null) {
                        function1.invoke(cVar);
                    }
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C8166j c8166j, C8159c c8159c, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f30459u = c8166j;
            this.f30460v = c8159c;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f30459u, this.f30460v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f30458t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C7669v.c> interfaceC3911c0M31739a = this.f30459u.m31739a();
                a aVar = new a(this.f30460v, this.f30459u);
                this.f30458t = 1;
                if (interfaceC3911c0M31739a.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            throw new C13933d();
        }
    }

    /* JADX INFO: renamed from: mp.c$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e implements Function0<Bundle> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f30463a;

        public e(ComponentCallbacksC4919q componentCallbacksC4919q) {
            this.f30463a = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle bundleM23527t = this.f30463a.m23527t();
            if (bundleM23527t != null) {
                return bundleM23527t;
            }
            throw new IllegalStateException("Fragment " + this.f30463a + " has null arguments");
        }
    }

    /* JADX INFO: renamed from: mp.c$f */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class f implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f30464a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1 f30465b;

        public f(ComponentCallbacksC4919q componentCallbacksC4919q, Function1 function1) {
            this.f30464a = componentCallbacksC4919q;
            this.f30465b = function1;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            return new C3446d(this.f30464a, this.f30465b);
        }
    }

    /* JADX INFO: renamed from: mp.c$g */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Lf4/q;", "b", "()Lf4/q;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class g extends AbstractC7267m implements Function0<ComponentCallbacksC4919q> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f30466i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ComponentCallbacksC4919q componentCallbacksC4919q) {
            super(0);
            this.f30466i = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComponentCallbacksC4919q invoke() {
            return this.f30466i;
        }
    }

    /* JADX INFO: renamed from: mp.c$h */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/c1;", "b", "()Landroidx/lifecycle/c1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class h extends AbstractC7267m implements Function0<InterfaceC0683c1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f30467i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function0 function0) {
            super(0);
            this.f30467i = function0;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0683c1 invoke() {
            return (InterfaceC0683c1) this.f30467i.invoke();
        }
    }

    /* JADX INFO: renamed from: mp.c$i */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/b1;", "b", "()Landroidx/lifecycle/b1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class i extends AbstractC7267m implements Function0<C0680b1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC13940h f30468i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f30468i = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0680b1 invoke() {
            return C4936y0.m23688c(this.f30468i).mo3632w();
        }
    }

    /* JADX INFO: renamed from: mp.c$j */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Ll4/a;", "b", "()Ll4/a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class j extends AbstractC7267m implements Function0<CreationExtras> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f30469i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC13940h f30470j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Function0 function0, InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f30469i = function0;
            this.f30470j = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.f30469i;
            if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                return creationExtras;
            }
            InterfaceC0683c1 interfaceC0683c1M23688c = C4936y0.m23688c(this.f30470j);
            InterfaceC0698j interfaceC0698j = interfaceC0683c1M23688c instanceof InterfaceC0698j ? (InterfaceC0698j) interfaceC0683c1M23688c : null;
            return interfaceC0698j != null ? interfaceC0698j.mo3662Y() : CreationExtras.b.f28558c;
        }
    }

    public C8159c() {
        super(a.f30456a);
        this.viewEnvironment = C13941i.m52686a(new Function0() { // from class: mp.a
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8159c.m33127s2(this.f30446a);
            }
        });
        f fVar = new f(this, new Function1() { // from class: mp.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C8159c.m33128t2(this.f30447a, (C0703l0) obj);
            }
        });
        InterfaceC13940h interfaceC13940hM52687b = C13941i.m52687b(EnumC13943k.NONE, new h(new g(this)));
        this.viewModel = C4936y0.m23687b(this, C7252d0.m30323b(C8169m.class), new i(interfaceC13940hM52687b), new j(null, interfaceC13940hM52687b), fVar);
        this.args = new C13364c(C7252d0.m30323b(c.class), new e(this));
    }

    /* JADX INFO: renamed from: n2 */
    private final ViewEnvironment m33126n2() {
        return (ViewEnvironment) this.viewEnvironment.getValue();
    }

    /* JADX INFO: renamed from: s2 */
    public static final ViewEnvironment m33127s2(C8159c c8159c) {
        return new ViewEnvironment(C7209j0.m30113g(C13951s.m52708a(C6914b.f27299b, c8159c.m33130m2())));
    }

    /* JADX INFO: renamed from: t2 */
    public static final C8169m m33128t2(C8159c c8159c, C0703l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c8159c.m33132p2().mo33173a(it);
    }

    @Override // cr.AbstractC3445c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        C8166j c8166jM33171e = m33131o2().m33171e(m33129l2().getProps());
        m18299g2(c8166jM33171e.m31741c());
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k0), null, null, new d(c8166jM33171e, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l2 */
    public final c m33129l2() {
        return (c) this.args.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: m2 */
    public final C6913a m33130m2() {
        C6913a c6913a = this.systemUiController;
        if (c6913a != null) {
            return c6913a;
        }
        Intrinsics.m30319u("systemUiController");
        return null;
    }

    /* JADX INFO: renamed from: o2 */
    public final C8169m m33131o2() {
        return (C8169m) this.viewModel.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: p2 */
    public final C8169m.a m33132p2() {
        C8169m.a aVar = this.viewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m30319u("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cr.AbstractC3445c
    /* JADX INFO: renamed from: q2, reason: merged with bridge method [inline-methods] */
    public void mo18300h2(@NotNull C7660m rendering) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        View view = this.currentView;
        if (view != null) {
            if (view != null) {
                C8792f0.m36152g(view, rendering, m33126n2());
                return;
            }
            return;
        }
        InterfaceC8784b0<C7660m> interfaceC8784b0Mo24609a = rendering.mo24609a();
        ViewEnvironment viewEnvironmentM33126n2 = m33126n2();
        Context context = ((C1390b) m50977b2()).getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.currentView = interfaceC8784b0Mo24609a.mo16600a(rendering, viewEnvironmentM33126n2, context, ((C1390b) m50977b2()).getRoot());
        ((C1390b) m50977b2()).getRoot().addView(this.currentView);
        View view2 = this.currentView;
        if (view2 != null) {
            C8792f0.m36153h(view2);
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final void m33134r2(@NotNull C7669v.Input input, @NotNull Function1<? super C7669v.c, Unit> handler) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(handler, "handler");
        m33131o2().m33172f(input);
        this.currentOutputHandler = handler;
    }
}
