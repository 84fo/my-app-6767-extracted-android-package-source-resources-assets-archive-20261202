package p331ob;

import android.os.Bundle;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.pe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9472pe implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f35831a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f35832b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f35833c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9489qe f35834d;

    public RunnableC9472pe(C9489qe c9489qe, String str, String str2, Bundle bundle) {
        this.f35831a = str;
        this.f35832b = str2;
        this.f35833c = bundle;
        Objects.requireNonNull(c9489qe);
        this.f35834d = c9489qe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9570ve c9570ve = this.f35834d.f35865a;
        C9304ff c9304ffM38333N0 = c9570ve.m38333N0();
        long jMo46534a = c9570ve.mo38005e().mo46534a();
        String str = this.f35831a;
        c9570ve.m38358i((C9340i0) C9177s.m37507l(c9304ffM38333N0.m37771R(str, this.f35832b, this.f35833c, "auto", jMo46534a, false, true)), str);
    }
}
