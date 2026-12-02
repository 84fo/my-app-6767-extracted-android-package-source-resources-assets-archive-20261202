package p525w8;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import p329o9.C9177s;
import p527wa.C12525c;

/* JADX INFO: renamed from: w8.h */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12517h {

    /* JADX INFO: renamed from: a */
    public static WeakReference f45857a;

    @NonNull
    /* JADX INFO: renamed from: b */
    public static synchronized AbstractC12517h m48083b(@NonNull Context context) {
        C9177s.m37507l(context);
        WeakReference weakReference = f45857a;
        AbstractC12517h abstractC12517h = weakReference == null ? null : (AbstractC12517h) weakReference.get();
        if (abstractC12517h != null) {
            return abstractC12517h;
        }
        C12525c c12525c = new C12525c(context.getApplicationContext());
        f45857a = new WeakReference(c12525c);
        return c12525c;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public abstract Task<Void> mo48084a(@NonNull InterfaceC12510a interfaceC12510a);
}
