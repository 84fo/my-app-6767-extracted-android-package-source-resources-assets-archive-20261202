package p331ob;

import android.content.ComponentName;
import java.util.Objects;

/* JADX INFO: renamed from: ob.lc */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9402lc implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ComponentName f35649a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ServiceConnectionC9520sc f35650b;

    public RunnableC9402lc(ServiceConnectionC9520sc serviceConnectionC9520sc, ComponentName componentName) {
        this.f35649a = componentName;
        Objects.requireNonNull(serviceConnectionC9520sc);
        this.f35650b = serviceConnectionC9520sc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35650b.f35934c.m38502K(this.f35649a);
    }
}
