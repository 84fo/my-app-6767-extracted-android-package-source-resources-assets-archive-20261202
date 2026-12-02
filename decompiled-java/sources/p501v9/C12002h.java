package p501v9;

import android.os.SystemClock;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: v9.h */
/* JADX INFO: loaded from: classes.dex */
public class C12002h implements InterfaceC11999e {

    /* JADX INFO: renamed from: a */
    public static final C12002h f44010a = new C12002h();

    @NonNull
    /* JADX INFO: renamed from: d */
    public static InterfaceC11999e m46540d() {
        return f44010a;
    }

    @Override // p501v9.InterfaceC11999e
    /* JADX INFO: renamed from: a */
    public final long mo46534a() {
        return System.currentTimeMillis();
    }

    @Override // p501v9.InterfaceC11999e
    /* JADX INFO: renamed from: b */
    public final long mo46535b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // p501v9.InterfaceC11999e
    /* JADX INFO: renamed from: c */
    public final long mo46536c() {
        return System.nanoTime();
    }
}
