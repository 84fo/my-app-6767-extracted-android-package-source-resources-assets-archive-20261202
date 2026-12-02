package p191i7;

import android.graphics.PointF;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import p151g7.C5731h0;
import p212j7.AbstractC6735a;
import p289m7.C7890a;
import p327o7.C9114n;
import p327o7.C9115o;
import p360p7.AbstractC9967b;

/* JADX INFO: renamed from: i7.q */
/* JADX INFO: loaded from: classes3.dex */
public class C6444q implements InterfaceC6446s, AbstractC6735a.b {

    /* JADX INFO: renamed from: a */
    public final C5731h0 f25004a;

    /* JADX INFO: renamed from: b */
    public final String f25005b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6735a<Float, Float> f25006c;

    /* JADX INFO: renamed from: d */
    public C9115o f25007d;

    public C6444q(C5731h0 c5731h0, AbstractC9967b abstractC9967b, C9114n c9114n) {
        this.f25004a = c5731h0;
        this.f25005b = c9114n.m37352c();
        AbstractC6735a<Float, Float> abstractC6735aMo35562a = c9114n.m37351b().mo35562a();
        this.f25006c = abstractC6735aMo35562a;
        abstractC9967b.m39809j(abstractC6735aMo35562a);
        abstractC6735aMo35562a.m28603a(this);
    }

    /* JADX INFO: renamed from: c */
    public static int m27581c(int i10, int i11) {
        int i12 = i10 / i11;
        return ((i10 ^ i11) >= 0 || i11 * i12 == i10) ? i12 : i12 - 1;
    }

    /* JADX INFO: renamed from: e */
    public static int m27582e(int i10, int i11) {
        return i10 - (m27581c(i10, i11) * i11);
    }

    @Override // p212j7.AbstractC6735a.b
    /* JADX INFO: renamed from: a */
    public void mo27546a() {
        this.f25004a.invalidateSelf();
    }

