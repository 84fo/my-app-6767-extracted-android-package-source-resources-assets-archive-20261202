package com.withpersona.sdk2.inquiry;

import hu.C6362b;
import hu.InterfaceC6361a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/StyleVariant;", com.github.luben.zstd.BuildConfig.FLAVOR, "value", com.github.luben.zstd.BuildConfig.FLAVOR, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "LIGHT", "DARK", "Companion", "inquiry-dynamic-feature_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public enum StyleVariant {
    LIGHT("light"),
    DARK("dark");


    @NotNull
    private final String value;
    private static final /* synthetic */ InterfaceC6361a $ENTRIES = C6362b.m27375a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m29991d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m29992d2 = {"Lcom/withpersona/sdk2/inquiry/StyleVariant$Companion;", com.github.luben.zstd.BuildConfig.FLAVOR, "<init>", "()V", "fromValue", "Lcom/withpersona/sdk2/inquiry/StyleVariant;", "value", com.github.luben.zstd.BuildConfig.FLAVOR, "inquiry-dynamic-feature_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final StyleVariant fromValue(@Nullable String value) {
            if (Intrinsics.m30301c(value, "light")) {
                return StyleVariant.LIGHT;
            }
            if (Intrinsics.m30301c(value, "dark")) {
                return StyleVariant.DARK;
            }
            return null;
        }

        private Companion() {
        }
    }

    StyleVariant(String str) {
        this.value = str;
    }

    @NotNull
    public static InterfaceC6361a<StyleVariant> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
