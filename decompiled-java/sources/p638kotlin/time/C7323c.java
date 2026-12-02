package p638kotlin.time;

import com.github.luben.zstd.BuildConfig;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.DefaultConstructorMarker;
import p638kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.time.c */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001\u0016B\u0019\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, m29992d2 = {"Lkotlin/time/c;", BuildConfig.FLAVOR, "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", BuildConfig.FLAVOR, "epochSeconds", BuildConfig.FLAVOR, "nanosecondsOfSecond", "<init>", "(JI)V", "other", "c", "(Lkotlin/time/c;)I", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", BuildConfig.FLAVOR, "toString", "()Ljava/lang/String;", "a", "J", "d", "()J", "b", "I", "e", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7323c implements Comparable<C7323c>, Serializable {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final C7323c f28321d = new C7323c(-31557014167219200L, 0);

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final C7323c f28322e = new C7323c(31556889864403199L, 999999999);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long epochSeconds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int nanosecondsOfSecond;

    /* JADX INFO: renamed from: kotlin.time.c$a, reason: from kotlin metadata */
    @Metadata(m29991d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m29992d2 = {"Lkotlin/time/c$a;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "epochSeconds", "nanosecondAdjustment", "Lkotlin/time/c;", "b", "(JJ)Lkotlin/time/c;", BuildConfig.FLAVOR, "a", "(JI)Lkotlin/time/c;", BuildConfig.FLAVOR, "input", "e", "(Ljava/lang/CharSequence;)Lkotlin/time/c;", "MIN", "Lkotlin/time/c;", "d", "()Lkotlin/time/c;", "MAX", "c", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final C7323c m30706a(long epochSeconds, int nanosecondAdjustment) {
            return m30707b(epochSeconds, nanosecondAdjustment);
        }

        @NotNull
        /* JADX INFO: renamed from: b */
        public final C7323c m30707b(long epochSeconds, long nanosecondAdjustment) {
            long j10 = nanosecondAdjustment / 1000000000;
            if ((nanosecondAdjustment ^ 1000000000) < 0 && j10 * 1000000000 != nanosecondAdjustment) {
                j10--;
            }
            long j11 = epochSeconds + j10;
            if ((epochSeconds ^ j11) < 0 && (j10 ^ epochSeconds) >= 0) {
                return epochSeconds > 0 ? C7323c.INSTANCE.m30708c() : C7323c.INSTANCE.m30709d();
            }
            if (j11 < -31557014167219200L) {
                return m30709d();
            }
            if (j11 > 31556889864403199L) {
                return m30708c();
            }
            long j12 = nanosecondAdjustment % 1000000000;
            return new C7323c(j11, (int) (j12 + ((((j12 ^ 1000000000) & ((-j12) | j12)) >> 63) & 1000000000)));
        }

        @NotNull
        /* JADX INFO: renamed from: c */
        public final C7323c m30708c() {
            return C7323c.f28322e;
        }

        @NotNull
        /* JADX INFO: renamed from: d */
        public final C7323c m30709d() {
            return C7323c.f28321d;
        }

        @NotNull
        /* JADX INFO: renamed from: e */
        public final C7323c m30710e(@NotNull CharSequence input) {
            Intrinsics.checkNotNullParameter(input, "input");
            return C7324d.m30724n(input).toInstant();
        }

        public Companion() {
        }
    }

    public C7323c(long j10, int i10) {
        this.epochSeconds = j10;
        this.nanosecondsOfSecond = i10;
        if (-31557014167219200L > j10 || j10 >= 31556889864403200L) {
            throw new IllegalArgumentException("Instant exceeds minimum or maximum instant");
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull C7323c other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iM30305g = Intrinsics.m30305g(this.epochSeconds, other.epochSeconds);
        return iM30305g != 0 ? iM30305g : Intrinsics.m30304f(this.nanosecondsOfSecond, other.nanosecondsOfSecond);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getEpochSeconds() {
        return this.epochSeconds;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getNanosecondsOfSecond() {
        return this.nanosecondsOfSecond;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C7323c)) {
            return false;
        }
        C7323c c7323c = (C7323c) other;
        return this.epochSeconds == c7323c.epochSeconds && this.nanosecondsOfSecond == c7323c.nanosecondsOfSecond;
    }

    public int hashCode() {
        return Long.hashCode(this.epochSeconds) + (this.nanosecondsOfSecond * 51);
    }

    @NotNull
    public String toString() {
        return C7324d.m30720j(this);
    }
}
