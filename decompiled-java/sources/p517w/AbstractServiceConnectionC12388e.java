package p517w;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import p035c.InterfaceC1429b;

/* JADX INFO: renamed from: w.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceConnectionC12388e implements ServiceConnection {
    private Context mApplicationContext;

    /* JADX INFO: renamed from: w.e$a */
    public class a extends C12386c {
        public a(InterfaceC1429b interfaceC1429b, ComponentName componentName, Context context) {
            super(interfaceC1429b, componentName, context);
        }
    }

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, C12386c c12386c);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.mApplicationContext == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        onCustomTabsServiceConnected(componentName, new a(InterfaceC1429b.a.m7701r2(iBinder), componentName, this.mApplicationContext));
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context;
    }
}
