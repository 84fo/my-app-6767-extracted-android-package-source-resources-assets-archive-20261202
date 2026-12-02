package p607z;

import android.content.Context;
import android.media.CamcorderProfile;
import android.os.Build;
import android.util.Size;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p001a0.C0034p0;
import p144g0.C5577x;
import p205j0.InterfaceC6709a;
import p297n0.AbstractC8475g;
import p297n0.C8489i1;
import p297n0.EnumC8553u3;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8510m0;
import p297n0.SurfaceConfig;
import p297n0.SurfaceStreamSpecQueryResult;
import p549x2.C12778g;
import p577y.C12997m;

/* JADX INFO: renamed from: z.l2 */
/* JADX INFO: loaded from: classes.dex */
public final class C13526l2 implements InterfaceC8510m0 {

    /* JADX INFO: renamed from: a */
    public final Object f49319a;

    /* JADX INFO: renamed from: b */
    public final Map<String, C13489g5> f49320b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC13483g f49321c;

    /* JADX INFO: renamed from: d */
    public final C0034p0 f49322d;

    /* JADX INFO: renamed from: e */
    public final Context f49323e;

    /* JADX INFO: renamed from: z.l2$a */
    public class a implements InterfaceC13483g {
        @Override // p607z.InterfaceC13483g
        /* JADX INFO: renamed from: a */
        public CamcorderProfile mo51237a(int i10, int i11) {
            return CamcorderProfile.get(i10, i11);
        }

        @Override // p607z.InterfaceC13483g
        /* JADX INFO: renamed from: b */
        public boolean mo51238b(int i10, int i11) {
            return CamcorderProfile.hasProfile(i10, i11);
        }
    }

    public C13526l2(Context context, Object obj, Set<String> set) {
        this(context, new a(), obj, set);
    }

    @Override // p297n0.InterfaceC8510m0
    /* JADX INFO: renamed from: b */
    public SurfaceConfig mo34991b(int i10, String str, int i11, Size size, EnumC8553u3 enumC8553u3) {
        C13489g5 c13489g5 = this.f49320b.get(str);
        C12778g.m48582b(c13489g5 != null, "No such camera id in supported combination list: " + str);
        return c13489g5.m51322a0(i10, i11, size, enumC8553u3);
    }

    @Override // p297n0.InterfaceC8507l2
    /* JADX INFO: renamed from: f */
    public void mo20256f(List<String> list) throws C8489i1 {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.f49319a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f49320b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, m51504i(str));
            }
            synchronized (this.f49319a) {
                try {
                    HashMap map2 = new HashMap();
                    for (String str2 : list) {
                        if (this.f49320b.containsKey(str2)) {
                            map2.put(str2, this.f49320b.get(str2));
                        } else {
                            map2.put(str2, (C13489g5) map.get(str2));
                        }
                    }
                    this.f49320b.clear();
                    this.f49320b.putAll(map2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (C5577x | RuntimeException e10) {
            throw new C8489i1("Failed to create SupportedSurfaceCombination", e10);
        }
    }

    @Override // p297n0.InterfaceC8510m0
    /* JADX INFO: renamed from: g */
    public SurfaceStreamSpecQueryResult mo34992g(int i10, String str, List<AbstractC8475g> list, Map<InterfaceC8492i4<?>, List<Size>> map, boolean z10, boolean z11, boolean z12, boolean z13) {
        C12778g.m48582b(!map.isEmpty(), "No new use cases to be bound.");
        C13489g5 c13489g5 = this.f49320b.get(str);
        C12778g.m48582b(c13489g5 != null, "No such camera id in supported combination list: " + str);
        return c13489g5.m51309K(i10, list, map, z10, z11, z12, z13);
    }

    /* JADX INFO: renamed from: i */
    public final C13489g5 m51504i(String str) {
        InterfaceC6709a c12997m = InterfaceC6709a.f25873b;
        if (Build.VERSION.SDK_INT >= 35) {
            c12997m = new C12997m(this.f49323e, str, this.f49322d);
        }
        return new C13489g5(this.f49323e, str, this.f49322d, this.f49321c, c12997m);
    }

    public C13526l2(Context context, InterfaceC13483g interfaceC13483g, Object obj, Set<String> set) throws C5577x {
        this.f49319a = new Object();
        this.f49320b = new HashMap();
        C12778g.m48587g(interfaceC13483g);
        this.f49321c = interfaceC13483g;
        this.f49323e = context;
        if (obj instanceof C0034p0) {
            this.f49322d = (C0034p0) obj;
        } else {
            this.f49322d = C0034p0.m62a(context);
        }
        try {
            mo20256f(new ArrayList(set));
        } catch (C8489i1 e10) {
            if (!(e10.getCause() instanceof C5577x)) {
                throw new C5577x(3, e10);
            }
            throw ((C5577x) e10.getCause());
        }
    }
}
