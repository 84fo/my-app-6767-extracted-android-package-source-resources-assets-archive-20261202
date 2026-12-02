package p291m9;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import p329o9.C9126b;
import p457tb.C11292k;

/* JADX INFO: renamed from: m9.v */
/* JADX INFO: loaded from: classes.dex */
public class C7969v {
    /* JADX INFO: renamed from: a */
    public static <ResultT> void m32602a(@NonNull Status status, ResultT resultt, @NonNull C11292k<ResultT> c11292k) {
        if (status.m9749F3()) {
            c11292k.m44264c(resultt);
        } else {
            c11292k.m44263b(C9126b.m37398a(status));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m32603b(@NonNull Status status, @NonNull C11292k<Void> c11292k) {
        m32602a(status, null, c11292k);
    }

    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: c */
    public static <ResultT> boolean m32604c(@NonNull Status status, ResultT resultt, @NonNull C11292k<ResultT> c11292k) {
        return status.m9749F3() ? c11292k.m44266e(resultt) : c11292k.m44265d(C9126b.m37398a(status));
    }
}
