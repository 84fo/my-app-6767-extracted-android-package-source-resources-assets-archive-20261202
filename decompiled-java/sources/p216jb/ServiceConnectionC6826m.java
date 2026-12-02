package p216jb;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: renamed from: jb.m */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC6826m implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6828o f26255a;

    public /* synthetic */ ServiceConnectionC6826m(C6828o c6828o, C6827n c6827n) {
        Objects.requireNonNull(c6828o);
        this.f26255a = c6828o;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C6828o c6828o = this.f26255a;
        c6828o.f26258b.m28768c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        c6828o.m28790c().post(new C6824k(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        C6828o c6828o = this.f26255a;
        c6828o.f26258b.m28768c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        c6828o.m28790c().post(new C6825l(this));
    }
}
