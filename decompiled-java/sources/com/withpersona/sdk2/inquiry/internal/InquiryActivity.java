package com.withpersona.sdk2.inquiry.internal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import androidx.p637lifecycle.C0677a1;
import androidx.p637lifecycle.C0680b1;
import androidx.p637lifecycle.C0731z0;
import com.github.luben.zstd.BuildConfig;
import com.withpersona.sdk2.inquiry.internal.InquiryActivity;
import mr.C8366b;
import np.C8941g0;
import np.C8972z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p084ds.EnumC3899d;
import p089e.ActivityC3984p;
import p089e.C4000x;
import p121f4.AbstractC4908k0;
import p121f4.AbstractC4926t0;
import p121f4.InterfaceC4918p0;
import p204j.ActivityC6690b;
import p263l4.CreationExtras;
import p367pp.C10099e;
import p395qp.C10351c;
import p634zt.C13941i;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.AbstractC7267m;
import p638kotlin.jvm.internal.C7252d0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/internal/InquiryActivity;", "Lj/b;", "<init>", "()V", "Landroid/content/Context;", "base", BuildConfig.FLAVOR, "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPause", "onResume", "J1", BuildConfig.FLAVOR, "L1", "()Z", "Lcom/withpersona/sdk2/inquiry/internal/h;", "E", "Lzt/h;", "H1", "()Lcom/withpersona/sdk2/inquiry/internal/h;", "args", "Lnp/z;", "F", "I1", "()Lnp/z;", "viewModel", "inquiry-internal_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class InquiryActivity extends ActivityC6690b {

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h args = C13941i.m52686a(new Function0() { // from class: np.l
        @Override // p638kotlin.jvm.functions.Function0
        public final Object invoke() {
            return InquiryActivity.m16819G1(this.f34152a);
        }
    });

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h viewModel = new C0731z0(C7252d0.m30323b(C8972z.class), new C3228b(this), new C3227a(this), new C3229c(null, this));

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.InquiryActivity$a */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/a1$c;", "b", "()Landroidx/lifecycle/a1$c;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class C3227a extends AbstractC7267m implements Function0<C0677a1.c> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivityC3984p f13205i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3227a(ActivityC3984p activityC3984p) {
            super(0);
            this.f13205i = activityC3984p;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0677a1.c invoke() {
            return this.f13205i.mo3661W();
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.InquiryActivity$b */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Landroidx/lifecycle/b1;", "b", "()Landroidx/lifecycle/b1;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class C3228b extends AbstractC7267m implements Function0<C0680b1> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivityC3984p f13206i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3228b(ActivityC3984p activityC3984p) {
            super(0);
            this.f13206i = activityC3984p;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C0680b1 invoke() {
            return this.f13206i.mo3632w();
        }
    }

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.internal.InquiryActivity$c */
    @Metadata(m29991d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Landroidx/lifecycle/x0;", "VM", "Ll4/a;", "b", "()Ll4/a;"}, m29993k = 3, m29994mv = {2, 2, 0})
    public static final class C3229c extends AbstractC7267m implements Function0<CreationExtras> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function0 f13207i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ActivityC3984p f13208j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3229c(Function0 function0, ActivityC3984p activityC3984p) {
            super(0);
            this.f13207i = function0;
            this.f13208j = activityC3984p;
        }

        @Override // p638kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            Function0 function0 = this.f13207i;
            return (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) ? this.f13208j.mo3662Y() : creationExtras;
        }
    }

    /* JADX INFO: renamed from: G1 */
    public static final C3249h m16819G1(InquiryActivity inquiryActivity) {
        return new C3249h(inquiryActivity.getIntent().getExtras());
    }

    /* JADX INFO: renamed from: K1 */
    public static final void m16820K1(InquiryActivity inquiryActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intent intent = new Intent();
        intent.putExtras(bundle);
        Unit unit = Unit.f28062a;
        inquiryActivity.setResult(-1, intent);
        inquiryActivity.finish();
    }

    /* JADX INFO: renamed from: H1 */
    public final C3249h m16821H1() {
        return (C3249h) this.args.getValue();
    }

    /* JADX INFO: renamed from: I1 */
    public final C8972z m16822I1() {
        return (C8972z) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: J1 */
    public final void m16823J1(Bundle savedInstanceState) {
        if (m16824L1()) {
            Intent intent = new Intent();
            intent.putExtra("PERSONA_ACTIVITY_RESULT", "INQUIRY_CANCELED");
            intent.putExtra("INQUIRY_ID_KEY", m16821H1().m17033m());
            String strM17043w = m16821H1().m17043w();
            intent.putExtra("SESSION_TOKEN_KEY", strM17043w != null ? C3249h.INSTANCE.m17047a(strM17043w) : null);
            Unit unit = Unit.f28062a;
            setResult(0, intent);
            Integer numM17015C = m16821H1().m17015C();
            if (numM17015C != null) {
                setTheme(numM17015C.intValue());
            }
            C10099e c10099eM40288c = C10099e.m40288c(LayoutInflater.from(this));
            Intrinsics.checkNotNullExpressionValue(c10099eM40288c, "inflate(...)");
            setContentView(c10099eM40288c.getRoot());
            if (savedInstanceState == null) {
                AbstractC4908k0 abstractC4908k0M23624l1 = m23624l1();
                Intrinsics.checkNotNullExpressionValue(abstractC4908k0M23624l1, "getSupportFragmentManager(...)");
                AbstractC4926t0 abstractC4926t0M23348r = abstractC4908k0M23624l1.m23348r();
                int i10 = C8941g0.f34103f;
                C3250i c3250i = new C3250i();
                c3250i.m23463O1(getIntent().getExtras());
                abstractC4926t0M23348r.m23605n(i10, c3250i);
                abstractC4926t0M23348r.mo23079g();
            }
            m23624l1().m23356t1(m16821H1().m17040t(), this, new InterfaceC4918p0() { // from class: np.m
                @Override // p121f4.InterfaceC4918p0
                /* JADX INFO: renamed from: a */
                public final void mo23384a(String str, Bundle bundle) {
                    InquiryActivity.m16820K1(this.f34155a, str, bundle);
                }
            });
        }
    }

    /* JADX INFO: renamed from: L1 */
    public final boolean m16824L1() {
        String strM17043w = m16821H1().m17043w();
        if (strM17043w == null || !StringsKt.m30480Z(strM17043w, '\n', false, 2, null)) {
            return true;
        }
        Intent intent = new Intent();
        intent.putExtra("PERSONA_ACTIVITY_RESULT", "INQUIRY_ERROR");
        intent.putExtra("ERROR_DEBUG_MESSAGE_KEY", "Invalid session token.");
        EnumC3899d enumC3899d = EnumC3899d.SessionTokenError;
        Intrinsics.m30302d(enumC3899d, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra("ERROR_CODE_KEY", (Parcelable) enumC3899d);
        Unit unit = Unit.f28062a;
        setResult(0, intent);
        finish();
        return false;
    }

    @Override // p204j.ActivityC6690b, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(@NotNull Context base) {
        Intrinsics.checkNotNullParameter(base, "base");
        super.attachBaseContext(base);
        C8366b.m34050a(this);
    }

    @Override // p121f4.ActivityC4929v, p089e.ActivityC3984p, p235k2.ActivityC6952g, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws Exception {
        C4000x.m20251c(this, null, null, 3, null);
        super.onCreate(savedInstanceState);
        try {
            m16823J1(savedInstanceState);
        } catch (Exception e10) {
            if (!m16821H1().m17022b()) {
                throw e10;
            }
            if (m16821H1().m17025e()) {
                C10351c.m41357c(this).m41351c(e10);
            }
            Intent intent = new Intent();
            intent.putExtra("PERSONA_ACTIVITY_RESULT", "INQUIRY_ERROR");
            intent.putExtra("ERROR_DEBUG_MESSAGE_KEY", "A fatal exception occurred.");
            EnumC3899d enumC3899d = EnumC3899d.ExceptionError;
            Intrinsics.m30302d(enumC3899d, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("ERROR_CODE_KEY", (Parcelable) enumC3899d);
            Unit unit = Unit.f28062a;
            setResult(0, intent);
            finish();
        }
    }

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            C10351c.m41359e(this);
        }
    }

    @Override // p121f4.ActivityC4929v, android.app.Activity
    public void onResume() {
        super.onResume();
        m16822I1().m36734F();
    }
}
