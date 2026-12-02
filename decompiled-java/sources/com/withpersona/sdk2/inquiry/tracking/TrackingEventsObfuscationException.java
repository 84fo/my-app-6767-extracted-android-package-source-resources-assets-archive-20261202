package com.withpersona.sdk2.inquiry.tracking;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29991d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/tracking/TrackingEventsObfuscationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", com.github.luben.zstd.BuildConfig.FLAVOR, "cause", com.github.luben.zstd.BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "tracking-events_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class TrackingEventsObfuscationException extends Exception {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingEventsObfuscationException(@NotNull String str, @Nullable Throwable th2) {
        super(str, th2);
        str.getClass();
    }

    public /* synthetic */ TrackingEventsObfuscationException(String str, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? null : th2);
    }
}
