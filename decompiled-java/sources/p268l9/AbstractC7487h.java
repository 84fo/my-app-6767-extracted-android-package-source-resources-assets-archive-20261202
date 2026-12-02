package p268l9;

import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.AbstractC1806a;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p291m9.InterfaceC7957r;

/* JADX INFO: renamed from: l9.h */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractC7487h {

    /* JADX INFO: renamed from: a */
    public static final Set f28718a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: l9.h$a */
    @Deprecated
    public interface a extends InterfaceC7918e {
    }

    /* JADX INFO: renamed from: l9.h$b */
    @Deprecated
    public interface b extends InterfaceC7945n {
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public static Set<AbstractC7487h> m31225b() {
        Set<AbstractC7487h> set = f28718a;
        synchronized (set) {
        }
        return set;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    /* JADX INFO: renamed from: a */
    public <A extends C7480a.b, T extends AbstractC1806a<? extends InterfaceC7495p, A>> T mo31226a(@NonNull T t8) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public Looper mo31227c() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: d */
    public boolean m31228d(@NonNull InterfaceC7957r interfaceC7957r) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: e */
    public void m31229e() {
        throw new UnsupportedOperationException();
    }
}
