package p437s4;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.C1025q0;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p408r4.C10586b;
import p451t4.AbstractC11172b;
import p451t4.C11171a;
import p451t4.C11178h;
import p451t4.C11179i;
import p451t4.C11180j;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: s4.a */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b&\u0018\u0000 \r2\u00020\u0001:\u0002\r\u000bB\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H'¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m29992d2 = {"Ls4/a;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/net/Uri;", "trigger", "Lpe/x;", BuildConfig.FLAVOR, "c", "(Landroid/net/Uri;)Lpe/x;", BuildConfig.FLAVOR, "b", "()Lpe/x;", "a", "ads-adservices-java_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public abstract class AbstractC10879a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s4.a$a */
    @Metadata(m29991d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0016\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0013\u001a\u00020\u001cH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\bH\u0017¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"¨\u0006#"}, m29992d2 = {"Ls4/a$a;", "Ls4/a;", "Lt4/b;", "mMeasurementManager", "<init>", "(Lt4/b;)V", "Lt4/a;", "deletionRequest", "Lpe/x;", BuildConfig.FLAVOR, "e", "(Lt4/a;)Lpe/x;", "Landroid/net/Uri;", "attributionSource", "Landroid/view/InputEvent;", "inputEvent", "f", "(Landroid/net/Uri;Landroid/view/InputEvent;)Lpe/x;", "Lt4/h;", "request", "g", "(Lt4/h;)Lpe/x;", "trigger", "c", "(Landroid/net/Uri;)Lpe/x;", "Lt4/i;", "h", "(Lt4/i;)Lpe/x;", "Lt4/j;", "i", "(Lt4/j;)Lpe/x;", BuildConfig.FLAVOR, "b", "()Lpe/x;", "Lt4/b;", "ads-adservices-java_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class a extends AbstractC10879a {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final AbstractC11172b mMeasurementManager;

        /* JADX INFO: renamed from: s4.a$a$a, reason: collision with other inner class name */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$deleteRegistrationsAsync$1", m26366f = "MeasurementManagerFutures.kt", m26367l = {132}, m26368m = "invokeSuspend")
        public static final class C14214a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f40328t;

            public C14214a(C11171a c11171a, InterfaceC4681b<? super C14214a> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return a.this.new C14214a(null, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((C14214a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f40328t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    AbstractC11172b abstractC11172b = a.this.mMeasurementManager;
                    this.f40328t = 1;
                    if (abstractC11172b.mo43965a(null, this) == objM24843e) {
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

        /* JADX INFO: renamed from: s4.a$a$b */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)I"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", m26366f = "MeasurementManagerFutures.kt", m26367l = {190}, m26368m = "invokeSuspend")
        public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Integer>, Object> {

            /* JADX INFO: renamed from: t */
            public int f40330t;

            public b(InterfaceC4681b<? super b> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return a.this.new b(interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Integer> interfaceC4681b) {
                return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f40330t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C13947o.m52701b(obj);
                    return obj;
                }
                C13947o.m52701b(obj);
                AbstractC11172b abstractC11172b = a.this.mMeasurementManager;
                this.f40330t = 1;
                Object objMo43966b = abstractC11172b.mo43966b(this);
                return objMo43966b == objM24843e ? objM24843e : objMo43966b;
            }
        }

        /* JADX INFO: renamed from: s4.a$a$c */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", m26366f = "MeasurementManagerFutures.kt", m26367l = {143}, m26368m = "invokeSuspend")
        public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f40332t;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Uri f40334v;

            /* JADX INFO: renamed from: w */
            public final /* synthetic */ InputEvent f40335w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Uri uri, InputEvent inputEvent, InterfaceC4681b<? super c> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f40334v = uri;
                this.f40335w = inputEvent;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return a.this.new c(this.f40334v, this.f40335w, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f40332t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    AbstractC11172b abstractC11172b = a.this.mMeasurementManager;
                    Uri uri = this.f40334v;
                    InputEvent inputEvent = this.f40335w;
                    this.f40332t = 1;
                    if (abstractC11172b.mo43967c(uri, inputEvent, this) == objM24843e) {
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

        /* JADX INFO: renamed from: s4.a$a$d */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$2", m26366f = "MeasurementManagerFutures.kt", m26367l = {154}, m26368m = "invokeSuspend")
        public static final class d extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f40336t;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ C11178h f40338v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(C11178h c11178h, InterfaceC4681b<? super d> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f40338v = c11178h;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return a.this.new d(this.f40338v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((d) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f40336t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    AbstractC11172b abstractC11172b = a.this.mMeasurementManager;
                    C11178h c11178h = this.f40338v;
                    this.f40336t = 1;
                    if (abstractC11172b.mo43968d(c11178h, this) == objM24843e) {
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

        /* JADX INFO: renamed from: s4.a$a$e */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", m26366f = "MeasurementManagerFutures.kt", m26367l = {162}, m26368m = "invokeSuspend")
        public static final class e extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f40339t;

            /* JADX INFO: renamed from: v */
            public final /* synthetic */ Uri f40341v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Uri uri, InterfaceC4681b<? super e> interfaceC4681b) {
                super(2, interfaceC4681b);
                this.f40341v = uri;
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return a.this.new e(this.f40341v, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((e) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f40339t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    AbstractC11172b abstractC11172b = a.this.mMeasurementManager;
                    Uri uri = this.f40341v;
                    this.f40339t = 1;
                    if (abstractC11172b.mo43969e(uri, this) == objM24843e) {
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

        /* JADX INFO: renamed from: s4.a$a$f */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1", m26366f = "MeasurementManagerFutures.kt", m26367l = {172}, m26368m = "invokeSuspend")
        public static final class f extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f40342t;

            public f(C11179i c11179i, InterfaceC4681b<? super f> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return a.this.new f(null, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((f) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f40342t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    AbstractC11172b abstractC11172b = a.this.mMeasurementManager;
                    this.f40342t = 1;
                    if (abstractC11172b.mo43970f(null, this) == objM24843e) {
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

        /* JADX INFO: renamed from: s4.a$a$g */
        @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {1, 8, 0})
        @InterfaceC6009f(m26365c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebTriggerAsync$1", m26366f = "MeasurementManagerFutures.kt", m26367l = {182}, m26368m = "invokeSuspend")
        public static final class g extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

            /* JADX INFO: renamed from: t */
            public int f40344t;

            public g(C11180j c11180j, InterfaceC4681b<? super g> interfaceC4681b) {
                super(2, interfaceC4681b);
            }

            @Override // gu.AbstractC6004a
            public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
                return a.this.new g(null, interfaceC4681b);
            }

            @Override // p638kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
                return ((g) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
            }

            @Override // gu.AbstractC6004a
            public final Object invokeSuspend(Object obj) {
                Object objM24843e = C5447c.m24843e();
                int i10 = this.f40344t;
                if (i10 == 0) {
                    C13947o.m52701b(obj);
                    AbstractC11172b abstractC11172b = a.this.mMeasurementManager;
                    this.f40344t = 1;
                    if (abstractC11172b.mo43971g(null, this) == objM24843e) {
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

        public a(@NotNull AbstractC11172b mMeasurementManager) {
            Intrinsics.checkNotNullParameter(mMeasurementManager, "mMeasurementManager");
            this.mMeasurementManager = mMeasurementManager;
        }

        @Override // p437s4.AbstractC10879a
        @NotNull
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC10017x<Integer> mo42991b() {
            return C10586b.m41872c(C0997k.m5802b(C1025q0.m5911a(C0979g1.m5661a()), null, null, new b(null), 3, null), null, 1, null);
        }

        @Override // p437s4.AbstractC10879a
        @NotNull
        /* JADX INFO: renamed from: c */
        public InterfaceFutureC10017x<Unit> mo42992c(@NotNull Uri trigger) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            return C10586b.m41872c(C0997k.m5802b(C1025q0.m5911a(C0979g1.m5661a()), null, null, new e(trigger, null), 3, null), null, 1, null);
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public InterfaceFutureC10017x<Unit> m42994e(@NotNull C11171a deletionRequest) {
            Intrinsics.checkNotNullParameter(deletionRequest, "deletionRequest");
            return C10586b.m41872c(C0997k.m5802b(C1025q0.m5911a(C0979g1.m5661a()), null, null, new C14214a(deletionRequest, null), 3, null), null, 1, null);
        }

        @NotNull
        /* JADX INFO: renamed from: f */
        public InterfaceFutureC10017x<Unit> m42995f(@NotNull Uri attributionSource, @Nullable InputEvent inputEvent) {
            Intrinsics.checkNotNullParameter(attributionSource, "attributionSource");
            return C10586b.m41872c(C0997k.m5802b(C1025q0.m5911a(C0979g1.m5661a()), null, null, new c(attributionSource, inputEvent, null), 3, null), null, 1, null);
        }

        @NotNull
        /* JADX INFO: renamed from: g */
        public InterfaceFutureC10017x<Unit> m42996g(@NotNull C11178h request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return C10586b.m41872c(C0997k.m5802b(C1025q0.m5911a(C0979g1.m5661a()), null, null, new d(request, null), 3, null), null, 1, null);
        }

        @NotNull
        /* JADX INFO: renamed from: h */
        public InterfaceFutureC10017x<Unit> m42997h(@NotNull C11179i request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return C10586b.m41872c(C0997k.m5802b(C1025q0.m5911a(C0979g1.m5661a()), null, null, new f(request, null), 3, null), null, 1, null);
        }

        @NotNull
        /* JADX INFO: renamed from: i */
        public InterfaceFutureC10017x<Unit> m42998i(@NotNull C11180j request) {
            Intrinsics.checkNotNullParameter(request, "request");
            return C10586b.m41872c(C0997k.m5802b(C1025q0.m5911a(C0979g1.m5661a()), null, null, new g(request, null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: renamed from: s4.a$b, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Ls4/a$b;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", "Ls4/a;", "a", "(Landroid/content/Context;)Ls4/a;", "ads-adservices-java_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final AbstractC10879a m42999a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            AbstractC11172b abstractC11172bM43972a = AbstractC11172b.INSTANCE.m43972a(context);
            if (abstractC11172bM43972a != null) {
                return new a(abstractC11172bM43972a);
            }
            return null;
        }

        public Companion() {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static final AbstractC10879a m42990a(@NotNull Context context) {
        return INSTANCE.m42999a(context);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract InterfaceFutureC10017x<Integer> mo42991b();

    @NotNull
    /* JADX INFO: renamed from: c */
    public abstract InterfaceFutureC10017x<Unit> mo42992c(@NotNull Uri trigger);
}
