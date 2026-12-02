package p394qo;

import android.content.Context;
import android.os.Parcelable;
import androidx.p637lifecycle.C0703l0;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.withpersona.sdk2.inquiry.document.network.C3204a;
import com.withpersona.sdk2.inquiry.document.network.C3206c;
import com.withpersona.sdk2.inquiry.document.network.C3208e;
import com.withpersona.sdk2.inquiry.document.network.C3210g;
import com.withpersona.sdk2.inquiry.network.core.GenericFileUploadErrorResponse;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import ir.C6664b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ls.AbstractC7683d;
import ls.C7686g;
import ls.C7688i;
import ls.InterfaceC7687h;
import no.AbstractC8838e;
import no.C8819a0;
import no.C8828c;
import no.C8847f3;
import no.C8860j;
import no.C8907u2;
import no.C8912w;
import no.C8923y2;
import no.EnumC8818a;
import org.jetbrains.annotations.NotNull;
import p019av.C0979g1;
import p019av.C0997k;
import p019av.InterfaceC1021p0;
import p083dr.C3888c;
import p087dv.InterfaceC3911c0;
import p087dv.InterfaceC3922i;
import p137fq.C5382n1;
import p137fq.EnumC5381n0;
import p137fq.EnumC5397s1;
import p140fu.C5447c;
import p180hq.C6286i;
import p226jq.C6910g;
import p265l6.InterfaceC7468s;
import p346or.C9766b;
import p346or.C9768d;
import p346or.C9786v;
import p346or.InterfaceC9767c;
import p366po.C10090a;
import p397qr.InterfaceC10529x5;
import p571xq.C12928g;
import p634zt.C13933d;
import p634zt.C13944l;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Pair;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.collections.CollectionsKt;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function1;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: qo.e1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001:\u0001aB\u008f\u0001\b\u0007\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\b\u0001\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u001f\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0003H\u0002¢\u0006\u0004\b*\u0010+J!\u0010/\u001a\u00020)*\b\u0012\u0004\u0012\u00020\u00030,2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b/\u00100J1\u00107\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u000204\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020)050302*\u000201H\u0002¢\u0006\u0004\b7\u00108J1\u0010:\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u000204\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020)050302*\u000209H\u0002¢\u0006\u0004\b:\u0010;J#\u0010=\u001a\u00020)*\u00020<2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0003H\u0002¢\u0006\u0004\b=\u0010>J#\u0010@\u001a\u00020)*\u00020?2\u0006\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u0003H\u0002¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u0002¢\u0006\u0004\bC\u0010DR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006b"}, m29992d2 = {"Lqo/e1;", "Lls/d;", "Lno/u2$b;", "Lno/u2$f;", "Lno/u2$c;", "Lno/u2$d;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Ll6/s;", "imageLoader", "Landroid/content/Context;", "applicationContext", "Lno/c;", "documentCameraWorker", "Lno/y2$b;", "documentsSelectWorkerFactory", "Lcom/withpersona/sdk2/inquiry/document/network/a$a;", "documentCreateWorkerFactory", "Lcom/withpersona/sdk2/inquiry/document/network/e$a;", "documentLoadWorker", "Lcom/withpersona/sdk2/inquiry/document/network/c$a;", "documentFileUploadWorkerFactory", "Lpo/a$a;", "documentFileDeleteWorkerFactory", "Lcom/withpersona/sdk2/inquiry/document/network/g$a;", "documentSubmitWorker", "Lir/b;", "navigationStateManager", "Ldr/c;", "externalEventLogger", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "trackingEventsLogger", "Lhq/i$a;", "permissionRequestWorker", "Lav/p0;", "coroutineScope", "<init>", "(Lno/u2$b;Landroidx/lifecycle/l0;Ll6/s;Landroid/content/Context;Lno/c;Lno/y2$b;Lcom/withpersona/sdk2/inquiry/document/network/a$a;Lcom/withpersona/sdk2/inquiry/document/network/e$a;Lcom/withpersona/sdk2/inquiry/document/network/c$a;Lpo/a$a;Lcom/withpersona/sdk2/inquiry/document/network/g$a;Lir/b;Ldr/c;Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;Lhq/i$a;Lav/p0;)V", "renderProps", "renderState", BuildConfig.FLAVOR, "l0", "(Lno/u2$b;Lno/u2$f;)V", "Lls/g;", "Lno/u2$a;", "event", "S0", "(Lls/g;Lno/u2$a;)V", "Lno/w;", BuildConfig.FLAVOR, "Lkotlin/Pair;", BuildConfig.FLAVOR, "Lkotlin/Function1;", "Lqr/x5;", "b0", "(Lno/w;)Ljava/util/List;", "Lno/f3;", "c0", "(Lno/f3;)Ljava/util/List;", "Lno/u2$f$a;", "T0", "(Lno/u2$f$a;Lno/u2$b;Lno/u2$f;)V", "Lno/u2$f$f;", "U0", "(Lno/u2$f$f;Lno/u2$b;Lno/u2$f;)V", "props", "k0", "(Lno/u2$b;)Lno/u2$f;", "e", "Landroidx/lifecycle/l0;", "f", "Ll6/s;", "g", "Landroid/content/Context;", "h", "Lno/c;", "i", "Lno/y2$b;", "j", "Lcom/withpersona/sdk2/inquiry/document/network/a$a;", "k", "Lcom/withpersona/sdk2/inquiry/document/network/e$a;", "l", "Lcom/withpersona/sdk2/inquiry/document/network/c$a;", "m", "Lpo/a$a;", "n", "Lcom/withpersona/sdk2/inquiry/document/network/g$a;", "o", "Lir/b;", "p", "Ldr/c;", "q", "Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsLogger;", "r", "Lhq/i$a;", "c", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C10301e1 extends AbstractC7683d<C8907u2.Input, C8907u2.f, C8907u2.c, C8907u2.d> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C0703l0 savedStateHandle;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7468s imageLoader;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Context applicationContext;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C8828c documentCameraWorker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C8923y2.b documentsSelectWorkerFactory;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C3204a.a documentCreateWorkerFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C3208e.a documentLoadWorker;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C3206c.a documentFileUploadWorkerFactory;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C10090a.a documentFileDeleteWorkerFactory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C3210g.a documentSubmitWorker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C6664b navigationStateManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C3888c externalEventLogger;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final TrackingEventsLogger trackingEventsLogger;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C6286i.a permissionRequestWorker;

    /* JADX INFO: renamed from: qo.e1$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.step.DocumentStepStateManager$1$1", m26366f = "DocumentStepStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f38901t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8907u2.f f38903v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C8907u2.f fVar, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f38903v = fVar;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10301e1.this.new a(this.f38903v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f38901t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C10301e1 c10301e1 = C10301e1.this;
            c10301e1.m41293l0(c10301e1.m31740b().getValue(), this.f38903v);
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: qo.e1$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.step.DocumentStepStateManager$2", m26366f = "DocumentStepStateManager.kt", m26367l = {97}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f38904t;

        /* JADX INFO: renamed from: qo.e1$b$a */
        @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
        public static final class a<T> implements InterfaceC3922i {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C10301e1 f38906a;

            public a(C10301e1 c10301e1) {
                this.f38906a = c10301e1;
            }

            @Override // p087dv.InterfaceC3922i
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object emit(C8907u2.Input input, InterfaceC4681b<? super Unit> interfaceC4681b) {
                C10301e1 c10301e1 = this.f38906a;
                C8907u2.f fVar = (C8907u2.f) c10301e1.m31742d().m31756i();
                if (fVar == null) {
                    return Unit.f28062a;
                }
                c10301e1.m41293l0(input, fVar);
                return Unit.f28062a;
            }
        }

        public b(InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C10301e1.this.new b(interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f38904t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3911c0<C8907u2.Input> interfaceC3911c0M31740b = C10301e1.this.m31740b();
                a aVar = new a(C10301e1.this);
                this.f38904t = 1;
                if (interfaceC3911c0M31740b.collect(aVar, this) == objM24843e) {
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

    /* JADX INFO: renamed from: qo.e1$c */
    @Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, m29992d2 = {"Lqo/e1$c;", BuildConfig.FLAVOR, "Lno/u2$b;", "initialProps", "Landroidx/lifecycle/l0;", "savedStateHandle", "Lqo/e1;", "a", "(Lno/u2$b;Landroidx/lifecycle/l0;)Lqo/e1;", "document_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public interface c {
        @NotNull
        /* JADX INFO: renamed from: a */
        C10301e1 mo41295a(@NotNull C8907u2.Input initialProps, @NotNull C0703l0 savedStateHandle);
    }

    /* JADX INFO: renamed from: qo.e1$d */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38907a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f38908b;

        static {
            int[] iArr = new int[EnumC5397s1.values().length];
            try {
                iArr[EnumC5397s1.PermissionGranted.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5397s1.PermissionRejected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5397s1.SettingsLaunched.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f38907a = iArr;
            int[] iArr2 = new int[C8907u2.f.a.values().length];
            try {
                iArr2[C8907u2.f.a.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[C8907u2.f.a.CheckCameraPermissions.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C8907u2.f.a.CameraRunning.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[C8907u2.f.a.SelectFileFromDocuments.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[C8907u2.f.a.SelectImageFromPhotoLibrary.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            f38908b = iArr2;
        }
    }

    /* JADX INFO: renamed from: qo.e1$e */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.step.DocumentStepStateManager$handleState$screen$14", m26366f = "DocumentStepStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class e extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f38909t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ String f38911v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, InterfaceC4681b<? super e> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f38911v = str;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C10301e1.this.new e(this.f38911v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f38909t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            InterfaceC7687h interfaceC7687hM31756i = C10301e1.this.m31742d().m31756i();
            C8907u2.f.ReviewCapturesWithoutDocumentId reviewCapturesWithoutDocumentId = interfaceC7687hM31756i instanceof C8907u2.f.ReviewCapturesWithoutDocumentId ? (C8907u2.f.ReviewCapturesWithoutDocumentId) interfaceC7687hM31756i : null;
            if (reviewCapturesWithoutDocumentId == null) {
                return Unit.f28062a;
            }
            C8907u2.f.a aVar = null;
            C10301e1.this.m31742d().m31762p(new C8907u2.f.ReviewCaptures(reviewCapturesWithoutDocumentId.mo36512l(), this.f38911v, aVar, new C8907u2.f.InterfaceC14187f.UploadFiles(this.f38911v), null, false, false, reviewCapturesWithoutDocumentId.getError(), 116, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((e) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX INFO: renamed from: qo.e1$f */
    @Metadata(m29991d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m29992d2 = {"<anonymous>", BuildConfig.FLAVOR}, m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.document.step.DocumentStepStateManager$run$4", m26366f = "DocumentStepStateManager.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class f extends AbstractC6016m implements Function1<InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f38912t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C8907u2.f.InterfaceC14187f f38914v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C8907u2.f.InterfaceC14187f interfaceC14187f, InterfaceC4681b<? super f> interfaceC4681b) {
            super(1, interfaceC4681b);
            this.f38914v = interfaceC14187f;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(InterfaceC4681b<?> interfaceC4681b) {
            return C10301e1.this.new f(this.f38914v, interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f38912t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            C8907u2.f fVar = (C8907u2.f) C10301e1.this.m31742d().m31756i();
            if (fVar == null) {
                return Unit.f28062a;
            }
            C10301e1.this.m31742d().m31762p(C8907u2.f.m36506i(fVar, new C8907u2.f.InterfaceC14187f.ReadyToSubmit(((C8907u2.f.InterfaceC14187f.UploadFiles) this.f38914v).getDocumentId()), null, null, null, 14, null));
            return Unit.f28062a;
        }

        @Override // p638kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((f) create(interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10301e1(@NotNull C8907u2.Input initialProps, @NotNull C0703l0 savedStateHandle, @NotNull InterfaceC7468s imageLoader, @NotNull Context applicationContext, @NotNull C8828c documentCameraWorker, @NotNull C8923y2.b documentsSelectWorkerFactory, @NotNull C3204a.a documentCreateWorkerFactory, @NotNull C3208e.a documentLoadWorker, @NotNull C3206c.a documentFileUploadWorkerFactory, @NotNull C10090a.a documentFileDeleteWorkerFactory, @NotNull C3210g.a documentSubmitWorker, @NotNull C6664b navigationStateManager, @NotNull C3888c externalEventLogger, @NotNull TrackingEventsLogger trackingEventsLogger, @NotNull C6286i.a permissionRequestWorker, @NotNull final InterfaceC1021p0 coroutineScope) {
        super(initialProps, savedStateHandle, coroutineScope);
        Intrinsics.checkNotNullParameter(initialProps, "initialProps");
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(documentCameraWorker, "documentCameraWorker");
        Intrinsics.checkNotNullParameter(documentsSelectWorkerFactory, "documentsSelectWorkerFactory");
        Intrinsics.checkNotNullParameter(documentCreateWorkerFactory, "documentCreateWorkerFactory");
        Intrinsics.checkNotNullParameter(documentLoadWorker, "documentLoadWorker");
        Intrinsics.checkNotNullParameter(documentFileUploadWorkerFactory, "documentFileUploadWorkerFactory");
        Intrinsics.checkNotNullParameter(documentFileDeleteWorkerFactory, "documentFileDeleteWorkerFactory");
        Intrinsics.checkNotNullParameter(documentSubmitWorker, "documentSubmitWorker");
        Intrinsics.checkNotNullParameter(navigationStateManager, "navigationStateManager");
        Intrinsics.checkNotNullParameter(externalEventLogger, "externalEventLogger");
        Intrinsics.checkNotNullParameter(trackingEventsLogger, "trackingEventsLogger");
        Intrinsics.checkNotNullParameter(permissionRequestWorker, "permissionRequestWorker");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.savedStateHandle = savedStateHandle;
        this.imageLoader = imageLoader;
        this.applicationContext = applicationContext;
        this.documentCameraWorker = documentCameraWorker;
        this.documentsSelectWorkerFactory = documentsSelectWorkerFactory;
        this.documentCreateWorkerFactory = documentCreateWorkerFactory;
        this.documentLoadWorker = documentLoadWorker;
        this.documentFileUploadWorkerFactory = documentFileUploadWorkerFactory;
        this.documentFileDeleteWorkerFactory = documentFileDeleteWorkerFactory;
        this.documentSubmitWorker = documentSubmitWorker;
        this.navigationStateManager = navigationStateManager;
        this.externalEventLogger = externalEventLogger;
        this.trackingEventsLogger = trackingEventsLogger;
        this.permissionRequestWorker = permissionRequestWorker;
        if (m31742d().m31756i() == null) {
            m31742d().m31762p(m41292k0(m31740b().getValue()));
        }
        m31742d().m31761o(new Function1() { // from class: qo.l
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10301e1.m41243Z(coroutineScope, this, (C8907u2.f) obj);
            }
        });
        C0997k.m5804d(coroutineScope, C0979g1.m5664d(), null, new b(null), 2, null);
    }

    /* JADX INFO: renamed from: A0 */
    public static final Unit m41197A0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.e.f33843a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: B0 */
    public static final Unit m41199B0(AbstractC8838e.Remote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: C0 */
    public static final Unit m41201C0() {
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: D0 */
    public static final Unit m41203D0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: E0 */
    public static final Unit m41205E0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.C14184a.f33839a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: F0 */
    public static final Unit m41207F0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.d.f33842a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: G0 */
    public static final Unit m41209G0(C10301e1 c10301e1, C3210g.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.m30301c(it, C3210g.b.C14017b.f13099a)) {
            c10301e1.m31743e(C8907u2.c.d.f33883a);
        } else {
            if (!(it instanceof C3210g.b.Error)) {
                throw new C13944l();
            }
            c10301e1.m31743e(new C8907u2.c.Errored(((C3210g.b.Error) it).getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: H0 */
    public static final Unit m41211H0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: I0 */
    public static final Unit m41213I0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.c.f33841a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: J0 */
    public static final Unit m41215J0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: K0 */
    public static final Unit m41217K0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: L0 */
    public static final Unit m41219L0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: M0 */
    public static final Unit m41221M0(C10301e1 c10301e1, C8907u2.f fVar, C6286i.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = d.f38907a[it.getPermissionState().getResult().ordinal()];
        if (i10 == 1) {
            C8828c c8828c = c10301e1.documentCameraWorker;
            String string = c10301e1.applicationContext.getString(C6910g.f27258b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c10301e1.m31742d().m31762p(c8828c.m36222e(string) ? fVar.m36507a(C8907u2.f.a.CameraRunning) : fVar.m36507a(C8907u2.f.a.None));
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new C13944l();
            }
            c10301e1.m31742d().m31762p(fVar.m36507a(C8907u2.f.a.None));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: N0 */
    public static final Unit m41223N0(C10301e1 c10301e1, C3208e.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC7687h interfaceC7687hM31756i = c10301e1.m31742d().m31756i();
        C8907u2.f.ReviewCaptures reviewCaptures = interfaceC7687hM31756i instanceof C8907u2.f.ReviewCaptures ? (C8907u2.f.ReviewCaptures) interfaceC7687hM31756i : null;
        if (reviewCaptures == null) {
            return Unit.f28062a;
        }
        if (it instanceof C3208e.b.C14016b) {
            C7686g<C8907u2.f> c7686gM31742d = c10301e1.m31742d();
            C8907u2.f.InterfaceC14187f.ReadyToSubmit readyToSubmit = new C8907u2.f.InterfaceC14187f.ReadyToSubmit(reviewCaptures.getDocumentId());
            List<AbstractC8838e> listM16709a = ((C3208e.b.C14016b) it).m16709a();
            List<AbstractC8838e> listMo36512l = reviewCaptures.mo36512l();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo36512l) {
                if (obj instanceof AbstractC8838e.Local) {
                    arrayList.add(obj);
                }
            }
            c7686gM31742d.m31762p(C8907u2.f.ReviewCaptures.m36515p(reviewCaptures, CollectionsKt.m30052w0(listM16709a, arrayList), null, null, readyToSubmit, null, false, false, null, 214, null));
        } else {
            if (!(it instanceof C3208e.b.a)) {
                throw new C13944l();
            }
            c10301e1.m31743e(new C8907u2.c.Errored(((C3208e.b.a) it).getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: O0 */
    public static final Unit m41225O0(C10301e1 c10301e1, C8907u2.f fVar, C6286i.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = d.f38907a[it.getPermissionState().getResult().ordinal()];
        if (i10 == 1) {
            C8828c c8828c = c10301e1.documentCameraWorker;
            String string = c10301e1.applicationContext.getString(C6910g.f27258b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c10301e1.m31742d().m31762p(c8828c.m36222e(string) ? fVar.m36507a(C8907u2.f.a.CameraRunning) : fVar.m36507a(C8907u2.f.a.None));
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new C13944l();
            }
            c10301e1.m31742d().m31762p(fVar.m36507a(C8907u2.f.a.None));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: P0 */
    public static final Unit m41227P0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.c.f33841a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Q0 */
    public static final Unit m41229Q0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.g.f33846a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: R0 */
    public static final Unit m41231R0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.h.f33847a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: V0 */
    public static final Unit m41236V0(C10301e1 c10301e1, C8907u2.Input input, C8828c.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C8907u2.f fVar = (C8907u2.f) c10301e1.m31742d().m31756i();
        if (fVar == null) {
            return Unit.f28062a;
        }
        if (it instanceof C8828c.b.C14180b) {
            C7686g<C8907u2.f> c7686gM31742d = c10301e1.m31742d();
            C8907u2.f.InterfaceC14187f uploadState = fVar.getUploadState();
            C8907u2.f.a aVar = null;
            AbstractC8838e abstractC8838e = null;
            boolean z10 = false;
            boolean z11 = false;
            String str = null;
            c7686gM31742d.m31762p(new C8907u2.f.ReviewCapturesWithoutDocumentId(CollectionsKt.m30009H0(CollectionsKt.m30053x0(fVar.mo36512l(), new AbstractC8838e.Local(((C8828c.b.C14180b) it).getAbsoluteFilePath(), EnumC8818a.MANUAL, 0, 4, null)), input.getDocumentFileLimit()), fVar.getDocumentId(), aVar, uploadState, abstractC8838e, z10, z11, str, 244, null));
        } else {
            if (!Intrinsics.m30301c(it, C8828c.b.a.f33624a)) {
                throw new C13944l();
            }
            c10301e1.m31742d().m31762p(fVar.m36507a(C8907u2.f.a.None));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: W0 */
    public static final Unit m41238W0(C10301e1 c10301e1, C8907u2.Input input, C8907u2.f fVar, C8923y2.c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C8907u2.f fVar2 = (C8907u2.f) c10301e1.m31742d().m31756i();
        if (fVar2 == null) {
            return Unit.f28062a;
        }
        if (it instanceof C8923y2.c.Success) {
            C8907u2.f.a aVar = null;
            c10301e1.m31742d().m31762p(new C8907u2.f.ReviewCapturesWithoutDocumentId(CollectionsKt.m30009H0(CollectionsKt.m30052w0(fVar2.mo36512l(), C8819a0.m36214b(((C8923y2.c.Success) it).m36588a())), input.getDocumentFileLimit()), fVar2.getDocumentId(), aVar, fVar2.getUploadState(), null, false, false, null, 244, null));
        } else if (it instanceof C8923y2.c.Failure) {
            C8907u2.f.a aVar2 = null;
            c10301e1.m31742d().m31762p(new C8907u2.f.ReviewCapturesWithoutDocumentId(CollectionsKt.m30009H0(CollectionsKt.m30052w0(fVar2.mo36512l(), C8819a0.m36214b(((C8923y2.c.Failure) it).m36587a())), input.getDocumentFileLimit()), fVar2.getDocumentId(), aVar2, fVar2.getUploadState(), null, false, false, c10301e1.applicationContext.getString(C6910g.f27271m), 116, null));
        } else {
            if (!Intrinsics.m30301c(it, C8923y2.c.a.f34027a)) {
                throw new C13944l();
            }
            c10301e1.m31742d().m31762p(fVar.m36507a(C8907u2.f.a.None));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: X0 */
    public static final Unit m41240X0(C10301e1 c10301e1, C3204a.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C8907u2.f fVar = (C8907u2.f) c10301e1.m31742d().m31756i();
        if (fVar == null) {
            return Unit.f28062a;
        }
        if (it instanceof C3204a.b.C14012b) {
            C3204a.b.C14012b c14012b = (C3204a.b.C14012b) it;
            c10301e1.m31742d().m31762p(C8907u2.f.m36506i(fVar, new C8907u2.f.InterfaceC14187f.ReadyToSubmit(c14012b.getDocumentId()), c14012b.getDocumentId(), null, null, 12, null));
        } else {
            if (!(it instanceof C3204a.b.Error)) {
                throw new C13944l();
            }
            C3204a.b.Error error = (C3204a.b.Error) it;
            if (!error.getCause().isRecoverable()) {
                c10301e1.m31743e(new C8907u2.c.Errored(error.getCause()));
            }
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Y0 */
    public static final Unit m41242Y0(C10301e1 c10301e1, C8907u2.f.InterfaceC14187f interfaceC14187f, AbstractC8838e.Local local, C8907u2.Input input, Object obj) {
        C8907u2.f.InterfaceC14187f uploadFiles;
        C8907u2.f.InterfaceC14187f readyToSubmit;
        C8907u2.f fVar = (C8907u2.f) c10301e1.m31742d().m31756i();
        if (fVar == null) {
            return Unit.f28062a;
        }
        if (obj instanceof C3206c.b.d) {
            List<AbstractC8838e> listMo36512l = fVar.mo36512l();
            ArrayList arrayList = new ArrayList(C7222q.m30228u(listMo36512l, 10));
            for (Parcelable parcelableM16690a : listMo36512l) {
                C3206c.b.d dVar = (C3206c.b.d) obj;
                if (Intrinsics.m30301c(parcelableM16690a, dVar.getOldLocalDocument())) {
                    parcelableM16690a = dVar.getNewRemoteDocument();
                }
                arrayList.add(parcelableM16690a);
            }
            if (arrayList.isEmpty()) {
                readyToSubmit = new C8907u2.f.InterfaceC14187f.ReadyToSubmit(((C8907u2.f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                break;
            }
            int size = arrayList.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    readyToSubmit = new C8907u2.f.InterfaceC14187f.ReadyToSubmit(((C8907u2.f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                    break;
                }
                Object obj2 = arrayList.get(i10);
                i10++;
                if (((AbstractC8838e) obj2) instanceof AbstractC8838e.Local) {
                    readyToSubmit = new C8907u2.f.InterfaceC14187f.UploadFiles(((C8907u2.f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                    break;
                }
            }
            c10301e1.m31742d().m31762p(C8907u2.f.m36506i(fVar, readyToSubmit, null, arrayList, null, 10, null));
        } else if (obj instanceof C3206c.b.c) {
            List<AbstractC8838e> listMo36512l2 = fVar.mo36512l();
            ArrayList arrayList2 = new ArrayList(C7222q.m30228u(listMo36512l2, 10));
            for (Parcelable parcelableM36227f : listMo36512l2) {
                if ((parcelableM36227f instanceof AbstractC8838e.Local) && Intrinsics.m30301c(parcelableM36227f, local)) {
                    parcelableM36227f = AbstractC8838e.Local.m36227f((AbstractC8838e.Local) parcelableM36227f, null, null, ((C3206c.b.c) obj).getProgressPercentage(), 3, null);
                }
                arrayList2.add(parcelableM36227f);
            }
            c10301e1.m31742d().m31762p(C8907u2.f.m36506i(fVar, fVar.getUploadState(), null, arrayList2, null, 10, null));
        } else if (obj instanceof C3206c.b.a) {
            List listV0 = CollectionsKt.m30051v0(fVar.mo36512l(), local);
            List list = listV0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        uploadFiles = new C8907u2.f.InterfaceC14187f.ReadyToSubmit(((C8907u2.f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                        break;
                    }
                    if (((AbstractC8838e) it.next()) instanceof AbstractC8838e.Local) {
                        uploadFiles = new C8907u2.f.InterfaceC14187f.UploadFiles(((C8907u2.f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                        break;
                    }
                }
            } else {
                uploadFiles = new C8907u2.f.InterfaceC14187f.ReadyToSubmit(((C8907u2.f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId());
                break;
            }
            C8907u2.f.InterfaceC14187f interfaceC14187f2 = uploadFiles;
            C3206c.b.a aVar = (C3206c.b.a) obj;
            AbstractC8838e abstractC8838e = null;
            c10301e1.m31742d().m31762p(new C8907u2.f.ReviewCaptures(listV0, ((C8907u2.f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId(), C8907u2.f.a.None, interfaceC14187f2, abstractC8838e, aVar.getCause() instanceof GenericFileUploadErrorResponse.DocumentErrorResponse.FileLimitExceededError, false, C8819a0.m36215c(aVar.getCause(), c10301e1.applicationContext, input), 80, null));
        } else if (obj instanceof C3206c.b.C14013b) {
            c10301e1.m31743e(new C8907u2.c.Errored(((C3206c.b.C14013b) obj).getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z */
    public static final Unit m41243Z(InterfaceC1021p0 interfaceC1021p0, C10301e1 c10301e1, C8907u2.f fVar) {
        if (fVar == null) {
            return Unit.f28062a;
        }
        C0997k.m5804d(interfaceC1021p0, C0979g1.m5664d(), null, c10301e1.new a(fVar, null), 2, null);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: Z0 */
    public static final Unit m41244Z0(C10301e1 c10301e1, AbstractC8838e.Remote remote, C8907u2.f.InterfaceC14187f interfaceC14187f, C10090a.b response) {
        C8907u2.f.InterfaceC14187f uploadFiles;
        Intrinsics.checkNotNullParameter(response, "response");
        InterfaceC7687h interfaceC7687hM31756i = c10301e1.m31742d().m31756i();
        C8907u2.f.ReviewCaptures reviewCaptures = interfaceC7687hM31756i instanceof C8907u2.f.ReviewCaptures ? (C8907u2.f.ReviewCaptures) interfaceC7687hM31756i : null;
        if (reviewCaptures == null) {
            return Unit.f28062a;
        }
        List listV0 = CollectionsKt.m30051v0(reviewCaptures.mo36512l(), remote);
        List list = listV0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    uploadFiles = new C8907u2.f.InterfaceC14187f.ReadyToSubmit(((C8907u2.f.InterfaceC14187f.DeleteFiles) interfaceC14187f).getDocumentId());
                    break;
                }
                if (((AbstractC8838e) it.next()) instanceof AbstractC8838e.Local) {
                    uploadFiles = new C8907u2.f.InterfaceC14187f.UploadFiles(((C8907u2.f.InterfaceC14187f.DeleteFiles) interfaceC14187f).getDocumentId());
                    break;
                }
            }
        } else {
            uploadFiles = new C8907u2.f.InterfaceC14187f.ReadyToSubmit(((C8907u2.f.InterfaceC14187f.DeleteFiles) interfaceC14187f).getDocumentId());
            break;
        }
        C8907u2.f.InterfaceC14187f interfaceC14187f2 = uploadFiles;
        if (response instanceof C10090a.b.C14205b) {
            c10301e1.m31742d().m31762p(C8907u2.f.ReviewCaptures.m36515p(reviewCaptures, listV0, null, null, interfaceC14187f2, null, false, false, null, 230, null));
        } else {
            if (!(response instanceof C10090a.b.Error)) {
                throw new C13944l();
            }
            c10301e1.m31743e(new C8907u2.c.Errored(((C10090a.b.Error) response).getCause()));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: d0 */
    public static final Unit m41246d0(C10301e1 c10301e1, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.g.f33846a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: e0 */
    public static final Unit m41247e0(C10301e1 c10301e1, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.h.f33847a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: f0 */
    public static final Unit m41248f0(C10301e1 c10301e1, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.j.f33849a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: g0 */
    public static final Unit m41250g0(C10301e1 c10301e1, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.e.f33843a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: h0 */
    public static final Unit m41252h0(C10301e1 c10301e1, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.g.f33846a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: i0 */
    public static final Unit m41254i0(C10301e1 c10301e1, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.h.f33847a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: j0 */
    public static final Unit m41256j0(C10301e1 c10301e1, InterfaceC10529x5 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.j.f33849a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: m0 */
    public static final Unit m41260m0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.C14184a.f33839a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: n0 */
    public static final Unit m41262n0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.j.f33849a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: o0 */
    public static final Unit m41264o0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.e.f33843a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: p0 */
    public static final Unit m41266p0(C10301e1 c10301e1, C8907u2.f fVar, AbstractC8838e.Remote document) {
        Intrinsics.checkNotNullParameter(document, "document");
        c10301e1.m41287S0(c10301e1.m31742d(), new C8907u2.a.RemoveDocument(((C8907u2.f.ReviewCaptures) fVar).getDocumentId(), document));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: q0 */
    public static final Unit m41268q0(C10301e1 c10301e1, C8907u2.f fVar) {
        c10301e1.m41287S0(c10301e1.m31742d(), new C8907u2.a.Submit(((C8907u2.f.ReviewCaptures) fVar).getDocumentId()));
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: r0 */
    public static final Unit m41270r0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: s0 */
    public static final Unit m41272s0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.C14184a.f33839a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: t0 */
    public static final Unit m41274t0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.d.f33842a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: u0 */
    public static final Unit m41276u0(C10301e1 c10301e1, C8907u2.f fVar, C6286i.b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = d.f38907a[it.getPermissionState().getResult().ordinal()];
        if (i10 == 1) {
            C8828c c8828c = c10301e1.documentCameraWorker;
            String string = c10301e1.applicationContext.getString(C6910g.f27258b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c10301e1.m31742d().m31762p(c8828c.m36222e(string) ? fVar.m36507a(C8907u2.f.a.CameraRunning) : fVar.m36507a(C8907u2.f.a.None));
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new C13944l();
            }
            c10301e1.m31742d().m31762p(fVar.m36507a(C8907u2.f.a.None));
        }
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: v0 */
    public static final Unit m41278v0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.c.f33841a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: w0 */
    public static final Unit m41280w0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.g.f33846a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: x0 */
    public static final Unit m41282x0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.b.f33840a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: y0 */
    public static final Unit m41284y0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.h.f33847a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: z0 */
    public static final Unit m41286z0(C10301e1 c10301e1) {
        c10301e1.m41287S0(c10301e1.m31742d(), C8907u2.a.j.f33849a);
        return Unit.f28062a;
    }

    /* JADX INFO: renamed from: S0 */
    public final void m41287S0(C7686g<C8907u2.f> c7686g, C8907u2.a aVar) {
        C8907u2.f fVar = (C8907u2.f) c7686g.m31756i();
        if (fVar == null) {
            return;
        }
        if (Intrinsics.m30301c(aVar, C8907u2.a.b.f33840a)) {
            m31743e(C8907u2.c.b.f33881a);
            return;
        }
        if (Intrinsics.m30301c(aVar, C8907u2.a.C14184a.f33839a)) {
            m31743e(C8907u2.c.a.f33880a);
            return;
        }
        if (Intrinsics.m30301c(aVar, C8907u2.a.g.f33846a)) {
            c7686g.m31762p(fVar.m36507a(C8907u2.f.a.SelectFileFromDocuments).m36508f(false));
            return;
        }
        if (Intrinsics.m30301c(aVar, C8907u2.a.h.f33847a)) {
            c7686g.m31762p(fVar.m36507a(C8907u2.f.a.SelectImageFromPhotoLibrary).m36508f(false));
            return;
        }
        if (Intrinsics.m30301c(aVar, C8907u2.a.j.f33849a)) {
            c7686g.m31762p(fVar.m36507a(C8907u2.f.a.CheckCameraPermissions).m36508f(false));
            return;
        }
        if (Intrinsics.m30301c(aVar, C8907u2.a.e.f33843a)) {
            c7686g.m31762p(fVar.m36508f(true));
            return;
        }
        if (Intrinsics.m30301c(aVar, C8907u2.a.c.f33841a)) {
            c7686g.m31762p(fVar.m36508f(false));
            return;
        }
        if (aVar instanceof C8907u2.a.RemoveDocument) {
            if (fVar instanceof C8907u2.f.ReviewCaptures) {
                C8907u2.a.RemoveDocument removeDocument = (C8907u2.a.RemoveDocument) aVar;
                c7686g.m31762p(C8907u2.f.m36506i(fVar, new C8907u2.f.InterfaceC14187f.DeleteFiles(removeDocument.getDocumentId()), null, null, removeDocument.getDocument(), 6, null));
                return;
            }
            return;
        }
        if (Intrinsics.m30301c(aVar, C8907u2.a.d.f33842a)) {
            if (fVar instanceof C8907u2.f.ReviewCaptures) {
                c7686g.m31762p(C8907u2.f.ReviewCaptures.m36515p((C8907u2.f.ReviewCaptures) fVar, null, null, null, null, null, false, false, null, 127, null));
            }
        } else {
            if (!(aVar instanceof C8907u2.a.Submit)) {
                throw new C13944l();
            }
            C8907u2.a.Submit submit = (C8907u2.a.Submit) aVar;
            c7686g.m31762p(new C8907u2.f.UploadDocument(fVar.mo36512l(), submit.getDocumentId(), new C8907u2.f.InterfaceC14187f.ReadyToSubmit(submit.getDocumentId()), null, 8, null));
        }
    }

    /* JADX INFO: renamed from: T0 */
    public final void m41288T0(C8907u2.f.a aVar, final C8907u2.Input input, final C8907u2.f fVar) {
        int i10 = d.f38908b[aVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return;
        }
        if (i10 == 3) {
            m31742d().m31760n(this.documentCameraWorker, new Function1() { // from class: qo.p0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C10301e1.m41236V0(this.f38986a, input, (C8828c.b) obj);
                }
            });
        } else {
            if (i10 != 4 && i10 != 5) {
                throw new C13944l();
            }
            m31742d().m31760n(fVar.getCaptureState() == C8907u2.f.a.SelectFileFromDocuments ? this.documentsSelectWorkerFactory.m36585c() : this.documentsSelectWorkerFactory.m36586e(), new Function1() { // from class: qo.q0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C10301e1.m41238W0(this.f38989a, input, fVar, (C8923y2.c) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: U0 */
    public final void m41289U0(final C8907u2.f.InterfaceC14187f interfaceC14187f, final C8907u2.Input input, C8907u2.f fVar) {
        if (Intrinsics.m30301c(interfaceC14187f, C8907u2.f.InterfaceC14187f.a.f33961a)) {
            if (fVar.getDocumentId() != null) {
                return;
            }
            m31742d().m31760n(this.documentCreateWorkerFactory.m16668a(input.getSessionToken(), input.getKind(), input.getFieldKeyDocument(), input.getDocumentFileLimit()), new Function1() { // from class: qo.r0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C10301e1.m41240X0(this.f38992a, (C3204a.b) obj);
                }
            });
            return;
        }
        if (!(interfaceC14187f instanceof C8907u2.f.InterfaceC14187f.UploadFiles)) {
            if (!(interfaceC14187f instanceof C8907u2.f.InterfaceC14187f.DeleteFiles)) {
                if (!(interfaceC14187f instanceof C8907u2.f.InterfaceC14187f.ReadyToSubmit)) {
                    throw new C13944l();
                }
                return;
            } else {
                if (fVar instanceof C8907u2.f.ReviewCaptures) {
                    C8907u2.f.ReviewCaptures reviewCaptures = (C8907u2.f.ReviewCaptures) fVar;
                    AbstractC8838e documentFileToDelete = reviewCaptures.getDocumentFileToDelete();
                    final AbstractC8838e.Remote remote = documentFileToDelete instanceof AbstractC8838e.Remote ? (AbstractC8838e.Remote) documentFileToDelete : null;
                    if (remote == null) {
                        return;
                    }
                    m31742d().m31760n(this.documentFileDeleteWorkerFactory.m40259a(input.getSessionToken(), reviewCaptures.getDocumentId(), remote), new Function1() { // from class: qo.u0
                        @Override // p638kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C10301e1.m41244Z0(this.f39001a, remote, interfaceC14187f, (C10090a.b) obj);
                        }
                    });
                    return;
                }
                return;
            }
        }
        List<AbstractC8838e> listMo36512l = fVar.mo36512l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo36512l) {
            if (obj instanceof AbstractC8838e.Local) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            m31742d().m31759m("upload_complete", new f(interfaceC14187f, null));
            return;
        }
        for (final AbstractC8838e.Local local : CollectionsKt.m30009H0(arrayList, 3)) {
            C7686g<C8907u2.f> c7686gM31742d = m31742d();
            C3206c.a aVar = this.documentFileUploadWorkerFactory;
            String sessionToken = input.getSessionToken();
            String documentId = ((C8907u2.f.InterfaceC14187f.UploadFiles) interfaceC14187f).getDocumentId();
            boolean z10 = true;
            if (input.getDocumentFileLimit() != 1) {
                z10 = false;
            }
            c7686gM31742d.m31760n(C7688i.m31768a(aVar.m16686a(sessionToken, documentId, local, z10), local.getAbsoluteFilePath()), new Function1() { // from class: qo.t0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C10301e1.m41242Y0(this.f38996a, interfaceC14187f, local, input, obj2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> m41290b0(C8912w c8912w) {
        return new InterfaceC9767c.a().m39126a(c8912w.getSelectDocumentButton(), new Function1() { // from class: qo.l0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10301e1.m41246d0(this.f38978a, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8912w.getSelectPhotoButton(), new Function1() { // from class: qo.m0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10301e1.m41247e0(this.f38980a, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8912w.getTakePhotoButton(), new Function1() { // from class: qo.n0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10301e1.m41248f0(this.f38982a, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8912w.getLaunchUploadOptionsButton(), new Function1() { // from class: qo.o0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10301e1.m41250g0(this.f38984a, (InterfaceC10529x5) obj);
            }
        }).m39127b();
    }

    /* JADX INFO: renamed from: c0 */
    public final List<Pair<String, Function1<InterfaceC10529x5, Unit>>> m41291c0(C8847f3 c8847f3) {
        return new InterfaceC9767c.a().m39126a(c8847f3.getSelectDocumentButton(), new Function1() { // from class: qo.v0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10301e1.m41252h0(this.f39005a, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8847f3.getSelectPhotoButton(), new Function1() { // from class: qo.w0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10301e1.m41254i0(this.f39007a, (InterfaceC10529x5) obj);
            }
        }).m39126a(c8847f3.getTakePhotoButton(), new Function1() { // from class: qo.x0
            @Override // p638kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C10301e1.m41256j0(this.f39009a, (InterfaceC10529x5) obj);
            }
        }).m39127b();
    }

    @NotNull
    /* JADX INFO: renamed from: k0 */
    public final C8907u2.f m41292k0(@NotNull C8907u2.Input props) {
        Intrinsics.checkNotNullParameter(props, "props");
        C8907u2.e startPage = props.getStartPage();
        if (Intrinsics.m30301c(startPage, C8907u2.e.a.f33924a)) {
            return new C8907u2.f.Start(null, null, props.getDocumentId(), false, 11, null);
        }
        if (!(startPage instanceof C8907u2.e.Review)) {
            throw new C13944l();
        }
        return new C8907u2.f.ReviewCaptures(C7220p.m30215k(), ((C8907u2.e.Review) props.getStartPage()).getDocumentId(), null, null, null, true, false, null, 220, null);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m41293l0(C8907u2.Input renderProps, final C8907u2.f renderState) {
        C8907u2.d bVar;
        C6664b.m28160d(this.navigationStateManager, renderProps.getBackStepEnabled(), renderProps.getCancelButtonEnabled(), !(renderState instanceof C8907u2.f.UploadDocument), false, 8, null);
        m41288T0(renderState.getCaptureState(), renderProps, renderState);
        m41289U0(renderState.getUploadState(), renderProps, renderState);
        C8819a0.m36213a(this.externalEventLogger, this.trackingEventsLogger, renderProps, renderState);
        if (renderState instanceof C8907u2.f.Start) {
            C8907u2.f.Start start = (C8907u2.f.Start) renderState;
            bVar = new C8860j(C9768d.m39128a(renderProps.getPages().getDocumentStartPage()), m41290b0(renderProps.getPages().getDocumentStartPage()), this.navigationStateManager.m28161b(), new Function0() { // from class: qo.w
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41260m0(this.f39006a);
                }
            }, new Function0() { // from class: qo.o
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41282x0(this.f38983a);
                }
            }, start.getShouldShowUploadOptionsDialog() ? C9786v.f36872a.m39172j(C9768d.m39128a(renderProps.getPages().getUploadOptionsDialog()), m41291c0(renderProps.getPages().getUploadOptionsDialog()), new Function0() { // from class: qo.a0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41213I0(this.f38874a);
                }
            }, renderProps.getPages().getUploadOptionsDialog().getCancelButton()) : null, renderProps.getPromptPageNavBarTitle(), renderProps.getStyles());
            if (start.getCaptureState() == C8907u2.f.a.CheckCameraPermissions) {
                C7686g<C8907u2.f> c7686gM31742d = m31742d();
                C6286i.a aVar = this.permissionRequestWorker;
                EnumC5381n0 enumC5381n0 = EnumC5381n0.Camera;
                String permissionsTitle = renderProps.getPermissionsTitle();
                String str = permissionsTitle == null ? BuildConfig.FLAVOR : permissionsTitle;
                String permissionsRationale = renderProps.getPermissionsRationale();
                if (permissionsRationale == null) {
                    permissionsRationale = this.applicationContext.getString(C6910g.f27264f);
                    Intrinsics.checkNotNullExpressionValue(permissionsRationale, "getString(...)");
                }
                String str2 = permissionsRationale;
                Context context = this.applicationContext;
                String string = context.getString(C6910g.f27263e, C12928g.m49497b(context));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c7686gM31742d.m31760n(aVar.mo27187a(new C5382n1.Props(enumC5381n0, false, str, str2, string, renderProps.getPermissionsModalPositiveButton(), renderProps.getPermissionsModalNegativeButton(), null, null, null, renderProps.getStyles(), 898, null)), new Function1() { // from class: qo.d0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C10301e1.m41221M0(this.f38883a, renderState, (C6286i.b) obj);
                    }
                });
            }
        } else if (renderState instanceof C8907u2.f.ReviewCaptures) {
            C8907u2.f.ReviewCaptures reviewCaptures = (C8907u2.f.ReviewCaptures) renderState;
            if (reviewCaptures.getShouldLoadDocuments()) {
                m31742d().m31760n(this.documentLoadWorker.m16707a(renderProps.getSessionToken(), reviewCaptures.getDocumentId()), new Function1() { // from class: qo.e0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C10301e1.m41223N0(this.f38886a, (C3208e.b) obj);
                    }
                });
            }
            if (reviewCaptures.getCaptureState() == C8907u2.f.a.CheckCameraPermissions) {
                C7686g<C8907u2.f> c7686gM31742d2 = m31742d();
                C6286i.a aVar2 = this.permissionRequestWorker;
                EnumC5381n0 enumC5381n1 = EnumC5381n0.Camera;
                String permissionsTitle2 = renderProps.getPermissionsTitle();
                String str3 = permissionsTitle2 == null ? BuildConfig.FLAVOR : permissionsTitle2;
                String permissionsRationale2 = renderProps.getPermissionsRationale();
                if (permissionsRationale2 == null) {
                    permissionsRationale2 = this.applicationContext.getString(C6910g.f27264f);
                    Intrinsics.checkNotNullExpressionValue(permissionsRationale2, "getString(...)");
                }
                String str4 = permissionsRationale2;
                Context context2 = this.applicationContext;
                String string2 = context2.getString(C6910g.f27263e, C12928g.m49497b(context2));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c7686gM31742d2.m31760n(aVar2.mo27187a(new C5382n1.Props(enumC5381n1, false, str3, str4, string2, renderProps.getPermissionsModalPositiveButton(), renderProps.getPermissionsModalNegativeButton(), null, null, null, renderProps.getStyles(), 898, null)), new Function1() { // from class: qo.f0
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C10301e1.m41225O0(this.f38915a, renderState, (C6286i.b) obj);
                    }
                });
            }
            bVar = new C8907u2.d.ReviewCaptures(this.imageLoader, renderProps.getPromptTitle(), renderProps.getPromptDescription(), renderProps.getDisclaimer(), renderProps.getSubmitButtonText(), reviewCaptures.mo36512l(), this.navigationStateManager.m28161b(), new Function0() { // from class: qo.i0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41229Q0(this.f38971a);
                }
            }, new Function0() { // from class: qo.j0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41231R0(this.f38973a);
                }
            }, new Function0() { // from class: qo.k0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41262n0(this.f38975a);
                }
            }, new Function0() { // from class: qo.h0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41264o0(this.f38966a);
                }
            }, new Function1() { // from class: qo.s0
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C10301e1.m41266p0(this.f38993a, renderState, (AbstractC8838e.Remote) obj);
                }
            }, new Function0() { // from class: qo.y0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41268q0(this.f39011a, renderState);
                }
            }, new Function0() { // from class: qo.z0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41270r0(this.f39014a);
                }
            }, new Function0() { // from class: qo.a1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41272s0(this.f38875a);
                }
            }, reviewCaptures.getShouldLoadDocuments(), reviewCaptures.mo36512l().size() < renderProps.getDocumentFileLimit(), !reviewCaptures.mo36512l().isEmpty() && Intrinsics.m30301c(reviewCaptures.getUploadState(), new C8907u2.f.InterfaceC14187f.ReadyToSubmit(reviewCaptures.getDocumentId())), reviewCaptures.getError(), new Function0() { // from class: qo.b1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41274t0(this.f38878a);
                }
            }, renderProps.getStyles(), renderProps.getCheckPageNavBarTitle(), reviewCaptures.getShouldShowUploadOptionsDialog() ? C9786v.f36872a.m39172j(C9768d.m39128a(renderProps.getPages().getUploadOptionsDialog()), m41291c0(renderProps.getPages().getUploadOptionsDialog()), new Function0() { // from class: qo.g0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41227P0(this.f38963a);
                }
            }, renderProps.getPages().getUploadOptionsDialog().getCancelButton()) : null);
        } else if (renderState instanceof C8907u2.f.ReviewCapturesWithoutDocumentId) {
            C8907u2.f.ReviewCapturesWithoutDocumentId reviewCapturesWithoutDocumentId = (C8907u2.f.ReviewCapturesWithoutDocumentId) renderState;
            String documentId = reviewCapturesWithoutDocumentId.getDocumentId();
            if (documentId != null) {
                m31742d().m31759m(documentId, new e(documentId, null));
            }
            if (reviewCapturesWithoutDocumentId.getCaptureState() == C8907u2.f.a.CheckCameraPermissions) {
                C7686g<C8907u2.f> c7686gM31742d3 = m31742d();
                C6286i.a aVar3 = this.permissionRequestWorker;
                EnumC5381n0 enumC5381n2 = EnumC5381n0.Camera;
                String permissionsTitle3 = renderProps.getPermissionsTitle();
                String str5 = permissionsTitle3 == null ? BuildConfig.FLAVOR : permissionsTitle3;
                String permissionsRationale3 = renderProps.getPermissionsRationale();
                if (permissionsRationale3 == null) {
                    permissionsRationale3 = this.applicationContext.getString(C6910g.f27264f);
                    Intrinsics.checkNotNullExpressionValue(permissionsRationale3, "getString(...)");
                }
                String str6 = permissionsRationale3;
                Context context3 = this.applicationContext;
                String string3 = context3.getString(C6910g.f27263e, C12928g.m49497b(context3));
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                c7686gM31742d3.m31760n(aVar3.mo27187a(new C5382n1.Props(enumC5381n2, false, str5, str6, string3, renderProps.getPermissionsModalPositiveButton(), renderProps.getPermissionsModalNegativeButton(), null, null, null, renderProps.getStyles(), 898, null)), new Function1() { // from class: qo.c1
                    @Override // p638kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C10301e1.m41276u0(this.f38881a, renderState, (C6286i.b) obj);
                    }
                });
            }
            bVar = new C8907u2.d.ReviewCaptures(this.imageLoader, renderProps.getPromptTitle(), renderProps.getPromptDescription(), renderProps.getDisclaimer(), renderProps.getSubmitButtonText(), reviewCapturesWithoutDocumentId.mo36512l(), this.navigationStateManager.m28161b(), new Function0() { // from class: qo.m
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41280w0(this.f38979a);
                }
            }, new Function0() { // from class: qo.n
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41284y0(this.f38981a);
                }
            }, new Function0() { // from class: qo.p
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41286z0(this.f38985a);
                }
            }, new Function0() { // from class: qo.q
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41197A0(this.f38988a);
                }
            }, new Function1() { // from class: qo.r
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C10301e1.m41199B0((AbstractC8838e.Remote) obj);
                }
            }, new Function0() { // from class: qo.s
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41201C0();
                }
            }, new Function0() { // from class: qo.t
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41203D0(this.f38995a);
                }
            }, new Function0() { // from class: qo.u
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41205E0(this.f39000a);
                }
            }, reviewCapturesWithoutDocumentId.getReloadingFromPreviousSession(), reviewCapturesWithoutDocumentId.mo36512l().size() < renderProps.getDocumentFileLimit(), false, reviewCapturesWithoutDocumentId.getError(), new Function0() { // from class: qo.v
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41207F0(this.f39004a);
                }
            }, renderProps.getStyles(), renderProps.getCheckPageNavBarTitle(), reviewCapturesWithoutDocumentId.getShouldShowUploadOptionsDialog() ? C9786v.f36872a.m39172j(C9768d.m39128a(renderProps.getPages().getUploadOptionsDialog()), m41291c0(renderProps.getPages().getUploadOptionsDialog()), new Function0() { // from class: qo.d1
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41278v0(this.f38885a);
                }
            }, renderProps.getPages().getUploadOptionsDialog().getCancelButton()) : null);
        } else {
            if (!(renderState instanceof C8907u2.f.UploadDocument)) {
                throw new C13944l();
            }
            m31742d().m31760n(this.documentSubmitWorker.m16723a(renderProps.getSessionToken(), renderProps.getInquiryId(), renderProps.getFromStep(), renderProps.getFromComponent(), ((C8907u2.f.UploadDocument) renderState).mo36512l()), new Function1() { // from class: qo.x
                @Override // p638kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C10301e1.m41209G0(this.f39008a, (C3210g.b) obj);
                }
            });
            C6664b.m28160d(this.navigationStateManager, false, false, false, false, 12, null);
            C9766b customPendingPage = renderProps.getCustomPendingPage();
            bVar = customPendingPage != null ? new C8907u2.d.b(C9768d.m39128a(customPendingPage), this.navigationStateManager.m28161b(), renderProps.getStyles(), new Function0() { // from class: qo.y
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41211H0(this.f39010a);
                }
            }, new Function0() { // from class: qo.z
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41215J0(this.f39013a);
                }
            }, renderProps.getPendingPageNavBarTitle(), null, 64, null) : new C8907u2.d.LoadingAnimation(renderProps.getPendingTitle(), renderProps.getPendingDescription(), this.navigationStateManager.m28161b(), new Function0() { // from class: qo.b0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41217K0(this.f38877a);
                }
            }, new Function0() { // from class: qo.c0
                @Override // p638kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C10301e1.m41219L0(this.f38880a);
                }
            }, renderProps.getStyles(), renderProps.getAssetConfig().getPendingPage(), renderProps.getPendingPageTextVerticalPosition(), renderProps.getPendingPageNavBarTitle(), null, Barcode.FORMAT_UPC_A, null);
        }
        m31741c().setValue(bVar);
    }
}
