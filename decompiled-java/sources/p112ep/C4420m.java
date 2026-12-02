package p112ep;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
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
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import cr.AbstractC3445c;
import cr.C3446d;
import eu.InterfaceC4681b;
import gp.C5979e;
import gp.C5984j;
import gp.C5985k;
import gp.C5990p;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.io.File;
import java.util.Map;
import kr.C7355g;
import kr.EnumC7360l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p018ap.C0877a;
import p018ap.C0880d;
import p018ap.C0881e;
import p018ap.C0883g;
import p018ap.C0884h;
import p018ap.C0886j;
import p018ap.C0889m;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p121f4.C4936y0;
import p121f4.ComponentCallbacksC4919q;
import p140fu.C5447c;
import p179hp.C6270j;
import p179hp.C6277q;
import p179hp.InterfaceC6271k;
import p227jr.C6913a;
import p227jr.C6914b;
import p251ko.C7185a;
import p251ko.EnumC7188d;
import p263l4.CreationExtras;
import p313nn.ViewEnvironment;
import p346or.C9774j;
import p346or.C9786v;
import p346or.ComponentView;
import p346or.InterfaceC9772h;
import p346or.UiComponentScreen;
import p369pu.InterfaceC10125n;
import p509vo.C12161d2;
import p509vo.C12212n3;
import p509vo.C12214o0;
import p509vo.C12253w;
import p509vo.EnumC12183i;
import p509vo.InterfaceC12267y3;
import p539wo.C12642c0;
import p539wo.C12666z;
import p539wo.InterfaceC12644d0;
import p569xo.C12898m;
import p569xo.C12906u;
import p569xo.InterfaceC12908w;
import p571xq.C12933i0;
import p602yq.C13363b;
import p602yq.C13364c;
import p634zt.C13933d;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.C13951s;
import p634zt.EnumC13943k;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Pair;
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
import sn.C11029h0;
import sn.C11042m;
import sn.C11056t;
import sn.InterfaceC11031i;
import to.C11430e;
import tt.InterfaceC11562a;

