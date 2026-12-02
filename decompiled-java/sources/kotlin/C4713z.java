package kotlin;

import com.github.luben.zstd.BuildConfig;
import cv.InterfaceC3485y;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.InterfaceC3922i;
import p140fu.C5447c;

/* JADX INFO: renamed from: ev.z */
/* JADX INFO: loaded from: classes2.dex */
@p638kotlin.Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0000H\u0096@¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m29992d2 = {"Lev/z;", "T", "Ldv/i;", "Lcv/y;", "channel", "<init>", "(Lcv/y;)V", "value", BuildConfig.FLAVOR, "emit", "(Ljava/lang/Object;Leu/b;)Ljava/lang/Object;", "a", "Lcv/y;", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public final class C4713z<T> implements InterfaceC3922i<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3485y<T> channel;

    /* JADX WARN: Multi-variable type inference failed */
    public C4713z(@NotNull InterfaceC3485y<? super T> interfaceC3485y) {
        this.channel = interfaceC3485y;
    }

    @Override // p087dv.InterfaceC3922i
    @Nullable
    public Object emit(T t8, @NotNull InterfaceC4681b<? super p638kotlin.Unit> interfaceC4681b) {
        Object objMo18425m = this.channel.mo18425m(t8, interfaceC4681b);
        return objMo18425m == C5447c.m24843e() ? objMo18425m : p638kotlin.Unit.f28062a;
    }
}
