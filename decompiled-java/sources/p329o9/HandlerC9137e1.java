package p329o9;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;
import p101eb.HandlerC4173p;
import p242k9.C7038b;

/* JADX INFO: renamed from: o9.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC9137e1 extends HandlerC4173p {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9132d f34829b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC9137e1(AbstractC9132d abstractC9132d, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC9132d);
        this.f34829b = abstractC9132d;
    }

    /* JADX INFO: renamed from: a */
    public static final void m37402a(Message message) {
        AbstractC9140f1 abstractC9140f1 = (AbstractC9140f1) message.obj;
        if (abstractC9140f1 != null) {
            abstractC9140f1.m37432c();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m37403b(Message message) {
        int i10 = message.what;
        return i10 == 2 || i10 == 1 || i10 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        AbstractC9132d abstractC9132d = this.f34829b;
        if (abstractC9132d.zzd.get() != message.arg1) {
            if (m37403b(message)) {
                m37402a(message);
                return;
            }
            return;
        }
        int i10 = message.what;
        if ((i10 == 1 || i10 == 7 || ((i10 == 4 && !abstractC9132d.enableLocalFallback()) || message.what == 5)) && !abstractC9132d.isConnecting()) {
            m37402a(message);
            return;
        }
        int i11 = message.what;
        if (i11 == 4) {
            abstractC9132d.zzn(new C7038b(message.arg2));
            if (abstractC9132d.zzg() && !abstractC9132d.zzo()) {
                abstractC9132d.zzd(3, null);
                return;
            }
            C7038b c7038bZzm = abstractC9132d.zzm() != null ? abstractC9132d.zzm() : new C7038b(8);
            abstractC9132d.zzc.mo32557c(c7038bZzm);
            abstractC9132d.onConnectionFailed(c7038bZzm);
            return;
        }
        if (i11 == 5) {
            C7038b c7038bZzm2 = abstractC9132d.zzm() != null ? abstractC9132d.zzm() : new C7038b(8);
            abstractC9132d.zzc.mo32557c(c7038bZzm2);
            abstractC9132d.onConnectionFailed(c7038bZzm2);
            return;
        }
        if (i11 == 3) {
            Object obj = message.obj;
            C7038b c7038b = new C7038b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            abstractC9132d.zzc.mo32557c(c7038b);
            abstractC9132d.onConnectionFailed(c7038b);
            return;
        }
        if (i11 == 6) {
            abstractC9132d.zzd(5, null);
            if (abstractC9132d.zzk() != null) {
                abstractC9132d.zzk().onConnectionSuspended(message.arg2);
            }
            abstractC9132d.onConnectionSuspended(message.arg2);
            abstractC9132d.zze(5, 1, null);
            return;
        }
        if (i11 == 2 && !abstractC9132d.isConnected()) {
            m37402a(message);
            return;
        }
        if (m37403b(message)) {
            ((AbstractC9140f1) message.obj).m37431b();
            return;
        }
        int i12 = message.what;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 34);
        sb2.append("Don't know how to handle message: ");
        sb2.append(i12);
        Log.wtf("GmsClient", sb2.toString(), new Exception());
    }
}
