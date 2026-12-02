package p268l9;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.concurrent.TimeUnit;
import p268l9.InterfaceC7495p;

/* JADX INFO: renamed from: l9.k */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7490k<R extends InterfaceC7495p> {

    /* JADX INFO: renamed from: l9.k$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo31230a(@NonNull Status status);
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo9753c(@NonNull a aVar);

    @NonNull
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: d */
    public abstract R mo9754d(long j10, @NonNull TimeUnit timeUnit);
}
