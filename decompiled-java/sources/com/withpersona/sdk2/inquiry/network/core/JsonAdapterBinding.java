package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class JsonAdapterBinding<T> {

    @NotNull
    private final Class<T> clazz;

    @NotNull
    private final AbstractC6234h<T> jsonAdapter;

    public JsonAdapterBinding(@NotNull Class<T> cls, @NotNull AbstractC6234h<T> abstractC6234h) {
        this.clazz = cls;
        this.jsonAdapter = abstractC6234h;
    }

    @NotNull
    public final Class<T> getClazz() {
        return this.clazz;
    }

    @NotNull
    public final AbstractC6234h<T> getJsonAdapter() {
        return this.jsonAdapter;
    }
}
