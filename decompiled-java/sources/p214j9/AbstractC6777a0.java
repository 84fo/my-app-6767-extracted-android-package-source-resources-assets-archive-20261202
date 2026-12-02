package p214j9;

import android.os.Bundle;
import android.util.Log;
import p457tb.C11292k;

/* JADX INFO: renamed from: j9.a0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6777a0 {

    /* JADX INFO: renamed from: a */
    public final int f26178a;

    /* JADX INFO: renamed from: b */
    public final C11292k f26179b = new C11292k();

    /* JADX INFO: renamed from: c */
    public final int f26180c;

    /* JADX INFO: renamed from: d */
    public final Bundle f26181d;

    public AbstractC6777a0(int i10, int i11, Bundle bundle) {
        this.f26178a = i10;
        this.f26180c = i11;
        this.f26181d = bundle;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo28719a(Bundle bundle);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo28720b();

    /* JADX INFO: renamed from: c */
    public final void m28721c(C6779b0 c6779b0) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + c6779b0.toString());
        }
        this.f26179b.m44263b(c6779b0);
    }

    /* JADX INFO: renamed from: d */
    public final void m28722d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(obj));
        }
        this.f26179b.m44264c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f26180c + " id=" + this.f26178a + " oneWay=" + mo28720b() + "}";
    }
}
