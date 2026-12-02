package sn;

import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.InterfaceC0298d;
import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import eu.InterfaceC4681b;
import gu.AbstractC6016m;
import gu.InterfaceC6009f;
import nu.C9042a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C0992j;
import p019av.InterfaceC1021p0;
import p087dv.InterfaceC3909b0;
import p087dv.InterfaceC3919g0;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;
import p144g0.C5566u0;
import p483un.InterfaceC11809g;
import p538wn.InterfaceC12633a;
import p568xn.C12884d;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sn.b1 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005B\u001f\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010 \u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u001e\u0010*\u001a\u00020)2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040'H\u0096A¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010.¨\u0006/"}, m29992d2 = {"Lsn/b1;", "Lwn/a;", "Lg0/u0$a;", "Ldv/g0;", "Lxn/d;", "Lun/g;", "Lsn/f1;", "selfieProcessor", "Ldv/b0;", "resultFlow", "<init>", "(Lsn/f1;Ldv/b0;)V", BuildConfig.FLAVOR, "minFaceRatio", "maxFaceRatio", BuildConfig.FLAVOR, "analyzeLightConditions", BuildConfig.FLAVOR, "m", "(DDZ)V", "Lsn/f1$c;", "pose", "n", "(Lsn/f1$c;)V", "Landroidx/camera/core/d;", "imageProxy", "j", "(Landroidx/camera/core/d;)V", "Landroid/media/Image;", "image", BuildConfig.FLAVOR, "rotationDegrees", "i", "(Landroid/media/Image;I)V", "Landroid/graphics/Rect;", "rect", "previewRect", "b", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)V", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "a", "Lsn/f1;", "Ldv/b0;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11012b1 implements InterfaceC12633a, C5566u0.a, InterfaceC3919g0<C12884d>, InterfaceC11809g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C11024f1 selfieProcessor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3909b0<C12884d> resultFlow;

    /* JADX INFO: renamed from: sn.b1$a */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.SelfieDirectionFeed$analyze$1", m26366f = "SelfieDirectionFeed.kt", m26367l = {54}, m26368m = "invokeSuspend")
    public static final class a extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f40756t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C12884d f40758v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C12884d c12884d, InterfaceC4681b<? super a> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f40758v = c12884d;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11012b1.this.new a(this.f40758v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((a) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f40756t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3909b0 interfaceC3909b0 = C11012b1.this.resultFlow;
                C12884d c12884d = this.f40758v;
                this.f40756t = 1;
                if (interfaceC3909b0.emit(c12884d, this) == objM24843e) {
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

    /* JADX INFO: renamed from: sn.b1$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.SelfieDirectionFeed$analyze$2", m26366f = "SelfieDirectionFeed.kt", m26367l = {Barcode.FORMAT_EAN_8}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f40759t;

        /* JADX INFO: renamed from: v */
        public final /* synthetic */ C12884d f40761v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C12884d c12884d, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f40761v = c12884d;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return C11012b1.this.new b(this.f40761v, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            Object objM24843e = C5447c.m24843e();
            int i10 = this.f40759t;
            if (i10 == 0) {
                C13947o.m52701b(obj);
                InterfaceC3909b0 interfaceC3909b0 = C11012b1.this.resultFlow;
                C12884d c12884d = this.f40761v;
                this.f40759t = 1;
                if (interfaceC3909b0.emit(c12884d, this) == objM24843e) {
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

    public C11012b1(@NotNull C11024f1 selfieProcessor, @NotNull InterfaceC3909b0<C12884d> resultFlow) {
        Intrinsics.checkNotNullParameter(selfieProcessor, "selfieProcessor");
        Intrinsics.checkNotNullParameter(resultFlow, "resultFlow");
        this.selfieProcessor = selfieProcessor;
        this.resultFlow = resultFlow;
    }

    @Override // p538wn.InterfaceC12633a
    /* JADX INFO: renamed from: b */
    public void mo43389b(@NotNull Rect rect, @NotNull Rect previewRect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(previewRect, "previewRect");
        this.selfieProcessor.m43445w(rect, previewRect);
    }

    @Override // p087dv.InterfaceC3919g0, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super C12884d> interfaceC3922i, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        return this.resultFlow.collect(interfaceC3922i, interfaceC4681b);
    }

    @Override // p483un.InterfaceC11809g
    /* JADX INFO: renamed from: i */
    public void mo43390i(@NotNull Image image, int rotationDegrees) throws Exception {
        Intrinsics.checkNotNullParameter(image, "image");
        try {
            C12884d c12884dM43427d = this.selfieProcessor.m43427d(image, rotationDegrees);
            C9042a.m36932a(image, null);
            C0992j.m5717b(null, new b(c12884dM43427d, null), 1, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(image, th2);
                throw th3;
            }
        }
    }

    @Override // p144g0.C5566u0.a
    /* JADX INFO: renamed from: j */
    public void mo20266j(@NotNull InterfaceC0298d imageProxy) throws Exception {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        try {
            C12884d c12884dM43428e = this.selfieProcessor.m43428e(imageProxy);
            C9042a.m36932a(imageProxy, null);
            C0992j.m5717b(null, new a(c12884dM43428e, null), 1, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C9042a.m36932a(imageProxy, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m43391m(double minFaceRatio, double maxFaceRatio, boolean analyzeLightConditions) {
        this.selfieProcessor.m43443u(minFaceRatio, maxFaceRatio, analyzeLightConditions);
    }

    /* JADX INFO: renamed from: n */
    public final void m43392n(@NotNull C11024f1.c pose) {
        Intrinsics.checkNotNullParameter(pose, "pose");
        this.selfieProcessor.m43444v(pose);
    }
}
