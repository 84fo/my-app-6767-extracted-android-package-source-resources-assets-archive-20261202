package p087dv;

import com.github.luben.zstd.BuildConfig;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: dv.c0 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\r\u001a\u00028\u00008&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m29992d2 = {"Ldv/c0;", "T", "Ldv/p0;", "Ldv/b0;", "expect", "update", BuildConfig.FLAVOR, "h", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "getValue", "()Ljava/lang/Object;", "setValue", "(Ljava/lang/Object;)V", "value", "kotlinx-coroutines-core"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
public interface InterfaceC3911c0<T> extends InterfaceC3937p0<T>, InterfaceC3909b0<T> {
    @Override // p087dv.InterfaceC3937p0
    T getValue();

    /* JADX INFO: renamed from: h */
    boolean mo19925h(T expect, T update);

    void setValue(T t8);
}
