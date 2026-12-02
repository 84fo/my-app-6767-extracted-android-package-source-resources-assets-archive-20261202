package p607z;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p001a0.C0013f;
import p001a0.C0034p0;
import p090e0.C4003a;
import p144g0.C5510g0;
import p144g0.C5547p1;
import p144g0.C5555r1;
import p144g0.C5557s;
import p144g0.C5569v;
import p144g0.C5577x;
import p159h0.InterfaceC6073a;
import p297n0.AbstractC8483h1;
import p297n0.C8477g1;
import p297n0.InterfaceC8443a3;
import p297n0.InterfaceC8515n0;
import p297n0.InterfaceC8525p0;
import p433s0.InterfaceC10865m;

/* JADX INFO: renamed from: z.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13436a0 implements InterfaceC8515n0 {

    /* JADX INFO: renamed from: a */
    public final Context f49002a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6073a f49003b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8483h1 f49004c;

    /* JADX INFO: renamed from: d */
    public final C8477g1 f49005d;

    /* JADX INFO: renamed from: e */
    public final C0034p0 f49006e;

    /* JADX INFO: renamed from: f */
    public final C13566q3 f49007f;

    /* JADX INFO: renamed from: g */
    public final long f49008g;

    /* JADX INFO: renamed from: i */
    public final InterfaceC10865m f49010i;

    /* JADX INFO: renamed from: j */
    public final C5510g0 f49011j;

    /* JADX INFO: renamed from: k */
    public final C13565q2 f49012k;

    /* JADX INFO: renamed from: l */
    public final C5569v f49013l;

    /* JADX INFO: renamed from: h */
    public final Map<String, C13626z0> f49009h = new HashMap();

    /* JADX INFO: renamed from: m */
    public final Object f49014m = new Object();

    /* JADX INFO: renamed from: n */
    public List<String> f49015n = new ArrayList();

    public C13436a0(Context context, AbstractC8483h1 abstractC8483h1, C5569v c5569v, long j10, C5510g0 c5510g0, InterfaceC10865m interfaceC10865m) throws C5547p1 {
        this.f49002a = context;
        this.f49004c = abstractC8483h1;
        C0034p0 c0034p0M63b = C0034p0.m63b(context, abstractC8483h1.mo34856c());
        this.f49006e = c0034p0M63b;
        this.f49007f = C13566q3.m51579c(context);
        C4003a c4003a = new C4003a(c0034p0M63b);
        this.f49003b = c4003a;
        C8477g1 c8477g1 = new C8477g1(c4003a, 1);
        this.f49005d = c8477g1;
        c4003a.mo20253c(c8477g1);
        this.f49008g = j10;
        this.f49010i = interfaceC10865m;
        this.f49011j = c5510g0;
        this.f49013l = c5569v;
        try {
            List<String> listAsList = Arrays.asList(c0034p0M63b.m65d());
            this.f49012k = new C13565q2(listAsList, c0034p0M63b, abstractC8483h1.mo34855b());
            mo35104e(listAsList);
        } catch (C0013f e10) {
            throw new C5547p1(C13439a3.m51174a(e10));
        }
    }

    @Override // p297n0.InterfaceC8515n0
    /* JADX INFO: renamed from: b */
    public InterfaceC8525p0 mo34997b(String str) {
        synchronized (this.f49014m) {
            if (!this.f49015n.contains(str)) {
                throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
            }
        }
        return new C13591u0(this.f49002a, this.f49006e, str, m51169h(str), this.f49003b, this.f49005d, this.f49004c.mo34855b(), this.f49004c.mo34856c(), this.f49007f, this.f49008g, this.f49011j);
    }

    @Override // p297n0.InterfaceC8515n0
    /* JADX INFO: renamed from: c */
    public InterfaceC8443a3<List<C5557s>> mo34998c() {
        return this.f49012k;
    }

    @Override // p297n0.InterfaceC8515n0
    /* JADX INFO: renamed from: d */
    public Set<String> mo34999d() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f49014m) {
            linkedHashSet = new LinkedHashSet(this.f49015n);
        }
        return linkedHashSet;
    }

    @Override // p297n0.InterfaceC8535r0
    /* JADX INFO: renamed from: e */
    public void mo35104e(List<String> list) throws C5547p1 {
        try {
            List<String> listM51168g = m51168g(C13621y2.m51818b(this, this.f49013l, new ArrayList(list)));
            synchronized (this.f49014m) {
                try {
                    if (this.f49015n.equals(listM51168g)) {
                        return;
                    }
                    C5555r1.m25289a("Camera2CameraFactory", "Updated available camera list: " + this.f49015n + " -> " + listM51168g);
                    this.f49015n = listM51168g;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (C5547p1 e10) {
            Log.e("Camera2CameraFactory", "Unable to get backward compatible camera ids", e10);
            throw e10;
        }
    }

    @Override // p297n0.InterfaceC8515n0
    /* JADX INFO: renamed from: f */
    public InterfaceC6073a mo35000f() {
        return this.f49003b;
    }

    /* JADX INFO: renamed from: g */
    public final List<String> m51168g(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.equals("0") || str.equals("1")) {
                arrayList.add(str);
            } else if (C13614x2.m51740a(this.f49006e, str)) {
                arrayList.add(str);
            } else {
                C5555r1.m25289a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public C13626z0 m51169h(String str) throws C5577x {
        try {
            C13626z0 c13626z0 = this.f49009h.get(str);
            if (c13626z0 != null) {
                return c13626z0;
            }
            C13626z0 c13626z1 = new C13626z0(str, this.f49006e, this.f49010i);
            this.f49009h.put(str, c13626z1);
            return c13626z1;
        } catch (C0013f e10) {
            throw C13439a3.m51174a(e10);
        }
    }

    @Override // p297n0.InterfaceC8515n0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public C0034p0 mo34996a() {
        return this.f49006e;
    }

    @Override // p297n0.InterfaceC8515n0
    public void shutdown() {
        this.f49003b.shutdown();
        this.f49012k.mo34717h();
    }
}
