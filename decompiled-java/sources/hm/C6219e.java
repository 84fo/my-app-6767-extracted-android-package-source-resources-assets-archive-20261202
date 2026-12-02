package hm;

import com.github.luben.zstd.BuildConfig;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hm.e */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\f"}, m29992d2 = {"Lhm/e;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Lhm/g;", "reason", BuildConfig.FLAVOR, "cause", "<init>", "(Lhm/g;Ljava/lang/Throwable;)V", "a", "Lhm/g;", "()Lhm/g;", "universalapp_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C6219e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC6221g reason;

    public /* synthetic */ C6219e(EnumC6221g enumC6221g, Throwable th2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC6221g, (i10 & 2) != 0 ? null : th2);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final EnumC6221g getReason() {
        return this.reason;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C6219e(@NotNull EnumC6221g reason, @Nullable Throwable th2) {
        String message;
        Intrinsics.checkNotNullParameter(reason, "reason");
        super((th2 == null || (message = th2.getMessage()) == null) ? reason.name() : message, th2);
        this.reason = reason;
    }
}
