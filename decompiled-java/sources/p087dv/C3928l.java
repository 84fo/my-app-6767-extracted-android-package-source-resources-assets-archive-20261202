package p087dv;

import com.github.luben.zstd.BuildConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import cv.C3474n;
import cv.InterfaceC3469i;
import cv.InterfaceC3484x;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import kotlin.C4693f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.InterfaceC1021p0;
import p140fu.C5447c;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: dv.l */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a.\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006\u001a6\u0010\t\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m29992d2 = {"T", "Ldv/i;", "Lcv/x;", "channel", BuildConfig.FLAVOR, "b", "(Ldv/i;Lcv/x;Leu/b;)Ljava/lang/Object;", BuildConfig.FLAVOR, "consume", "c", "(Ldv/i;Lcv/x;ZLeu/b;)Ljava/lang/Object;", "Ldv/h;", "e", "(Lcv/x;)Ldv/h;", "Lav/p0;", "scope", "d", "(Ldv/h;Lav/p0;)Lcv/x;", "kotlinx-coroutines-core"}, m29993k = 5, m29994mv = {2, 1, 0}, m29996xi = 48, m29997xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class C3928l {

    /* JADX INFO: renamed from: dv.l$a */
    @Metadata(m29993k = 3, m29994mv = {2, 1, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", m26366f = "Channels.kt", m26367l = {Barcode.FORMAT_EAN_13, 33}, m26368m = "emitAllImpl$FlowKt__ChannelsKt")
    public static final class a<T> extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f16565t;

        /* JADX INFO: renamed from: u */
        public Object f16566u;

        /* JADX INFO: renamed from: v */
        public Object f16567v;

        /* JADX INFO: renamed from: w */
        public boolean f16568w;

        /* JADX INFO: renamed from: x */
        public /* synthetic */ Object f16569x;

        /* JADX INFO: renamed from: y */
        public int f16570y;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f16569x = obj;
            this.f16570y |= Integer.MIN_VALUE;
            return C3928l.m20037c(null, null, false, this);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static final <T> Object m20036b(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC3484x<? extends T> interfaceC3484x, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objM20037c = m20037c(interfaceC3922i, interfaceC3484x, true, interfaceC4681b);
        return objM20037c == C5447c.m24843e() ? objM20037c : Unit.f28062a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.emit(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m20037c(InterfaceC3922i<? super T> interfaceC3922i, InterfaceC3484x<? extends T> interfaceC3484x, boolean z10, InterfaceC4681b<? super Unit> interfaceC4681b) {
        a aVar;
        InterfaceC3469i<? extends T> it;
        InterfaceC3469i<? extends T> interfaceC3469i;
        InterfaceC3922i<? super T> interfaceC3922i2;
        Object objMo18452a;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f16570y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16570y = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f16569x;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f16570y;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                C3924j.m20017r(interfaceC3922i);
                it = interfaceC3484x.iterator();
                aVar.f16565t = interfaceC3922i;
                aVar.f16566u = interfaceC3484x;
                aVar.f16567v = it;
                aVar.f16568w = z10;
                aVar.f16570y = 1;
                objMo18452a = it.mo18452a(aVar);
                if (objMo18452a == objM24843e) {
                    interfaceC3922i2 = interfaceC3922i;
                    interfaceC3469i = it;
                    obj = objMo18452a;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z10) {
                            C3474n.m18530a(interfaceC3484x, null);
                        }
                        return Unit.f28062a;
                    }
                    T next = interfaceC3469i.next();
                    aVar.f16565t = interfaceC3922i2;
                    aVar.f16566u = interfaceC3484x;
                    aVar.f16567v = interfaceC3469i;
                    aVar.f16568w = z10;
                    aVar.f16570y = 2;
                }
                return objM24843e;
            }
            if (i11 == 1) {
                z10 = aVar.f16568w;
                interfaceC3469i = (InterfaceC3469i) aVar.f16567v;
                interfaceC3484x = (InterfaceC3484x) aVar.f16566u;
                interfaceC3922i2 = (InterfaceC3922i) aVar.f16565t;
                C13947o.m52701b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        C3474n.m18530a(interfaceC3484x, null);
                    }
                    return Unit.f28062a;
                }
                T next2 = interfaceC3469i.next();
                aVar.f16565t = interfaceC3922i2;
                aVar.f16566u = interfaceC3484x;
                aVar.f16567v = interfaceC3469i;
                aVar.f16568w = z10;
                aVar.f16570y = 2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = aVar.f16568w;
                interfaceC3469i = (InterfaceC3469i) aVar.f16567v;
                interfaceC3484x = (InterfaceC3484x) aVar.f16566u;
                interfaceC3922i2 = (InterfaceC3922i) aVar.f16565t;
                C13947o.m52701b(obj);
            }
            it = interfaceC3469i;
            interfaceC3922i = interfaceC3922i2;
            aVar.f16565t = interfaceC3922i;
            aVar.f16566u = interfaceC3484x;
            aVar.f16567v = it;
            aVar.f16568w = z10;
            aVar.f16570y = 1;
            objMo18452a = it.mo18452a(aVar);
            if (objMo18452a == objM24843e) {
                interfaceC3922i2 = interfaceC3922i;
                interfaceC3469i = it;
                obj = objMo18452a;
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        C3474n.m18530a(interfaceC3484x, null);
                    }
                    return Unit.f28062a;
                }
                T next3 = interfaceC3469i.next();
                aVar.f16565t = interfaceC3922i2;
                aVar.f16566u = interfaceC3484x;
                aVar.f16567v = interfaceC3469i;
                aVar.f16568w = z10;
                aVar.f16570y = 2;
            }
            return objM24843e;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                if (z10) {
                    C3474n.m18530a(interfaceC3484x, th2);
                }
                throw th3;
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC3484x<T> m20038d(@NotNull InterfaceC3920h<? extends T> interfaceC3920h, @NotNull InterfaceC1021p0 interfaceC1021p0) {
        return C4693f.m22265b(interfaceC3920h).mo19930m(interfaceC1021p0);
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public static final <T> InterfaceC3920h<T> m20039e(@NotNull InterfaceC3484x<? extends T> interfaceC3484x) {
        return new C3914e(interfaceC3484x, false, null, 0, null, 28, null);
    }
}
