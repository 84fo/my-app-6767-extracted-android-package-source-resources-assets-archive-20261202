package p607z;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import androidx.p637lifecycle.AbstractC0676a0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import p001a0.C0008c0;
import p001a0.C0034p0;
import p020b0.C1073e;
import p036c0.C1430a;
import p117f0.C4765h;
import p144g0.AbstractC5573w;
import p144g0.C5526k0;
import p144g0.C5555r1;
import p144g0.InterfaceC5588z2;
import p297n0.AbstractC8549u;
import p297n0.C8503k3;
import p297n0.EnumC8444a4;
import p297n0.InterfaceC8520o0;
import p297n0.InterfaceC8576z1;
import p353p0.C9821c;
import p353p0.C9840v;
import p433s0.InterfaceC10865m;
import p549x2.C12778g;

/* JADX INFO: renamed from: z.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13626z0 implements InterfaceC8520o0 {

    /* JADX INFO: renamed from: a */
    public final String f49689a;

    /* JADX INFO: renamed from: b */
    public final C0008c0 f49690b;

    /* JADX INFO: renamed from: c */
    public final C4765h f49691c;

    /* JADX INFO: renamed from: e */
    public C13618y f49693e;

    /* JADX INFO: renamed from: j */
    public final C9840v<AbstractC5573w> f49698j;

    /* JADX INFO: renamed from: l */
    public final C8503k3 f49700l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC8576z1 f49701m;

    /* JADX INFO: renamed from: n */
    public final C0034p0 f49702n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC10865m f49703o;

    /* JADX INFO: renamed from: d */
    public final Object f49692d = new Object();

    /* JADX INFO: renamed from: f */
    public C9840v<Integer> f49694f = null;

    /* JADX INFO: renamed from: g */
    public C9840v<Integer> f49695g = null;

    /* JADX INFO: renamed from: h */
    public C9840v<Integer> f49696h = null;

    /* JADX INFO: renamed from: i */
    public C9840v<InterfaceC5588z2> f49697i = null;

    /* JADX INFO: renamed from: k */
    public List<Pair<AbstractC8549u, Executor>> f49699k = null;

    public C13626z0(String str, C0034p0 c0034p0, InterfaceC10865m interfaceC10865m) {
        String str2 = (String) C12778g.m48587g(str);
        this.f49689a = str2;
        this.f49702n = c0034p0;
        C0008c0 c0008c0M64c = c0034p0.m64c(str2);
        this.f49690b = c0008c0M64c;
        this.f49691c = new C4765h(this);
        C8503k3 c8503k3M7704a = C1430a.m7704a(str, c0008c0M64c);
        this.f49700l = c8503k3M7704a;
        this.f49701m = new C13534m2(str, c8503k3M7704a);
        this.f49698j = new C9840v<>(AbstractC5573w.m25400a(AbstractC5573w.b.CLOSED));
        this.f49703o = interfaceC10865m;
    }

    /* JADX INFO: renamed from: B */
    public C4765h m51820B() {
        return this.f49691c;
    }

    /* JADX INFO: renamed from: C */
    public C0008c0 m51821C() {
        return this.f49690b;
    }

    /* JADX INFO: renamed from: D */
    public int m51822D() {
        Integer num = (Integer) this.f49690b.m9a(CameraCharacteristics.SENSOR_ORIENTATION);
        C12778g.m48587g(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: E */
    public int m51823E() {
        Integer num = (Integer) this.f49690b.m9a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        C12778g.m48587g(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: F */
    public boolean m51824F() {
        return C13567q4.m51587b(this.f49690b);
    }

    /* JADX INFO: renamed from: G */
    public void m51825G(C13618y c13618y) {
        synchronized (this.f49692d) {
            try {
                this.f49693e = c13618y;
                C9840v<InterfaceC5588z2> c9840v = this.f49697i;
                if (c9840v != null) {
                    c9840v.m39362u(c13618y.m51787W().m51363j());
                }
                C9840v<Integer> c9840v2 = this.f49694f;
                if (c9840v2 != null) {
                    c9840v2.m39362u(this.f49693e.m51785U().m51747g());
                }
                C9840v<Integer> c9840v3 = this.f49695g;
                if (c9840v3 != null) {
                    c9840v3.m39362u(this.f49693e.m51785U().m51748h());
                }
                C9840v<Integer> c9840v4 = this.f49696h;
                if (c9840v4 != null) {
                    c9840v4.m39362u(this.f49693e.m51775J().m51588c());
                }
                List<Pair<AbstractC8549u, Executor>> list = this.f49699k;
                if (list != null) {
                    for (Pair<AbstractC8549u, Executor> pair : list) {
                        this.f49693e.m51768C((Executor) pair.second, (AbstractC8549u) pair.first);
                    }
                    this.f49699k = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m51826H();
    }

    /* JADX INFO: renamed from: H */
    public final void m51826H() {
        m51827I();
    }

    /* JADX INFO: renamed from: I */
    public final void m51827I() {
        String str;
        int iM51823E = m51823E();
        if (iM51823E == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iM51823E == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iM51823E == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iM51823E == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iM51823E != 4) {
            str = "Unknown value: " + iM51823E;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        C5555r1.m25293e("Camera2CameraInfo", "Device Level: " + str);
    }

    /* JADX INFO: renamed from: J */
    public void m51828J(AbstractC0676a0<AbstractC5573w> abstractC0676a0) {
        this.f49698j.m39362u(abstractC0676a0);
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: a */
    public Set<Integer> mo34756a() {
        int[] iArrM93e = this.f49690b.m13e().m93e();
        if (iArrM93e == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        for (int i10 : iArrM93e) {
            hashSet.add(Integer.valueOf(i10));
        }
        return hashSet;
    }

    @Override // p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: b */
    public AbstractC0676a0<AbstractC5573w> mo25310b() {
        return this.f49698j;
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: c */
    public Set<C5526k0> mo34757c() {
        return C1073e.m5994a(this.f49690b).m5997c();
    }

    @Override // p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: d */
    public int mo6201d() {
        return mo6203w(0);
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: e */
    public String mo6202e() {
        return this.f49689a;
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: f */
    public void mo34758f(Executor executor, AbstractC8549u abstractC8549u) {
        synchronized (this.f49692d) {
            try {
                C13618y c13618y = this.f49693e;
                if (c13618y != null) {
                    c13618y.m51768C(executor, abstractC8549u);
                    return;
                }
                if (this.f49699k == null) {
                    this.f49699k = new ArrayList();
                }
                this.f49699k.add(new Pair<>(abstractC8549u, executor));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: h */
    public Rect mo34760h() {
        Rect rect = (Rect) this.f49690b.m9a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return ("robolectric".equals(Build.FINGERPRINT) && rect == null) ? new Rect(0, 0, 4000, 3000) : (Rect) C12778g.m48587g(rect);
    }

    @Override // p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: i */
    public int mo25311i() {
        Integer num = (Integer) this.f49690b.m9a(CameraCharacteristics.LENS_FACING);
        C12778g.m48582b(num != null, "Unable to get the lens facing of the camera.");
        return C13552o4.m51569a(num.intValue());
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: j */
    public List<Size> mo34761j(int i10) {
        Size[] sizeArrM89a = this.f49690b.m13e().m89a(i10);
        return sizeArrM89a != null ? Arrays.asList(sizeArrM89a) : Collections.EMPTY_LIST;
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: k */
    public Object mo34762k() {
        return this.f49690b.m18j();
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: l */
    public C8503k3 mo34763l() {
        return this.f49700l;
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: m */
    public List<Size> mo34764m(int i10) {
        Size[] sizeArrM95g = this.f49690b.m13e().m95g(i10);
        return sizeArrM95g != null ? Arrays.asList(sizeArrM95g) : Collections.EMPTY_LIST;
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: n */
    public Set<Integer> mo34765n() {
        HashSet hashSet = new HashSet();
        int[] iArr = (int[]) this.f49690b.m9a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        if (iArr != null) {
            for (int i10 : iArr) {
                hashSet.add(Integer.valueOf(i10));
            }
        }
        return hashSet;
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: o */
    public boolean mo34766o() {
        int[] iArr = (int[]) this.f49690b.m9a(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES);
        if (iArr != null) {
            for (int i10 : iArr) {
                if (i10 == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: p */
    public AbstractC0676a0<Integer> mo25312p() {
        synchronized (this.f49692d) {
            try {
                C13618y c13618y = this.f49693e;
                if (c13618y == null) {
                    if (this.f49694f == null) {
                        this.f49694f = new C9840v<>(0);
                    }
                    return this.f49694f;
                }
                C9840v<Integer> c9840v = this.f49694f;
                if (c9840v != null) {
                    return c9840v;
                }
                return c13618y.m51785U().m51747g();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: r */
    public List<Size> mo34768r(Range<Integer> range) {
        Size[] sizeArrM92d;
        try {
            sizeArrM92d = this.f49690b.m13e().m92d(range);
        } catch (IllegalArgumentException e10) {
            C5555r1.m25301m("Camera2CameraInfo", "Can't get high speed resolutions for " + range, e10);
            sizeArrM92d = null;
        }
        return sizeArrM92d != null ? Arrays.asList(sizeArrM92d) : Collections.EMPTY_LIST;
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: s */
    public boolean mo34769s() {
        return C13554o6.m51570a(this.f49690b, 9);
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: t */
    public EnumC8444a4 mo34770t() {
        Integer num = (Integer) this.f49690b.m9a(CameraCharacteristics.SENSOR_INFO_TIMESTAMP_SOURCE);
        C12778g.m48587g(num);
        return num.intValue() != 1 ? EnumC8444a4.UPTIME : EnumC8444a4.REALTIME;
    }

    @Override // p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: u */
    public String mo25313u() {
        return m51823E() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: v */
    public void mo34771v(AbstractC8549u abstractC8549u) {
        synchronized (this.f49692d) {
            try {
                C13618y c13618y = this.f49693e;
                if (c13618y != null) {
                    c13618y.m51796h0(abstractC8549u);
                    return;
                }
                List<Pair<AbstractC8549u, Executor>> list = this.f49699k;
                if (list == null) {
                    return;
                }
                Iterator<Pair<AbstractC8549u, Executor>> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().first == abstractC8549u) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: w */
    public int mo6203w(int i10) {
        return C9821c.m39267a(C9821c.m39268b(i10), m51822D(), 1 == mo25311i());
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: x */
    public InterfaceC8576z1 mo34772x() {
        return this.f49701m;
    }

    @Override // p297n0.InterfaceC8520o0
    /* JADX INFO: renamed from: y */
    public List<Size> mo34773y() {
        Size[] sizeArrM91c = this.f49690b.m13e().m91c();
        return sizeArrM91c != null ? Arrays.asList(sizeArrM91c) : Collections.EMPTY_LIST;
    }

    @Override // p144g0.InterfaceC5561t
    /* JADX INFO: renamed from: z */
    public AbstractC0676a0<InterfaceC5588z2> mo25314z() {
        synchronized (this.f49692d) {
            try {
                C13618y c13618y = this.f49693e;
                if (c13618y == null) {
                    if (this.f49697i == null) {
                        this.f49697i = new C9840v<>(C13490g6.m51358h(this.f49690b));
                    }
                    return this.f49697i;
                }
                C9840v<InterfaceC5588z2> c9840v = this.f49697i;
                if (c9840v != null) {
                    return c9840v;
                }
                return c13618y.m51787W().m51363j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
