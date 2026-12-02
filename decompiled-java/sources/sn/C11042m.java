package sn;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.AbstractC6016m;
import gu.C6015l;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.AbstractC1003l0;
import p019av.AbstractC1015n2;
import p019av.C0950a2;
import p019av.C0979g1;
import p019av.C0987i;
import p019av.InterfaceC1021p0;
import p063d1.C3527k;
import p140fu.C5447c;
import p144g0.C5515h1;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.functions.Function2;
import pe.InterfaceFutureC10017x;

/* JADX INFO: renamed from: sn.m */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lsn/m;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "b", "(Landroid/content/Context;Leu/b;)Ljava/lang/Object;", "camera_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C11042m {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final C11042m f40865a = new C11042m();

    /* JADX INFO: renamed from: sn.m$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.CameraHelper", m26366f = "CameraHelper.kt", m26367l = {13, 16, 20}, m26368m = "unbind")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f40866t;

        /* JADX INFO: renamed from: u */
        public Object f40867u;

        /* JADX INFO: renamed from: v */
        public Object f40868v;

        /* JADX INFO: renamed from: w */
        public /* synthetic */ Object f40869w;

        /* JADX INFO: renamed from: y */
        public int f40871y;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f40869w = obj;
            this.f40871y |= Integer.MIN_VALUE;
            return C11042m.this.m43493b(null, this);
        }
    }

    /* JADX INFO: renamed from: sn.m$b */
    @Metadata(m29991d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m29992d2 = {"Lav/p0;", BuildConfig.FLAVOR, "<anonymous>", "(Lav/p0;)V"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.CameraHelper$unbind$2", m26366f = "CameraHelper.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class b extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super Unit>, Object> {

        /* JADX INFO: renamed from: t */
        public int f40872t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ C3527k f40873u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3527k c3527k, InterfaceC4681b<? super b> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f40873u = c3527k;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new b(this.f40873u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super Unit> interfaceC4681b) {
            return ((b) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f40872t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            try {
                this.f40873u.m18679h();
            } catch (C5515h1 unused) {
            }
            return Unit.f28062a;
        }
    }

    /* JADX INFO: renamed from: sn.m$c */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m29992d2 = {"Lav/p0;", "Lpe/x;", "Ld1/k;", "<anonymous>", "(Lav/p0;)Lpe/x;"}, m29993k = 3, m29994mv = {2, 2, 0})
    @InterfaceC6009f(m26365c = "com.withpersona.sdk2.camera.CameraHelper$unbind$future$1", m26366f = "CameraHelper.kt", m26367l = {}, m26368m = "invokeSuspend")
    public static final class c extends AbstractC6016m implements Function2<InterfaceC1021p0, InterfaceC4681b<? super InterfaceFutureC10017x<C3527k>>, Object> {

        /* JADX INFO: renamed from: t */
        public int f40874t;

        /* JADX INFO: renamed from: u */
        public final /* synthetic */ Context f40875u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, InterfaceC4681b<? super c> interfaceC4681b) {
            super(2, interfaceC4681b);
            this.f40875u = context;
        }

        @Override // gu.AbstractC6004a
        public final InterfaceC4681b<Unit> create(Object obj, InterfaceC4681b<?> interfaceC4681b) {
            return new c(this.f40875u, interfaceC4681b);
        }

        @Override // p638kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1021p0 interfaceC1021p0, InterfaceC4681b<? super InterfaceFutureC10017x<C3527k>> interfaceC4681b) {
            return ((c) create(interfaceC1021p0, interfaceC4681b)).invokeSuspend(Unit.f28062a);
        }

        @Override // gu.AbstractC6004a
        public final Object invokeSuspend(Object obj) {
            C5447c.m24843e();
            if (this.f40874t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(obj);
            return C3527k.INSTANCE.m18684c(this.f40875u);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static final C3527k m43492c(InterfaceFutureC10017x interfaceFutureC10017x) {
        return (C3527k) interfaceFutureC10017x.get();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00bb, code lost:
    
        if (p019av.C0987i.m5707g(r5, r6, r0) == r1) goto L27;
     */
    @Nullable
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m43493b(@NotNull Context context, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        a aVar;
        Context context2;
        InterfaceFutureC10017x interfaceFutureC10017x;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f40871y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f40871y = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object objM5707g = aVar.f40869w;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f40871y;
        if (i11 == 0) {
            C13947o.m52701b(objM5707g);
            AbstractC1015n2 abstractC1015n2M5663c = C0979g1.m5663c();
            c cVar = new c(context, null);
            aVar.f40866t = C6015l.m26378a(context);
            aVar.f40871y = 1;
            objM5707g = C0987i.m5707g(abstractC1015n2M5663c, cVar, aVar);
            if (objM5707g != objM24843e) {
            }
            return objM24843e;
        }
        if (i11 == 1) {
            context = (Context) aVar.f40866t;
            C13947o.m52701b(objM5707g);
        } else if (i11 == 2) {
            interfaceFutureC10017x = (InterfaceFutureC10017x) aVar.f40867u;
            context2 = (Context) aVar.f40866t;
            C13947o.m52701b(objM5707g);
            C3527k c3527k = (C3527k) objM5707g;
            AbstractC1015n2 abstractC1015n2M5663c2 = C0979g1.m5663c();
            b bVar = new b(c3527k, null);
            aVar.f40866t = C6015l.m26378a(context2);
            aVar.f40867u = C6015l.m26378a(interfaceFutureC10017x);
            aVar.f40868v = C6015l.m26378a(c3527k);
            aVar.f40871y = 3;
        } else {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C13947o.m52701b(objM5707g);
        }
        return Unit.f28062a;
        final InterfaceFutureC10017x interfaceFutureC10017x2 = (InterfaceFutureC10017x) objM5707g;
        AbstractC1003l0 abstractC1003l0M5662b = C0979g1.m5662b();
        Function0 function0 = new Function0() { // from class: sn.l
            @Override // p638kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C11042m.m43492c(interfaceFutureC10017x2);
            }
        };
        aVar.f40866t = C6015l.m26378a(context);
        aVar.f40867u = C6015l.m26378a(interfaceFutureC10017x2);
        aVar.f40871y = 2;
        Object objM5580b = C0950a2.m5580b(abstractC1003l0M5662b, function0, aVar);
        if (objM5580b != objM24843e) {
            context2 = context;
            interfaceFutureC10017x = interfaceFutureC10017x2;
            objM5707g = objM5580b;
            C3527k c3527k2 = (C3527k) objM5707g;
            AbstractC1015n2 abstractC1015n2M5663c3 = C0979g1.m5663c();
            b bVar2 = new b(c3527k2, null);
            aVar.f40866t = C6015l.m26378a(context2);
            aVar.f40867u = C6015l.m26378a(interfaceFutureC10017x);
            aVar.f40868v = C6015l.m26378a(c3527k2);
            aVar.f40871y = 3;
        }
        return objM24843e;
    }
}
