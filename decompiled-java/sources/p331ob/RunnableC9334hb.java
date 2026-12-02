package p331ob;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: renamed from: ob.hb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC9334hb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Bundle f35449a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9317gb f35450b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9317gb f35451c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f35452d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9452ob f35453e;

    public RunnableC9334hb(C9452ob c9452ob, Bundle bundle, C9317gb c9317gb, C9317gb c9317gb2, long j10) {
        this.f35449a = bundle;
        this.f35450b = c9317gb;
        this.f35451c = c9317gb2;
        this.f35452d = j10;
        Objects.requireNonNull(c9452ob);
        this.f35453e = c9452ob;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f35453e.m38090A(this.f35449a, this.f35450b, this.f35451c, this.f35452d);
    }
}
