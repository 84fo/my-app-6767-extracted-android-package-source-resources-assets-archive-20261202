package p601yp;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0703l0;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0698j;
import androidx.p637lifecycle.InterfaceC0716s;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.C3250i;
import com.withpersona.sdk2.inquiry.internal.InterfaceC3253l;
import com.withpersona.sdk2.inquiry.internal.InterfaceC3254m;
import cr.C3446d;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import np.InterfaceC8964s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p121f4.AbstractC4908k0;
import p121f4.C4936y0;
import p121f4.ComponentCallbacksC4919q;
import p140fu.C5447c;
import p180hq.C6290m;
import p227jr.C6913a;
import p263l4.CreationExtras;
import p367pp.C10097c;
import p488ut.InterfaceC11910a;
import p488ut.InterfaceC11913d;
import p510vp.C12285e0;
import p510vp.C12304n0;
import p510vp.InterfaceC12314s0;
import p602yq.C13362a;
import p602yq.C13363b;
import p602yq.C13364c;
import p634zt.C13933d;
import p634zt.C13941i;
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
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import to.C11430e;

/* JADX INFO: renamed from: yp.d */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 ]2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002^_B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u00103\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010;\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001b\u0010V\u001a\u00020R8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\bS\u0010N\u001a\u0004\bT\u0010UR\u001b\u0010\\\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[¨\u0006`"}, m29992d2 = {"Lyp/d;", "Lyq/a;", "Lpp/c;", "Lut/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", BuildConfig.FLAVOR, "F0", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "J0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lut/a;", BuildConfig.FLAVOR, "c", "()Lut/a;", "Lcom/withpersona/sdk2/inquiry/internal/i;", "p2", "()Lcom/withpersona/sdk2/inquiry/internal/i;", "Lnp/s;", "h0", "Lnp/s;", "j2", "()Lnp/s;", "setInquiryComponent$inquiry_internal_release", "(Lnp/s;)V", "inquiryComponent", "Lyp/f$a;", "i0", "Lyp/f$a;", "m2", "()Lyp/f$a;", "setViewModelFactory", "(Lyp/f$a;)V", "viewModelFactory", "Lyp/i$a;", "j0", "Lyp/i$a;", "o2", "()Lyp/i$a;", "setWorkflowStateViewModelFactory", "(Lyp/i$a;)V", "workflowStateViewModelFactory", "Ljr/a;", "k0", "Ljr/a;", "getSystemUiController", "()Ljr/a;", "setSystemUiController", "(Ljr/a;)V", "systemUiController", "Lto/e;", "l0", "Lto/e;", "getFeatureFlagManager", "()Lto/e;", "setFeatureFlagManager", "(Lto/e;)V", "featureFlagManager", "Lvp/n0;", "m0", "Lvp/n0;", "k2", "()Lvp/n0;", "setInquiryStateRenderer", "(Lvp/n0;)V", "inquiryStateRenderer", "Lyp/f;", "n0", "Lzt/h;", "l2", "()Lyp/f;", "viewModel", "Lyp/i;", "o0", "n2", "()Lyp/i;", "workflowStateViewModel", "Lyp/d$b;", "p0", "Lyq/c;", "i2", "()Lyp/d$b;", "args", "q0", "b", "a", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C13354d extends C13362a<C10097c> implements InterfaceC11913d {

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    public InterfaceC8964s inquiryComponent;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public C13356f.a viewModelFactory;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    public C13359i.a workflowStateViewModelFactory;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public C6913a systemUiController;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    public C11430e featureFlagManager;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    public C12304n0 inquiryStateRenderer;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewModel;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h workflowStateViewModel;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    @NotNull
    public final C13364c args;

    /* JADX INFO: renamed from: yp.d$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lyp/d$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "inquiryId", "sessionToken", "Lcom/withpersona/sdk2/inquiry/internal/m;", "inquiryWorkflowProps", "Lyp/d;", "a", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/internal/m;)Lyp/d;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C13354d m50940a(@Nullable String inquiryId, @Nullable String sessionToken, @NotNull InterfaceC3254m inquiryWorkflowProps) {
            Intrinsics.checkNotNullParameter(inquiryWorkflowProps, "inquiryWorkflowProps");
            return (C13354d) C13363b.m50981a(new C13354d(), new b(inquiryId, sessionToken, inquiryWorkflowProps));
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: yp.d$b */
    @Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a¨\u0006\u001b"}, m29992d2 = {"Lyp/d$b;", "Landroid/os/Parcelable;", BuildConfig.FLAVOR, "inquiryId", "sessionToken", "Lcom/withpersona/sdk2/inquiry/internal/m;", "inquiryWorkflowProps", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/withpersona/sdk2/inquiry/internal/m;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Ljava/lang/String;", "getInquiryId", "()Ljava/lang/String;", "b", "getSessionToken", "c", "Lcom/withpersona/sdk2/inquiry/internal/m;", "()Lcom/withpersona/sdk2/inquiry/internal/m;", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @Nullable
        public final String inquiryId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @Nullable
        public final String sessionToken;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC3254m inquiryWorkflowProps;

        /* JADX INFO: renamed from: yp.d$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final b createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new b(parcel.readString(), parcel.readString(), (InterfaceC3254m) parcel.readParcelable(b.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final b[] newArray(int i10) {
                return new b[i10];
            }
        }

        public b(@Nullable String str, @Nullable String str2, @NotNull InterfaceC3254m inquiryWorkflowProps) {
            Intrinsics.checkNotNullParameter(inquiryWorkflowProps, "inquiryWorkflowProps");
            this.inquiryId = str;
            this.sessionToken = str2;
            this.inquiryWorkflowProps = inquiryWorkflowProps;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final InterfaceC3254m getInquiryWorkflowProps() {
            return this.inquiryWorkflowProps;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.inquiryId);
            dest.writeString(this.sessionToken);
            dest.writeParcelable(this.inquiryWorkflowProps, flags);
        }
    }

    /* JADX INFO: renamed from: yp.d$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.workflows.InquiryWorkflowFragment$onViewCreated$1", m26366f = "InquiryWorkflowFragment.kt", m26367l = {117}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f48824t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C12285e0 f48825u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C13354d f48826v;

        /* JADX INFO: renamed from: yp.d$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C13354d f48827a;

            public a(C13354d c13354d) {
                this.f48827a = c13354d;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC12314s0 interfaceC12314s0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C12304n0 c12304n0M50934k2 = this.f48827a.m50934k2();
                C10097c c10097cM50977b2 = this.f48827a.m50977b2();
                AbstractC4908k0 abstractC4908k0M23530u = this.f48827a.m23530u();
                Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23530u, "getChildFragmentManager(...)");
                c12304n0M50934k2.m47707h(interfaceC12314s0, c10097cM50977b2, abstractC4908k0M23530u);
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C12285e0 c12285e0, C13354d c13354d, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f48825u = c12285e0;
            this.f48826v = c13354d;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f48825u, this.f48826v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f48824t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<InterfaceC12314s0> interfaceC3911c0M31741c = this.f48825u.m31741c();
                a aVar = new a(this.f48826v);
                this.f48824t = 1;
                if (interfaceC3911c0M31741c.collect(aVar, this) == objM24843e) {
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

    /* JADX INFO: renamed from: yp.d$d */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.workflows.InquiryWorkflowFragment$onViewCreated$2", m26366f = "InquiryWorkflowFragment.kt", m26367l = {126}, m26368m = "invokeSuspend")
    public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f48828t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C12285e0 f48829u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C13354d f48830v;

        /* JADX INFO: renamed from: yp.d$d$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C12285e0 f48831a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C13354d f48832b;

            public a(C12285e0 c12285e0, C13354d c13354d) {
                this.f48831a = c12285e0;
                this.f48832b = c13354d;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(InterfaceC3253l interfaceC3253l, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (interfaceC3253l == null) {
                    return Unit.f28062a;
                }
                this.f48831a.m31739a().setValue(null);
                this.f48832b.m50939p2().m17062o2(interfaceC3253l);
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C12285e0 c12285e0, C13354d c13354d, InterfaceC4681b<? super d> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f48829u = c12285e0;
            this.f48830v = c13354d;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new d(this.f48829u, this.f48830v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f48828t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<InterfaceC3253l> interfaceC3911c0M31739a = this.f48829u.m31739a();
                a aVar = new a(this.f48829u, this.f48830v);
                this.f48828t = 1;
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

    /* JADX INFO: renamed from: yp.d$e */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e implements Function0<Bundle> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f48833a;

        public e(ComponentCallbacksC4919q componentCallbacksC4919q) {
            this.f48833a = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle bundleM23527t = this.f48833a.m23527t();
            if (bundleM23527t != null) {
                return bundleM23527t;
            }
            throw new IllegalStateException("Fragment " + this.f48833a + " has null arguments");
        }
    }

    /* JADX INFO: renamed from: yp.d$f */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Ll4/a;", "b", "()Ll4/a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class f extends AbstractC7267m implements Function0<CreationExtras> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f48834i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC13940h f48835j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f48834i = function0;
            this.f48835j = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.f48834i;
            if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                return creationExtras;
            }
            InterfaceC0683c1 interfaceC0683c1M23688c = C4936y0.m23688c(this.f48835j);
            InterfaceC0698j interfaceC0698j = interfaceC0683c1M23688c instanceof InterfaceC0698j ? (InterfaceC0698j) interfaceC0683c1M23688c : null;
            return interfaceC0698j != null ? interfaceC0698j.mo3662Y() : CreationExtras.b.f28558c;
        }
    }

    /* JADX INFO: renamed from: yp.d$g */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class g implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f48836a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1 f48837b;

        public g(ComponentCallbacksC4919q componentCallbacksC4919q, Function1 function1) {
            this.f48836a = componentCallbacksC4919q;
            this.f48837b = function1;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            return new C3446d(this.f48836a, this.f48837b);
        }
    }

    /* JADX INFO: renamed from: yp.d$h */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Lf4/q;", "b", "()Lf4/q;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class h extends AbstractC7267m implements Function0<ComponentCallbacksC4919q> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f48838i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ComponentCallbacksC4919q componentCallbacksC4919q) {
            super(0);
            this.f48838i = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComponentCallbacksC4919q invoke() {
            return this.f48838i;
        }
    }

    /* JADX INFO: renamed from: yp.d$i */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/c1;", "b", "()Landroidx/lifecycle/c1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class i extends AbstractC7267m implements Function0<InterfaceC0683c1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f48839i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Function0 function0) {
            super(0);
            this.f48839i = function0;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0683c1 invoke() {
            return (InterfaceC0683c1) this.f48839i.invoke();
        }
    }

    /* JADX INFO: renamed from: yp.d$j */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/b1;", "b", "()Landroidx/lifecycle/b1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class j extends AbstractC7267m implements Function0<C0680b1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC13940h f48840i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f48840i = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0680b1 invoke() {
            return C4936y0.m23688c(this.f48840i).mo3632w();
        }
    }

    /* JADX INFO: renamed from: yp.d$k */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Ll4/a;", "b", "()Ll4/a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class k extends AbstractC7267m implements Function0<CreationExtras> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f48841i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC13940h f48842j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Function0 function0, InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f48841i = function0;
            this.f48842j = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.f48841i;
            if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                return creationExtras;
            }
            InterfaceC0683c1 interfaceC0683c1M23688c = C4936y0.m23688c(this.f48842j);
            InterfaceC0698j interfaceC0698j = interfaceC0683c1M23688c instanceof InterfaceC0698j ? (InterfaceC0698j) interfaceC0683c1M23688c : null;
            return interfaceC0698j != null ? interfaceC0698j.mo3662Y() : CreationExtras.b.f28558c;
        }
    }

    /* JADX INFO: renamed from: yp.d$l */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class l implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f48843a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1 f48844b;

        public l(ComponentCallbacksC4919q componentCallbacksC4919q, Function1 function1) {
            this.f48843a = componentCallbacksC4919q;
            this.f48844b = function1;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            return new C3446d(this.f48843a, this.f48844b);
        }
    }

    /* JADX INFO: renamed from: yp.d$m */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Lf4/q;", "b", "()Lf4/q;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class m extends AbstractC7267m implements Function0<ComponentCallbacksC4919q> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f48845i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(ComponentCallbacksC4919q componentCallbacksC4919q) {
            super(0);
            this.f48845i = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComponentCallbacksC4919q invoke() {
            return this.f48845i;
        }
    }

    /* JADX INFO: renamed from: yp.d$n */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/c1;", "b", "()Landroidx/lifecycle/c1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class n extends AbstractC7267m implements Function0<InterfaceC0683c1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f48846i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Function0 function0) {
            super(0);
            this.f48846i = function0;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0683c1 invoke() {
            return (InterfaceC0683c1) this.f48846i.invoke();
        }
    }

    /* JADX INFO: renamed from: yp.d$o */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/b1;", "b", "()Landroidx/lifecycle/b1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class o extends AbstractC7267m implements Function0<C0680b1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC13940h f48847i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f48847i = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0680b1 invoke() {
            return C4936y0.m23688c(this.f48847i).mo3632w();
        }
    }

    public C13354d() {
        g gVar = new g(this, new Function1() { // from class: yp.b
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13354d.m50930q2(this.f48809a, (C0703l0) obj);
            }
        });
        h hVar = new h(this);
        EnumC13943k enumC13943k = EnumC13943k.NONE;
        InterfaceC13940h interfaceC13940hM52687b = C13941i.m52687b(enumC13943k, new i(hVar));
        this.viewModel = C4936y0.m23687b(this, C7252d0.m30323b(C13356f.class), new j(interfaceC13940hM52687b), new k(null, interfaceC13940hM52687b), gVar);
        l lVar = new l(this, new Function1() { // from class: yp.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C13354d.m50931r2(this.f48810a, (C0703l0) obj);
            }
        });
        InterfaceC13940h interfaceC13940hM52687b2 = C13941i.m52687b(enumC13943k, new n(new m(this)));
        this.workflowStateViewModel = C4936y0.m23687b(this, C7252d0.m30323b(C13359i.class), new o(interfaceC13940hM52687b2), new f(null, interfaceC13940hM52687b2), lVar);
        this.args = new C13364c(C7252d0.m30323b(b.class), new e(this));
    }

    /* JADX INFO: renamed from: q2 */
    public static final C13356f m50930q2(C13354d c13354d, C0703l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c13354d.m50936m2().mo50964a(it);
    }

    /* JADX INFO: renamed from: r2 */
    public static final C13359i m50931r2(C13354d c13354d, C0703l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c13354d.m50938o2().mo50972a(it);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(@Nullable Bundle savedInstanceState) {
        m50939p2().m17060m2().mo16910a().mo16911a(this);
        super.mo6933F0(savedInstanceState);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NotNull
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.mo6840J0(inflater, container, savedInstanceState);
        C10097c c10097cM40282c = C10097c.m40282c(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(c10097cM40282c, "inflate(...)");
        m50980e2(c10097cM40282c);
        FrameLayout root = m50977b2().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // p488ut.InterfaceC11913d
    @NotNull
    /* JADX INFO: renamed from: c */
    public InterfaceC11910a<? super Object> mo18296c() {
        return m50933j2().mo16877a();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        m50977b2().f37919c.setVisibility(0);
        C6290m c6290mMo16885i = m50933j2().mo16885i();
        AbstractC4908k0 abstractC4908k0M23530u = m23530u();
        Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23530u, "getChildFragmentManager(...)");
        int id2 = m50977b2().f37919c.getId();
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        c6290mMo16885i.m27199d(abstractC4908k0M23530u, id2, interfaceC0716sM23504k0);
        C12285e0 c12285e0M50963e = m50935l2().m50963e(m50932i2().getInquiryWorkflowProps());
        InterfaceC0716s interfaceC0716sM23504k1 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k1, "getViewLifecycleOwner(...)");
        C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k1), null, null, new c(c12285e0M50963e, this, null), 3, null);
        InterfaceC0716s interfaceC0716sM23504k2 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k2, "getViewLifecycleOwner(...)");
        C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k2), null, null, new d(c12285e0M50963e, this, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i2 */
    public final b m50932i2() {
        return (b) this.args.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: j2 */
    public final InterfaceC8964s m50933j2() {
        InterfaceC8964s interfaceC8964s = this.inquiryComponent;
        if (interfaceC8964s != null) {
            return interfaceC8964s;
        }
        Intrinsics.m30319u("inquiryComponent");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: k2 */
    public final C12304n0 m50934k2() {
        C12304n0 c12304n0 = this.inquiryStateRenderer;
        if (c12304n0 != null) {
            return c12304n0;
        }
        Intrinsics.m30319u("inquiryStateRenderer");
        return null;
    }

    /* JADX INFO: renamed from: l2 */
    public final C13356f m50935l2() {
        return (C13356f) this.viewModel.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: m2 */
    public final C13356f.a m50936m2() {
        C13356f.a aVar = this.viewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m30319u("viewModelFactory");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: n2 */
    public final C13359i m50937n2() {
        return (C13359i) this.workflowStateViewModel.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: o2 */
    public final C13359i.a m50938o2() {
        C13359i.a aVar = this.workflowStateViewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m30319u("workflowStateViewModelFactory");
        return null;
    }

    /* JADX INFO: renamed from: p2 */
    public final C3250i m50939p2() {
        ComponentCallbacksC4919q componentCallbacksC4919qM23452J = m23452J();
        Intrinsics.m30302d(componentCallbacksC4919qM23452J, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.internal.InquiryFragment");
        return (C3250i) componentCallbacksC4919qM23452J;
    }
}
