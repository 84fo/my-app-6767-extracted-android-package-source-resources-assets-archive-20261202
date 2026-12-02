package p329o9;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: renamed from: o9.r1 */
/* JADX INFO: loaded from: classes.dex */
public final class C9176r1 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9179s1 f34938a;

    public /* synthetic */ C9176r1(C9179s1 c9179s1, byte[] bArr) {
        Objects.requireNonNull(c9179s1);
        this.f34938a = c9179s1;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            C9179s1 c9179s1 = this.f34938a;
            synchronized (c9179s1.m37514f()) {
                try {
                    C9170p1 c9170p1 = (C9170p1) message.obj;
                    ServiceConnectionC9173q1 serviceConnectionC9173q1 = (ServiceConnectionC9173q1) c9179s1.m37514f().get(c9170p1);
                    if (serviceConnectionC9173q1 != null && serviceConnectionC9173q1.m37490g()) {
                        if (serviceConnectionC9173q1.m37487d()) {
                            serviceConnectionC9173q1.m37484a("GmsClientSupervisor");
                        }
                        c9179s1.m37514f().remove(c9170p1);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        C9179s1 c9179s2 = this.f34938a;
        synchronized (c9179s2.m37514f()) {
            try {
                C9170p1 c9170p2 = (C9170p1) message.obj;
                ServiceConnectionC9173q1 serviceConnectionC9173q2 = (ServiceConnectionC9173q1) c9179s2.m37514f().get(c9170p2);
                if (serviceConnectionC9173q2 != null && serviceConnectionC9173q2.m37488e() == 3) {
                    String strValueOf = String.valueOf(c9170p2);
                    StringBuilder sb2 = new StringBuilder(strValueOf.length() + 47);
                    sb2.append("Timeout waiting for ServiceConnection callback ");
                    sb2.append(strValueOf);
                    Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                    ComponentName componentNameM37492i = serviceConnectionC9173q2.m37492i();
                    if (componentNameM37492i == null) {
                        componentNameM37492i = c9170p2.m37477c();
                    }
                    if (componentNameM37492i == null) {
                        String strM37476b = c9170p2.m37476b();
                        C9177s.m37507l(strM37476b);
                        componentNameM37492i = new ComponentName(strM37476b, "unknown");
                    }
                    serviceConnectionC9173q2.onServiceDisconnected(componentNameM37492i);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return true;
    }
}
