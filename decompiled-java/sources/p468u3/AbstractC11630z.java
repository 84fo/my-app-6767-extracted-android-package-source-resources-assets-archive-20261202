package p468u3;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p019av.C1060z;
import p019av.InterfaceC1052x;
import p140fu.C5447c;
import p257kv.C7389g;
import p257kv.InterfaceC7383a;
import p634zt.C13947o;
import p638kotlin.Metadata;
import p638kotlin.Unit;

/* JADX INFO: renamed from: u3.z */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H¤@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000f"}, m29992d2 = {"Lu3/z;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "b", "(Leu/b;)Ljava/lang/Object;", "a", "c", "Lkv/a;", "Lkv/a;", "runMutex", "Lav/x;", "Lav/x;", "didRun", "datastore-core_release"}, m29993k = 1, m29994mv = {1, 8, 0}, m29996xi = 48)
public abstract class AbstractC11630z {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC7383a runMutex = C7389g.m30891b(false, 1, null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1052x<Unit> didRun = C1060z.m5961c(null, 1, null);

    /* JADX INFO: renamed from: u3.z$a */
    @Metadata(m29993k = 3, m29994mv = {1, 8, 0}, m29996xi = 48)
    @InterfaceC6009f(m26365c = "androidx.datastore.core.RunOnce", m26366f = "DataStoreImpl.kt", m26367l = {544, 497}, m26368m = "runIfNeeded")
    public static final class a extends AbstractC6007d {

        /* JADX INFO: renamed from: t */
        public Object f42668t;

        /* JADX INFO: renamed from: u */
        public Object f42669u;

        /* JADX INFO: renamed from: v */
        public /* synthetic */ Object f42670v;

        /* JADX INFO: renamed from: x */
        public int f42672x;

        public a(InterfaceC4681b<? super a> interfaceC4681b) {
            super(interfaceC4681b);
        }

        @Override // gu.AbstractC6004a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f42670v = obj;
            this.f42672x |= Integer.MIN_VALUE;
            return AbstractC11630z.this.m45126c(this);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m45125a(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objMo5954y = this.didRun.mo5954y(interfaceC4681b);
        return objMo5954y == C5447c.m24843e() ? objMo5954y : Unit.f28062a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public abstract Object mo45078b(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    /* JADX INFO: renamed from: c */
    public final Object m45126c(@NotNull InterfaceC4681b<? super Unit> interfaceC4681b) throws Throwable {
        a aVar;
        InterfaceC7383a interfaceC7383a;
        AbstractC11630z abstractC11630z;
        InterfaceC7383a interfaceC7383a2;
        Throwable th2;
        AbstractC11630z abstractC11630z2;
        if (interfaceC4681b instanceof a) {
            aVar = (a) interfaceC4681b;
            int i10 = aVar.f42672x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f42672x = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC4681b);
            }
        } else {
            aVar = new a(interfaceC4681b);
        }
        Object obj = aVar.f42670v;
        Object objM24843e = C5447c.m24843e();
        int i11 = aVar.f42672x;
        try {
            if (i11 == 0) {
                C13947o.m52701b(obj);
                if (this.didRun.mo5616d()) {
                    return Unit.f28062a;
                }
                interfaceC7383a = this.runMutex;
                aVar.f42668t = this;
                aVar.f42669u = interfaceC7383a;
                aVar.f42672x = 1;
                if (interfaceC7383a.mo221d(null, aVar) != objM24843e) {
                    abstractC11630z = this;
                }
                return objM24843e;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7383a2 = (InterfaceC7383a) aVar.f42669u;
                abstractC11630z2 = (AbstractC11630z) aVar.f42668t;
                try {
                    C13947o.m52701b(obj);
                    InterfaceC1052x<Unit> interfaceC1052x = abstractC11630z2.didRun;
                    Unit unit = Unit.f28062a;
                    interfaceC1052x.mo5956s(unit);
                    interfaceC7383a2.mo223f(null);
                    return unit;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC7383a2.mo223f(null);
                    throw th2;
                }
            }
            InterfaceC7383a interfaceC7383a3 = (InterfaceC7383a) aVar.f42669u;
            abstractC11630z = (AbstractC11630z) aVar.f42668t;
            C13947o.m52701b(obj);
            interfaceC7383a = interfaceC7383a3;
            if (abstractC11630z.didRun.mo5616d()) {
                Unit unit2 = Unit.f28062a;
                interfaceC7383a.mo223f(null);
                return unit2;
            }
            aVar.f42668t = abstractC11630z;
            aVar.f42669u = interfaceC7383a;
            aVar.f42672x = 2;
            if (abstractC11630z.mo45078b(aVar) != objM24843e) {
                interfaceC7383a2 = interfaceC7383a;
                abstractC11630z2 = abstractC11630z;
                InterfaceC1052x<Unit> interfaceC1052x2 = abstractC11630z2.didRun;
                Unit unit3 = Unit.f28062a;
                interfaceC1052x2.mo5956s(unit3);
                interfaceC7383a2.mo223f(null);
                return unit3;
            }
            return objM24843e;
        } catch (Throwable th4) {
            interfaceC7383a2 = interfaceC7383a;
            th2 = th4;
            interfaceC7383a2.mo223f(null);
            throw th2;
        }
    }
}
