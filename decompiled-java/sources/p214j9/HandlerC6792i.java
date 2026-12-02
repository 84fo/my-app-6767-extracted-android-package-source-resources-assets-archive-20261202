package p214j9;

import android.os.Looper;
import android.os.Message;
import p073db.HandlerC3699f;

/* JADX INFO: renamed from: j9.i */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC6792i extends HandlerC3699f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6780c f26213b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC6792i(C6780c c6780c, Looper looper) {
        super(looper);
        this.f26213b = c6780c;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C6780c.m28727g(this.f26213b, message);
    }
}
