package p101eb;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: eb.p */
/* JADX INFO: loaded from: classes.dex */
public class HandlerC4173p extends Handler {

    /* JADX INFO: renamed from: a */
    public final Looper f17197a;

    public HandlerC4173p(Looper looper) {
        super(looper);
        this.f17197a = Looper.getMainLooper();
    }

    public HandlerC4173p(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f17197a = Looper.getMainLooper();
    }
}
