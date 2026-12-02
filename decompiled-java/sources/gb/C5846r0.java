package gb;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import p100ea.C4155x;
import p169ha.C6151c;
import p169ha.C6158j;
import p169ha.C6163o;
import p268l9.C7480a;
import p291m9.InterfaceC7918e;
import p291m9.InterfaceC7945n;
import p329o9.C9138f;

/* JADX INFO: renamed from: gb.r0 */
/* JADX INFO: loaded from: classes.dex */
public class C5846r0 extends C7480a.a {
    public /* synthetic */ C5846r0(byte[] bArr) {
    }

    @Override // p268l9.C7480a.a
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ C7480a.f mo6421b(Context context, Looper looper, C9138f c9138f, Object obj, InterfaceC7918e interfaceC7918e, InterfaceC7945n interfaceC7945n) {
        C4155x c4155xM20538d = (C4155x) obj;
        if (c4155xM20538d == null) {
            c4155xM20538d = C4155x.m20539a().m20538d();
        }
        C4155x c4155x = c4155xM20538d;
        C6151c c6151c = new C6151c(context, looper, c9138f, c4155x, interfaceC7918e, interfaceC7945n, C6158j.m26762a());
        if (c4155x.f17179o.m26781a()) {
            AtomicReference atomicReference = C6163o.f23515g;
            c6151c.m26746l(C6163o.m26765a((Application) context.getApplicationContext()));
        }
        return c6151c;
    }
}
