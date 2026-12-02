package com.appsflyer.internal;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class AFc1qSDK {

    /* JADX INFO: renamed from: d */
    @NotNull
    final List<AFc1pSDK> f7613d;

    public AFc1qSDK(@NotNull List<AFc1pSDK> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.f7613d = list;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AFc1qSDK) && Intrinsics.m30301c(this.f7613d, ((AFc1qSDK) obj).f7613d);
    }

    public final int hashCode() {
        return this.f7613d.hashCode();
    }

    @NotNull
    public final String toString() {
        return "StorageConfig(typeEntries=" + this.f7613d + ")";
    }
}
