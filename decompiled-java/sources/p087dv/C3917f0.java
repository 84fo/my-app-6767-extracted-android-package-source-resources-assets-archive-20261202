package p087dv;

import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p638kotlin.Metadata;
import p638kotlin.Unit;
import p638kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: dv.f0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\u0012(\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0004\b\t\u0010\nJ\u001e\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0096@¢\u0006\u0004\b\f\u0010\rR6\u0010\b\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m29992d2 = {"Ldv/f0;", "T", "Ldv/a;", "Lkotlin/Function2;", "Ldv/i;", "Leu/b;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "block", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "collector", "b", "(Ldv/i;Leu/b;)Ljava/lang/Object;", "a", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C3917f0<T> extends AbstractC3906a<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC3922i<? super T>, InterfaceC4681b<? super Unit>, Object> block;

    /* JADX WARN: Multi-variable type inference failed */
    public C3917f0(@NotNull Function2<? super InterfaceC3922i<? super T>, ? super InterfaceC4681b<? super Unit>, ? extends Object> function2) {
        this.block = function2;
    }

    @Override // p087dv.AbstractC3906a
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo19916b(@NotNull InterfaceC3922i<? super T> interfaceC3922i, @NotNull InterfaceC4681b<? super Unit> interfaceC4681b) {
        Object objInvoke = this.block.invoke(interfaceC3922i, interfaceC4681b);
        return objInvoke == C5447c.m24843e() ? objInvoke : Unit.f28062a;
    }
}
