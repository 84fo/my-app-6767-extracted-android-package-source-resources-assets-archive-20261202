package p433s0;

import java.util.concurrent.Executor;
import p297n0.InterfaceC8508l3;
import p297n0.InterfaceC8516n1;

/* JADX INFO: renamed from: s0.r */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC10870r extends InterfaceC8508l3 {

    /* JADX INFO: renamed from: O */
    public static final InterfaceC8516n1.a<Executor> f40281O = InterfaceC8516n1.a.m35005a("camerax.core.thread.backgroundExecutor", Executor.class);

    /* JADX INFO: renamed from: e0 */
    default Executor m42883e0(Executor executor) {
        return (Executor) mo34744h(f40281O, executor);
    }
}
