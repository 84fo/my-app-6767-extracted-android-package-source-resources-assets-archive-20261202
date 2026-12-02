package com.withpersona.sdk2.inquiry.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0718t;
import androidx.p637lifecycle.C0729y0;
import androidx.p637lifecycle.InterfaceC0683c1;
import androidx.p637lifecycle.InterfaceC0698j;
import androidx.p637lifecycle.InterfaceC0716s;
import aq.C0895c0;
import aq.C0896d;
import aq.C0906i;
import aq.C0915q;
import aq.C0921w;
import ar.C0926b;
import ar.C0928d;
import ar.InterfaceC0925a;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.FallbackMode;
import com.withpersona.sdk2.inquiry.InquiryField;
import com.withpersona.sdk2.inquiry.LocalStaticInquiryTemplate;
import com.withpersona.sdk2.inquiry.StaticInquiryTemplate;
import com.withpersona.sdk2.inquiry.StyleVariant;
import com.withpersona.sdk2.inquiry.internal.C3250i;
import com.withpersona.sdk2.inquiry.internal.fallbackmode.C3238a;
import com.withpersona.sdk2.inquiry.internal.fallbackmode.InterfaceC3240c;
import com.withpersona.sdk2.inquiry.internal.network.C3267f;
import com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsModule;
import com.withpersona.sdk2.inquiry.tracking.model.InquiryEndReason;
import er.C4466a;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import java.util.Map;
import kp.InterfaceC7327a;
import kp.InterfaceC7328b;
import kp.InterfaceC7330d;
import kp.ScreenState;
import np.C8928a;
import np.C8941g0;
import np.C8944i;
import np.C8954n;
import np.C8968v;
import np.C8972z;
import np.InterfaceC8964s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p083dr.C3891f;
import p083dr.InterfaceC3886a;
import p083dr.InterfaceC3890e;
import p084ds.EnumC3899d;
import p087dv.C3924j;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3920h;
import p087dv.InterfaceC3922i;
import p095e5.InterfaceC4072i;
import p113eq.C4451d;
import p113eq.C4455h;
import p121f4.AbstractC4908k0;
import p121f4.AbstractC4926t0;
import p121f4.ActivityC4929v;
import p121f4.C4886b0;
import p121f4.C4936y0;
import p121f4.ComponentCallbacksC4919q;
import p140fu.C5447c;
import p226jq.C6911h;
import p263l4.CreationExtras;
import p278lo.C7647c;
import p319o.C9065d;
import p344op.C9755e;
import p367pp.C10100f;
import p395qp.C10351c;
import p427rp.C10789c;
import p571xq.C12921c0;
import p571xq.C12934j;
import p601yp.C13354d;
import p601yp.InterfaceC13351a;
import p602yq.InterfaceC13365d;
import p630zp.C13890e;
import p632zr.InterfaceC13915a;
import p634zt.C13941i;
import p634zt.C13944l;
import p634zt.C13947o;
import p634zt.EnumC13943k;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.C7318x;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.i */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0010J\u0019\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u0018J+\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020!2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0005J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0005J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\u0005J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u0015H\u0016¢\u0006\u0004\b.\u0010\u0018J\u0011\u00100\u001a\u0004\u0018\u00010/H\u0000¢\u0006\u0004\b0\u00101J\u0011\u00102\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\b2\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b6\u00107J\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J\u0015\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020?8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010A\u001a\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0014\u0010U\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\f¨\u0006V"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/i;", "Lf4/q;", "Lkp/b;", "Lyq/d;", "<init>", "()V", BuildConfig.FLAVOR, "resetState", BuildConfig.FLAVOR, "h2", "(Z)V", "r2", "()Z", "Landroid/content/Context;", "context", "i2", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "redirectUri", "p2", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "resultBundle", "q2", "(Landroid/os/Bundle;)V", "g2", "C0", "savedInstanceState", "F0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "J0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "e1", "(Landroid/view/View;Landroid/os/Bundle;)V", "c1", "a1", "V0", "d1", "K0", "N0", "outState", "b1", "Lkp/a;", "k2", "()Lkp/a;", "v", "()Landroid/content/Context;", "Lcom/withpersona/sdk2/inquiry/internal/l$a;", "cancelOutput", "n2", "(Lcom/withpersona/sdk2/inquiry/internal/l$a;)V", "Lyp/a$a;", "m2", "()Lyp/a$a;", "Lcom/withpersona/sdk2/inquiry/internal/l;", "output", "o2", "(Lcom/withpersona/sdk2/inquiry/internal/l;)V", "Lcom/withpersona/sdk2/inquiry/internal/h;", "f0", "Lzt/h;", "j2", "()Lcom/withpersona/sdk2/inquiry/internal/h;", "args", "Lnp/z;", "g0", "l2", "()Lnp/z;", "viewModel", "Lpp/f;", "h0", "Lpp/f;", "binding", "i0", "Landroid/content/Context;", "themedContext", BuildConfig.FLAVOR, "getTheme", "()Ljava/lang/Integer;", "theme", "isInline", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3250i extends ComponentCallbacksC4919q implements InterfaceC7328b, InterfaceC13365d {

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h args = C13941i.m52686a(new Function0() { // from class: np.w
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C3250i.m17052f2(this.f34226a);
        }
    });

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewModel;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata */
    public C10100f binding;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    @Nullable
    public Context themedContext;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.i$a */
    @Metadata(m29991d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0004\u0010\u0012R\u001a\u0010\u0018\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, m29992d2 = {"com/withpersona/sdk2/inquiry/internal/i$a", "Ldr/e;", "Ldv/h;", "Ldr/a;", "a", "Ldv/h;", "c", "()Ldv/h;", "controllerRequestFlow", "Ldv/c0;", "Lkp/e;", "b", "Ldv/c0;", "()Ldv/c0;", "screenStateFlow", "Ldv/b0;", "Lkp/d;", "Ldv/b0;", "()Ldv/b0;", "eventFlow", BuildConfig.FLAVOR, "d", "Z", "()Z", "isNavBarEnabled", "e", "handleBackPress", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class a implements InterfaceC3890e {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final InterfaceC3920h<InterfaceC3886a> controllerRequestFlow;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final InterfaceC3911c0<ScreenState> screenStateFlow;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC3909b0<InterfaceC7330d> eventFlow;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean isNavBarEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean handleBackPress;

        public a(C3250i c3250i) {
            this.controllerRequestFlow = c3250i.m17054l2().m36740g();
            this.screenStateFlow = c3250i.m17054l2().m36757x();
            this.eventFlow = c3250i.m17054l2().m36745l();
            this.isNavBarEnabled = c3250i.m17053j2().m17020H();
            this.handleBackPress = c3250i.m17053j2().m17032l();
        }

        @Override // p083dr.InterfaceC3890e
        /* JADX INFO: renamed from: a */
        public InterfaceC3909b0<InterfaceC7330d> mo17066a() {
            return this.eventFlow;
        }

        @Override // p083dr.InterfaceC3890e
        /* JADX INFO: renamed from: b */
        public InterfaceC3911c0<ScreenState> mo17067b() {
            return this.screenStateFlow;
        }

        @Override // p083dr.InterfaceC3890e
        /* JADX INFO: renamed from: c */
        public InterfaceC3920h<InterfaceC3886a> mo17068c() {
            return this.controllerRequestFlow;
        }

        @Override // p083dr.InterfaceC3890e
        /* JADX INFO: renamed from: d, reason: from getter */
        public boolean getIsNavBarEnabled() {
            return this.isNavBarEnabled;
        }

        @Override // p083dr.InterfaceC3890e
        /* JADX INFO: renamed from: e, reason: from getter */
        public boolean getHandleBackPress() {
            return this.handleBackPress;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.i$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.internal.InquiryFragment$onViewCreated$1", m26366f = "InquiryFragment.kt", m26367l = {152}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f13721t;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.i$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C3250i f13723a;

            public a(C3250i c3250i) {
                this.f13723a = c3250i;
            }

            /* JADX INFO: renamed from: b */
            public final Object m17071b(boolean z10, InterfaceC4681b<? super Unit> interfaceC4681b) {
                this.f13723a.m17057h2(true);
                return Unit.f28062a;
            }

            @Override // p087dv.InterfaceC3922i
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC4681b interfaceC4681b) {
                return m17071b(((Boolean) obj).booleanValue(), interfaceC4681b);
            }
        }

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C3250i.this.new b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f13721t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3920h interfaceC3920hM20013n = C3924j.m20013n(C3250i.this.m17054l2().m36746m(), 1);
                a aVar = new a(C3250i.this);
                this.f13721t = 1;
                if (interfaceC3920hM20013n.collect(aVar, this) == objM24843e) {
                    return objM24843e;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.i$c */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Lf4/q;", "b", "()Lf4/q;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class c extends AbstractC7267m implements Function0<ComponentCallbacksC4919q> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f13724i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ComponentCallbacksC4919q componentCallbacksC4919q) {
            super(0);
            this.f13724i = componentCallbacksC4919q;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ComponentCallbacksC4919q invoke() {
            return this.f13724i;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.i$d */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/c1;", "b", "()Landroidx/lifecycle/c1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class d extends AbstractC7267m implements Function0<InterfaceC0683c1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f13725i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.f13725i = function0;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0683c1 invoke() {
            return (InterfaceC0683c1) this.f13725i.invoke();
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.i$e */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/b1;", "b", "()Landroidx/lifecycle/b1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class e extends AbstractC7267m implements Function0<C0680b1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC13940h f13726i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f13726i = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0680b1 invoke() {
            return C4936y0.m23688c(this.f13726i).mo3632w();
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.i$f */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Ll4/a;", "b", "()Ll4/a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class f extends AbstractC7267m implements Function0<CreationExtras> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f13727i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC13940h f13728j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f13727i = function0;
            this.f13728j = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.f13727i;
            if (function0 != null && (creationExtras = (CreationExtras) function0.invoke()) != null) {
                return creationExtras;
            }
            InterfaceC0683c1 interfaceC0683c1M23688c = C4936y0.m23688c(this.f13728j);
            InterfaceC0698j interfaceC0698j = interfaceC0683c1M23688c instanceof InterfaceC0698j ? (InterfaceC0698j) interfaceC0683c1M23688c : null;
            return interfaceC0698j != null ? interfaceC0698j.mo3662Y() : CreationExtras.b.f28558c;
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.i$g */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/a1$c;", "b", "()Landroidx/lifecycle/a1$c;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class g extends AbstractC7267m implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentCallbacksC4919q f13729i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC13940h f13730j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ComponentCallbacksC4919q componentCallbacksC4919q, InterfaceC13940h interfaceC13940h) {
            super(0);
            this.f13729i = componentCallbacksC4919q;
            this.f13730j = interfaceC13940h;
        }

        @Override // p638kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            C0677a1.c cVarMo3661W;
            InterfaceC0683c1 interfaceC0683c1M23688c = C4936y0.m23688c(this.f13730j);
            InterfaceC0698j interfaceC0698j = interfaceC0683c1M23688c instanceof InterfaceC0698j ? (InterfaceC0698j) interfaceC0683c1M23688c : null;
            return (interfaceC0698j == null || (cVarMo3661W = interfaceC0698j.mo3661W()) == null) ? this.f13729i.mo3661W() : cVarMo3661W;
        }
    }

    public C3250i() {
        InterfaceC13940h interfaceC13940hM52687b = C13941i.m52687b(EnumC13943k.NONE, new d(new c(this)));
        this.viewModel = C4936y0.m23687b(this, C7252d0.m30323b(C8972z.class), new e(interfaceC13940hM52687b), new f(null, interfaceC13940hM52687b), new g(this, interfaceC13940hM52687b));
    }

    /* JADX INFO: renamed from: f2 */
    public static final C3249h m17052f2(C3250i c3250i) {
        return new C3249h(c3250i.m23527t());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j2 */
    public final C3249h m17053j2() {
        return (C3249h) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l2 */
    public final C8972z m17054l2() {
        return (C8972z) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: r2 */
    private final boolean m17055r2() {
        String strM17043w = m17053j2().m17043w();
        if (strM17043w == null || !StringsKt.m30480Z(strM17043w, '\n', false, 2, null)) {
            return true;
        }
        Bundle bundle = new Bundle();
        bundle.putString("PERSONA_ACTIVITY_RESULT", "INQUIRY_ERROR");
        bundle.putString("ERROR_DEBUG_MESSAGE_KEY", "Invalid session token.");
        bundle.putParcelable("ERROR_CODE_KEY", EnumC3899d.SessionTokenError);
        m17064q2(bundle);
        m23455L().m23312a1();
        return false;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: C0 */
    public void mo6963C0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo6963C0(context);
        if (isInline()) {
            context = new C9065d(context, getTheme().intValue());
        }
        this.themedContext = context;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: F0 */
    public void mo6933F0(@Nullable Bundle savedInstanceState) {
        Context contextM23451I1 = m23451I1();
        Intrinsics.checkNotNullExpressionValue(contextM23451I1, "requireContext(...)");
        Context context = this.themedContext;
        if (context == null) {
            context = contextM23451I1;
        }
        m17058i2(context);
        super.mo6933F0(savedInstanceState);
        C10351c.m41355a(contextM23451I1);
        if (m17053j2().m17025e() || m17053j2().m17022b()) {
            C10351c.m41358d(contextM23451I1, m17054l2().getSdkFilesManager().m21646b());
        }
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @NotNull
    /* JADX INFO: renamed from: J0 */
    public View mo6840J0(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.mo6840J0(inflater, container, savedInstanceState);
        C10100f c10100fM40292c = C10100f.m40292c(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(c10100fM40292c, "inflate(...)");
        this.binding = c10100fM40292c;
        if (c10100fM40292c == null) {
            Intrinsics.m30319u("binding");
            c10100fM40292c = null;
        }
        CoordinatorLayout root = c10100fM40292c.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: K0 */
    public void mo7015K0() {
        Context contextM23451I1 = m23451I1();
        Intrinsics.checkNotNullExpressionValue(contextM23451I1, "requireContext(...)");
        C10351c.m41359e(contextM23451I1);
        InterfaceC7327a interfaceC7327aM17059k2 = m17059k2();
        if (interfaceC7327aM17059k2 != null) {
            interfaceC7327aM17059k2.m30743a();
        }
        super.mo7015K0();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: N0 */
    public void mo6967N0() {
        super.mo6967N0();
        this.themedContext = null;
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: V0 */
    public void mo6968V0() {
        super.mo6968V0();
        m17054l2().m36731C();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: a1 */
    public void mo6969a1() {
        super.mo6969a1();
        m17054l2().m36734F();
        m17054l2().m36732D();
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: b1 */
    public void mo12997b1(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.mo12997b1(outState);
        InterfaceC13915a.INSTANCE.m52627a().mo52626e(outState);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: c1 */
    public void mo6835c1() {
        super.mo6835c1();
        Context contextM23451I1 = m23451I1();
        Intrinsics.checkNotNullExpressionValue(contextM23451I1, "requireContext(...)");
        C7647c.m31642d(contextM23451I1);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: d1 */
    public void mo6836d1() {
        super.mo6836d1();
        Context contextM23451I1 = m23451I1();
        Intrinsics.checkNotNullExpressionValue(contextM23451I1, "requireContext(...)");
        C7647c.m31644f(contextM23451I1);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    /* JADX INFO: renamed from: e1 */
    public void mo6936e1(@NotNull View view, @Nullable Bundle savedInstanceState) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo6936e1(view, savedInstanceState);
        try {
            if (m17055r2()) {
                InterfaceC13915a.INSTANCE.m52627a().mo52623b(savedInstanceState);
                m17054l2().m36730B(this);
                m17054l2().m36747n().mo3601o(m17053j2().m17033m());
                m17054l2().m36729A().mo3601o(m17053j2().m17043w());
                InterfaceC0716s interfaceC0716sM23504k0 = m23504k0();
                Intrinsics.checkNotNullExpressionValue(interfaceC0716sM23504k0, "getViewLifecycleOwner(...)");
                C0997k.m5804d(C0718t.m3722a(interfaceC0716sM23504k0), null, null, new b(null), 3, null);
                m17057h2(false);
                InterfaceC7327a interfaceC7327aM17059k2 = m17059k2();
                if (interfaceC7327aM17059k2 != null) {
                    interfaceC7327aM17059k2.m30744b(this);
                }
            }
        } catch (Exception e10) {
            if (!m17053j2().m17022b()) {
                throw e10;
            }
            if (m17053j2().m17025e()) {
                Context contextM23451I1 = m23451I1();
                Intrinsics.checkNotNullExpressionValue(contextM23451I1, "requireContext(...)");
                C10351c.m41357c(contextM23451I1).m41351c(e10);
            }
            Bundle bundle = new Bundle();
            bundle.putString("PERSONA_ACTIVITY_RESULT", "INQUIRY_ERROR");
            bundle.putString("ERROR_DEBUG_MESSAGE_KEY", "A fatal exception occurred.");
            bundle.putParcelable("ERROR_CODE_KEY", EnumC3899d.ExceptionError);
            m17064q2(bundle);
        }
    }

    /* JADX INFO: renamed from: g2 */
    public final void m17056g2() {
        InterfaceC8964s interfaceC8964sM36739f = m17054l2().getComponent();
        if (interfaceC8964sM36739f == null) {
            return;
        }
        interfaceC8964sM36739f.mo16886j().m17492b();
        interfaceC8964sM36739f.mo16883g().m40302f();
        m17054l2().getSdkFilesManager().m21645a();
    }

    @Override // p602yq.InterfaceC13365d
    @NotNull
    public Integer getTheme() {
        int iIntValue;
        if (isInline()) {
            Integer numM17015C = m17053j2().m17015C();
            iIntValue = (numM17015C == null || numM17015C.intValue() == 0) ? C6911h.f27287c : numM17015C.intValue();
        } else {
            iIntValue = 0;
        }
        return Integer.valueOf(iIntValue);
    }

    /* JADX INFO: renamed from: h2 */
    public final void m17057h2(boolean resetState) {
        InterfaceC3254m templateProps;
        Context context = this.themedContext;
        if (context == null) {
            return;
        }
        String strMo3592f = m17054l2().m36747n().mo3592f();
        String strM17035o = m17053j2().m17035o();
        String strM17039s = m17053j2().m17039s();
        String strMo3592f2 = m17054l2().m36729A().mo3592f();
        if (strMo3592f != null) {
            templateProps = new InterfaceC3254m.InquiryProps(strMo3592f, strMo3592f2, m17053j2().m17027g(), m17053j2().m17026f(), m17053j2().m17015C(), false, m17053j2().m17044x(), m17053j2().m17030j(), 32, null);
        } else if (strM17035o != null) {
            templateProps = new InterfaceC3254m.OneTimeCodeProps(strM17035o, m17053j2().m17026f(), m17053j2().m17015C(), false, m17053j2().m17044x(), m17053j2().m17030j(), 8, null);
        } else if (strM17039s != null) {
            templateProps = new InterfaceC3254m.RelaySessionProps(strM17039s, m17053j2().m17026f(), m17053j2().m17015C(), false, null, null, 56, null);
        } else {
            String strM17013A = m17053j2().m17013A();
            String strM17014B = m17053j2().m17014B();
            String strM17021a = m17053j2().m17021a();
            String strM17038r = m17053j2().m17038r();
            C8968v c8968vM17031k = m17053j2().m17031k();
            Map<String, InquiryField> mapM36720a = c8968vM17031k != null ? c8968vM17031k.m36720a() : null;
            templateProps = new InterfaceC3254m.TemplateProps(strM17013A, strM17014B, strM17021a, strM17038r, m17053j2().m17027g(), mapM36720a, m17053j2().m17016D(), m17053j2().m17045y(), m17053j2().m17026f(), m17053j2().m17015C(), false, m17053j2().m17037q(), m17053j2().m17044x(), m17053j2().m17030j(), Barcode.FORMAT_UPC_E, null);
        }
        if (resetState) {
            m17058i2(context);
            AbstractC4908k0 abstractC4908k0M23530u = m23530u();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23530u, "getChildFragmentManager(...)");
            AbstractC4926t0 abstractC4926t0M23348r = abstractC4908k0M23530u.m23348r();
            abstractC4926t0M23348r.m23605n(C8941g0.f34101d, C13354d.INSTANCE.m50940a(m17053j2().m17033m(), m17053j2().m17043w(), templateProps));
            abstractC4926t0M23348r.mo23079g();
            return;
        }
        if (m23530u().m23337m0(C8941g0.f34101d) == null) {
            AbstractC4908k0 abstractC4908k0M23530u2 = m23530u();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23530u2, "getChildFragmentManager(...)");
            AbstractC4926t0 abstractC4926t0M23348r2 = abstractC4908k0M23530u2.m23348r();
            abstractC4926t0M23348r2.m23605n(C8941g0.f34101d, C13354d.INSTANCE.m50940a(m17053j2().m17033m(), m17053j2().m17043w(), templateProps));
            abstractC4926t0M23348r2.mo23079g();
        }
    }

    /* JADX INFO: renamed from: i2 */
    public final void m17058i2(Context context) {
        C3238a c3238a;
        if (m17054l2().getComponent() != null) {
            return;
        }
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        boolean zM30637T = C7318x.m30637T(packageName, "com.withpersona", false, 2, null);
        String strM17042v = zM30637T ? m17053j2().m17042v() : "https://withpersona.com";
        String strM17019G = zM30637T ? m17053j2().m17019G() : "https://webrtc-consumer.withpersona.com";
        String strM17029i = zM30637T ? m17053j2().m17029i() : "https://inquiry-fallback.withpersona.com";
        String strM17017E = zM30637T ? m17053j2().m17017E() : "https://tg.withpersona.com";
        InterfaceC0925a interfaceC0925aM36742i = m17053j2().m17041u() ? m17054l2().getDataCollector() : new C0928d();
        FallbackMode fallbackModeM17028h = (m17054l2().m36746m().getValue().booleanValue() || m17053j2().m17045y() != null) ? FallbackMode.ALWAYS : m17053j2().m17028h();
        if (fallbackModeM17028h == FallbackMode.ALWAYS) {
            c3238a = new C3238a(InterfaceC3240c.a.f13642a);
        } else {
            StaticInquiryTemplate staticInquiryTemplateM17045y = m17053j2().m17045y();
            LocalStaticInquiryTemplate localStaticInquiryTemplate = staticInquiryTemplateM17045y instanceof LocalStaticInquiryTemplate ? (LocalStaticInquiryTemplate) staticInquiryTemplateM17045y : null;
            c3238a = localStaticInquiryTemplate != null ? new C3238a(new InterfaceC3240c.b(localStaticInquiryTemplate.getResourceId())) : new C3238a(InterfaceC3240c.a.f13642a);
        }
        a aVar = new a(this);
        C3236e.a aVarM16845a = C3236e.m16845a();
        ActivityC4929v activityC4929vM23448H1 = m23448H1();
        Intrinsics.checkNotNullExpressionValue(activityC4929vM23448H1, "requireActivity(...)");
        C3236e.a aVarM16848c = aVarM16845a.m16855j(new C8954n(activityC4929vM23448H1, m17053j2().m17034n(), C0729y0.m3756a(m17054l2()))).m16850e(new C0906i(m17054l2().m36753t(), m17054l2().m36744k(), m17054l2().m36759z())).m16851f(new C0915q(m17054l2().m36743j())).m16860o(new C0921w(m17054l2().m36754u())).m16859n(new C4455h(m17054l2().m36752s())).m16857l(new C13890e(m17054l2().m36749p())).m16848c(new C0896d(m17054l2().m36741h()));
        boolean zM17018F = m17053j2().m17018F();
        String strM17027g = m17053j2().m17027g();
        String strM17034n = m17053j2().m17034n();
        StyleVariant styleVariantM17046z = m17053j2().m17046z();
        InterfaceC8964s interfaceC8964sM16847b = aVarM16848c.m16858m(new NetworkCoreModule(zM17018F, strM17027g, strM17034n, styleVariantM17046z != null ? styleVariantM17046z.getValue() : null, m17053j2().m17036p())).m16849d(new C0926b(interfaceC0925aM36742i)).m16856k(new C3267f(strM17042v, strM17019G, strM17029i, m17053j2().m17036p())).m16846a(c3238a).m16852g(new C3891f(aVar)).m16862q(new C12921c0(m17053j2().m17023c(), m17053j2().m17024d())).m16861p(new C0895c0(m17054l2().m36755v())).m16853h(new C10789c(fallbackModeM17028h, m17053j2().m17026f(), m17054l2().getSavedStateHandle())).m16854i(new C4466a(m17054l2().getSdkFilesManager())).m16863r(new TrackingEventsModule(strM17017E)).m16847b();
        m17054l2().m36736H(interfaceC8964sM16847b);
        InterfaceC13915a.INSTANCE.m52628b(interfaceC8964sM16847b.mo16884h());
        C4451d.f18075a.m21589a(interfaceC8964sM16847b.mo16878b());
    }

    @Override // p602yq.InterfaceC13365d
    public boolean isInline() {
        return m23448H1().getClass() != InquiryActivity.class;
    }

    @Nullable
    /* JADX INFO: renamed from: k2 */
    public final InterfaceC7327a m17059k2() {
        InterfaceC4072i interfaceC4072iM23452J = m23452J();
        InterfaceC4072i interfaceC4072iM23516p = m23516p();
        if (interfaceC4072iM23452J instanceof InterfaceC7327a) {
            return (InterfaceC7327a) interfaceC4072iM23452J;
        }
        if (interfaceC4072iM23516p instanceof InterfaceC7327a) {
            return (InterfaceC7327a) interfaceC4072iM23516p;
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: m2 */
    public final InterfaceC13351a.a m17060m2() {
        InterfaceC8964s interfaceC8964sM36739f = m17054l2().getComponent();
        if (interfaceC8964sM36739f != null) {
            return interfaceC8964sM36739f.mo16882f();
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* JADX INFO: renamed from: n2 */
    public final void m17061n2(@NotNull InterfaceC3253l.Cancel cancelOutput) {
        InterfaceC8964s interfaceC8964sM36739f;
        C8944i c8944iMo16880d;
        TrackingEventsLogger trackingEventsLoggerMo16878b;
        Intrinsics.checkNotNullParameter(cancelOutput, "cancelOutput");
        long jCurrentTimeMillis = System.currentTimeMillis() - m17054l2().getInquiryStartTimeMs();
        InterfaceC8964s interfaceC8964sM36739f2 = m17054l2().getComponent();
        if (interfaceC8964sM36739f2 != null && (trackingEventsLoggerMo16878b = interfaceC8964sM36739f2.mo16878b()) != null) {
            TrackingEventsLogger.logInquiryEndEvent$default(trackingEventsLoggerMo16878b, InquiryEndReason.Cancel, jCurrentTimeMillis, null, false, 12, null);
        }
        if (!cancelOutput.getSkipBackendCall()) {
            String sessionToken = cancelOutput.getSessionToken();
            if (sessionToken != null && (interfaceC8964sM36739f = m17054l2().getComponent()) != null && (c8944iMo16880d = interfaceC8964sM36739f.mo16880d()) != null) {
                c8944iMo16880d.m36649i(sessionToken);
            }
            m17063p2(cancelOutput.getRedirectUri());
        }
        Bundle bundle = new Bundle();
        bundle.putString("PERSONA_ACTIVITY_RESULT", "INQUIRY_CANCELED");
        if (C12934j.m49519f(cancelOutput.getInquiryId())) {
            bundle.putString("INQUIRY_ID_KEY", cancelOutput.getInquiryId());
            String sessionToken2 = cancelOutput.getSessionToken();
            bundle.putString("SESSION_TOKEN_KEY", sessionToken2 != null ? C3249h.INSTANCE.m17047a(sessionToken2) : null);
        }
        m17064q2(bundle);
    }

    /* JADX INFO: renamed from: o2 */
    public final void m17062o2(@NotNull InterfaceC3253l output) {
        Intrinsics.checkNotNullParameter(output, "output");
        InterfaceC8964s interfaceC8964sM36739f = m17054l2().getComponent();
        if (interfaceC8964sM36739f == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - m17054l2().getInquiryStartTimeMs();
        boolean z10 = output instanceof InterfaceC3253l.Complete;
        if (z10 || (output instanceof InterfaceC3253l.ReinitializeWithFallbackMode)) {
            TrackingEventsLogger.logInquiryEndEvent$default(interfaceC8964sM36739f.mo16878b(), z10 ? InquiryEndReason.Complete : InquiryEndReason.Fallback, jCurrentTimeMillis, null, false, 12, null);
        } else if (output instanceof InterfaceC3253l.Error) {
            TrackingEventsLogger.logInquiryEndEvent$default(interfaceC8964sM36739f.mo16878b(), InquiryEndReason.Error, jCurrentTimeMillis, ((InterfaceC3253l.Error) output).getDebugMessage(), false, 8, null);
        } else if (!(output instanceof InterfaceC3253l.Cancel)) {
            throw new C13944l();
        }
        String sessionToken = output.getSessionToken();
        if (sessionToken != null) {
            interfaceC8964sM36739f.mo16880d().m36648h(sessionToken);
        }
        if (output instanceof InterfaceC3253l.Complete) {
            InterfaceC3253l.Complete complete = (InterfaceC3253l.Complete) output;
            m17063p2(complete.getRedirectUri());
            Bundle bundle = new Bundle();
            bundle.putString("PERSONA_ACTIVITY_RESULT", "INQUIRY_COMPLETE");
            bundle.putString("INQUIRY_ID_KEY", complete.getInquiryId());
            bundle.putString("INQUIRY_STATUS_KEY", complete.getInquiryStatus());
            bundle.putParcelable("FIELDS_MAP_KEY", new C8968v(complete.m17241a()));
            bundle.putParcelable("COLLECTED_DATA", C8928a.m36610d(m17054l2().getDataCollector().m5433a()));
            String sessionToken2 = complete.getSessionToken();
            bundle.putString("SESSION_TOKEN_KEY", sessionToken2 != null ? C3249h.INSTANCE.m17047a(sessionToken2) : null);
            m17064q2(bundle);
            return;
        }
        if (output instanceof InterfaceC3253l.ReinitializeWithFallbackMode) {
            InterfaceC3253l.ReinitializeWithFallbackMode reinitializeWithFallbackMode = (InterfaceC3253l.ReinitializeWithFallbackMode) output;
            m17054l2().m36747n().mo3601o(reinitializeWithFallbackMode.getInquiryId());
            m17054l2().m36729A().mo3601o(reinitializeWithFallbackMode.getSessionToken());
            m17054l2().m36737I(true);
            return;
        }
        if (output instanceof InterfaceC3253l.Cancel) {
            InterfaceC3253l.Cancel cancel = (InterfaceC3253l.Cancel) output;
            if (cancel.getForce()) {
                m17061n2(cancel);
                return;
            }
            C9755e.Companion aVar = C9755e.INSTANCE;
            AbstractC4908k0 abstractC4908k0M23530u = m23530u();
            Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23530u, "getChildFragmentManager(...)");
            aVar.m39092a(abstractC4908k0M23530u, getTheme().intValue(), cancel);
            return;
        }
        if (!(output instanceof InterfaceC3253l.Error)) {
            throw new C13944l();
        }
        InterfaceC3253l.Error error = (InterfaceC3253l.Error) output;
        String sessionToken3 = error.getSessionToken();
        if (sessionToken3 != null) {
            interfaceC8964sM36739f.mo16880d().m36646e(sessionToken3, error.getCause());
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("PERSONA_ACTIVITY_RESULT", "INQUIRY_ERROR");
        bundle2.putString("ERROR_DEBUG_MESSAGE_KEY", error.getDebugMessage());
        bundle2.putParcelable("ERROR_CODE_KEY", error.getErrorCode());
        m17064q2(bundle2);
    }

    /* JADX INFO: renamed from: p2 */
    public final void m17063p2(String redirectUri) {
        if (redirectUri != null) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(redirectUri));
                Context contextMo17065v = mo17065v();
                if (contextMo17065v != null) {
                    contextMo17065v.startActivity(intent);
                    Unit unit = Unit.f28062a;
                }
            } catch (Exception unused) {
                Unit unit2 = Unit.f28062a;
            }
        }
    }

    /* JADX INFO: renamed from: q2 */
    public final void m17064q2(Bundle resultBundle) {
        m17056g2();
        C4886b0.m23107a(this, m17053j2().m17040t(), resultBundle);
    }

    @Override // p121f4.ComponentCallbacksC4919q
    @Nullable
    /* JADX INFO: renamed from: v */
    public Context mo17065v() {
        Context context = this.themedContext;
        return context == null ? super.mo17065v() : context;
    }
}
