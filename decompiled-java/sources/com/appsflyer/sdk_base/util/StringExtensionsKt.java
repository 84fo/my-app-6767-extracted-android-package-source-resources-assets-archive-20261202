package com.appsflyer.sdk_base.util;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.functions.Function0;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0080\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0004"}, m29992d2 = {"ifNullOrBlank", BuildConfig.FLAVOR, "defaultValue", "Lkotlin/Function0;", "sdk_base_release"}, m29993k = 2, m29994mv = {2, 0, 0}, m29996xi = 48)
public final class StringExtensionsKt {
    @NotNull
    public static final String ifNullOrBlank(@Nullable String str, @NotNull Function0<String> defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return (str == null || StringsKt.m30512p0(str)) ? defaultValue.invoke() : str;
    }
}
