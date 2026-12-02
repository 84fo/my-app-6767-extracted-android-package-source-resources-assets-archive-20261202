package p242k9;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import p046cb.HandlerC1530j;

/* JADX INFO: renamed from: k9.p */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"HandlerLeak"})
public final class HandlerC7066p extends HandlerC1530j {

    /* JADX INFO: renamed from: b */
    public final Context f27780b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7044e f27781c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC7066p(C7044e c7044e, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f27781c = c7044e;
        this.f27780b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i10);
            return;
        }
        C7044e c7044e = this.f27781c;
        int iMo29540g = c7044e.mo29540g(this.f27780b);
        if (c7044e.mo29542j(iMo29540g)) {
            this.f27781c.m29547q(this.f27780b, iMo29540g);
        }
    }
}
