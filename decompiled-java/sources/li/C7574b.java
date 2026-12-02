package li;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p638kotlin.Metadata;
import p638kotlin.collections.C7220p;

/* JADX INFO: renamed from: li.b */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m29991d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0007\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0006\u0010\u0004\"\u0017\u0010\t\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\b\u0010\u0004\"\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\n8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\u0001\u0010\f¨\u0006\u000e"}, m29992d2 = {"Lli/a;", "a", "Lli/a;", "c", "()Lli/a;", "THREE_DAY_ROLL", "b", "TEN_DAY_ROLL", "d", "TWENTY_DAY_ROLL", BuildConfig.FLAVOR, "Ljava/util/List;", "()Ljava/util/List;", "STREAK_ACHIEVEMENTS", "NativeShell_googleProdRelease"}, m29993k = 2, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C7574b {

    /* JADX INFO: renamed from: a */
    @NotNull
    public static final Achievement f28889a;

    /* JADX INFO: renamed from: b */
    @NotNull
    public static final Achievement f28890b;

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final Achievement f28891c;

    /* JADX INFO: renamed from: d */
    @NotNull
    public static final List<Achievement> f28892d;

    static {
        Achievement achievement = new Achievement(C7584l.m31454b("Achievement3DayRoll"), C7582j.m31440b("CgkIyM-UotMBEAIQDg"), null);
        f28889a = achievement;
        Achievement achievement2 = new Achievement(C7584l.m31454b("Achievement10DayRoll"), C7582j.m31440b("CgkIyM-UotMBEAIQDw"), null);
        f28890b = achievement2;
        Achievement achievement3 = new Achievement(C7584l.m31454b("Achievement20DayRoll"), C7582j.m31440b("CgkIyM-UotMBEAIQEA"), null);
        f28891c = achievement3;
        f28892d = C7220p.m30218n(achievement, achievement2, achievement3);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static final List<Achievement> m31396a() {
        return f28892d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public static final Achievement m31397b() {
        return f28890b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public static final Achievement m31398c() {
        return f28889a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public static final Achievement m31399d() {
        return f28891c;
    }
}
