package p457tb;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;

/* JADX INFO: renamed from: tb.d */
/* JADX INFO: loaded from: classes.dex */
public final class C11278d extends IllegalStateException {
    public C11278d(String str, Throwable th2) {
        super(str, th2);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static IllegalStateException m44253a(@NonNull Task<?> task) {
        String strConcat;
        if (!task.mo12269m()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception exception = task.getException();
        if (exception != null) {
            strConcat = "failure";
        } else if (task.isSuccessful()) {
            strConcat = "result ".concat(String.valueOf(task.getResult()));
        } else {
            strConcat = task.mo12268l() ? "cancellation" : "unknown issue";
        }
        return new C11278d("Complete with: ".concat(strConcat), exception);
    }
}
