package p525w8;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import p329o9.C9177s;
import p527wa.C12550o0;

/* JADX INFO: renamed from: w8.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12511b {

    /* JADX INFO: renamed from: a */
    public static WeakReference f45853a;

    @NonNull
    /* JADX INFO: renamed from: a */
    public static synchronized AbstractC12511b m48078a(@NonNull Context context) {
        C9177s.m37507l(context);
        WeakReference weakReference = f45853a;
        AbstractC12511b abstractC12511b = weakReference == null ? null : (AbstractC12511b) weakReference.get();
        if (abstractC12511b != null) {
            return abstractC12511b;
        }
        C12550o0 c12550o0 = new C12550o0(context.getApplicationContext());
        f45853a = new WeakReference(c12550o0);
        return c12550o0;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public abstract Task<Void> mo48079b(@NonNull String... strArr);

    @NonNull
    /* JADX INFO: renamed from: c */
    public abstract Task<Void> mo48080c();

    @NonNull
    /* JADX INFO: renamed from: d */
    public abstract Task<Void> mo48081d(@NonNull InterfaceC12516g... interfaceC12516gArr);
}
