package p607z;

import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import p001a0.C0008c0;
import p062d0.C3513w;
import p144g0.AbstractC5576w2;
import p144g0.C5555r1;
import p297n0.AbstractC8551u1;
import p297n0.C8502k2;
import p297n0.C8523o3;
import p297n0.C8567x2;
import p297n0.InterfaceC8484h2;
import p297n0.InterfaceC8492i4;
import p297n0.InterfaceC8498j4;
import p297n0.InterfaceC8516n1;
import p372q0.C10212c;
import p404r0.C10577n;
import p404r0.InterfaceC10566c;
import p433s0.InterfaceC10869q;

/* JADX INFO: renamed from: z.t4 */
/* JADX INFO: loaded from: classes.dex */
public class C13588t4 {

    /* JADX INFO: renamed from: a */
    public AbstractC8551u1 f49497a;

    /* JADX INFO: renamed from: b */
    public C8523o3 f49498b;

    /* JADX INFO: renamed from: d */
    public final Size f49500d;

    /* JADX INFO: renamed from: f */
    public final c f49502f;

    /* JADX INFO: renamed from: e */
    public final C3513w f49501e = new C3513w();

    /* JADX INFO: renamed from: g */
    public C8523o3.c f49503g = null;

    /* JADX INFO: renamed from: c */
    public final b f49499c = new b();

    /* JADX INFO: renamed from: z.t4$a */
    public class a implements InterfaceC10566c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Surface f49504a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SurfaceTexture f49505b;

        public a(Surface surface, SurfaceTexture surfaceTexture) {
            this.f49504a = surface;
            this.f49505b = surfaceTexture;
        }

        @Override // p404r0.InterfaceC10566c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f49504a.release();
            this.f49505b.release();
        }

        @Override // p404r0.InterfaceC10566c
        public void onFailure(Throwable th2) {
            throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th2);
        }
    }

    /* JADX INFO: renamed from: z.t4$b */
    public static class b implements InterfaceC8492i4<AbstractC5576w2> {

        /* JADX INFO: renamed from: P */
        public final InterfaceC8516n1 f49507P;

        public b() {
            C8567x2 c8567x2M35219k0 = C8567x2.m35219k0();
            c8567x2M35219k0.mo35187G(InterfaceC8492i4.f32471y, new C13579s2());
            c8567x2M35219k0.mo35187G(InterfaceC8484h2.f32425j, 34);
            m51626h0(c8567x2M35219k0);
            this.f49507P = c8567x2M35219k0;
        }

        @Override // p297n0.InterfaceC8492i4
        /* JADX INFO: renamed from: X */
        public InterfaceC8498j4.b mo34921X() {
            return InterfaceC8498j4.b.METERING_REPEATING;
        }

        /* JADX INFO: renamed from: h0 */
        public final void m51626h0(C8567x2 c8567x2) {
            c8567x2.mo35187G(InterfaceC10869q.f40280N, C13588t4.class);
            c8567x2.mo35187G(InterfaceC10869q.f40279M, C13588t4.class.getCanonicalName() + "-" + UUID.randomUUID());
        }

        @Override // p297n0.InterfaceC8508l3
        /* JADX INFO: renamed from: n */
        public InterfaceC8516n1 mo6143n() {
            return this.f49507P;
        }
    }

    /* JADX INFO: renamed from: z.t4$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo51503a();
    }

    public C13588t4(C0008c0 c0008c0, C13566q3 c13566q3, c cVar) {
        this.f49502f = cVar;
        Size sizeM51622g = m51622g(c0008c0, c13566q3);
        this.f49500d = sizeM51622g;
        C5555r1.m25289a("MeteringRepeating", "MeteringSession SurfaceTexture size: " + sizeM51622g);
        this.f49498b = m51619d();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m51616a(C13588t4 c13588t4, C8523o3 c8523o3, C8523o3.g gVar) {
        c13588t4.f49498b = c13588t4.m51619d();
        c cVar = c13588t4.f49502f;
        if (cVar != null) {
            cVar.mo51503a();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m51618c() {
        C5555r1.m25289a("MeteringRepeating", "MeteringRepeating clear!");
        AbstractC8551u1 abstractC8551u1 = this.f49497a;
        if (abstractC8551u1 != null) {
            abstractC8551u1.mo35144d();
        }
        this.f49497a = null;
    }

    /* JADX INFO: renamed from: d */
    public C8523o3 m51619d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(this.f49500d.getWidth(), this.f49500d.getHeight());
        Surface surface = new Surface(surfaceTexture);
        C8523o3.b bVarM35026r = C8523o3.b.m35026r(this.f49499c, this.f49500d);
        bVarM35026r.m35028B(1);
        C8502k2 c8502k2 = new C8502k2(surface);
        this.f49497a = c8502k2;
        C10577n.m41839j(c8502k2.m35151k(), new a(surface, surfaceTexture), C10212c.m40915b());
        bVarM35026r.m35041l(this.f49497a);
        C8523o3.c cVar = this.f49503g;
        if (cVar != null) {
            cVar.m35055b();
        }
        C8523o3.c cVar2 = new C8523o3.c(new C8523o3.d() { // from class: z.r4
            @Override // p297n0.C8523o3.d
            /* JADX INFO: renamed from: a */
            public final void mo6096a(C8523o3 c8523o3, C8523o3.g gVar) {
                C13588t4.m51616a(this.f49463a, c8523o3, gVar);
            }
        });
        this.f49503g = cVar2;
        bVarM35026r.m35049u(cVar2);
        return bVarM35026r.m35045p();
    }

    /* JADX INFO: renamed from: e */
    public Size m51620e() {
        return this.f49500d;
    }

    /* JADX INFO: renamed from: f */
    public String m51621f() {
        return "MeteringRepeating";
    }

    /* JADX INFO: renamed from: g */
    public final Size m51622g(C0008c0 c0008c0, C13566q3 c13566q3) {
        Size[] sizeArrM95g = c0008c0.m13e().m95g(34);
        if (sizeArrM95g == null) {
            C5555r1.m25291c("MeteringRepeating", "Can not get output size list.");
            return new Size(0, 0);
        }
        Size[] sizeArrM18601a = this.f49501e.m18601a(sizeArrM95g);
        List listAsList = Arrays.asList(sizeArrM18601a);
        Collections.sort(listAsList, new Comparator() { // from class: z.s4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
            }
        });
        Size sizeM51584f = c13566q3.m51584f();
        long jMin = Math.min(((long) sizeM51584f.getWidth()) * ((long) sizeM51584f.getHeight()), 307200L);
        int length = sizeArrM18601a.length;
        Size size = null;
        int i10 = 0;
        while (i10 < length) {
            Size size2 = sizeArrM18601a[i10];
            long width = ((long) size2.getWidth()) * ((long) size2.getHeight());
            if (width == jMin) {
                return size2;
            }
            if (width > jMin) {
                if (size == null) {
                    break;
                }
                return size;
            }
            i10++;
            size = size2;
        }
        return (Size) listAsList.get(0);
    }

    /* JADX INFO: renamed from: h */
    public C8523o3 m51623h() {
        return this.f49498b;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC8492i4<?> m51624i() {
        return this.f49499c;
    }
}