    @Override // p191i7.InterfaceC6430c
    /* JADX INFO: renamed from: b */
    public void mo27547b(List<InterfaceC6430c> list, List<InterfaceC6430c> list2) {
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    @Override // p191i7.InterfaceC6446s
    /* JADX INFO: renamed from: f */
    public C9115o mo27583f(C9115o c9115o) {
        boolean z10;
        List<C7890a> listM37353a = c9115o.m37353a();
        if (listM37353a.size() > 2) {
            float fFloatValue = this.f25006c.mo28610h().floatValue();
            if (fFloatValue != 0.0f) {
                C9115o c9115oM27586j = m27586j(c9115o);
                c9115oM27586j.m37358f(c9115o.m37354b().x, c9115o.m37354b().y);
                List<C7890a> listM37353a2 = c9115oM27586j.m37353a();
                boolean zM37356d = c9115o.m37356d();
                int i10 = 0;
                int i11 = 0;
                while (i10 < listM37353a.size()) {
                    C7890a c7890a = listM37353a.get(i10);
                    C7890a c7890a2 = listM37353a.get(m27582e(i10 - 1, listM37353a.size()));
                    C7890a c7890a3 = listM37353a.get(m27582e(i10 - 2, listM37353a.size()));
                    PointF pointFM32374c = (i10 != 0 || zM37356d) ? c7890a2.m32374c() : c9115o.m37354b();
                    PointF pointFM32373b = (i10 != 0 || zM37356d) ? c7890a2.m32373b() : pointFM32374c;
                    PointF pointFM32372a = c7890a.m32372a();
                    PointF pointFM32374c2 = c7890a3.m32374c();
                    PointF pointFM32374c3 = c7890a.m32374c();
                    if (c9115o.m37356d()) {
                        z10 = false;
                    } else {
                        z10 = true;
                        if (i10 != 0 && i10 != listM37353a.size() - 1) {
                            z10 = false;
                        }
                    }
                    if (pointFM32373b.equals(pointFM32374c) && pointFM32372a.equals(pointFM32374c) && !z10) {
                        float f10 = pointFM32374c.x;
                        float f11 = f10 - pointFM32374c2.x;
                        float f12 = pointFM32374c.y;
                        float f13 = f12 - pointFM32374c2.y;
                        float f14 = pointFM32374c3.x - f10;
                        float f15 = pointFM32374c3.y - f12;
                        float fHypot = (float) Math.hypot(f11, f13);
                        float fHypot2 = (float) Math.hypot(f14, f15);
                        float fMin = Math.min(fFloatValue / fHypot, 0.5f);
                        float fMin2 = Math.min(fFloatValue / fHypot2, 0.5f);
                        float f16 = pointFM32374c.x;
                        float f17 = ((pointFM32374c2.x - f16) * fMin) + f16;
                        float f18 = pointFM32374c.y;
                        float f19 = ((pointFM32374c2.y - f18) * fMin) + f18;
                        float f20 = ((pointFM32374c3.x - f16) * fMin2) + f16;
                        float f21 = ((pointFM32374c3.y - f18) * fMin2) + f18;
                        float f22 = f17 - ((f17 - f16) * 0.5519f);
                        float f23 = f19 - ((f19 - f18) * 0.5519f);
                        float f24 = f20 - ((f20 - f16) * 0.5519f);
                        float f25 = f21 - ((f21 - f18) * 0.5519f);
                        C7890a c7890a4 = listM37353a2.get(m27582e(i11 - 1, listM37353a2.size()));
                        C7890a c7890a5 = listM37353a2.get(i11);
                        c7890a4.m32376e(f17, f19);
                        c7890a4.m32377f(f17, f19);
                        if (i10 == 0) {
                            c9115oM27586j.m37358f(f17, f19);
                        }
                        c7890a5.m32375d(f22, f23);
                        C7890a c7890a6 = listM37353a2.get(i11 + 1);
                        c7890a5.m32376e(f24, f25);
                        c7890a5.m32377f(f20, f21);
                        c7890a6.m32375d(f20, f21);
                        i11 += 2;
                    } else {
                        C7890a c7890a7 = listM37353a2.get(m27582e(i11 - 1, listM37353a2.size()));
                        C7890a c7890a8 = listM37353a2.get(i11);
                        c7890a7.m32376e(c7890a2.m32373b().x, c7890a2.m32373b().y);
                        c7890a7.m32377f(c7890a2.m32374c().x, c7890a2.m32374c().y);
                        c7890a8.m32375d(c7890a.m32372a().x, c7890a.m32372a().y);
                        i11++;
                    }
                    i10++;
                    listM37353a = listM37353a;
                }
                return c9115oM27586j;
            }
        }
        return c9115o;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC6735a<Float, Float> m27584h() {
        return this.f25006c;
    }

    @Override // p191i7.InterfaceC6446s
    /* JADX INFO: renamed from: i */
    public void mo27585i(AbstractC6735a.b bVar) {
        this.f25006c.m28603a(bVar);
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public final C9115o m27586j(C9115o c9115o) {
        List<C7890a> listM37353a = c9115o.m37353a();
        boolean zM37356d = c9115o.m37356d();
        int size = listM37353a.size() - 1;
        int i10 = 0;
        while (size >= 0) {
            C7890a c7890a = listM37353a.get(size);
            C7890a c7890a2 = listM37353a.get(m27582e(size - 1, listM37353a.size()));
            PointF pointFM32374c = (size != 0 || zM37356d) ? c7890a2.m32374c() : c9115o.m37354b();
            i10 = (((size != 0 || zM37356d) ? c7890a2.m32373b() : pointFM32374c).equals(pointFM32374c) && c7890a.m32372a().equals(pointFM32374c) && !(!c9115o.m37356d() && (size == 0 || size == listM37353a.size() - 1))) ? i10 + 2 : i10 + 1;
            size--;
        }
        C9115o c9115o2 = this.f25007d;
        if (c9115o2 == null || c9115o2.m37353a().size() != i10) {
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(new C7890a());
            }
            this.f25007d = new C9115o(new PointF(0.0f, 0.0f), false, arrayList);
        }
        this.f25007d.m37357e(zM37356d);
        return this.f25007d;
    }
}
