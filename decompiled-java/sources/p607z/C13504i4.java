package p607z;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import p297n0.AbstractC8568x3;
import p297n0.C8558v3;
import p297n0.EnumC8553u3;
import p297n0.SurfaceConfig;

/* JADX INFO: renamed from: z.i4 */
/* JADX INFO: loaded from: classes.dex */
public final class C13504i4 {
    /* JADX INFO: renamed from: a */
    public static List<C8558v3> m51441a(SurfaceConfig.b bVar, SurfaceConfig.b bVar2) {
        ArrayList arrayList = new ArrayList();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        arrayList.add(new C8558v3(SurfaceConfig.m35190c(dVar, bVar), SurfaceConfig.m35190c(SurfaceConfig.d.JPEG, bVar2)));
        arrayList.add(new C8558v3(SurfaceConfig.m35190c(dVar, bVar), SurfaceConfig.m35190c(SurfaceConfig.d.JPEG_R, bVar2)));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static List<C8558v3> m51442b(Size size, AbstractC8568x3 abstractC8568x3) {
        ArrayList arrayList = new ArrayList();
        SurfaceConfig surfaceConfigM35193k = SurfaceConfig.m35193k(34, size, abstractC8568x3);
        C8558v3 c8558v3 = new C8558v3();
        c8558v3.m35181a(surfaceConfigM35193k);
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        c8558v4.m35181a(surfaceConfigM35193k);
        c8558v4.m35181a(surfaceConfigM35193k);
        arrayList.add(c8558v4);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static List<C8558v3> m51443c() {
        ArrayList arrayList = new ArrayList();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32728h;
        arrayList.add(new C8558v3(SurfaceConfig.m35190c(dVar, bVar)));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32725e;
        arrayList.add(new C8558v3(SurfaceConfig.m35190c(dVar, bVar2)));
        SurfaceConfig.b bVar3 = SurfaceConfig.b.f32735o;
        arrayList.addAll(m51441a(bVar, bVar3));
        SurfaceConfig.b bVar4 = SurfaceConfig.b.f32731k;
        arrayList.addAll(m51441a(bVar, bVar4));
        arrayList.addAll(m51441a(bVar, SurfaceConfig.b.f32730j));
        arrayList.addAll(m51441a(bVar, bVar));
        arrayList.addAll(m51441a(bVar2, bVar3));
        arrayList.addAll(m51441a(bVar2, bVar4));
        arrayList.addAll(m51441a(bVar2, bVar));
        SurfaceConfig.b bVar5 = SurfaceConfig.b.f32724d;
        SurfaceConfig.b bVar6 = SurfaceConfig.b.f32734n;
        arrayList.addAll(m51441a(bVar5, bVar6));
        arrayList.addAll(m51441a(SurfaceConfig.b.f32727g, bVar6));
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static List<C8558v3> m51444d(int i10, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(m51449i());
        if (i10 == 0 || i10 == 4 || i10 == 1 || i10 == 3) {
            arrayList.addAll(m51451k());
        }
        if (i10 == 1 || i10 == 3) {
            arrayList.addAll(m51448h());
        }
        if (z10) {
            arrayList.addAll(m51453m());
        }
        if (z11 && i10 == 0) {
            arrayList.addAll(m51446f());
        }
        if (i10 == 3) {
            arrayList.addAll(m51450j());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static List<C8558v3> m51445e() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32733m;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32726f;
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar3, bVar));
        arrayList.add(c8558v5);
        C8558v3 c8558v6 = new C8558v3();
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v6);
        C8558v3 c8558v7 = new C8558v3();
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v7);
        C8558v3 c8558v8 = new C8558v3();
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        SurfaceConfig.b bVar3 = SurfaceConfig.b.f32732l;
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar, bVar3));
        arrayList.add(c8558v8);
        C8558v3 c8558v9 = new C8558v3();
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar, bVar3));
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar2, bVar3));
        arrayList.add(c8558v9);
        C8558v3 c8558v10 = new C8558v3();
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar, bVar3));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar3, bVar3));
        arrayList.add(c8558v10);
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public static List<C8558v3> m51446f() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32726f;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32733m;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v5);
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static List<C8558v3> m51447g() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.YUV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32729i;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.PRIV;
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar3, bVar));
        arrayList.add(c8558v5);
        C8558v3 c8558v6 = new C8558v3();
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32725e;
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar3, bVar));
        arrayList.add(c8558v6);
        C8558v3 c8558v7 = new C8558v3();
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar3, bVar));
        arrayList.add(c8558v7);
        C8558v3 c8558v8 = new C8558v3();
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v8);
        C8558v3 c8558v9 = new C8558v3();
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v9);
        C8558v3 c8558v10 = new C8558v3();
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v10);
        C8558v3 c8558v11 = new C8558v3();
        c8558v11.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v11.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v11);
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static List<C8558v3> m51448h() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32726f;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32733m;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v5);
        C8558v3 c8558v6 = new C8558v3();
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v6.m35181a(SurfaceConfig.m35190c(SurfaceConfig.d.JPEG, bVar2));
        arrayList.add(c8558v6);
        C8558v3 c8558v7 = new C8558v3();
        SurfaceConfig.b bVar3 = SurfaceConfig.b.f32723c;
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar3));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v7);
        C8558v3 c8558v8 = new C8558v3();
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar2, bVar3));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v8);
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static List<C8558v3> m51449i() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32733m;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.JPEG;
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.YUV;
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar3, bVar));
        arrayList.add(c8558v5);
        C8558v3 c8558v6 = new C8558v3();
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32726f;
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v6);
        C8558v3 c8558v7 = new C8558v3();
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v7);
        C8558v3 c8558v8 = new C8558v3();
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        arrayList.add(c8558v8);
        C8558v3 c8558v9 = new C8558v3();
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        arrayList.add(c8558v9);
        C8558v3 c8558v10 = new C8558v3();
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v10);
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public static List<C8558v3> m51450j() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32726f;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32723c;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        SurfaceConfig.b bVar3 = SurfaceConfig.b.f32733m;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar2, bVar3));
        SurfaceConfig.d dVar3 = SurfaceConfig.d.RAW;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar3, bVar3));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        c8558v4.m35181a(SurfaceConfig.m35190c(SurfaceConfig.d.JPEG, bVar3));
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar3, bVar3));
        arrayList.add(c8558v4);
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static List<C8558v3> m51451k() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32726f;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32732l;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v5);
        C8558v3 c8558v6 = new C8558v3();
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar, bVar2));
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        arrayList.add(c8558v6);
        C8558v3 c8558v7 = new C8558v3();
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        arrayList.add(c8558v7);
        C8558v3 c8558v8 = new C8558v3();
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar3, SurfaceConfig.b.f32733m));
        arrayList.add(c8558v8);
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public static List<C8558v3> m51452l() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32729i;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32733m;
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        arrayList.add(c8558v5);
        C8558v3 c8558v6 = new C8558v3();
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        arrayList.add(c8558v6);
        C8558v3 c8558v7 = new C8558v3();
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v7);
        C8558v3 c8558v8 = new C8558v3();
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        arrayList.add(c8558v8);
        C8558v3 c8558v9 = new C8558v3();
        SurfaceConfig.b bVar3 = SurfaceConfig.b.f32726f;
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar, bVar3));
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v9);
        C8558v3 c8558v10 = new C8558v3();
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar2, bVar3));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v10);
        C8558v3 c8558v11 = new C8558v3();
        c8558v11.m35181a(SurfaceConfig.m35190c(dVar, bVar3));
        c8558v11.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v11);
        C8558v3 c8558v12 = new C8558v3();
        c8558v12.m35181a(SurfaceConfig.m35190c(dVar2, bVar3));
        c8558v12.m35181a(SurfaceConfig.m35190c(dVar2, bVar));
        arrayList.add(c8558v12);
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public static List<C8558v3> m51453m() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.RAW;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32733m;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32726f;
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.YUV;
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v5);
        C8558v3 c8558v6 = new C8558v3();
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v6);
        C8558v3 c8558v7 = new C8558v3();
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v7);
        C8558v3 c8558v8 = new C8558v3();
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v8);
        C8558v3 c8558v9 = new C8558v3();
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        SurfaceConfig.d dVar4 = SurfaceConfig.d.JPEG;
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar4, bVar));
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v9);
        C8558v3 c8558v10 = new C8558v3();
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar3, bVar2));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar4, bVar));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v10);
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public static List<C8558v3> m51454n() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32729i;
        EnumC8553u3 enumC8553u3 = EnumC8553u3.PREVIEW_VIDEO_STILL;
        c8558v3.m35181a(SurfaceConfig.m35191d(dVar, bVar, enumC8553u3));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        SurfaceConfig.d dVar2 = SurfaceConfig.d.YUV;
        c8558v4.m35181a(SurfaceConfig.m35191d(dVar2, bVar, enumC8553u3));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32732l;
        EnumC8553u3 enumC8553u4 = EnumC8553u3.VIDEO_RECORD;
        c8558v5.m35181a(SurfaceConfig.m35191d(dVar, bVar2, enumC8553u4));
        arrayList.add(c8558v5);
        C8558v3 c8558v6 = new C8558v3();
        c8558v6.m35181a(SurfaceConfig.m35191d(dVar2, bVar2, enumC8553u4));
        arrayList.add(c8558v6);
        C8558v3 c8558v7 = new C8558v3();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        SurfaceConfig.b bVar3 = SurfaceConfig.b.f32733m;
        EnumC8553u3 enumC8553u5 = EnumC8553u3.STILL_CAPTURE;
        c8558v7.m35181a(SurfaceConfig.m35191d(dVar3, bVar3, enumC8553u5));
        arrayList.add(c8558v7);
        C8558v3 c8558v8 = new C8558v3();
        c8558v8.m35181a(SurfaceConfig.m35191d(dVar2, bVar3, enumC8553u5));
        arrayList.add(c8558v8);
        C8558v3 c8558v9 = new C8558v3();
        SurfaceConfig.b bVar4 = SurfaceConfig.b.f32726f;
        EnumC8553u3 enumC8553u6 = EnumC8553u3.PREVIEW;
        c8558v9.m35181a(SurfaceConfig.m35191d(dVar, bVar4, enumC8553u6));
        c8558v9.m35181a(SurfaceConfig.m35191d(dVar3, bVar3, enumC8553u5));
        arrayList.add(c8558v9);
        C8558v3 c8558v10 = new C8558v3();
        c8558v10.m35181a(SurfaceConfig.m35191d(dVar, bVar4, enumC8553u6));
        c8558v10.m35181a(SurfaceConfig.m35191d(dVar2, bVar3, enumC8553u5));
        arrayList.add(c8558v10);
        C8558v3 c8558v11 = new C8558v3();
        c8558v11.m35181a(SurfaceConfig.m35191d(dVar, bVar4, enumC8553u6));
        c8558v11.m35181a(SurfaceConfig.m35191d(dVar, bVar2, enumC8553u4));
        arrayList.add(c8558v11);
        C8558v3 c8558v12 = new C8558v3();
        c8558v12.m35181a(SurfaceConfig.m35191d(dVar, bVar4, enumC8553u6));
        c8558v12.m35181a(SurfaceConfig.m35191d(dVar2, bVar2, enumC8553u4));
        arrayList.add(c8558v12);
        C8558v3 c8558v13 = new C8558v3();
        c8558v13.m35181a(SurfaceConfig.m35191d(dVar, bVar4, enumC8553u6));
        c8558v13.m35181a(SurfaceConfig.m35191d(dVar2, bVar4, enumC8553u6));
        arrayList.add(c8558v13);
        C8558v3 c8558v14 = new C8558v3();
        c8558v14.m35181a(SurfaceConfig.m35191d(dVar, bVar4, enumC8553u6));
        c8558v14.m35181a(SurfaceConfig.m35191d(dVar, bVar2, enumC8553u4));
        c8558v14.m35181a(SurfaceConfig.m35191d(dVar3, bVar2, enumC8553u5));
        arrayList.add(c8558v14);
        C8558v3 c8558v15 = new C8558v3();
        c8558v15.m35181a(SurfaceConfig.m35191d(dVar, bVar4, enumC8553u6));
        c8558v15.m35181a(SurfaceConfig.m35191d(dVar2, bVar2, enumC8553u4));
        c8558v15.m35181a(SurfaceConfig.m35191d(dVar3, bVar2, enumC8553u5));
        arrayList.add(c8558v15);
        C8558v3 c8558v16 = new C8558v3();
        c8558v16.m35181a(SurfaceConfig.m35191d(dVar, bVar4, enumC8553u6));
        c8558v16.m35181a(SurfaceConfig.m35191d(dVar2, bVar4, enumC8553u6));
        c8558v16.m35181a(SurfaceConfig.m35191d(dVar3, bVar3, enumC8553u5));
        arrayList.add(c8558v16);
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    public static List<C8558v3> m51455o() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.JPEG_R;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32733m;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        c8558v4.m35181a(SurfaceConfig.m35190c(SurfaceConfig.d.PRIV, SurfaceConfig.b.f32726f));
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        arrayList.add(c8558v4);
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public static List<C8558v3> m51456p() {
        ArrayList arrayList = new ArrayList();
        C8558v3 c8558v3 = new C8558v3();
        SurfaceConfig.d dVar = SurfaceConfig.d.YUV;
        SurfaceConfig.b bVar = SurfaceConfig.b.f32736p;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        SurfaceConfig.d dVar2 = SurfaceConfig.d.PRIV;
        SurfaceConfig.b bVar2 = SurfaceConfig.b.f32726f;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        SurfaceConfig.b bVar3 = SurfaceConfig.b.f32732l;
        c8558v3.m35181a(SurfaceConfig.m35190c(dVar2, bVar3));
        arrayList.add(c8558v3);
        C8558v3 c8558v4 = new C8558v3();
        SurfaceConfig.d dVar3 = SurfaceConfig.d.JPEG;
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar3, bVar));
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v4.m35181a(SurfaceConfig.m35190c(dVar2, bVar3));
        arrayList.add(c8558v4);
        C8558v3 c8558v5 = new C8558v3();
        SurfaceConfig.d dVar4 = SurfaceConfig.d.RAW;
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar4, bVar));
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v5.m35181a(SurfaceConfig.m35190c(dVar2, bVar3));
        arrayList.add(c8558v5);
        C8558v3 c8558v6 = new C8558v3();
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        SurfaceConfig.b bVar4 = SurfaceConfig.b.f32733m;
        c8558v6.m35181a(SurfaceConfig.m35190c(dVar3, bVar4));
        arrayList.add(c8558v6);
        C8558v3 c8558v7 = new C8558v3();
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar3, bVar));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v7.m35181a(SurfaceConfig.m35190c(dVar3, bVar4));
        arrayList.add(c8558v7);
        C8558v3 c8558v8 = new C8558v3();
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar4, bVar));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v8.m35181a(SurfaceConfig.m35190c(dVar3, bVar4));
        arrayList.add(c8558v8);
        C8558v3 c8558v9 = new C8558v3();
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v9.m35181a(SurfaceConfig.m35190c(dVar, bVar4));
        arrayList.add(c8558v9);
        C8558v3 c8558v10 = new C8558v3();
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar3, bVar));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v10.m35181a(SurfaceConfig.m35190c(dVar, bVar4));
        arrayList.add(c8558v10);
        C8558v3 c8558v11 = new C8558v3();
        c8558v11.m35181a(SurfaceConfig.m35190c(dVar4, bVar));
        c8558v11.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v11.m35181a(SurfaceConfig.m35190c(dVar, bVar4));
        arrayList.add(c8558v11);
        C8558v3 c8558v12 = new C8558v3();
        c8558v12.m35181a(SurfaceConfig.m35190c(dVar, bVar));
        c8558v12.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v12.m35181a(SurfaceConfig.m35190c(dVar4, bVar4));
        arrayList.add(c8558v12);
        C8558v3 c8558v13 = new C8558v3();
        c8558v13.m35181a(SurfaceConfig.m35190c(dVar3, bVar));
        c8558v13.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v13.m35181a(SurfaceConfig.m35190c(dVar4, bVar4));
        arrayList.add(c8558v13);
        C8558v3 c8558v14 = new C8558v3();
        c8558v14.m35181a(SurfaceConfig.m35190c(dVar4, bVar));
        c8558v14.m35181a(SurfaceConfig.m35190c(dVar2, bVar2));
        c8558v14.m35181a(SurfaceConfig.m35190c(dVar4, bVar4));
        arrayList.add(c8558v14);
        return arrayList;
    }
}