/* JADX INFO: renamed from: ep.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u0093\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0094\u0001\u0095\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J%\u0010\u000b\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\r0#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\r0#2\u0006\u0010\b\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J!\u0010.\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\r2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0014¢\u0006\u0004\b0\u00101J)\u00107\u001a\u00020\u00062\u0006\u00103\u001a\u0002022\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u000604¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010\u0005R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\"\u0010G\u001a\u00020@8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010O\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010X\u001a\b\u0012\u0004\u0012\u00020Q0P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010p\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR!\u0010w\u001a\u00020q8BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\br\u0010s\u0012\u0004\bv\u0010\u0005\u001a\u0004\bt\u0010uR\u001b\u0010|\u001a\u00020x8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\by\u0010s\u001a\u0004\bz\u0010{R$\u0010\u007f\u001a\u0010\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u0006\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0085\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0096\u0001"}, m29992d2 = {"Lep/m;", "Lcr/c;", "Lap/e;", "Lvo/y3;", "<init>", "()V", BuildConfig.FLAVOR, "F2", "rendering", "Lkotlin/Function0;", "bind", "G2", "(Lvo/y3;Lkotlin/jvm/functions/Function0;)V", "Landroid/view/View;", "newView", "Lkr/l;", "transition", "Q2", "(Landroid/view/View;Lkr/l;)V", "Lvo/y3$h;", "Landroid/content/Context;", "context", "C2", "(Lvo/y3$h;Landroid/content/Context;)V", "Lvo/y3$d;", "y2", "(Lvo/y3$d;Landroid/content/Context;)V", "Lvo/y3$k;", "E2", "(Lvo/y3$k;Landroid/content/Context;)V", "Lvo/y3$g;", "z2", "(Lvo/y3$g;Landroid/content/Context;)V", "Lvo/y3$b;", "initialRendering", "Lkotlin/Pair;", "Lxo/u;", "w2", "(Lvo/y3$b;)Lkotlin/Pair;", "Lvo/y3$i;", "Lhp/q;", "D2", "(Lvo/y3$i;)Lkotlin/Pair;", "view", "Landroid/os/Bundle;", "savedInstanceState", "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "S2", "(Lvo/y3;)V", "Lvo/d2$a;", "input", "Lkotlin/Function1;", "Lvo/d2$b;", "handler", "R2", "(Lvo/d2$a;Lkotlin/jvm/functions/Function1;)V", "M0", "Lep/m$c;", "j0", "Lyq/c;", "H2", "()Lep/m$c;", "args", "Lep/i1$a;", "k0", "Lep/i1$a;", "P2", "()Lep/i1$a;", "setViewModelFactory", "(Lep/i1$a;)V", "viewModelFactory", "Lsn/t;", "l0", "Lsn/t;", "I2", "()Lsn/t;", "setCameraPreview", "(Lsn/t;)V", "cameraPreview", "Ltt/a;", "Lsn/h0;", "m0", "Ltt/a;", "K2", "()Ltt/a;", "setGovernmentIdFeed", "(Ltt/a;)V", "governmentIdFeed", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "n0", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "M2", "()Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "setTrackingEventsLogger", "(Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;)V", "trackingEventsLogger", "Lto/e;", "o0", "Lto/e;", "J2", "()Lto/e;", "setFeatureFlagManager", "(Lto/e;)V", "featureFlagManager", "Ljr/a;", "p0", "Ljr/a;", "L2", "()Ljr/a;", "setSystemUiController", "(Ljr/a;)V", "systemUiController", "Lnn/z;", "q0", "Lzt/h;", "N2", "()Lnn/z;", "getViewEnvironment$annotations", "viewEnvironment", "Lep/i1;", "r0", "O2", "()Lep/i1;", "viewModel", "s0", "Lkotlin/jvm/functions/Function1;", "currentOutputHandler", BuildConfig.FLAVOR, "t0", "Ljava/lang/Object;", "currentRunner", "u0", "Lvo/y3;", "currentScreen", "v0", "pendingRendering", "w0", "Lxo/u;", "retainedCameraRunner", "x0", "Landroid/view/View;", "retainedCameraView", "Lsn/i;", "y0", "Lsn/i;", "cameraController", "z0", "b", "c", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C4420m extends AbstractC3445c<C0881e, InterfaceC12267y3> {

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public final C13364c args;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    public C4411i1.a viewModelFactory;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    public C11056t cameraPreview;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    public InterfaceC11562a<C11029h0> governmentIdFeed;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    public TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    public C11430e featureFlagManager;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    public C6913a systemUiController;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewEnvironment;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewModel;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    @Nullable
    public Function1<? super C12161d2.b, Unit> currentOutputHandler;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    @Nullable
    public Object currentRunner;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata */
    @Nullable
    public InterfaceC12267y3 currentScreen;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata */
    @Nullable
    public InterfaceC12267y3 pendingRendering;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata */
    @Nullable
    public C12906u retainedCameraRunner;

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata */
    @Nullable
    public View retainedCameraView;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata */
    @Nullable
    public InterfaceC11031i cameraController;

    /* JADX INFO: renamed from: ep.m$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class a extends C7265k implements InterfaceC10125n<LayoutInflater, ViewGroup, Boolean, C0881e> {

        /* JADX INFO: renamed from: a */
        public static final a f17989a = new a();

        public a() {
            super(3, C0881e.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/withpersona/sdk2/inquiry/governmentid/databinding/Pi2GovernmentidFragmentBinding;", 0);
        }

        /* JADX INFO: renamed from: d */
        public final C0881e m21559d(LayoutInflater p8, ViewGroup viewGroup, boolean z10) {
            Intrinsics.checkNotNullParameter(p8, "p0");
            return C0881e.m5331c(p8, viewGroup, z10);
        }

        @Override // p369pu.InterfaceC10125n
        public /* bridge */ /* synthetic */ C0881e invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, Boolean bool) {
            return m21559d(layoutInflater, viewGroup, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: ep.m$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lep/m$b;", BuildConfig.FLAVOR, "<init>", "()V", "Lvo/d2$a;", "props", "Lep/m;", "a", "(Lvo/d2$a;)Lep/m;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C4420m m21560a(@NotNull C12161d2.a props) {
            Intrinsics.checkNotNullParameter(props, "props");
            return (C4420m) C13363b.m50981a(new C4420m(), new c(props));
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: ep.m$c */
    @Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"Lep/m$c;", "Landroid/os/Parcelable;", "Lvo/d2$a;", "props", "<init>", "(Lvo/d2$a;)V", BuildConfig.FLAVOR, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", BuildConfig.FLAVOR, "writeToParcel", "(Landroid/os/Parcel;I)V", "a", "Lvo/d2$a;", "()Lvo/d2$a;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C12161d2.a props;

        /* JADX INFO: renamed from: ep.m$c$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final c createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new c(C12161d2.a.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(@NotNull C12161d2.a props) {
            Intrinsics.checkNotNullParameter(props, "props");
            this.props = props;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final C12161d2.a getProps() {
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

    /* JADX INFO: renamed from: ep.m$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17991a;

        static {
            int[] iArr = new int[EnumC12183i.values().length];
            try {
                iArr[EnumC12183i.V0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12183i.K0000.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f17991a = iArr;
        }
    }

    /* JADX INFO: renamed from: ep.m$e */
    @Metadata(m29991d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00028\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m29992d2 = {"ep/m$e", "Lor/h;", "rendering", "Ljr/a;", "systemUiController", BuildConfig.FLAVOR, "b", "(Ljava/lang/Object;Ljr/a;)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class e implements InterfaceC9772h<InterfaceC12267y3.g> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ UiComponentScreen f17992b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1390b f17993c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC10125n f17994d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C9774j f17995e;

        public e(UiComponentScreen uiComponentScreen, C1390b c1390b, InterfaceC10125n interfaceC10125n, C9774j c9774j) {
            this.f17992b = uiComponentScreen;
            this.f17993c = c1390b;
            this.f17994d = interfaceC10125n;
            this.f17995e = c9774j;
        }

        @Override // p346or.InterfaceC9772h
        /* JADX INFO: renamed from: b */
        public void mo21376b(InterfaceC12267y3.g rendering, C6913a systemUiController) {
            Intrinsics.checkNotNullParameter(rendering, "rendering");
            Integer numM39133i = this.f17992b.m39133i();
            if (numM39133i != null) {
                C1390b c1390b = this.f17993c;
                int iIntValue = numM39133i.intValue();
                c1390b.getRoot().setBackgroundColor(iIntValue);
                if (systemUiController != null) {
                    Context context = c1390b.getRoot().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    systemUiController.m29014a(context, iIntValue);
                }
            }
            UiComponentScreen uiComponentScreen = this.f17992b;
            Context context2 = this.f17993c.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Drawable drawableM39131a = uiComponentScreen.m39131a(context2);
            if (drawableM39131a != null) {
                C1390b c1390b2 = this.f17993c;
                c1390b2.getRoot().setBackground(drawableM39131a);
                c1390b2.f5879d.setBackgroundColor(0);
            }
            this.f17994d.invoke(this.f17993c, rendering, this.f17995e.getViewBindings().m39141a());
        }
    }

    /* JADX INFO: renamed from: ep.m$f */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"ep/m$f", "Lhp/k$a;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Lhp/k;", "a", "(Landroid/content/Context;Landroid/view/ViewGroup;)Lhp/k;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class f implements InterfaceC6271k.a {
        @Override // p179hp.InterfaceC6271k.a
        /* JADX INFO: renamed from: a */
        public InterfaceC6271k mo21564a(Context context, ViewGroup container) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C6270j(context, container);
        }
    }

    /* JADX INFO: renamed from: ep.m$g */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepFragment$finalizeVideoCaptureThenBind$1", m26366f = "GovernmentIdStepFragment.kt", m26367l = {343}, m26368m = "invokeSuspend")
    public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f17996t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ InterfaceC11031i f17997u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ Function0<Unit> f17998v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ C4420m f17999w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ InterfaceC12267y3 f18000x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC11031i interfaceC11031i, Function0<Unit> function0, C4420m c4420m, InterfaceC12267y3 interfaceC12267y3, InterfaceC4681b<? super g> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f17997u = interfaceC11031i;
            this.f17998v = function0;
            this.f17999w = c4420m;
            this.f18000x = interfaceC12267y3;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new g(this.f17997u, this.f17998v, this.f17999w, this.f18000x, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objMo43379k;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f17996t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11031i interfaceC11031i = this.f17997u;
                if (interfaceC11031i != null) {
                    this.f17996t = 1;
                    objMo43379k = interfaceC11031i.mo43379k(this);
                    if (objMo43379k == objM24843e) {
                        return objM24843e;
                    }
                }
                this.f17998v.invoke();
                this.f17999w.m21542F2();
                this.f17999w.currentScreen = this.f18000x;
                return Unit.f28062a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            objMo43379k = ((C13946n) obj).getValue();
            C4420m c4420m = this.f17999w;
            InterfaceC11031i interfaceC11031i2 = this.f17997u;
            if (C13946n.m52697h(objMo43379k)) {
                c4420m.m21551O2().getGovernmentIdStepStateManager().m21492f0((File) objMo43379k, interfaceC11031i2.mo43374f());
            }
            C13946n.m52690a(objMo43379k);
            this.f17998v.invoke();
            this.f17999w.m21542F2();
            this.f17999w.currentScreen = this.f18000x;
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: ep.m$h */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepFragment$onViewCreated$1", m26366f = "GovernmentIdStepFragment.kt", m26367l = {144}, m26368m = "invokeSuspend")
    public static final class h extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18001t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C4402f1 f18002u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C4420m f18003v;

        /* JADX INFO: renamed from: ep.m$h$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C4420m f18004a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C4402f1 f18005b;

            public a(C4420m c4420m, C4402f1 c4402f1) {
                this.f18004a = c4420m;
                this.f18005b = c4402f1;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C12161d2.b bVar, InterfaceC4681b<? super Unit> interfaceC4681b) {
                if (bVar == null) {
                    return Unit.f28062a;
                }
                if (this.f18004a.currentOutputHandler != null) {
                    this.f18005b.m31739a().setValue(null);
                    Function1 function1 = this.f18004a.currentOutputHandler;
                    if (function1 != null) {
                        function1.invoke(bVar);
                    }
                }
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C4402f1 c4402f1, C4420m c4420m, InterfaceC4681b<? super h> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18002u = c4402f1;
            this.f18003v = c4420m;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new h(this.f18002u, this.f18003v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((h) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18001t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C12161d2.b> interfaceC3911c0M31739a = this.f18002u.m31739a();
                a aVar = new a(this.f18003v, this.f18002u);
                this.f18001t = 1;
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

    /* JADX INFO: renamed from: ep.m$i */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepFragment$render$16", m26366f = "GovernmentIdStepFragment.kt", m26367l = {313, 314}, m26368m = "invokeSuspend")
    public static final class i extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18006t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC12267y3 f18008v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Context f18009w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(InterfaceC12267y3 interfaceC12267y3, Context context, InterfaceC4681b<? super i> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18008v = interfaceC12267y3;
            this.f18009w = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C4420m.this.new i(this.f18008v, this.f18009w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((i) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
        
            if (r5 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
        
            if (r5.m43493b(r1, r4) == r0) goto L18;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMo43379k;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18006t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11031i interfaceC11031i = C4420m.this.cameraController;
                if (interfaceC11031i != null) {
                    this.f18006t = 1;
                    objMo43379k = interfaceC11031i.mo43379k(this);
                } else {
                    C11042m c11042m = C11042m.f40865a;
                    Context contextM23451I1 = C4420m.this.m23451I1();
                    Intrinsics.checkNotNullExpressionValue(contextM23451I1, "requireContext(...)");
                    this.f18006t = 2;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                C13947o.m52701b(obj);
                objMo43379k = ((C13946n) obj).getValue();
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C4420m.this.m21539C2((InterfaceC12267y3.h) this.f18008v, this.f18009w);
            C4420m.this.m21542F2();
            C4420m.this.currentScreen = this.f18008v;
            return Unit.f28062a;
            C13946n.m52690a(objMo43379k);
            C11042m c11042m2 = C11042m.f40865a;
            Context contextM23451I2 = C4420m.this.m23451I1();
            Intrinsics.checkNotNullExpressionValue(contextM23451I2, "requireContext(...)");
            this.f18006t = 2;
        }
    }

    /* JADX INFO: renamed from: ep.m$j */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.governmentid.persona_workflow.GovernmentIdStepFragment$render$9", m26366f = "GovernmentIdStepFragment.kt", m26367l = {252, 253}, m26368m = "invokeSuspend")
    public static final class j extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f18010t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ InterfaceC12267y3 f18012v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Context f18013w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC12267y3 interfaceC12267y3, Context context, InterfaceC4681b<? super j> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f18012v = interfaceC12267y3;
            this.f18013w = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C4420m.this.new j(this.f18012v, this.f18013w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((j) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
        
            if (r5 == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
        
            if (r5.m43493b(r1, r4) == r0) goto L18;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objMo43379k;
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f18010t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC11031i interfaceC11031i = C4420m.this.cameraController;
                if (interfaceC11031i != null) {
                    this.f18010t = 1;
                    objMo43379k = interfaceC11031i.mo43379k(this);
                } else {
                    C11042m c11042m = C11042m.f40865a;
                    Context contextM23451I1 = C4420m.this.m23451I1();
                    Intrinsics.checkNotNullExpressionValue(contextM23451I1, "requireContext(...)");
                    this.f18010t = 2;
                }
                return objM24843e;
            }
            if (i10 == 1) {
                C13947o.m52701b(obj);
                objMo43379k = ((C13946n) obj).getValue();
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            C4420m.this.m21557y2((InterfaceC12267y3.d) this.f18012v, this.f18013w);
            C4420m.this.m21542F2();
            C4420m.this.currentScreen = this.f18012v;
            return Unit.f28062a;
            C13946n.m52690a(objMo43379k);
            C11042m c11042m2 = C11042m.f40865a;
            Context contextM23451I2 = C4420m.this.m23451I1();
            Intrinsics.checkNotNullExpressionValue(contextM23451I2, "requireContext(...)");
            this.f18010t = 2;
        }
    }

    /* JADX INFO: renamed from: ep.m$k */
    @Metadata(m29991d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"ep/m$k", "Lwo/d0$a;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Lwo/d0;", "a", "(Landroid/content/Context;Landroid/view/ViewGroup;)Lwo/d0;", "government-id_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class k implements InterfaceC12644d0.a {
        @Override // p539wo.InterfaceC12644d0.a
        /* JADX INFO: renamed from: a */
        public InterfaceC12644d0 mo21566a(Context context, ViewGroup container) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new C12666z(context, container);
        }
    }

    /* JADX INFO: renamed from: ep.m$l */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class l implements Function0<Bundle> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f18014a;

        public l(ComponentCallbacksC4919q componentCallbacksC4919q) {
            this.f18014a = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bundle invoke() {
            Bundle bundleM23527t = this.f18014a.m23527t();
            if (bundleM23527t != null) {
                return bundleM23527t;
            }
            throw new IllegalStateException("Fragment " + this.f18014a + " has null arguments");
        }
    }

    /* JADX INFO: renamed from: ep.m$m */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class m implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ComponentCallbacksC4919q f18015a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Function1 f18016b;

        public m(ComponentCallbacksC4919q componentCallbacksC4919q, Function1 function1) {
            this.f18015a = componentCallbacksC4919q;
            this.f18016b = function1;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            return new C3446d(this.f18015a, this.f18016b);
        }
    }

    /* JADX INFO: renamed from: ep.m$n */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Lf4/q;", "b", "()Lf4/q;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class n extends AbstractC7267m implements Function0<ComponentCallbacksC4919q> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f18017i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(ComponentCallbacksC4919q componentCallbacksC4919q) {
            super(0);
            this.f18017i = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComponentCallbacksC4919q invoke() {
            return this.f18017i;
        }
    }

    /* JADX INFO: renamed from: ep.m$o */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/c1;", "b", "()Landroidx/lifecycle/c1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class o extends AbstractC7267m implements Function0<InterfaceC0683c1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f18018i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Function0 function0) {
            super(0);
            this.f18018i = function0;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0683c1 invoke() {
            return (InterfaceC0683c1) this.f18018i.invoke();
        }
    }

    /* JADX INFO: renamed from: ep.m$p */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/b1;", "b", "()Landroidx/lifecycle/b1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class p extends AbstractC7267m implements Function0<C0680b1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC13940h f18019i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f18019i = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0680b1 invoke() {
            return C4936y0.m23688c(this.f18019i).mo3632w();
        }
    }

    /* JADX INFO: renamed from: ep.m$q */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Ll4/a;", "b", "()Ll4/a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class q extends AbstractC7267m implements Function0<CreationExtras> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f18020i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC13940h f18021j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Function0 function0, InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f18020i = function0;
            this.f18021j = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.f18020i;
            if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                return creationExtras;
            }
            InterfaceC0683c1 interfaceC0683c1M23688c = C4936y0.m23688c(this.f18021j);
            InterfaceC0698j interfaceC0698j = interfaceC0683c1M23688c instanceof InterfaceC0698j ? (InterfaceC0698j) interfaceC0683c1M23688c : null;
            return interfaceC0698j != null ? interfaceC0698j.mo3662Y() : CreationExtras.b.f28558c;
        }
    }

    public C4420m() {
        super(a.f17989a);
        this.args = new C13364c(C7252d0.m30323b(c.class), new l(this));
        this.viewEnvironment = C13941i.m52686a(new Function0() { // from class: ep.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4420m.m21522V2(this.f17960a);
            }
        });
        m mVar = new m(this, new Function1() { // from class: ep.i
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C4420m.m21523W2(this.f17964a, (C0703l0) obj);
            }
        });
        InterfaceC13940h interfaceC13940hM52687b = C13941i.m52687b(EnumC13943k.NONE, new o(new n(this)));
        this.viewModel = C4936y0.m23687b(this, C7252d0.m30323b(C4411i1.class), new p(interfaceC13940hM52687b), new q(null, interfaceC13940hM52687b), mVar);
    }

    /* JADX INFO: renamed from: A2 */
    public static final Unit m21518A2(C1390b binding, Map map) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        ConstraintLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        C7355g.m30811d(root, false, false, false, false, 15, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B2 */
    public static final Unit m21519B2(C1390b binding, InterfaceC12267y3.g pendingRendering, Map map) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(pendingRendering, "pendingRendering");
        Intrinsics.checkNotNullParameter(map, "<unused var>");
        C4426p.m21576d(binding, pendingRendering);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: T2 */
    public static final Unit m21520T2(C4420m c4420m, InterfaceC12267y3 interfaceC12267y3, Context context) {
        c4420m.m21541E2((InterfaceC12267y3.k) interfaceC12267y3, context);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: U2 */
    public static final Unit m21521U2(C4420m c4420m, InterfaceC12267y3 interfaceC12267y3, Context context) {
        c4420m.m21558z2((InterfaceC12267y3.g) interfaceC12267y3, context);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V2 */
    public static final ViewEnvironment m21522V2(C4420m c4420m) {
        return new ViewEnvironment(C7209j0.m30113g(C13951s.m52708a(C6914b.f27299b, c4420m.m21548L2())));
    }

    /* JADX INFO: renamed from: W2 */
    public static final C4411i1 m21523W2(C4420m c4420m, C0703l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c4420m.m21552P2().mo21512a(it, c4420m.m21544H2().getProps());
    }

    /* JADX INFO: renamed from: x2 */
    public static final InterfaceC12908w m21538x2(C11029h0 governmentIdFeed, C11056t cameraPreview, C11430e featureFlagManager, InterfaceC12267y3.b initialRendering, Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(governmentIdFeed, "governmentIdFeed");
        Intrinsics.checkNotNullParameter(cameraPreview, "cameraPreview");
        Intrinsics.checkNotNullParameter(featureFlagManager, "featureFlagManager");
        Intrinsics.checkNotNullParameter(initialRendering, "initialRendering");
        Intrinsics.checkNotNullParameter(context, "context");
        return new C12898m(governmentIdFeed, cameraPreview, featureFlagManager, initialRendering, context, viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: C2 */
    public final void m21539C2(InterfaceC12267y3.h rendering, Context context) {
        Object obj = this.currentRunner;
        View view = null;
        if (!(obj instanceof C5985k)) {
            obj = null;
        }
        Object obj2 = (C5985k) obj;
        if (obj2 == null) {
            C0884h c0884hM5340c = C0884h.m5340c(LayoutInflater.from(context), ((C0881e) m50977b2()).f4122b, false);
            Intrinsics.checkNotNullExpressionValue(c0884hM5340c, "inflate(...)");
            Pair pair = new Pair(new C5985k(c0884hM5340c), c0884hM5340c.getRoot());
            Object objM29998a = pair.m29998a();
            view = (View) pair.m29999b();
            obj2 = objM29998a;
        }
        EnumC7360l transition = rendering.mo47407a(this.currentScreen) ? EnumC7360l.NONE : rendering.getTransition();
        if (view != null) {
            m21553Q2(view, transition);
        }
        ((C5985k) obj2).mo21782a(rendering, m21550N2());
        this.currentRunner = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: D2 */
    public final Pair<C6277q, View> m21540D2(InterfaceC12267y3.i rendering) {
        EnumC7188d enumC7188d;
        Context context = ((C0881e) m50977b2()).f4122b.getContext();
        C7185a.a aVarM29986c = C7185a.f28045a.m29986c(InterfaceC6271k.a.class, new f());
        int i10 = d.f17991a[rendering.getDesignVersion().ordinal()];
        if (i10 == 1) {
            enumC7188d = EnumC7188d.DefaultGovIdReview;
        } else {
            if (i10 != 2) {
                throw new C13944l();
            }
            enumC7188d = EnumC7188d.K0000GovIdReview;
        }
        InterfaceC6271k.a aVar = (InterfaceC6271k.a) aVarM29986c.m29987a(enumC7188d);
        Intrinsics.checkNotNull(context);
        InterfaceC6271k interfaceC6271kMo21564a = aVar.mo21564a(context, ((C0881e) m50977b2()).f4122b);
        return new Pair<>(new C6277q(interfaceC6271kMo21564a), interfaceC6271kMo21564a.getRoot());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E2 */
    public final void m21541E2(InterfaceC12267y3.k rendering, Context context) {
        Object obj = this.currentRunner;
        View view = null;
        if (!(obj instanceof C12214o0)) {
            obj = null;
        }
        Object obj2 = (C12214o0) obj;
        if (obj2 == null) {
            C0889m c0889mM5355c = C0889m.m5355c(LayoutInflater.from(context), ((C0881e) m50977b2()).f4122b, false);
            Intrinsics.checkNotNullExpressionValue(c0889mM5355c, "inflate(...)");
            Pair pair = new Pair(new C12214o0(c0889mM5355c), c0889mM5355c.getRoot());
            Object objM29998a = pair.m29998a();
            view = (View) pair.m29999b();
            obj2 = objM29998a;
        }
        EnumC7360l transition = rendering.mo47407a(this.currentScreen) ? EnumC7360l.NONE : rendering.getTransition();
        if (view != null) {
            m21553Q2(view, transition);
        }
        ((C12214o0) obj2).mo21782a(rendering, m21550N2());
        this.currentRunner = obj2;
    }

    /* JADX INFO: renamed from: F2 */
    public final void m21542F2() {
        View view = this.retainedCameraView;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        this.retainedCameraRunner = null;
        this.retainedCameraView = null;
        this.cameraController = null;
    }

    /* JADX INFO: renamed from: G2 */
    public final void m21543G2(InterfaceC12267y3 rendering, Function0<Unit> bind) {
        InterfaceC11031i interfaceC11031i = this.cameraController;
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k0), null, null, new g(interfaceC11031i, bind, this, rendering, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H2 */
    public final c m21544H2() {
        return (c) this.args.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: I2 */
    public final C11056t m21545I2() {
        C11056t c11056t = this.cameraPreview;
        if (c11056t != null) {
            return c11056t;
        }
        Intrinsics.m30319u("cameraPreview");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: J2 */
    public final C11430e m21546J2() {
        C11430e c11430e = this.featureFlagManager;
        if (c11430e != null) {
            return c11430e;
        }
        Intrinsics.m30319u("featureFlagManager");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: K2 */
    public final InterfaceC11562a<C11029h0> m21547K2() {
        InterfaceC11562a<C11029h0> interfaceC11562a = this.governmentIdFeed;
        if (interfaceC11562a != null) {
            return interfaceC11562a;
        }
        Intrinsics.m30319u("governmentIdFeed");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: L2 */
    public final C6913a m21548L2() {
        C6913a c6913a = this.systemUiController;
        if (c6913a != null) {
            return c6913a;
        }
        Intrinsics.m30319u("systemUiController");
        return null;
    }

    @Override // p602yq.C13362a, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: M0 */
    public void mo7016M0() {
        m21542F2();
        super.mo7016M0();
    }

    @NotNull
    /* JADX INFO: renamed from: M2 */
    public final TrackingEventsLogger m21549M2() {
        TrackingEventsLogger trackingEventsLogger = this.trackingEventsLogger;
        if (trackingEventsLogger != null) {
            return trackingEventsLogger;
        }
        Intrinsics.m30319u("trackingEventsLogger");
        return null;
    }

    /* JADX INFO: renamed from: N2 */
    public final ViewEnvironment m21550N2() {
        return (ViewEnvironment) this.viewEnvironment.getValue();
    }

    /* JADX INFO: renamed from: O2 */
    public final C4411i1 m21551O2() {
        return (C4411i1) this.viewModel.getValue();
    }

    @NotNull
    /* JADX INFO: renamed from: P2 */
    public final C4411i1.a m21552P2() {
        C4411i1.a aVar = this.viewModelFactory;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.m30319u("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Q2 */
    public final void m21553Q2(View newView, EnumC7360l transition) {
        Object tag = ((C0881e) m50977b2()).f4122b.getTag(C12212n3.f44826l0);
        View view = tag instanceof View ? (View) tag : null;
        if (this.currentScreen == null) {
            transition = EnumC7360l.NONE;
        }
        if (view != null) {
            FrameLayout content = ((C0881e) m50977b2()).f4122b;
            Intrinsics.checkNotNullExpressionValue(content, "content");
            C12933i0.m49513a(content, view, newView, transition);
        } else {
            ((C0881e) m50977b2()).f4122b.addView(newView);
        }
        ((C0881e) m50977b2()).f4122b.setTag(C12212n3.f44826l0, newView);
    }

    /* JADX INFO: renamed from: R2 */
    public final void m21554R2(@NotNull C12161d2.a input, @NotNull Function1<? super C12161d2.b, Unit> handler) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(handler, "handler");
        m21551O2().m21511f(input);
        this.currentOutputHandler = handler;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d7  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // cr.AbstractC3445c
    /* JADX INFO: renamed from: S2, reason: merged with bridge method [inline-methods] */
    public void mo18300h2(@NotNull final InterfaceC12267y3 rendering) {
        Object obj;
        C6277q c6277q;
        EnumC7360l transition;
        EnumC7188d enumC7188d;
        Intrinsics.checkNotNullParameter(rendering, "rendering");
        if (!m50979d2()) {
            this.pendingRendering = rendering;
            return;
        }
        final Context contextM23451I1 = m23451I1();
        Intrinsics.checkNotNullExpressionValue(contextM23451I1, "requireContext(...)");
        View viewM29999b = null;
        if (rendering instanceof InterfaceC12267y3.e) {
            Object obj2 = this.currentRunner;
            if (!(obj2 instanceof C12253w)) {
                obj2 = null;
            }
            Object obj3 = (C12253w) obj2;
            if (obj3 == null) {
                C0883g c0883gM5337c = C0883g.m5337c(LayoutInflater.from(contextM23451I1), ((C0881e) m50977b2()).f4122b, false);
                Intrinsics.checkNotNullExpressionValue(c0883gM5337c, "inflate(...)");
                Pair pair = new Pair(new C12253w(c0883gM5337c), c0883gM5337c.getRoot());
                Object objM29998a = pair.m29998a();
                viewM29999b = (View) pair.m29999b();
                obj3 = objM29998a;
            }
            EnumC7360l transition2 = rendering.mo47407a(this.currentScreen) ? EnumC7360l.NONE : rendering.getTransition();
            if (viewM29999b != null) {
                m21553Q2(viewM29999b, transition2);
            }
            ((C12253w) obj3).mo21782a((InterfaceC12267y3.e) rendering, m21550N2());
            this.currentRunner = obj3;
        } else if (rendering instanceof InterfaceC12267y3.a) {
            C7185a.a aVarM29986c = C7185a.f28045a.m29986c(InterfaceC12644d0.a.class, new k());
            InterfaceC12267y3.a aVar = (InterfaceC12267y3.a) rendering;
            int i10 = d.f17991a[aVar.getDesignVersion().ordinal()];
            if (i10 == 1) {
                enumC7188d = EnumC7188d.DefaultSelectCountryAndIdClass;
            } else {
                if (i10 != 2) {
                    throw new C13944l();
                }
                enumC7188d = EnumC7188d.K0000SelectCountryAndIdClass;
            }
            InterfaceC12644d0 interfaceC12644d0Mo21566a = ((InterfaceC12644d0.a) aVarM29986c.m29987a(enumC7188d)).mo21566a(contextM23451I1, ((C0881e) m50977b2()).f4122b);
            Object obj4 = this.currentRunner;
            if (!(obj4 instanceof C12642c0)) {
                obj4 = null;
            }
            Object obj5 = (C12642c0) obj4;
            if (obj5 == null) {
                Pair pair2 = new Pair(new C12642c0(interfaceC12644d0Mo21566a), interfaceC12644d0Mo21566a.getRoot());
                Object objM29998a2 = pair2.m29998a();
                viewM29999b = (View) pair2.m29999b();
                obj5 = objM29998a2;
            }
            EnumC7360l transition3 = rendering.mo47407a(this.currentScreen) ? EnumC7360l.NONE : rendering.getTransition();
            if (viewM29999b != null) {
                m21553Q2(viewM29999b, transition3);
            }
            ((C12642c0) obj5).mo21782a(aVar, m21550N2());
            this.currentRunner = obj5;
        } else if (rendering instanceof InterfaceC12267y3.b) {
            if ((this.currentScreen instanceof InterfaceC12267y3.i) && (this.currentRunner instanceof C6277q)) {
                Object tag = ((C0881e) m50977b2()).f4122b.getTag(C12212n3.f44826l0);
                View view = tag instanceof View ? (View) tag : null;
                if (view != null) {
                    ((C0881e) m50977b2()).f4122b.removeView(view);
                }
            }
            View view2 = this.retainedCameraView;
            if (view2 != null) {
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ((C0881e) m50977b2()).f4122b.setTag(C12212n3.f44826l0, this.retainedCameraView);
                C12906u c12906u = this.retainedCameraRunner;
                if (c12906u != null) {
                    c12906u.mo21782a((InterfaceC12267y3.b) rendering, m21550N2());
                }
                this.currentRunner = this.retainedCameraRunner;
            } else {
                Object obj6 = this.currentRunner;
                if (!(obj6 instanceof C12906u)) {
                    obj6 = null;
                }
                C12906u c12906u2 = (C12906u) obj6;
                if (c12906u2 == null) {
                    Pair<C12906u, View> pairM21556w2 = m21556w2((InterfaceC12267y3.b) rendering);
                    C12906u c12906uM29998a = pairM21556w2.m29998a();
                    viewM29999b = pairM21556w2.m29999b();
                    c12906u2 = c12906uM29998a;
                }
                EnumC7360l transition4 = rendering.mo47407a(this.currentScreen) ? EnumC7360l.NONE : rendering.getTransition();
                if (viewM29999b != null) {
                    m21553Q2(viewM29999b, transition4);
                }
                c12906u2.mo21782a((InterfaceC12267y3.b) rendering, m21550N2());
                this.currentRunner = c12906u2;
            }
        } else if (rendering instanceof InterfaceC12267y3.c) {
            Object obj7 = this.currentRunner;
            if (!(obj7 instanceof C5979e)) {
                obj7 = null;
            }
            Object obj8 = (C5979e) obj7;
            if (obj8 == null) {
                C0880d c0880dM5328c = C0880d.m5328c(LayoutInflater.from(contextM23451I1), ((C0881e) m50977b2()).f4122b, false);
                Intrinsics.checkNotNullExpressionValue(c0880dM5328c, "inflate(...)");
                Pair pair3 = new Pair(new C5979e(c0880dM5328c), c0880dM5328c.getRoot());
                Object objM29998a3 = pair3.m29998a();
                viewM29999b = (View) pair3.m29999b();
                obj8 = objM29998a3;
            }
            EnumC7360l transition5 = rendering.mo47407a(this.currentScreen) ? EnumC7360l.NONE : rendering.getTransition();
            if (viewM29999b != null) {
                m21553Q2(viewM29999b, transition5);
            }
            ((C5979e) obj8).mo21782a((InterfaceC12267y3.c) rendering, m21550N2());
            this.currentRunner = obj8;
        } else if (rendering instanceof InterfaceC12267y3.d) {
            InterfaceC12267y3.d dVar = (InterfaceC12267y3.d) rendering;
            if (dVar.getVideoCaptureEnabled() && this.cameraController != null) {
                InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
                Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
                C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k0), null, null, new j(rendering, contextM23451I1, null), 3, null);
                return;
            }
            m21557y2(dVar, contextM23451I1);
        } else if (rendering instanceof InterfaceC12267y3.i) {
            InterfaceC12267y3.i iVar = (InterfaceC12267y3.i) rendering;
            if (iVar.getKeepCameraAlive()) {
                Object obj9 = this.currentRunner;
                if ((obj9 instanceof C12906u) && (this.currentScreen instanceof InterfaceC12267y3.b)) {
                    Intrinsics.m30302d(obj9, "null cannot be cast to non-null type com.withpersona.sdk2.inquiry.governmentid.cameraScreen.CameraScreenRunner");
                    this.retainedCameraRunner = (C12906u) obj9;
                    Object tag2 = ((C0881e) m50977b2()).f4122b.getTag(C12212n3.f44826l0);
                    viewM29999b = tag2 instanceof View ? (View) tag2 : null;
                    this.retainedCameraView = viewM29999b;
                    if (viewM29999b != null) {
                        viewM29999b.setVisibility(4);
                    }
                    Pair<C6277q, View> pairM21540D2 = m21540D2(iVar);
                    C6277q c6277qM29998a = pairM21540D2.m29998a();
                    View viewM29999b2 = pairM21540D2.m29999b();
                    ((C0881e) m50977b2()).f4122b.addView(viewM29999b2);
                    ((C0881e) m50977b2()).f4122b.setTag(C12212n3.f44826l0, viewM29999b2);
                    c6277qM29998a.mo21782a(iVar, m21550N2());
                    this.currentRunner = c6277qM29998a;
                } else {
                    obj = this.currentRunner;
                    if (!(obj instanceof C6277q)) {
                        obj = null;
                    }
                    c6277q = (C6277q) obj;
                    if (c6277q == null) {
                        Pair<C6277q, View> pairM21540D3 = m21540D2(iVar);
                        C6277q c6277qM29998a2 = pairM21540D3.m29998a();
                        viewM29999b = pairM21540D3.m29999b();
                        c6277q = c6277qM29998a2;
                    }
                    if (rendering.mo47407a(this.currentScreen)) {
                        transition = EnumC7360l.NONE;
                    } else {
                        transition = rendering.getTransition();
                    }
                    if (viewM29999b != null) {
                        m21553Q2(viewM29999b, transition);
                    }
                    c6277q.mo21782a(iVar, m21550N2());
                    this.currentRunner = c6277q;
                }
            } else {
                obj = this.currentRunner;
                if (!(obj instanceof C6277q)) {
                    obj = null;
                }
                c6277q = (C6277q) obj;
                if (c6277q == null) {
                    Pair<C6277q, View> pairM21540D4 = m21540D2(iVar);
                    C6277q c6277qM29998a3 = pairM21540D4.m29998a();
                    viewM29999b = pairM21540D4.m29999b();
                    c6277q = c6277qM29998a3;
                }
                if (rendering.mo47407a(this.currentScreen)) {
                    transition = EnumC7360l.NONE;
                } else {
                    transition = rendering.getTransition();
                }
                if (viewM29999b != null) {
                    m21553Q2(viewM29999b, transition);
                }
                c6277q.mo21782a(iVar, m21550N2());
                this.currentRunner = c6277q;
            }
        } else if (rendering instanceof InterfaceC12267y3.j) {
            Object obj10 = this.currentRunner;
            if (!(obj10 instanceof C5990p)) {
                obj10 = null;
            }
            Object obj11 = (C5990p) obj10;
            if (obj11 == null) {
                C0886j c0886jM5346c = C0886j.m5346c(LayoutInflater.from(contextM23451I1), ((C0881e) m50977b2()).f4122b, false);
                Intrinsics.checkNotNullExpressionValue(c0886jM5346c, "inflate(...)");
                Pair pair4 = new Pair(new C5990p(c0886jM5346c), c0886jM5346c.getRoot());
                Object objM29998a4 = pair4.m29998a();
                viewM29999b = (View) pair4.m29999b();
                obj11 = objM29998a4;
            }
            EnumC7360l transition6 = rendering.mo47407a(this.currentScreen) ? EnumC7360l.NONE : rendering.getTransition();
            if (viewM29999b != null) {
                m21553Q2(viewM29999b, transition6);
            }
            ((C5990p) obj11).mo21782a((InterfaceC12267y3.j) rendering, m21550N2());
            this.currentRunner = obj11;
        } else if (rendering instanceof InterfaceC12267y3.k) {
            InterfaceC12267y3.k kVar = (InterfaceC12267y3.k) rendering;
            if (kVar.getIsFinalizingVideoCapture()) {
                m21543G2(rendering, new Function0() { // from class: ep.f
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C4420m.m21520T2(this.f17894a, rendering, contextM23451I1);
                    }
                });
                return;
            }
            m21541E2(kVar, contextM23451I1);
        } else if (rendering instanceof InterfaceC12267y3.g) {
            InterfaceC12267y3.g gVar = (InterfaceC12267y3.g) rendering;
            if (gVar.getIsFinalizingVideoCapture()) {
                m21543G2(rendering, new Function0() { // from class: ep.g
                    @Override // p638kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C4420m.m21521U2(this.f17941a, rendering, contextM23451I1);
                    }
                });
                return;
            }
            m21558z2(gVar, contextM23451I1);
        } else {
            if (!(rendering instanceof InterfaceC12267y3.h)) {
                throw new C13944l();
            }
            if (this.cameraController != null) {
                InterfaceC0716s interfaceC0716sM23504k1 = m23504k0();
                Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k1, "getViewLifecycleOwner(...)");
                C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k1), null, null, new i(rendering, contextM23451I1, null), 3, null);
                return;
            }
            m21539C2((InterfaceC12267y3.h) rendering, contextM23451I1);
        }
        this.currentScreen = rendering;
    }

    @Override // cr.AbstractC3445c, p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        C4402f1 governmentIdStepStateManager = m21551O2().getGovernmentIdStepStateManager();
        m18299g2(governmentIdStepStateManager.m31741c());
        InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
        Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
        C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k0), null, null, new h(governmentIdStepStateManager, this, null), 3, null);
        InterfaceC12267y3 interfaceC12267y3 = this.pendingRendering;
        if (interfaceC12267y3 != null) {
            mo18300h2(interfaceC12267y3);
        }
        this.pendingRendering = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w2 */
    public final Pair<C12906u, View> m21556w2(InterfaceC12267y3.b initialRendering) {
        EnumC7188d enumC7188d;
        Context context = ((C0881e) m50977b2()).f4122b.getContext();
        C7185a.a aVarM29986c = C7185a.f28045a.m29986c(InterfaceC12908w.a.class, new InterfaceC12908w.a() { // from class: ep.j
            @Override // p569xo.InterfaceC12908w.a
            /* JADX INFO: renamed from: b */
            public final InterfaceC12908w mo21513b(C11029h0 c11029h0, C11056t c11056t, C11430e c11430e, InterfaceC12267y3.b bVar, Context context2, ViewGroup viewGroup) {
                return C4420m.m21538x2(c11029h0, c11056t, c11430e, bVar, context2, viewGroup);
            }
        });
        int i10 = d.f17991a[initialRendering.getDesignVersion().ordinal()];
        if (i10 == 1) {
            enumC7188d = EnumC7188d.DefaultGovIdCapture;
        } else {
            if (i10 != 2) {
                throw new C13944l();
            }
            enumC7188d = EnumC7188d.K0000GovIdCapture;
        }
        InterfaceC12908w.a aVar = (InterfaceC12908w.a) aVarM29986c.m29987a(enumC7188d);
        C11029h0 c11029h0 = m21547K2().get();
        Intrinsics.checkNotNullExpressionValue(c11029h0, "get(...)");
        C11056t c11056tM21545I2 = m21545I2();
        C11430e c11430eM21546J2 = m21546J2();
        Intrinsics.checkNotNull(context);
        InterfaceC12908w interfaceC12908wMo21513b = aVar.mo21513b(c11029h0, c11056tM21545I2, c11430eM21546J2, initialRendering, context, ((C0881e) m50977b2()).f4122b);
        this.cameraController = interfaceC12908wMo21513b.getCameraController();
        InterfaceC11031i cameraController = interfaceC12908wMo21513b.getCameraController();
        C11029h0 c11029h1 = m21547K2().get();
        Intrinsics.checkNotNullExpressionValue(c11029h1, "get(...)");
        return new Pair<>(new C12906u(context, interfaceC12908wMo21513b, cameraController, c11029h1, m21549M2()), interfaceC12908wMo21513b.getRoot());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y2 */
    public final void m21557y2(InterfaceC12267y3.d rendering, Context context) {
        Object obj = this.currentRunner;
        View view = null;
        if (!(obj instanceof C5984j)) {
            obj = null;
        }
        Object obj2 = (C5984j) obj;
        if (obj2 == null) {
            C0877a c0877aM5318c = C0877a.m5318c(LayoutInflater.from(context), ((C0881e) m50977b2()).f4122b, false);
            Intrinsics.checkNotNullExpressionValue(c0877aM5318c, "inflate(...)");
            Pair pair = new Pair(new C5984j(c0877aM5318c), c0877aM5318c.getRoot());
            Object objM29998a = pair.m29998a();
            view = (View) pair.m29999b();
            obj2 = objM29998a;
        }
        EnumC7360l transition = rendering.mo47407a(this.currentScreen) ? EnumC7360l.NONE : rendering.getTransition();
        if (view != null) {
            m21553Q2(view, transition);
        }
        ((C5984j) obj2).mo21782a(rendering, m21550N2());
        this.currentRunner = obj2;
    }

    /* JADX INFO: renamed from: z2 */
    public final void m21558z2(InterfaceC12267y3.g rendering, Context context) {
        Object obj = this.currentRunner;
        View view = null;
        if (!(obj instanceof C4385a)) {
            obj = null;
        }
        Object objM29998a = (C4385a) obj;
        if (objM29998a == null) {
            FrameLayout frameLayout = new FrameLayout(context);
            C9786v c9786v = C9786v.f36872a;
            UiComponentScreen uiScreen = rendering.getUiScreen();
            Function2<? super C1390b, ? super Map<String, ComponentView>, Unit> function2 = new Function2() { // from class: ep.k
                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C4420m.m21518A2((C1390b) obj2, (Map) obj3);
                }
            };
            InterfaceC10125n interfaceC10125n = new InterfaceC10125n() { // from class: ep.l
                @Override // p369pu.InterfaceC10125n
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return C4420m.m21519B2((C1390b) obj2, (InterfaceC12267y3.g) obj3, (Map) obj4);
                }
            };
            C1390b c1390bM7609c = C1390b.m7609c(LayoutInflater.from(frameLayout.getContext()), frameLayout, false);
            Intrinsics.checkNotNullExpressionValue(c1390bM7609c, "inflate(...)");
            frameLayout.removeAllViews();
            frameLayout.addView(c1390bM7609c.getRoot());
            Pair pair = new Pair(new C4385a(new e(uiScreen, c1390bM7609c, interfaceC10125n, c9786v.m39174l(c1390bM7609c, uiScreen, function2, true))), frameLayout);
            objM29998a = pair.m29998a();
            view = (View) pair.m29999b();
        }
        EnumC7360l transition = rendering.mo47407a(this.currentScreen) ? EnumC7360l.NONE : rendering.getTransition();
        if (view != null) {
            m21553Q2(view, transition);
        }
        ((C4385a) objM29998a).mo21376b(rendering, m21548L2());
        this.currentRunner = objM29998a;
    }
}
