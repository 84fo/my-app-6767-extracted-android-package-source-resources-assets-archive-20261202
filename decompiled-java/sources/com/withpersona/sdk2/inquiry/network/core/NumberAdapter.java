package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6239m;
import hn.AbstractC6246t;
import hn.InterfaceC6232f;
import hn.InterfaceC6252z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class NumberAdapter {

    @NotNull
    public static final NumberAdapter INSTANCE = new NumberAdapter();

    private NumberAdapter() {
    }

    @InterfaceC6232f
    @Nullable
    public final Number fromJson(@NotNull AbstractC6239m abstractC6239m) {
        Object objM26949E = abstractC6239m.m26949E();
        Number number = objM26949E instanceof Number ? (Number) objM26949E : null;
        if (number instanceof Double) {
            if (Double.compare(number.doubleValue(), (int) number.doubleValue()) == 0) {
                return Integer.valueOf((int) number.doubleValue());
            }
        } else if (!(number instanceof Integer)) {
            return null;
        }
        return number;
    }

    @InterfaceC6252z
    public final void toJson(@NotNull AbstractC6246t abstractC6246t, @Nullable Number number) {
    }
}
