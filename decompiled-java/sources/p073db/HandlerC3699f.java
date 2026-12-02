package p073db;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: db.f */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC3699f extends Handler {

    /* JADX INFO: renamed from: a */
    public final Looper f15791a;

    public HandlerC3699f(Looper looper) {
        super(looper);
        this.f15791a = Looper.getMainLooper();
    }

    public HandlerC3699f(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f15791a = Looper.getMainLooper();
    }
}
