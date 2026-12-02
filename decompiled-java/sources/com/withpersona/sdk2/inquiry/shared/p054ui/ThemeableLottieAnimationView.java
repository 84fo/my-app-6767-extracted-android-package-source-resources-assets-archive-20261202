package com.withpersona.sdk2.inquiry.shared.p054ui;

import android.content.Context;
import android.util.AttributeSet;
import com.airbnb.lottie.LottieAnimationView;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.shared.p054ui.ThemeableLottieAnimationView;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.io.InputStream;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import kr.C7371w;
import kr.C7372x;
import lu.C7713c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.AbstractC1015n2;
import p019av.C0950a2;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1021p0;
import p115ew.C4751v;
import p140fu.C5447c;
import p151g7.C5732i;
import p151g7.InterfaceC5743n0;
import p151g7.InterfaceC5745o0;
import p289m7.C7894e;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/shared/ui/ThemeableLottieAnimationView;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", BuildConfig.FLAVOR, "srcColor", "destColor", BuildConfig.FLAVOR, "F", "(II)V", BuildConfig.FLAVOR, "url", "Lav/d2;", "G", "(Ljava/lang/String;)Lav/d2;", "onDetachedFromWindow", "()V", BuildConfig.FLAVOR, "s", "Ljava/util/Map;", "srcColorToDestColor", "Lav/p0;", "t", "Lav/p0;", "scope", "shared_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class ThemeableLottieAnimationView extends LottieAnimationView {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, Integer> srcColorToDestColor;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1021p0 scope;

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView$loadFromUrl$1", m26366f = "ThemeableLottieAnimationView.kt", m26367l = {66, 79}, m26368m = "invokeSuspend")
    public static final class C3359a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f14558t;

        /* JADX INFO: renamed from: u */
        public int f14559u;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f14560v;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ ThemeableLottieAnimationView f14561w;

        /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView$a$a */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.shared.ui.ThemeableLottieAnimationView$loadFromUrl$1$1", m26366f = "ThemeableLottieAnimationView.kt", m26367l = {}, m26368m = "invokeSuspend")
        public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f14562t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ ThemeableLottieAnimationView f14563u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ String f14564v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ThemeableLottieAnimationView themeableLottieAnimationView, String str, InterfaceC4681b<? super a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f14563u = themeableLottieAnimationView;
                this.f14564v = str;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new a(this.f14563u, this.f14564v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                C5447c.m24843e();
                if (this.f14562t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                this.f14563u.m9158z(this.f14564v, null);
                return Unit.f28062a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3359a(String str, ThemeableLottieAnimationView themeableLottieAnimationView, InterfaceC4681b<? super C3359a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f14560v = str;
            this.f14561w = themeableLottieAnimationView;
        }

        /* JADX INFO: renamed from: p */
        public static final String m17776p(String str) {
            try {
                InputStream inputStreamOpenStream = new URL(str).openStream();
                try {
                    Intrinsics.checkNotNull(inputStreamOpenStream);
                    String strMo22381V2 = C4751v.m22556c(C4751v.m22563j(inputStreamOpenStream)).mo22381V2();
                    C7713c.m31849a(inputStreamOpenStream, null);
                    return strMo22381V2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C7713c.m31849a(inputStreamOpenStream, th2);
                        throw th3;
                    }
                }
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new C3359a(this.f14560v, this.f14561w, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((C3359a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        
            if (p019av.C0987i.m5707g(r1, r3, r6) == r0) goto L17;
         */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f14559u;
            if (i10 != 0) {
                if (i10 == 1) {
                    C13947o.m52701b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                return Unit.f28062a;
            }
            C13947o.m52701b(obj);
            AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
            final String str = this.f14560v;
            Function0 function0 = new Function0() { // from class: kr.y
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ThemeableLottieAnimationView.C3359a.m17776p(str);
                }
            };
            this.f14559u = 1;
            obj = C0950a2.m5580b(abstractC1003l0M5662b, function0, this);
            if (obj != objM24843e) {
            }
            return objM24843e;
            String str2 = (String) obj;
            if (str2 != null) {
                AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                a aVar = new a(this.f14561w, str2, null);
                this.f14558t = C6015l.m26378a(str2);
                this.f14559u = 2;
            }
            return Unit.f28062a;
        }
    }

    public ThemeableLottieAnimationView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.srcColorToDestColor = new LinkedHashMap();
        this.scope = C1025q0.m5911a(C0979g1.m5661a());
        m9142j(new InterfaceC5743n0() { // from class: kr.v
            @Override // p151g7.InterfaceC5743n0
            /* JADX INFO: renamed from: a */
            public final void mo25891a(C5732i c5732i) {
                ThemeableLottieAnimationView.m17771D(this.f28436a, c5732i);
            }
        });
    }

    /* JADX INFO: renamed from: D */
    public static final void m17771D(ThemeableLottieAnimationView themeableLottieAnimationView, C5732i c5732i) {
        themeableLottieAnimationView.m9143k(new C7894e("**"), InterfaceC5745o0.f22717a, new C7371w(themeableLottieAnimationView));
        themeableLottieAnimationView.m9143k(new C7894e("**"), InterfaceC5745o0.f22718b, new C7372x(themeableLottieAnimationView));
    }

    /* JADX INFO: renamed from: F */
    public final void m17773F(int srcColor, int destColor) {
        this.srcColorToDestColor.put(Integer.valueOf(srcColor), Integer.valueOf(destColor));
    }

    @NotNull
    /* JADX INFO: renamed from: G */
    public final InterfaceC0965d2 m17774G(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return C0997k.m5804d(this.scope, null, null, new C3359a(url, this, null), 3, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1025q0.m5916f(this.scope, null, 1, null);
    }
}
