package p607z;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p297n0.C8523o3;
import p297n0.C8538r3;
import p297n0.InterfaceC8513m3;
import p549x2.C12778g;

/* JADX INFO: renamed from: z.r2 */
/* JADX INFO: loaded from: classes.dex */
public class C13572r2 implements InterfaceC8513m3 {

    /* JADX INFO: renamed from: b */
    public C13519k3 f49456b;

    /* JADX INFO: renamed from: c */
    public List<C8538r3> f49457c;

    /* JADX INFO: renamed from: e */
    public volatile C8523o3 f49459e;

    /* JADX INFO: renamed from: a */
    public final Object f49455a = new Object();

    /* JADX INFO: renamed from: d */
    public volatile boolean f49458d = false;

    public C13572r2(C13519k3 c13519k3, List<C8538r3> list) {
        C12778g.m48582b(c13519k3.f49288j == C13519k3.c.OPENED, "CaptureSession state must be OPENED. Current state:" + c13519k3.f49288j);
        this.f49456b = c13519k3;
        this.f49457c = Collections.unmodifiableList(new ArrayList(list));
    }

    /* JADX INFO: renamed from: a */
    public void m51592a() {
        synchronized (this.f49455a) {
            this.f49458d = true;
            this.f49456b = null;
            this.f49459e = null;
            this.f49457c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m51593b(C8523o3 c8523o3) {
        synchronized (this.f49455a) {
            this.f49459e = c8523o3;
        }
    }
}
