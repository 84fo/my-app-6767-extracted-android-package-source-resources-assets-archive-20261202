package p150g6;

import android.annotation.SuppressLint;
import androidx.work.C0838b;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p087dv.InterfaceC3920h;
import p583y5.C13119o0;
import p638kotlin.Metadata;

/* JADX INFO: renamed from: g6.k0 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0019\u0010\nJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001aH'¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH'¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010#\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b#\u0010\u0018J\u001f\u0010%\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0014H'¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b'\u0010(J\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b)\u0010\u0011J\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010*\u001a\u00020\u0007H'¢\u0006\u0004\b+\u0010\u0011J\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\r\u001a\u00020\u0007H'¢\u0006\u0004\b,\u0010\u0011J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H'¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u00072\u0006\u00101\u001a\u00020\u001eH'¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0014H'¢\u0006\u0004\b4\u00105J\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u00106\u001a\u00020\u0014H'¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\b9\u0010:J\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010;\u001a\u00020\u0014H'¢\u0006\u0004\b<\u00108J\u0015\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\b=\u0010:J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH'¢\u0006\u0004\b>\u0010:J\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020\u000e2\u0006\u0010?\u001a\u00020\u001eH'¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\bB\u0010\u0006J\u000f\u0010C\u001a\u00020\u0014H'¢\u0006\u0004\bC\u00105J\u001f\u0010E\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u0014H'¢\u0006\u0004\bE\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006FÀ\u0006\u0001"}, m29992d2 = {"Lg6/k0;", BuildConfig.FLAVOR, "Lg6/j0;", "workSpec", BuildConfig.FLAVOR, "o", "(Lg6/j0;)V", BuildConfig.FLAVOR, "id", "a", "(Ljava/lang/String;)V", "h", "(Ljava/lang/String;)Lg6/j0;", "name", BuildConfig.FLAVOR, "Lg6/j0$b;", "r", "(Ljava/lang/String;)Ljava/util/List;", "Ly5/o0$c;", "state", BuildConfig.FLAVOR, "j", "(Ly5/o0$c;Ljava/lang/String;)I", "i", "(Ljava/lang/String;)I", "b", "Landroidx/work/b;", "output", "u", "(Ljava/lang/String;Landroidx/work/b;)V", BuildConfig.FLAVOR, "enqueueTime", "v", "(Ljava/lang/String;J)V", "z", "y", "overrideGeneration", "B", "(Ljava/lang/String;I)V", "g", "(Ljava/lang/String;)Ly5/o0$c;", "l", "tag", "k", "f", "Ldv/h;", BuildConfig.FLAVOR, "s", "()Ldv/h;", "startTime", "q", "(Ljava/lang/String;J)I", "n", "()I", "schedulerLimit", "t", "(I)Ljava/util/List;", "x", "()Ljava/util/List;", "maxLimit", "m", "e", "w", "startingAt", "c", "(J)Ljava/util/List;", "p", "A", "stopReason", "d", "work-runtime_release"}, m29993k = 1, m29994mv = {2, 1, 0}, m29996xi = 48)
@SuppressLint({"UnknownNullness"})
public interface InterfaceC5673k0 {
    /* JADX INFO: renamed from: A */
    int mo25595A();

    /* JADX INFO: renamed from: B */
    void mo25596B(@NotNull String id2, int overrideGeneration);

    /* JADX INFO: renamed from: a */
    void mo25597a(@NotNull String id2);

    /* JADX INFO: renamed from: b */
    void mo25598b(@NotNull String id2);

    @NotNull
    /* JADX INFO: renamed from: c */
    List<C5670j0> mo25599c(long startingAt);

    /* JADX INFO: renamed from: d */
    void mo25600d(@NotNull String id2, int stopReason);

    @NotNull
    /* JADX INFO: renamed from: e */
    List<C5670j0> mo25601e();

    @NotNull
    /* JADX INFO: renamed from: f */
    List<String> mo25602f(@NotNull String name);

    @Nullable
    /* JADX INFO: renamed from: g */
    C13119o0.c mo25603g(@NotNull String id2);

    @Nullable
    /* JADX INFO: renamed from: h */
    C5670j0 mo25604h(@NotNull String id2);

    /* JADX INFO: renamed from: i */
    int mo25605i(@NotNull String id2);

    /* JADX INFO: renamed from: j */
    int mo25606j(@NotNull C13119o0.c state, @NotNull String id2);

    @NotNull
    /* JADX INFO: renamed from: k */
    List<String> mo25607k(@NotNull String tag);

    @NotNull
    /* JADX INFO: renamed from: l */
    List<C0838b> mo25608l(@NotNull String id2);

    @NotNull
    /* JADX INFO: renamed from: m */
    List<C5670j0> mo25609m(int maxLimit);

    /* JADX INFO: renamed from: n */
    int mo25610n();

    /* JADX INFO: renamed from: o */
    void mo25611o(@NotNull C5670j0 workSpec);

    /* JADX INFO: renamed from: p */
    void mo25612p(@NotNull C5670j0 workSpec);

    /* JADX INFO: renamed from: q */
    int mo25613q(@NotNull String id2, long startTime);

    @NotNull
    /* JADX INFO: renamed from: r */
    List<C5670j0.IdAndState> mo25614r(@NotNull String name);

    @NotNull
    /* JADX INFO: renamed from: s */
    InterfaceC3920h<Boolean> mo25615s();

    @NotNull
    /* JADX INFO: renamed from: t */
    List<C5670j0> mo25616t(int schedulerLimit);

    /* JADX INFO: renamed from: u */
    void mo25617u(@NotNull String id2, @NotNull C0838b output);

    /* JADX INFO: renamed from: v */
    void mo25618v(@NotNull String id2, long enqueueTime);

    @NotNull
    /* JADX INFO: renamed from: w */
    List<C5670j0> mo25619w();

    @NotNull
    /* JADX INFO: renamed from: x */
    List<C5670j0> mo25620x();

    /* JADX INFO: renamed from: y */
    int mo25621y(@NotNull String id2);

    /* JADX INFO: renamed from: z */
    int mo25622z(@NotNull String id2);
}
