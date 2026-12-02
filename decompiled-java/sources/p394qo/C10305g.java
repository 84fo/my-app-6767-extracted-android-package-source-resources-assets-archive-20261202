package p394qo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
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
import java.util.Map;
import kr.C7355g;
import no.C8860j;
import no.C8888q;
import no.C8907u2;
import no.C8908v;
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
import p263l4.CreationExtras;
import p343oo.C9746a;
import p343oo.C9748c;
import p343oo.C9750e;
import p346or.C9774j;
import p346or.C9786v;
import p346or.ComponentView;
import p346or.InterfaceC9772h;
import p346or.UiComponentScreen;
import p346or.UiStepBottomSheet;
import p369pu.InterfaceC10125n;
import p602yq.C13363b;
import p602yq.C13364c;
import p634zt.C13933d;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.C13947o;
import p634zt.EnumC13943k;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.C7265k;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qo.g */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 L2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002MNB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n0\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001b\u0010=\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R$\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\n\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001c\u0010G\u001a\b\u0012\u0002\b\u0003\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006O"}, m29992d2 = {"Lqo/g;", "Lcr/c;", "Loo/e;", "Lno/u2$d;", "<init>", "()V", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lno/u2$b;", "props", "Lkotlin/Function1;", "Lno/u2$c;", "handler", "w2", "(Lno/u2$b;Lkotlin/jvm/functions/Function1;)V", "rendering", "x2", "(Lno/u2$d;)V", "Lno/q;", "r2", "()Lno/q;", "Lno/u2$d$b;", "initialRendering", "Lqo/b;", "s2", "(Lno/u2$d$b;)Lqo/b;", "Lno/v;", "v2", "()Lno/v;", "Lqo/g$c;", "j0", "Lyq/c;", "n2", "()Lqo/g$c;", "args", "Lqo/h1$a;", "k0", "Lqo/h1$a;", "q2", "()Lqo/h1$a;", "setViewModelFactory", "(Lqo/h1$a;)V", "viewModelFactory", "Ljr/a;", "l0", "Ljr/a;", "o2", "()Ljr/a;", "setSystemUiController", "(Ljr/a;)V", "systemUiController", "Lqo/h1;", "m0", "Lzt/h;", "p2", "()Lqo/h1;", "viewModel", "n0", "Lkotlin/jvm/functions/Function1;", "currentOutputHandler", "o0", "Lno/u2$d;", "pendingRendering", "Lor/h;", "p0", "Lor/h;", "currentScreenRenderer", "Lor/s;", "q0", "Lor/s;", "currentBottomSheet", "r0", "b", "c", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10305g extends AbstractC3445c<C9750e, C8907u2.d> {

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public final C13364c args;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public C10310h1.a viewModelFactory;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    public C6913a systemUiController;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewModel;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    @Nullable
    public Function1<? super C8907u2.c, Unit> currentOutputHandler;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    @Nullable
    public C8907u2.d pendingRendering;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    @Nullable
    public InterfaceC9772h<?> currentScreenRenderer;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    @Nullable
    public UiStepBottomSheet currentBottomSheet;

    /* JADX INFO: renamed from: qo.g$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C9750e> {

        /* JADX INFO: renamed from: a */
        public static final a f38940a = new a();

        public a() {
            super(3, C9750e.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/document/databinding/Pi2FragmentDocumentStepBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C9750e m41319d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C9750e.m39076c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C9750e invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m41319d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: qo.g$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lqo/g$b;", BuildConfig.FLAVOR, "<init>", "()V", "Lno/u2$b;", "props", "Lqo/g;", "a", "(Lno/u2$b;)Lqo/g;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C10305g m41320a(@NotNull C8907u2.Input props) {
            Intrinsics.checkNotNullParameter(props, "props");
            return (C10305g) C13363b.m50981a(new C10305g(), new c(props));
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: qo.g$c */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lqo/g$c;", "Landroid/os/Parcelable;", "Lno/u2$b;", "props", "<init>", "(Lno/u2$b;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Lno/u2$b;", "()Lno/u2$b;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C8907u2.Input props;

        /* JADX INFO: renamed from: qo.g$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new c(C8907u2.Input.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(@NotNull C8907u2.Input props) {
            Intrinsics.checkNotNullParameter(props, "props");
            this.props = props;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C8907u2.Input getProps() {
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

    /* JADX INFO: renamed from: qo.g$d */
    @Metadata(m29991d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"qo/g$d", "Lor/h;", "rendering", "Ljr/a;", "systemUiController", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;Ljr/a;)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class d implements InterfaceC9772h<C8907u2.d.b> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ UiComponentScreen f38942b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1390b f38943c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC10125n f38944d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C9774j f38945e;

        public d(UiComponentScreen uiComponentScreen, C1390b c1390b, InterfaceC10125n interfaceC10125n, C9774j c9774j) {
            this.f38942b = uiComponentScreen;
            this.f38943c = c1390b;
            this.f38944d = interfaceC10125n;
            this.f38945e = c9774j;
        }

        @Override // p346or.InterfaceC9772h
        /* JADX INFO: renamed from: b */
        public void mo21376b(C8907u2.d.b rendering, C6913a systemUiController) {
            Intrinsics.checkNotNullParameter(rendering, "rendering");
            Integer numM39133i = this.f38942b.m39133i();
            if (numM39133i != null) {
                C1390b c1390b = this.f38943c;
                int iIntValue = numM39133i.intValue();
                c1390b.getRoot().setBackgroundColor(iIntValue);
                if (systemUiController != null) {
                    Context context = c1390b.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    systemUiController.m29014a(context, iIntValue);
                }
            }
            UiComponentScreen uiComponentScreen = this.f38942b;
            Context context2 = this.f38943c.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Drawable drawableM39131a = uiComponentScreen.m39131a(context2);
            if (drawableM39131a != null) {
                C1390b c1390b2 = this.f38943c;
                c1390b2.getRoot().setBackground(drawableM39131a);
                c1390b2.f5879d.setBackgroundColor(0);
            }
            this.f38944d.invoke(this.f38943c, rendering, this.f38945e.getViewBindings().m39141a());
        }
    }

    /* JADX INFO: renamed from: qo.g$e */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.step.DocumentStepFragment$onViewCreated$1", m26366f = "DocumentStepFragment.kt", m26367l = {74}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f38946t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C10301e1 f38947u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C10305g f38948v;

        /* JADX INFO: renamed from: qo.g$e$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C10305g f38949a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C10301e1 f38950b;

            public a(C10305g c10305g, C10301e1 c10301e1) {
                this.f38949a = c10305g;
                this.f38950b = c10301e1;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C8907u2.c cVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (cVar == null) {
                    return Unit.f28062a;
                }
                if (this.f38949a.currentOutputHandler != null) {
                    this.f38950b.m31739a().setValue(null);
                    Function1 function1 = this.f38949a.currentOutputHandler;
                    if (function1 != null) {
                        function1.invoke(cVar);
                    }
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C10301e1 c10301e1, C10305g c10305g, InterfaceC4681b<? super e> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f38947u = c10301e1;
            this.f38948v = c10305g;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new e(this.f38947u, this.f38948v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f38946t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C8907u2.c> interfaceC3911c0M31739a = this.f38947u.m31739a();
                a aVar = new a(this.f38948v, this.f38947u);
                this.f38946t = 1;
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

    /* JADX INFO: renamed from: qo.g$f */
    @Metadata(m29991d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"qo/g$f", "Lor/h;", "rendering", "Ljr/a;", "systemUiController", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;Ljr/a;)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class f implements InterfaceC9772h<C8860j> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ UiComponentScreen f38951b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1390b f38952c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC10125n f38953d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C9774j f38954e;

        public f(UiComponentScreen uiComponentScreen, C1390b c1390b, InterfaceC10125n interfaceC10125n, C9774j c9774j) {
            this.f38951b = uiComponentScreen;
            this.f38952c = c1390b;
            this.f38953d = interfaceC10125n;
            this.f38954e = c9774j;
        }

        @Override // p346or.InterfaceC9772h
        /* JADX INFO: renamed from: b */
        public void mo21376b(C8860j rendering, C6913a systemUiController) {
            Intrinsics.checkNotNullParameter(rendering, "rendering");
            Integer numM39133i = this.f38951b.m39133i();
            if (numM39133i != null) {
                C1390b c1390b = this.f38952c;
                int iIntValue = numM39133i.intValue();
                c1390b.getRoot().setBackgroundColor(iIntValue);
                if (systemUiController != null) {
                    Context context = c1390b.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    systemUiController.m29014a(context, iIntValue);
                }
            }
            UiComponentScreen uiComponentScreen = this.f38951b;
            Context context2 = this.f38952c.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Drawable drawableM39131a = uiComponentScreen.m39131a(context2);
            if (drawableM39131a != null) {
                C1390b c1390b2 = this.f38952c;
                c1390b2.getRoot().setBackground(drawableM39131a);
                c1390b2.f5879d.setBackgroundColor(0);
            }
            this.f38953d.invoke(this.f38952c, rendering, this.f38954e.getViewBindings().m39141a());
        }
    }

    /* JADX INFO: renamed from: qo.g$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class g extends C7265k implements InterfaceC10125n<C1390b, C8860j, Map<String, ? extends ComponentView>, Unit> {
        public g(Object obj) {
            super(3, obj, C8860j.class, "showRendering", "showRendering$document_release(Lcom/withpersona/sdk2/inquiry/shared/databinding/Pi2GenericUiStepScreenBinding;Lcom/withpersona/sdk2/inquiry/document/DocumentInstructionsView;Ljava/util/Map;)V", 0);
        }

        /* JADX INFO: renamed from: d */
        public final void m41325d(C1390b p8, C8860j p10, Map<String, ComponentView> p11) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            Intrinsics.checkNotNullParameter(p10, "p1");
            Intrinsics.checkNotNullParameter(p11, "p2");
            ((C8860j) this.receiver).m36257h(p8, p10, p11);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ Unit invoke(C1390b c1390b, C8860j c8860j, Map<String, ? extends ComponentView> map) {
            m41325d(c1390b, c8860j, map);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: qo.g$h */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class h implements Function0<Bundle> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f38955a;

        public h(ComponentCallbacksC4919q componentCallbacksC4919q) {
            this.f38955a = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle bundleM23527t = this.f38955a.m23527t();
            if (bundleM23527t != null) {
                return bundleM23527t;
            }
            throw new IllegalStateException("Fragment " + this.f38955a + " has null arguments");
        }
    }

    /* JADX INFO: renamed from: qo.g$i */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class i implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f38956a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1 f38957b;

        public i(ComponentCallbacksC4919q componentCallbacksC4919q, Function1 function1) {
            this.f38956a = componentCallbacksC4919q;
            this.f38957b = function1;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            return new C3446d(this.f38956a, this.f38957b);
        }
    }

    /* JADX INFO: renamed from: qo.g$j */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Lf4/q;", "b", "()Lf4/q;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class j extends AbstractC7267m implements Function0<ComponentCallbacksC4919q> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f38958i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ComponentCallbacksC4919q componentCallbacksC4919q) {
            super(0);
            this.f38958i = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComponentCallbacksC4919q invoke() {
            return this.f38958i;
        }
    }

    /* JADX INFO: renamed from: qo.g$k */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/c1;", "b", "()Landroidx/lifecycle/c1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class k extends AbstractC7267m implements Function0<InterfaceC0683c1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f38959i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Function0 function0) {
            super(0);
            this.f38959i = function0;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0683c1 invoke() {
            return (InterfaceC0683c1) this.f38959i.invoke();
        }
    }

    /* JADX INFO: renamed from: qo.g$l */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/b1;", "b", "()Landroidx/lifecycle/b1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class l extends AbstractC7267m implements Function0<C0680b1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC13940h f38960i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f38960i = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0680b1 invoke() {
            return C4936y0.m23688c(this.f38960i).mo3632w();
        }
    }

    /* JADX INFO: renamed from: qo.g$m */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Ll4/a;", "b", "()Ll4/a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class m extends AbstractC7267m implements Function0<CreationExtras> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f38961i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC13940h f38962j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Function0 function0, InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f38961i = function0;
            this.f38962j = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.f38961i;
            if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                return creationExtras;
            }
            InterfaceC0683c1 interfaceC0683c1M23688c = C4936y0.m23688c(this.f38962j);
            InterfaceC0698j interfaceC0698j = interfaceC0683c1M23688c instanceof InterfaceC0698j ? (InterfaceC0698j) interfaceC0683c1M23688c : null;
            return interfaceC0698j != null ? interfaceC0698j.mo3662Y() : CreationExtras.b.f28558c;
        }
    }

    public C10305g() {
        super(a.f38940a);
        this.args = new C13364c(C7252d0.m30323b(c.class), new h(this));
        i iVar = new i(this, new Function1() { // from class: qo.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10305g.m41309z2(this.f38879a, (C0703l0) obj);
            }
        });
        InterfaceC13940h interfaceC13940hM52687b = C13941i.m52687b(EnumC13943k.NONE, new k(new j(this)));
        this.viewModel = C4936y0.m23687b(this, C7252d0.m30323b(C10310h1.class), new l(interfaceC13940hM52687b), new m(null, interfaceC13940hM52687b), iVar);
    }

    /* JADX INFO: renamed from: t2 */
    public static final Unit m41306t2(C1390b pendingBinding, Map map) {
        Intrinsics.checkNotNullParameter(pendingBinding, "pendingBinding");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        ConstraintLayout root = pendingBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C7355g.m30811d(root, false, false, false, false, 15, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u2 */
    public static final Unit m41307u2(C1390b pendingBinding, C8907u2.d.b pendingRendering, Map map) {
        Intrinsics.checkNotNullParameter(pendingBinding, "pendingBinding");
        Intrinsics.checkNotNullParameter(pendingRendering, "pendingRendering");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        C10314j.m41342d(pendingBinding, pendingRendering);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y2 */
    public static final Unit m41308y2(C1390b binding, Map map) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        ConstraintLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C7355g.m30811d(root, false, false, false, false, 15, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z2 */
    public static final C10310h1 m41309z2(C10305g c10305g, C0703l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c10305g.m41313q2().mo41335a(it, c10305g.m41310n2().getProps());
    }

    @Override // cr.AbstractC3445c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        C10301e1 stateManager = m41312p2().getStateManager();
        m18299g2(stateManager.m31741c());
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k0), null, null, new e(stateManager, this, null), 3, null);
        C8907u2.d dVar = this.pendingRendering;
        if (dVar != null) {
            mo18300h2(dVar);
        }
        this.pendingRendering = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n2 */
    public final c m41310n2() {
        return (c) this.args.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: o2 */
    public final C6913a m41311o2() {
        C6913a c6913a = this.systemUiController;
        if (c6913a != null) {
            return c6913a;
        }
        Intrinsics.m30319u("systemUiController");
        return null;
    }

    /* JADX INFO: renamed from: p2 */
    public final C10310h1 m41312p2() {
        return (C10310h1) this.viewModel.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: q2 */
    public final C10310h1.a m41313q2() {
        C10310h1.a aVar = this.viewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m30319u("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r2 */
    public final C8888q m41314r2() {
        C9746a c9746aM39066c = C9746a.m39066c(LayoutInflater.from(((C9750e) m50977b2()).f36606c.getContext()), ((C9750e) m50977b2()).f36606c, false);
        Intrinsics.checkNotNullExpressionValue(c9746aM39066c, "inflate(...)");
        ((C9750e) m50977b2()).f36606c.removeAllViews();
        ((C9750e) m50977b2()).f36606c.addView(c9746aM39066c.getRoot());
        return new C8888q(c9746aM39066c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s2 */
    public final C10290b m41315s2(C8907u2.d.b initialRendering) {
        C9786v c9786v = C9786v.f36872a;
        FrameLayout content = ((C9750e) m50977b2()).f36606c;
        Intrinsics.checkNotNullExpressionValue(content, "content");
        UiComponentScreen uiScreen = initialRendering.getUiScreen();
        Function2<? super C1390b, ? super Map<String, ComponentView>, Unit> function2 = new Function2() { // from class: qo.e
            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return C10305g.m41306t2((C1390b) obj, (Map) obj2);
            }
        };
        InterfaceC10125n interfaceC10125n = new InterfaceC10125n() { // from class: qo.f
            @Override // p369pu.InterfaceC10125n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C10305g.m41307u2((C1390b) obj, (C8907u2.d.b) obj2, (Map) obj3);
            }
        };
        C1390b c1390bM7609c = C1390b.m7609c(LayoutInflater.from(content.getContext()), content, false);
        Intrinsics.checkNotNullExpressionValue(c1390bM7609c, "inflate(...)");
        content.removeAllViews();
        content.addView(c1390bM7609c.getRoot());
        return new C10290b(new d(uiScreen, c1390bM7609c, interfaceC10125n, c9786v.m39174l(c1390bM7609c, uiScreen, function2, true)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v2 */
    public final C8908v m41316v2() {
        C9748c c9748cM39071c = C9748c.m39071c(LayoutInflater.from(((C9750e) m50977b2()).f36606c.getContext()), ((C9750e) m50977b2()).f36606c, false);
        Intrinsics.checkNotNullExpressionValue(c9748cM39071c, "inflate(...)");
        ((C9750e) m50977b2()).f36606c.removeAllViews();
        ((C9750e) m50977b2()).f36606c.addView(c9748cM39071c.getRoot());
        return new C8908v(c9748cM39071c);
    }

    /* JADX INFO: renamed from: w2 */
    public final void m41317w2(@NotNull C8907u2.Input props, @NotNull Function1<? super C8907u2.c, Unit> handler) {
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(handler, "handler");
        m41312p2().m41334f(props);
        this.currentOutputHandler = handler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cr.AbstractC3445c
    /* JADX INFO: renamed from: x2, reason: merged with bridge method [inline-methods] */
    public void mo18300h2(@NotNull C8907u2.d rendering) {
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        if (rendering instanceof C8860j) {
            InterfaceC9772h<?> interfaceC9772h = this.currentScreenRenderer;
            C10287a c10287a = interfaceC9772h instanceof C10287a ? (C10287a) interfaceC9772h : null;
            if (c10287a == null) {
                C9786v c9786v = C9786v.f36872a;
                FrameLayout content = ((C9750e) m50977b2()).f36606c;
                Intrinsics.checkNotNullExpressionValue(content, "content");
                UiComponentScreen uiScreen = ((C8860j) rendering).getUiScreen();
                Function2<? super C1390b, ? super Map<String, ComponentView>, Unit> function2 = new Function2() { // from class: qo.d
                    @Override // p638kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C10305g.m41308y2((C1390b) obj, (Map) obj2);
                    }
                };
                g gVar = new g(rendering);
                C1390b c1390bM7609c = C1390b.m7609c(LayoutInflater.from(content.getContext()), content, false);
                Intrinsics.checkNotNullExpressionValue(c1390bM7609c, "inflate(...)");
                content.removeAllViews();
                content.addView(c1390bM7609c.getRoot());
                c10287a = new C10287a(new f(uiScreen, c1390bM7609c, gVar, c9786v.m39174l(c1390bM7609c, uiScreen, function2, true)));
            }
            c10287a.mo21376b((C8860j) rendering, m41311o2());
            this.currentScreenRenderer = c10287a;
        } else if (rendering instanceof C8907u2.d.LoadingAnimation) {
            InterfaceC9772h<?> interfaceC9772h2 = this.currentScreenRenderer;
            C8888q c8888qM41314r2 = interfaceC9772h2 instanceof C8888q ? (C8888q) interfaceC9772h2 : null;
            if (c8888qM41314r2 == null) {
                c8888qM41314r2 = m41314r2();
            }
            c8888qM41314r2.mo21376b((C8907u2.d.LoadingAnimation) rendering, m41311o2());
            this.currentScreenRenderer = c8888qM41314r2;
        } else if (rendering instanceof C8907u2.d.ReviewCaptures) {
            InterfaceC9772h<?> interfaceC9772h3 = this.currentScreenRenderer;
            C8908v c8908vM41316v2 = interfaceC9772h3 instanceof C8908v ? (C8908v) interfaceC9772h3 : null;
            if (c8908vM41316v2 == null) {
                c8908vM41316v2 = m41316v2();
            }
            c8908vM41316v2.mo21376b((C8907u2.d.ReviewCaptures) rendering, m41311o2());
            this.currentScreenRenderer = c8908vM41316v2;
        } else {
            if (!(rendering instanceof C8907u2.d.b)) {
                throw new C13944l();
            }
            InterfaceC9772h<?> interfaceC9772h4 = this.currentScreenRenderer;
            C10290b c10290bM41315s2 = interfaceC9772h4 instanceof C10290b ? (C10290b) interfaceC9772h4 : null;
            if (c10290bM41315s2 == null) {
                c10290bM41315s2 = m41315s2((C8907u2.d.b) rendering);
            }
            c10290bM41315s2.mo21376b((C8907u2.d.b) rendering, m41311o2());
            this.currentScreenRenderer = c10290bM41315s2;
        }
        UiStepBottomSheet bottomSheet = rendering.getBottomSheet();
        if (bottomSheet != null) {
            FrameLayout bottomSheet2 = ((C9750e) m50977b2()).f36605b;
            Intrinsics.checkNotNullExpressionValue(bottomSheet2, "bottomSheet");
            bottomSheet.m39157k(bottomSheet2);
            this.currentBottomSheet = bottomSheet;
            return;
        }
        UiStepBottomSheet uiStepBottomSheet = this.currentBottomSheet;
        if (uiStepBottomSheet != null) {
            uiStepBottomSheet.m39156j();
        }
        this.currentBottomSheet = null;
    }
}
