package com.google.mlkit.common.sdkinternal;

import ag.InterfaceC0177b;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class ExecutorSelector {
    private final InterfaceC0177b zza;

    public ExecutorSelector(@NonNull InterfaceC0177b interfaceC0177b) {
        this.zza = interfaceC0177b;
    }

    @NonNull
    public Executor getExecutorToUse(Executor executor) {
        return executor != null ? executor : (Executor) this.zza.get();
    }
}
