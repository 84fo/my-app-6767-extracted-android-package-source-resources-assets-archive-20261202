package p512vr;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.graphics.C0339c;
import androidx.core.graphics.Insets;
import androidx.core.view.C0400o0;
import androidx.core.view.WindowInsetsCompat;
import androidx.p637lifecycle.C0718t;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.github.luben.zstd.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.network.dto.p053ui.InputSelectBoxComponentStyle;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.C6011h;
import gu.InterfaceC6009f;
import java.util.List;
import kr.C7350b;
import kr.C7355g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1015n2;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1020p;
import p019av.C1061z0;
import p019av.C1063z2;
import p019av.InterfaceC0948a0;
import p019av.InterfaceC0965d2;
import p019av.InterfaceC1012n;
import p019av.InterfaceC1021p0;
import p140fu.C5446b;
import p140fu.C5447c;
import p204j.ActivityC6690b;
import p397qr.InterfaceC10421i2;
import p397qr.Option;
import p487ur.C11878a;
import p571xq.C12928g;
import p603yr.C13381h0;
import p634zt.C13941i;
import p634zt.C13946n;
import p634zt.C13947o;
import p634zt.InterfaceC13940h;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7218o;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.C7279y;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: renamed from: vr.j */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001f\u0010#\u001a\r\u0012\t\u0012\u00070\u001f¢\u0006\u0002\b 0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R$\u0010*\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b+\u0010,*\u0004\b-\u0010.¨\u00060"}, m29992d2 = {"Lvr/j;", BuildConfig.FLAVOR, "Landroid/view/ViewGroup;", "contentView", "<init>", "(Landroid/view/ViewGroup;)V", "Lqr/i2;", "component", "Lkotlin/Function1;", BuildConfig.FLAVOR, "Lqr/l4;", BuildConfig.FLAVOR, "onItemsSelectedListener", "t", "(Lqr/i2;Lkotlin/jvm/functions/Function1;)V", BuildConfig.FLAVOR, "l", "()Z", "Lkotlin/Function0;", "callback", "p", "(Lkotlin/jvm/functions/Function0;)V", "visible", "hasTitle", "q", "(ZZ)V", "r", "()V", "a", "Landroid/view/ViewGroup;", "Lzt/h;", "Lur/a;", "Lkotlin/jvm/internal/EnhancedNullability;", "b", "Lzt/h;", "lazyBinding", "c", "Z", "setup", BuildConfig.FLAVOR, "d", "Lkotlin/jvm/functions/Function1;", "bottomSheetStateChangeListener", "n", "()Lur/a;", "getBinding$delegate", "(Lvr/j;)Ljava/lang/Object;", "binding", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C12349j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewGroup contentView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC13940h<C11878a> lazyBinding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean setup;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public Function1<? super Integer, Unit> bottomSheetStateChangeListener;

    /* JADX INFO: renamed from: vr.j$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.inputSelect.InputSelectBottomSheetController$runAfterKeyboardShown$1", m26366f = "InputSelectBottomSheetController.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f45455t;

        /* JADX INFO: renamed from: u */
        public /* synthetic */ Object f45456u;

        /* JADX INFO: renamed from: w */
        public final /* synthetic */ Function0<Unit> f45458w;

        /* JADX INFO: renamed from: vr.j$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.inputSelect.InputSelectBottomSheetController$runAfterKeyboardShown$1$1", m26366f = "InputSelectBottomSheetController.kt", m26367l = {296, 198}, m26368m = "invokeSuspend")
        public static final class C14264a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public Object f45459t;

            /* JADX INFO: renamed from: u */
            public int f45460u;

            /* JADX INFO: renamed from: v */
            public int f45461v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ InterfaceC0948a0 f45462w;

            /* JADX INFO: renamed from: x */
            public final /* synthetic */ C12349j f45463x;

            /* JADX INFO: renamed from: y */
            public final /* synthetic */ Function0<Unit> f45464y;

            /* JADX INFO: renamed from: vr.j$a$a$a, reason: collision with other inner class name */
            @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
            public static final class C14265a implements Function1<WindowInsetsCompat, Unit> {

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ C7279y f45465a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC1012n<Unit> f45466b;

                /* JADX WARN: Multi-variable type inference failed */
                public C14265a(C7279y c7279y, InterfaceC1012n<? super Unit> interfaceC1012n) {
                    this.f45465a = c7279y;
                    this.f45466b = interfaceC1012n;
                }

                /* JADX INFO: renamed from: a */
                public final void m47770a(WindowInsetsCompat insets) {
                    Intrinsics.checkNotNullParameter(insets, "insets");
                    if (this.f45465a.f28176a) {
                        return;
                    }
                    Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.ime());
                    Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
                    if (insets2.bottom > 0) {
                        this.f45465a.f28176a = true;
                        InterfaceC1012n<Unit> interfaceC1012n = this.f45466b;
                        C13946n.Companion companion = C13946n.INSTANCE;
                        interfaceC1012n.resumeWith(C13946n.m52691b(Unit.f28062a));
                    }
                }

                @Override // p638kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(WindowInsetsCompat windowInsetsCompat) {
                    m47770a(windowInsetsCompat);
                    return Unit.f28062a;
                }
            }

            /* JADX INFO: renamed from: vr.j$a$a$b */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.inputSelect.InputSelectBottomSheetController$runAfterKeyboardShown$1$1$2", m26366f = "InputSelectBottomSheetController.kt", m26367l = {}, m26368m = "invokeSuspend")
            public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f45467t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ Function0<Unit> f45468u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(Function0<Unit> function0, InterfaceC4681b<? super b> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f45468u = function0;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    return new b(this.f45468u, interfaceC4681b);
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f45467t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    this.f45468u.invoke();
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C14264a(InterfaceC0948a0 interfaceC0948a0, C12349j c12349j, Function0<Unit> function0, InterfaceC4681b<? super C14264a> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f45462w = interfaceC0948a0;
                this.f45463x = c12349j;
                this.f45464y = function0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new C14264a(this.f45462w, this.f45463x, this.f45464y, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14264a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0078, code lost:
            
                if (p019av.C0987i.m5707g(r8, r1, r7) == r0) goto L17;
             */
            @Override // gu.AbstractC6004a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f45461v;
                if (i10 != 0) {
                    if (i10 == 1) {
                        C13947o.m52701b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                    InterfaceC0965d2.a.m5621a(this.f45462w, null, 1, null);
                    return Unit.f28062a;
                }
                C13947o.m52701b(obj);
                C12349j c12349j = this.f45463x;
                this.f45459t = c12349j;
                this.f45460u = 0;
                this.f45461v = 1;
                C1020p c1020p = new C1020p(C5446b.m24841c(this), 1);
                c1020p.m5884G();
                C7279y c7279y = new C7279y();
                FrameLayout root = c12349j.m47765n().getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                C7355g.m30814g(root, new C14265a(c7279y, c1020p));
                Object objM5908y = c1020p.m5908y();
                if (objM5908y == C5447c.m24843e()) {
                    C6011h.m26375c(this);
                }
                if (objM5908y != objM24843e) {
                }
                return objM24843e;
                AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                b bVar = new b(this.f45464y, null);
                this.f45459t = null;
                this.f45461v = 2;
            }
        }

        /* JADX INFO: renamed from: vr.j$a$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.inputSelect.InputSelectBottomSheetController$runAfterKeyboardShown$1$2", m26366f = "InputSelectBottomSheetController.kt", m26367l = {213, 216}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f45469t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ C12349j f45470u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ InterfaceC0948a0 f45471v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ Function0<Unit> f45472w;

            /* JADX INFO: renamed from: vr.j$a$b$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.inputSelect.InputSelectBottomSheetController$runAfterKeyboardShown$1$2$1", m26366f = "InputSelectBottomSheetController.kt", m26367l = {}, m26368m = "invokeSuspend")
            public static final class C14266a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f45473t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ Function0<Unit> f45474u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14266a(Function0<Unit> function0, InterfaceC4681b<? super C14266a> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f45474u = function0;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    return new C14266a(this.f45474u, interfaceC4681b);
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((C14266a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f45473t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    this.f45474u.invoke();
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(C12349j c12349j, InterfaceC0948a0 interfaceC0948a0, Function0<Unit> function0, InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f45470u = c12349j;
                this.f45471v = interfaceC0948a0;
                this.f45472w = function0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new b(this.f45470u, this.f45471v, this.f45472w, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0049, code lost:
            
                if (p019av.C0987i.m5707g(r8, r1, r7) == r0) goto L21;
             */
            @Override // gu.AbstractC6004a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f45469t;
                if (i10 == 0 || i10 == 1) {
                    C13947o.m52701b(obj);
                    do {
                        WindowInsetsCompat windowInsetsCompatM2231F = C0400o0.m2231F(this.f45470u.m47765n().getRoot());
                        if (windowInsetsCompatM2231F == null || !windowInsetsCompatM2231F.isVisible(WindowInsetsCompat.Type.ime())) {
                            this.f45469t = 1;
                        } else {
                            AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                            C14266a c14266a = new C14266a(this.f45472w, null);
                            this.f45469t = 2;
                        }
                    } while (C1061z0.m5964b(100L, this) != objM24843e);
                    return objM24843e;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C13947o.m52701b(obj);
                InterfaceC0965d2.a.m5621a(this.f45471v, null, 1, null);
                return Unit.f28062a;
            }
        }

        /* JADX INFO: renamed from: vr.j$a$c */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
        @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.inputSelect.InputSelectBottomSheetController$runAfterKeyboardShown$1$3", m26366f = "InputSelectBottomSheetController.kt", m26367l = {223, 224}, m26368m = "invokeSuspend")
        public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f45475t;

            /* JADX INFO: renamed from: u */
            public final /* synthetic */ InterfaceC0948a0 f45476u;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Function0<Unit> f45477v;

            /* JADX INFO: renamed from: vr.j$a$c$a, reason: collision with other inner class name */
            @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
            @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.steps.ui.inputSelect.InputSelectBottomSheetController$runAfterKeyboardShown$1$3$1", m26366f = "InputSelectBottomSheetController.kt", m26367l = {}, m26368m = "invokeSuspend")
            public static final class C14267a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

                /* JADX INFO: renamed from: t */
                public int f45478t;

                /* JADX INFO: renamed from: u */
                public final /* synthetic */ Function0<Unit> f45479u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C14267a(Function0<Unit> function0, InterfaceC4681b<? super C14267a> interfaceC4681b) {
                    super(2, interfaceC4681b);
                    this.f45479u = function0;
                }

                @Override // gu.AbstractC6004a
                public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                    return new C14267a(this.f45479u, interfaceC4681b);
                }

                @Override // p638kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                    return ((C14267a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
                }

                @Override // gu.AbstractC6004a
                public final Object invokeSuspend(Object obj) {
                    C5447c.m24843e();
                    if (this.f45478t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    this.f45479u.invoke();
                    return Unit.f28062a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(InterfaceC0948a0 interfaceC0948a0, Function0<Unit> function0, InterfaceC4681b<? super c> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f45476u = interfaceC0948a0;
                this.f45477v = function0;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return new c(this.f45476u, this.f45477v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
            
                if (p019av.C0987i.m5707g(r8, r1, r7) == r0) goto L15;
             */
            @Override // gu.AbstractC6004a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f45475t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    this.f45475t = 1;
                    if (C1061z0.m5964b(1000L, this) != objM24843e) {
                    }
                    return objM24843e;
                }
                if (i10 == 1) {
                    C13947o.m52701b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                }
                InterfaceC0965d2.a.m5621a(this.f45476u, null, 1, null);
                return Unit.f28062a;
                AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
                C14267a c14267a = new C14267a(this.f45477v, null);
                this.f45475t = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f45458w = function0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            a aVar = C12349j.this.new a(this.f45458w, interfaceC4681b);
            aVar.f45456u = obj;
            return aVar;
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            InterfaceC1021p0 interfaceC1021p0 = (InterfaceC1021p0) this.f45456u;
            C5447c.m24843e();
            if (this.f45455t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC0948a0 interfaceC0948a0M5969b = C1063z2.m5969b(null, 1, null);
            C0997k.m5804d(interfaceC1021p0, interfaceC0948a0M5969b, null, new C14264a(interfaceC0948a0M5969b, C12349j.this, this.f45458w, null), 2, null);
            C0997k.m5804d(interfaceC1021p0, interfaceC0948a0M5969b, null, new b(C12349j.this, interfaceC0948a0M5969b, this.f45458w, null), 2, null);
            C0997k.m5804d(interfaceC1021p0, interfaceC0948a0M5969b, null, new c(interfaceC0948a0M5969b, this.f45458w, null), 2, null);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: vr.j$b */
    @Metadata(m29991d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"vr/j$b", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "Landroid/view/View;", "bottomSheet", BuildConfig.FLAVOR, "newState", BuildConfig.FLAVOR, "c", "(Landroid/view/View;I)V", BuildConfig.FLAVOR, "slideOffset", "b", "(Landroid/view/View;F)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class b extends BottomSheetBehavior.AbstractC2623g {
        public b() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: b */
        public void mo12541b(View bottomSheet, float slideOffset) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.AbstractC2623g
        /* JADX INFO: renamed from: c */
        public void mo12542c(View bottomSheet, int newState) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            Function1 function1 = C12349j.this.bottomSheetStateChangeListener;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(newState));
            }
        }
    }

    /* JADX INFO: renamed from: vr.j$c */
    @Metadata(m29991d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"vr/j$c", "Landroid/text/TextWatcher;", BuildConfig.FLAVOR, "s", BuildConfig.FLAVOR, "start", "count", "after", BuildConfig.FLAVOR, "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "ui-step-renderer_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class c implements TextWatcher {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12352m f45481a;

        public c(C12352m c12352m) {
            this.f45481a = c12352m;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s8) {
            this.f45481a.m47778J(String.valueOf(s8));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s8, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s8, int start, int before, int count) {
        }
    }

    public C12349j(@NotNull ViewGroup contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.contentView = contentView;
        this.lazyBinding = C13941i.m52686a(new Function0() { // from class: vr.a
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12349j.m47756o(this.f45437a);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public static final void m47755m(BottomSheetBehavior bottomSheetBehavior) {
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: o */
    public static final C11878a m47756o(C12349j c12349j) {
        return C11878a.m45973c(LayoutInflater.from(c12349j.contentView.getContext()), c12349j.contentView, true);
    }

    /* JADX INFO: renamed from: s */
    public static final Unit m47757s() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u */
    public static final Unit m47758u(InterfaceC10421i2 interfaceC10421i2, C7250c0 c7250c0, C12349j c12349j, Option selectedItem) {
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        if (!interfaceC10421i2.getCanSelectMultipleValues()) {
            Function1 function1 = (Function1) c7250c0.f28156a;
            if (function1 != null) {
                function1.invoke(C7218o.m30201d(selectedItem));
            }
            c7250c0.f28156a = null;
            c12349j.m47764l();
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v */
    public static final void m47759v(boolean z10, C12349j c12349j, final BottomSheetBehavior bottomSheetBehavior) {
        if (z10) {
            c12349j.m47766p(new Function0() { // from class: vr.i
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C12349j.m47760w(bottomSheetBehavior);
                }
            });
        } else {
            bottomSheetBehavior.m12495X0(3);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final Unit m47760w(BottomSheetBehavior bottomSheetBehavior) {
        bottomSheetBehavior.m12495X0(3);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x */
    public static final Unit m47761x(C7250c0 c7250c0, C12352m c12352m, C12349j c12349j, int i10) {
        if (i10 == 5) {
            Function1 function1 = (Function1) c7250c0.f28156a;
            if (function1 != null) {
                function1.invoke(CollectionsKt.m30014M0(c12352m.m47776F()));
            }
            c7250c0.f28156a = null;
            Context context = c12349j.contentView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C12928g.m49499d(context);
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y */
    public static final void m47762y(BottomSheetBehavior bottomSheetBehavior, View view) {
        bottomSheetBehavior.m12495X0(5);
    }

    /* JADX INFO: renamed from: z */
    public static final void m47763z(C12349j c12349j, View view) {
        c12349j.m47764l();
    }

    /* JADX INFO: renamed from: l */
    public final boolean m47764l() {
        if (!this.lazyBinding.isInitialized()) {
            return false;
        }
        final BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(m47765n().f43518b);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        Context context = this.contentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C12928g.m49499d(context);
        this.contentView.postDelayed(new Runnable() { // from class: vr.b
            @Override // java.lang.Runnable
            public final void run() {
                C12349j.m47755m(bottomSheetBehaviorM12472q0);
            }
        }, 100L);
        return bottomSheetBehaviorM12472q0.m12533v0() != 5;
    }

    /* JADX INFO: renamed from: n */
    public final C11878a m47765n() {
        return this.lazyBinding.getValue();
    }

    /* JADX INFO: renamed from: p */
    public final void m47766p(Function0<Unit> callback) {
        Context context = this.contentView.getContext();
        Intrinsics.checkNotNull(context);
        ActivityC6690b activityC6690bM49496a = C12928g.m49496a(context);
        if (activityC6690bM49496a == null) {
            return;
        }
        C0997k.m5804d(C0718t.m3722a(activityC6690bM49496a), null, null, new a(callback, null), 3, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m47767q(boolean visible, boolean hasTitle) {
        if (visible) {
            m47765n().f43526j.setVisibility(8);
            m47765n().f43524h.setVisibility(0);
            m47765n().f43523g.requestFocus();
            Context context = m47765n().f43523g.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C12928g.m49505j(context);
            return;
        }
        Context context2 = m47765n().f43523g.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C12928g.m49499d(context2);
        m47765n().f43524h.setVisibility(8);
        m47765n().f43526j.setVisibility(0);
        m47765n().f43523g.setText(BuildConfig.FLAVOR);
    }

    /* JADX INFO: renamed from: r */
    public final void m47768r() {
        if (this.setup) {
            return;
        }
        this.setup = true;
        BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(m47765n().f43518b);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        bottomSheetBehaviorM12472q0.m12497Z0(true);
        Function0 function0 = new Function0() { // from class: vr.h
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C12349j.m47757s();
            }
        };
        FrameLayout bottomSheet = m47765n().f43518b;
        Intrinsics.checkNotNullExpressionValue(bottomSheet, "bottomSheet");
        C7350b.m30804b(bottomSheetBehaviorM12472q0, function0, bottomSheet, m47765n().f43519c, m47765n().f43525i);
        bottomSheetBehaviorM12472q0.m12504c0(new b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    public final void m47769t(@NotNull final InterfaceC10421i2 component, @NotNull Function1<? super List<Option>, Unit> onItemsSelectedListener) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onItemsSelectedListener, "onItemsSelectedListener");
        m47768r();
        final C7250c0 c7250c0 = new C7250c0();
        c7250c0.f28156a = onItemsSelectedListener;
        String label = component.getLabel();
        final boolean z10 = label == null || StringsKt.m30512p0(label);
        final BottomSheetBehavior bottomSheetBehaviorM12472q0 = BottomSheetBehavior.m12472q0(m47765n().f43518b);
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorM12472q0, "from(...)");
        Context context = m47765n().f43522f.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final C12352m c12352m = new C12352m(context, component.mo17971g(), component.getF46186a(), component.getCanSelectMultipleValues(), component.getLeadingImageTemplate(), component.mo17973l(), new Function1() { // from class: vr.c
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12349j.m47758u(component, c7250c0, this, (Option) obj);
            }
        });
        this.bottomSheetStateChangeListener = new Function1() { // from class: vr.d
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C12349j.m47761x(c7250c0, c12352m, this, ((Integer) obj).intValue());
            }
        };
        m47767q(z10, !z10);
        m47765n().f43526j.setText(component.getLabel());
        m47765n().f43522f.setAdapter(c12352m);
        m47765n().f43525i.setOnClickListener(new View.OnClickListener() { // from class: vr.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12349j.m47762y(bottomSheetBehaviorM12472q0, view);
            }
        });
        InputSelectBoxComponentStyle styles = component.getF46186a();
        if (styles != null) {
            TextView textviewInputSelectSheetTitle = m47765n().f43526j;
            Intrinsics.checkNotNullExpressionValue(textviewInputSelectSheetTitle, "textviewInputSelectSheetTitle");
            C13381h0.m51043l(textviewInputSelectSheetTitle, styles.getTextBasedStyle(), null, 2, null);
            Integer baseBackgroundColorValue = styles.getBaseBackgroundColorValue();
            if (baseBackgroundColorValue != null) {
                int iIntValue = baseBackgroundColorValue.intValue();
                m47765n().f43519c.setBackgroundColor(iIntValue);
                m47765n().f43522f.setBackgroundColor(iIntValue);
            }
            Integer baseBorderColorValue = styles.getBaseBorderColorValue();
            if (baseBorderColorValue != null) {
                m47765n().f43520d.setBackgroundColor(baseBorderColorValue.intValue());
            }
            Integer headerCancelButtonColor = styles.getHeaderCancelButtonColor();
            if (headerCancelButtonColor != null) {
                int iIntValue2 = headerCancelButtonColor.intValue();
                m47765n().f43521e.setImageTintList(ColorStateList.valueOf(iIntValue2));
                m47765n().f43524h.setEndIconTintList(ColorStateList.valueOf(iIntValue2));
            }
            Integer baseTextColor = styles.getBaseTextColor();
            if (baseTextColor != null) {
                int iIntValue3 = baseTextColor.intValue();
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(C0339c.m1924l(iIntValue3, Barcode.FORMAT_ITF));
                Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
                m47765n().f43523g.setHintTextColor(colorStateListValueOf);
                m47765n().f43523g.setTextColor(iIntValue3);
            }
        }
        m47765n().f43522f.setLayoutManager(new LinearLayoutManager(m47765n().getRoot().getContext()));
        m47765n().f43522f.setHasFixedSize(true);
        m47765n().f43523g.addTextChangedListener(new c(c12352m));
        m47765n().f43521e.setOnClickListener(new View.OnClickListener() { // from class: vr.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C12349j.m47763z(this.f45446a, view);
            }
        });
        m47765n().f43523g.setText(BuildConfig.FLAVOR);
        m47765n().f43518b.setTranslationY(0.0f);
        this.contentView.postDelayed(new Runnable() { // from class: vr.g
            @Override // java.lang.Runnable
            public final void run() {
                C12349j.m47759v(z10, this, bottomSheetBehaviorM12472q0);
            }
        }, 100L);
    }
}
