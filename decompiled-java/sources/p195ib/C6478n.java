package p195ib;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import p268l9.AbstractC7487h;
import p329o9.C9138f;

/* JADX INFO: renamed from: ib.n */
/* JADX INFO: loaded from: classes.dex */
public final class C6478n extends C6488x {

    /* JADX INFO: renamed from: g */
    public final C6477m f25083g;

    public C6478n(Context context, Looper looper, AbstractC7487h.a aVar, AbstractC7487h.b bVar, String str, C9138f c9138f) {
        super(context, looper, aVar, bVar, str, c9138f);
        this.f25083g = new C6477m(context, this.f25105f);
    }

    @Override // p329o9.AbstractC9132d, p268l9.C7480a.f
    public final void disconnect() {
        synchronized (this.f25083g) {
            if (isConnected()) {
                try {
                    this.f25083g.m27620b();
                    this.f25083g.m27621c();
                } catch (Exception e10) {
                    Log.e("LocationClientImpl", "Client disconnected before listeners could be cleaned up", e10);
                }
                super.disconnect();
            } else {
                super.disconnect();
            }
            throw th;
        }
    }

    @Override // p329o9.AbstractC9132d
    public final boolean usesClientTelemetry() {
        return true;
    }
}
