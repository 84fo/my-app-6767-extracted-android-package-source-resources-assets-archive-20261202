package p046cb;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: cb.j */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC1530j extends Handler {

    /* JADX INFO: renamed from: a */
    public final Looper f6417a;

    public HandlerC1530j(Looper looper) {
        super(looper);
        this.f6417a = Looper.getMainLooper();
    }

    public HandlerC1530j(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f6417a = Looper.getMainLooper();
    }
}
