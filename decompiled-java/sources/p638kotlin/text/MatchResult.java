package p638kotlin.text;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.Intrinsics;
import p638kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u000fR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m29992d2 = {"Lkotlin/text/MatchResult;", BuildConfig.FLAVOR, "Lkotlin/ranges/IntRange;", "c", "()Lkotlin/ranges/IntRange;", "range", BuildConfig.FLAVOR, "getValue", "()Ljava/lang/String;", "value", "Lkotlin/text/i;", "d", "()Lkotlin/text/i;", "groups", BuildConfig.FLAVOR, "b", "()Ljava/util/List;", "groupValues", "Lkotlin/text/MatchResult$b;", "a", "()Lkotlin/text/MatchResult$b;", "destructured", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public interface MatchResult {

    /* JADX INFO: renamed from: kotlin.text.MatchResult$a */
    @Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C7288a {
        @NotNull
        /* JADX INFO: renamed from: a */
        public static C7289b m30436a(@NotNull MatchResult matchResult) {
            return new C7289b(matchResult);
        }
    }

    /* JADX INFO: renamed from: kotlin.text.MatchResult$b */
    @Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m29992d2 = {"Lkotlin/text/MatchResult$b;", BuildConfig.FLAVOR, "Lkotlin/text/MatchResult;", "match", "<init>", "(Lkotlin/text/MatchResult;)V", "a", "Lkotlin/text/MatchResult;", "()Lkotlin/text/MatchResult;", "kotlin-stdlib"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
    public static final class C7289b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final MatchResult match;

        public C7289b(@NotNull MatchResult match) {
            Intrinsics.checkNotNullParameter(match, "match");
            this.match = match;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MatchResult getMatch() {
            return this.match;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    C7289b mo30432a();

    @NotNull
    /* JADX INFO: renamed from: b */
    List<String> mo30433b();

    @NotNull
    /* JADX INFO: renamed from: c */
    IntRange mo30434c();

    @NotNull
    /* JADX INFO: renamed from: d */
    InterfaceC7303i getGroups();

    @NotNull
    String getValue();
}
