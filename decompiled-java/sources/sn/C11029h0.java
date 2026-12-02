package sn;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.InterfaceC0298d;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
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
import p538wn.ViewfinderInfo;
import p634zt.C13944l;
import p634zt.C13946n;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.collections.C7220p;
import p638kotlin.collections.C7222q;
import p638kotlin.jvm.functions.Function2;
import p638kotlin.jvm.internal.C7250c0;
import p638kotlin.jvm.internal.C7279y;
import p638kotlin.jvm.internal.Intrinsics;
import tn.AbstractC11408a;
import tn.AbstractC11409b;
import tn.C11411d;
import tn.C11414g;
import tn.C11417j;
import tn.C11420m;
import tn.C11422o;
import tn.InterfaceC11412e;

/* JADX INFO: renamed from: sn.h0 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u00020\u0006B\u001d\b\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0007¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J+\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010'\u001a\u00020&2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020(0\rH\u0001¢\u0006\u0004\b*\u0010+J$\u0010/\u001a\u00020.2\u0012\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040,H\u0096A¢\u0006\u0004\b/\u00100J\u001e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\b1\u00102R \u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u00105R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00100\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0018\u0010=\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, m29992d2 = {"Lsn/h0;", "Lwn/a;", "Lg0/u0$a;", "Ldv/g0;", "Lzt/n;", "Lsn/w0;", "Lun/g;", "Ldv/b0;", "resultFlow", "<init>", "(Ldv/b0;)V", "Lsn/w0$c;", "side", BuildConfig.FLAVOR, "Lsn/e;", "rules", "Ltn/e;", "passiveAnalyzers", BuildConfig.FLAVOR, "analyzeViewfinderRegionOnly", BuildConfig.FLAVOR, "o", "(Lsn/w0$c;Ljava/util/List;Ljava/util/List;Z)V", "Landroid/graphics/Rect;", "rect", "previewRect", "b", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)V", "Landroidx/camera/core/d;", "imageProxy", "j", "(Landroidx/camera/core/d;)V", "Landroid/media/Image;", "image", BuildConfig.FLAVOR, "rotationDegrees", "i", "(Landroid/media/Image;I)V", "Lsn/l0;", "imageToAnalyze", "Lsn/b;", "analyzerResults", "p", "(Lsn/l0;Ljava/util/List;)Ljava/lang/Object;", "Ldv/i;", "collector", BuildConfig.FLAVOR, "collect", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "n", "(Lsn/l0;Leu/b;)Ljava/lang/Object;", "a", "Ldv/b0;", "Lsn/w0$c;", "c", "Ljava/util/List;", "analyzers", "d", "Lwn/c;", "e", "Lwn/c;", "viewfinderInfo", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11029h0 implements InterfaceC12633a, C5566u0.a, InterfaceC3919g0<C13946n<? extends InterfaceC11063w0>>, InterfaceC11809g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3909b0<C13946n<InterfaceC11063w0>> resultFlow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public InterfaceC11063w0.c side;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public List<? extends InterfaceC11412e> analyzers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public List<? extends InterfaceC11412e> passiveAnalyzers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public ViewfinderInfo viewfinderInfo;

    /* JADX INFO: renamed from: sn.h0$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.GovernmentIdFeed", m26366f = "GovernmentIdFeed.kt", m26367l = {92, 98}, m26368m = "analyze-gIAlu-s")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: A */
        public Object f40825A;

        /* JADX INFO: renamed from: B */
        public Object f40826B;

        /* JADX INFO: renamed from: C */
        public Object f40827C;

        /* JADX INFO: renamed from: D */
        public Object f40828D;

        /* JADX INFO: renamed from: E */
        public int f40829E;

        /* JADX INFO: renamed from: F */
        public int f40830F;

        /* JADX INFO: renamed from: G */
        public /* synthetic */ Object f40831G;

        /* JADX INFO: renamed from: I */
        public int f40833I;

        /* JADX INFO: renamed from: t */
        public Object f40834t;

        /* JADX INFO: renamed from: u */
        public Object f40835u;

        /* JADX INFO: renamed from: v */
        public Object f40836v;

        /* JADX INFO: renamed from: w */
        public Object f40837w;

        /* JADX INFO: renamed from: x */
        public Object f40838x;

        /* JADX INFO: renamed from: y */
        public Object f40839y;

        /* JADX INFO: renamed from: z */
        public Object f40840z;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f40831G = obj;
            this.f40833I |= Integer.MIN_VALUE;
            Object objM43465n = C11029h0.this.m43465n(null, this);
            return objM43465n == C5447c.m24843e() ? objM43465n : C13946n.m52690a(objM43465n);
        }
    }

    /* JADX INFO: renamed from: sn.h0$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.GovernmentIdFeed$analyze$4", m26366f = "GovernmentIdFeed.kt", m26367l = {112, 114}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f40841t;

        /* JADX INFO: renamed from: u */
        public Object f40842u;

        /* JADX INFO: renamed from: v */
        public int f40843v;

        /* JADX INFO: renamed from: w */
        public int f40844w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ InterfaceC0298d f40845x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C11029h0 f40846y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC0298d interfaceC0298d, C11029h0 c11029h0, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f40845x = interfaceC0298d;
            this.f40846y = c11029h0;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f40845x, this.f40846y, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
        
            if (r1.emit(r3, r7) == r0) goto L25;
         */
        /* JADX WARN: Type inference failed for: r1v0, types: [int, java.lang.AutoCloseable] */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objM43465n;
            AutoCloseable autoCloseable;
            Object objM24843e = C5447c.m24843e();
            ?? r10 = this.f40844w;
            try {
                if (r10 != 0) {
                    if (r10 == 1) {
                        AutoCloseable autoCloseable2 = (AutoCloseable) this.f40841t;
                        C13947o.m52701b(obj);
                        objM43465n = ((C13946n) obj).getValue();
                        autoCloseable = autoCloseable2;
                    } else {
                        if (r10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                    return Unit.f28062a;
                }
                C13947o.m52701b(obj);
                InterfaceC0298d interfaceC0298d = this.f40845x;
                C11029h0 c11029h0 = this.f40846y;
                InterfaceC11041l0 interfaceC11041l0M43505f = C11047o0.m43505f(interfaceC0298d);
                if (interfaceC11041l0M43505f == null) {
                    Unit unit = Unit.f28062a;
                    C9042a.m36932a(interfaceC0298d, null);
                    return unit;
                }
                this.f40841t = interfaceC0298d;
                this.f40842u = C6015l.m26378a(interfaceC0298d);
                this.f40843v = 0;
                this.f40844w = 1;
                objM43465n = c11029h0.m43465n(interfaceC11041l0M43505f, this);
                autoCloseable = interfaceC0298d;
                if (objM43465n != objM24843e) {
                }
                return objM24843e;
                C9042a.m36932a(autoCloseable, null);
                InterfaceC3909b0 interfaceC3909b0 = this.f40846y.resultFlow;
                C13946n c13946nM52690a = C13946n.m52690a(objM43465n);
                this.f40841t = C6015l.m26378a(objM43465n);
                this.f40842u = null;
                this.f40844w = 2;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C9042a.m36932a(r10, th2);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: sn.h0$c */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.GovernmentIdFeed$analyze$5", m26366f = "GovernmentIdFeed.kt", m26367l = {121, 123}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public Object f40847t;

        /* JADX INFO: renamed from: u */
        public Object f40848u;

        /* JADX INFO: renamed from: v */
        public int f40849v;

        /* JADX INFO: renamed from: w */
        public int f40850w;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ Image f40851x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ C11029h0 f40852y;

        /* JADX INFO: renamed from: z */
        public final /* synthetic */ int f40853z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Image image, C11029h0 c11029h0, int i10, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f40851x = image;
            this.f40852y = c11029h0;
            this.f40853z = i10;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f40851x, this.f40852y, this.f40853z, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
        
            if (r1.emit(r4, r6) == r0) goto L20;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.AutoCloseable] */
        /* JADX WARN: Type inference failed for: r1v5, types: [dv.b0] */
        @Override // gu.AbstractC6004a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objM43465n;
            AutoCloseable autoCloseable;
            Object objM24843e = C5447c.m24843e();
            ?? r10 = this.f40850w;
            try {
                if (r10 != 0) {
                    if (r10 == 1) {
                        AutoCloseable autoCloseable2 = (AutoCloseable) this.f40847t;
                        C13947o.m52701b(obj);
                        objM43465n = ((C13946n) obj).getValue();
                        autoCloseable = autoCloseable2;
                    } else {
                        if (r10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C13947o.m52701b(obj);
                    }
                    return Unit.f28062a;
                }
                C13947o.m52701b(obj);
                Image image = this.f40851x;
                C11029h0 c11029h0 = this.f40852y;
                InterfaceC11041l0 interfaceC11041l0M43504e = C11047o0.m43504e(image, this.f40853z);
                this.f40847t = image;
                this.f40848u = C6015l.m26378a(image);
                this.f40849v = 0;
                this.f40850w = 1;
                objM43465n = c11029h0.m43465n(interfaceC11041l0M43504e, this);
                autoCloseable = image;
                if (objM43465n != objM24843e) {
                }
                return objM24843e;
                C9042a.m36932a(autoCloseable, null);
                r10 = this.f40852y.resultFlow;
                C13946n c13946nM52690a = C13946n.m52690a(objM43465n);
                this.f40847t = C6015l.m26378a(objM43465n);
                this.f40848u = null;
                this.f40850w = 2;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C9042a.m36932a(r10, th2);
                    throw th3;
                }
            }
        }
    }

    public C11029h0(@NotNull InterfaceC3909b0<C13946n<InterfaceC11063w0>> resultFlow) {
        Intrinsics.checkNotNullParameter(resultFlow, "resultFlow");
        this.resultFlow = resultFlow;
        this.analyzers = C7220p.m30215k();
        this.passiveAnalyzers = C7220p.m30215k();
    }

    /* JADX WARN: Type inference failed for: r10v10, types: [T, sn.e0] */
    /* JADX WARN: Type inference failed for: r10v11, types: [T, sn.w0$c] */
    /* JADX WARN: Type inference failed for: r10v14, types: [T, sn.j0] */
    /* JADX WARN: Type inference failed for: r10v18, types: [T, sn.g] */
    /* JADX WARN: Type inference failed for: r10v7, types: [T, sn.k0] */
    /* JADX INFO: renamed from: q */
    public static final void m43464q(C7279y c7279y, C7250c0<AbstractC11025g> c7250c0, C7250c0<ImageIdMetadata> c7250c1, C7250c0<InterfaceC11063w0.c> c7250c2, C7250c0<ExtractedTexts> c7250c3, C7279y c7279y2, C7250c0<ImageLightCondition> c7250c4, AbstractC11408a abstractC11408a, boolean z10) {
        AbstractC11408a.b bVar = AbstractC11408a.b.f41985a;
        if (!Intrinsics.m30301c(abstractC11408a, bVar) && z10) {
            c7279y.f28176a = true;
        }
        if (abstractC11408a instanceof AbstractC11408a.a) {
            if (c7250c0.f28156a == null) {
                c7250c0.f28156a = ((AbstractC11408a.a) abstractC11408a).getExtractedBarcode();
                return;
            }
            return;
        }
        if (abstractC11408a instanceof AbstractC11408a.d) {
            c7250c1.f28156a = ((AbstractC11408a.d) abstractC11408a).getMetadata();
            return;
        }
        if (abstractC11408a instanceof AbstractC11408a.c) {
            AbstractC11408a.c cVar = (AbstractC11408a.c) abstractC11408a;
            m43464q(c7279y, c7250c0, c7250c1, c7250c2, c7250c3, c7279y2, c7250c4, cVar.getFrontOrBackData(), z10);
            c7250c2.f28156a = cVar.getSide();
        } else if (abstractC11408a instanceof AbstractC11408a.f) {
            c7250c3.f28156a = ((AbstractC11408a.f) abstractC11408a).getExtractedTexts();
        } else if (Intrinsics.m30301c(abstractC11408a, bVar)) {
            c7279y2.f28176a = true;
        } else {
            if (!(abstractC11408a instanceof AbstractC11408a.e)) {
                throw new C13944l();
            }
            c7250c4.f28156a = ((AbstractC11408a.e) abstractC11408a).getImageLightCondition();
        }
    }

    @Override // p538wn.InterfaceC12633a
    /* JADX INFO: renamed from: b */
    public void mo43389b(@NotNull Rect rect, @NotNull Rect previewRect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Intrinsics.checkNotNullParameter(previewRect, "previewRect");
        this.viewfinderInfo = new ViewfinderInfo(rect, previewRect);
    }

    @Override // p087dv.InterfaceC3919g0, p087dv.InterfaceC3920h
    @Nullable
    public Object collect(@NotNull InterfaceC3922i<? super C13946n<? extends InterfaceC11063w0>> interfaceC3922i, @NotNull InterfaceC4681b<?> interfaceC4681b) {
        return this.resultFlow.collect(interfaceC3922i, interfaceC4681b);
    }

    @Override // p483un.InterfaceC11809g
    /* JADX INFO: renamed from: i */
    public void mo43390i(@NotNull Image image, int rotationDegrees) {
        Intrinsics.checkNotNullParameter(image, "image");
        C0992j.m5717b(null, new c(image, this, rotationDegrees, null), 1, null);
    }

    @Override // p144g0.C5566u0.a
    /* JADX INFO: renamed from: j */
    public void mo20266j(@NotNull InterfaceC0298d imageProxy) {
        Intrinsics.checkNotNullParameter(imageProxy, "imageProxy");
        C0992j.m5717b(null, new b(imageProxy, this, null), 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:31:0x0126  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r17v0, types: [sn.h0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0126 -> B:32:0x012a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0191 -> B:40:0x0192). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: n */
    public final java.lang.Object m43465n(sn.InterfaceC11041l0 r18, eu.InterfaceC4681b<? super p634zt.C13946n<? extends sn.InterfaceC11063w0>> r19) {
        /*
            Method dump skipped, instruction units count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sn.C11029h0.m43465n(sn.l0, eu.b):java.lang.Object");
    }

    /* JADX INFO: renamed from: o */
    public final void m43466o(@NotNull InterfaceC11063w0.c side, @NotNull List<? extends AbstractC11019e> rules, @NotNull List<? extends InterfaceC11412e> passiveAnalyzers, boolean analyzeViewfinderRegionOnly) {
        InterfaceC11412e c11422o;
        Intrinsics.checkNotNullParameter(side, "side");
        Intrinsics.checkNotNullParameter(rules, "rules");
        Intrinsics.checkNotNullParameter(passiveAnalyzers, "passiveAnalyzers");
        this.side = side;
        List<? extends AbstractC11019e> list = rules;
        ArrayList arrayList = new ArrayList(C7222q.m30228u(list, 10));
        for (AbstractC11019e abstractC11019e : list) {
            if (abstractC11019e instanceof AbstractC11019e.BarcodePdf417Rule) {
                c11422o = new C11411d(analyzeViewfinderRegionOnly);
            } else if (abstractC11019e instanceof AbstractC11019e.FrontOrBackRule) {
                c11422o = new C11414g(new C11417j(analyzeViewfinderRegionOnly), new C11411d(analyzeViewfinderRegionOnly));
            } else if (abstractC11019e instanceof AbstractC11019e.FrontRule) {
                c11422o = new C11417j(analyzeViewfinderRegionOnly);
            } else if (abstractC11019e instanceof AbstractC11019e.MrzRule) {
                c11422o = new C11420m();
            } else {
                if (!(abstractC11019e instanceof AbstractC11019e.TextExtractionRule)) {
                    throw new C13944l();
                }
                c11422o = new C11422o();
            }
            arrayList.add(c11422o);
        }
        this.analyzers = arrayList;
        this.passiveAnalyzers = passiveAnalyzers;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, sn.w0$c] */
    @NotNull
    /* JADX INFO: renamed from: p */
    public final Object m43467p(@NotNull InterfaceC11041l0 imageToAnalyze, @NotNull List<AnalyzerResult> analyzerResults) {
        Throwable th2;
        Intrinsics.checkNotNullParameter(imageToAnalyze, "imageToAnalyze");
        Intrinsics.checkNotNullParameter(analyzerResults, "analyzerResults");
        if (analyzerResults.isEmpty()) {
            C13946n.Companion companion = C13946n.INSTANCE;
            return C13946n.m52691b(C13947o.m52700a(new AbstractC11409b.c()));
        }
        C7279y c7279y = new C7279y();
        C7279y c7279y2 = new C7279y();
        C7250c0 c7250c0 = new C7250c0();
        c7250c0.f28156a = this.side;
        C7250c0 c7250c1 = new C7250c0();
        C7250c0 c7250c2 = new C7250c0();
        C7250c0 c7250c3 = new C7250c0();
        C7250c0 c7250c4 = new C7250c0();
        Iterator<T> it = analyzerResults.iterator();
        Throwable thM52694e = null;
        loop0: while (true) {
            th2 = thM52694e;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                AnalyzerResult analyzerResult = (AnalyzerResult) it.next();
                Object result = analyzerResult.getResult();
                if (C13946n.m52697h(result)) {
                    m43464q(c7279y, c7250c2, c7250c1, c7250c0, c7250c3, c7279y2, c7250c4, (AbstractC11408a) result, analyzerResult.getIsActiveAnalyzer());
                }
                thM52694e = C13946n.m52694e(result);
                if (thM52694e == null || th2 != null || !analyzerResult.getIsActiveAnalyzer()) {
                }
            }
            c7279y2.f28176a = true;
        }
        if (c7279y2.f28176a) {
            if (th2 != null) {
                C13946n.Companion companion2 = C13946n.INSTANCE;
                return C13946n.m52691b(C13947o.m52700a(th2));
            }
            C13946n.Companion companion3 = C13946n.INSTANCE;
            return C13946n.m52691b(new InterfaceC11063w0.None((ImageLightCondition) c7250c4.f28156a));
        }
        if (!c7279y.f28176a) {
            C13946n.Companion companion4 = C13946n.INSTANCE;
            return C13946n.m52691b(new InterfaceC11063w0.None((ImageLightCondition) c7250c4.f28156a));
        }
        InterfaceC11063w0.c cVar = (InterfaceC11063w0.c) c7250c0.f28156a;
        if (cVar == null) {
            C13946n.Companion companion5 = C13946n.INSTANCE;
            return C13946n.m52691b(new InterfaceC11063w0.None((ImageLightCondition) c7250c4.f28156a));
        }
        Bitmap bitmapMo43486a = imageToAnalyze.mo43486a();
        if (bitmapMo43486a == null) {
            C13946n.Companion companion6 = C13946n.INSTANCE;
            return C13946n.m52691b(new InterfaceC11063w0.None((ImageLightCondition) c7250c4.f28156a));
        }
        C13946n.Companion companion7 = C13946n.INSTANCE;
        return C13946n.m52691b(new InterfaceC11063w0.ParsedIdSide(cVar, bitmapMo43486a, (ImageIdMetadata) c7250c1.f28156a, (AbstractC11025g) c7250c2.f28156a, (ExtractedTexts) c7250c3.f28156a, (ImageLightCondition) c7250c4.f28156a));
    }
}
