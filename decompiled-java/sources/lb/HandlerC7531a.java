package lb;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: lb.a */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC7531a extends Handler {

    /* JADX INFO: renamed from: a */
    public final Looper f28754a;

    public HandlerC7531a(Looper looper) {
        super(looper);
        this.f28754a = Looper.getMainLooper();
    }
}
