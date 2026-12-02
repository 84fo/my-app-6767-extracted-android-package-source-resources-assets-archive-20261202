package p291m9;

import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import p329o9.C9177s;

/* JADX INFO: renamed from: m9.l */
/* JADX INFO: loaded from: classes.dex */
public class C7939l {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static <L> C7936k<L> m32545a(@NonNull L l10, @NonNull Looper looper, @NonNull String str) {
        C9177s.m37508m(l10, "Listener must not be null");
        C9177s.m37508m(looper, "Looper must not be null");
        C9177s.m37508m(str, "Listener type must not be null");
        return new C7936k<>(looper, l10, str);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static <L> C7936k<L> m32546b(@NonNull L l10, @NonNull Executor executor, @NonNull String str) {
        C9177s.m37508m(l10, "Listener must not be null");
        C9177s.m37508m(executor, "Executor must not be null");
        C9177s.m37508m(str, "Listener type must not be null");
        return new C7936k<>(executor, l10, str);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static <L> C7936k.a<L> m32547c(@NonNull L l10, @NonNull String str) {
        C9177s.m37508m(l10, "Listener must not be null");
        C9177s.m37508m(str, "Listener type must not be null");
        C9177s.m37502g(str, "Listener type must not be empty");
        return new C7936k.a<>(l10, str);
    }
}
