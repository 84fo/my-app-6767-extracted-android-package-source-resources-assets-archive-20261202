package gm;

import com.github.luben.zstd.BuildConfig;
import java.time.Instant;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: gm.j */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m29992d2 = {"Lgm/j;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "value", "Ljava/time/Instant;", "a", "(Ljava/lang/Long;)Ljava/time/Instant;", "b", "(Ljava/time/Instant;)Ljava/lang/Long;", "database_googleProdRelease"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C5951j {
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Instant m26210a(@Nullable Long value) {
        if (value != null) {
            return Instant.ofEpochMilli(value.longValue());
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Long m26211b(@Nullable Instant value) {
        if (value != null) {
            return Long.valueOf(value.toEpochMilli());
        }
        return null;
    }
}
