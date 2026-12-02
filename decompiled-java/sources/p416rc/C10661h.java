package p416rc;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.C2641a;
import com.google.android.material.carousel.C2642b;
import p435s2.C10875a;

/* JADX INFO: renamed from: rc.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C10661h extends AbstractC10659f {

    /* JADX INFO: renamed from: d */
    public static final int[] f39671d = {1};

    /* JADX INFO: renamed from: e */
    public static final int[] f39672e = {1, 0};

    /* JADX INFO: renamed from: c */
    public int f39673c = 0;

    @Override // p416rc.AbstractC10659f
    @NonNull
    /* JADX INFO: renamed from: g */
    public C2642b mo42059g(@NonNull InterfaceC10655b interfaceC10655b, @NonNull View view) {
        float fMo12654b = interfaceC10655b.mo12654b();
        if (interfaceC10655b.mo12660f()) {
            fMo12654b = interfaceC10655b.mo12652a();
        }
        float f10 = fMo12654b;
        RecyclerView.C0771r c0771r = (RecyclerView.C0771r) view.getLayoutParams();
        float f11 = ((ViewGroup.MarginLayoutParams) c0771r).topMargin + ((ViewGroup.MarginLayoutParams) c0771r).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (interfaceC10655b.mo12660f()) {
            f11 = ((ViewGroup.MarginLayoutParams) c0771r).leftMargin + ((ViewGroup.MarginLayoutParams) c0771r).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float f12 = f11;
        float fM42056d = m42056d() + f12;
        float fMax = Math.max(m42055c() + f12, fM42056d);
        float fMin = Math.min(measuredHeight + f12, f10);
        float fM42896b = C10875a.m42896b((measuredHeight / 3.0f) + f12, fM42056d + f12, fMax + f12);
        float f13 = (fMin + fM42896b) / 2.0f;
        int[] iArrM42053a = f39671d;
        if (f10 < 2.0f * fM42056d) {
            iArrM42053a = new int[]{0};
        }
        int[] iArrM42053a2 = f39672e;
        if (interfaceC10655b.mo12657d() == 1) {
            iArrM42053a = AbstractC10659f.m42053a(iArrM42053a);
            iArrM42053a2 = AbstractC10659f.m42053a(iArrM42053a2);
        }
        int[] iArr = iArrM42053a2;
        int[] iArr2 = iArrM42053a;
        int iMax = (int) Math.max(1.0d, Math.floor(((f10 - (C2641a.m12689i(iArr) * f13)) - (C2641a.m12689i(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f10 / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        C10654a c10654aM42028c = C10654a.m42028c(f10, fM42896b, fM42056d, fMax, iArr2, f13, iArr, fMin, iArr3);
        this.f39673c = c10654aM42028c.m42032e();
        if (m42062i(c10654aM42028c, interfaceC10655b.m42035e())) {
            c10654aM42028c = C10654a.m42028c(f10, fM42896b, fM42056d, fMax, new int[]{c10654aM42028c.f39658c}, f13, new int[]{c10654aM42028c.f39659d}, fMin, new int[]{c10654aM42028c.f39662g});
        }
        return C2641a.m12684d(view.getContext(), f12, f10, c10654aM42028c, interfaceC10655b.mo12657d());
    }

    @Override // p416rc.AbstractC10659f
    /* JADX INFO: renamed from: h */
    public boolean mo42060h(InterfaceC10655b interfaceC10655b, int i10) {
        if (i10 >= this.f39673c || interfaceC10655b.m42035e() < this.f39673c) {
            return i10 >= this.f39673c && interfaceC10655b.m42035e() < this.f39673c;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public boolean m42062i(C10654a c10654a, int i10) {
        int iM42032e = c10654a.m42032e() - i10;
        boolean z10 = iM42032e > 0 && (c10654a.f39658c > 0 || c10654a.f39659d > 1);
        while (iM42032e > 0) {
            int i11 = c10654a.f39658c;
            if (i11 > 0) {
                c10654a.f39658c = i11 - 1;
            } else {
                int i12 = c10654a.f39659d;
                if (i12 > 1) {
                    c10654a.f39659d = i12 - 1;
                }
            }
            iM42032e--;
        }
        return z10;
    }
}
