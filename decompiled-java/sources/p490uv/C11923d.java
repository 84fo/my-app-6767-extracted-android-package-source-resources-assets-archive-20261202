package p490uv;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p115ew.C4728h;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: uv.d */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m29992d2 = {"Luv/d;", BuildConfig.FLAVOR, "Lew/h;", "name", "value", "<init>", "(Lew/h;Lew/h;)V", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;)V", "(Lew/h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "()Lew/h;", "b", BuildConfig.FLAVOR, "hashCode", "()I", "other", BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "Lew/h;", "c", "I", "hpackSize", "d", "okhttp"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final /* data */ class C11923d {

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final C4728h f43673e;

    /* JADX INFO: renamed from: f */
    @NotNull
    public static final C4728h f43674f;

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final C4728h f43675g;

    /* JADX INFO: renamed from: h */
    @NotNull
    public static final C4728h f43676h;

    /* JADX INFO: renamed from: i */
    @NotNull
    public static final C4728h f43677i;

    /* JADX INFO: renamed from: j */
    @NotNull
    public static final C4728h f43678j;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4728h name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4728h value;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int hpackSize;

    static {
        C4728h.Companion companion = C4728h.INSTANCE;
        f43673e = companion.m22478d(":");
        f43674f = companion.m22478d(":status");
        f43675g = companion.m22478d(":method");
        f43676h = companion.m22478d(":path");
        f43677i = companion.m22478d(":scheme");
        f43678j = companion.m22478d(":authority");
    }

    public C11923d(@NotNull C4728h name, @NotNull C4728h value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
        this.hpackSize = name.m22450I() + 32 + value.m22450I();
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final C4728h getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C4728h getValue() {
        return this.value;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C11923d)) {
            return false;
        }
        C11923d c11923d = (C11923d) other;
        return Intrinsics.m30301c(this.name, c11923d.name) && Intrinsics.m30301c(this.value, c11923d.value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    @NotNull
    public String toString() {
        return this.name.m22456P() + ": " + this.value.m22456P();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C11923d(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        C4728h.Companion companion = C4728h.INSTANCE;
        this(companion.m22478d(name), companion.m22478d(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C11923d(@NotNull C4728h name, @NotNull String value) {
        this(name, C4728h.INSTANCE.m22478d(value));
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
    }
}
